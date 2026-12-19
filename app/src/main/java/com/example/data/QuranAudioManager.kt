package com.example.data

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

data class QuranAudioState(
    val currentSurahId: Int? = null,
    val currentReciterId: String = QuranCatalog.reciters.first().id,
    val isPlaying: Boolean = false,
    val isBuffering: Boolean = false,
    val isOfflineFile: Boolean = false,
    val positionMs: Int = 0,
    val durationMs: Int = 0,
    val isRepeatEnabled: Boolean = false,
    val errorMessage: String? = null
)

/**
 * Shared singleton audio manager for streaming and offline playback of all 114 Surahs.
 * Survives tab switches so the user can keep listening while checking Azkar or Prayer Times.
 */
object QuranAudioManager {
    private const val TAG = "QuranAudioManager"

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private var mediaPlayer: MediaPlayer? = null
    private var progressJob: Job? = null
    private var appContext: Context? = null
    private var triedFallback = false

    private val _state = MutableStateFlow(QuranAudioState())
    val state: StateFlow<QuranAudioState> = _state.asStateFlow()

    fun setReciter(context: Context, reciterId: String) {
        val current = _state.value
        if (current.currentReciterId == reciterId) return
        val prefs = context.applicationContext.getSharedPreferences("quran_prefs", Context.MODE_PRIVATE)
        prefs.edit().putString("selected_reciter_id", reciterId).apply()
        val activeSurah = current.currentSurahId
        val wasPlaying = current.isPlaying || current.isBuffering
        _state.value = current.copy(currentReciterId = reciterId, errorMessage = null)
        if (activeSurah != null && wasPlaying) {
            playSurah(context, activeSurah, reciterId)
        }
    }

    fun initSavedReciter(context: Context) {
        val prefs = context.applicationContext.getSharedPreferences("quran_prefs", Context.MODE_PRIVATE)
        val saved = prefs.getString("selected_reciter_id", QuranCatalog.reciters.first().id)
            ?: QuranCatalog.reciters.first().id
        if (_state.value.currentReciterId != saved && _state.value.currentSurahId == null) {
            _state.value = _state.value.copy(currentReciterId = saved)
        }
    }

    fun playSurah(
        context: Context,
        surahId: Int,
        reciterId: String = _state.value.currentReciterId
    ) {
        appContext = context.applicationContext
        val current = _state.value

        // If same surah & same reciter is already loaded, toggle pause/resume
        if (current.currentSurahId == surahId && current.currentReciterId == reciterId && mediaPlayer != null && current.errorMessage == null) {
            togglePlayPause()
            return
        }

        triedFallback = false
        val reciter = QuranCatalog.findReciter(reciterId)
        val localFile = QuranRepository.audioFileFor(context.applicationContext, reciter.id, surahId)
        val useLocal = localFile.exists() && localFile.length() > 10_000L
        val source = if (useLocal) localFile.absolutePath else reciter.audioUrlForSurah(surahId)

        startPlayer(surahId, reciter, source, useLocal)
    }

