package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Время и календарь (L5, EPIC+LEGENDARY).
 *
 * Set 389: «Время и календарь» — носитель/архаика/литература/философия.
 *          Архаизмы (yore, eld, whilom, ere, anon), литературные образы
 *          времени (twilight years, sands of time, autumn of life, dotage,
 *          yesteryear), философские категории (kairos, chronos, presentism,
 *          eternalism, immutability), продвинутая хронология (primordial,
 *          atavistic, immemorial, halcyon, aforetime), литературные
 *          описания (eternal, evanescent, abeyance, vicissitudes, coeval).
 *
 * Тема «Время и календарь» — продолжение L1 (set 385), L2 (set 386), L3
 * (set 387). L4 (set 388) — соседний уровень (B2-C1), создаётся в той
 * же волне параллельным агентом. Чтобы избежать дублей с L4, этот сет
 * строго придерживается LEGENDARY-уровня — устаревшие архаизмы, латинизмы,
 * литературные клише, — а не технические/научные термины.
 *
 * Все 25 слов этого сета не пересекаются ни с одним существующим английским
 * словом в базе (проверено grep по `original = "..."`). В частности обойдены
 * уже занятые слова: palimpsest (sets 14, 77), transitory/perennial/recurrent/
 * cyclical (set 70), antediluvian (set 387 TimeL3), sempiternal/ephemeral
 * (set 76), inveterate/nascent (set 82), retrospective (EntertainmentL4),
 * anachronism (Expanded), hoary (AppearanceL5), pilgrimage (set 48 / Holidays
 * L4), ancient/ancestor (set 31), wane (set 83), forebear/posterity (Batch13),
 * fortnight (Batch7), interregnum (HistoryL4), moratorium (FinanceL5),
 * nightfall (set 386 TimeL2), eon/aeon (set 387 TimeL3).
 *
 * Распределение редкости: 18 LEGENDARY + 7 EPIC — два смежных уровня (C1 + C2+).
 *
 * SemanticGroups (5 × 5):
 *   time_l5_archaic              — yore, eld, whilom, ere, anon
 *   time_l5_literary             — twilight years, autumn of life, dotage, sands of time, yesteryear
 *   time_l5_philosophy           — immutability, eternalism, presentism, kairos, chronos
 *   time_l5_chronology_advanced  — primordial, atavistic, immemorial, halcyon, aforetime
 *   time_l5_descriptive_high     — eternal, evanescent, abeyance, vicissitudes, coeval
 *
 * Word IDs: setId × 100 + position (38901..38925).
 *
 * fillInBlankExclusions / isFillInBlankSafe — НЕ задаются здесь. Заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave (известный баг:
 * если выставить заранее, pipeline пропустит запись).
 */
