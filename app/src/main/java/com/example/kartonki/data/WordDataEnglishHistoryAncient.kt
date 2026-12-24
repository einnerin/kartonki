package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — История (level 3, древние цивилизации).
 *
 * Set 455: «История» — углублённый уровень, фокус на древних цивилизациях:
 * Шумер, Египет, Греция, Рим, Майя/Ацтеки, Персия. Лексика про эпохи,
 * артефакты, государственные институты, повседневную жизнь древнего мира.
 * Распределение редкости: 15 RARE + 10 EPIC.
 *
 * Дополняет уже существующие сеты темы «История»:
 *   - Set 31  (WordDataEnglish.kt)          — L2 UNCOMMON (ancient, century, empire…).
 *   - Set 217 (WordDataEnglishExpanded.kt)  — L3 UNCOMMON/RARE (crusade, reformation…).
 *   - Set 306 (WordDataEnglishHistory2.kt)  — L1 COMMON/UNCOMMON (king, queen, castle…).
 *   - Set 312 (WordDataEnglishHistoryL4.kt) — L4 EPIC/LEGENDARY (historiography, ziggurat…).
 *   - Set 313 (WordDataEnglishHistoryL5.kt) — L5 LEGENDARY (merovingian, jacquerie…).
 *
 * Слова setId=455 не пересекаются ни с одним из перечисленных setId (проверено grep).
 *
 * SemanticGroups:
 *   history_ancient_egypt        — pharaoh, hieroglyph, papyrus, obelisk, mummy
 *   history_ancient_mesopotamia  — cuneiform, scribe, satrap
 *   history_ancient_greece       — polis, agora, hoplite, oracle
 *   history_ancient_rome         — aqueduct, gladiator, centurion, senator, legion, emperor
 *   history_ancient_americas     — conquistador, pyramid, codex
 *   history_ancient_objects      — chariot, citadel, amphora, antiquity
 *
 * Word IDs: 45501..45525 (setId × 100 + position).
 */
