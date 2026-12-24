package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — История (level 4).
 *
 * Set 312: «История» — профессиональная историография: источники,
 * методология, археология (L4 / EPIC+LEGENDARY).
 *
 * Дополняет уже существующие сеты этой темы:
 *   - Set 31  (WordDataEnglish.kt)          — L2 UNCOMMON (ancient, century, empire…).
 *   - Set 217 (WordDataEnglishExpanded.kt)  — L2-L3 UNCOMMON/RARE (crusade, reformation…).
 *   - Set 306 (WordDataEnglishHistory2.kt)  — L1 COMMON/UNCOMMON (king, queen, castle…).
 *
 * Слова этого сета не пересекаются ни с одним из перечисленных setId.
 */
object WordDataEnglishHistoryL4 {

    val sets = listOf(
        WordSetEntity(
            id = 312, name = "История",
            description = "Профессиональная историография: источники, методология, археология",
            languagePair = "en-ru",
            orderIndex = 132,
            topic = "История", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ── history_historiography (5) ────────────────────────────────────

        WordEntity(id = 31201, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "historiography", transliteration = "[hɪˌstɔriˈɑɡrəfi]", translation = "историография",
            definition = "The academic study of how scholars research, interpret and write about the past.",
            definitionNative = "Научное изучение того, как учёные исследуют и описывают прошлое.",
            example = "Her course in historiography compares how different historians wrote about the same war.",
            exampleNative = "Её курс по historiography сравнивает, как разные историки писали об одной и той же войне.",
            pos = "noun", semanticGroup = "history_historiography", fillInBlankExclusions = listOf(31202L, 31203L, 31205L, 31209L),
            fillInBlankDistractors = listOf("archaeology", "genealogy", "theology", "cartography", "heraldry", "anthropology", "geology", "astronomy", "anatomy", "botany", "ecology", "metallurgy", "choreography", "meteorology", "zoology", "calligraphy", "optics"),
            quizConflicts = listOf(31202L, 31203L, 31205L, 31206L, 31209L)),

        WordEntity(id = 31202, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "provenance", transliteration = "[ˈprɑvənəns]", translation = "происхождение (артефакта)",
            definition = "The documented history of an object, showing where it was found and who owned it.",
            definitionNative = "Задокументированная история предмета — где найден и в чьих руках побывал.",
            example = "The painting's provenance lists every owner since it left the artist's studio.",
            exampleNative = "В provenance картины перечислены все владельцы с тех пор, как она покинула мастерскую художника.",
            pos = "noun", semanticGroup = "history_historiography", fillInBlankExclusions = listOf(31201L, 31203L, 31205L),
            fillInBlankDistractors = listOf("restoration", "composition", "symbolism", "brushwork", "style", "perspective", "frame", "texture", "palette", "colouring", "fragility", "glaze", "varnish", "canvas", "scale", "beauty", "thickness"),
            quizConflicts = listOf(31201L, 31205L)),

        WordEntity(id = 31203, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "antiquarian", transliteration = "[ˌæntɪˈkwɛriən]", translation = "антиквар / знаток древностей",
            definition = "A scholar or collector devoted to old books, coins and relics of the distant past.",
            definitionNative = "Учёный или собиратель, увлечённый старыми книгами, монетами и реликвиями.",
            example = "He was a passionate antiquarian who could date any Roman coin at a glance.",
            exampleNative = "Он был страстным antiquarian и мог с первого взгляда датировать любую римскую монету.",
            pos = "noun", semanticGroup = "history_historiography", fillInBlankExclusions = listOf(31201L, 31202L, 31205L),
            fillInBlankDistractors = listOf("botanist", "geologist", "astronomer", "zoologist", "entomologist", "ornithologist", "gardener", "fisherman", "mountaineer", "beekeeper", "violinist", "surgeon", "cyclist", "birdwatcher", "vegetarian", "sailor", "chef"),
            quizConflicts = listOf(31201L)),

        WordEntity(id = 31204, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "apocryphal", transliteration = "[əˈpɑkrəfəl]", translation = "недостоверный / сомнительный",
            definition = "Widely told as true but probably invented, with no solid proof.",
            definitionNative = "Выдаваемый за правду, но, скорее всего, выдуманный — без твёрдых доказательств.",
            example = "No record confirms the charming tale, so historians call it apocryphal.",
            exampleNative = "Ни один источник не подтверждает эту милую историю, поэтому историки называют её apocryphal.",
            pos = "adjective", semanticGroup = "history_historiography",
            fillInBlankDistractors = listOf("chronological", "archaic", "prehistoric", "feudal", "imperial", "medieval", "contemporary", "bilingual", "secular", "ceremonial", "geographical", "maritime", "agricultural", "nautical", "botanical", "handwritten", "seasonal", "nomadic")),

        WordEntity(id = 31205, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "attestation", transliteration = "[ˌætɛˈsteɪʃən]", translation = "письменное свидетельство / упоминание",
            definition = "A written proof in old documents that a name, event or practice really existed.",
            definitionNative = "Подтверждение в старых документах, что имя или событие — не выдумка.",
            example = "The earliest attestation of this word comes from a twelfth-century letter.",
            exampleNative = "Самое раннее attestation этого слова встречается в письме XII века.",
            pos = "noun", semanticGroup = "history_historiography", fillInBlankExclusions = listOf(31201L, 31202L, 31203L, 31207L),
            fillInBlankDistractors = listOf("excavation", "restoration", "coronation", "conquest", "colonisation", "migration", "demolition", "evacuation", "navigation", "cultivation", "negotiation", "ratification", "renovation", "invasion", "assassination", "occupation", "vaccination"),
            quizConflicts = listOf(31201L, 31202L)),

        // ── history_archaeology (6) ───────────────────────────────────────

        WordEntity(id = 31206, setId = 312, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "stratigraphy", transliteration = "[strəˈtɪɡrəfi]", translation = "стратиграфия",
            definition = "Reading the layers of soil at a dig site to tell which objects are older.",
            definitionNative = "Чтение слоёв почвы на раскопе — чтобы понять, какие находки старше.",
            example = "Each layer of soil was recorded, and the stratigraphy proved which hut was older.",
            exampleNative = "Каждый слой почвы описали, и stratigraphy доказала, какая из хижин старше.",
            pos = "noun", semanticGroup = "history_archaeology", fillInBlankExclusions = listOf(31207L, 31208L, 31209L, 31210L, 31211L),
            fillInBlankDistractors = listOf("heraldry", "genealogy", "mythology", "metallurgy", "etymology", "calligraphy", "vegetation", "choreography", "irrigation", "astronomy", "embroidery", "ventilation", "folklore", "navigation", "typography", "acoustics"),
            quizConflicts = listOf(31208L, 31201L, 31209L, 31207L)),

        WordEntity(id = 31207, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "excavation", transliteration = "[ˌɛkskəˈveɪʃən]", translation = "раскопки",
            definition = "The careful digging of a site to uncover buried buildings, tools or graves.",
            definitionNative = "Осторожное снятие грунта слой за слоем, чтобы добраться до древних построек или могил.",
            example = "The excavation uncovered a Roman bath two metres beneath the car park.",
            exampleNative = "В ходе excavation под автостоянкой на глубине двух метров нашли римскую баню.",
            pos = "noun", semanticGroup = "history_archaeology", fillInBlankExclusions = listOf(31206L, 31208L, 31209L, 31210L, 31211L),
            fillInBlankDistractors = listOf("coronation", "conquest", "siege", "procession", "pilgrimage", "treaty", "negotiation", "evacuation", "translation", "auction", "lecture", "festival", "parade", "vaccination", "harvest", "banquet", "election"),
            quizConflicts = listOf(31206L)),

        WordEntity(id = 31208, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "radiocarbon", transliteration = "[ˌreɪdioʊˈkɑrbən]", translation = "радиоуглерод (для датировки)",
            definition = "An unstable atom in once-living things whose slow decay tells scientists their age.",
            definitionNative = "Нестабильные атомы в древесине и костях, по распаду которых узнают возраст находок.",
            example = "According to radiocarbon dating, the wooden bowl is about two thousand years old.",
            exampleNative = "Согласно датировке по radiocarbon, этой деревянной миске около двух тысяч лет.",
            pos = "noun", semanticGroup = "history_archaeology", fillInBlankExclusions = listOf(31206L, 31209L, 31210L),
            fillInBlankDistractors = listOf("infrared", "ultraviolet", "microwave", "hydrogen", "oxygen", "magnesium", "copper", "silver", "iodine", "zinc", "aluminium", "ethanol", "methane", "ammonia", "satellite", "diesel", "solar", "sulphur"),
            quizConflicts = listOf(31209L, 31206L)),

        WordEntity(id = 31209, setId = 312, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "palaeography", transliteration = "[ˌpæliˈɑɡrəfi]", translation = "палеография",
            definition = "The study of old handwriting — how scribes shaped letters in past centuries.",
            definitionNative = "Изучение старинного почерка — как писцы выводили буквы в разные века.",
            example = "She studied palaeography to read the cramped handwriting of medieval monks.",
            exampleNative = "Она изучала palaeography, чтобы читать убористый почерк средневековых монахов.",
            pos = "noun", semanticGroup = "history_archaeology", fillInBlankExclusions = listOf(31206L, 31207L, 31208L, 31210L, 31211L),
            fillInBlankDistractors = listOf("heraldry", "numismatics", "cartography", "architecture", "sculpture", "metallurgy", "astronomy", "botany", "geology", "anatomy", "acoustics", "pharmacology", "ecology", "meteorology", "choreography", "geometry", "navigation", "zoology", "oceanography"),
            quizConflicts = listOf(31208L, 31201L, 31206L)),

        WordEntity(id = 31210, setId = 312, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "potsherd", transliteration = "[ˈpɑtʃɜːrd]", translation = "черепок / осколок керамики",
            definition = "A broken piece of an old clay vessel found in the ground during a dig.",
            definitionNative = "Кусочек разбитой древней посуды из глины — такие археологи находят в земле.",
            example = "She glued the last potsherd into place, and the ancient jug was whole again.",
            exampleNative = "Она приклеила на место последний potsherd, и древний кувшин снова стал целым.",
            pos = "noun", semanticGroup = "history_archaeology", fillInBlankExclusions = listOf(31206L, 31207L, 31208L, 31209L, 31211L, 31214L),
            fillInBlankDistractors = listOf("arrowhead", "spearhead", "coin", "fossil", "medallion", "buckle", "brick", "feather", "nail", "button", "ribbon", "stamp", "hinge", "candle", "pebble", "seashell", "plank", "horseshoe")),

        WordEntity(id = 31211, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "obsidian", transliteration = "[əbˈsɪdiən]", translation = "обсидиан",
            definition = "A dark volcanic glass the ancients chipped into sharp knives and arrowheads.",
            definitionNative = "Тёмное вулканическое стекло — из него древние делали острые ножи и наконечники.",
            example = "The hunters made arrowheads from obsidian, a black glass formed by volcanoes.",
            exampleNative = "Охотники делали наконечники стрел из obsidian — чёрного стекла, рождённого вулканами.",
            pos = "noun", semanticGroup = "history_archaeology", fillInBlankExclusions = listOf(31206L, 31207L, 31208L, 31209L, 31210L),
            fillInBlankDistractors = listOf("flint", "quartz", "granite", "jade", "slate", "marble", "limestone", "amber", "ivory", "bronze", "copper", "clay", "sandstone", "oak", "bone", "chalk", "coral", "turquoise", "iron")),

        // ── history_monuments (4) ─────────────────────────────────────────

        WordEntity(id = 31212, setId = 312, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tumulus", transliteration = "[ˈtjuːmjələs]", translation = "курган",
            definition = "A round earthen mound raised over a grave of a chief or warrior in olden days.",
            definitionNative = "Округлый земляной холм над могилой вождя или воина в древности.",
            example = "The chief was buried with his horse, and a grassy tumulus was raised over them.",
            exampleNative = "Вождя похоронили вместе с конём и насыпали над ними поросший травой tumulus.",
            pos = "noun", semanticGroup = "history_monuments", fillInBlankExclusions = listOf(31213L, 31214L, 31215L),
            fillInBlankDistractors = listOf("fortress", "watchtower", "moat", "amphitheatre", "aqueduct", "trench", "drawbridge", "lighthouse", "windmill", "courtyard", "meadow", "fountain", "vineyard", "staircase", "orchard", "harbour", "balcony", "bathhouse"),
            quizConflicts = listOf(31213L, 31214L)),

        WordEntity(id = 31213, setId = 312, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "necropolis", transliteration = "[nəˈkrɑpəlɪs]", translation = "некрополь",
            definition = "A large burial ground beside an ancient city — a whole city of tombs.",
            definitionNative = "Обширное кладбище у древнего города — целый город усыпальниц.",
            example = "Thousands of tombs fill the ancient necropolis outside the city walls.",
            exampleNative = "Тысячи гробниц заполняют древний necropolis за городскими стенами.",
            pos = "noun", semanticGroup = "history_monuments", fillInBlankExclusions = listOf(31212L, 31214L, 31215L),
            fillInBlankDistractors = listOf("amphitheatre", "marketplace", "forum", "aqueduct", "bathhouse", "palace", "harbour", "gymnasium", "library", "stadium", "lighthouse", "granary", "observatory", "vineyard", "theatre", "workshop", "shipyard", "racecourse", "orchard"),
            quizConflicts = listOf(31212L, 31214L)),

        WordEntity(id = 31214, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "sarcophagus", transliteration = "[sɑrˈkɑfəɡəs]", translation = "саркофаг",
            definition = "A heavy stone coffin, often carved with scenes, used for a ruler or noble.",
            definitionNative = "Тяжёлый каменный гроб с резьбой — для правителя или знатного лица.",
            example = "The pharaoh's mummy lay inside a stone sarcophagus covered with carvings.",
            exampleNative = "Мумия фараона лежала в каменном sarcophagus, покрытом резьбой.",
            pos = "noun", semanticGroup = "history_monuments", fillInBlankExclusions = listOf(31212L, 31213L, 31215L),
            fillInBlankDistractors = listOf("obelisk", "sphinx", "altar", "statue", "pillar", "throne", "amphora", "fountain", "column", "bridge", "tablet", "arch", "pedestal", "hearth", "mosaic", "staircase", "doorway"),
            quizConflicts = listOf(31212L, 31213L)),

        WordEntity(id = 31215, setId = 312, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ziggurat", transliteration = "[ˈzɪɡʊræt]", translation = "зиккурат",
            definition = "A stepped pyramid temple of ancient Mesopotamia, climbed on wide terraces.",
            definitionNative = "Ступенчатая храмовая пирамида древнего Двуречья с широкими террасами.",
            example = "In ancient Mesopotamia, priests climbed the stepped ziggurat to honour the moon god.",
            exampleNative = "В древней Месопотамии жрецы поднимались на ступенчатый ziggurat, чтобы почтить бога луны.",
            pos = "noun", semanticGroup = "history_monuments", fillInBlankExclusions = listOf(31212L, 31213L, 31214L),
            fillInBlankDistractors = listOf("aqueduct", "granary", "courtyard", "moat", "canal", "bathhouse", "harbour", "vineyard", "chariot", "furnace", "marketplace", "drawbridge", "windmill", "lighthouse", "dungeon", "cellar", "barge", "orchard", "warehouse")),

        // ── history_ancient_civs (6) ──────────────────────────────────────

        WordEntity(id = 31216, setId = 312, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Akkadian", transliteration = "[əˈkeɪdiən]", translation = "аккадский",
            definition = "Belonging to the first Mesopotamian empire — people, language or cuneiform script.",
            definitionNative = "Относящийся к первой месопотамской державе — народ, язык или клинопись.",
            example = "Babylonian and Assyrian were two dialects of the ancient Akkadian language.",
            exampleNative = "Вавилонский и ассирийский были двумя диалектами древнего Akkadian языка.",
            pos = "adjective", semanticGroup = "history_ancient_civs", fillInBlankExclusions = listOf(31204L),
            fillInBlankDistractors = listOf("Hittite", "Phoenician", "Egyptian", "Persian", "Etruscan", "Coptic", "Latin", "Celtic", "Greek", "Norse", "Gothic", "Hebrew", "Chinese", "Mayan", "Basque", "Mongolian", "Slavic"),
            quizConflicts = listOf(31217L, 31218L)),

        WordEntity(id = 31217, setId = 312, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Hittite", transliteration = "[ˈhɪtaɪt]", translation = "хеттский",
            definition = "Belonging to an ancient people of Anatolia whose war chariots rivalled Egypt's.",
            definitionNative = "Относящийся к древнему народу Анатолии, чьи боевые колесницы соперничали с египетскими.",
            example = "From their capital Hattusa in Anatolia, Hittite kings fought Egypt with war chariots.",
            exampleNative = "Из своей столицы Хаттусы в Анатолии Hittite цари воевали с Египтом на боевых колесницах.",
            pos = "adjective", semanticGroup = "history_ancient_civs", fillInBlankExclusions = listOf(31216L, 31218L, 31219L, 31220L, 31221L),
            fillInBlankDistractors = listOf("Sumerian", "Phoenician", "Etruscan", "Carthaginian", "Frankish", "Celtic", "Aztec", "Viking", "Mongol", "Norman", "Inca", "Japanese", "Saxon", "Polish", "Spanish", "Scottish", "Chinese", "Danish", "Mayan"),
            quizConflicts = listOf(31216L, 31218L, 31219L)),

        WordEntity(id = 31218, setId = 312, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Sumerian", transliteration = "[suˈmɛriən]", translation = "шумерский",
            definition = "Belonging to the first city-builders of south Mesopotamia — inventors of writing.",
            definitionNative = "Относящийся к первым градостроителям юга Двуречья — изобретателям письма.",
            example = "The ancient Sumerian city of Ur lay in southern Mesopotamia, near the Euphrates.",
            exampleNative = "Древний Sumerian город Ур лежал на юге Месопотамии, недалеко от Евфрата.",
            pos = "adjective", semanticGroup = "history_ancient_civs", fillInBlankExclusions = listOf(31217L, 31219L, 31220L, 31221L),
            fillInBlankDistractors = listOf("Phoenician", "Hittite", "Egyptian", "Minoan", "Etruscan", "Carthaginian", "Aztec", "Viking", "Greek", "Celtic", "Mayan", "Roman", "Byzantine", "Norman", "Mongol", "Inca", "Frankish", "Japanese", "Saxon"),
            quizConflicts = listOf(31216L, 31217L, 31219L)),

        WordEntity(id = 31219, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "Phoenician", transliteration = "[fəˈniʃən]", translation = "финикийский",
            definition = "Belonging to a seafaring Mediterranean people who spread their alphabet along its shores.",
            definitionNative = "Принадлежащий морскому средиземноморскому народу, разнёсшему алфавит по берегам.",
            example = "Greek letters developed from the Phoenician alphabet used in Tyre and Carthage.",
            exampleNative = "Греческие буквы развились из Phoenician алфавита, которым пользовались в Тире и Карфагене.",
            pos = "adjective", semanticGroup = "history_ancient_civs", fillInBlankExclusions = listOf(31216L, 31217L, 31218L, 31220L, 31221L),
            fillInBlankDistractors = listOf("Etruscan", "Persian", "Gothic", "Roman", "Celtic", "Armenian", "Cyrillic", "Korean", "Georgian", "Latin", "Mongolian", "Viking", "Slavonic", "Hindi", "Tibetan", "Thai", "Ethiopian"),
            quizConflicts = listOf(31217L, 31218L)),

        WordEntity(id = 31220, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "Byzantine", transliteration = "[ˈbɪzənˌtin]", translation = "византийский",
            definition = "Belonging to the eastern half of the Roman empire, centred on Constantinople.",
            definitionNative = "Относящийся к восточной части Римской империи со столицей в Константинополе.",
            example = "The Byzantine emperor Justinian ruled from Constantinople and built Hagia Sophia.",
            exampleNative = "Правивший из Константинополя Byzantine император Юстиниан построил собор Святой Софии.",
            pos = "adjective", semanticGroup = "history_ancient_civs", fillInBlankExclusions = listOf(31216L, 31217L, 31218L, 31219L, 31221L),
            fillInBlankDistractors = listOf("Carolingian", "Frankish", "Persian", "Babylonian", "Hittite", "Sumerian", "Phoenician", "Chinese", "Mongol", "Russian", "German", "Japanese", "French", "Mughal", "Korean", "Vietnamese", "Brazilian", "Mexican")),

        WordEntity(id = 31221, setId = 312, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "protohistoric", transliteration = "[ˌproʊtoʊhɪˈstɔrɪk]", translation = "протоисторический",
            definition = "From the time just before a people had its own writing, known only from neighbours' texts.",
            definitionNative = "Относящийся ко времени, когда народ сам ещё не писал, но о нём уже писали соседи.",
            example = "We know protohistoric peoples only from their neighbours' texts, as they left none themselves.",
            exampleNative = "Мы знаем protohistoric народы лишь по текстам их соседей, ведь сами они текстов не оставили.",
            pos = "adjective", semanticGroup = "history_ancient_civs", fillInBlankExclusions = listOf(31216L, 31217L, 31218L, 31219L, 31220L),
            fillInBlankDistractors = listOf("medieval", "feudal", "imperial", "colonial", "literate", "monastic", "modern", "urban", "industrial", "contemporary", "digital", "bourgeois", "suburban", "futuristic", "postwar", "bilingual", "democratic", "academic")),

        // ── history_polity_high (4) ───────────────────────────────────────

        WordEntity(id = 31222, setId = 312, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "suzerainty", transliteration = "[ˈsuːzərənti]", translation = "сюзеренитет",
            definition = "The rule of one state over another which keeps internal affairs but owes tribute.",
            definitionNative = "Власть одного государства над другим: зависимое платит дань, но внутренние дела решает само.",
            example = "The small principality kept its own prince but paid tribute under Ottoman suzerainty.",
            exampleNative = "Маленькое княжество сохранило своего князя, но платило дань под османским suzerainty.",
            pos = "noun", semanticGroup = "history_polity_high", fillInBlankExclusions = listOf(31223L, 31224L, 31225L),
            fillInBlankDistractors = listOf("chivalry", "heraldry", "architecture", "craftsmanship", "agriculture", "folklore", "cuisine", "nostalgia", "literacy", "poetry", "hospitality", "calligraphy", "navigation", "embroidery", "mythology", "irrigation", "masonry", "literature", "cartography", "astronomy"),
            quizConflicts = listOf(31225L)),

        WordEntity(id = 31223, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "interregnum", transliteration = "[ˌɪntərˈrɛɡnəm]", translation = "междуцарствие",
            definition = "A gap between two reigns — when the throne is empty and disputes flare up.",
            definitionNative = "Время, когда прежнего правителя уже нет, нового ещё нет, а споры за трон закипают.",
            example = "The empty throne meant a two-year interregnum between the old king and the new.",
            exampleNative = "Пустой трон означал двухлетнее interregnum между старым королём и новым.",
            pos = "noun", semanticGroup = "history_polity_high", fillInBlankExclusions = listOf(31222L, 31224L, 31225L),
            fillInBlankDistractors = listOf("crusade", "coronation", "tournament", "pilgrimage", "expedition", "banquet", "voyage", "apprenticeship", "honeymoon", "scholarship", "rehearsal", "excavation", "drought", "epidemic", "residency", "internship"),
            quizConflicts = listOf(31224L)),

        WordEntity(id = 31224, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "abdication", transliteration = "[ˌæbdɪˈkeɪʃən]", translation = "отречение (от престола)",
            definition = "The formal act of stepping down from the throne and giving up royal power.",
            definitionNative = "Официальный шаг — монарх оставляет трон и отказывается от власти.",
            example = "With his abdication, the king gave up the throne in favour of his brother.",
            exampleNative = "Своим abdication король передал трон брату.",
            pos = "noun", semanticGroup = "history_polity_high", fillInBlankExclusions = listOf(31222L, 31223L, 31225L),
            fillInBlankDistractors = listOf("coronation", "enthronement", "inauguration", "conquest", "triumph", "crusade", "victory", "invasion", "banquet", "tournament", "ancestry", "autobiography", "harvest", "excavation", "portrait", "christening", "feast", "procession"),
            quizConflicts = listOf(31223L)),

        WordEntity(id = 31225, setId = 312, languagePair = "en-ru", rarity = "EPIC",
            original = "hegemony", transliteration = "[hɪˈʤɛməni]", translation = "гегемония",
            definition = "The dominance of one state over its neighbours — usually without formal conquest.",
            definitionNative = "Господство одного государства над соседями — обычно без прямого захвата.",
            example = "Sparta went to war to end Athenian hegemony in the Greek world.",
            exampleNative = "Спарта вступила в войну, чтобы положить конец афинской hegemony в греческом мире.",
            pos = "noun", semanticGroup = "history_polity_high", fillInBlankExclusions = listOf(31222L, 31223L, 31224L),
            quizConflicts = listOf(31222L),
            fillInBlankDistractors = listOf("philosophy", "mythology", "architecture", "theatre", "poetry", "pottery", "hospitality", "sculpture", "astronomy", "folklore", "literature", "generosity", "agriculture", "cuisine", "craftsmanship", "wisdom")),
    )
}
