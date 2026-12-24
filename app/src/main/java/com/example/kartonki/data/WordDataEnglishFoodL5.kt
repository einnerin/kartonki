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
            description = "Высокая гастрономия: винодельческие термины, дегустационная лексика, экзотика",
            languagePair = "en-ru",
            topic = "Еда и кулинария", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── food_oenology (5) ─────────────────────────────────────────────

        WordEntity(id = 32001, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sommelier", transliteration = "[ˌsɑməlˈjeɪ]", translation = "сомелье (мастер по винам)",
            definition = "A trained restaurant expert who picks wines to match each dish.",
            definitionNative = "Знаток в ресторане: советует, какую бутылку из погреба открыть к каждому блюду.",
            example = "As head sommelier, she tastes hundreds of wines a year and runs the hotel's cellar.",
            exampleNative = "Как главный sommelier она пробует сотни вин в год и заведует погребом отеля.",
            pos = "noun", semanticGroup = "food_oenology", fillInBlankExclusions = listOf(32002L, 32003L, 32004L, 32005L),
            fillInBlankDistractors = listOf("baker", "butcher", "barista", "housekeeper", "receptionist", "porter", "gardener", "florist", "lifeguard", "coach", "nurse", "librarian", "teacher", "cashier", "accountant", "groom", "hairdresser")),

        WordEntity(id = 32002, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "terroir", transliteration = "[tɛˈrwɑr]", translation = "терруар (характер места произрастания)",
            definition = "The unique flavour a wine takes from its soil, climate and slope.",
            definitionNative = "Уникальный вкус, который вино берёт от почвы, климата и склона.",
            example = "Chalky soil and cool sea winds give this vineyard its unique terroir.",
            exampleNative = "Меловая почва и прохладный морской ветер создают уникальный terroir этого виноградника.",
            pos = "noun", semanticGroup = "food_oenology", fillInBlankExclusions = listOf(32001L, 32003L, 32004L, 32005L),
            fillInBlankDistractors = listOf("decanter", "sommelier", "corkscrew", "barrel", "cellar", "palate", "bottle", "cork", "label", "menu", "recipe", "sauce", "waiter", "owner", "cutlery", "fence", "tractor", "logo"),
            quizConflicts = listOf(32008L, 32004L)),

        WordEntity(id = 32003, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "decanter", transliteration = "[dɪˈkæntər]", translation = "декантер (графин для вина)",
            definition = "A wide glass vessel into which old wine is poured to breathe.",
            definitionNative = "Широкий стеклянный сосуд: туда переливают старое красное, чтобы оно подышало.",
            example = "Pour the old wine into a decanter an hour before dinner to let it breathe.",
            exampleNative = "Перелей старое вино в decanter за час до ужина, чтобы оно подышало.",
            pos = "noun", semanticGroup = "food_oenology", fillInBlankExclusions = listOf(32001L, 32002L, 32004L, 32005L),
            fillInBlankDistractors = listOf("corkscrew", "cork", "coaster", "colander", "platter", "sommelier", "vineyard", "napkin", "tablecloth", "teaspoon", "grater", "fork", "toaster", "chopstick", "menu", "whisk", "rolling pin", "tray")),

        WordEntity(id = 32004, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "varietal", transliteration = "[vəˈraɪətəl]", translation = "сортовое вино (из одного сорта винограда)",
            definition = "A wine made mostly from one kind of grape and named after it, such as Merlot.",
            definitionNative = "Напиток почти целиком из ягод единственного вида: на этикетке так и пишут — мерло.",
            example = "Unlike a blend, a varietal is made almost entirely from one type of grape.",
            exampleNative = "В отличие от купажа, varietal делают почти целиком из одного сорта винограда.",
            pos = "noun", semanticGroup = "food_oenology", fillInBlankExclusions = listOf(32001L, 32002L, 32003L, 32005L),
            fillInBlankDistractors = listOf("lager", "stout", "cider", "cocktail", "lemonade", "milkshake", "decanter", "corkscrew", "soufflé", "pancake", "sandwich", "stew", "broth", "cheesecake", "palate", "terroir", "pudding"),
            quizConflicts = listOf(32002L)),

        WordEntity(id = 32005, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tannin", transliteration = "[ˈtænɪn]", translation = "танин (вяжущее вещество в вине)",
            definition = "A bitter compound from grape skins that dries the mouth in red wine.",
            definitionNative = "Горечь из виноградной кожицы: после глотка молодого красного сушит язык.",
            example = "Young red wine is high in tannin, so it leaves your mouth dry and rough.",
            exampleNative = "В молодом красном вине много tannin, поэтому после него во рту сухо и шершаво.",
            pos = "noun", semanticGroup = "food_oenology", fillInBlankExclusions = listOf(32001L, 32002L, 32003L, 32004L, 32007L, 32008L),
            fillInBlankDistractors = listOf("caffeine", "starch", "gluten", "yeast", "protein", "fat", "gelatine", "cream", "butter", "salt", "honey", "fibre", "calcium", "cholesterol", "mustard", "flour", "oil"),
            quizConflicts = listOf(32008L, 32007L)),

        // ── food_tasting (5) ──────────────────────────────────────────────

        WordEntity(id = 32006, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "palate", transliteration = "[ˈpælət]", translation = "вкусовое чутьё / нёбо",
            definition = "The trained sense of taste a person uses to judge fine food and drink.",
            definitionNative = "Умение тонко различать оттенки еды и напитков — без него не обойтись повару.",
            example = "With her refined palate, the chef can name every spice in a curry.",
            exampleNative = "Благодаря своему утончённому palate шеф-повар может назвать каждую специю в карри.",
            pos = "noun", semanticGroup = "food_tasting", fillInBlankExclusions = listOf(32007L, 32008L),
            quizConflicts = listOf(32008L, 32010L, 32007L),
            fillInBlankDistractors = listOf("mouthfeel", "terroir", "finish", "tannin", "recipe", "menu", "dining room", "cutlery", "accent", "handwriting", "posture", "wardrobe", "haircut", "signature", "necktie", "jawline")),

        WordEntity(id = 32007, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mouthfeel", transliteration = "[ˈmaʊθˌfil]", translation = "ощущение во рту (текстура напитка/еды)",
            definition = "The texture of food or drink on your tongue — silky, creamy, thin or grainy.",
            definitionNative = "Каким кажется языку кусок или глоток: гладким, бархатистым, густым, зернистым.",
            example = "Full-fat yoghurt has a thick, creamy mouthfeel that the low-fat kind lacks.",
            exampleNative = "У жирного йогурта густое, сливочное mouthfeel, которого нет у обезжиренного.",
            pos = "noun", semanticGroup = "food_tasting", fillInBlankExclusions = listOf(32006L, 32008L),
            fillInBlankDistractors = listOf("palate", "terroir", "tannin", "crunch", "sizzle", "appetite", "calorie", "recipe", "vitamin", "menu", "label", "lid", "carton", "price", "vintage", "slogan", "shelf life"),
            quizConflicts = listOf(32008L, 32005L, 32006L)),

        WordEntity(id = 32008, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "finish", transliteration = "[ˈfɪnɪʃ]", translation = "послевкусие (вина, виски)",
            definition = "The taste left in the mouth after swallowing a sip of wine or whisky.",
            definitionNative = "То, что ещё чувствуешь на языке, когда глоток уже проглочен: тепло, дым, сладость.",
            example = "This whisky has a long finish: you still taste smoke a minute after swallowing.",
            exampleNative = "У этого виски долгое finish: дым чувствуешь ещё минуту после глотка.",
            pos = "noun", semanticGroup = "food_tasting", fillInBlankExclusions = listOf(32006L, 32007L),
            quizConflicts = listOf(32002L, 32005L, 32006L, 32007L),
            fillInBlankDistractors = listOf("terroir", "tannin", "decanter", "cork", "label", "barrel", "garnish", "recipe", "menu", "straw", "spoon", "bottle", "ladle", "vineyard", "waiter")),

        WordEntity(id = 32009, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sapid", transliteration = "[ˈsæpɪd]", translation = "вкусный, насыщенный по вкусу",
            definition = "Having a strong, pleasant flavour — the kind that wakes up the tongue.",
            definitionNative = "Такой яркий и аппетитный, что язык сразу просыпается, — совсем не пресный.",
            example = "Slow cooking turned cheap bones and vegetables into a rich, sapid broth.",
            exampleNative = "Долгая варка превратила дешёвые кости и овощи в наваристый, sapid бульон.",
            pos = "adjective", semanticGroup = "food_tasting", fillInBlankExclusions = listOf(32010L, 32016L, 32017L, 32019L, 32020L),
            fillInBlankDistractors = listOf("bland", "flavourless", "insipid", "tasteless", "stale", "crunchy", "crispy", "chewy", "crumbly", "brittle", "flaky", "raw", "mouldy", "leafy", "bony", "gustatory", "hungry", "thirsty"),
            quizConflicts = listOf(32010L, 32016L, 32017L, 32018L, 32019L, 32020L)),

        WordEntity(id = 32010, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gustatory", transliteration = "[ˈɡəstəˌtɔri]", translation = "вкусовой (относящийся к ощущению вкуса)",
            definition = "Relating to the sense of taste — what the tongue notices in food.",
            definitionNative = "Связанный с тем, что улавливает язык: сладкое, солёное, кислое или горькое.",
            example = "Taste buds send gustatory signals from the tongue to the brain.",
            exampleNative = "Рецепторы посылают gustatory сигналы от языка в мозг.",
            pos = "adjective", semanticGroup = "food_tasting", fillInBlankExclusions = listOf(32009L, 32019L, 32020L),
            fillInBlankDistractors = listOf("visual", "auditory", "optical", "acoustic", "verbal", "muscular", "palatable", "succulent", "musical", "written", "digital", "seismic", "financial", "botanical", "nautical", "lunar", "radio"),
            quizConflicts = listOf(32006L, 32009L, 32015L, 32016L, 32017L)),

        // ── food_haute_cuisine (5) ────────────────────────────────────────

        WordEntity(id = 32011, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "degustation", transliteration = "[ˌdɛɡəˈsteɪʃən]", translation = "дегустационный ужин, дегустационное меню",
            definition = "A long tasting menu of many small courses, picked by the chef.",
            definitionNative = "Долгая трапеза: шеф-повар подаёт один за другим десяток крошечных блюд.",
            example = "The chef's degustation brings diners twelve tiny courses, each with its own wine.",
            exampleNative = "За время degustation от шефа гостям подают двенадцать крошечных блюд, каждое со своим вином.",
            pos = "noun", semanticGroup = "food_haute_cuisine", fillInBlankExclusions = listOf(32012L, 32013L),
            fillInBlankDistractors = listOf("starter", "dessert", "side dish", "soup", "omelette", "pudding", "sandwich", "sauce", "broth", "garnish", "cheeseboard", "snack", "recipe", "apron", "hat", "knife", "stove", "salary"),
            quizConflicts = listOf(32012L, 32015L)),

        WordEntity(id = 32012, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "prix fixe", transliteration = "[ˌpriˈfɪks]", translation = "комплексный обед по фиксированной цене",
            definition = "A restaurant meal of several courses that costs one set amount for everyone.",
            definitionNative = "Набор из нескольких блюд в ресторане, за который платят одну заранее известную сумму.",
            example = "Choose the prix fixe: a starter, main course and dessert for thirty euros.",
            exampleNative = "Выбери prix fixe: закуска, основное блюдо и десерт за тридцать евро.",
            pos = "noun", semanticGroup = "food_haute_cuisine", fillInBlankExclusions = listOf(32011L, 32013L),
            fillInBlankDistractors = listOf("aperitif", "appetiser", "side dish", "cheeseboard", "soup", "salad", "sorbet", "garnish", "sauce", "espresso", "omelette", "bread basket", "milkshake", "smoothie", "cocktail", "wine list", "snack", "tip"),
            quizConflicts = listOf(32011L, 32015L)),

        WordEntity(id = 32013, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "foie gras", transliteration = "[ˌfwɑˈɡrɑ]", translation = "фуа-гра (жирная печень гуся или утки)",
            definition = "A rich French dish of fattened goose or duck liver, soft as butter.",
            definitionNative = "Французский деликатес из откормленной птицы, нежный, как сливочное масло.",
            example = "The menu offers foie gras, a rich French delicacy made from goose liver.",
            exampleNative = "В меню есть foie gras — жирный французский деликатес из гусиной печени.",
            pos = "noun", semanticGroup = "food_haute_cuisine", fillInBlankExclusions = listOf(32011L, 32012L),
            fillInBlankDistractors = listOf("caviar", "ratatouille", "bouillabaisse", "camembert", "crème brûlée", "gazpacho", "risotto", "sushi", "hummus", "guacamole", "tiramisu", "mozzarella", "paella", "marzipan", "coleslaw", "lasagne", "tofu")),

        WordEntity(id = 32014, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "nouvelle", transliteration = "[nuˈvɛl]", translation = "новая (о французской кухне 1970-х)",
            definition = "Describing French cooking with light sauces and tiny, artful portions.",
            definitionNative = "Лёгкая и изящная — о манере готовить с нежными соусами и крошечными порциями.",
            example = "Tiny portions and light sauces are typical of nouvelle cuisine.",
            exampleNative = "Крошечные порции и лёгкие соусы типичны для nouvelle кухни.",
            pos = "adjective", semanticGroup = "food_haute_cuisine", fillInBlankExclusions = listOf(32015L),
            quizConflicts = listOf(32015L),
            fillInBlankDistractors = listOf("rustic", "hearty", "peasant", "medieval", "stodgy", "heavy", "greasy", "filling", "crude", "primitive", "smoky", "fiery", "Bavarian", "Texan", "soggy", "burnt")),

        WordEntity(id = 32015, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gastronomic", transliteration = "[ˌɡæstrəˈnɑmɪk]", translation = "гастрономический (об изысканной кухне)",
            definition = "Of an extra-fine dining tradition built around long luxurious meals.",
            definitionNative = "Такой, как праздничный ужин из лучших блюд и вин у знаменитого шеф-повара.",
            example = "For their anniversary they booked a luxurious gastronomic dinner with seven courses.",
            exampleNative = "На годовщину они заказали роскошный gastronomic ужин из семи блюд.",
            pos = "adjective", semanticGroup = "food_haute_cuisine", fillInBlankExclusions = listOf(32014L),
            fillInBlankDistractors = listOf("greasy", "microwaved", "takeaway", "leftover", "tinned", "instant", "frozen", "reheated", "bland", "tasteless", "stale", "burnt", "packed", "hurried", "meagre", "inedible", "mouldy"),
            quizConflicts = listOf(32010L, 32011L, 32012L, 32014L)),

        // ── food_descriptive (5) ──────────────────────────────────────────

        WordEntity(id = 32016, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ambrosial", transliteration = "[æmˈbroʊziəl]", translation = "божественный на вкус",
            definition = "Tasting so fine it seems made for the gods — pure pleasure on the tongue.",
            definitionNative = "Настолько восхитительный, будто его готовили на Олимпе, а не на земле.",
            example = "The honey cake was ambrosial, and the guests sighed with delight at every bite.",
            exampleNative = "Медовый торт был ambrosial, и гости вздыхали от восторга с каждым кусочком.",
            pos = "adjective", semanticGroup = "food_descriptive", fillInBlankExclusions = listOf(32017L, 32018L, 32019L, 32020L),
            fillInBlankDistractors = listOf("bland", "stale", "burnt", "soggy", "rancid", "tasteless", "inedible", "undercooked", "bitter", "mouldy", "greasy", "rubbery", "disgusting", "gritty", "lumpy", "gustatory", "sour"),
            quizConflicts = listOf(32009L, 32010L, 32017L, 32018L, 32019L, 32020L)),

        WordEntity(id = 32017, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "palatable", transliteration = "[ˈpælətəbəl]", translation = "приятный на вкус",
            definition = "Pleasant enough to eat — not amazing, but the tongue does not protest.",
            definitionNative = "Не шедевр, но ешь охотно и тарелку не отодвигаешь.",
            example = "A spoonful of honey makes the bitter medicine more palatable.",
            exampleNative = "Ложка мёда делает горькое лекарство более palatable.",
            pos = "adjective", semanticGroup = "food_descriptive", fillInBlankExclusions = listOf(32016L, 32018L, 32019L, 32020L),
            fillInBlankDistractors = listOf("sour", "salty", "acidic", "spicy", "rancid", "disgusting", "nauseating", "revolting", "repulsive", "unpleasant", "crunchy", "crispy", "gustatory", "poisonous", "toxic", "stale", "hungry"),
            quizConflicts = listOf(32009L, 32010L, 32016L, 32018L, 32019L)),

        WordEntity(id = 32018, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "succulent", transliteration = "[ˈsəkjələnt]", translation = "сочный (о мясе, фруктах)",
            definition = "Full of tasty juices that burst out at the very first bite.",
            definitionNative = "Брызжущий при каждом укусе — как спелый персик или хороший стейк.",
            example = "The roast lamb was so succulent that juice ran down our chins.",
            exampleNative = "Жареная баранина была такой succulent, что сок тёк у нас по подбородку.",
            pos = "adjective", semanticGroup = "food_descriptive", fillInBlankExclusions = listOf(32009L, 32016L, 32017L, 32019L, 32020L),
            fillInBlankDistractors = listOf("dry", "tough", "overcooked", "stringy", "rubbery", "leathery", "charred", "burnt", "bland", "stale", "cold", "frozen", "salty", "bony", "shrivelled", "crumbly", "chewy", "gristly"),
            quizConflicts = listOf(32016L, 32009L, 32020L, 32017L)),

        WordEntity(id = 32019, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "piquant", transliteration = "[ˈpikənt]", translation = "пикантный (с приятной остротой)",
            definition = "Pleasantly sharp — when a little chilli or vinegar wakes up the dish.",
            definitionNative = "Слегка пощипывающий язык — будто в блюдо добавили чуточку перца или уксуса.",
            example = "A little chilli and vinegar gave the sauce a piquant kick.",
            exampleNative = "Немного чили и уксуса придали соусу piquant нотку.",
            pos = "adjective", semanticGroup = "food_descriptive", fillInBlankExclusions = listOf(32017L, 32018L),
            fillInBlankDistractors = listOf("bland", "sugary", "milky", "creamy", "buttery", "nutty", "chocolatey", "floral", "minty", "fishy", "malty", "tasteless", "mushy", "soggy", "stale", "doughy", "caramel"),
            quizConflicts = listOf(32016L, 32009L, 32017L)),

        WordEntity(id = 32020, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "unctuous", transliteration = "[ˈəŋktʃuəs]", translation = "маслянистый, обволакивающий (на вкус)",
            definition = "Smooth and oily on the tongue — the way melted butter or lard feels.",
            definitionNative = "Гладкий и жирный — мягкой плёнкой ложится на язык, как густая подливка.",
            example = "Slowly cooked pork belly turns soft and unctuous as the fat melts.",
            exampleNative = "При медленном приготовлении свиная грудинка становится мягкой и unctuous: жир тает.",
            pos = "adjective", semanticGroup = "food_descriptive", fillInBlankExclusions = listOf(32009L, 32016L, 32017L, 32018L, 32019L),
            quizConflicts = listOf(32016L, 32009L, 32018L),
            fillInBlankDistractors = listOf("dry", "tough", "rubbery", "leathery", "chalky", "brittle", "powdery", "gritty", "frozen", "raw", "sour", "icy", "fizzy", "stale", "minty", "leafy", "stiff")),

        // ── food_literary_verbs (5) ───────────────────────────────────────

        WordEntity(id = 32021, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "masticate", transliteration = "[ˈmæstəˌkeɪt]", translation = "тщательно жевать",
            definition = "To chew food carefully and thoroughly before it goes down the throat.",
            definitionNative = "Долго работать зубами, пока кусок не превратится в мягкую кашицу.",
            example = "Cows masticate grass for hours, grinding it between their flat back teeth.",
            exampleNative = "Коровы часами masticate траву, перетирая её плоскими задними зубами.",
            pos = "verb", semanticGroup = "food_literary_verbs", fillInBlankExclusions = listOf(32022L, 32023L, 32024L, 32025L),
            fillInBlankDistractors = listOf("swallow", "sip", "lick", "imbibe", "slice", "peel", "boil", "fry", "roast", "grill", "bake", "pour", "sniff", "plant", "mow", "sow", "rake", "water"),
            quizConflicts = listOf(32025L, 32022L)),

        WordEntity(id = 32022, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "savour", transliteration = "[ˈseɪvər]", translation = "смаковать (есть с удовольствием)",
            definition = "To eat or drink slowly, soaking up every bit of pleasure from a flavour.",
            definitionNative = "Растягивать наслаждение от каждого кусочка или глотка.",
            example = "Eat slowly and savour every bite of this wonderful chocolate cake.",
            exampleNative = "Ешь медленно и savour каждый кусочек этого чудесного шоколадного торта.",
            pos = "verb", semanticGroup = "food_literary_verbs", fillInBlankExclusions = listOf(32021L, 32023L, 32024L, 32025L),
            quizConflicts = listOf(32025L, 32021L, 32023L),
            fillInBlankDistractors = listOf("spit", "waste", "refuse", "reject", "skip", "imbibe", "regale", "spill", "burn", "ignore", "hate", "dread", "hide", "forget", "detest", "loathe")),

        WordEntity(id = 32023, setId = 320, languagePair = "en-ru", rarity = "EPIC",
            original = "imbibe", transliteration = "[ɪmˈbaɪb]", translation = "пить спиртное, выпивать (книжн.)",
            definition = "To drink something — usually wine or another grown-up beverage.",
            definitionNative = "Налить себе вина или чего покрепче и осушить бокал.",
            example = "I'm driving tonight, so I won't imbibe any wine at the party.",
            exampleNative = "Сегодня я за рулём, поэтому не буду imbibe вино на вечеринке.",
            pos = "verb", semanticGroup = "food_literary_verbs", fillInBlankExclusions = listOf(32021L, 32022L, 32024L, 32025L),
            fillInBlankDistractors = listOf("chew", "masticate", "regale", "bake", "fry", "slice", "peel", "grill", "roast", "knead", "chop", "grate", "carve", "mash", "wear", "sew", "plant", "hum"),
            quizConflicts = listOf(32025L, 32022L)),

        WordEntity(id = 32024, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "regale", transliteration = "[rɪˈɡeɪl]", translation = "потчевать, угощать (на широкую ногу)",
            definition = "To feed guests lavishly — heaps of fine food and drink at the table.",
            definitionNative = "Кормить гостей с размахом — горы изысканной еды и питья на столе.",
            example = "Grandmother loves to regale her guests with endless pies and homemade jam.",
            exampleNative = "Бабушка любит regale своих гостей бесконечными пирогами и домашним вареньем.",
            pos = "verb", semanticGroup = "food_literary_verbs", fillInBlankExclusions = listOf(32021L, 32022L, 32023L, 32025L),
            fillInBlankDistractors = listOf("savour", "imbibe", "masticate", "marinate", "season", "grill", "peel", "knead", "frighten", "punish", "threaten", "insult", "wash", "polish", "bandage", "arrest", "measure"),
            quizConflicts = listOf(32025L)),

        WordEntity(id = 32025, setId = 320, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sup", transliteration = "[səp]", translation = "ужинать (книжн.); прихлёбывать",
            definition = "To take small spoonfuls of broth or to share an old-style evening meal.",
            definitionNative = "По-старинному: есть вечером за общим столом — или понемногу втягивать горячий бульон.",
            example = "At dusk the monks sat down to sup on bread and cheese.",
            exampleNative = "В сумерках монахи сели sup хлебом и сыром.",
            pos = "verb", semanticGroup = "food_literary_verbs", fillInBlankExclusions = listOf(32021L, 32022L, 32023L, 32024L),
            fillInBlankDistractors = listOf("sleep", "kneel", "lean", "write", "paint", "sketch", "sing", "knit", "gamble", "dance", "climb", "skate", "swim", "slide", "step", "jump", "ride"),
            quizConflicts = listOf(32024L, 32021L, 32022L, 32023L)),
    )
}
