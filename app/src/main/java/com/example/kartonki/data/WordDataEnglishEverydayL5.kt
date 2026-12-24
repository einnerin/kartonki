package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Повседневная жизнь (level 5, носитель языка).
 *
 * Set 329: «Повседневная жизнь: носитель языка» — архаичная и поэтическая
 * лексика повседневности: устаревшие глаголы, литературные прилагательные,
 * редкие заимствованные концепции и архаизмы (C2+).
 *
 * Распределение редкости: 22 LEGENDARY + 3 EPIC — два смежных уровня шкалы.
 *
 * Дополняет уже существующие сеты темы «Повседневная жизнь»:
 *   - Set 25  (WordDataEnglish.kt)         — L2 UNCOMMON (привычки, расписание).
 *   - Set 256 (WordDataEnglishBatch5.kt)   — L2 COMMON/UNCOMMON (распорядок дня).
 *   - Set 265 (WordDataEnglishBatch8.kt)   — L1 COMMON/UNCOMMON (месяцы, сезоны, погода).
 *   - Set 327 (WordDataEnglishEverydayL3.kt) — L3 UNCOMMON/RARE (тонкая бытовая лексика).
 *   - Set 328 (параллельно) — L4 RARE/EPIC (более «земная» C1-лексика быта).
 *
 * Слова setId=329 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   everyday_archaic_wandering — gallivant, perambulate, peregrinate, wend, meander
 *   everyday_archaic_repose    — repose, slumber, drowse, reverie, torpor
 *   everyday_archaic_moods     — languid, listless, rueful, melancholic, dour
 *   everyday_borrowed_concepts — ennui, weltschmerz, schadenfreude, sangfroid, savoir-faire
 *   everyday_archaic_quirks    — cantankerous, doddery, dotty, twee, finicky
 *
 * Word IDs: 32901..32925 (setId × 100 + position).
 */
