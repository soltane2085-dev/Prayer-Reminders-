package com.example.data

object AzkarLifeData {
    val categories: List<AzkarCategory> = listOf(
        AzkarCategory(
            id = "mosque",
            titleAr = "أذكار المسجد",
            titleEn = "Mosque Azkar",
            titleFr = "Invocations de la mosquée",
            group = "worship",
            iconName = "Mosque",
            items = listOf(
                AzkarItem(
                    text = "اللَّهُمَّ اجْعَلْ فِي قَلْبِي نُورًا، وَفِي لِسَانِي نُورًا، وَفِي سَمْعِي نُورًا، وَفِي بَصَرِي نُورًا، وَمِنْ فَوْقِي نُورًا، وَمِنْ تَحْتِي نُورًا، وَعَنْ يَمِينِي نُورًا، وَعَنْ شِمَالِي نُورًا، وَمِنْ أَمَامِي نُورًا، وَمِنْ خَلْفِي نُورًا، وَاجْعَلْ فِي نَفْسِي نُورًا، وَأَعْظِمْ لِي نُورًا.",
                    translation = "O Allah, place light in my heart, and on my tongue light, and in my hearing light...",
                    count = 1,
                    benefit = "دعاء الذهاب إلى المسجد.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "أَعُوذُ بِاللَّهِ الْعَظِيمِ، وَبِوَجْهِهِ الْكَرِيمِ، وَسُلْطَانِهِ الْقَدِيمِ، مِنَ الشَّيْطَانِ الرَّجِيمِ. بِسْمِ اللَّهِ، وَالصَّلَاةُ وَالسَّلَامُ عَلَى رَسُولِ اللَّهِ، اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ.",
                    translation = "Upon entering the mosque: O Allah, open for me the doors of Your mercy.",
                    count = 1,
                    benefit = "دعاء دخول المسجد ويُقدّم رجله اليمنى.",
                    source = "رواه مسلم وأبو داود"
                ),
                AzkarItem(
                    text = "بِسْمِ اللَّهِ، وَالصَّلَاةُ وَالسَّلَامُ عَلَى رَسُولِ اللَّهِ، اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ، اللَّهُمَّ اعْصِمْنِي مِنَ الشَّيْطَانِ الرَّجِيمِ.",
                    translation = "Upon leaving the mosque: O Allah, I ask You from Your favor.",
                    count = 1,
                    benefit = "دعاء الخروج من المسجد ويُقدّم رجله اليسرى.",
                    source = "رواه مسلم وابن ماجه"
                )
            )
        ),
        AzkarCategory(
            id = "adhan",
            titleAr = "أذكار الأذان",
            titleEn = "Adhan Azkar",
            titleFr = "Invocations de l'Adhan",
            group = "worship",
            iconName = "NotificationsActive",
            items = listOf(
                AzkarItem(
                    text = "يقول مثل ما يقول المؤذن إلا في «حَيَّ عَلَى الصَّلَاةِ» و«حَيَّ عَلَى الْفَلَاحِ» فيقول: لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ.",
                    translation = "Repeat after the Mu'adhdhin except at Hayya 'alas-salah and Hayya 'alal-falah, say La hawla wa la quwwata illa billah.",
                    count = 1,
                    benefit = "المتابعة للمؤذن من أسباب دخول الجنة.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "وَأَنَا أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ وَأَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ، رَضِيتُ بِاللَّهِ رَبًّا، وَبِمُحَمَّدٍ رَسُولًا، وَبِالْإِسْلَامِ دِينًا.",
                    translation = "I bear witness that none has the right to be worshipped but Allah alone...",
                    count = 1,
                    benefit = "غُفر له ذنبه.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ رَبَّ هَذِهِ الدَّعْوَةِ التَّامَّةِ، وَالصَّلَاةِ الْقَائِمَةِ، آتِ مُحَمَّدًا الْوَسِيلَةَ وَالْفَضِيلَةَ، وَابْعَثْهُ مَقَامًا مَحْمُودًا الَّذِي وَعَدْتَهُ.",
                    translation = "O Allah, Lord of this perfect call and established prayer, grant Muhammad the Wasilah and excellence...",
                    count = 1,
                    benefit = "حلت له شفاعة النبي ﷺ يوم القيامة.",
                    source = "رواه البخاري"
                )
            )
        ),
        AzkarCategory(
            id = "wudu",
            titleAr = "أذكار الوضوء",
            titleEn = "Wudu Azkar",
            titleFr = "Invocations des ablutions",
            group = "worship",
            iconName = "WaterDrop",
            items = listOf(
                AzkarItem(
                    text = "بِسْمِ اللَّهِ.",
                    translation = "In the name of Allah (before starting ablution).",
                    count = 1,
                    benefit = "الذكر المشروع قبل الوضوء.",
                    source = "رواه أبو داود وابن ماجه"
                ),
                AzkarItem(
                    text = "أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ. اللَّهُمَّ اجْعَلْنِي مِنَ التَّوَّابِينَ، وَاجْعَلْنِي مِنَ الْمُتَطَهِّرِينَ.",
                    translation = "After Wudu: I bear witness that none has the right to be worshipped but Allah alone... O Allah, make me among those who repent and purify themselves.",
                    count = 1,
                    benefit = "فُتحت له أبواب الجنة الثمانية يدخل من أيها شاء.",
                    source = "رواه مسلم والترمذي"
                ),
                AzkarItem(
                    text = "سُبْحَانَكَ اللَّهُمَّ وَبِحَمْدِكَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا أَنْتَ، أَسْتَغْفِرُكَ وَأَتُوبُ إِلَيْكَ.",
                    translation = "Glory is to You, O Allah, and praise; I seek Your forgiveness and turn to You in repentance.",
                    count = 1,
                    benefit = "يُكتب في رق ثم يطبع بطابع فلا يكسر إلى يوم القيامة.",
                    source = "رواه النسائي"
                )
            )
        ),
        AzkarCategory(
            id = "home",
            titleAr = "أذكار المنزل",
            titleEn = "Home Azkar",
            titleFr = "Invocations de la maison",
            group = "life",
            iconName = "Home",
            items = listOf(
                AzkarItem(
                    text = "بِسْمِ اللَّهِ وَلَجْنَا، وَبِسْمِ اللَّهِ خَرَجْنَا، وَعَلَى اللَّهِ رَبِّنَا تَوَكَّلْنَا.",
                    translation = "Entering the home: In the name of Allah we enter and in the name of Allah we leave, and upon our Lord we rely.",
                    count = 1,
                    benefit = "ثم ليسلم على أهله؛ يمنع الشيطان من المبيت والعشاء في البيت.",
                    source = "رواه أبو داود"
                ),
                AzkarItem(
                    text = "بِسْمِ اللَّهِ، تَوَكَّلْتُ عَلَى اللَّهِ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ.",
                    translation = "Leaving the home: In the name of Allah, I place my trust in Allah, and there is no might nor power except with Allah.",
                    count = 1,
                    benefit = "يقال له: هُديت وكُفيت ووُقيت وتنحى عنه الشيطان.",
                    source = "رواه أبو داود والترمذي"
                )
            )
        ),
        AzkarCategory(
            id = "food",
            titleAr = "أذكار الطعام والشراب",
            titleEn = "Food & Drink Azkar",
            titleFr = "Invocations des repas",
            group = "life",
            iconName = "Restaurant",
            items = listOf(
                AzkarItem(
                    text = "بِسْمِ اللَّهِ.",
                    translation = "Before eating or drinking.",
                    count = 1,
                    benefit = "البركة في الطعام ومنع مشاركة الشيطان.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "بِسْمِ اللَّهِ فِي أَوَّلِهِ وَآخِرِهِ.",
                    translation = "If you forgot to say Bismillah at the start.",
                    count = 1,
                    benefit = "يقال إذا نسي التسمية في أول الطعام.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنِي هَذَا، وَرَزَقَنِيهِ مِنْ غَيْرِ حَوْلٍ مِنِّي وَلَا قُوَّةٍ.",
                    translation = "After eating: All praise is for Allah who fed me this and provided it for me without any might nor power from myself.",
                    count = 1,
                    benefit = "غُفر له ما تقدم من ذنبه.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ بَارِكْ لَهُمْ فِيمَا رَزَقْتَهُمْ، وَاغْفِرْ لَهُمْ وَارْحَمْهُمْ.",
                    translation = "Guest's dua for host: O Allah, bless for them what You have provided them, forgive them, and have mercy on them.",
                    count = 1,
                    benefit = "دعاء الضيف لصاحب الطعام.",
                    source = "رواه مسلم"
                )
            )
        ),
        AzkarCategory(
            id = "restroom",
            titleAr = "أذكار دخول الخلاء والخروج منه",
            titleEn = "Restroom Azkar",
            titleFr = "Entrée et sortie des toilettes",
            group = "life",
            iconName = "CleanHands",
            items = listOf(
                AzkarItem(
                    text = "بِسْمِ اللَّهِ، اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْخُبُثِ وَالْخَبَائِثِ.",
                    translation = "Before entering: O Allah, I seek refuge with You from all evil and evil-doers.",
                    count = 1,
                    benefit = "ستر بين أعين الجن وعورات بني آدم.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "غُفْرَانَكَ.",
                    translation = "Upon exiting: I seek Your forgiveness.",
                    count = 1,
                    benefit = "دعاء الخروج من الخلاء.",
                    source = "رواه أبو داود والترمذي"
                )
            )
        ),
        AzkarCategory(
            id = "travel",
            titleAr = "أذكار السفر والركوب",
            titleEn = "Travel & Riding Azkar",
            titleFr = "Invocations du voyage",
            group = "life",
            iconName = "FlightTakeoff",
            items = listOf(
                AzkarItem(
                    text = "بِسْمِ اللَّهِ، الْحَمْدُ لِلَّهِ، سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ، وَإِنَّا إِلَى رَبِّنَا لَمُنْقَلِبُونَ.",
                    translation = "Upon mounting a vehicle: Glory to Him Who has subjected this to us...",
                    count = 1,
                    benefit = "شكر نعمة الركوب وتيسير التنقل.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = "اللَّهُ أَكْبَرُ، اللَّهُ أَكْبَرُ، اللَّهُ أَكْبَرُ، سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ، وَإِنَّا إِلَى رَبِّنَا لَمُنْقَلِبُونَ، اللَّهُمَّ إِنَّا نَسْأَلُكَ فِي سَفَرِنَا هَذَا الْبِرَّ وَالتَّقْوَى، وَمِنَ الْعَمَلِ مَا تَرْضَى، اللَّهُمَّ هَوِّنْ عَلَيْنَا سَفَرَنَا هَذَا وَاطْوِ عَنَّا بُعْدَهُ، اللَّهُمَّ أَنْتَ الصَّاحِبُ فِي السَّفَرِ، وَالْخَلِيفَةُ فِي الْأَهْلِ، اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنْ وَعْثَاءِ السَّفَرِ، وَكَآبَةِ الْمَنْظَرِ، وَسُوءِ الْمُنْقَلَبِ فِي الْمَالِ وَالْأَهْلِ.",
                    translation = "Complete Travel Supplication (Du'a as-Safar).",
                    count = 1,
                    benefit = "إذا رجع قالهن وزاد: آيبون تائبون عابدون لربنا حامدون.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "أَسْتَوْدِعُ اللَّهَ دِينَكَ، وَأَمَانَتَكَ، وَخَوَاتِيمَ عَمَلِكَ.",
                    translation = "Bidding farewell to a traveler: I entrust to Allah your religion, your trust, and the last of your deeds.",
                    count = 1,
                    benefit = "دعاء المقيم للمسافر.",
                    source = "رواه الترمذي"
                )
            )
        ),
        AzkarCategory(
            id = "distress",
            titleAr = "أذكار الكرب والهم والحزن",
            titleEn = "Distress & Anxiety Duas",
            titleFr = "Détresse et anxiété",
            group = "dua",
            iconName = "SelfImprovement",
            items = listOf(
                AzkarItem(
                    text = "لَا إِلَهَ إِلَّا اللَّهُ الْعَظِيمُ الْحَلِيمُ، لَا إِلَهَ إِلَّا اللَّهُ رَبُّ الْعَرْشِ الْعَظِيمِ، لَا إِلَهَ إِلَّا اللَّهُ رَبُّ السَّمَاوَاتِ وَرَبُّ الْأَرْضِ وَرَبُّ الْعَرْشِ الْكَرِيمِ.",
                    translation = "None has the right to be worshipped but Allah, the Almighty, the Forbearing...",
                    count = 1,
                    benefit = "دعاء الكرب الشديد.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "لَا إِلَهَ إِلَّا أَنْتَ سُبْحَانَكَ إِنِّي كُنْتُ مِنَ الظَّالِمِينَ.",
                    translation = "There is no deity except You; exalted are You. Indeed, I have been of the wrongdoers.",
                    count = 3,
                    benefit = "دعوة ذي النون؛ لم يدع بها مسلم في شيء قط إلا استجاب الله له.",
                    source = "رواه الترمذي"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ إِنِّي عَبْدُكَ، ابْنُ عَبْدِكَ، ابْنُ أَمَتِكَ، نَاصِيَتِي بِيَدِكَ، مَاضٍ فِيَّ حُكْمُكَ، عَدْلٌ فِيَّ قَضَاؤُكَ، أَسْأَلُكَ بِكُلِّ اسْمٍ هُوَ لَكَ، سَمَّيْتَ بِهِ نَفْسَكَ، أَوْ أَنْزَلْتَهُ فِي كِتَابِكَ، أَوْ عَلَّمْتَهُ أَحَدًا مِنْ خَلْقِكَ، أَوِ اسْتَأْثَرْتَ بِهِ فِي عِلْمِ الْغَيْبِ عِنْدَكَ، أَنْ تَجْعَلَ الْقُرْآنَ رَبِيعَ قَلْبِي، وَنُورَ صَدْرِي، وَجَلَاءَ حُزْنِي، وَذَهَابَ هَمِّي.",
                    translation = "O Allah, I am Your servant, son of Your servant... make the Quran the spring of my heart...",
                    count = 1,
                    benefit = "أذهب الله همه وحزنه وأبدله مكانه فرجاً.",
                    source = "رواه أحمد"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْهَمِّ وَالْحَزَنِ، وَالْعَجْزِ وَالْكَسَلِ، وَالْبُخْلِ وَالْجُبْنِ، وَضَلَعِ الدَّيْنِ، وَغَلَبَةِ الرِّجَالِ.",
                    translation = "O Allah, I seek refuge in You from anxiety and sorrow, weakness and laziness...",
                    count = 1,
                    benefit = "تفريج الهموم وسداد الديون.",
                    source = "رواه البخاري"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ رَحْمَتَكَ أَرْجُو فَلَا تَكِلْنِي إِلَى نَفْسِي طَرْفَةَ عَيْنٍ، وَأَصْلِحْ لِي شَأْنِي كُلَّهُ، لَا إِلَهَ إِلَّا أَنْتَ.",
                    translation = "O Allah, it is Your mercy that I hope for, so do not leave me in charge of my affairs even for a blink of an eye...",
                    count = 1,
                    benefit = "من أدعية المكروب لتفريج الكرب.",
                    source = "رواه أبو داود"
                )
            )
        ),
        AzkarCategory(
            id = "istighfar",
            titleAr = "الاستغفار والتوبة",
            titleEn = "Istighfar & Repentance",
            titleFr = "Demande de pardon",
            group = "dua",
            iconName = "Favorite",
            items = listOf(
                AzkarItem(
                    text = "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَهَ إِلَّا أَنْتَ، خَلَقْتَنِي وَأَنَا عَبْدُكَ، وَأَنَا عَلَى عَهْدِكَ وَوَعْدِكَ مَا اسْتَطَعْتُ، أَعُوذُ بِكَ مِنْ شَرِّ مَا صَنَعْتُ، أَبُوءُ لَكَ بِنِعْمَتِكَ عَلَيَّ، وَأَبُوءُ بِذَنْبِي فَاغْفِرْ لِي فَإِنَّهُ لَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ.",
                    translation = "Sayyid al-Istighfar (Master Supplication for Forgiveness).",
                    count = 1,
                    benefit = "أفضل صيغ الاستغفار وموجب للجنة مع اليقين.",
                    source = "رواه البخاري"
                ),
                AzkarItem(
                    text = "أَسْتَغْفِرُ اللَّهَ الْعَظِيمَ الَّذِي لَا إِلَهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ وَأَتُوبُ إِلَيْهِ.",
                    translation = "I seek the forgiveness of Allah the Almighty, besides Whom there is no deity, the Ever-Living, the Sustainer, and I repent to Him.",
                    count = 3,
                    benefit = "غُفر له وإن كان فر من الزحف.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = "رَبِّ اغْفِرْ لِي وَتُبْ عَلَيَّ إِنَّكَ أَنْتَ التَّوَّابُ الرَّحِيمُ.",
                    translation = "My Lord, forgive me and accept my repentance, for You are the Ever-Relenting, the Merciful.",
                    count = 100,
                    benefit = "كان النبي ﷺ يقولها في المجلس الواحد مائة مرة.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ اغْفِرْ لِي ذَنْبِي كُلَّهُ، دِقَّهُ وَجِلَّهُ، وَأَوَّلَهُ وَآخِرَهُ، وَعَلَانِيَتَهُ وَسِرَّهُ.",
                    translation = "O Allah, forgive all my sins, the small and the great, the first and the last, the open and the secret.",
                    count = 1,
                    benefit = "استغفار شامل لكل الذنوب في السر والعلن.",
                    source = "رواه مسلم"
                )
            )
        ),
        AzkarCategory(
            id = "salawat",
            titleAr = "الصلاة على النبي ﷺ",
            titleEn = "Salawat on the Prophet",
            titleFr = "Prières sur le Prophète",
            group = "worship",
            iconName = "AutoAwesome",
            items = listOf(
                AzkarItem(
                    text = "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ، كَمَا صَلَّيْتَ عَلَى إِبْرَاهِيمَ وَعَلَى آلِ إِبْرَاهِيمَ، إِنَّكَ حَمِيدٌ مَجِيدٌ. اللَّهُمَّ بَارِكْ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ، كَمَا بَارَكْتَ عَلَى إِبْرَاهِيمَ وَعَلَى آلِ إِبْرَاهِيمَ، إِنَّكَ حَمِيدٌ مَجِيدٌ.",
                    translation = "As-Salat al-Ibrahimiyyah (The Ibrahimic Salutation).",
                    count = 1,
                    benefit = "أفضل صيغ الصلاة على النبي ﷺ.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ صَلِّ وَسَلِّمْ وَبَارِكْ عَلَى نَبِيِّنَا مُحَمَّدٍ.",
                    translation = "O Allah, send peace, blessings, and grace upon our Prophet Muhammad.",
                    count = 10,
                    benefit = "من صلى عليَّ صلاة صلى الله عليه بها عشراً.",
                    source = "رواه مسلم"
                )
            )
        ),
        AzkarCategory(
            id = "illness",
            titleAr = "أذكار المريض والرقية الشرعية",
            titleEn = "Illness & Ruqyah",
            titleFr = "Maladie et Roqya",
            group = "dua",
            iconName = "Healing",
            items = listOf(
                AzkarItem(
                    text = "ضَعْ يَدَكَ عَلَى الَّذِي تَأَلَّمَ مِنْ جَسَدِكَ وَقُلْ: بِسْمِ اللَّهِ (ثلاثاً)، وَقُلْ سَبْعَ مَرَّاتٍ: أَعُوذُ بِاللَّهِ وَقُدْرَتِهِ مِنْ شَرِّ مَا أَجِدُ وَأُحَاذِرُ.",
                    translation = "Place your hand on the area of pain, say Bismillah 3 times, then seek refuge in Allah 7 times.",
                    count = 7,
                    benefit = "رقية نبوية لتسكين الألم والشفاء بإذن الله.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ رَبَّ النَّاسِ، أَذْهِبِ الْبَاسَ، اشْفِهِ وَأَنْتَ الشَّافِي، لَا شِفَاءَ إِلَّا شِفَاؤُكَ، شِفَاءً لَا يُغَادِرُ سَقَمًا.",
                    translation = "O Allah, Lord of mankind, remove the affliction; heal, for You are the Healer...",
                    count = 3,
                    benefit = "دعاء شفاء المريض.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "أَسْأَلُ اللَّهَ الْعَظِيمَ رَبَّ الْعَرْشِ الْعَظِيمِ أَنْ يَشْفِيَكَ.",
                    translation = "I ask Allah the Almighty, Lord of the Magnificent Throne, to heal you.",
                    count = 7,
                    benefit = "ما من عبد مسلم يعود مريضاً فيقولها سبع مرات إلا عوفي ما لم يحضر أجله.",
                    source = "رواه أبو داود والترمذي"
                ),
                AzkarItem(
                    text = "بِسْمِ اللَّهِ أَرْقِيكَ، مِنْ كُلِّ شَيْءٍ يُؤْذِيكَ، مِنْ شَرِّ كُلِّ نَفْسٍ أَوْ عَيْنِ حَاسِدٍ، اللَّهُ يَشْفِيكَ، بِسْمِ اللَّهِ أَرْقِيكَ.",
                    translation = "In the name of Allah I perform Ruqyah for you from everything that harms you...",
                    count = 3,
                    benefit = "رقية جبريل عليه السلام للنبي ﷺ.",
                    source = "رواه مسلم"
                )
            )
        ),
        AzkarCategory(
            id = "weather",
            titleAr = "أذكار المطر والرعد والريح",
            titleEn = "Rain, Thunder & Wind",
            titleFr = "Pluie, tonnerre et vent",
            group = "life",
            iconName = "Cloud",
            items = listOf(
                AzkarItem(
                    text = "اللَّهُمَّ صَيِّبًا نَافِعًا.",
                    translation = "When it rains: O Allah, make it a beneficial downpour.",
                    count = 1,
                    benefit = "يستحب الدعاء عند نزول المطر لأنه وقت إجابة.",
                    source = "رواه البخاري"
                ),
                AzkarItem(
                    text = "مُطِرْنَا بِفَضْلِ اللَّهِ وَرَحْمَتِهِ.",
                    translation = "After rain: We have been given rain by the grace and mercy of Allah.",
                    count = 1,
                    benefit = "نسبة النعمة إلى الله تعالى وحده.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "سُبْحَانَ الَّذِي يُسَبِّحُ الرَّعْدُ بِحَمْدِهِ وَالْمَلَائِكَةُ مِنْ خِيفَتِهِ.",
                    translation = "Upon hearing thunder: Glory be to Him Whom thunder exalts with praise, and the angels from fear of Him.",
                    count = 1,
                    benefit = "كان عبد الله بن الزبير إذا سمع الرعد ترك الحديث وقاله.",
                    source = "رواه مالك في الموطأ"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ إِنِّي أَسْأَلُكَ خَيْرَهَا، وَخَيْرَ مَا فِيهَا، وَخَيْرَ مَا أُرْسِلَتْ بِهِ، وَأَعُوذُ بِكَ مِنْ شَرِّهَا، وَشَرِّ مَا فِيهَا، وَشَرِّ مَا أُرْسِلَتْ بِهِ.",
                    translation = "When the wind blows: O Allah, I ask You for its good and seek refuge in You from its evil.",
                    count = 1,
                    benefit = "دعاء الريح.",
                    source = "رواه مسلم"
                )
            )
        ),
        AzkarCategory(
            id = "istikhara_debt",
            titleAr = "دعاء الاستخارة وقضاء الدين",
            titleEn = "Istikhara & Debt Relief",
            titleFr = "Istikhara et dettes",
            group = "dua",
            iconName = "AccountBalance",
            items = listOf(
                AzkarItem(
                    text = "اللَّهُمَّ إِنِّي أَسْتَخِيرُكَ بِعِلْمِكَ، وَأَسْتَقْدِرُكَ بِقُدْرَتِكَ، وَأَسْأَلُكَ مِنْ فَضْلِكَ الْعَظِيمِ، فَإِنَّكَ تَقْدِرُ وَلَا أَقْدِرُ، وَتَعْلَمُ وَلَا أَعْلَمُ، وَأَنْتَ عَلَّامُ الْغُيُوبِ. اللَّهُمَّ إِنْ كُنْتَ تَعْلَمُ أَنَّ هَذَا الْأَمْرَ خَيْرٌ لِي فِي دِينِي وَمَعَاشِي وَعَاقِبَةِ أَمْرِي فَاقْدُرْهُ لِي وَيَسِّرْهُ لِي ثُمَّ بَارِكْ لِي فِيهِ، وَإِنْ كُنْتَ تَعْلَمُ أَنَّ هَذَا الْأَمْرَ شَرٌّ لِي فِي دِينِي وَمَعَاشِي وَعَاقِبَةِ أَمْرِي فَاصْرِفْهُ عَنِّي وَاصْرِفْنِي عَنْهُ وَاقْدُرْ لِيَ الْخَيْرَ حَيْثُ كَانَ ثُمَّ أَرْضِنِي بِهِ.",
                    translation = "Complete Du'a al-Istikhara (seeking Allah's guidance in decisions).",
                    count = 1,
                    benefit = "يقال بعد صلاة ركعتين من غير الفريضة مع تسمية الحاجة.",
                    source = "رواه البخاري"
                ),
                AzkarItem(
                    text = "اللَّهُمَّ اكْفِنِي بِحَلَالِكَ عَنْ حَرَامِكَ، وَأَغْنِنِي بِفَضْلِكَ عَمَّنْ سِوَاكَ.",
                    translation = "O Allah, suffice me with what You have made lawful over what You have forbidden, and enrich me by Your grace over all others.",
                    count = 3,
                    benefit = "لو كان عليك مثل جبل صير ديناً أداه الله عنك.",
                    source = "رواه الترمذي"
                )
            )
        ),
        AzkarCategory(
            id = "tasbih",
            titleAr = "التسبيح والباقيات الصالحات",
            titleEn = "Tasbih & Virtuous Dhikr",
            titleFr = "Tasbih et rappels bénis",
            group = "worship",
            iconName = "BrightnessHigh",
            items = listOf(
                AzkarItem(
                    text = "سُبْحَانَ اللَّهِ، وَالْحَمْدُ لِلَّهِ، وَلَا إِلَهَ إِلَّا اللَّهُ، وَاللَّهُ أَكْبَرُ.",
                    translation = "Glory be to Allah, all praise be to Allah, there is no god but Allah, and Allah is the Greatest.",
                    count = 33,
                    benefit = "أحب الكلام إلى الله أربع.",
                    source = "رواه مسلم"
                ),
                AzkarItem(
                    text = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ، سُبْحَانَ اللَّهِ الْعَظِيمِ.",
                    translation = "Glory be to Allah and praise Him; Glory be to Allah the Almighty.",
                    count = 33,
                    benefit = "كلمتان خفيفتان على اللسان ثقيلتان في الميزان حبيبتان إلى الرحمن.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ.",
                    translation = "There is no might nor power except through Allah.",
                    count = 33,
                    benefit = "كنز من كنوز الجنة.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ.",
                    translation = "None has the right to be worshipped except Allah alone...",
                    count = 100,
                    benefit = "حرز من الشيطان وأجر عتق عشر رقاب وكتابة مائة حسنة.",
                    source = "رواه البخاري ومسلم"
                ),
                AzkarItem(
                    text = "سُبْحَانَ اللَّهِ الْعَظِيمِ وَبِحَمْدِهِ.",
                    translation = "Glory be to Allah the Almighty and praise Him.",
                    count = 10,
                    benefit = "غُرست له نخلة في الجنة.",
                    source = "رواه الترمذي"
                )
            )
        ),
        AzkarCategory(
            id = "quranic_duas",
            titleAr = "أدعية قرآنية جامعة",
            titleEn = "Quranic Supplications",
            titleFr = "Invocations coraniques",
            group = "dua",
            iconName = "MenuBook",
            items = listOf(
                AzkarItem(
                    text = "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ.",
                    translation = "Our Lord, give us in this world that which is good and in the Hereafter that which is good and protect us from the punishment of the Fire.",
                    count = 1,
                    benefit = "من أكثر أدعية النبي ﷺ.",
                    source = "سورة البقرة: 201"
                ),
                AzkarItem(
                    text = "رَبَّنَا لَا تُزِغْ قُلُوبَنَا بَعْدَ إِذْ هَدَيْتَنَا وَهَبْ لَنَا مِن لَّدُنكَ رَحْمَةً ۚ إِنَّكَ أَنتَ الْوَهَّابُ.",
                    translation = "Our Lord, let not our hearts deviate after You have guided us and grant us from Yourself mercy.",
                    count = 1,
                    benefit = "دعاء الثبات على الهداية والإيمان.",
                    source = "سورة آل عمران: 8"
                ),
                AzkarItem(
                    text = "رَبَّنَا هَبْ لَنَا مِنْ أَزْوَاجِنَا وَذُرِّيَّاتِنَا قُرَّةَ أَعْيُنٍ وَاجْعَلْنَا لِلْمُتَّقِينَ إِمَامًا.",
                    translation = "Our Lord, grant us from among our wives and offspring comfort to our eyes and make us a leader for the righteous.",
                    count = 1,
                    benefit = "دعاء لصلاح الأهل والذرية.",
                    source = "سورة الفرقان: 74"
                ),
                AzkarItem(
                    text = "رَبِّ اجْعَلْنِي مُقِيمَ الصَّلَاةِ وَمِن ذُرِّيَّتِي ۚ رَبَّنَا وَتَقَبَّلْ دُعَاءِ.",
                    translation = "My Lord, make me an establisher of prayer, and from my descendants. Our Lord, accept my supplication.",
                    count = 1,
                    benefit = "دعاء المحافظة على الصلاة.",
                    source = "سورة إبراهيم: 40"
                ),
                AzkarItem(
                    text = "رَّبِّ زِدْنِي عِلْمًا.",
                    translation = "My Lord, increase me in knowledge.",
                    count = 1,
                    benefit = "طلب العلم النافع والبركة في الفهم.",
                    source = "سورة طه: 114"
                ),
                AzkarItem(
                    text = "رَبِّ اشْرَحْ لِي صَدْرِي ﴿٢٥﴾ وَيَسِّرْ لِي أَمْرِي ﴿٢٦﴾ وَاحْلُلْ عُقْدَةً مِّن لِّسَانِي ﴿٢٧﴾ يَفْقَهُوا قَوْلِي ﴿٢٨﴾.",
                    translation = "My Lord, expand for me my breast and ease for me my task...",
                    count = 1,
                    benefit = "دعاء انشراح الصدر وتيسير الأمور.",
                    source = "سورة طه: 25-28"
                ),
                AzkarItem(
                    text = "رَّبِّ اغْفِرْ وَارْحَمْ وَأَنتَ خَيْرُ الرَّاحِمِينَ.",
                    translation = "My Lord, forgive and have mercy, and You are the best of the merciful.",
                    count = 1,
                    benefit = "دعاء جامع لطلب المغفرة والرحمة.",
                    source = "سورة المؤمنون: 118"
                ),
                AzkarItem(
                    text = "رَبَّنَا اغْفِرْ لَنَا وَلِإِخْوَانِنَا الَّذِينَ سَبَقُونَا بِالْإِيمَانِ وَلَا تَجْعَلْ فِي قُلُوبِنَا غِلًّا لِّلَّذِينَ آمَنُوا رَبَّنَا إِنَّكَ رَءُوفٌ رَّحِيمٌ.",
                    translation = "Our Lord, forgive us and our brothers who preceded us in faith...",
                    count = 1,
                    benefit = "دعاء سلامة الصدر للمؤمنين.",
                    source = "سورة الحشر: 10"
                )
            )
        )
    )
}
