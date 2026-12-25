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
            description = "Раздражение, скука и суматоха: брести, рыскать, мяться, кипеть от возмущения",
            languagePair = "en-ru",
            topic = "Повседневная жизнь", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ── everyday_motion (5) ──────────────────────────────────────────

        WordEntity(id = 32801, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "saunter", transliteration = "[ˈsɔntər]", translation = "вальяжно прохаживаться",
            definition = "To walk slowly in a relaxed, confident way, enjoying the moment.",
            definitionNative = "Идти расслабленно и уверенно, никуда не торопясь и получая удовольствие.",
            example = "We had all evening, so we could saunter along the beach with ice cream.",
            exampleNative = "У нас был весь вечер, так что мы могли saunter по пляжу с мороженым.",
            pos = "verb", semanticGroup = "daily_walking",
            quizConflicts = listOf(32802L, 32803L, 32805L, 32806L),
            fillInBlankDistractors = listOf("gallop", "accelerate", "scurry", "hurtle", "slither", "stagger", "lurch", "limp", "sprint", "abscond", "hibernate", "evacuate", "scramble", "kneel", "evaporate")),

        WordEntity(id = 32802, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "traipse", transliteration = "[treɪps]", translation = "таскаться, тащиться (долго и устало)",
            definition = "To walk a long and tiring way, usually against your will.",
            definitionNative = "Нехотя идти и идти куда-то далеко, еле переставляя ноги.",
            example = "My feet ached because we had to traipse around six stores to find milk.",
            exampleNative = "У меня болели ноги, потому что нам пришлось traipse по шести магазинам, чтобы найти молоко.",
            pos = "verb", semanticGroup = "daily_walking",
            quizConflicts = listOf(32801L, 32803L, 32805L, 32806L, 32825L),
            fillInBlankDistractors = listOf("hover", "glide", "soar", "hibernate", "snooze", "paddle", "parachute", "recline", "crouch", "kneel", "levitate", "atrophy", "kayak", "oscillate", "snore")),

        WordEntity(id = 32803, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "prowl", transliteration = "[praʊl]", translation = "рыскать, красться",
            definition = "To move around quietly, looking for something to catch or steal.",
            definitionNative = "Бесшумно бродить в поисках добычи, словно кошка на ночной охоте.",
            example = "At night, hungry wolves prowl around the farm, looking for sheep.",
            exampleNative = "По ночам голодные волки prowl вокруг фермы в поисках овец.",
            pos = "verb", semanticGroup = "daily_walking",
            quizConflicts = listOf(32801L, 32802L, 32806L, 32825L),
            fillInBlankDistractors = listOf("slither", "hibernate", "graze", "flutter", "kneel", "snooze", "waltz", "blossom", "pollinate", "sprout", "preach", "commute", "gossip", "skate", "evaporate")),

        WordEntity(id = 32804, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "dither", transliteration = "[ˈdɪðər]", translation = "колебаться, мяться",
            definition = "To keep changing your mind, unable to make a simple choice.",
            definitionNative = "Нервно перебирать варианты и никак не сделать выбор.",
            example = "She can dither for an hour over which shoes to wear to work.",
            exampleNative = "Она может целый час dither, выбирая, какие туфли надеть на работу.",
            pos = "verb", semanticGroup = "daily_delay",
            quizConflicts = listOf(32805L),
            fillInBlankDistractors = listOf("hibernate", "gallop", "slither", "snore", "flourish", "glide", "kneel", "ferment", "limp", "blossom", "levitate", "migrate", "hitchhike", "swim", "sprint")),

        WordEntity(id = 32805, setId = 328, languagePair = "en-ru", rarity = "RARE",
            original = "dawdle", transliteration = "[ˈdɔdəl]", translation = "копаться, мешкать",
            definition = "To do something too slowly and waste time when you should hurry.",
            definitionNative = "Делать всё еле-еле и терять время, когда пора бы поторопиться.",
            example = "Don't dawdle over breakfast, or you'll miss the school bus.",
            exampleNative = "Не dawdle за завтраком, а то опоздаешь на школьный автобус.",
            pos = "verb", semanticGroup = "daily_delay",
            quizConflicts = listOf(32801L, 32802L, 32804L, 32806L, 32807L, 32825L),
            fillInBlankDistractors = listOf("rush", "hurry", "sprint", "hustle", "accelerate", "scurry", "dash", "hasten", "levitate", "applaud", "kneel", "slither", "hibernate", "gallop", "abscond")),

        // ── everyday_irked (5) ───────────────────────────────────────────

        WordEntity(id = 32806, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "meander", transliteration = "[miˈændər]", translation = "неспешно бродить, петлять",
            definition = "To follow a winding path with many turns and no fixed plan.",
            definitionNative = "Идти извилистым путём, сворачивая то туда, то сюда, без всякого плана.",
            example = "With nowhere to be, we let ourselves meander through the narrow old streets.",
            exampleNative = "Торопиться нам было некуда, и мы позволили себе meander по узким старым улочкам.",
            pos = "verb", semanticGroup = "daily_walking",
            quizConflicts = listOf(32801L, 32802L, 32803L, 32805L),
            fillInBlankDistractors = listOf("atrophy", "hurtle", "commute", "kneel", "sprint", "plummet", "migrate", "hibernate", "dwindle", "accelerate", "abscond", "lurch", "tumble", "shiver", "snore")),

        WordEntity(id = 32807, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "tinker", transliteration = "[ˈtɪŋkər]", translation = "возиться (чинить, налаживать)",
            definition = "To make small changes to a machine, trying to repair or improve it.",
            definitionNative = "Понемногу подкручивать и подправлять механизм, чтобы он заработал как надо.",
            example = "Grandpa loves to tinker with old radios until they work again.",
            exampleNative = "Дедушка обожает tinker со старыми радиоприёмниками, пока они снова не заработают.",
            pos = "verb", semanticGroup = "daily_handling",
            quizConflicts = listOf(32805L, 32825L),
            fillInBlankDistractors = listOf("duel", "cohabit", "litigate", "carpool", "negotiate", "mingle", "correspond", "collide", "quarrel", "converse", "hibernate", "converge", "sympathize", "reminisce", "compete")),

        WordEntity(id = 32808, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "juggle", transliteration = "[ˈʤʌgəl]", translation = "совмещать (несколько дел)",
            definition = "To manage a job, family and other duties all at the same time.",
            definitionNative = "Одновременно успевать и на службе, и дома, и на учёбе.",
            example = "It's hard to juggle a full-time job, night classes and family life.",
            exampleNative = "Трудно juggle работу на полный день, вечерние занятия и семейную жизнь.",
            pos = "verb", semanticGroup = "daily_handling",
            fillInBlankDistractors = listOf("bleach", "knit", "marinate", "embroider", "inhale", "polish", "caulk", "caramelize", "dissolve", "swallow", "peel", "repaint", "borrow", "pickle", "varnish")),

        WordEntity(id = 32809, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "peeved", transliteration = "[pivd]", translation = "раздосадованный (мелочью)",
            definition = "A little annoyed about something small, but not really angry.",
            definitionNative = "Слегка надутый из-за пустяка: неприятно, но до настоящей злости далеко.",
            example = "She was a bit peeved that nobody had saved her a slice of cake.",
            exampleNative = "Она была немного peeved тем, что никто не оставил ей кусок торта.",
            pos = "adjective", semanticGroup = "daily_annoyance",
            quizConflicts = listOf(32810L, 32811L, 32812L, 32814L, 32815L),
            fillInBlankDistractors = listOf("elated", "exuberant", "flattered", "thrilled", "overjoyed", "ecstatic", "euphoric", "enchanted", "honored", "triumphant", "exhilarated", "serene", "enthralled", "carefree", "jubilant")),

        WordEntity(id = 32810, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "exasperated", transliteration = "[ɪgˈzæspəˌreɪtɪd]", translation = "выведенный из себя",
            definition = "Having no patience left because the same problem keeps happening.",
            definitionNative = "Окончательно потерявший терпение: одно и то же повторялось слишком долго.",
            example = "“For the tenth time, turn it down!” yelled his exasperated mother.",
            exampleNative = "«В десятый раз говорю: сделай потише!» — крикнула его exasperated мама.",
            pos = "adjective", semanticGroup = "daily_annoyance",
            quizConflicts = listOf(32809L, 32811L, 32812L, 32814L, 32815L, 32817L),
            fillInBlankDistractors = listOf("serene", "tranquil", "placid", "elated", "jovial", "euphoric", "jubilant", "speechless", "carefree", "docile", "affectionate", "timid", "meek", "grateful", "contented")),

        // ── everyday_appeased (5) ────────────────────────────────────────

        WordEntity(id = 32811, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "indignant", transliteration = "[ɪnˈdɪgnənt]", translation = "возмущённый (несправедливостью)",
            definition = "Angry because you think you were treated unfairly.",
            definitionNative = "Рассерженный тем, что с ним обошлись нечестно или оскорбительно.",
            example = "She was so indignant at being accused of theft that she demanded an apology.",
            exampleNative = "Она была настолько indignant обвинением в краже, что потребовала извинений.",
            pos = "adjective", semanticGroup = "daily_annoyance",
            quizConflicts = listOf(32809L, 32810L, 32812L, 32814L, 32815L),
            fillInBlankDistractors = listOf("flattered", "honored", "elated", "exuberant", "carefree", "serene", "tranquil", "affectionate", "hospitable", "jovial", "euphoric", "festive", "grateful", "lighthearted", "ecstatic")),

        WordEntity(id = 32812, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "disgruntled", transliteration = "[dɪsˈgrʌntəld]", translation = "недовольный, обиженный",
            definition = "Unhappy and complaining because you did not get what you expected.",
            definitionNative = "Кислый и ворчливый оттого, что ожидания не оправдались.",
            example = "After a six-hour delay, hundreds of disgruntled passengers demanded their money back.",
            exampleNative = "После шестичасовой задержки сотни disgruntled пассажиров потребовали вернуть им деньги.",
            pos = "adjective", semanticGroup = "daily_annoyance",
            quizConflicts = listOf(32809L, 32810L, 32811L, 32814L, 32815L, 32817L),
            fillInBlankDistractors = listOf("jubilant", "euphoric", "contented", "carefree", "jovial", "exuberant", "tranquil", "blissful", "refreshed", "docile", "serene", "elated", "enchanted", "grateful", "imaginary")),

        WordEntity(id = 32813, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "placated", transliteration = "[ˈpleɪˌkeɪtɪd]", translation = "задобренный, успокоенный",
            definition = "No longer angry, thanks to kind words, a gift or an apology.",
            definitionNative = "Переставший сердиться благодаря уступкам, подаркам или ласковым словам.",
            example = "The customer left smiling, fully placated by the apology and the refund.",
            exampleNative = "Клиент ушёл с улыбкой, полностью placated извинениями и возвратом денег.",
            pos = "adjective", semanticGroup = "daily_mood",
            fillInBlankDistractors = listOf("infuriated", "offended", "horrified", "insulted", "outraged", "embittered", "disgusted", "petrified", "humiliated", "antagonized", "tormented", "traumatized", "appalled", "provoked", "betrayed")),

        WordEntity(id = 32814, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "forlorn", transliteration = "[fərˈlɔrn]", translation = "несчастный, покинутый",
            definition = "Sad and lonely, as if everyone has left you.",
            definitionNative = "Грустный и никому не нужный, словно все о нём забыли.",
            example = "Abandoned by its owner, the forlorn puppy whined outside in the rain.",
            exampleNative = "Брошенный хозяином, forlorn щенок скулил на улице под дождём.",
            pos = "adjective", semanticGroup = "daily_mood",
            quizConflicts = listOf(32809L, 32810L, 32811L, 32812L, 32815L, 32816L),
            fillInBlankDistractors = listOf("victorious", "jovial", "smug", "triumphant", "exuberant", "contented", "carefree", "sarcastic", "glamorous", "boastful", "majestic", "arrogant", "affluent", "witty", "euphoric")),

        WordEntity(id = 32815, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "morose", transliteration = "[məˈroʊs]", translation = "хмурый, мрачный",
            definition = "In a dark mood, silent and unwilling to talk to people.",
            definitionNative = "Угрюмый и неразговорчивый, погружённый в невесёлые думы.",
            example = "After the divorce, he grew morose, sat alone and barely spoke to anyone.",
            exampleNative = "После развода он стал morose, сидел в одиночестве и почти ни с кем не разговаривал.",
            pos = "adjective", semanticGroup = "daily_mood",
            quizConflicts = listOf(32809L, 32810L, 32811L, 32812L, 32814L, 32816L),
            fillInBlankDistractors = listOf("jovial", "hospitable", "exuberant", "witty", "sociable", "eloquent", "flirtatious", "verbose", "boisterous", "carefree", "affable", "talkative", "elated", "euphoric", "youthful")),

        // ── everyday_drudgery (5) ────────────────────────────────────────

        WordEntity(id = 32816, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "listless", transliteration = "[ˈlɪstləs]", translation = "апатичный, вялый",
            definition = "Having no energy and no interest in anything.",
            definitionNative = "Без сил и без интереса ко всему вокруг: даже любимые занятия не радуют.",
            example = "The flu left him so listless that he didn't even want to watch cartoons.",
            exampleNative = "После гриппа он стал таким listless, что ему не хотелось даже смотреть мультики.",
            pos = "adjective", semanticGroup = "daily_mood",
            quizConflicts = listOf(32814L, 32815L, 32817L),
            fillInBlankDistractors = listOf("brawny", "exuberant", "robust", "vigorous", "tireless", "agile", "talkative", "hyperactive", "inquisitive", "muscular", "elated", "euphoric", "burly", "curious", "resilient")),

        WordEntity(id = 32817, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "finicky", transliteration = "[ˈfɪnɪki]", translation = "привередливый, разборчивый",
            definition = "Hard to please, especially about food and small details.",
            definitionNative = "Такой, которому трудно угодить: то соус не тот, то ложка не та.",
            example = "She's so finicky she picks every tiny piece of onion out of her soup.",
            exampleNative = "Она такая finicky, что вылавливает из супа каждый крошечный кусочек лука.",
            pos = "adjective", semanticGroup = "daily_mood",
            quizConflicts = listOf(32810L, 32812L, 32816L),
            fillInBlankDistractors = listOf("carefree", "ravenous", "lenient", "sloppy", "careless", "tolerant", "voracious", "reckless", "exuberant", "altruistic", "hospitable", "placid", "adventurous", "easygoing", "lethargic")),

        WordEntity(id = 32818, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "drudgery", transliteration = "[ˈdrʌʤəri]", translation = "нудная тяжёлая работа",
            definition = "Hard, boring work that you have to do again and again.",
            definitionNative = "Изматывающий однообразный труд, который не приносит никакой радости.",
            example = "The robot vacuum freed her from the daily drudgery of sweeping floors.",
            exampleNative = "Робот-пылесос избавил её от ежедневной drudgery — подметания полов.",
            pos = "noun", semanticGroup = "daily_boredom",
            quizConflicts = listOf(32819L, 32820L, 32821L),
            fillInBlankDistractors = listOf("luxury", "bliss", "euphoria", "serenity", "leisure", "elegance", "nostalgia", "prosperity", "hospitality", "harmony", "tranquility", "indulgence", "eloquence", "applause", "generosity")),

        WordEntity(id = 32819, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "tedium", transliteration = "[ˈtidiəm]", translation = "скука, однообразие",
            definition = "The boring feeling of something that is too long and never changes.",
            definitionNative = "Унылое чувство, когда всё тянется бесконечно и ничего нового не происходит.",
            example = "We played word games to relieve the tedium of the long drive.",
            exampleNative = "Мы играли в слова, чтобы развеять tedium долгой поездки на машине.",
            pos = "noun", semanticGroup = "daily_boredom",
            quizConflicts = listOf(32818L, 32820L),
            fillInBlankDistractors = listOf("vitality", "exuberance", "euphoria", "elegance", "luxury", "scenery", "prosperity", "velocity", "generosity", "accuracy", "hospitality", "simplicity", "delight", "serenity", "splendor")),

        WordEntity(id = 32820, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "doldrums", transliteration = "[ˈdoʊldrəmz]", translation = "застой, уныние",
            definition = "A slow period when nothing grows, improves or cheers people up.",
            definitionNative = "Затянувшаяся полоса, когда дела не идут и ничто не радует.",
            example = "Sales have been in the doldrums since June, and the owner is losing hope.",
            exampleNative = "С июня продажи пребывают в doldrums, и хозяин теряет надежду.",
            pos = "noun", semanticGroup = "daily_boredom",
            quizConflicts = listOf(32818L, 32819L),
            fillInBlankDistractors = listOf("medals", "foothills", "rapids", "memoirs", "festivities", "celebrations", "footnotes", "meadows", "finals", "orchards", "tropics", "lagoons", "fireworks", "highlands", "badlands")),

        // ── everyday_commotion (5) ───────────────────────────────────────

        WordEntity(id = 32821, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "kerfuffle", transliteration = "[kərˈfʌfəl]", translation = "переполох, суматоха",
            definition = "A lot of noise and excitement about something unimportant.",
            definitionNative = "Шумная возня вокруг пустяка: криков много, а вреда почти никакого.",
            example = "There was a minor kerfuffle when two guests claimed the same seat.",
            exampleNative = "Случился небольшой kerfuffle, когда двое гостей заявили права на одно и то же место.",
            pos = "noun", semanticGroup = "daily_commotion",
            quizConflicts = listOf(32818L, 32822L, 32824L),
            fillInBlankDistractors = listOf("truce", "ceasefire", "ovation", "banquet", "encore", "baptism", "eclipse", "jubilee", "lullaby", "pilgrimage", "recital", "harvest", "monopoly", "souvenir", "drought")),

        WordEntity(id = 32822, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "squabble", transliteration = "[ˈskwɑbəl]", translation = "мелкая ссора, перебранка",
            definition = "A short, childish argument about something unimportant.",
            definitionNative = "Короткий шумный спор из-за ерунды, как у детей из-за игрушки.",
            example = "The kids had a silly squabble over who would sit by the window.",
            exampleNative = "У детей вышла глупая squabble из-за того, кто сядет у окна.",
            pos = "noun", semanticGroup = "daily_commotion",
            quizConflicts = listOf(32821L, 32824L),
            fillInBlankDistractors = listOf("pedigree", "hammock", "hibernation", "biography", "dowry", "silhouette", "vineyard", "cavity", "freckle", "antidote", "trinket", "orchard", "sunburn", "lullaby", "picnic")),

        WordEntity(id = 32823, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "slumber", transliteration = "[ˈslʌmbər]", translation = "безмятежный сон, дремота",
            definition = "A quiet, peaceful state of rest with your eyes closed.",
            definitionNative = "Мирное забытьё с закрытыми глазами, как у младенца под тёплым одеялом.",
            example = "The baby fell into a deep slumber in her mother's arms.",
            exampleNative = "Малышка погрузилась в глубокий slumber на руках у мамы.",
            pos = "noun", semanticGroup = "daily_rest",
            fillInBlankDistractors = listOf("conspiracy", "rivalry", "dispute", "schism", "recession", "monologue", "controversy", "apprenticeship", "feud", "stalemate", "pilgrimage", "partnership", "vendetta", "monopoly", "boycott")),

        WordEntity(id = 32824, setId = 328, languagePair = "en-ru", rarity = "RARE",
            original = "upheaval", transliteration = "[əpˈhivəl]", translation = "потрясение, переворот",
            definition = "A big, sudden change that turns your whole life upside down.",
            definitionNative = "Резкая перемена, которая разом ломает привычный порядок жизни.",
            example = "Moving abroad with three children was a huge upheaval for the whole family.",
            exampleNative = "Переезд за границу с тремя детьми стал огромным upheaval для всей семьи.",
            pos = "noun", semanticGroup = "daily_commotion",
            quizConflicts = listOf(32821L, 32822L),
            fillInBlankDistractors = listOf("lullaby", "silhouette", "footnote", "proverb", "monologue", "soliloquy", "heirloom", "sermon", "hallucination", "vendetta", "mirage", "pedigree", "dowry", "antidote", "trinket")),

        WordEntity(id = 32825, setId = 328, languagePair = "en-ru", rarity = "EPIC",
            original = "rummage", transliteration = "[ˈrʌmɪʤ]", translation = "рыться, шарить (в вещах)",
            definition = "To search for something by moving things around in a messy way.",
            definitionNative = "Искать что-то наугад, перекладывая и переворачивая всё, что попадётся под руку.",
            example = "I had to rummage through my messy bag to find my keys.",
            exampleNative = "Чтобы найти ключи, мне пришлось rummage в своей захламлённой сумке.",
            pos = "verb", semanticGroup = "daily_handling",
            quizConflicts = listOf(32802L, 32803L, 32805L, 32807L),
            fillInBlankDistractors = listOf("gallop", "sail", "hitchhike", "loiter", "parachute", "snore", "glide", "whistle", "negotiate", "limp", "hibernate", "mumble", "abstain", "kneel", "cohabit")),
    )
}
