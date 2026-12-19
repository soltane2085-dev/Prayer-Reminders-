package com.example.data

data class AzkarItem(
    val text: String,
    val translation: String = "",
    val count: Int = 1,
    val benefit: String = "",
    val source: String = ""
)

data class AzkarCategory(
    val id: String,
    val titleAr: String,
    val titleEn: String,
    val titleFr: String,
    val group: String, // "daily", "worship", "life", "dua"
    val iconName: String,
    val items: List<AzkarItem>
)

data class TasbihPhrase(
    val id: String,
    val arabic: String,
    val translation: String,
    val defaultTarget: Int
)

object AzkarLibrary {
    val tasbihPhrases = listOf(
        TasbihPhrase("subhanallah", "سُبْحَانَ اللَّهِ", "Glory be to Allah", 33),
        TasbihPhrase("alhamdulillah", "الْحَمْدُ لِلَّهِ", "All praise is due to Allah", 33),
        TasbihPhrase("allahuakbar", "اللَّهُ أَكْبَرُ", "Allah is the Greatest", 33),
        TasbihPhrase("tahlil", "لَا إِلَٰهَ إِلَّا اللَّهُ", "There is no deity worthy of worship except Allah", 100),
        TasbihPhrase("subhan_bihamdih", "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ", "Glory be to Allah and praise Him", 100),
        TasbihPhrase("istighfar", "أَسْتَغْفِرُ اللَّهَ الْعَظِيمَ", "I seek forgiveness from Allah the Almighty", 100),
        TasbihPhrase("hawqala", "لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ", "There is no power nor strength except with Allah", 33),
        TasbihPhrase("salawat", "اللَّهُمَّ صَلِّ وَسَلِّمْ عَلَى نَبِيِّنَا مُحَمَّدٍ", "O Allah, send peace and blessings upon Prophet Muhammad", 100)
    )

    val categories: List<AzkarCategory> by lazy {
        AzkarDailyData.categories + AzkarLifeData.categories
    }

    val totalAzkarCount: Int by lazy {
        categories.sumOf { it.items.size }
    }

    fun findCategory(id: String): AzkarCategory? = categories.firstOrNull { it.id == id }
}
