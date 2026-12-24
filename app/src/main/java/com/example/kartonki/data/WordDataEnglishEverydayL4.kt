package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Повседневная жизнь (level 4, профессиональный).
 *
 * Set 328: «Повседневная жизнь: профессиональный» — C1-лексика быта:
 * нестандартные глаголы движения, тонкие эмоциональные оттенки,
 * литературные описания состояний и идиоматические концепции переполоха.
 *
 * Распределение редкости: 6 RARE + 19 EPIC — два смежных уровня шкалы (B2→C1).
 *
 * Дополняет уже существующие сеты темы «Повседневная жизнь»:
 *   - Set 25  (WordDataEnglish.kt)            — L2 UNCOMMON (привычки, расписание).
 *   - Set 256 (WordDataEnglishBatch5.kt)      — L2 COMMON/UNCOMMON (распорядок дня).
 *   - Set 265 (WordDataEnglishBatch8.kt)      — L1 COMMON/UNCOMMON (месяцы, сезоны, погода).
 *   - Set 327 (WordDataEnglishEverydayL3.kt)  — L3 UNCOMMON/RARE (тонкие действия и эмоции).
 *
 * Слова setId=328 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   everyday_motion        — loiter, saunter, traipse, prowl, dither
 *   everyday_irked         — peeved, exasperated, vexed, indignant, disgruntled
 *   everyday_appeased      — mollified, placated, wistful, forlorn, morose
 *   everyday_drudgery      — drudgery, tedium, malaise, doldrums, lassitude
 *   everyday_commotion     — upheaval, kerfuffle, hubbub, brouhaha, palaver
 *
 * Word IDs: 32801..32825 (setId × 100 + position).
 */
