package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.*
import com.example.ui.theme.LocalIsIslamicArtTheme
import com.example.viewmodel.PrayerViewModel
import kotlinx.coroutines.launch

@Composable
fun QuranTab(
    viewModel: PrayerViewModel,
    context: Context
) {
    val appLang by viewModel.appLang.collectAsStateWithLifecycle()
    val audioState by QuranAudioManager.state.collectAsStateWithLifecycle()
    val isIslamicArt = LocalIsIslamicArtTheme.current
    val scope = rememberCoroutineScope()

    val sharedPrefs = remember { context.getSharedPreferences("quran_azkar_prefs", Context.MODE_PRIVATE) }
    var selectedSurah by remember { mutableStateOf<SurahInfo?>(null) }
    var bookmarkSurahId by remember { mutableIntStateOf(sharedPrefs.getInt("bookmarked_surah_id", -1)) }
    var searchQuery by remember { mutableStateOf("") }
    var filterMode by remember { mutableIntStateOf(0) } // 0=All, 1=Meccan, 2=Medinan, 3=Downloaded
    var showReciterDialog by remember { mutableStateOf(false) }

    var downloadedIds by remember { mutableStateOf<Set<Int>>(emptySet()) }
    var downloadingSurahId by remember { mutableStateOf<Int?>(null) }
    var downloadProgress by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        QuranAudioManager.initSavedReciter(context)
    }

    LaunchedEffect(audioState.currentReciterId) {
        downloadedIds = QuranRepository.getDownloadedSurahIds(context, audioState.currentReciterId)
    }

    fun startAudioDownload(surahInfo: SurahInfo) {
        if (downloadingSurahId != null) return
        val reciter = QuranCatalog.findReciter(audioState.currentReciterId)
        downloadingSurahId = surahInfo.id
        downloadProgress = 0f
        scope.launch {
            val result = QuranRepository.downloadAudioForSurah(context, reciter, surahInfo.id) { p ->
                downloadProgress = p
            }
            downloadingSurahId = null
            result.onSuccess {
                downloadedIds = downloadedIds + surahInfo.id
                Toast.makeText(
                    context,
                    if (appLang == "AR") "تم تحميل سورة ${surahInfo.nameAr} للاستماع بدون إنترنت"
                    else "Downloaded ${surahInfo.englishName} for offline listening",
                    Toast.LENGTH_SHORT
                ).show()
            }.onFailure {
                Toast.makeText(
                    context,
                    if (appLang == "AR") "فشل تحميل الصوت. تأكد من الاتصال بالإنترنت."
                    else "Audio download failed. Check your connection.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    if (showReciterDialog) {
        ReciterPickerDialog(
            selectedReciterId = audioState.currentReciterId,
            appLang = appLang,
            onSelect = { QuranAudioManager.setReciter(context, it.id) },
            onDismiss = { showReciterDialog = false }
        )
    }

    AnimatedContent(
        targetState = selectedSurah,
        transitionSpec = {
            if (targetState != null) {
                slideInHorizontally(initialOffsetX = { it }) + fadeIn() togetherWith
                        slideOutHorizontally(targetOffsetX = { -it / 3 }) + fadeOut()
            } else {
                slideInHorizontally(initialOffsetX = { -it / 3 }) + fadeIn() togetherWith
                        slideOutHorizontally(targetOffsetX = { it }) + fadeOut()
            }
        },
        label = "quran_navigation"
    ) { activeSurah ->
        if (activeSurah != null) {
            BackHandler { selectedSurah = null }
            QuranReaderScreen(
                surah = activeSurah,
                appLang = appLang,
                context = context,
                audioState = audioState,
                isBookmarked = bookmarkSurahId == activeSurah.id,
                isAudioDownloaded = activeSurah.id in downloadedIds,
                isDownloading = downloadingSurahId == activeSurah.id,
                downloadProgress = if (downloadingSurahId == activeSurah.id) downloadProgress else 0f,
                onBack = { selectedSurah = null },
                onSelectSurah = { nextId ->
                    QuranCatalog.findSurah(nextId)?.let { selectedSurah = it }
                },
                onToggleBookmark = {
                    if (bookmarkSurahId == activeSurah.id) {
                        bookmarkSurahId = -1
                        sharedPrefs.edit().remove("bookmarked_surah_id").remove("bookmarked_surah_name").apply()
                        Toast.makeText(
                            context,
                            if (appLang == "AR") "تمت إزالة العلامة المرجعية" else "Bookmark removed",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        bookmarkSurahId = activeSurah.id
                        sharedPrefs.edit()
                            .putInt("bookmarked_surah_id", activeSurah.id)
                            .putString("bookmarked_surah_name", activeSurah.nameAr)
                            .apply()
                        Toast.makeText(
                            context,
                            if (appLang == "AR") "تم حفظ العلامة المرجعية (سورة ${activeSurah.nameAr})"
                            else "Bookmarked Surah ${activeSurah.englishName}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                onOpenReciterPicker = { showReciterDialog = true },
                onDownloadClick = { startAudioDownload(activeSurah) }
            )
        } else {
            val filteredSurahs by remember(searchQuery, filterMode, downloadedIds) {
                derivedStateOf {
                    val q = searchQuery.trim().lowercase()
                    QuranCatalog.allSurahs.filter { surah ->
                        val matchesFilter = when (filterMode) {
                            1 -> surah.isMeccan
                            2 -> !surah.isMeccan
                            3 -> surah.id in downloadedIds
                            else -> true
                        }
                        if (!matchesFilter) return@filter false
                        if (q.isEmpty()) return@filter true
                        surah.id.toString() == q ||
                                surah.nameAr.contains(q, ignoreCase = true) ||
                                surah.englishName.lowercase().contains(q) ||
                                surah.englishMeaning.lowercase().contains(q)
                    }
                }
            }

            val currentReciter = QuranCatalog.findReciter(audioState.currentReciterId)

            Box(modifier = Modifier.fillMaxSize()) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(
                        top = 12.dp,
                        bottom = if (audioState.currentSurahId != null) 104.dp else 24.dp
                    )
                ) {
                    // Header Banner
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(
                                1.dp,
                                if (isIslamicArt) MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
                                else MaterialTheme.colorScheme.outlineVariant
                            )
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = when (appLang) {
                                                "FR" -> "Le Saint Coran"
                                                "EN" -> "The Noble Quran"
                                                else -> "القرآن الكريم"
                                            },
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.Black,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.testTag("quran_header")
                                        )
                                        Text(
                                            text = when (appLang) {
                                                "FR" -> "114 sourates • Lecture et écoute"
                                                "EN" -> "All 114 Surahs • Read & Listen"
                                                else -> "المصحف كاملاً 114 سورة • قراءة واستماع"
                                            },
                                            fontSize = 12.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Box(
                                        modifier = Modifier
                                            .size(46.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.MenuBook,
                                            contentDescription = "Quran",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                }

                                // Active Reciter quick chip
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { showReciterDialog = true }
                                        .testTag("quran_reciter_chip"),
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Headphones,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = if (appLang == "AR") "القارئ: ${currentReciter.nameAr}"
                                            else "Reciter: ${currentReciter.nameEn}",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = if (appLang == "AR") "تغيير" else "Change",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Bookmark Resume Card
                    val bookmarkedSurah = if (bookmarkSurahId != -1) QuranCatalog.findSurah(bookmarkSurahId) else null
                    if (bookmarkedSurah != null) {
                        item {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { selectedSurah = bookmarkedSurah }
                                    .testTag("bookmark_resume_card"),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
                                ),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primary),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Bookmark,
                                            contentDescription = "Bookmark",
                                            tint = MaterialTheme.colorScheme.onPrimary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (appLang == "AR") "متابعة القراءة المرجعية" else "Continue Reading",
                                            fontSize = 11.sp,
                                            color = MaterialTheme.colorScheme.primary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = if (appLang == "AR") "سورة ${bookmarkedSurah.nameAr} • ${bookmarkedSurah.ayahCount} آية"
                                            else "${bookmarkedSurah.englishName} • ${bookmarkedSurah.ayahCount} ayahs",
                                            fontSize = 15.sp,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = "Open",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }

                    // Search Bar
                    item {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = {
                                Text(
                                    text = when (appLang) {
                                        "FR" -> "Rechercher une sourate ou numéro..."
                                        "EN" -> "Search surah name or number..."
                                        else -> "ابحث باسم السورة أو رقمها (1-114)..."
                                    },
                                    fontSize = 13.sp
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Search",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Clear search"
                                        )
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = MaterialTheme.colorScheme.surface,
                                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quran_search_input")
                        )
                    }

                    // Filter Chips
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            val chips = listOf(
                                0 to (if (appLang == "AR") "الكل (114)" else "All (114)"),
                                1 to (if (appLang == "AR") "مكية" else if (appLang == "FR") "Mecquoise" else "Meccan"),
                                2 to (if (appLang == "AR") "مدنية" else if (appLang == "FR") "Médinoise" else "Medinan"),
                                3 to (if (appLang == "AR") "المحمّلة (${downloadedIds.size})" else "Offline (${downloadedIds.size})")
                            )
                            chips.forEach { (id, label) ->
                                FilterChip(
                                    selected = filterMode == id,
                                    onClick = { filterMode = id },
                                    label = {
                                        Text(
                                            text = label,
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    },
                                    modifier = Modifier.testTag("quran_filter_$id")
                                )
                            }
                        }
                    }

                    if (filteredSurahs.isEmpty()) {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(28.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.SearchOff,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(36.dp)
                                    )
                                    Text(
                                        text = if (filterMode == 3) {
                                            if (appLang == "AR") "لا توجد سور محمّلة للاستماع بدون إنترنت بعد."
                                            else "No offline audio surahs downloaded yet."
                                        } else {
                                            if (appLang == "AR") "لا توجد نتائج مطابقة للبحث."
                                            else "No matching surahs found."
                                        },
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontSize = 13.sp,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    } else {
                        items(filteredSurahs, key = { it.id }) { surah ->
                            val isPlayingThis = audioState.currentSurahId == surah.id && audioState.isPlaying
                            val isBufferingThis = audioState.currentSurahId == surah.id && audioState.isBuffering
                            val isDownloaded = surah.id in downloadedIds
                            val isDownloadingThis = downloadingSurahId == surah.id

                            SurahListCard(
                                surah = surah,
                                appLang = appLang,
                                isBookmarked = bookmarkSurahId == surah.id,
                                isPlaying = isPlayingThis,
                                isBuffering = isBufferingThis,
                                isDownloaded = isDownloaded,
                                isDownloading = isDownloadingThis,
                                downloadProgress = if (isDownloadingThis) downloadProgress else 0f,
                                onOpen = { selectedSurah = surah },
                                onPlayPause = { QuranAudioManager.playSurah(context, surah.id, audioState.currentReciterId) },
                                onDownload = { startAudioDownload(surah) }
                            )
                        }
                    }
                }

                // Persistent Mini Audio Player at the bottom
                if (audioState.currentSurahId != null) {
                    QuranMiniAudioBar(
                        audioState = audioState,
                        appLang = appLang,
                        onOpenReader = { id ->
                            QuranCatalog.findSurah(id)?.let { selectedSurah = it }
                        },
                        onTogglePlayPause = { QuranAudioManager.togglePlayPause() },
                        onNext = { QuranAudioManager.skipNext(context) },
                        onPrev = { QuranAudioManager.skipPrevious(context) },
                        onClose = { QuranAudioManager.stop() },
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SurahListCard(
    surah: SurahInfo,
    appLang: String,
    isBookmarked: Boolean,
    isPlaying: Boolean,
    isBuffering: Boolean,
    isDownloaded: Boolean,
    isDownloading: Boolean,
    downloadProgress: Float,
    onOpen: () -> Unit,
    onPlayPause: () -> Unit,
    onDownload: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpen)
            .testTag("surah_card_${surah.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isPlaying) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
            else MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            width = if (isPlaying) 1.5.dp else 1.dp,
            color = if (isPlaying) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, end = 4.dp, top = 10.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Surah Number Badge
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = surah.id.toString(),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = surah.nameAr,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (isBookmarked) {
                        Icon(
                            imageVector = Icons.Default.Bookmark,
                            contentDescription = "Bookmarked",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
                Text(
                    text = when (appLang) {
                        "FR" -> "${surah.englishName} • ${surah.revelationTypeFr} • ${surah.ayahCount} versets"
                        "EN" -> "${surah.englishName} • ${surah.revelationTypeEn} • ${surah.ayahCount} ayahs"
                        else -> "${surah.englishName} • ${surah.revelationTypeAr} • ${surah.ayahCount} آية • جزء ${surah.juz}"
                    },
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Offline Download Button
            IconButton(
                onClick = onDownload,
                enabled = !isDownloading,
                modifier = Modifier.testTag("surah_download_${surah.id}")
            ) {
                when {
                    isDownloading -> CircularProgressIndicator(
                        progress = { downloadProgress.coerceIn(0.05f, 1f) },
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    isDownloaded -> Icon(
                        imageVector = Icons.Default.DownloadDone,
                        contentDescription = "Downloaded",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    else -> Icon(
                        imageVector = Icons.Default.Download,
                        contentDescription = "Download audio",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Listen Play/Pause Button
            IconButton(
                onClick = onPlayPause,
                modifier = Modifier.testTag("surah_play_${surah.id}")
            ) {
                if (isBuffering) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.dp,
                        color = MaterialTheme.colorScheme.primary
                    )
                } else {
                    Icon(
                        imageVector = if (isPlaying) Icons.Default.PauseCircle else Icons.Default.PlayCircle,
                        contentDescription = if (isPlaying) "Pause" else "Listen",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun QuranReaderScreen(
    surah: SurahInfo,
    appLang: String,
    context: Context,
    audioState: QuranAudioState,
    isBookmarked: Boolean,
    isAudioDownloaded: Boolean,
    isDownloading: Boolean,
    downloadProgress: Float,
    onBack: () -> Unit,
    onSelectSurah: (Int) -> Unit,
    onToggleBookmark: () -> Unit,
    onOpenReciterPicker: () -> Unit,
    onDownloadClick: () -> Unit
) {
    var arabicFontSize by remember { mutableFloatStateOf(24f) }
    var showEnglishTranslation by remember { mutableStateOf(appLang != "AR") }
    var isLoading by remember(surah.id) { mutableStateOf(true) }
    var loadError by remember(surah.id) { mutableStateOf<String?>(null) }
    var surahContent by remember(surah.id) { mutableStateOf<QuranSurahContent?>(null) }
    var retryCounter by remember(surah.id) { mutableIntStateOf(0) }

    LaunchedEffect(surah.id, retryCounter) {
        isLoading = true
        loadError = null
        val result = QuranRepository.loadSurah(context, surah.id)
        result.onSuccess { content ->
            surahContent = content
            isLoading = false
        }.onFailure { err ->
            loadError = err.message ?: "تعذر تحميل السورة"
            isLoading = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Top App Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("quran_reader_back_btn")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (appLang == "AR") "سورة ${surah.nameAr}" else "${surah.englishName} (${surah.nameAr})",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${surah.revelationTypeAr} • ${surah.ayahCount} آية • جزء ${surah.juz}",
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(
                onClick = onToggleBookmark,
                modifier = Modifier.testTag("quran_reader_bookmark_btn")
            ) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                    contentDescription = "Bookmark",
                    tint = if (isBookmarked) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onBackground
                )
            }
        }

        // Integrated Audio Player Card
        SurahAudioPlayerCard(
            surahId = surah.id,
            audioState = audioState,
            isDownloaded = isAudioDownloaded,
            isDownloading = isDownloading,
            downloadProgress = downloadProgress,
            appLang = appLang,
            onPlayPause = { QuranAudioManager.playSurah(context, surah.id, audioState.currentReciterId) },
            onSeek = { QuranAudioManager.seekTo(it) },
            onPrev = {
                val prevId = if (surah.id > 1) surah.id - 1 else 114
                onSelectSurah(prevId)
                if (audioState.isPlaying || audioState.isBuffering) {
                    QuranAudioManager.playSurah(context, prevId, audioState.currentReciterId)
                }
            },
            onNext = {
                val nextId = if (surah.id < 114) surah.id + 1 else 1
                onSelectSurah(nextId)
                if (audioState.isPlaying || audioState.isBuffering) {
                    QuranAudioManager.playSurah(context, nextId, audioState.currentReciterId)
                }
            },
            onToggleRepeat = { QuranAudioManager.toggleRepeat() },
            onOpenReciterPicker = onOpenReciterPicker,
            onDownloadClick = onDownloadClick
        )

        // Reading Tools Row
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { showEnglishTranslation = !showEnglishTranslation }
                ) {
                    Checkbox(
                        checked = showEnglishTranslation,
                        onCheckedChange = { showEnglishTranslation = it }
                    )
                    Text(
                        text = if (appLang == "AR") "الترجمة الإنجليزية" else "Translation",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { if (arabicFontSize > 16f) arabicFontSize -= 2f }) {
                        Text("A-", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
                    }
                    Text(
                        text = "${arabicFontSize.toInt()}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    IconButton(onClick = { if (arabicFontSize < 42f) arabicFontSize += 2f }) {
                        Text("A+", fontWeight = FontWeight.Bold, fontSize = 13.sp, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }

        // Content Body
        when {
            isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                        Text(
                            text = if (appLang == "AR") "جاري تحميل آيات سورة ${surah.nameAr}..."
                            else "Loading Surah ${surah.englishName}...",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            loadError != null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.WifiOff,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(40.dp)
                            )
                            Text(
                                text = loadError ?: "",
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Button(onClick = { retryCounter++ }) {
                                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(if (appLang == "AR") "إعادة المحاولة" else "Retry")
                            }
                        }
                    }
                }
            }
            surahContent != null -> {
                val ayahs = surahContent!!.ayahs
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(top = 8.dp, bottom = 36.dp)
                ) {
                    // Bismillah banner for all surahs except Al-Fatihah (1) and At-Tawbah (9)
                    if (surah.id != 1 && surah.id != 9) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    items(ayahs, key = { it.numberInSurah }) { ayah ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = MaterialTheme.colorScheme.primaryContainer
                                    ) {
                                        Text(
                                            text = "﴿${QuranCatalog.toArabicIndic(ayah.numberInSurah)}﴾",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                            val clipText = "${ayah.arabicText} [سورة ${surah.nameAr}: ${ayah.numberInSurah}]"
                                            cm.setPrimaryClip(ClipData.newPlainText("Quran Ayah", clipText))
                                            Toast.makeText(
                                                context,
                                                if (appLang == "AR") "تم نسخ الآية" else "Ayah copied",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ContentCopy,
                                            contentDescription = "Copy ayah",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = ayah.arabicText,
                                    fontSize = arabicFontSize.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Right,
                                    lineHeight = (arabicFontSize * 1.7f).sp,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("quran_verse_${surah.id}_${ayah.numberInSurah}")
                                )
                                if (showEnglishTranslation && ayah.englishText.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = ayah.englishText,
                                        fontSize = 13.sp,
                                        lineHeight = 20.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = TextAlign.Left,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                        }
                    }

                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "صَدَقَ اللَّهُ الْعَظِيمُ",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (surah.id > 1) {
                                OutlinedButton(
                                    onClick = { onSelectSurah(surah.id - 1) },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    val prev = QuranCatalog.findSurah(surah.id - 1)
                                    Text(
                                        text = if (appLang == "AR") "السابقة: ${prev?.nameAr ?: ""}" else "Previous",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                            if (surah.id < 114) {
                                Button(
                                    onClick = { onSelectSurah(surah.id + 1) },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    val next = QuranCatalog.findSurah(surah.id + 1)
                                    Text(
                                        text = if (appLang == "AR") "التالية: ${next?.nameAr ?: ""}" else "Next",
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
