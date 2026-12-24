package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Еда и кулинария (level 5, носитель языка).
 *
 * Set 320: «Еда и кулинария: носитель языка» — высокая гастрономия:
 * винодельческая лексика, дегустационная терминология, концепты haute cuisine,
 * редкие описательные прилагательные и литературные глаголы поглощения пищи.
 *
 * Распределение редкости: 22 LEGENDARY + 3 EPIC — два смежных уровня шкалы.
 *
 * Дополняет уже существующие сеты темы «Еда и кулинария»:
 *   - Set 262 (WordDataEnglishBatch7.kt)    — L1 COMMON/UNCOMMON, фрукты и ягоды.
 *   - Set 230 (WordDataEnglishExpanded.kt)  — L2, базовая кулинарная лексика.
 *   - Set 231 (WordDataEnglishExpanded.kt)  — L3, гастрономия (часть EPIC).
 *   - Set 319 (WordDataEnglishFoodL4.kt)    — L4 RARE/EPIC, техники готовки.
 *
 * L5 берёт более «литературную» зону темы: не техники готовки (это L4),
 * а культуру еды — вино, дегустация, гастрономические концепты, поэтика вкуса.
 *
 * SemanticGroups (5 × 5):
 *   food_oenology       — sommelier, terroir, decanter, varietal, tannin
 *   food_tasting        — palate, mouthfeel, finish, sapid, gustatory
 *   food_haute_cuisine  — degustation, prix-fixe, foie-gras, nouvelle, gastronomique
 *   food_descriptive    — ambrosial, palatable, succulent, piquant, unctuous
 *   food_literary_verbs — masticate, savour, imbibe, regale, sup
 *
 * Word IDs: 32001..32025 (setId × 100 + position).
 */