object WordDataEnglishEverydayL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 328, name = "Повседневная жизнь",
            description = "Идиоматические обороты и нестандартные выражения повседневной речи носителя",
            languagePair = "en-ru",
            topic = "Повседневная жизнь", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ── everyday_motion (5) ──────────────────────────────────────────

        WordEntity(id = 32801, setId = 328, languagePair = "en-ru", rarity = "RARE",
            original = "loiter", transliteration = "[ˈlɔɪtər]", translation = "слоняться без дела",
            definition = "To stand or move slowly in a public place without any clear purpose.",
            definitionNative = "Стоять или медленно передвигаться в общественном месте без ясной цели.",
            example = "The shopkeeper hates it when teenagers loiter by the door for hours, buying nothing.",
            exampleNative = "Продавец терпеть не может, когда подростки часами loiter у двери и ничего не покупают.",
            pos = "verb", semanticGroup = "everyday_motion", fillInBlankExclusions = listOf(32802L, 32803L, 32804L, 32805L),
            fillInBlankDistractors = listOf("arrive", "depart", "hurry", "gallop", "commute", "hike", "stumble", "escape", "vanish", "emigrate", "faint", "dive", "retire", "invest", "land", "evaporate"),
            quizConflicts = listOf(32802L, 32803L, 32804L)),

        WordEntity(id = 32802, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "saunter", transliteration = "[ˈsɔːntər]", translation = "вальяжно прохаживаться",
            definition = "To walk in a relaxed and confident manner — without any rush at all.",
            definitionNative = "Идти расслабленно и уверенно — совершенно не торопясь.",
            example = "There was no hurry, so we decided to saunter along the seafront with ice creams.",
            exampleNative = "Спешить было некуда, и мы решили saunter по набережной с мороженым.",
            pos = "verb", semanticGroup = "everyday_motion", fillInBlankExclusions = listOf(32801L, 32803L, 32804L, 32805L),
            fillInBlankDistractors = listOf("sprint", "rush", "race", "dash", "gallop", "hurtle", "flee", "limp", "stagger", "crawl", "stumble", "tremble", "collapse", "shiver", "faint", "sneeze"),
            quizConflicts = listOf(32801L, 32803L, 32804L)),

        WordEntity(id = 32803, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "traipse", transliteration = "[treɪps]", translation = "тащиться (устало и долго)",
            definition = "To walk a long way in a tired or unwilling manner — usually pointlessly.",
            definitionNative = "Нехотя брести пешком куда-то далеко, еле переставляя ноги, — обычно без особого смысла.",
            example = "My feet ached because we had to traipse round six shops to find milk.",
            exampleNative = "У меня болели ноги, потому что нам пришлось traipse по шести магазинам, чтобы найти молоко.",
            pos = "verb", semanticGroup = "everyday_motion", fillInBlankExclusions = listOf(32801L, 32802L, 32804L, 32805L),
            quizConflicts = listOf(32801L, 32802L, 32804L),
            fillInBlankDistractors = listOf("sail", "fly", "float", "swim", "row", "climb", "dive", "hover", "surf", "lean", "kneel", "crouch", "doze", "sit", "parachute")),

        WordEntity(id = 32804, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "prowl", transliteration = "[praʊl]", translation = "красться, рыскать",
            definition = "To move quietly through a place looking for something — like a hunting cat.",
            definitionNative = "Бесшумно бродить в поисках добычи — словно кошка на ночной охоте.",
            example = "At night, hungry wolves prowl around the farm, looking for sheep.",
            exampleNative = "По ночам голодные волки prowl вокруг фермы в поисках овец.",
            pos = "verb", semanticGroup = "everyday_motion", fillInBlankExclusions = listOf(32801L, 32802L, 32803L, 32805L),
            fillInBlankDistractors = listOf("graze", "waddle", "slither", "flutter", "perch", "nest", "hatch", "hibernate", "swim", "sail", "dance", "queue", "doze", "kneel", "commute", "skate"),
            quizConflicts = listOf(32801L, 32802L, 32803L)),

        WordEntity(id = 32805, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "dither", transliteration = "[ˈdɪðər]", translation = "мяться, не решаться",
            definition = "To hesitate nervously between choices — unable to decide what to do.",
            definitionNative = "Нервно колебаться между вариантами — и никак не сделать выбор.",
            example = "Some people dither over the menu for so long that the kitchen closes.",
            exampleNative = "Некоторые так долго dither над меню, что кухня закрывается.",
            pos = "verb", semanticGroup = "everyday_motion", fillInBlankExclusions = listOf(32801L, 32802L, 32803L, 32804L),
            fillInBlankDistractors = listOf("hurry", "race", "leap", "wander", "stroll", "march", "gallop", "limp", "crawl", "boast", "blush", "shiver", "sneeze", "snore", "faint", "vanish")),

        // ── everyday_irked (5) ───────────────────────────────────────────

        WordEntity(id = 32806, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "peeved", transliteration = "[piːvd]", translation = "раздосадованный (мелочью)",
            definition = "Mildly annoyed by something small — irritated more than truly angry.",
            definitionNative = "Слегка раздражённый из-за пустяка — скорее задетый, чем по-настоящему злой.",
            example = "Mum was slightly peeved that nobody had thanked her for dinner.",
            exampleNative = "Мама была слегка peeved из-за того, что никто не поблагодарил её за ужин.",
            pos = "adjective", semanticGroup = "everyday_irked", fillInBlankExclusions = listOf(32807L, 32808L, 32809L, 32810L),
            fillInBlankDistractors = listOf("delighted", "grateful", "flattered", "thrilled", "relieved", "proud", "overjoyed", "pleased", "honoured", "glad", "satisfied", "hopeful", "optimistic", "ecstatic", "thankful"),
            quizConflicts = listOf(32807L, 32808L, 32809L, 32810L, 32815L)),

        WordEntity(id = 32807, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "exasperated", transliteration = "[ɪɡˈzæspəreɪtɪd]", translation = "выведенный из себя",
            definition = "Deeply frustrated after long-running annoyance — patience finally worn thin.",
            definitionNative = "Окончательно потерявший терпение: что-то раздражало слишком долго.",
            example = "The teacher was exasperated after asking the noisy class to be quiet ten times.",
            exampleNative = "Учительница была exasperated: она уже десять раз просила шумный класс вести себя тихо.",
            pos = "adjective", semanticGroup = "everyday_irked", fillInBlankExclusions = listOf(32806L, 32808L, 32809L, 32810L),
            fillInBlankDistractors = listOf("delighted", "relaxed", "refreshed", "grateful", "thrilled", "flattered", "overjoyed", "cheerful", "contented", "proud", "honoured", "carefree", "satisfied", "comforted", "enchanted", "inspired"),
            quizConflicts = listOf(32808L, 32809L, 32810L, 32806L)),

        WordEntity(id = 32808, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "vexed", transliteration = "[vɛkst]", translation = "раздражённый, задетый",
            definition = "Worried and annoyed at the same time — bothered by an unpleasant problem.",
            definitionNative = "Одновременно встревоженный и недовольный — выбитый из равновесия неприятной проблемой.",
            example = "Grandpa was vexed by the constant barking that ruined his afternoon nap.",
            exampleNative = "Дедушка был vexed постоянным лаем, который испортил ему послеобеденный сон.",
            pos = "adjective", semanticGroup = "everyday_irked", fillInBlankExclusions = listOf(32806L, 32807L, 32809L, 32810L, 32815L),
            fillInBlankDistractors = listOf("delighted", "thrilled", "charmed", "comforted", "flattered", "encouraged", "inspired", "enchanted", "soothed", "honoured", "impressed", "cheered", "relaxed", "reassured", "rewarded", "persuaded"),
            quizConflicts = listOf(32806L, 32807L, 32809L, 32810L, 32815L)),

        WordEntity(id = 32809, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "indignant", transliteration = "[ɪnˈdɪɡnənt]", translation = "возмущённый (несправедливостью)",
            definition = "Angry because of something seen as unfair or insulting to one's honour.",
            definitionNative = "Сердитый из-за того, что с кем-то поступили нечестно или оскорбительно.",
            example = "He was indignant when he was punished for something his brother had done.",
            exampleNative = "Он был indignant, когда его наказали за то, что сделал его брат.",
            pos = "adjective", semanticGroup = "everyday_irked", fillInBlankExclusions = listOf(32806L, 32807L, 32808L, 32810L),
            quizConflicts = listOf(32808L, 32810L, 32806L, 32807L),
            fillInBlankDistractors = listOf("delighted", "grateful", "relieved", "thrilled", "cheerful", "overjoyed", "flattered", "satisfied", "hopeful", "contented", "enthusiastic", "joyful", "glad", "optimistic", "lucky", "sleepy")),

        WordEntity(id = 32810, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "disgruntled", transliteration = "[dɪsˈɡrʌntəld]", translation = "недовольный, обиженный",
            definition = "Sour and grumpy because expectations or hopes were not met.",
            definitionNative = "Кислый и ворчливый из-за того, что ожидания или надежды не оправдались.",
            example = "After a six-hour delay, hundreds of disgruntled passengers demanded their money back.",
            exampleNative = "После шестичасовой задержки сотни disgruntled пассажиров потребовали вернуть им деньги.",
            pos = "adjective", semanticGroup = "everyday_irked", fillInBlankExclusions = listOf(32806L, 32807L, 32808L, 32809L),
            fillInBlankDistractors = listOf("delighted", "grateful", "cheerful", "satisfied", "contented", "relaxed", "thrilled", "overjoyed", "enthusiastic", "carefree", "amused", "joyful", "jolly", "refreshed", "proud", "optimistic"),
            quizConflicts = listOf(32806L, 32807L, 32808L, 32809L, 32814L, 32815L)),

        // ── everyday_appeased (5) ────────────────────────────────────────

        WordEntity(id = 32811, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "mollified", transliteration = "[ˈmɒləfaɪd]", translation = "умиротворённый, утихомиренный",
            definition = "Calmed down after being upset — anger softened by kind words or apology.",
            definitionNative = "Переставший злиться — гнев смягчило доброе слово или извинение.",
            example = "Mum was angry at first, but she was mollified by our sincere apology and flowers.",
            exampleNative = "Сначала мама сердилась, но была mollified нашими искренними извинениями и цветами.",
            pos = "adjective", semanticGroup = "everyday_appeased", fillInBlankExclusions = listOf(32806L, 32807L, 32808L, 32812L, 32813L, 32814L, 32815L),
            fillInBlankDistractors = listOf("insulted", "horrified", "disgusted", "offended", "enraged", "terrified", "infuriated", "frightened", "outraged", "exhausted", "bored", "irritated", "threatened", "defeated", "disappointed", "humiliated"),
            quizConflicts = listOf(32812L)),

        WordEntity(id = 32812, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "placated", transliteration = "[ˈpleɪkeɪtɪd]", translation = "задобренный, успокоенный",
            definition = "Made less angry through small concessions or gentle, soothing actions.",
            definitionNative = "Переставший сердиться благодаря мелким уступкам, подаркам или ласковым словам.",
            example = "The crying toddler was soon placated with a biscuit and a cuddle.",
            exampleNative = "Плачущий малыш вскоре был placated печеньем и объятиями.",
            pos = "adjective", semanticGroup = "everyday_appeased", fillInBlankExclusions = listOf(32811L, 32813L, 32814L, 32815L),
            quizConflicts = listOf(32811L),
            fillInBlankDistractors = listOf("punished", "frightened", "scolded", "offended", "annoyed", "insulted", "threatened", "disappointed", "defeated", "confused", "infuriated", "horrified", "exhausted", "arrested", "terrified")),

        WordEntity(id = 32813, setId = 328, languagePair = "en-ru", rarity = "RARE",
            original = "wistful", transliteration = "[ˈwɪstfəl]", translation = "тоскливо-задумчивый",
            definition = "Quietly sad and thoughtful — gently longing for something out of reach.",
            definitionNative = "Тихо грустный и мечтательный — с лёгкой печалью о чём-то далёком или ушедшем.",
            example = "With a wistful smile, Grandma looked at photos of her youth.",
            exampleNative = "С wistful улыбкой бабушка смотрела на фотографии своей юности.",
            pos = "adjective", semanticGroup = "everyday_appeased", fillInBlankExclusions = listOf(32811L, 32812L, 32814L, 32815L),
            quizConflicts = listOf(32814L, 32815L),
            fillInBlankDistractors = listOf("cruel", "furious", "greedy", "wicked", "sinister", "hostile", "vicious", "menacing", "fierce", "spiteful", "threatening", "hateful", "cowardly", "murderous", "rude", "savage")),

        WordEntity(id = 32814, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "forlorn", transliteration = "[fərˈlɔːrn]", translation = "покинутый, одинокий",
            definition = "Lonely and unhappy — looking abandoned by friends or by hope itself.",
            definitionNative = "Грустный и брошенный — оставленный друзьями или даже самой надеждой.",
            example = "Abandoned by its owner, the forlorn puppy whined outside in the rain.",
            exampleNative = "Брошенный хозяином, forlorn щенок скулил на улице под дождём.",
            pos = "adjective", semanticGroup = "everyday_appeased", fillInBlankExclusions = listOf(32811L, 32812L, 32813L, 32815L),
            fillInBlankDistractors = listOf("cheerful", "jolly", "carefree", "joyful", "smug", "triumphant", "arrogant", "wealthy", "delighted", "merry", "optimistic", "glamorous", "heroic", "talkative", "sarcastic", "enthusiastic"),
            quizConflicts = listOf(32810L, 32813L, 32815L)),

        WordEntity(id = 32815, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "morose", transliteration = "[məˈroʊs]", translation = "хмурый, мрачный",
            definition = "Gloomy and silent for a long time — sunk in dark, brooding thoughts.",
            definitionNative = "Угрюмый и неразговорчивый — надолго погружённый в невесёлые думы.",
            example = "He became morose after the divorce and hardly spoke to anyone.",
            exampleNative = "После развода он стал morose и почти ни с кем не разговаривал.",
            pos = "adjective", semanticGroup = "everyday_appeased", fillInBlankExclusions = listOf(32811L, 32812L, 32813L, 32814L),
            fillInBlankDistractors = listOf("talkative", "cheerful", "sociable", "friendly", "jolly", "enthusiastic", "chatty", "outgoing", "joyful", "carefree", "hospitable", "optimistic", "playful", "generous", "energetic", "witty"),
            quizConflicts = listOf(32806L, 32808L, 32810L, 32813L, 32814L)),

        // ── everyday_drudgery (5) ────────────────────────────────────────

        WordEntity(id = 32816, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "drudgery", transliteration = "[ˈdrʌdʒəri]", translation = "нудная тяжёлая работа",
            definition = "Hard, dull, repetitive work that brings no joy or sense of meaning.",
            definitionNative = "Изматывающий однообразный труд, который не приносит ни радости, ни смысла.",
            example = "Scrubbing floors from morning till night was sheer drudgery for the servant.",
            exampleNative = "Драить полы с утра до ночи было для служанки сплошной drudgery.",
            pos = "noun", semanticGroup = "everyday_drudgery", fillInBlankExclusions = listOf(32817L, 32818L, 32819L, 32820L),
            fillInBlankDistractors = listOf("luxury", "pleasure", "entertainment", "relaxation", "leisure", "fun", "comfort", "delight", "bliss", "joy", "freedom", "magic", "romance", "glamour", "happiness", "paradise"),
            quizConflicts = listOf(32817L, 32819L, 32825L)),

        WordEntity(id = 32817, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "tedium", transliteration = "[ˈtiːdiəm]", translation = "скука, однообразие",
            definition = "The dull state of being bored by something slow and repetitive.",
            definitionNative = "Унылое чувство, когда всё тянется медленно и раз за разом повторяется.",
            example = "We played word games to relieve the tedium of the long car journey.",
            exampleNative = "Мы играли в слова, чтобы развеять tedium долгой поездки на машине.",
            pos = "noun", semanticGroup = "everyday_drudgery", fillInBlankExclusions = listOf(32816L, 32818L, 32819L, 32820L),
            fillInBlankDistractors = listOf("excitement", "thrill", "beauty", "comfort", "adventure", "joy", "speed", "pleasure", "delight", "charm", "luxury", "magic", "romance", "glamour", "success", "convenience"),
            quizConflicts = listOf(32816L, 32818L, 32819L, 32820L)),

        WordEntity(id = 32818, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "malaise", transliteration = "[məˈleɪz]", translation = "лёгкое недомогание, хандра",
            definition = "A vague feeling of being unwell or uneasy — without any clear cause.",
            definitionNative = "Смутное ощущение, что с телом или душой что-то не так, — без ясной причины.",
            example = "The doctor found nothing wrong, but a vague malaise kept her in bed for days.",
            exampleNative = "Врач ничего не обнаружил, но смутное malaise не давало ей встать с постели несколько дней.",
            pos = "noun", semanticGroup = "everyday_drudgery", fillInBlankExclusions = listOf(32816L, 32817L, 32819L, 32820L),
            fillInBlankDistractors = listOf("delight", "enthusiasm", "optimism", "confidence", "excitement", "curiosity", "joy", "pride", "ambition", "happiness", "gratitude", "determination", "courage", "generosity", "politeness", "talent"),
            quizConflicts = listOf(32817L, 32819L, 32820L)),

        WordEntity(id = 32819, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "doldrums", transliteration = "[ˈdoʊldrəmz]", translation = "уныние, застой",
            definition = "A long stretch of low mood or boredom — nothing exciting seems to happen.",
            definitionNative = "Долгая полоса упадка настроения или скуки — ничего волнующего не происходит.",
            example = "Business was in the doldrums all winter, with hardly a customer in sight.",
            exampleNative = "Всю зиму торговля пребывала в doldrums: покупателей почти не было видно.",
            pos = "noun", semanticGroup = "everyday_drudgery", fillInBlankExclusions = listOf(32816L, 32817L, 32818L, 32820L),
            fillInBlankDistractors = listOf("spotlight", "limelight", "lead", "headlines", "charts", "finals", "stars", "clouds", "celebrations", "festivities", "crowds", "fireworks", "medals", "heights", "skies", "sunshine"),
            quizConflicts = listOf(32816L, 32817L, 32818L, 32820L)),

        WordEntity(id = 32820, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "lassitude", transliteration = "[ˈlæsɪtjuːd]", translation = "вялость, изнеможение",
            definition = "A heavy feeling of tiredness and lack of energy — body and mind both slow.",
            definitionNative = "Тяжёлая усталость и нехватка сил — и тело, и ум едва шевелятся.",
            example = "The heat filled us with such lassitude that we could barely leave the sofa.",
            exampleNative = "Жара наполнила нас такой lassitude, что мы едва могли встать с дивана.",
            pos = "noun", semanticGroup = "everyday_drudgery", fillInBlankExclusions = listOf(32816L, 32817L, 32818L, 32819L),
            fillInBlankDistractors = listOf("energy", "enthusiasm", "excitement", "strength", "joy", "courage", "ambition", "curiosity", "confidence", "optimism", "determination", "motivation", "vitality", "anger", "pride", "passion"),
            quizConflicts = listOf(32817L, 32818L, 32819L)),

        // ── everyday_commotion (5) ───────────────────────────────────────

        WordEntity(id = 32821, setId = 328, languagePair = "en-ru", rarity = "RARE",
            original = "upheaval", transliteration = "[ʌpˈhiːvəl]", translation = "потрясение, переворот",
            definition = "A big sudden change that throws everyday life or society into disorder.",
            definitionNative = "Резкая перемена, которая разом ломает привычный порядок жизни.",
            example = "Moving abroad with three children was a huge upheaval for the whole family.",
            exampleNative = "Переезд за границу с тремя детьми стал огромным upheaval для всей семьи.",
            pos = "noun", semanticGroup = "everyday_commotion", fillInBlankExclusions = listOf(32822L, 32823L, 32824L, 32825L),
            fillInBlankDistractors = listOf("routine", "habit", "tradition", "calm", "silence", "pause", "truce", "nap", "hobby", "souvenir", "picnic", "greeting", "compliment", "lullaby", "coincidence", "rumour"),
            quizConflicts = listOf(32824L, 32822L, 32823L)),

        WordEntity(id = 32822, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "kerfuffle", transliteration = "[kərˈfʌfəl]", translation = "переполох, суматоха",
            definition = "A noisy fuss about something fairly small — lots of voices, little real harm.",
            definitionNative = "Шумная возня вокруг чего-то мелкого — много криков, мало настоящего вреда.",
            example = "There was a bit of a kerfuffle when two guests claimed the same seat.",
            exampleNative = "Случился небольшой kerfuffle, когда двое гостей стали претендовать на одно и то же место.",
            pos = "noun", semanticGroup = "everyday_commotion", fillInBlankExclusions = listOf(32823L, 32824L, 32825L),
            fillInBlankDistractors = listOf("truce", "celebration", "festival", "reunion", "holiday", "romance", "picnic", "bargain", "lullaby", "nap", "hobby", "treat", "harvest", "honeymoon", "souvenir", "compliment"),
            quizConflicts = listOf(32824L, 32825L, 32821L, 32823L)),

        WordEntity(id = 32823, setId = 328, languagePair = "en-ru", rarity = "RARE",
            original = "hubbub", transliteration = "[ˈhʌbʌb]", translation = "гул, гомон",
            definition = "The mixed noise of many voices and movements in a crowded place.",
            definitionNative = "Смешанный шум многих голосов и движений в людном месте.",
            example = "I could hardly hear her over the hubbub of the crowded market.",
            exampleNative = "Я едва слышал её сквозь hubbub переполненного рынка.",
            pos = "noun", semanticGroup = "everyday_commotion", fillInBlankExclusions = listOf(32821L, 32822L, 32824L, 32825L),
            fillInBlankDistractors = listOf("silence", "stillness", "quiet", "calm", "peace", "hush", "emptiness", "smell", "scent", "warmth", "darkness", "beauty", "size", "colour", "view", "price"),
            quizConflicts = listOf(32824L, 32825L, 32821L, 32822L)),

        WordEntity(id = 32824, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "brouhaha", transliteration = "[ˈbruːhɑːhɑː]", translation = "шумиха, скандальный гвалт",
            definition = "A loud public outcry over something — often blown out of proportion.",
            definitionNative = "Громкое общественное возмущение по поводу чего-то — нередко раздутое из ничего.",
            example = "The singer's new haircut caused a huge brouhaha in the newspapers for a week.",
            exampleNative = "Новая стрижка певицы на целую неделю вызвала огромную brouhaha в газетах.",
            pos = "noun", semanticGroup = "everyday_commotion", fillInBlankExclusions = listOf(32822L, 32823L, 32825L),
            fillInBlankDistractors = listOf("silence", "hush", "calm", "stillness", "truce", "harmony", "shortage", "drought", "famine", "landslide", "injury", "toothache", "rash", "puddle", "nap"),
            quizConflicts = listOf(32825L, 32821L, 32822L, 32823L)),

        WordEntity(id = 32825, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "palaver", transliteration = "[pəˈlɑːvər]", translation = "пустая болтовня, морока",
            definition = "Long, fussy talk or trouble about a matter that should be simple.",
            definitionNative = "Долгие суетливые разговоры и возня вокруг дела, которое могло быть простым.",
            example = "Getting a refund was such a palaver: five forms, three queues and two phone calls.",
            exampleNative = "Вернуть деньги оказалось такой palaver: пять бланков, три очереди и два телефонных звонка.",
            pos = "noun", semanticGroup = "everyday_commotion", fillInBlankExclusions = listOf(32816L, 32817L, 32821L, 32822L, 32823L, 32824L),
            quizConflicts = listOf(32816L, 32824L, 32822L, 32823L),
            fillInBlankDistractors = listOf("bargain", "luxury", "comfort", "reward", "gift", "holiday", "romance", "compliment", "coincidence", "hobby", "souvenir", "nickname", "rumour", "secret", "password")),
    )
}
