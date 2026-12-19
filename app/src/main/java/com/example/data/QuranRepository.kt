package com.example.data

import android.content.Context
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.TimeUnit

object QuranRepository {
    private const val TAG = "QuranRepository"
    private const val CACHE_DIR_NAME = "quran_cache"
    private const val AUDIO_DIR_NAME = "quran_audio"

    private val client = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(25, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()

    private val audioClient = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()

    private fun cacheFileFor(context: Context, surahId: Int): File {
        val dir = File(context.filesDir, CACHE_DIR_NAME)
        if (!dir.exists()) dir.mkdirs()
        return File(dir, "surah_$surahId.json")
    }

    fun audioFileFor(context: Context, reciterId: String, surahId: Int): File {
        val dir = File(context.filesDir, AUDIO_DIR_NAME)
        if (!dir.exists()) dir.mkdirs()
        val padded = surahId.toString().padStart(3, '0')
        return File(dir, "${reciterId}_$padded.mp3")
    }

    fun isAudioDownloaded(context: Context, reciterId: String, surahId: Int): Boolean {
        val file = audioFileFor(context, reciterId, surahId)
        return file.exists() && file.length() > 10_000L
    }

    fun getDownloadedSurahIds(context: Context, reciterId: String): Set<Int> {
        val dir = File(context.filesDir, AUDIO_DIR_NAME)
        if (!dir.exists()) return emptySet()
        val prefix = "${reciterId}_"
        return dir.listFiles()
            ?.filter { it.isFile && it.length() > 10_000L && it.name.startsWith(prefix) && it.name.endsWith(".mp3") }
            ?.mapNotNull { file ->
                file.name.removePrefix(prefix).removeSuffix(".mp3").toIntOrNull()
            }
            ?.toSet() ?: emptySet()
    }

    fun isSurahTextCached(context: Context, surahId: Int): Boolean {
        val file = cacheFileFor(context, surahId)
        return (file.exists() && file.length() > 50L) || bundledFallback(surahId) != null
    }

    /**
     * Loads complete Surah verses (Uthmani Arabic + Sahih International English).
     * Checks local cache first, then fetches from Al-Quran Cloud API and caches for offline use.
     */
    suspend fun loadSurah(context: Context, surahId: Int): Result<QuranSurahContent> =
        withContext(Dispatchers.IO) {
            val cacheFile = cacheFileFor(context, surahId)
            if (cacheFile.exists() && cacheFile.length() > 50L) {
                parseCachedJson(surahId, cacheFile.readText())?.let {
                    return@withContext Result.success(it.copy(isFromCache = true))
                }
            }

            // Try primary dual-edition endpoint: Uthmani Arabic + English Sahih International
            val primaryUrl = "https://api.alquran.cloud/v1/surah/$surahId/editions/quran-uthmani,en.sahih"
            try {
                val request = Request.Builder()
                    .url(primaryUrl)
                    .header("Accept", "application/json")
                    .build()

                client.newCall(request).execute().use { response ->
                    if (response.isSuccessful) {
                        val body = response.body?.string()
                        if (!body.isNullOrBlank()) {
                            val parsed = parseDualEditionResponse(surahId, body)
                            if (parsed != null && parsed.ayahs.isNotEmpty()) {
                                saveCache(cacheFile, parsed)
                                return@withContext Result.success(parsed)
                            }
                        }
                    } else {
                        Log.w(TAG, "Primary API returned ${response.code} for surah $surahId")
                    }
                }
            } catch (e: Exception) {
                Log.w(TAG, "Primary API error for surah $surahId: ${e.message}")
            }

            // Fallback single Arabic Uthmani endpoint
            val arabicFallbackUrl = "https://api.alquran.cloud/v1/surah/$surahId/quran-uthmani"
            try {
                val request = Request.Builder()
                    .url(arabicFallbackUrl)
                    .header("Accept", "application/json")
                    .build()

                client.newCall(request).execute().use { response ->
                    if (response.isSuccessful) {
                        val body = response.body?.string()
                        if (!body.isNullOrBlank()) {
                            val parsed = parseSingleEditionResponse(surahId, body)
                            if (parsed != null && parsed.ayahs.isNotEmpty()) {
                                saveCache(cacheFile, parsed)
                                return@withContext Result.success(parsed)
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                Log.w(TAG, "Arabic fallback error for surah $surahId: ${e.message}")
            }

            // Fallback to jsDelivr Quran API CDN
            val cdnFallbackUrl = "https://cdn.jsdelivr.net/gh/fawazahmed0/quran-api@1/editions/ara-quranuthmani/$surahId.json"
            try {
                val request = Request.Builder()
                    .url(cdnFallbackUrl)
                    .header("Accept", "application/json")
                    .build()

                client.newCall(request).execute().use { response ->
                    if (response.isSuccessful) {
                        val body = response.body?.string()
                        if (!body.isNullOrBlank()) {
                            val parsed = parseCdnResponse(surahId, body)
                            if (parsed != null && parsed.ayahs.isNotEmpty()) {
                                saveCache(cacheFile, parsed)
                                return@withContext Result.success(parsed)
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                Log.w(TAG, "CDN fallback error for surah $surahId: ${e.message}")
            }

            // Local bundled fallback for essential short surahs
            bundledFallback(surahId)?.let {
                return@withContext Result.success(it)
            }

            Result.failure(Exception("تعذر تحميل السورة. يرجى التحقق من الاتصال بالإنترنت والمحاولة مرة أخرى."))
        }

    /**
     * Downloads a Surah MP3 file locally for offline playback.
     */
    suspend fun downloadAudioForSurah(
        context: Context,
        reciter: QuranReciter,
        surahId: Int,
        onProgress: (Float) -> Unit = {}
    ): Result<File> = withContext(Dispatchers.IO) {
        val targetFile = audioFileFor(context, reciter.id, surahId)
        val tempFile = File(targetFile.parentFile, "${targetFile.name}.tmp")
        val urls = listOfNotNull(
            reciter.audioUrlForSurah(surahId),
            reciter.fallbackAudioUrlForSurah(surahId)
        )

        var lastError: Exception? = null
        for (url in urls) {
            try {
                val request = Request.Builder().url(url).build()
                audioClient.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) {
                        throw Exception("HTTP ${response.code}")
                    }
                    val body = response.body ?: throw Exception("Empty response body")
                    val totalBytes = body.contentLength()
                    body.byteStream().use { input ->
                        FileOutputStream(tempFile).use { output ->
                            val buffer = ByteArray(16 * 1024)
                            var downloaded = 0L
                            var read: Int
                            while (input.read(buffer).also { read = it } != -1) {
                                output.write(buffer, 0, read)
                                downloaded += read
                                if (totalBytes > 0) {
                                    onProgress((downloaded.toFloat() / totalBytes.toFloat()).coerceIn(0f, 1f))
                                }
                            }
                            output.flush()
                        }
                    }
                    if (tempFile.length() > 10_000L) {
                        if (targetFile.exists()) targetFile.delete()
                        tempFile.renameTo(targetFile)
                        onProgress(1f)
                        return@withContext Result.success(targetFile)
                    } else {
                        tempFile.delete()
                        throw Exception("Downloaded file too small")
                    }
                }
            } catch (e: Exception) {
                lastError = e
                tempFile.delete()
                Log.w(TAG, "Audio download failed from $url: ${e.message}")
            }
        }
        Result.failure(lastError ?: Exception("Failed to download audio"))
    }

    fun deleteDownloadedAudio(context: Context, reciterId: String, surahId: Int): Boolean {
        val file = audioFileFor(context, reciterId, surahId)
        return if (file.exists()) file.delete() else false
    }

    private fun parseDualEditionResponse(surahId: Int, jsonString: String): QuranSurahContent? {
        return try {
            val root = JSONObject(jsonString)
            if (root.optInt("code") != 200) return null
            val dataArray = root.optJSONArray("data") ?: return null
            if (dataArray.length() < 1) return null

            val arAyahs = dataArray.getJSONObject(0).optJSONArray("ayahs") ?: return null
            val enAyahs = if (dataArray.length() >= 2) {
                dataArray.getJSONObject(1).optJSONArray("ayahs")
            } else null

            val list = mutableListOf<QuranAyah>()
            for (i in 0 until arAyahs.length()) {
                val arObj = arAyahs.getJSONObject(i)
                val number = arObj.optInt("numberInSurah", i + 1)
                var arText = arObj.optString("text", "").trim()
                if (surahId != 1 && surahId != 9 && number == 1) {
                    arText = stripLeadingBismillah(arText)
                }
                val enText = if (enAyahs != null && i < enAyahs.length()) {
                    enAyahs.getJSONObject(i).optString("text", "").trim()
                } else ""
                list.add(QuranAyah(number, arText, enText))
            }
            QuranSurahContent(surahId = surahId, ayahs = list, isFromCache = false)
        } catch (e: Exception) {
            Log.w(TAG, "Failed parsing dual edition JSON: ${e.message}")
            null
        }
    }

    private fun parseSingleEditionResponse(surahId: Int, jsonString: String): QuranSurahContent? {
        return try {
            val root = JSONObject(jsonString)
            if (root.optInt("code") != 200) return null
            val data = root.optJSONObject("data") ?: return null
            val arAyahs = data.optJSONArray("ayahs") ?: return null
            val list = mutableListOf<QuranAyah>()
            for (i in 0 until arAyahs.length()) {
                val arObj = arAyahs.getJSONObject(i)
                val number = arObj.optInt("numberInSurah", i + 1)
                var arText = arObj.optString("text", "").trim()
                if (surahId != 1 && surahId != 9 && number == 1) {
                    arText = stripLeadingBismillah(arText)
                }
                list.add(QuranAyah(number, arText, ""))
            }
            QuranSurahContent(surahId = surahId, ayahs = list, isFromCache = false)
        } catch (e: Exception) {
            Log.w(TAG, "Failed parsing single edition JSON: ${e.message}")
            null
        }
    }

    private fun parseCdnResponse(surahId: Int, jsonString: String): QuranSurahContent? {
        return try {
            val root = JSONObject(jsonString)
            val chapters = root.optJSONArray("chapter") ?: return null
            val list = mutableListOf<QuranAyah>()
            for (i in 0 until chapters.length()) {
                val obj = chapters.getJSONObject(i)
                val number = obj.optInt("verse", i + 1)
                var arText = obj.optString("text", "").trim()
                if (surahId != 1 && surahId != 9 && number == 1) {
                    arText = stripLeadingBismillah(arText)
                }
                list.add(QuranAyah(number, arText, ""))
            }
            QuranSurahContent(surahId = surahId, ayahs = list, isFromCache = false)
        } catch (e: Exception) {
            Log.w(TAG, "Failed parsing CDN JSON: ${e.message}")
            null
        }
    }

    private fun saveCache(file: File, content: QuranSurahContent) {
        try {
            val arr = JSONArray()
            content.ayahs.forEach { ayah ->
                val obj = JSONObject()
                obj.put("n", ayah.numberInSurah)
                obj.put("ar", ayah.arabicText)
                obj.put("en", ayah.englishText)
                arr.put(obj)
            }
            val root = JSONObject()
            root.put("surahId", content.surahId)
            root.put("ayahs", arr)
            file.writeText(root.toString())
        } catch (e: Exception) {
            Log.w(TAG, "Failed saving surah cache: ${e.message}")
        }
    }

    private fun parseCachedJson(surahId: Int, json: String): QuranSurahContent? {
        return try {
            val root = JSONObject(json)
            val arr = root.optJSONArray("ayahs") ?: return null
            val list = mutableListOf<QuranAyah>()
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    QuranAyah(
                        numberInSurah = obj.optInt("n", i + 1),
                        arabicText = obj.optString("ar", ""),
                        englishText = obj.optString("en", "")
                    )
                )
            }
            if (list.isEmpty()) null else QuranSurahContent(surahId, list, isFromCache = true)
        } catch (_: Exception) {
            null
        }
    }

    private fun stripLeadingBismillah(text: String): String {
        val cleaned = text.removePrefix("\uFEFF").trimStart()
        val prefixes = listOf(
            "بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ",
            "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
            "بِسۡمِ ٱللَّهِ ٱلرَّحۡمَـٰنِ ٱلرَّحِیمِ",
            "بسم الله الرحمن الرحيم"
        )
        for (prefix in prefixes) {
            if (cleaned.startsWith(prefix) && cleaned.length > prefix.length) {
                return cleaned.removePrefix(prefix).trimStart()
            }
        }
        // Fallback: check the first 4 words if they clearly start with Bismillah (handles slight Uthmani diacritic variance)
        val tokens = cleaned.split(Regex("\\s+"))
        if (tokens.size > 4) {
            val t0 = normalizeSimple(tokens[0])
            val t1 = normalizeSimple(tokens[1])
            val t2 = normalizeSimple(tokens[2])
            val t3 = normalizeSimple(tokens[3])
            if (t0 == "بسم" && t1.contains("الله") && t2.contains("رحم") && t3.contains("رحيم")) {
                return tokens.drop(4).joinToString(" ").trimStart()
            }
        }
        return cleaned
    }

    private fun normalizeSimple(s: String): String {
        return s.replace(Regex("[\\u064B-\\u065F\\u0670\\u06D6-\\u06ED\\u0640]"), "")
            .replace('ٱ', 'ا')
            .replace('أ', 'ا')
            .replace('إ', 'ا')
            .replace('آ', 'ا')
            .replace('ى', 'ي')
            .replace('ی', 'ي')
    }

    private fun bundledFallback(surahId: Int): QuranSurahContent? {
        return when (surahId) {
            1 -> QuranSurahContent(
                surahId = 1,
                ayahs = listOf(
                    QuranAyah(1, "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", "In the name of Allah, the Entirely Merciful, the Especially Merciful."),
                    QuranAyah(2, "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ", "[All] praise is [due] to Allah, Lord of the worlds -"),
                    QuranAyah(3, "الرَّحْمَٰنِ الرَّحِيمِ", "The Entirely Merciful, the Especially Merciful,"),
                    QuranAyah(4, "مَالِكِ يَوْمِ الدِّينِ", "Sovereign of the Day of Recompense."),
                    QuranAyah(5, "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", "It is You we worship and You we ask for help."),
                    QuranAyah(6, "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ", "Guide us to the straight path -"),
                    QuranAyah(7, "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ", "The path of those upon whom You have bestowed favor, not of those who have evoked [Your] anger or of those who are astray.")
                ),
                isFromCache = true
            )
            112 -> QuranSurahContent(
                surahId = 112,
                ayahs = listOf(
                    QuranAyah(1, "قُلْ هُوَ اللَّهُ أَحَدٌ", "Say, He is Allah, [who is] One,"),
                    QuranAyah(2, "اللَّهُ الصَّمَدُ", "Allah, the Eternal Refuge."),
                    QuranAyah(3, "لَمْ يَلِدْ وَلَمْ يُولَدْ", "He neither begets nor is born,"),
                    QuranAyah(4, "وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ", "Nor is there to Him any equivalent.")
                ),
                isFromCache = true
            )
            113 -> QuranSurahContent(
                surahId = 113,
                ayahs = listOf(
                    QuranAyah(1, "قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ", "Say, I seek refuge in the Lord of daybreak"),
                    QuranAyah(2, "مِن شَرِّ مَا خَلَقَ", "From the evil of that which He created"),
                    QuranAyah(3, "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ", "And from the evil of darkness when it settles"),
                    QuranAyah(4, "وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ", "And from the evil of the blowers in knots"),
                    QuranAyah(5, "وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ", "And from the evil of an envier when he envies.")
                ),
                isFromCache = true
            )
            114 -> QuranSurahContent(
                surahId = 114,
                ayahs = listOf(
                    QuranAyah(1, "قُلْ أَعُوذُ بِرَبِّ النَّاسِ", "Say, I seek refuge in the Lord of mankind,"),
                    QuranAyah(2, "مَلِكِ النَّاسِ", "The Sovereign of mankind,"),
                    QuranAyah(3, "إِلَٰهِ النَّاسِ", "The God of mankind,"),
                    QuranAyah(4, "مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ", "From the evil of the retreating whisperer -"),
                    QuranAyah(5, "الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ", "Who whispers [evil] into the breasts of mankind -"),
                    QuranAyah(6, "مِنَ الْجِنَّةِ وَالنَّاسِ", "From among the jinn and mankind.")
                ),
                isFromCache = true
            )
            else -> null
        }
    }
}