    private fun startPlayer(
        surahId: Int,
        reciter: QuranReciter,
        source: String,
        isLocal: Boolean
    ) {
        releasePlayer()
        _state.value = _state.value.copy(
            currentSurahId = surahId,
            currentReciterId = reciter.id,
            isPlaying = false,
            isBuffering = true,
            isOfflineFile = isLocal,
            positionMs = 0,
            durationMs = 0,
            errorMessage = null
        )

        try {
            val mp = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                setDataSource(source)
                setOnPreparedListener { player ->
                    if (mediaPlayer !== player) return@setOnPreparedListener
                    player.start()
                    _state.value = _state.value.copy(
                        isPlaying = true,
                        isBuffering = false,
                        durationMs = player.duration.coerceAtLeast(0),
                        errorMessage = null
                    )
                    startProgressLoop()
                }
                setOnCompletionListener { player ->
                    if (mediaPlayer !== player) return@setOnCompletionListener
                    val cur = _state.value
                    if (cur.isRepeatEnabled) {
                        player.seekTo(0)
                        player.start()
                        _state.value = cur.copy(positionMs = 0, isPlaying = true)
                    } else {
                        val nextId = if (surahId < 114) surahId + 1 else 1
                        val ctx = appContext
                        if (ctx != null) {
                            playSurah(ctx, nextId, cur.currentReciterId)
                        } else {
                            _state.value = cur.copy(isPlaying = false, positionMs = cur.durationMs)
                        }
                    }
                }
                setOnErrorListener { player, what, extra ->
                    if (mediaPlayer !== player) return@setOnErrorListener true
                    Log.w(TAG, "MediaPlayer error for surah $surahId ($source): what=$what extra=$extra")
                    val fallbackUrl = reciter.fallbackAudioUrlForSurah(surahId)
                    if (!isLocal && !triedFallback && fallbackUrl != null) {
                        triedFallback = true
                        startPlayer(surahId, reciter, fallbackUrl, isLocal = false)
                    } else {
                        stopProgressLoop()
                        _state.value = _state.value.copy(
                            isPlaying = false,
                            isBuffering = false,
                            errorMessage = "تعذر تشغيل التلاوة. يرجى التحقق من الاتصال بالإنترنت."
                        )
                    }
                    true
                }
                prepareAsync()
            }
            mediaPlayer = mp
        } catch (e: Exception) {
            Log.w(TAG, "Failed initializing MediaPlayer: ${e.message}")
            _state.value = _state.value.copy(
                isPlaying = false,
                isBuffering = false,
                errorMessage = "تعذر بدء تشغيل الصوت."
            )
        }
    }

    fun togglePlayPause() {
        val mp = mediaPlayer ?: return
        try {
            if (_state.value.isBuffering) return
            if (mp.isPlaying) {
                mp.pause()
                stopProgressLoop()
                _state.value = _state.value.copy(isPlaying = false)
            } else {
                mp.start()
                _state.value = _state.value.copy(isPlaying = true)
                startProgressLoop()
            }
        } catch (e: Exception) {
            Log.w(TAG, "togglePlayPause error: ${e.message}")
        }
    }

    fun seekTo(positionMs: Int) {
        val mp = mediaPlayer ?: return
        try {
            val safe = positionMs.coerceIn(0, _state.value.durationMs.coerceAtLeast(0))
            mp.seekTo(safe)
            _state.value = _state.value.copy(positionMs = safe)
        } catch (e: Exception) {
            Log.w(TAG, "seekTo error: ${e.message}")
        }
    }

    fun toggleRepeat() {
        _state.value = _state.value.copy(isRepeatEnabled = !_state.value.isRepeatEnabled)
    }

    fun skipNext(context: Context) {
        val currentId = _state.value.currentSurahId ?: return
        val nextId = if (currentId < 114) currentId + 1 else 1
        playSurah(context, nextId, _state.value.currentReciterId)
    }

    fun skipPrevious(context: Context) {
        val currentId = _state.value.currentSurahId ?: return
        val prevId = if (currentId > 1) currentId - 1 else 114
        playSurah(context, prevId, _state.value.currentReciterId)
    }

    fun stop() {
        releasePlayer()
        _state.value = QuranAudioState(
            currentReciterId = _state.value.currentReciterId,
            isRepeatEnabled = _state.value.isRepeatEnabled
        )
    }

    private fun startProgressLoop() {
        stopProgressLoop()
        progressJob = scope.launch {
            while (isActive) {
                val mp = mediaPlayer
                if (mp != null) {
                    try {
                        if (mp.isPlaying) {
                            _state.value = _state.value.copy(
                                positionMs = mp.currentPosition.coerceAtLeast(0),
                                durationMs = mp.duration.coerceAtLeast(_state.value.durationMs)
                            )
                        }
                    } catch (_: Exception) {
                        break
                    }
                }
                delay(500L)
            }
        }
    }

    private fun stopProgressLoop() {
        progressJob?.cancel()
        progressJob = null
    }

    private fun releasePlayer() {
        stopProgressLoop()
        mediaPlayer?.let { mp ->
            try {
                mp.setOnPreparedListener(null)
                mp.setOnCompletionListener(null)
                mp.setOnErrorListener(null)
                if (mp.isPlaying) mp.stop()
                mp.reset()
                mp.release()
            } catch (_: Exception) {
            }
        }
        mediaPlayer = null
    }

    fun formatTime(ms: Int): String {
        val totalSeconds = (ms / 1000).coerceAtLeast(0)
        val hours = totalSeconds / 3600
        val minutes = (totalSeconds % 3600) / 60
        val seconds = totalSeconds % 60
        return if (hours > 0) {
            String.format("%d:%02d:%02d", hours, minutes, seconds)
        } else {
            String.format("%02d:%02d", minutes, seconds)
        }
    }
}
