package com.example.data

data class SurahInfo(
    val id: Int,
    val nameAr: String,
    val englishName: String,
    val englishMeaning: String,
    val isMeccan: Boolean,
    val ayahCount: Int,
    val juz: Int
) {
    val revelationTypeAr: String get() = if (isMeccan) "مكية" else "مدنية"
    val revelationTypeEn: String get() = if (isMeccan) "Meccan" else "Medinan"
    val revelationTypeFr: String get() = if (isMeccan) "Mecquoise" else "Médinoise"
}

data class QuranReciter(
    val id: String,
    val nameAr: String,
    val nameEn: String,
    val nameFr: String,
    val baseUrl: String,
    val fallbackBaseUrl: String? = null
) {
    fun audioUrlForSurah(surahId: Int): String {
        val padded = surahId.toString().padStart(3, '0')
        return "$baseUrl$padded.mp3"
    }

    fun fallbackAudioUrlForSurah(surahId: Int): String? {
        return fallbackBaseUrl?.let { "$it$surahId.mp3" }
    }
}

data class QuranAyah(
    val numberInSurah: Int,
    val arabicText: String,
    val englishText: String = ""
)

data class QuranSurahContent(
    val surahId: Int,
    val ayahs: List<QuranAyah>,
    val isFromCache: Boolean = false
)

object QuranCatalog {
    val reciters = listOf(
        QuranReciter(
            id = "alafasy",
            nameAr = "مشاري راشد العفاسي",
            nameEn = "Mishary Rashid Alafasy",
            nameFr = "Mishary Rashid Alafasy",
            baseUrl = "https://server8.mp3quran.net/afs/",
            fallbackBaseUrl = "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/"
        ),
        QuranReciter(
            id = "basit",
            nameAr = "عبد الباسط عبد الصمد",
            nameEn = "Abdul Basit Abdul Samad",
            nameFr = "Abdul Basit Abdul Samad",
            baseUrl = "https://server7.mp3quran.net/basit/"
        ),
        QuranReciter(
            id = "maher",
            nameAr = "ماهر المعيقلي",
            nameEn = "Maher Al-Muaiqly",
            nameFr = "Maher Al-Muaiqly",
            baseUrl = "https://server12.mp3quran.net/maher/"
        ),
        QuranReciter(
            id = "ghamdi",
            nameAr = "سعد الغامدي",
            nameEn = "Saad Al-Ghamdi",
            nameFr = "Saad Al-Ghamdi",
            baseUrl = "https://server7.mp3quran.net/s_gmd/"
        ),
        QuranReciter(
            id = "sudais",
            nameAr = "عبد الرحمن السديس",
            nameEn = "Abdul Rahman Al-Sudais",
            nameFr = "Abdul Rahman Al-Sudais",
            baseUrl = "https://server11.mp3quran.net/sds/"
        ),
        QuranReciter(
            id = "husary",
            nameAr = "محمود خليل الحصري",
            nameEn = "Mahmoud Khalil Al-Husary",
            nameFr = "Mahmoud Khalil Al-Husary",
            baseUrl = "https://server13.mp3quran.net/husr/"
        )
    )

