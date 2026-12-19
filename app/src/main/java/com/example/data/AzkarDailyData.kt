package com.example.data

object AzkarDailyData {
    private const val AYAT_AL_KURSI =
        "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ ۚ لَّهُ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ ۗ مَن ذَا الَّذِي يَشْفَعُ عِندَهُ إِلَّا بِإِذْنِهِ ۚ يَعْلَمُ مَا بَيْنَ أَيْدِيهِمْ وَمَا خَلْفَهُمْ ۖ وَلَا يُحِيطُونَ بِشَيْءٍ مِّنْ عِلْمِهِ إِلَّا بِمَا شَاءَ ۚ وَسِعَ كُرْسِيُّهُ السَّمَاوَاتِ وَالْأَرْضَ ۖ وَلَا يَئُودُهُ حِفْظُهُمَا ۚ وَهُوَ الْعَلِيُّ الْعَظِيمُ."

    private const val SURAH_IKHLAS =
        "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ ﴿﴾ قُلْ هُوَ اللَّهُ أَحَدٌ ﴿١﴾ اللَّهُ الصَّمَدُ ﴿٢﴾ لَمْ يَلِدْ وَلَمْ يُولَدْ ﴿٣﴾ وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ ﴿٤﴾"

    private const val SURAH_FALAQ =
        "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ ﴿﴾ قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ ﴿١﴾ مِن شَرِّ مَا خَلَقَ ﴿٢﴾ وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ ﴿٣﴾ وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ ﴿٤﴾ وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ ﴿٥﴾"

    private const val SURAH_NAS =
        "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ ﴿﴾ قُلْ أَعُوذُ بِرَبِّ النَّاسِ ﴿١﴾ مَلِكِ النَّاسِ ﴿٢﴾ إِلَٰهِ النَّاسِ ﴿٣﴾ مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ ﴿٤﴾ الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ ﴿٥﴾ مِنَ الْجِنَّةِ وَالنَّاسِ ﴿٦﴾"

    private const val SAYYID_AL_ISTIGHFAR =
        "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَهَ إِلَّا أَنْتَ، خَلَقْتَنِي وَأَنَا عَبْدُكَ، وَأَنَا عَلَى عَهْدِكَ وَوَعْدِكَ مَا اسْتَطَعْتُ، أَعُوذُ بِكَ مِنْ شَرِّ مَا صَنَعْتُ، أَبُوءُ لَكَ بِنِعْمَتِكَ عَلَيَّ، وَأَبُوءُ بِذَنْبِي فَاغْفِرْ لِي فَإِنَّهُ لَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ."