object WordDataEnglishHistoryAncient {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 455, name = "История",
            description = "Древние цивилизации: Шумер, Египет, Греция, Рим",
            languagePair = "en-ru",
            orderIndex = 454,
            topic = "История", level = 3),
    )

    val words: List<WordEntity> = listOf(

        // ── history_ancient_egypt (5) ─────────────────────────────────────

        WordEntity(id = 45501, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "pharaoh", transliteration = "[ˈfɛroʊ]", translation = "фараон",
            definition = "The supreme ruler of ancient Egypt, worshipped as a living god on earth.",
            definitionNative = "Верховный правитель Древнего Египта, которого почитали как живого бога.",
            example = "The ancient Egyptians built the Great Pyramid as a tomb for a pharaoh.",
            exampleNative = "Древние египтяне построили Великую пирамиду как гробницу для pharaoh.",
            pos = "noun", semanticGroup = "history_ancient_egypt", fillInBlankExclusions = listOf(45502L, 45503L, 45504L, 45505L),
            fillInBlankDistractors = listOf("gladiator", "centurion", "senator", "conquistador", "hoplite", "knight", "samurai", "pope", "bishop", "sultan", "cardinal", "shogun", "pirate", "cowboy", "crusader", "president", "tsar"),
            quizConflicts = listOf(45505L, 45508L, 45518L)),

        WordEntity(id = 45502, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "hieroglyph", transliteration = "[ˈhaɪrəˌɡlɪf]", translation = "иероглиф",
            definition = "A picture-symbol used in old Egyptian writing — owls, hands, suns and stars.",
            definitionNative = "Знак-картинка из старой египетской письменности — совы, ладони, солнца, звёзды.",
            example = "Each hieroglyph in the ancient Egyptian inscription is a small picture, such as an owl.",
            exampleNative = "Каждый hieroglyph в древнеегипетской надписи — это маленький рисунок, например сова.",
            pos = "noun", semanticGroup = "history_ancient_egypt", fillInBlankExclusions = listOf(45501L, 45503L, 45504L, 45505L),
            fillInBlankDistractors = listOf("obelisk", "papyrus", "mummy", "pharaoh", "temple", "sandal", "coffin", "necklace", "chariot", "dagger", "amphora", "scribe", "pyramid", "helmet", "coin", "tomb", "priest"),
            quizConflicts = listOf(45521L, 45506L, 45503L)),

        WordEntity(id = 45503, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "papyrus", transliteration = "[pəˈpaɪrəs]", translation = "папирус",
            definition = "Ancient Egyptian writing material made from the stems of river reeds.",
            definitionNative = "Древнеегипетский материал для письма из стеблей речного тростника.",
            example = "The Egyptians made papyrus from reeds that grew by the Nile and wrote on it.",
            exampleNative = "Египтяне делали papyrus из тростника, который рос у Нила, и писали на нём.",
            pos = "noun", semanticGroup = "history_ancient_egypt", fillInBlankExclusions = listOf(45501L, 45502L, 45504L, 45505L),
            fillInBlankDistractors = listOf("marble", "bronze", "glass", "leather", "silk", "ivory", "granite", "gold", "wool", "iron", "silver", "clay", "velvet", "porcelain", "honey", "concrete", "amber", "steel"),
            quizConflicts = listOf(45521L, 45506L, 45502L)),

        WordEntity(id = 45504, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "obelisk", transliteration = "[ˈɑbəlɪsk]", translation = "обелиск",
            definition = "A tall four-sided stone pillar that gets narrower towards its sharp tip.",
            definitionNative = "Высокий четырёхгранный каменный столб, который сужается к острой верхушке.",
            example = "The granite obelisk is tall and thin, with four sides and a pointed top.",
            exampleNative = "Гранитный obelisk высокий и тонкий, с четырьмя гранями и заострённой верхушкой.",
            pos = "noun", semanticGroup = "history_ancient_egypt", fillInBlankExclusions = listOf(45501L, 45502L, 45503L, 45505L),
            fillInBlankDistractors = listOf("aqueduct", "amphitheatre", "altar", "throne", "staircase", "arch", "bridge", "fountain", "bench", "floor", "coffin", "bowl", "citadel", "millstone", "courtyard", "sphinx", "doorstep"),
            quizConflicts = listOf(45520L)),

        WordEntity(id = 45505, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "mummy", transliteration = "[ˈmʌmi]", translation = "мумия",
            definition = "A dried preserved body wrapped in long strips of cloth for the afterlife.",
            definitionNative = "Высушенное и сохранённое тело, обмотанное длинными полосами ткани для загробной жизни.",
            example = "The mummy in the glass case was still wrapped in its ancient linen bandages.",
            exampleNative = "Лежащая в стеклянной витрине mummy была всё ещё обмотана древними льняными бинтами.",
            pos = "noun", semanticGroup = "history_ancient_egypt", fillInBlankExclusions = listOf(45501L, 45502L, 45503L, 45504L),
            fillInBlankDistractors = listOf("amphora", "obelisk", "chariot", "coin", "helmet", "shield", "vase", "dagger", "necklace", "sword", "crown", "mosaic", "spear", "sandal", "codex", "mirror", "comb"),
            quizConflicts = listOf(45501L)),

        // ── history_ancient_mesopotamia (3) ───────────────────────────────

        WordEntity(id = 45506, setId = 455, languagePair = "en-ru", rarity = "EPIC",
            original = "cuneiform", transliteration = "[kjuˈniəˌfɔrm]", translation = "клинопись",
            definition = "An old wedge-shaped script pressed into wet clay tablets in Mesopotamia.",
            definitionNative = "Древние знаки-чёрточки, которые в Двуречье выдавливали тростником на сырой глине.",
            example = "The people of Mesopotamia wrote in cuneiform by pressing reeds into wet clay.",
            exampleNative = "Жители Месопотамии писали с помощью cuneiform, вдавливая тростник в сырую глину.",
            pos = "noun", semanticGroup = "history_ancient_mesopotamia", fillInBlankExclusions = listOf(45507L, 45508L),
            fillInBlankDistractors = listOf("pencil", "chalk", "ink", "crayon", "charcoal", "shorthand", "calligraphy", "watercolour", "lipstick", "braille", "graffiti", "felt-tip", "italics", "marker", "biro", "invisible ink", "gold ink"),
            quizConflicts = listOf(45502L, 45503L)),

        WordEntity(id = 45507, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "scribe", transliteration = "[skraɪb]", translation = "писец",
            definition = "A person trained to copy texts and keep records in palaces and temples.",
            definitionNative = "Грамотный человек, который в древности копировал тексты и вёл учёт при дворце.",
            example = "The duties of a scribe included writing letters and documents for the king.",
            exampleNative = "В обязанности scribe входило писать письма и документы для царя.",
            pos = "noun", semanticGroup = "history_ancient_mesopotamia", fillInBlankExclusions = listOf(45506L, 45508L),
            fillInBlankDistractors = listOf("gladiator", "soldier", "farmer", "potter", "fisherman", "butcher", "baker", "shepherd", "weaver", "blacksmith", "dancer", "hunter", "charioteer", "sailor", "guard", "stonemason", "centurion", "carpenter")),

        WordEntity(id = 45508, setId = 455, languagePair = "en-ru", rarity = "EPIC",
            original = "satrap", transliteration = "[ˈsætræp]", translation = "сатрап",
            definition = "A Persian governor who ruled a province in the name of the great king.",
            definitionNative = "Персидский наместник, правивший провинцией от имени великого царя.",
            example = "The Persian king sent a satrap to govern the distant province in his name.",
            exampleNative = "Персидский царь послал satrap управлять далёкой провинцией от его имени.",
            pos = "noun", semanticGroup = "history_ancient_mesopotamia", fillInBlankExclusions = listOf(45506L, 45507L),
            fillInBlankDistractors = listOf("gladiator", "scribe", "shepherd", "poet", "baker", "potter", "dancer", "slave", "sculptor", "musician", "cook", "doctor", "gardener", "jester", "carpenter", "fisherman", "blacksmith"),
            quizConflicts = listOf(45516L, 45501L, 45518L)),

        // ── history_ancient_greece (4) ────────────────────────────────────

        WordEntity(id = 45509, setId = 455, languagePair = "en-ru", rarity = "EPIC",
            original = "polis", transliteration = "[ˈpɑlɪs]", translation = "полис, город-государство",
            definition = "An ancient Greek city that had its own laws, courts and army.",
            definitionNative = "Самостоятельная древнегреческая община со своими законами, судом и войском.",
            example = "Every Greek polis, such as Athens or Sparta, had its own laws and army.",
            exampleNative = "Каждый греческий polis, например Афины или Спарта, имел свои законы и войско.",
            pos = "noun", semanticGroup = "history_ancient_greece", fillInBlankExclusions = listOf(45510L, 45511L, 45512L),
            fillInBlankDistractors = listOf("island", "god", "temple", "hero", "philosopher", "river", "mountain", "poet", "sculptor", "alphabet", "vase", "hoplite", "myth", "amphora", "sea", "goddess", "theatre"),
            quizConflicts = listOf(45523L, 45510L)),

        WordEntity(id = 45510, setId = 455, languagePair = "en-ru", rarity = "EPIC",
            original = "agora", transliteration = "[ˈæɡərə]", translation = "агора, рыночная площадь",
            definition = "The open public square of a Greek town — for trade, talk and assembly.",
            definitionNative = "Место в центре греческого города, где граждане торговали, спорили и собирались вместе.",
            example = "People in ancient Athens met, traded and argued in the agora, the city's main square.",
            exampleNative = "Жители древних Афин встречались, торговали и спорили на agora — главной площади города.",
            pos = "noun", semanticGroup = "history_ancient_greece", fillInBlankExclusions = listOf(45509L, 45511L, 45512L),
            fillInBlankDistractors = listOf("citadel", "aqueduct", "tomb", "pyramid", "desert", "forest", "dungeon", "harbour", "kitchen", "library", "stable", "attic", "cave", "vineyard", "lighthouse", "prison", "treasury"),
            quizConflicts = listOf(45509L)),

        WordEntity(id = 45511, setId = 455, languagePair = "en-ru", rarity = "EPIC",
            original = "hoplite", transliteration = "[ˈhɑplaɪt]", translation = "гоплит",
            definition = "A heavily armed Greek foot soldier who fought in tight rows with shield and spear.",
            definitionNative = "Тяжеловооружённый греческий пехотинец, бившийся плотным строем со щитом и копьём.",
            example = "In ancient Greece, a hoplite was a soldier who carried a heavy shield and long spear.",
            exampleNative = "В Древней Греции hoplite был воином, который носил тяжёлый щит и длинное копьё.",
            pos = "noun", semanticGroup = "history_ancient_greece", fillInBlankExclusions = listOf(45509L, 45510L, 45512L),
            fillInBlankDistractors = listOf("pharaoh", "scribe", "senator", "sculptor", "philosopher", "poet", "farmer", "potter", "merchant", "weaver", "shepherd", "baker", "dancer", "doctor", "judge", "messenger", "painter"),
            quizConflicts = listOf(45514L, 45515L, 45517L, 45519L)),

        WordEntity(id = 45512, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "oracle", transliteration = "[ˈɔrəkəl]", translation = "оракул",
            definition = "A priestess or holy place through which the Greek gods answered people's questions.",
            definitionNative = "Жрица или святое место, через которое греческие боги отвечали на вопросы людей.",
            example = "The Greeks travelled to Delphi to ask the oracle about the future.",
            exampleNative = "Греки ездили в Дельфы, чтобы спросить oracle о будущем.",
            pos = "noun", semanticGroup = "history_ancient_greece", fillInBlankExclusions = listOf(45509L, 45510L, 45511L),
            fillInBlankDistractors = listOf("gladiator", "centurion", "baker", "scribe", "hoplite", "blacksmith", "sculptor", "potter", "shepherd", "butcher", "athlete", "merchant", "sailor", "farmer", "conquistador", "weaver", "carpenter")),

        // ── history_ancient_rome (6) ──────────────────────────────────────

        WordEntity(id = 45513, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "aqueduct", transliteration = "[ˈækwəˌdʌkt]", translation = "акведук",
            definition = "A long stone channel on tall arches that carried fresh water into a city.",
            definitionNative = "Длинный каменный жёлоб на высоких арках, по которому в город шла свежая вода.",
            example = "The Romans built an aqueduct to bring clean water from the hills to the city.",
            exampleNative = "Римляне построили aqueduct, чтобы подавать чистую воду с холмов в город.",
            pos = "noun", semanticGroup = "history_ancient_rome", fillInBlankExclusions = listOf(45514L, 45515L, 45516L, 45517L, 45518L),
            fillInBlankDistractors = listOf("obelisk", "arena", "altar", "amphitheatre", "abbey", "academy", "archive", "observatory", "orchard", "inn", "oven", "armoury", "auditorium", "embassy", "amphora", "orphanage")),

        WordEntity(id = 45514, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "gladiator", transliteration = "[ˈɡlædiˌeɪtər]", translation = "гладиатор",
            definition = "A Roman fighter trained to entertain crowds with deadly arena combat.",
            definitionNative = "Римский боец, обученный развлекать толпу смертельными поединками на арене.",
            example = "The crowd in the Colosseum cheered as the gladiator defeated his opponent.",
            exampleNative = "Толпа в Колизее ликовала, когда gladiator победил своего противника.",
            pos = "noun", semanticGroup = "history_ancient_rome", fillInBlankExclusions = listOf(45513L, 45515L, 45516L, 45517L, 45518L),
            fillInBlankDistractors = listOf("senator", "scribe", "pharaoh", "philosopher", "poet", "merchant", "baker", "farmer", "sculptor", "priest", "potter", "oracle", "shepherd", "messenger", "architect", "tailor", "cook", "fisherman"),
            quizConflicts = listOf(45515L, 45511L)),

        WordEntity(id = 45515, setId = 455, languagePair = "en-ru", rarity = "EPIC",
            original = "centurion", transliteration = "[sɛnˈtjʊriən]", translation = "центурион",
            definition = "A Roman officer in command of about a hundred foot soldiers in a legion.",
            definitionNative = "Римский офицер, который командовал примерно сотней пехотинцев в легионе.",
            example = "The Roman centurion shouted an order, and his hundred soldiers raised their shields.",
            exampleNative = "Римский centurion выкрикнул приказ, и сотня его солдат подняла щиты.",
            pos = "noun", semanticGroup = "history_ancient_rome", fillInBlankExclusions = listOf(45513L, 45514L, 45516L, 45517L, 45518L),
            fillInBlankDistractors = listOf("scribe", "pharaoh", "baker", "poet", "philosopher", "merchant", "potter", "oracle", "shepherd", "cook", "sculptor", "farmer", "tailor", "barber", "weaver", "mummy", "musician"),
            quizConflicts = listOf(45514L, 45519L, 45517L, 45511L)),

        WordEntity(id = 45516, setId = 455, languagePair = "en-ru", rarity = "EPIC",
            original = "senator", transliteration = "[ˈsɛnətər]", translation = "сенатор",
            definition = "A member of the old Roman council who debated laws and foreign policy.",
            definitionNative = "Член древнего римского совета, обсуждавший законы и внешнюю политику.",
            example = "As a Roman senator, he helped to make laws and decide questions of war and peace.",
            exampleNative = "Будучи римским senator, он помогал принимать законы и решать вопросы войны и мира.",
            pos = "noun", semanticGroup = "history_ancient_rome", fillInBlankExclusions = listOf(45513L, 45514L, 45515L, 45517L, 45518L),
            fillInBlankDistractors = listOf("gladiator", "baker", "slave", "potter", "cook", "sculptor", "shepherd", "farmer", "weaver", "builder", "actor", "blacksmith", "fisherman", "carpenter", "scribe", "dancer", "tailor", "barber"),
            quizConflicts = listOf(45508L, 45518L)),

        WordEntity(id = 45517, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "legion", transliteration = "[ˈliʤən]", translation = "легион",
            definition = "A large Roman army unit of several thousand foot soldiers under one eagle.",
            definitionNative = "Крупное соединение римской армии — несколько тысяч пехотинцев под одним орлом.",
            example = "A Roman legion had several thousand soldiers and was led by an experienced commander.",
            exampleNative = "Римский legion насчитывал несколько тысяч солдат, и вёл его опытный командир.",
            pos = "noun", semanticGroup = "history_ancient_rome", fillInBlankExclusions = listOf(45513L, 45514L, 45515L, 45516L, 45518L),
            fillInBlankDistractors = listOf("aqueduct", "gladiator", "coin", "villa", "temple", "chariot", "senator", "helmet", "sandal", "bathhouse", "amphora", "mosaic", "scribe", "kitchen", "statue", "bakery", "shield", "library"),
            quizConflicts = listOf(45515L, 45511L)),

        WordEntity(id = 45518, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "emperor", transliteration = "[ˈɛmpərər]", translation = "император",
            definition = "The supreme ruler of a vast realm of many peoples and conquered lands.",
            definitionNative = "Верховный правитель огромной державы из многих народов и завоёванных земель.",
            example = "Augustus became the first emperor of Rome and ruled a vast territory.",
            exampleNative = "Август стал первым emperor Рима и правил огромной территорией.",
            pos = "noun", semanticGroup = "history_ancient_rome", fillInBlankExclusions = listOf(45513L, 45514L, 45515L, 45516L, 45517L),
            fillInBlankDistractors = listOf("gladiator", "slave", "scribe", "baker", "tourist", "sculptor", "architect", "poet", "hoplite", "conquistador", "mummy", "shepherd", "philosopher", "actor", "barber", "cook", "potter"),
            quizConflicts = listOf(45516L, 45508L, 45501L)),

        // ── history_ancient_americas (3) ──────────────────────────────────

        WordEntity(id = 45519, setId = 455, languagePair = "en-ru", rarity = "EPIC",
            original = "conquistador", transliteration = "[kɑnˈkistəˌdɔr]", translation = "конкистадор",
            definition = "A Spanish soldier who seized lands in the Americas about five hundred years ago.",
            definitionNative = "Испанский воин, который около пятисот лет назад захватывал земли в Америке.",
            example = "The Spanish conquistador Hernán Cortés led his soldiers into the Aztec capital.",
            exampleNative = "Испанский conquistador Эрнан Кортес ввёл своих солдат в столицу ацтеков.",
            pos = "noun", semanticGroup = "history_ancient_americas", fillInBlankExclusions = listOf(45520L, 45521L),
            fillInBlankDistractors = listOf("painter", "gladiator", "centurion", "pharaoh", "poet", "composer", "footballer", "dancer", "singer", "architect", "sculptor", "novelist", "guitarist", "philosopher", "bullfighter", "chef", "astronaut"),
            quizConflicts = listOf(45515L, 45511L)),

        WordEntity(id = 45520, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "pyramid", transliteration = "[ˈpɪrəmɪd]", translation = "пирамида",
            definition = "A huge stone monument with four sloping sides meeting at a single point.",
            definitionNative = "Огромный каменный монумент с четырьмя наклонными гранями, сходящимися в одной точке.",
            example = "The sloping sides of the stone pyramid meet at a point high above the desert.",
            exampleNative = "Наклонные грани каменной pyramid сходятся в одной точке высоко над пустыней.",
            pos = "noun", semanticGroup = "history_ancient_americas", fillInBlankExclusions = listOf(45519L, 45521L),
            fillInBlankDistractors = listOf("aqueduct", "amphora", "coffin", "bridge", "throne", "floor", "bathtub", "wall", "arch", "statue", "well", "amphitheatre", "courtyard", "fountain", "altar", "bench", "cave", "citadel"),
            quizConflicts = listOf(45504L)),

        WordEntity(id = 45521, setId = 455, languagePair = "en-ru", rarity = "EPIC",
            original = "codex", transliteration = "[ˈkoʊdɛks]", translation = "кодекс, рукописная книга",
            definition = "An old volume with pages copied by hand, made before the age of printing.",
            definitionNative = "Старинный том из скреплённых листов, созданный ещё до печатных станков.",
            example = "Monks copied every page of the codex by hand, long before printing reached Europe.",
            exampleNative = "Монахи переписали каждую страницу codex от руки задолго до того, как книгопечатание пришло в Европу.",
            pos = "noun", semanticGroup = "history_ancient_americas", fillInBlankExclusions = listOf(45519L, 45520L),
            fillInBlankDistractors = listOf("amphora", "obelisk", "statue", "mosaic", "newspaper", "magazine", "website", "passport", "brochure", "timetable", "crossword", "comic", "menu", "paperback", "leaflet", "cathedral"),
            quizConflicts = listOf(45502L, 45503L)),

        // ── history_ancient_objects (4) ───────────────────────────────────

        WordEntity(id = 45522, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "chariot", transliteration = "[ˈʧɛriət]", translation = "колесница",
            definition = "A two-wheeled cart pulled by horses, ridden in old battles and royal parades.",
            definitionNative = "Лёгкая открытая повозка на конной тяге — для древних битв и царских шествий.",
            example = "Two horses pulled the chariot into battle, with a driver and an archer standing inside.",
            exampleNative = "Две лошади везли chariot в бой, а внутри стояли возница и лучник.",
            pos = "noun", semanticGroup = "history_ancient_objects", fillInBlankExclusions = listOf(45523L, 45524L, 45525L),
            fillInBlankDistractors = listOf("obelisk", "amphora", "throne", "citadel", "coffin", "aqueduct", "boat", "canoe", "tent", "plough", "raft", "barge", "ladder", "gondola", "submarine", "helicopter", "bathtub", "altar")),

        WordEntity(id = 45523, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "citadel", transliteration = "[ˈsɪtədəl]", translation = "цитадель",
            definition = "A strong fortress on high ground inside a city — its last line of defence.",
            definitionNative = "Мощная крепость на возвышении внутри города — последний рубеж обороны.",
            example = "The citadel stood on the highest hill, and its thick walls protected the whole city.",
            exampleNative = "На самом высоком холме стояла citadel, и её толстые стены защищали весь город.",
            pos = "noun", semanticGroup = "history_ancient_objects", fillInBlankExclusions = listOf(45522L, 45524L, 45525L),
            fillInBlankDistractors = listOf("market", "garden", "stadium", "fountain", "statue", "obelisk", "lighthouse", "theatre", "orchard", "school", "windmill", "library", "inn", "vineyard", "bakery", "museum", "observatory", "bathhouse"),
            quizConflicts = listOf(45509L)),

        WordEntity(id = 45524, setId = 455, languagePair = "en-ru", rarity = "EPIC",
            original = "amphora", transliteration = "[ˈæmfərə]", translation = "амфора",
            definition = "A tall clay jar with two handles, used in ancient times for wine and oil.",
            definitionNative = "Высокий глиняный сосуд с двумя ручками, в котором в древности хранили вино и масло.",
            example = "The Greeks stored wine in a tall clay amphora with two handles.",
            exampleNative = "Греки хранили вино в высокой глиняной amphora с двумя ручками.",
            pos = "noun", semanticGroup = "history_ancient_objects", fillInBlankExclusions = listOf(45522L, 45523L, 45525L),
            fillInBlankDistractors = listOf("teaspoon", "plate", "tile", "brick", "statue", "oven", "lamp", "coin", "chariot", "helmet", "obelisk", "mask", "tablet", "flute", "roof", "wheel", "chimney", "whistle")),

        WordEntity(id = 45525, setId = 455, languagePair = "en-ru", rarity = "RARE",
            original = "antiquity", transliteration = "[ænˈtɪkwəti]", translation = "античность, древность",
            definition = "The far-off age of Greece and Rome, before the Middle Ages began in Europe.",
            definitionNative = "Далёкая эпоха Греции и Рима — до того, как в Европе начались Средние века.",
            example = "Homer and Plato are two of the most famous writers of antiquity.",
            exampleNative = "Гомер и Платон — двое из самых известных авторов antiquity.",
            pos = "noun", semanticGroup = "history_ancient_objects", fillInBlankExclusions = listOf(45522L, 45523L, 45524L),
            fillInBlankDistractors = listOf("modernity", "childhood", "science fiction", "crime fiction", "journalism", "astronomy", "chemistry", "photography", "jazz", "cinema", "tourism", "gardening", "ballet", "football", "motherhood", "television", "advertising", "romanticism")),
    )
}