object WordDataEnglishTimeL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 389,
            languagePair = "en-ru",
            orderIndex = 389,
            name = "Время и календарь",
            description = "Архаизмы, литературные образы времени и философские категории",
            topic = "Время и календарь",
            level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 389 — Время и календарь: носитель/архаика (L5, EPIC+LEGENDARY) ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── time_l5_archaic (5) ───────────────────────────────────────────

        WordEntity(id = 38901, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "yore",
            transliteration = "[jɔr]",
            translation = "былые времена (арх.)",
            definition = "The distant past, as old tales and ballads call it — an age of knights and dragons.",
            definitionNative = "Далёкое прошлое, каким его рисуют сказки и рыцарские баллады.",
            example = "Like the knights of yore, he knelt and swore to serve his queen.",
            exampleNative = "Подобно рыцарям yore, он преклонил колено и поклялся служить своей королеве.",
            pos = "noun", semanticGroup = "time_l5_archaic", fillInBlankExclusions = listOf(38902L, 38910L),
            fillInBlankDistractors = listOf("tomorrow", "infancy", "adolescence", "childhood", "dotage", "retirement", "springtime", "daybreak", "bedtime", "lunchtime", "midweek", "overtime", "abeyance", "parenthood", "puberty", "haste", "boredom", "traffic"),
            quizConflicts = listOf(38920L, 38910L, 38902L, 38918L)),

        WordEntity(id = 38902, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "eld",
            transliteration = "[ɛld]",
            translation = "старина, древность (арх./поэт.)",
            definition = "Times long gone — a word you now meet only in poems and ancient tales.",
            definitionNative = "Давно минувшие века — слово, которое сегодня встретишь лишь в стихах.",
            example = "In the legends of eld, dragons guarded the mountain gold.",
            exampleNative = "В легендах eld драконы стерегли золото гор.",
            pos = "noun", semanticGroup = "time_l5_archaic", fillInBlankExclusions = listOf(38901L, 38906L, 38908L),
            fillInBlankDistractors = listOf("tomorrow", "retirement", "adolescence", "infancy", "dotage", "parenthood", "puberty", "midweek", "lunchtime", "rush hour", "overtime", "abeyance", "leisure", "punctuality", "homework", "housework", "paperwork", "traffic"),
            quizConflicts = listOf(38920L, 38901L, 38910L, 38918L)),

        WordEntity(id = 38903, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "whilom",
            transliteration = "[ˈwaɪləm]",
            translation = "бывший, былой (арх.)",
            definition = "Having once held a place or role, but no longer — like a king who has lost his crown.",
            definitionNative = "Прежний, но уже не нынешний — как король, потерявший корону.",
            example = "The whilom king, long since deposed, now keeps bees in a quiet village.",
            exampleNative = "Давно свергнутый whilom король теперь разводит пчёл в тихой деревне.",
            pos = "adjective", semanticGroup = "time_l5_archaic", fillInBlankExclusions = listOf(38921L),
            fillInBlankDistractors = listOf("future", "reigning", "ruling", "current", "present", "next", "incoming", "eventual", "forthcoming", "upcoming", "imminent", "newborn", "unborn", "eternal", "annual", "seasonal", "weekly", "nightly"),
            quizConflicts = listOf(38920L)),

        WordEntity(id = 38904, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ere",
            transliteration = "[ɛr]",
            translation = "до, прежде (арх./поэт.)",
            definition = "Earlier than a certain hour or event — a tiny word from old ballads.",
            definitionNative = "Раньше какого-то часа или события — крошечное слово из старинных баллад.",
            example = "Ride fast, for we must reach the castle ere nightfall!",
            exampleNative = "Скачите быстро, ведь мы должны добраться до замка ere наступления ночи!",
            pos = "preposition", semanticGroup = "time_l5_archaic",
            fillInBlankDistractors = listOf("beneath", "among", "alongside", "behind", "underneath", "onto", "across", "inside", "opposite", "between", "besides", "without", "beside", "into", "off", "aboard", "atop", "above"),
            quizConflicts = listOf(38920L)),

        WordEntity(id = 38905, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "anon",
            transliteration = "[əˈnɑn]",
            translation = "вскоре, тотчас (арх.)",
            definition = "Soon, in a short while — an archaic adverb that survives in poetry and stage drama.",
            definitionNative = "Через малое время — так обещают вернуться герои старинных пьес.",
            example = "Wait by the gate, my lord; I shall return anon.",
            exampleNative = "Ждите у ворот, милорд, я вернусь anon.",
            pos = "adverb", semanticGroup = "time_l5_archaic",
            fillInBlankDistractors = listOf("yesterday", "lately", "formerly", "recently", "previously", "hitherto", "heretofore", "aforetime", "already", "barely", "hereinafter", "nowadays", "long ago", "last night", "last week", "a year ago")),

        // ── time_l5_literary (5) ──────────────────────────────────────────

        WordEntity(id = 38906, setId = 389, languagePair = "en-ru", rarity = "EPIC",
            original = "twilight years",
            transliteration = "[ˈtwaɪˌlaɪt jɪrz]",
            translation = "закат жизни, поздние годы",
            definition = "The last quiet stage of someone's life — a literary image of fading light at evening.",
            definitionNative = "Последняя тихая пора, когда человек уже стар, — словно гаснущий вечерний свет.",
            example = "Now in his twilight years, the old man lives quietly with his grandchildren.",
            exampleNative = "Сейчас, в свои twilight years, старик тихо живёт с внуками.",
            pos = "noun", semanticGroup = "time_l5_literary", fillInBlankExclusions = listOf(38902L, 38907L, 38908L, 38909L, 38910L),
            fillInBlankDistractors = listOf("teenage years", "school days", "early twenties", "early teens", "late twenties", "student days", "university days", "boyhood years", "schoolboy years", "adolescent years", "formative years", "toddler years", "kindergarten years", "nursery days", "first months", "office hours", "lunch breaks", "evening classes"),
            quizConflicts = listOf(38907L, 38908L)),

        WordEntity(id = 38907, setId = 389, languagePair = "en-ru", rarity = "EPIC",
            original = "autumn of life",
            transliteration = "[ˈɔtəm ʌv laɪf]",
            translation = "осень жизни (поэт.)",
            definition = "The mature later years of a person, when hair turns grey — an image from the seasons.",
            definitionNative = "Зрелая пора, когда дети выросли, а волосы седеют, — образ, взятый из смены сезонов.",
            example = "In the autumn of life, my grandparents finally have time to travel the world.",
            exampleNative = "В autumn of life у моих бабушки и дедушки наконец есть время путешествовать по миру.",
            pos = "noun", semanticGroup = "time_l5_literary", fillInBlankExclusions = listOf(38906L, 38908L, 38909L, 38910L),
            fillInBlankDistractors = listOf("spring of life", "dawn of time", "days of childhood", "first year of school", "morning of youth", "dead of night", "blink of an eye", "heat of the moment", "heat of battle", "middle of nowhere", "line of duty", "height of fashion", "eye of the storm", "hour of need", "court of law", "back of the queue", "start of term", "cradle of civilisation"),
            quizConflicts = listOf(38906L, 38908L)),

        WordEntity(id = 38908, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dotage",
            transliteration = "[ˈdoʊtəʤ]",
            translation = "дряхлость, старческий маразм (книжн.)",
            definition = "The feeble final years of life when memory and judgement weaken — a literary word.",
            definitionNative = "Последние годы, когда человек теряет силы, память и здравомыслие.",
            example = "The old king, now in his dotage, keeps forgetting his own children's names.",
            exampleNative = "Старый король, который теперь в dotage, то и дело забывает имена собственных детей.",
            pos = "noun", semanticGroup = "time_l5_literary", fillInBlankExclusions = listOf(38902L, 38906L, 38907L, 38909L, 38910L),
            fillInBlankDistractors = listOf("prime", "youth", "infancy", "boyhood", "adolescence", "heyday", "childhood", "teens", "twenties", "early thirties", "puberty", "toddlerhood", "cradle", "apprenticeship", "element", "student days", "gap year"),
            quizConflicts = listOf(38906L, 38907L)),

        WordEntity(id = 38909, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sands of time",
            transliteration = "[sændz ʌv taɪm]",
            translation = "пески времени (поэт.)",
            definition = "The passing of years, imagined as grains slipping through an hourglass.",
            definitionNative = "Неумолимый ход лет: крупинки тихо сыплются в стеклянных часах.",
            example = "Many ancient cities lie forgotten, buried by the sands of time.",
            exampleNative = "Многие древние города лежат забытые, погребённые под sands of time.",
            pos = "noun", semanticGroup = "time_l5_literary", fillInBlankExclusions = listOf(38906L, 38907L, 38908L, 38910L),
            fillInBlankDistractors = listOf("days of the week", "signs of spring", "joys of youth", "pangs of hunger", "seeds of doubt", "bonds of friendship", "laws of nature", "wheels of justice", "fruits of labour", "rules of grammar", "tricks of the trade", "ways of the world", "notes of a song", "odds of winning", "rights of man", "halls of fame", "terms of a contract"),
            quizConflicts = listOf(38915L)),

        WordEntity(id = 38910, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "yesteryear",
            transliteration = "[ˈjɛstərˌjɪr]",
            translation = "минувшие годы (поэт./книжн.)",
            definition = "The past, as people fondly remember it — steam trains, old songs and ballroom dances.",
            definitionNative = "Ушедшая пора, о которой вспоминают с теплотой, — паровозы, старые песни, балы.",
            example = "The museum shows steam trains, gas lamps and other everyday objects of yesteryear.",
            exampleNative = "Музей показывает паровозы, газовые фонари и другие обиходные вещи yesteryear.",
            pos = "noun", semanticGroup = "time_l5_literary", fillInBlankExclusions = listOf(38901L, 38902L, 38906L, 38907L, 38908L, 38909L),
            fillInBlankDistractors = listOf("tomorrow", "the future", "next week", "eternity", "midnight", "springtime", "bedtime", "midweek", "infancy", "adolescence", "puberty", "parenthood", "retirement", "dotage", "overtime", "abeyance", "immutability"),
            quizConflicts = listOf(38920L, 38901L, 38902L, 38919L)),

        // ── time_l5_philosophy (5) ────────────────────────────────────────

        WordEntity(id = 38911, setId = 389, languagePair = "en-ru", rarity = "EPIC",
            original = "immutability",
            transliteration = "[ɪˌmjuːtəˈbɪlɪti]",
            translation = "неизменность (филос.)",
            definition = "The quality of never changing — a philosophical and theological term for what stands fixed.",
            definitionNative = "Когда нечто всегда остаётся тем же самым и не поддаётся ни годам, ни людям.",
            example = "Physicists rely on the immutability of natural laws: they are the same everywhere and always.",
            exampleNative = "Физики полагаются на immutability законов природы: они одинаковы везде и всегда.",
            pos = "noun", semanticGroup = "time_l5_philosophy", fillInBlankExclusions = listOf(38912L, 38913L, 38914L, 38915L),
            fillInBlankDistractors = listOf("instability", "transience", "evanescence", "flexibility", "mobility", "novelty", "brevity", "seasonality", "uncertainty", "ambiguity", "fragility", "decline", "abolition", "secrecy", "rarity", "cruelty", "popularity", "coincidence")),

        WordEntity(id = 38912, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "eternalism",
            transliteration = "[ɪˈtɜrnəˌlɪzəm]",
            translation = "этернализм (учение о реальности всех времён)",
            definition = "The philosophical view that past and future are equally real, like a fixed block.",
            definitionNative = "Философский взгляд: прошлое и будущее существуют наравне с сегодняшним днём.",
            example = "For supporters of eternalism, the past and the future are as real as today.",
            exampleNative = "Для сторонников eternalism прошлое и будущее так же реальны, как сегодняшний день.",
            pos = "noun", semanticGroup = "time_l5_philosophy", fillInBlankExclusions = listOf(38911L, 38913L, 38914L, 38915L),
            fillInBlankDistractors = listOf("presentism", "stoicism", "atheism", "pacifism", "materialism", "romanticism", "impressionism", "minimalism", "cubism", "capitalism", "feminism", "vegetarianism", "optimism", "journalism", "tourism", "criticism", "athleticism")),

        WordEntity(id = 38913, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "presentism",
            transliteration = "[ˈprɛzəntˌɪzəm]",
            translation = "презентизм (учение о реальности только настоящего)",
            definition = "The philosophical view that only what is happening now is real — no past, no future.",
            definitionNative = "Философский взгляд: есть лишь то, что происходит сейчас, а прошлого и будущего нет.",
            example = "According to presentism, only the current moment exists: yesterday and tomorrow are not real.",
            exampleNative = "Согласно presentism, существует только текущий момент: вчера и завтра не реальны.",
            pos = "noun", semanticGroup = "time_l5_philosophy", fillInBlankExclusions = listOf(38911L, 38912L, 38914L, 38915L),
            fillInBlankDistractors = listOf("eternalism", "stoicism", "atheism", "pacifism", "materialism", "romanticism", "impressionism", "minimalism", "cubism", "capitalism", "feminism", "vegetarianism", "optimism", "journalism", "tourism", "criticism", "athleticism")),

        WordEntity(id = 38914, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "kairos",
            transliteration = "[ˈkaɪrɑs]",
            translation = "кайрос (самый подходящий момент)",
            definition = "The perfect moment to act, neither too early nor too late — an idea of the ancient Greeks.",
            definitionNative = "Час, когда пора действовать, — ни раньше, ни позже; понятие древних греков.",
            example = "The Greeks called the right moment to act kairos, as opposed to ordinary clock time.",
            exampleNative = "Греки называли верный момент для действия kairos, в отличие от обычного времени на часах.",
            pos = "noun", semanticGroup = "time_l5_philosophy", fillInBlankExclusions = listOf(38911L, 38912L, 38913L, 38915L),
            fillInBlankDistractors = listOf("chronos", "hubris", "nemesis", "catharsis", "logos", "pathos", "ethos", "eros", "agape", "psyche", "chaos", "cosmos", "agora", "nectar", "ambrosia", "democracy", "tragedy")),

        WordEntity(id = 38915, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "chronos",
            transliteration = "[ˈkroʊnɑs]",
            translation = "хронос (линейное измеримое время)",
            definition = "The steady flow of hours and days that a clock can count — an idea of the ancient Greeks.",
            definitionNative = "Ровный ход часов и дней, который можно сосчитать, — понятие древних греков.",
            example = "Clocks and calendars measure chronos, the steady flow of time in Greek thought.",
            exampleNative = "Часы и календари измеряют chronos — ровное течение времени в греческой мысли.",
            pos = "noun", semanticGroup = "time_l5_philosophy", fillInBlankExclusions = listOf(38911L, 38912L, 38913L),
            fillInBlankDistractors = listOf("kairos", "hubris", "nemesis", "catharsis", "logos", "pathos", "ethos", "eros", "agape", "psyche", "chaos", "cosmos", "agora", "nectar", "ambrosia", "democracy", "tragedy"),
            quizConflicts = listOf(38909L)),

        // ── time_l5_chronology_advanced (5) ───────────────────────────────

        WordEntity(id = 38916, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "primordial",
            transliteration = "[praɪˈmɔrdiəl]",
            translation = "первозданный, изначальный (книжн.)",
            definition = "Belonging to the very first ages — older than memory, history, or recorded life.",
            definitionNative = "Из тех времён, когда мир только рождался, — до людей и до истории.",
            example = "In many myths, the gods made the world out of primordial chaos.",
            exampleNative = "Во многих мифах боги создали мир из primordial хаоса.",
            pos = "adjective", semanticGroup = "time_l5_chronology_advanced", fillInBlankExclusions = listOf(38919L),
            fillInBlankDistractors = listOf("modern", "contemporary", "recent", "futuristic", "posthumous", "coeval", "halcyon", "evanescent", "seasonal", "temporary", "weekly", "nightly", "urban", "suburban", "domestic", "bureaucratic", "administrative", "festive"),
            quizConflicts = listOf(38917L, 38918L)),

        WordEntity(id = 38917, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "atavistic",
            transliteration = "[ˌætəˈvɪstɪk]",
            translation = "атавистический, унаследованный от далёких предков",
            definition = "Reverting to a far-back ancestral state — a learned word for an old urge or feature.",
            definitionNative = "О порыве или черте, что достались нам от пращуров, — как страх темноты.",
            example = "His atavistic fear of the dark came from ancestors who hid from predators at night.",
            exampleNative = "Его atavistic страх темноты достался от предков, которые прятались ночью от хищников.",
            pos = "adjective", semanticGroup = "time_l5_chronology_advanced", fillInBlankExclusions = listOf(38916L, 38918L, 38919L, 38921L),
            fillInBlankDistractors = listOf("recent", "modern", "contemporary", "newfound", "futuristic", "temporary", "posthumous", "coeval", "halcyon", "weekly", "urban", "professional", "academic", "legal", "fashionable", "theatrical", "artificial", "bureaucratic"),
            quizConflicts = listOf(38916L, 38918L)),

        WordEntity(id = 38918, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "immemorial",
            transliteration = "[ˌɪməˈmɔriəl]",
            translation = "незапамятный, бытующий с глубокой древности",
            definition = "So old that nobody knows when it began — said of customs, rights and traditions.",
            definitionNative = "Такой старый, что никто не знает, когда он появился, — об обычаях и правах.",
            example = "Nobody knows who first lit the midsummer fire: the villagers simply follow immemorial custom.",
            exampleNative = "Никто не знает, кто первым зажёг костёр в ночь летнего солнцестояния: жители деревни просто следуют immemorial обычаю.",
            pos = "adjective", semanticGroup = "time_l5_chronology_advanced", fillInBlankExclusions = listOf(38916L, 38917L, 38919L),
            quizConflicts = listOf(38901L, 38916L, 38917L, 38902L),
            fillInBlankDistractors = listOf("brand-new", "novel", "newfangled", "short-lived", "momentary", "temporary", "evanescent", "halcyon", "posthumous", "upcoming", "futuristic", "experimental", "sudden", "unborn", "imminent")),

        WordEntity(id = 38919, setId = 389, languagePair = "en-ru", rarity = "EPIC",
            original = "halcyon",
            transliteration = "[ˈhælsiən]",
            translation = "безмятежный, счастливый (о днях; поэт.)",
            definition = "Of a calm bright vanished period — said of years remembered with peaceful longing.",
            definitionNative = "О мирной поре, которую вспоминают с улыбкой и лёгкой грустью.",
            example = "She smiled, remembering the halcyon days of childhood by the warm, peaceful sea.",
            exampleNative = "Она улыбнулась, вспоминая halcyon дни детства у тёплого спокойного моря.",
            pos = "adjective", semanticGroup = "time_l5_chronology_advanced", fillInBlankExclusions = listOf(38916L, 38917L, 38918L),
            fillInBlankDistractors = listOf("gloomy", "stormy", "bleak", "wretched", "miserable", "dreadful", "anxious", "bitter", "stressful", "tedious", "dull", "hungry", "exhausting", "frightening", "posthumous", "coeval", "atavistic"),
            quizConflicts = listOf(38910L)),

        WordEntity(id = 38920, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "aforetime",
            transliteration = "[əˈfɔrˌtaɪm]",
            translation = "в прежние времена (арх.)",
            definition = "In a former age or earlier era — an archaic adverb chiefly found in scripture and old prose.",
            definitionNative = "Давным-давно, много веков назад — слово из Писания и старинных книг.",
            example = "The ruins were aforetime a temple, where priests prayed to forgotten gods.",
            exampleNative = "Эти руины были aforetime храмом, где жрецы молились забытым богам.",
            pos = "adverb", semanticGroup = "time_l5_chronology_advanced",
            fillInBlankDistractors = listOf("anon", "tomorrow", "tonight", "someday", "shortly", "henceforth", "hereinafter", "forthwith", "nowadays", "currently", "momentarily", "hourly", "nightly", "weekly", "annually", "punctually", "hastily"),
            quizConflicts = listOf(38901L, 38902L, 38903L, 38904L, 38910L)),

        // ── time_l5_descriptive_high (5) ──────────────────────────────────

        WordEntity(id = 38921, setId = 389, languagePair = "en-ru", rarity = "EPIC",
            original = "eternal",
            transliteration = "[ɪˈtɜrnəl]",
            translation = "вечный, бесконечный",
            definition = "Lasting without end — used of the soul, the divine, and the deepest hopes of humankind.",
            definitionNative = "Который был, есть и будет всегда, — о душе, божественном и самых больших надеждах.",
            example = "The legend promises eternal youth to anyone who drinks from the magic spring.",
            exampleNative = "Легенда обещает eternal молодость каждому, кто выпьет из волшебного источника.",
            pos = "adjective", semanticGroup = "time_l5_descriptive_high", fillInBlankExclusions = listOf(38922L),
            fillInBlankDistractors = listOf("brief", "fleeting", "momentary", "temporary", "transient", "passing", "short-lived", "evanescent", "partial", "seasonal", "annual", "weekly", "nightly", "hourly", "misspent", "wasted", "posthumous", "coeval")),

        WordEntity(id = 38922, setId = 389, languagePair = "en-ru", rarity = "EPIC",
            original = "evanescent",
            transliteration = "[ˌɛvəˈnɛsənt]",
            translation = "ускользающий, тающий на глазах (книжн.)",
            definition = "Vanishing almost as soon as it appears — used of mist, beauty, and brief joys.",
            definitionNative = "Исчезающий едва ли не сразу же по появлении — о тумане, красоте и кратких радостях.",
            example = "The evanescent morning mist was gone before we could take a photo.",
            exampleNative = "Утренний evanescent туман исчез раньше, чем мы успели сделать снимок.",
            pos = "adjective", semanticGroup = "time_l5_descriptive_high", fillInBlankExclusions = listOf(38917L, 38921L),
            fillInBlankDistractors = listOf("eternal", "everlasting", "permanent", "perpetual", "perennial", "enduring", "lasting", "abiding", "endless", "unchanging", "immemorial", "coeval", "indestructible", "immovable", "solid")),

        WordEntity(id = 38923, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "abeyance",
            transliteration = "[əˈbeɪəns]",
            translation = "временное приостановление (книжн./юр.)",
            definition = "A condition of being held back for a while — the formal pause of a right or process.",
            definitionNative = "Когда дело или право будто замерло и ждёт своего часа.",
            example = "The building plans are in abeyance until the council finds more money.",
            exampleNative = "Планы строительства пребывают в abeyance, пока совет не найдёт больше денег.",
            pos = "noun", semanticGroup = "time_l5_descriptive_high", fillInBlankExclusions = listOf(38924L),
            fillInBlankDistractors = listOf("perpetuity", "retrospect", "hindsight", "adolescence", "dotage", "full bloom", "reverse", "unison", "harmony", "moderation", "captivity", "exile", "mourning", "disguise", "uniform", "orbit", "person", "tears")),

        WordEntity(id = 38924, setId = 389, languagePair = "en-ru", rarity = "EPIC",
            original = "vicissitudes",
            transliteration = "[vɪˈsɪsəˌtuːdz]",
            translation = "превратности (судьбы, времени)",
            definition = "The unpredictable shifts of fortune over time — a literary word for ups and downs of life.",
            definitionNative = "Неожиданные взлёты и падения, которые преподносит нам жизнь.",
            example = "Their friendship survived all the vicissitudes of life: wealth, poverty, war and exile.",
            exampleNative = "Их дружба пережила все vicissitudes жизни: богатство, бедность, войну и изгнание.",
            pos = "noun", semanticGroup = "time_l5_descriptive_high", fillInBlankExclusions = listOf(38906L, 38923L),
            fillInBlankDistractors = listOf("joys", "pleasures", "delights", "blessings", "comforts", "luxuries", "certainties", "routines", "rhythms", "beginnings", "origins", "necessities", "essentials", "facts", "forms", "anniversaries", "birthdays", "celebrations")),

        WordEntity(id = 38925, setId = 389, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "coeval",
            transliteration = "[koʊˈiːvəl]",
            translation = "одного возраста, одной эпохи (с чем-либо; книжн.)",
            definition = "Of the same age or era as something else — a learned word, used of castles, trees or peoples.",
            definitionNative = "Возникший в те же годы, что и другой, — как крепость и её первая башня.",
            example = "The bridge is coeval with the castle: both were built in the twelfth century.",
            exampleNative = "Этот мост coeval с замком: оба построены в двенадцатом веке.",
            pos = "adjective", semanticGroup = "time_l5_descriptive_high", fillInBlankExclusions = listOf(38921L, 38922L),
            fillInBlankDistractors = listOf("identical", "interchangeable", "incompatible", "familiar", "acquainted", "popular", "crowded", "friendly", "patient", "pleased", "satisfied", "content", "angry", "bored", "busy", "obsessed")),
    )
}