    val allSurahs: List<SurahInfo> = listOf(
        SurahInfo(1, "الفاتحة", "Al-Fatihah", "The Opening", true, 7, 1),
        SurahInfo(2, "البقرة", "Al-Baqarah", "The Cow", false, 286, 1),
        SurahInfo(3, "آل عمران", "Ali 'Imran", "Family of Imran", false, 200, 3),
        SurahInfo(4, "النساء", "An-Nisa", "The Women", false, 176, 4),
        SurahInfo(5, "المائدة", "Al-Ma'idah", "The Table Spread", false, 120, 6),
        SurahInfo(6, "الأنعام", "Al-An'am", "The Cattle", true, 165, 7),
        SurahInfo(7, "الأعراف", "Al-A'raf", "The Heights", true, 206, 8),
        SurahInfo(8, "الأنفال", "Al-Anfal", "The Spoils of War", false, 75, 9),
        SurahInfo(9, "التوبة", "At-Tawbah", "The Repentance", false, 129, 10),
        SurahInfo(10, "يونس", "Yunus", "Jonah", true, 109, 11),
        SurahInfo(11, "هود", "Hud", "Hud", true, 123, 11),
        SurahInfo(12, "يوسف", "Yusuf", "Joseph", true, 111, 12),
        SurahInfo(13, "الرعد", "Ar-Ra'd", "The Thunder", false, 43, 13),
        SurahInfo(14, "إبراهيم", "Ibrahim", "Abraham", true, 52, 13),
        SurahInfo(15, "الحجر", "Al-Hijr", "The Rocky Tract", true, 99, 14),
        SurahInfo(16, "النحل", "An-Nahl", "The Bee", true, 128, 14),
        SurahInfo(17, "الإسراء", "Al-Isra", "The Night Journey", true, 111, 15),
        SurahInfo(18, "الكهف", "Al-Kahf", "The Cave", true, 110, 15),
        SurahInfo(19, "مريم", "Maryam", "Mary", true, 98, 16),
        SurahInfo(20, "طه", "Ta-Ha", "Ta-Ha", true, 135, 16),
        SurahInfo(21, "الأنبياء", "Al-Anbiya", "The Prophets", true, 112, 17),
        SurahInfo(22, "الحج", "Al-Hajj", "The Pilgrimage", false, 78, 17),
        SurahInfo(23, "المؤمنون", "Al-Mu'minun", "The Believers", true, 118, 18),
        SurahInfo(24, "النور", "An-Nur", "The Light", false, 64, 18),
        SurahInfo(25, "الفرقان", "Al-Furqan", "The Criterion", true, 77, 18),
        SurahInfo(26, "الشعراء", "Ash-Shu'ara", "The Poets", true, 227, 19),
        SurahInfo(27, "النمل", "An-Naml", "The Ant", true, 93, 19),
        SurahInfo(28, "القصص", "Al-Qasas", "The Stories", true, 88, 20),
        SurahInfo(29, "العنكبوت", "Al-'Ankabut", "The Spider", true, 69, 20),
        SurahInfo(30, "الروم", "Ar-Rum", "The Romans", true, 60, 21),
        SurahInfo(31, "لقمان", "Luqman", "Luqman", true, 34, 21),
        SurahInfo(32, "السجدة", "As-Sajdah", "The Prostration", true, 30, 21),
        SurahInfo(33, "الأحزاب", "Al-Ahzab", "The Combined Forces", false, 73, 21),
        SurahInfo(34, "سبأ", "Saba", "Sheba", true, 54, 22),
        SurahInfo(35, "فاطر", "Fatir", "Originator", true, 45, 22),
        SurahInfo(36, "يس", "Ya-Sin", "Ya-Sin", true, 83, 22),
        SurahInfo(37, "الصافات", "As-Saffat", "Those Who Set the Ranks", true, 182, 23),
        SurahInfo(38, "ص", "Sad", "The Letter Sad", true, 88, 23),
        SurahInfo(39, "الزمر", "Az-Zumar", "The Troops", true, 75, 23),
        SurahInfo(40, "غافر", "Ghafir", "The Forgiver", true, 85, 24),
        SurahInfo(41, "فصلت", "Fussilat", "Explained in Detail", true, 54, 24),
        SurahInfo(42, "الشورى", "Ash-Shuraa", "The Consultation", true, 53, 25),
        SurahInfo(43, "الزخرف", "Az-Zukhruf", "The Ornaments of Gold", true, 89, 25),
        SurahInfo(44, "الدخان", "Ad-Dukhan", "The Smoke", true, 59, 25),
        SurahInfo(45, "الجاثية", "Al-Jathiyah", "The Crouching", true, 37, 25),
        SurahInfo(46, "الأحقاف", "Al-Ahqaf", "The Wind-Curved Sandhills", true, 35, 26),
        SurahInfo(47, "محمد", "Muhammad", "Muhammad", false, 38, 26),
        SurahInfo(48, "الفتح", "Al-Fath", "The Victory", false, 29, 26),
        SurahInfo(49, "الحجرات", "Al-Hujurat", "The Rooms", false, 18, 26),
        SurahInfo(50, "ق", "Qaf", "The Letter Qaf", true, 45, 26),
        SurahInfo(51, "الذاريات", "Adh-Dhariyat", "The Winnowing Winds", true, 60, 26),
        SurahInfo(52, "الطور", "At-Tur", "The Mount", true, 49, 27),
        SurahInfo(53, "النجم", "An-Najm", "The Star", true, 62, 27),
        SurahInfo(54, "القمر", "Al-Qamar", "The Moon", true, 55, 27),
        SurahInfo(55, "الرحمن", "Ar-Rahman", "The Beneficent", false, 78, 27),
        SurahInfo(56, "الواقعة", "Al-Waqi'ah", "The Inevitable", true, 96, 27),
        SurahInfo(57, "الحديد", "Al-Hadid", "The Iron", false, 29, 27),
        SurahInfo(58, "المجادلة", "Al-Mujadila", "The Pleading Woman", false, 22, 28),
        SurahInfo(59, "الحشر", "Al-Hashr", "The Exile", false, 24, 28),
        SurahInfo(60, "الممتحنة", "Al-Mumtahanah", "She That Is to Be Examined", false, 13, 28),
        SurahInfo(61, "الصف", "As-Saf", "The Ranks", false, 14, 28),
        SurahInfo(62, "الجمعة", "Al-Jumu'ah", "The Congregation", false, 11, 28),
        SurahInfo(63, "المنافقون", "Al-Munafiqun", "The Hypocrites", false, 11, 28),
        SurahInfo(64, "التغابن", "At-Taghabun", "The Mutual Disillusion", false, 18, 28),
        SurahInfo(65, "الطلاق", "At-Talaq", "The Divorce", false, 12, 28),
        SurahInfo(66, "التحريم", "At-Tahrim", "The Prohibition", false, 12, 28),
        SurahInfo(67, "الملك", "Al-Mulk", "The Sovereignty", true, 30, 29),
        SurahInfo(68, "القلم", "Al-Qalam", "The Pen", true, 52, 29),
        SurahInfo(69, "الحاقة", "Al-Haqqah", "The Reality", true, 52, 29),
        SurahInfo(70, "المعارج", "Al-Ma'arij", "The Ascending Stairways", true, 44, 29),
        SurahInfo(71, "نوح", "Nuh", "Noah", true, 28, 29),
        SurahInfo(72, "الجن", "Al-Jinn", "The Jinn", true, 28, 29),
        SurahInfo(73, "المزمل", "Al-Muzzammil", "The Enshrouded One", true, 20, 29),
        SurahInfo(74, "المدثر", "Al-Muddaththir", "The Cloaked One", true, 56, 29),
        SurahInfo(75, "القيامة", "Al-Qiyamah", "The Resurrection", true, 40, 29),
        SurahInfo(76, "الإنسان", "Al-Insan", "The Man", false, 31, 29),
        SurahInfo(77, "المرسلات", "Al-Mursalat", "The Emissaries", true, 50, 29),
        SurahInfo(78, "النبأ", "An-Naba", "The Tidings", true, 40, 30),
        SurahInfo(79, "النازعات", "An-Nazi'at", "Those Who Drag Forth", true, 46, 30),
        SurahInfo(80, "عبس", "'Abasa", "He Frowned", true, 42, 30),
        SurahInfo(81, "التكوير", "At-Takwir", "The Overthrowing", true, 29, 30),
        SurahInfo(82, "الانفطار", "Al-Infitar", "The Cleaving", true, 19, 30),
        SurahInfo(83, "المطففين", "Al-Mutaffifin", "The Defrauding", true, 36, 30),
        SurahInfo(84, "الانشقاق", "Al-Inshiqaq", "The Sundering", true, 25, 30),
        SurahInfo(85, "البروج", "Al-Buruj", "The Mansions of the Stars", true, 22, 30),
        SurahInfo(86, "الطارق", "At-Tariq", "The Morning Star", true, 17, 30),
        SurahInfo(87, "الأعلى", "Al-A'la", "The Most High", true, 19, 30),
        SurahInfo(88, "الغاشية", "Al-Ghashiyah", "The Overwhelming", true, 26, 30),
        SurahInfo(89, "الفجر", "Al-Fajr", "The Dawn", true, 30, 30),
        SurahInfo(90, "البلد", "Al-Balad", "The City", true, 20, 30),
        SurahInfo(91, "الشمس", "Ash-Shams", "The Sun", true, 15, 30),
        SurahInfo(92, "الليل", "Al-Layl", "The Night", true, 21, 30),
        SurahInfo(93, "الضحى", "Ad-Duhaa", "The Morning Hours", true, 11, 30),
        SurahInfo(94, "الشرح", "Ash-Sharh", "The Relief", true, 8, 30),
        SurahInfo(95, "التين", "At-Tin", "The Fig", true, 8, 30),
        SurahInfo(96, "العلق", "Al-'Alaq", "The Clot", true, 19, 30),
        SurahInfo(97, "القدر", "Al-Qadr", "The Power", true, 5, 30),
        SurahInfo(98, "البينة", "Al-Bayyinah", "The Clear Proof", false, 8, 30),
        SurahInfo(99, "الزلزلة", "Az-Zalzalah", "The Earthquake", false, 8, 30),
        SurahInfo(100, "العاديات", "Al-'Adiyat", "The Courser", true, 11, 30),
        SurahInfo(101, "القارعة", "Al-Qari'ah", "The Calamity", true, 11, 30),
        SurahInfo(102, "التكاثر", "At-Takathur", "The Rivalry in World Increase", true, 8, 30),
        SurahInfo(103, "العصر", "Al-'Asr", "The Declining Day", true, 3, 30),
        SurahInfo(104, "الهمزة", "Al-Humazah", "The Traducer", true, 9, 30),
        SurahInfo(105, "الفيل", "Al-Fil", "The Elephant", true, 5, 30),
        SurahInfo(106, "قريش", "Quraysh", "Quraysh", true, 4, 30),
        SurahInfo(107, "الماعون", "Al-Ma'un", "The Small Kindnesses", true, 7, 30),
        SurahInfo(108, "الكوثر", "Al-Kawthar", "The Abundance", true, 3, 30),
        SurahInfo(109, "الكافرون", "Al-Kafirun", "The Disbelievers", true, 6, 30),
        SurahInfo(110, "النصر", "An-Nasr", "The Divine Support", false, 3, 30),
        SurahInfo(111, "المسد", "Al-Masad", "The Palm Fiber", true, 5, 30),
        SurahInfo(112, "الإخلاص", "Al-Ikhlas", "The Sincerity", true, 4, 30),
        SurahInfo(113, "الفلق", "Al-Falaq", "The Daybreak", true, 5, 30),
        SurahInfo(114, "الناس", "An-Nas", "Mankind", true, 6, 30)
    )

    fun findSurah(id: Int): SurahInfo? = allSurahs.firstOrNull { it.id == id }
    fun findReciter(id: String): QuranReciter = reciters.firstOrNull { it.id == id } ?: reciters.first()

    /**
     * Converts Western digits to Arabic-Indic numerals for authentic Quran verse markers.
     */
    fun toArabicIndic(number: Int): String {
        val map = charArrayOf('٠', '١', '٢', '٣', '٤', '٥', '٦', '٧', '٨', '٩')
        return number.toString().map { ch ->
            if (ch in '0'..'9') map[ch - '0'] else ch
        }.joinToString("")
    }
}