object WordDataEnglishEverydayL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 329, name = "Повседневная жизнь",
            description = "Архаичная и поэтическая лексика повседневности: устаревшие слова, идиомы носителя, литературные обороты",
            languagePair = "en-ru",
            topic = "Повседневная жизнь", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── everyday_archaic_wandering (5) ────────────────────────────────

        WordEntity(id = 32901, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gallivant", transliteration = "[ˈɡæləvænt]", translation = "шляться (праздно, ради развлечений)",
            definition = "To go around having fun in many places — without any serious purpose.",
            definitionNative = "Слоняться то тут, то там и веселиться — без всякой серьёзной цели.",
            example = "You can't gallivant around town every night and still expect good marks.",
            exampleNative = "Нельзя каждый вечер gallivant по городу и при этом ждать хороших оценок.",
            pos = "verb", semanticGroup = "everyday_archaic_wandering", fillInBlankExclusions = listOf(32902L, 32903L, 32904L, 32905L),
            fillInBlankDistractors = listOf("sail", "swim", "row", "climb", "settle", "migrate", "emigrate", "dive", "land", "crouch", "kneel", "doze", "snore", "hibernate", "retire", "graze"),
            quizConflicts = listOf(32904L, 32905L, 32902L, 32903L)),

        WordEntity(id = 32902, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "perambulate", transliteration = "[pəˈræmbjəleɪt]", translation = "прогуливаться (важно, степенно)",
            definition = "To walk about slowly and with dignity — like a gentleman in a park.",
            definitionNative = "Расхаживать неспешно и с достоинством — как джентльмен в парке.",
            example = "In the painting, gentlemen in top hats perambulate slowly around the park.",
            exampleNative = "На картине джентльмены в цилиндрах неторопливо perambulate по парку.",
            pos = "verb", semanticGroup = "everyday_archaic_wandering", fillInBlankExclusions = listOf(32901L, 32903L, 32904L, 32905L),
            fillInBlankDistractors = listOf("sprint", "gallop", "rush", "race", "dash", "hurtle", "bolt", "scurry", "charge", "stampede", "slither", "swim", "fly", "sail", "dive", "snore"),
            quizConflicts = listOf(32904L, 32905L, 32901L, 32903L)),

        WordEntity(id = 32903, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "peregrinate", transliteration = "[ˈpɛrəɡrəneɪt]", translation = "странствовать (по дальним краям)",
            definition = "To travel from place to place — usually far and for a long time.",
            definitionNative = "Долго путешествовать из одного места в другое, часто за моря и горы.",
            example = "After retiring, he hoped to peregrinate across Asia for a year, visiting ancient temples.",
            exampleNative = "Выйдя на пенсию, он надеялся целый год peregrinate по Азии, посещая древние храмы.",
            pos = "verb", semanticGroup = "everyday_archaic_wandering", fillInBlankExclusions = listOf(32901L, 32902L, 32904L, 32905L),
            fillInBlankDistractors = listOf("settle", "dwell", "commute", "dash", "sprint", "tiptoe", "limp", "stumble", "loiter", "hover", "swim", "kneel", "doze", "sit", "lean", "evaporate"),
            quizConflicts = listOf(32904L, 32905L, 32901L, 32902L)),

        WordEntity(id = 32904, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "wend", transliteration = "[wɛnd]", translation = "держать путь, направляться (старин.)",
            definition = "To go on your way slowly — old word for moving toward a place.",
            definitionNative = "Неспешно идти или ехать к нужному месту, часто не самой короткой дорогой.",
            example = "Late each evening, the shepherds wend their way home through the hills.",
            exampleNative = "Каждый день поздно вечером пастухи wend домой через холмы.",
            pos = "verb", semanticGroup = "everyday_archaic_wandering", fillInBlankExclusions = listOf(32901L, 32902L, 32903L, 32905L),
            fillInBlankDistractors = listOf("cross", "leave", "reach", "enter", "visit", "escort", "chase", "carry", "guard", "admire", "deliver", "borrow", "measure", "collect", "welcome", "polish"),
            quizConflicts = listOf(32905L, 32901L, 32902L, 32903L)),

        WordEntity(id = 32905, setId = 329, languagePair = "en-ru", rarity = "EPIC",
            original = "meander", transliteration = "[miˈændər]", translation = "блуждать, петлять (без цели)",
            definition = "To move along a winding path — slowly and without any clear plan.",
            definitionNative = "Двигаться по извилистой тропе — неторопливо и без чёткого плана.",
            example = "With nowhere to be, we let ourselves meander through the narrow old streets.",
            exampleNative = "Торопиться нам было некуда, и мы позволили себе meander по узким старым улочкам.",
            pos = "verb", semanticGroup = "everyday_archaic_wandering", fillInBlankExclusions = listOf(32901L, 32902L, 32903L, 32904L),
            fillInBlankDistractors = listOf("sprint", "rush", "race", "dash", "hurtle", "gallop", "scurry", "bolt", "charge", "stampede", "commute", "limp", "stagger", "kneel", "vanish", "collapse"),
            quizConflicts = listOf(32904L, 32901L, 32902L, 32903L)),

        // ── everyday_archaic_repose (5) ───────────────────────────────────

        WordEntity(id = 32906, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "repose", transliteration = "[rɪˈpoʊz]", translation = "покой, отдых (поэтич.)",
            definition = "A calm state of resting body and mind — like quiet evening hours.",
            definitionNative = "Тихое состояние, когда тело и ум расслаблены, — как в безмятежный вечер.",
            example = "After a lifetime of hard work, the old sailor finally found repose by the sea.",
            exampleNative = "После целой жизни тяжёлого труда старый моряк наконец обрёл repose у моря.",
            pos = "noun", semanticGroup = "everyday_archaic_repose", fillInBlankExclusions = listOf(32907L, 32909L, 32910L),
            fillInBlankDistractors = listOf("exhaustion", "anxiety", "stress", "panic", "tension", "fatigue", "turmoil", "boredom", "toil", "labour", "haste", "hurry", "chaos", "noise", "fuss", "traffic"),
            quizConflicts = listOf(32907L, 32908L, 32909L, 32910L, 32919L)),

        WordEntity(id = 32907, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "slumber", transliteration = "[ˈslʌmbər]", translation = "дремота, безмятежный сон",
            definition = "A peaceful, gentle sleep — the kind babies have under a warm blanket.",
            definitionNative = "Мирное забытьё с закрытыми глазами — как у младенца под тёплым одеялом.",
            example = "The baby fell into a deep slumber in her mother's arms.",
            exampleNative = "Малышка погрузилась в глубокий slumber на руках у мамы.",
            pos = "noun", semanticGroup = "everyday_archaic_repose", fillInBlankExclusions = listOf(32906L, 32909L, 32910L, 32916L, 32917L),
            fillInBlankDistractors = listOf("yawn", "snore", "pillow", "cradle", "lullaby", "blanket", "conversation", "debate", "argument", "discussion", "crisis", "hole", "ditch", "puddle", "well", "lake", "trap"),
            quizConflicts = listOf(32906L, 32908L, 32909L, 32910L)),

        WordEntity(id = 32908, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "drowse", transliteration = "[draʊz]", translation = "клевать носом, пребывать в полусне",
            definition = "To sit half asleep — eyes drifting closed, head nodding gently.",
            definitionNative = "Сидеть и понемногу отключаться: глаза слипаются, голова мягко клонится вниз.",
            example = "After a big lunch, Grandad would drowse in his armchair with his eyes half closed.",
            exampleNative = "После сытного обеда дедушка, бывало, drowse в своём кресле с полузакрытыми глазами.",
            pos = "verb", semanticGroup = "everyday_archaic_repose",
            fillInBlankDistractors = listOf("sprint", "gallop", "leap", "hurry", "march", "jog", "wrestle", "juggle", "dash", "dance", "swim", "climb", "skate", "commute", "hike", "stroll"),
            quizConflicts = listOf(32906L, 32907L, 32909L, 32910L)),

        WordEntity(id = 32909, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "reverie", transliteration = "[ˈrɛvəri]", translation = "мечтание, задумчивость",
            definition = "A pleasant daydream — your mind drifts off and forgets the world.",
            definitionNative = "Приятный поток грёз — мысли уплывают и забывают окружающий мир.",
            example = "The phone rang and woke her from a pleasant reverie about summer by the sea.",
            exampleNative = "Зазвонил телефон и вырвал её из приятного reverie о лете у моря.",
            pos = "noun", semanticGroup = "everyday_archaic_repose", fillInBlankExclusions = listOf(32906L, 32907L, 32910L, 32916L, 32917L),
            fillInBlankDistractors = listOf("nightmare", "lecture", "speech", "novel", "letter", "article", "melody", "brochure", "postcard", "poster", "meeting", "quarrel", "picnic", "meal", "breeze", "walk"),
            quizConflicts = listOf(32906L, 32907L, 32908L, 32910L)),

        WordEntity(id = 32910, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "torpor", transliteration = "[ˈtɔːrpər]", translation = "оцепенение, апатичная сонливость",
            definition = "A heavy, dreamy stillness — body and mind too sluggish to stir.",
            definitionNative = "Тяжёлая, дремотная неподвижность — ни телу, ни уму не хочется шевелиться.",
            example = "The midday heat reduced the whole village to a state of drowsy torpor.",
            exampleNative = "Полуденная жара погрузила всю деревню в состояние дремотного torpor.",
            pos = "noun", semanticGroup = "everyday_archaic_repose", fillInBlankExclusions = listOf(32906L, 32907L, 32909L, 32916L),
            fillInBlankDistractors = listOf("excitement", "panic", "enthusiasm", "terror", "anger", "celebration", "haste", "fury", "alertness", "energy", "activity", "rage", "joy", "ambition", "chaos", "vigour"),
            quizConflicts = listOf(32906L, 32907L, 32908L, 32909L, 32911L, 32912L, 32916L)),

        // ── everyday_archaic_moods (5) ────────────────────────────────────

        WordEntity(id = 32911, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "languid", transliteration = "[ˈlæŋɡwɪd]", translation = "томный, вялый",
            definition = "Soft and slow — moving without energy, as on a long warm afternoon.",
            definitionNative = "Мягкий и неторопливый — без энергии, как в долгий тёплый день.",
            example = "Too hot to get up, she gave a languid wave from the hammock.",
            exampleNative = "Вставать было слишком жарко, и она ответила из гамака languid взмахом руки.",
            pos = "adjective", semanticGroup = "everyday_archaic_moods", fillInBlankExclusions = listOf(32912L, 32913L, 32914L, 32915L, 32922L, 32923L),
            fillInBlankDistractors = listOf("frantic", "violent", "furious", "wild", "powerful", "rapid", "forceful", "fierce", "panicked", "threatening", "brisk", "hostile", "murderous", "brutal", "deafening"),
            quizConflicts = listOf(32910L, 32912L, 32914L, 32922L)),

        WordEntity(id = 32912, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "listless", transliteration = "[ˈlɪstləs]", translation = "апатичный, безучастный",
            definition = "Without interest or energy — nothing seems worth doing today.",
            definitionNative = "Без интереса и сил — ничто не кажется достойным внимания.",
            example = "The flu left him so listless that he didn't even want to watch cartoons.",
            exampleNative = "После гриппа он стал таким listless, что не хотел даже смотреть мультики.",
            pos = "adjective", semanticGroup = "everyday_archaic_moods", fillInBlankExclusions = listOf(32911L, 32913L, 32914L, 32915L, 32921L, 32923L),
            fillInBlankDistractors = listOf("energetic", "cheerful", "lively", "curious", "enthusiastic", "active", "eager", "excited", "playful", "healthy", "strong", "talkative", "motivated", "joyful", "ambitious", "alert"),
            quizConflicts = listOf(32910L, 32911L, 32914L, 32916L, 32922L)),

        WordEntity(id = 32913, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "rueful", transliteration = "[ˈruːfəl]", translation = "виновато-печальный, сокрушённый",
            definition = "Showing soft regret — half-smiling at one's own mistake or loss.",
            definitionNative = "Грустно улыбающийся собственному промаху — с лёгкой досадой на себя.",
            example = "With a rueful smile, he admitted that the burnt cake was his fault.",
            exampleNative = "С rueful улыбкой он признал, что торт подгорел по его вине.",
            pos = "adjective", semanticGroup = "everyday_archaic_moods", fillInBlankExclusions = listOf(32911L, 32912L, 32914L, 32915L, 32921L, 32922L, 32923L, 32924L),
            quizConflicts = listOf(32914L, 32915L),
            fillInBlankDistractors = listOf("triumphant", "boastful", "menacing", "sinister", "victorious", "delighted", "vicious", "greedy", "joyful", "threatening", "hateful", "jubilant", "furious", "hostile", "cruel")),

        WordEntity(id = 32914, setId = 329, languagePair = "en-ru", rarity = "EPIC",
            original = "melancholic", transliteration = "[mɛlənˈkɒlɪk]", translation = "меланхоличный (грустно-задумчивый)",
            definition = "Filled with a soft, deep sadness — like an autumn evening alone.",
            definitionNative = "Наполненный мягкой, глубокой печалью — как осенний вечер в одиночестве.",
            example = "The melancholic tune made everyone think of lost love, and some wept.",
            exampleNative = "Эта melancholic мелодия заставила всех вспомнить о потерянной любви, и некоторые заплакали.",
            pos = "adjective", semanticGroup = "everyday_archaic_moods", fillInBlankExclusions = listOf(32911L, 32912L, 32913L, 32915L, 32921L, 32923L, 32924L, 32925L),
            fillInBlankDistractors = listOf("cheerful", "jolly", "upbeat", "playful", "funny", "energetic", "festive", "lively", "joyful", "merry", "comic", "silly", "bouncy", "triumphant", "humorous", "carefree"),
            quizConflicts = listOf(32911L, 32912L, 32913L, 32915L, 32916L, 32917L)),

        WordEntity(id = 32915, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dour", transliteration = "[dʊr]", translation = "хмурый, суровый (неулыбчивый)",
            definition = "Stern and silent — face set hard, no warmth in voice or look.",
            definitionNative = "Мрачный и неприветливый — лицо каменное, без тепла в голосе и взгляде.",
            example = "The dour guard never smiled and answered every question with a grunt.",
            exampleNative = "Этот dour охранник никогда не улыбался и на любой вопрос отвечал ворчанием.",
            pos = "adjective", semanticGroup = "everyday_archaic_moods", fillInBlankExclusions = listOf(32911L, 32912L, 32913L, 32914L, 32921L, 32922L, 32923L, 32924L, 32925L),
            fillInBlankDistractors = listOf("cheerful", "friendly", "talkative", "jolly", "chatty", "charming", "hospitable", "sociable", "bubbly", "polite", "playful", "witty", "merry", "outgoing", "enthusiastic", "amusing"),
            quizConflicts = listOf(32913L, 32914L, 32921L)),

        // ── everyday_borrowed_concepts (5) ────────────────────────────────

        WordEntity(id = 32916, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ennui", transliteration = "[ɑnˈwiː]", translation = "томительная скука, тоска",
            definition = "A deep, weary boredom with everything — life feels grey and pointless.",
            definitionNative = "Глубокая, усталая пресыщенность всем — жизнь кажется серой и пустой.",
            example = "Rich and idle, he had seen everything, and nothing could cure his ennui.",
            exampleNative = "Богатый и праздный, он повидал всё, и ничто не могло излечить его ennui.",
            pos = "noun", semanticGroup = "everyday_borrowed_concepts", fillInBlankExclusions = listOf(32906L, 32907L, 32909L, 32910L, 32917L, 32918L, 32919L, 32920L),
            fillInBlankDistractors = listOf("happiness", "enthusiasm", "joy", "excitement", "delight", "optimism", "energy", "courage", "patience", "wisdom", "kindness", "generosity", "talent", "wealth", "success", "luck"),
            quizConflicts = listOf(32910L, 32912L, 32914L, 32917L)),

        WordEntity(id = 32917, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "weltschmerz", transliteration = "[ˈvɛltʃmɛrts]", translation = "мировая скорбь (тоска по идеалу)",
            definition = "A sorrow at how the world falls short of what one dreamed it could be.",
            definitionNative = "Печаль от того, что жизнь вокруг далека от мечты о ней.",
            example = "The poet's weltschmerz grew every time the world fell short of his dreams.",
            exampleNative = "У поэта weltschmerz росла каждый раз, когда мир не дотягивал до его мечты.",
            pos = "noun", semanticGroup = "everyday_borrowed_concepts", fillInBlankExclusions = listOf(32909L, 32916L, 32918L, 32919L, 32920L),
            fillInBlankDistractors = listOf("happiness", "optimism", "joy", "delight", "gratitude", "enthusiasm", "satisfaction", "excitement", "confidence", "pride", "cheerfulness", "hope", "admiration", "wealth", "luck"),
            quizConflicts = listOf(32914L, 32916L)),

        WordEntity(id = 32918, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "schadenfreude", transliteration = "[ˈʃɑdənfrɔɪdə]", translation = "злорадство",
            definition = "A quiet pleasure at another person's small misfortune — half-hidden, half-shameful.",
            definitionNative = "Тайное удовольствие от чужой неудачи — немного стыдное.",
            example = "She couldn't hide her schadenfreude when her boastful rival came last.",
            exampleNative = "Она не могла скрыть schadenfreude, когда её хвастливая соперница пришла последней.",
            pos = "noun", semanticGroup = "everyday_borrowed_concepts", fillInBlankExclusions = listOf(32916L, 32917L, 32919L, 32920L),
            fillInBlankDistractors = listOf("envy", "jealousy", "grief", "despair", "homesickness", "loneliness", "nostalgia", "fear", "heartbreak", "panic", "modesty", "shyness", "hunger", "thirst", "vocabulary")),

        WordEntity(id = 32919, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sangfroid", transliteration = "[sɑŋˈfrwɑ]", translation = "хладнокровие, самообладание",
            definition = "Cool steadiness in danger — calm hands and a calm voice when others panic.",
            definitionNative = "Спокойная выдержка перед опасностью — твёрдые руки, ровный голос.",
            example = "While everyone else panicked, the pilot landed the damaged plane with complete sangfroid.",
            exampleNative = "Пока все остальные паниковали, пилот с полным sangfroid посадил повреждённый самолёт.",
            pos = "noun", semanticGroup = "everyday_borrowed_concepts", fillInBlankExclusions = listOf(32906L, 32916L, 32917L, 32918L, 32920L),
            quizConflicts = listOf(32920L, 32906L),
            fillInBlankDistractors = listOf("panic", "terror", "hysteria", "confusion", "despair", "horror", "anxiety", "fear", "cowardice", "chaos", "hesitation", "rage", "alarm", "misery", "clumsiness")),

        WordEntity(id = 32920, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "savoir-faire", transliteration = "[ˌsævwɑrˈfɛr]", translation = "светская сноровка, умение себя держать",
            definition = "An easy skill at handling tricky social moments without any awkwardness.",
            definitionNative = "Способность легко и тактично выйти из любой неловкой ситуации в обществе.",
            example = "With perfect savoir-faire, the hostess calmed two quarrelling guests and saved the party.",
            exampleNative = "С безупречной savoir-faire хозяйка успокоила двух ссорящихся гостей и спасла вечеринку.",
            pos = "noun", semanticGroup = "everyday_borrowed_concepts", fillInBlankExclusions = listOf(32916L, 32917L, 32918L, 32919L),
            fillInBlankDistractors = listOf("rudeness", "clumsiness", "awkwardness", "panic", "shyness", "cruelty", "ignorance", "laziness", "cowardice", "greed", "stupidity", "jealousy", "carelessness", "arrogance", "confusion", "impatience"),
            quizConflicts = listOf(32919L)),

        // ── everyday_archaic_quirks (5) ───────────────────────────────────

        WordEntity(id = 32921, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cantankerous", transliteration = "[kænˈtæŋkərəs]", translation = "сварливый, склочный",
            definition = "Always ready to argue and complain — hard to please and quick to scold.",
            definitionNative = "Всегда готовый спорить, ворчать и жаловаться на всех вокруг.",
            example = "Our cantankerous neighbour argues with everyone and complains about everything.",
            exampleNative = "Наш cantankerous сосед со всеми спорит и на всё жалуется.",
            pos = "adjective", semanticGroup = "everyday_archaic_quirks", fillInBlankExclusions = listOf(32913L, 32915L, 32922L, 32923L, 32924L, 32925L),
            fillInBlankDistractors = listOf("friendly", "cheerful", "easygoing", "polite", "gentle", "shy", "kind", "patient", "charming", "tolerant", "generous", "agreeable", "modest", "considerate", "peaceful", "sweet"),
            quizConflicts = listOf(32915L, 32925L)),

        WordEntity(id = 32922, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "doddery", transliteration = "[ˈdɒdəri]", translation = "немощный, дряхлый (от старости)",
            definition = "Weak and shaky from old age — slow on the feet, hands not quite steady.",
            definitionNative = "Слабый и нетвёрдый на ногах из-за преклонных лет — руки дрожат, шаг шаткий.",
            example = "Grandad is a bit doddery now and needs a stick to cross the room.",
            exampleNative = "Дедушка теперь немного doddery, и ему нужна палка, чтобы пройти через комнату.",
            pos = "adjective", semanticGroup = "everyday_archaic_quirks", fillInBlankExclusions = listOf(32911L, 32913L, 32914L, 32921L, 32923L, 32924L, 32925L),
            fillInBlankDistractors = listOf("athletic", "energetic", "nimble", "muscular", "agile", "lively", "sporty", "strong", "youthful", "graceful", "adventurous", "fast", "healthy", "fit", "vigorous", "fearless"),
            quizConflicts = listOf(32912L, 32923L, 32911L)),

        WordEntity(id = 32923, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dotty", transliteration = "[ˈdɒti]", translation = "чудаковатый, слегка не в себе",
            definition = "A bit cracked in the head — harmless, fond of odd ideas and habits.",
            definitionNative = "Безобидно помешанный — со странными идеями и забавными привычками.",
            example = "My aunt has grown slightly dotty and now says goodnight to her teapots.",
            exampleNative = "Моя тётя стала слегка dotty и теперь желает своим чайникам спокойной ночи.",
            pos = "adjective", semanticGroup = "everyday_archaic_quirks", fillInBlankExclusions = listOf(32911L, 32912L, 32913L, 32914L, 32915L, 32921L, 32922L, 32924L, 32925L),
            fillInBlankDistractors = listOf("sensible", "practical", "logical", "rational", "realistic", "strict", "businesslike", "punctual", "organised", "athletic", "wealthy", "famous", "fashionable", "stylish", "elegant", "muscular"),
            quizConflicts = listOf(32922L)),

        WordEntity(id = 32924, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "twee", transliteration = "[twiː]", translation = "приторно-милый, слащавый",
            definition = "Cute in a way that tries too hard — pink ribbons and tiny porcelain cats.",
            definitionNative = "Нарочито хорошенький до раздражения — всюду розовые ленточки и фарфоровые котята.",
            example = "The gift shop was unbearably twee: lace hearts, pastel bows and kittens on every cup.",
            exampleNative = "Сувенирная лавка была невыносимо twee: кружевные сердечки, пастельные бантики и котята на каждой чашке.",
            pos = "adjective", semanticGroup = "everyday_archaic_quirks", fillInBlankExclusions = listOf(32921L, 32922L, 32923L, 32925L),
            fillInBlankDistractors = listOf("gloomy", "modern", "plain", "simple", "minimalist", "masculine", "grim", "empty", "dark", "sinister", "bare", "industrial", "sporty", "formal", "scary")),

        WordEntity(id = 32925, setId = 329, languagePair = "en-ru", rarity = "EPIC",
            original = "finicky", transliteration = "[ˈfɪnɪki]", translation = "привередливый, разборчивый",
            definition = "Hard to please about small details — even the spoon must be just right.",
            definitionNative = "Такой, которому трудно угодить в мелочах — даже ложка должна быть «та самая».",
            example = "She's so finicky about food that she picks out every tiny piece of onion.",
            exampleNative = "Она настолько finicky в еде, что выковыривает каждый крошечный кусочек лука.",
            pos = "adjective", semanticGroup = "everyday_archaic_quirks", fillInBlankExclusions = listOf(32912L, 32915L, 32921L, 32922L, 32923L, 32924L),
            fillInBlankDistractors = listOf("relaxed", "easygoing", "careless", "greedy", "enthusiastic", "indifferent", "casual", "flexible", "generous", "tolerant", "excited", "adventurous", "open-minded", "grateful", "ignorant", "cheerful"),
            quizConflicts = listOf(32921L)),
    )
}