object WordDataEnglishFoodL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 320, name = "Еда и кулинария",
            description = "Вино, дегустация и удовольствие от изысканной еды",
            languagePair = "en-ru",
            topic = "Еда и кулинария", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── food_oenology (5) ─────────────────────────────────────────────

        WordEntity(id = 32001, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "sommelier", transliteration = "[ˌsʌməlˈjeɪ]", translation = "сомелье (специалист по винам)",
            definition = "A trained restaurant expert who helps guests pick a wine to match each dish.",
            definitionNative = "Человек в ресторане, который подскажет, какую бутылку открыть к рыбе, а какую — к мясу.",
            example = "As head sommelier, she helps hotel guests choose the right wine for each dish.",
            exampleNative = "В должности главного sommelier она помогает гостям отеля выбрать подходящее вино к каждому блюду.",
            pos = "noun", semanticGroup = "gourmet_people",
            quizConflicts = listOf(32023L),
            fillInBlankDistractors = listOf("coroner", "locksmith", "midwife", "radiologist", "umpire", "proofreader", "seamstress", "surveyor", "paramedic", "undertaker", "chauffeur", "archaeologist", "sculptor", "prosecutor", "metallurgist")),

        WordEntity(id = 32002, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "decanter", transliteration = "[dɪˈkæntər]", translation = "декантер (графин для вина)",
            definition = "A wide glass vessel into which wine is poured so it can breathe before serving.",
            definitionNative = "Широкий стеклянный сосуд: туда переливают красное, чтобы оно подышало.",
            example = "Pour the red wine into a decanter and let it breathe for an hour.",
            exampleNative = "Перелей красное вино в decanter и дай ему подышать час.",
            pos = "noun", semanticGroup = "gourmet_wine",
            fillInBlankDistractors = listOf("cleaver", "mandoline", "doily", "coaster", "trestle", "spatula", "whisk", "grater", "peeler", "corkscrew", "rolling pin", "crouton", "dish rack", "can opener", "tablecloth")),

        WordEntity(id = 32003, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "palate", transliteration = "[ˈpælət]", translation = "вкусовое чутьё, вкус",
            definition = "A person's ability to notice and judge fine differences in food and drink.",
            definitionNative = "Умение уловить в еде и напитках тончайшие оттенки — без него не обойтись повару.",
            example = "With her refined palate, the chef can name every spice in a curry.",
            exampleNative = "Благодаря своему утончённому palate шеф-повар может назвать каждую специю в карри.",
            pos = "noun", semanticGroup = "gourmet_senses",
            quizConflicts = listOf(32004L, 32005L, 32014L),
            fillInBlankDistractors = listOf("larynx", "vibrato", "posture", "footwork", "silhouette", "collarbone", "hairline", "nape", "prose", "brow", "stamina", "agility", "handshake", "embroidery", "countenance")),

        WordEntity(id = 32004, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "mouthfeel", transliteration = "[ˈmaʊθˌfil]", translation = "ощущение во рту (от еды или напитка)",
            definition = "The way food or drink touches your tongue: silky, creamy, thin, or grainy.",
            definitionNative = "Каким кажется языку кусок или глоток: гладким, бархатистым, густым, зернистым.",
            example = "This ice cream tastes great, but ice crystals ruin the smooth mouthfeel.",
            exampleNative = "Это мороженое очень вкусное, но кристаллики льда портят нежное mouthfeel.",
            pos = "noun", semanticGroup = "gourmet_senses",
            quizConflicts = listOf(32003L, 32005L),
            fillInBlankDistractors = listOf("rind", "marinade", "vinaigrette", "brine", "broth", "seasoning", "relish", "lard", "aspic", "crouton", "appetizer", "condiment", "provenance", "charcuterie", "sediment")),

        WordEntity(id = 32005, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "finish", transliteration = "[ˈfɪnɪʃ]", translation = "послевкусие (вина, виски)",
            definition = "The flavor that stays with you after a sip of wine or whiskey is swallowed.",
            definitionNative = "То, что ещё чувствуешь на языке, когда бокал уже отставлен: тепло, дым, сладость.",
            example = "This whiskey has a long finish: you still taste smoke a minute after swallowing.",
            exampleNative = "У этого виски долгое finish: дым чувствуешь ещё минуту после глотка.",
            pos = "noun", semanticGroup = "gourmet_senses",
            quizConflicts = listOf(32003L, 32004L, 32011L),
            fillInBlankDistractors = listOf("rind", "marinade", "ladle", "corkscrew", "hem", "lapel", "gangway", "preface", "waybill", "hairline", "lease", "summons", "silhouette", "footnote", "spatula")),

        // ── food_tasting (5) ──────────────────────────────────────────────

        WordEntity(id = 32006, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "foie gras", transliteration = "[ˌfwɑˈgrɑ]", translation = "фуа-гра (печень гуся или утки)",
            definition = "A rich French dish of fattened goose or duck liver, soft as butter.",
            definitionNative = "Французский деликатес из откормленной птицы, нежный, как сливочное масло.",
            example = "The menu offers foie gras, a rich French delicacy made from goose liver.",
            exampleNative = "В меню есть foie gras — жирный французский деликатес из гусиной печени.",
            pos = "noun", semanticGroup = "gourmet_dishes",
            quizConflicts = listOf(32009L, 32010L),
            fillInBlankDistractors = listOf("ganache", "consommé", "vinaigrette", "saffron", "caviar", "veal", "kohlrabi", "bok choy", "roux", "lard", "trout", "cod", "horseradish", "papaya", "arugula")),

        WordEntity(id = 32007, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "succulent", transliteration = "[ˈsʌkjələnt]", translation = "сочный (о мясе, фруктах)",
            definition = "Tender and full of tasty juices that burst out at the very first bite.",
            definitionNative = "Такой, что брызжет при каждом укусе, — как спелый персик или хороший стейк.",
            example = "The roast lamb was so succulent that juice ran down our chins.",
            exampleNative = "Запечённая баранина была такой succulent, что сок стекал у нас по подбородкам.",
            pos = "adjective", semanticGroup = "gourmet_flavors",
            quizConflicts = listOf(32016L, 32017L, 32025L),
            fillInBlankDistractors = listOf("bland", "parched", "arid", "scrawny", "crunchy", "gaunt", "frigid", "perishable", "overpriced", "threadbare", "stale", "overcooked", "leathery", "tasteless", "brittle")),

        WordEntity(id = 32008, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "gastronomy", transliteration = "[gæˈstrɑnəmi]", translation = "гастрономия",
            definition = "The art and science of choosing, cooking, and eating good food.",
            definitionNative = "Искусство хорошо готовить и есть с толком и со знанием дела.",
            example = "Her blog is devoted to gastronomy: fine restaurants, rare wines, and new recipes.",
            exampleNative = "Её блог посвящён gastronomy: изысканным ресторанам, редким винам и новым рецептам.",
            pos = "noun", semanticGroup = "gourmet_dining",
            fillInBlankDistractors = listOf("cartography", "horticulture", "cryptography", "masonry", "jurisprudence", "meteorology", "genealogy", "embroidery", "upholstery", "asceticism", "archaeology", "choreography", "mythology", "astronomy", "taxidermy")),

        WordEntity(id = 32009, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "amuse-bouche", transliteration = "[əˌmuzˈbuʃ]", translation = "амюз-буш (комплимент от шефа)",
            definition = "A tiny savory treat the chef sends out for free before the first course.",
            definitionNative = "Крошечная закуска, которую ресторан бесплатно приносит перед ужином.",
            example = "The dinner began with a one-bite amuse-bouche, a little gift from the chef.",
            exampleNative = "Ужин начался с amuse-bouche на один укус — маленького подарка от шефа.",
            pos = "noun", semanticGroup = "gourmet_dining",
            quizConflicts = listOf(32006L, 32010L),
            fillInBlankDistractors = listOf("tureen", "doily", "skillet", "ladle", "griddle", "marinade", "vinaigrette", "roux", "cleaver", "colander", "seasoning", "condiment", "gratuity", "brine", "napkin")),

        WordEntity(id = 32010, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "tartare", transliteration = "[tɑrˈtɑr]", translation = "тартар (блюдо из сырого мяса или рыбы)",
            definition = "A cold dish of finely chopped meat or fish that is never cooked.",
            definitionNative = "Холодная закуска из рубленой говядины или лосося, которую не жарят и не варят.",
            example = "The beef tartare is served raw, with an egg yolk on top.",
            exampleNative = "Говяжий tartare подают сырым, с яичным желтком сверху.",
            pos = "noun", semanticGroup = "gourmet_dishes",
            quizConflicts = listOf(32006L, 32009L),
            fillInBlankDistractors = listOf("broth", "stew", "consommé", "confit", "aspic", "marinade", "reduction", "seasoning", "roux", "crouton", "doneness", "goulash", "casserole", "gravy", "bouillon")),

        // ── food_haute_cuisine (5) ────────────────────────────────────────

        WordEntity(id = 32011, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "terroir", transliteration = "[tɛrˈwɑr]", translation = "терруар (природные условия виноградника)",
            definition = "The soil, climate, and slope of one place that give its wine a special character.",
            definitionNative = "Земля, солнце и ветер одного места, которые потом чувствуются в бокале.",
            example = "Chalky soil and cool sea winds give this vineyard its unique terroir.",
            exampleNative = "Меловая почва и прохладный морской ветер создают неповторимый terroir этого виноградника.",
            pos = "noun", semanticGroup = "gourmet_wine",
            quizConflicts = listOf(32005L, 32012L, 32013L),
            fillInBlankDistractors = listOf("aqueduct", "pergola", "gazebo", "moat", "balustrade", "portico", "parapet", "culvert", "cornice", "waybill", "scullery", "facade", "lineage", "irrigation", "payroll")),

        WordEntity(id = 32012, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "varietal", transliteration = "[vəˈraɪətəl]", translation = "сортовое вино (из одного сорта винограда)",
            definition = "A wine made mostly from one kind of grape and labeled with that grape's name.",
            definitionNative = "Напиток, названный по главной ягоде в бутылке: мерло, шардоне, рислинг.",
            example = "Unlike a blend, a varietal is made mostly from one type of grape.",
            exampleNative = "В отличие от купажа, varietal делают в основном из одного сорта винограда.",
            pos = "noun", semanticGroup = "gourmet_wine",
            quizConflicts = listOf(32011L),
            fillInBlankDistractors = listOf("ganache", "consommé", "roux", "crouton", "tureen", "decanter", "ramekin", "brine", "tartare", "rind", "caper", "scallop", "marinade", "broth", "corkscrew")),

        WordEntity(id = 32013, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tannin", transliteration = "[ˈtænɪn]", translation = "танин",
            definition = "A natural substance from grape skins that makes red wine taste bitter and dry.",
            definitionNative = "Вещество из кожицы винограда, от которого после глотка красного вяжет во рту.",
            example = "Young red wine is high in tannin and leaves your mouth dry and rough.",
            exampleNative = "В молодом красном вине много tannin, и после него во рту сухо и шершаво.",
            pos = "noun", semanticGroup = "gourmet_wine",
            quizConflicts = listOf(32011L),
            fillInBlankDistractors = listOf("chlorophyll", "cortisol", "leptin", "glycogen", "methane", "saffron", "turmeric", "lard", "cardamom", "lactate", "marjoram", "gluten", "lactose", "collagen", "cholesterol")),

        WordEntity(id = 32014, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gustatory", transliteration = "[ˈgʌstəˌtɔri]", translation = "вкусовой",
            definition = "Relating to the sense of taste: what the tongue notices in food.",
            definitionNative = "Связанный с тем, что улавливает язык: сладкое, солёное, кислое или горькое.",
            example = "Taste buds send gustatory signals from the tongue to the brain.",
            exampleNative = "Рецепторы посылают gustatory сигналы от языка в мозг.",
            pos = "adjective", semanticGroup = "gourmet_senses",
            quizConflicts = listOf(32003L),
            fillInBlankDistractors = listOf("seismic", "gluteal", "clavicular", "nasolabial", "lacrimal", "scapular", "periorbital", "geothermal", "supraorbital", "tectonic", "nautical", "auditory", "optic", "cardiac", "pulmonary")),

        WordEntity(id = 32015, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "prix fixe", transliteration = "[ˌpriˈfiks]", translation = "комплексный обед (по фиксированной цене)",
            definition = "A restaurant meal of several courses that costs one set amount.",
            definitionNative = "Несколько блюд в ресторане, за которые платишь одну заранее известную сумму.",
            example = "Choose the prix fixe: an appetizer, a main course, and dessert for thirty dollars.",
            exampleNative = "Выбери prix fixe: закуска, основное блюдо и десерт за тридцать долларов.",
            pos = "noun", semanticGroup = "gourmet_dining",
            fillInBlankDistractors = listOf("charcuterie", "foie gras", "tartare", "amuse-bouche", "aspic", "consommé", "confit", "gratuity", "ganache", "mirepoix", "decanter", "varietal", "caviar", "veal", "condiment")),

        // ── food_descriptive (5) ──────────────────────────────────────────

        WordEntity(id = 32016, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ambrosial", transliteration = "[æmˈbroʊʒəl]", translation = "божественный на вкус",
            definition = "So delicious or sweet-smelling that it seems made for the gods.",
            definitionNative = "Настолько восхитительный, будто его готовили на Олимпе, а не на кухне.",
            example = "The honey cake was ambrosial, and the guests sighed with delight at every bite.",
            exampleNative = "Медовый торт был ambrosial, и гости вздыхали от восторга с каждым кусочком.",
            pos = "adjective", semanticGroup = "gourmet_flavors",
            quizConflicts = listOf(32007L, 32017L, 32025L),
            fillInBlankDistractors = listOf("parched", "arid", "leaden", "sallow", "fallow", "gnarled", "threadbare", "calamitous", "pernicious", "bloated", "haggard", "rancid", "moldy", "inedible", "overcooked")),

        WordEntity(id = 32017, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "unctuous", transliteration = "[ˈʌŋkʧuəs]", translation = "маслянистый, обволакивающий (о еде)",
            definition = "Rich, smooth, and oily on the tongue, like melted butter.",
            definitionNative = "Гладкий и жирный — мягкой плёнкой ложится на язык, как густая подливка.",
            example = "Slowly cooked pork belly turns soft and unctuous as the fat melts.",
            exampleNative = "Свиная грудинка медленно томится, жир тает, и она становится мягкой и unctuous.",
            pos = "adjective", semanticGroup = "gourmet_flavors",
            quizConflicts = listOf(32007L, 32016L, 32025L),
            fillInBlankDistractors = listOf("crunchy", "arid", "parched", "frigid", "gelid", "gnarled", "wiry", "gaunt", "threadbare", "hirsute", "leathery", "brittle", "gritty", "stale", "petrified")),

        WordEntity(id = 32018, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "masticate", transliteration = "[ˈmæstəˌkeɪt]", translation = "пережёвывать, жевать (книжн.)",
            definition = "To grind food with the teeth until it is soft enough to swallow.",
            definitionNative = "Долго работать зубами, пока кусок не превратится в мягкую кашицу.",
            example = "Cows masticate grass for hours, grinding it between their flat back teeth.",
            exampleNative = "Коровы часами masticate траву, перетирая её плоскими задними зубами.",
            pos = "verb", semanticGroup = "gourmet_actions",
            quizConflicts = listOf(32022L),
            fillInBlankDistractors = listOf("graft", "propagate", "decant", "parboil", "blanch", "deglaze", "nurture", "drape", "baste", "emulsify", "infuse", "impound", "pollinate", "fertilize", "irrigate")),

        WordEntity(id = 32019, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "imbibe", transliteration = "[ɪmˈbaɪb]", translation = "пить, выпивать (о спиртном, книжн.)",
            definition = "To drink, especially alcohol; today the word sounds formal or playful.",
            definitionNative = "Осушать бокалы и рюмки — так говорят в книгах или в шутку.",
            example = "With these pills, you must not imbibe any alcohol.",
            exampleNative = "С этими таблетками нельзя imbibe никакой алкоголь.",
            pos = "verb", semanticGroup = "gourmet_actions",
            quizConflicts = listOf(32021L, 32022L),
            fillInBlankDistractors = listOf("braise", "julienne", "debone", "parboil", "masticate", "sear", "dredge", "strum", "graft", "traverse", "appease", "regale", "knead", "mince", "chisel")),

        WordEntity(id = 32020, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "regale", transliteration = "[rɪˈgeɪl]", translation = "потчевать, угощать",
            definition = "To treat guests to plenty of fine food and drink.",
            definitionNative = "Кормить гостей с размахом: стол ломится, а тарелки не пустеют.",
            example = "Grandma loves to regale her guests with endless pies and homemade jam.",
            exampleNative = "Бабушка любит regale своих гостей бесконечными пирогами и домашним вареньем.",
            pos = "verb", semanticGroup = "gourmet_actions",
            quizConflicts = listOf(32021L),
            fillInBlankDistractors = listOf("extradite", "impeach", "acquit", "vilify", "castigate", "rebuke", "denounce", "usurp", "disenfranchise", "slander", "antagonize", "discredit", "impersonate", "evict", "deport")),

        // ── food_literary_verbs (5) ───────────────────────────────────────

        WordEntity(id = 32021, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sup", transliteration = "[sʌp]", translation = "ужинать (устар.)",
            definition = "To have your evening meal; people rarely use this old word today.",
            definitionNative = "Есть на исходе дня — слово из старинных книг.",
            example = "At dusk the monks sat down to sup on bread and cheese.",
            exampleNative = "В сумерках монахи сели sup хлебом и сыром.",
            pos = "verb", semanticGroup = "gourmet_actions",
            quizConflicts = listOf(32019L, 32020L, 32022L),
            fillInBlankDistractors = listOf("abscond", "gallivant", "perambulate", "traipse", "saunter", "prowl", "meander", "stagger", "peregrinate", "slumber", "lurch", "decamp", "kneel", "hibernate", "glide")),

        WordEntity(id = 32022, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "savor", transliteration = "[ˈseɪvər]", translation = "смаковать",
            definition = "To eat or drink slowly, enjoying every moment of the taste.",
            definitionNative = "Есть не спеша, растягивая удовольствие от каждого кусочка.",
            example = "Don't gulp down the chocolate: let it melt on your tongue and savor it.",
            exampleNative = "Не глотай шоколад сразу: дай ему растаять на языке и savor его.",
            pos = "verb", semanticGroup = "gourmet_actions",
            quizConflicts = listOf(32018L, 32019L, 32021L),
            fillInBlankDistractors = listOf("decant", "knead", "whisk", "mince", "fillet", "sauté", "parboil", "julienne", "garnish", "debone", "marinate", "braise", "poach", "ferment", "grate")),

        WordEntity(id = 32023, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "connoisseur", transliteration = "[ˌkɑnəˈsɜr]", translation = "знаток, ценитель",
            definition = "Someone who knows a lot about fine food, wine, or art and judges it well.",
            definitionNative = "Человек, который с первого взгляда или глотка отличит шедевр от подделки.",
            example = "A true wine connoisseur, my uncle can name the vintage after one sip.",
            exampleNative = "Истинный connoisseur вина, мой дядя может назвать год урожая после одного глотка.",
            pos = "noun", semanticGroup = "gourmet_people",
            quizConflicts = listOf(32001L, 32024L),
            fillInBlankDistractors = listOf("usher", "umpire", "chauffeur", "undertaker", "vagabond", "misanthrope", "scapegoat", "whistleblower", "courier", "prizefighter", "notary", "coroner", "teetotaler", "novice", "philistine")),

        WordEntity(id = 32024, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gourmand", transliteration = "[ˈgʊrmɑnd]", translation = "любитель вкусно поесть, чревоугодник",
            definition = "A person who loves good food and often eats too much of it.",
            definitionNative = "Тот, кто обожает хорошую кухню, а вовремя остановиться за столом не умеет.",
            example = "A true gourmand, he finished four rich courses and asked for more dessert.",
            exampleNative = "Настоящий gourmand, он съел четыре сытных блюда и попросил ещё десерта.",
            pos = "noun", semanticGroup = "gourmet_people",
            quizConflicts = listOf(32023L),
            fillInBlankDistractors = listOf("stoic", "curmudgeon", "misanthrope", "polymath", "demagogue", "bibliophile", "cinephile", "numismatist", "sophist", "muckraker", "lexicographer", "hermit", "puritan", "dieter", "minimalist")),

        WordEntity(id = 32025, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "full-bodied", transliteration = "[ˌfʊlˈbɑdid]", translation = "полнотелый, насыщенный (о вине)",
            definition = "Having a strong, rich, heavy taste, as some red wines do.",
            definitionNative = "Про вино густое и плотное: глоток будто занимает собой весь рот.",
            example = "With steak, choose a full-bodied red wine, not a light, watery one.",
            exampleNative = "К стейку выбирай full-bodied красное вино, а не лёгкое и водянистое.",
            pos = "adjective", semanticGroup = "gourmet_flavors",
            quizConflicts = listOf(32007L, 32016L, 32017L),
            fillInBlankDistractors = listOf("bland", "parched", "gaunt", "scrawny", "threadbare", "toxic", "counterfeit", "crunchy", "frigid", "salty", "sallow", "sluggish", "flimsy", "diluted", "rancid")),
    )
}