    val categories: List<AzkarCategory> = listOf(
        AzkarCategory(
            id = "sabah",
            titleAr = "أذكار الصباح",
            titleEn = "Morning Azkar",
            titleFr = "Invocations du matin",
            group = "daily",
            iconName = "WbSunny",
            items = listOf(
                AzkarItem(
                    text = AYAT_AL_KURSI,
                    translation = "Ayat Al-Kursi: Allah - there is no deity except Him, the Ever-Living, the Sustainer of all existence...",
                    count = 1,
                    benefit = "من قالها حين يصبح أُجير من الجن حتى يمسي.",
                    source = "سورة البقرة: 255"
                ),
                AzkarItem(
                    text = SURAH_IKHLAS,
                    translation = "Surah Al-Ikhlas",
                    count = 3,
                    benefit = "من قالها ثلاث مرات حين يصبح وحين يمسي كفته من كل شيء.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = SURAH_FALAQ,
                    translation = "Surah Al-Falaq",
                    count = 3,
                    benefit = "مع المعوذات تكفي المسلم من كل شر بإذن الله.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = SURAH_NAS,
                    translation = "Surah An-Nas",
                    count = 3,
                    benefit = "حفظ من الوسواس والشرور طوال اليوم.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = "أَصْبَحْنَا وَأَصْبَحَ الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، رَبِّ أَسْأَلُكَ خَيْرَ مَا فِي هَذَا الْيَوْمِ وَخَيْرَ مَا بَعْدَهُ، وَأَعُوذُ بِكَ مِنْ شَرِّ مَا فِي هَذَا الْيَوْمِ وَشَرِّ مَا بَعْدَهُ، رَبِّ أَعُوذُ بِكَ مِنَ الْكَسَلِ وَسُوءِ الْكِبَرِ، رَبِّ أَعُوذُ بِكَ مِنْ عَذَابٍ فِي النَّارِ وَعَذَابٍ فِي الْقَبْرِ.",
                    translation = "We have reached the morning and at this very time all sovereignty belongs to Allah...",
                    count = 1,
                    benefit = "الاستفتاح بالتوحيد وسؤال خير اليوم والاستعاذة من شره.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ بِكَ أَصْبَحْنَا، وَبِكَ أَمْسَيْنَا، وَبِكَ نَحْيَا، وَبِكَ نَمُوتُ، وَإِلَيْكَ النُّشُورُ.",
                    translation = "O Allah, by Your leave we have reached the morning and by Your leave we have reached the evening...",
                    count = 1,
                    benefit = "تجديد التوكل على الله في بداية اليوم.",
                    source = "رواه الترمذي"
                ),
                AzkarItem(
                    text = SAYYID_AL_ISTIGHFAR,
                    translation = "Sayyid al-Istighfar: O Allah, You are my Lord, none has the right to be worshipped except You...",
                    count = 1,
                    benefit = "من قالها موقناً بها حين يصبح فمات من يومه دخل الجنة.",
                    source = "رواه البخاري"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ إِنِّي أَصْبَحْتُ أُشْهِدُكَ، وَأُشْهِدُ حَمَلَةَ عَرْشِكَ، وَمَلَائِكَتَكَ، وَجَمِيعَ خَلْقِكَ، أَنَّكَ أَنْتَ اللَّهُ لَا إِلَهَ إِلَّا أَنْتَ وَحْدَكَ لَا شَرِيكَ لَكَ، وَأَنَّ مُحَمَّدًا عَبْدُكَ وَرَسُولُكَ.",
                    translation = "O Allah, verily I have reached the morning and call on You, the bearers of Your Throne...",
                    count = 4,
                    benefit = "من قالها أربع مرات حين يصبح أعتقه الله من النار.",
                    source = "رواه أبو داود"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ مَا أَصْبَحَ بِي مِنْ نِعْمَةٍ أَوْ بِأَحَدٍ مِنْ خَلْقِكَ فَمِنْكَ وَحْدَكَ لَا شَرِيكَ لَكَ، فَلَكَ الْحَمْدُ وَلَكَ الشُّكْرُ.",
                    translation = "O Allah, whatever blessing has been received by me or anyone of Your creation is from You alone...",
                    count = 1,
                    benefit = "من قالها حين يصبح فقد أدى شكر يومه.",
                    source = "رواه أبو داود"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ عَافِنِي فِي بَدَنِي، اللَّهُمَّ عَافِنِي فِي سَمْعِي، اللَّهُمَّ عَافِنِي فِي بَصَرِي، لَا إِلَهَ إِلَّا أَنْتَ. اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْكُفْرِ وَالْفَقْرِ، وَأَعُوذُ بِكَ مِنْ عَذَابِ الْقَبْرِ، لَا إِلَهَ إِلَّا أَنْتَ.",
                    translation = "O Allah, grant my body health, grant my hearing health, grant my sight health...",
                    count = 3,
                    benefit = "سؤال العافية الشاملة في الدين والدنيا والبدن.",
                    source = "رواه أبو داود"
                ),
                AzkarItem(
                    text = "حَسْبِيَ اللَّهُ لَا إِلَهَ إِلَّا هُوَ عَلَيْهِ تَوَكَّلْتُ وَهُوَ رَبُّ الْعَرْشِ الْعَظِيمِ.",
                    translation = "Allah is sufficient for me; there is no deity except Him. On Him I have relied...",
                    count = 7,
                    benefit = "من قالها سبع مرات حين يصبح وحين يمسي كفاه الله ما أهمه.",
                    source = "رواه أبو داود"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَفْوَ وَالْعَافِيَةَ فِي الدُّنْيَا وَالْآخِرَةِ، اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَفْوَ وَالْعَافِيَةَ فِي دِينِي وَدُنْيَايَ وَأَهْلِي وَمَالِي، اللَّهُمَّ اسْتُرْ عَوْرَاتِي وَآمِنْ رَوْعَاتِي، اللَّهُمَّ احْفَظْنِي مِنْ بَيْنِ يَدَيَّ وَمِنْ خَلْفِي وَعَنْ يَمِينِي وَعَنْ شِمَالِي وَمِنْ فَوْقِي، وَأَعُوذُ بِعَظَمَتِكَ أَنْ أُغْتَالَ مِنْ تَحْتِي.",
                    translation = "O Allah, I ask You for pardon and well-being in this life and the next...",
                    count = 1,
                    benefit = "دعاء جامع للحفظ من جميع الجهات في الدنيا والآخرة.",
                    source = "رواه أبو داود وابن ماجه"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ عَالِمَ الْغَيْبِ وَالشَّهَادَةِ، فَاطِرَ السَّمَاوَاتِ وَالْأَرْضِ، رَبَّ كُلِّ شَيْءٍ وَمَلِيكَهُ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا أَنْتَ، أَعُوذُ بِكَ مِنْ شَرِّ نَفْسِي، وَمِنْ شَرِّ الشَّيْطَانِ وَشِرْكِهِ، وَأَنْ أَقْتَرِفَ عَلَى نَفْسِي سُوءًا أَوْ أَجُرَّهُ إِلَى مُسْلِمٍ.",
                    translation = "O Allah, Knower of the unseen and the seen, Creator of the heavens and the earth...",
                    count = 1,
                    benefit = "وقاية من شر النفس والشيطان وإيذاء الآخرين.",
                    source = "رواه الترمذي وأبو داود"
                ),
                AzkarItem(
                    text = "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ.",
                    translation = "In the name of Allah with Whose name nothing is harmed on earth nor in the heavens...",
                    count = 3,
                    benefit = "من قالها ثلاث مرات لم يضره شيء بإذن الله.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = "رَضِيتُ بِاللَّهِ رَبًّا، وَبِالْإِسْلَامِ دِينًا، وَبِمُحَمَّدٍ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ نَبِيًّا.",
                    translation = "I am pleased with Allah as my Lord, with Islam as my religion, and with Muhammad as my Prophet.",
                    count = 3,
                    benefit = "كان حقاً على الله أن يرضيه يوم القيامة.",
                    source = "رواه أحمد وأبو داود"
                ),
                AzkarItem(
                    text = "يَا حَيُّ يَا قَيُّومُ بِرَحْمَتِكَ أَسْتَغِيثُ، أَصْلِحْ لِي شَأْنِي كُلَّهُ، وَلَا تَكِلْنِي إِلَى نَفْسِي طَرْفَةَ عَيْنٍ.",
                    translation = "O Ever-Living, O Sustainer, in Your mercy I seek relief; rectify for me all of my affairs...",
                    count = 1,
                    benefit = "التبرؤ من الحول والقوة واللجوء إلى رحمة الله وتوفيقه.",
                    source = "رواه الحاكم والنسائي"
                ),
                AzkarItem(
                    text = "أَصْبَحْنَا عَلَى فِطْرَةِ الْإِسْلَامِ، وَعَلَى كَلِمَةِ الْإِخْلَاصِ، وَعَلَى دِينِ نَبِيِّنَا مُحَمَّدٍ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ، وَعَلَى مِلَّةِ أَبِينَا إِبْرَاهِيمَ حَنِيفًا مُسْلِمًا وَمَا كَانَ مِنَ الْمُشْرِكِينَ.",
                    translation = "We have reached the morning upon the natural religion of Islam and the word of sincere devotion...",
                    count = 1,
                    benefit = "تثبيت الفطرة والتوحيد الخالص كل صباح.",
                    source = "رواه أحمد"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ إِنِّي أَسْأَلُكَ عِلْمًا نَافِعًا، وَرِزْقًا طَيِّبًا، وَعَمَلًا مُتَقَبَّلًا.",
                    translation = "O Allah, I ask You for beneficial knowledge, wholesome provision, and deeds that are accepted.",
                    count = 1,
                    benefit = "يقال بعد السلام من صلاة الفجر في بداية اليوم.",
                    source = "رواه ابن ماجه"
                ),
                AzkarItem(
                    text = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ.",
                    translation = "None has the right to be worshipped except Allah alone, without partner...",
                    count = 10,
                    benefit = "كانت له عدل عشر رقاب وكتبت له مائة حسنة ومحيت مائة سيئة وكانت له حرزاً من الشيطان.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ، عَدَدَ خَلْقِهِ، وَرِضَا نَفْسِهِ، وَزِنَةَ عَرْشِهِ، وَمِدَادَ كَلِمَاتِهِ.",
                    translation = "Glory is to Allah and praise is to Him, by the multitude of His creation, by His Pleasure...",
                    count = 3,
                    benefit = "أعظم وزناً وأجراً من ذكر طويل في الصباح.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ.",
                    translation = "Glory is to Allah and praise is to Him.",
                    count = 100,
                    benefit = "حُطت خطاياه وإن كانت مثل زبد البحر.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "أَسْتَغْفِرُ اللَّهَ وَأَتُوبُ إِلَيْهِ.",
                    translation = "I seek the forgiveness of Allah and repent to Him.",
                    count = 100,
                    benefit = "من سنن النبي ﷺ في كل يوم.",
                    source = "رواه البخاري ومسلم"
                )
            )
        ),
        AzkarCategory(
            id = "masaa",
            titleAr = "أذكار المساء",
            titleEn = "Evening Azkar",
            titleFr = "Invocations du soir",
            group = "daily",
            iconName = "NightsStay",
            items = listOf(
                AzkarItem(
                    text = AYAT_AL_KURSI,
                    translation = "Ayat Al-Kursi",
                    count = 1,
                    benefit = "من قالها حين يمسي أُجير من الجن حتى يصبح.",
                    source = "سورة البقرة: 255"
                ),
                AzkarItem(
                    text = SURAH_IKHLAS,
                    translation = "Surah Al-Ikhlas",
                    count = 3,
                    benefit = "تكفيك من كل شيء بإذن الله.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = SURAH_FALAQ,
                    translation = "Surah Al-Falaq",
                    count = 3,
                    benefit = "حفظ ووقاية من كل شر في الليل.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = SURAH_NAS,
                    translation = "Surah An-Nas",
                    count = 3,
                    benefit = "تحصين من الوساوس والشرور.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = "أَمْسَيْنَا وَأَمْسَى الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، رَبِّ أَسْأَلُكَ خَيْرَ مَا فِي هَذِهِ اللَّيْلَةِ وَخَيْرَ مَا بَعْدَهَا، وَأَعُوذُ بِكَ مِنْ شَرِّ مَا فِي هَذِهِ اللَّيْلَةِ وَشَرِّ مَا بَعْدَهَا، رَبِّ أَعُوذُ بِكَ مِنَ الْكَسَلِ وَسُوءِ الْكِبَرِ، رَبِّ أَعُوذُ بِكَ مِنْ عَذَابٍ فِي النَّارِ وَعَذَابٍ فِي الْقَبْرِ.",
                    translation = "We have reached the evening and at this very time all sovereignty belongs to Allah...",
                    count = 1,
                    benefit = "سؤال خير الليلة والاستعاذة من شرها.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ بِكَ أَمْسَيْنَا، وَبِكَ أَصْبَحْنَا، وَبِكَ نَحْيَا، وَبِكَ نَمُوتُ، وَإِلَيْكَ الْمَصِيرُ.",
                    translation = "O Allah, by Your leave we have reached the evening and by Your leave we have reached the morning...",
                    count = 1,
                    benefit = "التوكل على الله عند دخول المساء.",
                    source = "رواه الترمذي"
                ),
                AzkarItem(
                    text = SAYYID_AL_ISTIGHFAR,
                    translation = "Sayyid al-Istighfar",
                    count = 1,
                    benefit = "من قالها موقناً بها حين يمسي فمات من ليلته دخل الجنة.",
                    source = "رواه البخاري"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ إِنِّي أَمْسَيْتُ أُشْهِدُكَ، وَأُشْهِدُ حَمَلَةَ عَرْشِكَ، وَمَلَائِكَتَكَ، وَجَمِيعَ خَلْقِكَ، أَنَّكَ أَنْتَ اللَّهُ لَا إِلَهَ إِلَّا أَنْتَ وَحْدَكَ لَا شَرِيكَ لَكَ، وَأَنَّ مُحَمَّدًا عَبْدُكَ وَرَسُولُكَ.",
                    translation = "O Allah, verily I have reached the evening and call on You and the bearers of Your Throne...",
                    count = 4,
                    benefit = "من قالها أربع مرات حين يمسي أعتقه الله من النار.",
                    source = "رواه أبو داود"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ مَا أَمْسَى بِي مِنْ نِعْمَةٍ أَوْ بِأَحَدٍ مِنْ خَلْقِكَ فَمِنْكَ وَحْدَكَ لَا شَرِيكَ لَكَ، فَلَكَ الْحَمْدُ وَلَكَ الشُّكْرُ.",
                    translation = "O Allah, whatever blessing has been received by me or anyone of Your creation is from You alone...",
                    count = 1,
                    benefit = "من قالها حين يمسي فقد أدى شكر ليلته.",
                    source = "رواه أبو داود"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ عَافِنِي فِي بَدَنِي، اللَّهُمَّ عَافِنِي فِي سَمْعِي، اللَّهُمَّ عَافِنِي فِي بَصَرِي، لَا إِلَهَ إِلَّا أَنْتَ. اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْكُفْرِ وَالْفَقْرِ، وَأَعُوذُ بِكَ مِنْ عَذَابِ الْقَبْرِ، لَا إِلَهَ إِلَّا أَنْتَ.",
                    translation = "O Allah, grant my body, hearing, and sight health...",
                    count = 3,
                    benefit = "حفظ العافية والوقاية من الكفر والفقر وعذاب القبر.",
                    source = "رواه أبو داود"
                ),
                AzkarItem(
                    text = "حَسْبِيَ اللَّهُ لَا إِلَهَ إِلَّا هُوَ عَلَيْهِ تَوَكَّلْتُ وَهُوَ رَبُّ الْعَرْشِ الْعَظِيمِ.",
                    translation = "Allah is sufficient for me...",
                    count = 7,
                    benefit = "كفاه الله ما أهمه من أمر الدنيا والآخرة.",
                    source = "رواه أبو داود"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَفْوَ وَالْعَافِيَةَ فِي الدُّنْيَا وَالْآخِرَةِ، اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَفْوَ وَالْعَافِيَةَ فِي دِينِي وَدُنْيَايَ وَأَهْلِي وَمَالِي، اللَّهُمَّ اسْتُرْ عَوْرَاتِي وَآمِنْ رَوْعَاتِي، اللَّهُمَّ احْفَظْنِي مِنْ بَيْنِ يَدَيَّ وَمِنْ خَلْفِي وَعَنْ يَمِينِي وَعَنْ شِمَالِي وَمِنْ فَوْقِي، وَأَعُوذُ بِعَظَمَتِكَ أَنْ أُغْتَالَ مِنْ تَحْتِي.",
                    translation = "O Allah, I ask You for pardon and well-being in this world and the Hereafter...",
                    count = 1,
                    benefit = "حفظ شامل من جميع الجهات في الليل.",
                    source = "رواه أبو داود وابن ماجه"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ عَالِمَ الْغَيْبِ وَالشَّهَادَةِ، فَاطِرَ السَّمَاوَاتِ وَالْأَرْضِ، رَبَّ كُلِّ شَيْءٍ وَمَلِيكَهُ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا أَنْتَ، أَعُوذُ بِكَ مِنْ شَرِّ نَفْسِي، وَمِنْ شَرِّ الشَّيْطَانِ وَشِرْكِهِ، وَأَنْ أَقْتَرِفَ عَلَى نَفْسِي سُوءًا أَوْ أَجُرَّهُ إِلَى مُسْلِمٍ.",
                    translation = "O Allah, Knower of the unseen and seen...",
                    count = 1,
                    benefit = "استعاذة عظيمة من شر النفس والشيطان.",
                    source = "رواه الترمذي وأبو داود"
                ),
                AzkarItem(
                    text = "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ.",
                    translation = "In the name of Allah, with Whose name nothing harms...",
                    count = 3,
                    benefit = "حفظ من كل ضرر ومكروه حتى الصباح.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = "رَضِيتُ بِاللَّهِ رَبًّا، وَبِالْإِسْلَامِ دِينًا، وَبِمُحَمَّدٍ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ نَبِيًّا.",
                    translation = "I am pleased with Allah as Lord, Islam as religion, and Muhammad as Prophet.",
                    count = 3,
                    benefit = "كان حقاً على الله أن يرضيه يوم القيامة.",
                    source = "رواه أحمد وأبو داود"
                ),
                AzkarItem(
                    text = "أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّاتِ مِنْ شَرِّ مَا خَلَقَ.",
                    translation = "I seek refuge in the perfect words of Allah from the evil of what He has created.",
                    count = 3,
                    benefit = "لم تضره حُمة أو أذى تلك الليلة.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "أَمْسَيْنَا عَلَى فِطْرَةِ الْإِسْلَامِ، وَعَلَى كَلِمَةِ الْإِخْلَاصِ، وَعَلَى دِينِ نَبِيِّنَا مُحَمَّدٍ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ، وَعَلَى مِلَّةِ أَبِينَا إِبْرَاهِيمَ حَنِيفًا مُسْلِمًا وَمَا كَانَ مِنَ الْمُشْرِكِينَ.",
                    translation = "We have reached the evening upon the fitrah of Islam...",
                    count = 1,
                    benefit = "الثبات على دين الفطرة والتوحيد.",
                    source = "رواه أحمد"
                ),
                AzkarItem(
                    text = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ.",
                    translation = "None has the right to be worshipped except Allah alone...",
                    count = 10,
                    benefit = "حرز من الشيطان وأجر عظيم.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ.",
                    translation = "Glory be to Allah and praise Him.",
                    count = 100,
                    benefit = "مغفرة الذنوب ومضاعفة الحسنات.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ صَلِّ وَسَلِّمْ عَلَى نَبِيِّنَا مُحَمَّدٍ.",
                    translation = "O Allah, send peace and blessings upon our Prophet Muhammad.",
                    count = 10,
                    benefit = "أدركته شفاعة النبي ﷺ يوم القيامة.",
                    source = "رواه الطبراني"
                )
            )
        ),
        AzkarCategory(
            id = "post_prayer",
            titleAr = "أذكار بعد الصلاة",
            titleEn = "Post-Prayer Azkar",
            titleFr = "Invocations après la prière",
            group = "daily",
            iconName = "TaskAlt",
            items = listOf(
                AzkarItem(
                    text = "أَسْتَغْفِرُ اللَّهَ.",
                    translation = "I seek forgiveness from Allah.",
                    count = 3,
                    benefit = "أول ما يقوله المصلي بعد السلام لجبر النقص في الصلاة.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ أَنْتَ السَّلَامُ وَمِنْكَ السَّلَامُ، تَبَارَكْتَ يَا ذَا الْجَلَالِ وَالْإِكْرَامِ.",
                    translation = "O Allah, You are Peace and from You comes peace; Blessed are You, O Possessor of majesty and honor.",
                    count = 1,
                    benefit = "الذكر الثابت بعد السلام مباشرة.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، اللَّهُمَّ لَا مَانِعَ لِمَا أَعْطَيْتَ، وَلَا مُعْطِيَ لِمَا مَنَعْتَ، وَلَا يَنْفَعُ ذَا الْجَدِّ مِنْكَ الْجَدُّ.",
                    translation = "None has the right to be worshipped but Allah alone... O Allah, none can withhold what You have given...",
                    count = 1,
                    benefit = "تعظيم الله والتسليم لقدره بعد كل صلاة مكتوبة.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ، لَا إِلَهَ إِلَّا اللَّهُ، وَلَا نَعْبُدُ إِلَّا إِيَّاهُ، لَهُ النِّعْمَةُ وَلَهُ الْفَضْلُ وَلَهُ الثَّنَاءُ الْحَسَنُ، لَا إِلَهَ إِلَّا اللَّهُ مُخْلِصِينَ لَهُ الدِّينَ وَلَوْ كَرِهَ الْكَافِرُونَ.",
                    translation = "There is no power nor strength except with Allah; we worship none but Him...",
                    count = 1,
                    benefit = "من الأذكار الجامعة للتوحيد دبر كل صلاة.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "سُبْحَانَ اللَّهِ.",
                    translation = "Glory be to Allah.",
                    count = 33,
                    benefit = "ثلاثاً وثلاثين دبر كل صلاة.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "الْحَمْدُ لِلَّهِ.",
                    translation = "Praise be to Allah.",
                    count = 33,
                    benefit = "ثلاثاً وثلاثين دبر كل صلاة.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "اللَّهُ أَكْبَرُ.",
                    translation = "Allah is the Greatest.",
                    count = 33,
                    benefit = "ثلاثاً وثلاثين دبر كل صلاة.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ.",
                    translation = "Completing the hundred with the declaration of Tawhid.",
                    count = 1,
                    benefit = "تمام المائة: غفرت خطاياه وإن كانت مثل زبد البحر.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = AYAT_AL_KURSI,
                    translation = "Ayat Al-Kursi",
                    count = 1,
                    benefit = "من قرأها دبر كل صلاة مكتوبة لم يمنعه من دخول الجنة إلا أن يموت.",
                    source = "رواه النسائي"
                ),
                AzkarItem(
                    text = "$SURAH_IKHLAS\n\n$SURAH_FALAQ\n\n$SURAH_NAS",
                    translation = "Recite Al-Ikhlas, Al-Falaq, and An-Nas (3 times after Fajr and Maghrib, once after other prayers).",
                    count = 1,
                    benefit = "تقرأ ثلاث مرات بعد الفجر والمغرب، ومرة بعد باقي الصلوات.",
                    source = "رواه أبو داود"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ أَعِنِّي عَلَى ذِكْرِكَ، وَشُكْرِكَ، وَحُسْنِ عِبَادَتِكَ.",
                    translation = "O Allah, help me to remember You, to give thanks to You, and to worship You in the best manner.",
                    count = 1,
                    benefit = "وصية النبي ﷺ لمعاذ بن جبل دبر كل صلاة.",
                    source = "رواه أبو داود والنسائي"
                )
            )
        ),
        AzkarCategory(
            id = "sleep",
            titleAr = "أذكار النوم",
            titleEn = "Sleep Azkar",
            titleFr = "Invocations avant de dormir",
            group = "daily",
            iconName = "Bedtime",
            items = listOf(
                AzkarItem(
                    text = AYAT_AL_KURSI,
                    translation = "Ayat Al-Kursi",
                    count = 1,
                    benefit = "لن يزال عليك من الله حافظ ولا يقربك شيطان حتى تصبح.",
                    source = "رواه البخاري"
                ),
                AzkarItem(
                    text = "آمَنَ الرَّسُولُ بِمَا أُنزِلَ إِلَيْهِ مِن رَّبِّهِ وَالْمُؤْمِنُونَ ۚ كُلٌّ آمَنَ بِاللَّهِ وَمَلَائِكَتِهِ وَكُتُبِهِ وَرُسُلِهِ لَا نُفَرِّقُ بَيْنَ أَحَدٍ مِّن رُّسُلِهِ ۚ وَقَالُوا سَمِعْنَا وَأَطَعْنَا ۖ غُفْرَانَكَ رَبَّنَا وَإِلَيْكَ الْمَصِيرُ ﴿٢٨٥﴾ لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا وُسْعَهَا ۚ لَهَا مَا كَسَبَتْ وَعَلَيْهَا مَا اكْتَسَبَتْ ۗ رَبَّنَا لَا تُؤَاخِذْنَا إِن نَّسِينَا أَوْ أَخْطَأْنَا ۚ رَبَّنَا وَلَا تَحْمِلْ عَلَيْنَا إِصْرًا كَمَا حَمَلْتَهُ عَلَى الَّذِينَ مِن قَبْلِنَا ۚ رَبَّنَا وَلَا تُحَمِّلْنَا مَا لَا طَاقَةَ لَنَا بِهِ ۖ وَاعْفُ عَنَّا وَاغْفِرْ لَنَا وَارْحَمْنَا ۚ أَنتَ مَوْلَانَا فَانصُرْنَا عَلَى الْقَوْمِ الْكَافِرِينَ ﴿٢٨٦﴾",
                    translation = "Last two verses of Surah Al-Baqarah (285-286).",
                    count = 1,
                    benefit = "من قرأ بالآيتين من آخر سورة البقرة في ليلة كفتاه.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "يجمع كفيه ثم ينفث فيهما فيقرأ المعوذات: قُلْ هُوَ اللَّهُ أَحَدٌ، قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ، قُلْ أَعُوذُ بِرَبِّ النَّاسِ، ثم يمسح بهما ما استطاع من جسده.",
                    translation = "Cup palms together, blow gently, recite Al-Ikhlas, Al-Falaq, An-Nas, and wipe over the body.",
                    count = 3,
                    benefit = "سنة النبي ﷺ عند كل نوم للوقاية والحفظ.",
                    source = "رواه البخاري"
                ),
                AzkarItem(
                    text = "بِاسْمِكَ رَبِّي وَضَعْتُ جَنْبِي، وَبِكَ أَرْفَعُهُ، فَإِنْ أَمْسَكْتَ نَفْسِي فَارْحَمْهَا، وَإِنْ أَرْسَلْتَهَا فَاحْفَظْهَا بِمَا تَحْفَظُ بِهِ عِبَادَكَ الصَّالِحِينَ.",
                    translation = "In Your name my Lord, I lie down and in Your name I rise...",
                    count = 1,
                    benefit = "حفظ النفس والروح في النوم واليقظة.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "بِاسْمِكَ اللَّهُمَّ أَمُوتُ وَأَحْيَا.",
                    translation = "In Your name, O Allah, I die and I live.",
                    count = 1,
                    benefit = "ختم اليوم بذكر الله تعالى.",
                    source = "رواه البخاري"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ قِنِي عَذَابَكَ يَوْمَ تَبْعَثُ عِبَادَكَ.",
                    translation = "O Allah, protect me from Your punishment on the Day You resurrect Your servants.",
                    count = 3,
                    benefit = "يضع يده اليمنى تحت خده ويقولها ثلاث مرات.",
                    source = "رواه أبو داود"
                ),
                AzkarItem(
                    text = "سُبْحَانَ اللَّهِ.",
                    translation = "Glory be to Allah (Tasbih Fatimi).",
                    count = 33,
                    benefit = "وصية النبي ﷺ لفاطمة وعلي رضي الله عنهما قبل النوم.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "الْحَمْدُ لِلَّهِ.",
                    translation = "Praise be to Allah.",
                    count = 33,
                    benefit = "خير للمسلم من خادم وقوة في البدن بإذن الله.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "اللَّهُ أَكْبَرُ.",
                    translation = "Allah is the Greatest.",
                    count = 34,
                    benefit = "تمام المائة قبل النوم.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنَا وَسَقَانَا، وَكَفَانَا، وَآوَانَا، فَكَمْ مِمَّنْ لَا كَافِيَ لَهُ وَلَا مُؤْوِيَ.",
                    translation = "All praise is for Allah Who fed us, gave us drink, sufficed us, and gave us shelter...",
                    count = 1,
                    benefit = "استشعار نعم الله وشكره عند الإيواء للفراش.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ أَسْلَمْتُ نَفْسِي إِلَيْكَ، وَفَوَّضْتُ أَمْرِي إِلَيْكَ، وَوَجَّهْتُ وَجْهِي إِلَيْكَ، وَأَلْجَأْتُ ظَهْرِي إِلَيْكَ، رَغْبَةً وَرَهْبَةً إِلَيْكَ، لَا مَلْجَأَ وَلَا مَنْجَا مِنْكَ إِلَّا إِلَيْكَ، آمَنْتُ بِكِتَابِكَ الَّذِي أَنْزَلْتَ، وَبِنَبِيِّكَ الَّذِي أَرْسَلْتَ.",
                    translation = "O Allah, I submit my soul unto You, and I entrust my affair unto You...",
                    count = 1,
                    benefit = "فإن مت من ليلتك فأنت على الفطرة.",
                    source = "رواه البخاري ومسلم"
                )
            )
        ),
        AzkarCategory(
            id = "waking",
            titleAr = "أذكار الاستيقاظ من النوم",
            titleEn = "Waking Up Azkar",
            titleFr = "Invocations du réveil",
            group = "daily",
            iconName = "AlarmOn",
            items = listOf(
                AzkarItem(
                    text = "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ.",
                    translation = "All praise is for Allah who gave us life after having taken it from us, and unto Him is the resurrection.",
                    count = 1,
                    benefit = "أول ما يذكر به المسلم ربه عند الاستيقاظ.",
                    source = "رواه البخاري"
                ),
                AzkarItem(
                    text = "الْحَمْدُ لِلَّهِ الَّذِي عَافَانِي فِي جَسَدِي، وَرَدَّ عَلَيَّ رُوحِي، وَأَذِنَ لِي بِذِكْرِهِ.",
                    translation = "All praise is for Allah who restored to me my health, returned my soul, and permitted me to remember Him.",
                    count = 1,
                    benefit = "شكر نعمة العافية ورد الروح والتوفيق للذكر.",
                    source = "رواه الترمذي"
                ),
                AzkarItem(
                    text = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، سُبْحَانَ اللَّهِ، وَالْحَمْدُ لِلَّهِ، وَلَا إِلَهَ إِلَّا اللَّهُ، وَاللَّهُ أَكْبَرُ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ الْعَلِيِّ الْعَظِيمِ، رَبِّ اغْفِرْ لِي.",
                    translation = "Said when turning over or waking at night: whoever says this and supplicates is answered.",
                    count = 1,
                    benefit = "من تعارّ من الليل فقال ذلك ثم دعا استُجيب له.",
                    source = "رواه البخاري"
                )
            )
        )
    )
}
