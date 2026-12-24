package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Еда и кулинария (level 4, профессиональный).
 *
 * Set 319: «Еда и кулинария: профессиональный» — кухонная терминология
 * шеф-поваров: техники, разделка, инструменты, концепты вкуса и подача.
 *
 * Распределение редкости: 10 RARE + 15 EPIC — два смежных уровня шкалы.
 *   RARE  (10): sear, infuse, fillet, mince, cleaver, sieve, skillet,
 *               drizzle, sprinkle, skim
 *   EPIC  (15): clarify, temper, parboil, dredge, debone, spatchcock,
 *               mandoline, ramekin, aspic, doneness, consommé, roux,
 *               velouté, dollop, decant
 *
 * Дополняет уже существующие сеты темы «Еда и кулинария»:
 *   - Set 207 (WordDataEnglishExpanded.kt) — L3 готовка/кухня (RARE).
 *   - Set 230 (WordDataEnglishExpanded.kt) — L2 специи и приправы (COMMON/UNCOMMON).
 *   - Set 231 (WordDataEnglishExpanded.kt) — L4 шеф-лексика (RARE/EPIC).
 *   - Set 262 (WordDataEnglishBatch7.kt)   — L1-L2 фрукты (COMMON/UNCOMMON).
 *
 * Слова setId=319 не пересекаются ни с одним из этих наборов (проверено grep
 * по полю original; однокоренные внутри темы тоже отсеяны).
 *
 * SemanticGroups (5 × 5):
 *   food_techniques  — sear, infuse, clarify, temper, parboil
 *   food_cuts        — fillet, mince, dredge, debone, spatchcock
 *   food_tools       — cleaver, sieve, skillet, mandoline, ramekin
 *   food_concepts    — aspic, doneness, consommé, roux, velouté
 *   food_finishing   — drizzle, sprinkle, skim, dollop, decant
 *
 * Word IDs: 31901..31925 (setId × 100 + position).
 */
object WordDataEnglishFoodL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 319, name = "Еда и кулинария",
            description = "Профессиональная кулинарная терминология: техники, инструменты, кухонный жаргон",
            languagePair = "en-ru",
            orderIndex = 139,
            topic = "Еда и кулинария", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ── food_techniques (5) ───────────────────────────────────────────

        WordEntity(id = 31901, setId = 319, languagePair = "en-ru", rarity = "RARE",
            original = "sear", transliteration = "[sɪr]", translation = "обжаривать на сильном огне (для корочки)",
            definition = "To brown the surface of meat quickly over very high heat to give it a crust.",
            definitionNative = "Быстро подрумянить мясо снаружи на раскалённой сковороде.",
            example = "Get the pan smoking hot and sear the steak for a minute on each side.",
            exampleNative = "Раскали сковороду до дыма и sear стейк по минуте с каждой стороны.",
            pos = "verb", semanticGroup = "food_techniques", fillInBlankExclusions = listOf(31902L, 31903L, 31904L, 31905L),
            fillInBlankDistractors = listOf("boil", "poach", "simmer", "parboil", "stew", "mince", "whisk", "knead", "infuse", "grate", "peel", "freeze", "chill", "blend", "defrost", "drizzle", "sieve", "skim"),
            quizConflicts = listOf(31905L, 31913L, 31917L)),

        WordEntity(id = 31902, setId = 319, languagePair = "en-ru", rarity = "RARE",
            original = "infuse", transliteration = "[ɪnˈfjuz]", translation = "настаивать (для аромата)",
            definition = "To leave herbs, tea or spices in liquid so that their taste passes into it.",
            definitionNative = "Подержать травы, чай или специи в жидкости, чтобы она впитала их вкус.",
            example = "Leave the mint to infuse in hot water for ten minutes.",
            exampleNative = "Оставь мяту infuse в горячей воде на десять минут.",
            pos = "verb", semanticGroup = "food_techniques", fillInBlankExclusions = listOf(31901L, 31903L, 31904L, 31905L),
            fillInBlankDistractors = listOf("fry", "roast", "bake", "grill", "sear", "brown", "toast", "caramelise", "thicken", "freeze", "chill", "rise", "ripen", "crumble", "harden", "evaporate", "burn", "rust"),
            quizConflicts = listOf(31905L)),

        WordEntity(id = 31903, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "clarify", transliteration = "[ˈklɛrəˌfaɪ]", translation = "осветлить (бульон/масло)",
            definition = "To make broth or butter transparent by removing all the small particles.",
            definitionNative = "Сделать жидкость прозрачной — снять и процедить все мелкие частицы.",
            example = "To clarify the cloudy broth, the chef added egg whites and strained it through muslin.",
            exampleNative = "Чтобы clarify мутный бульон, шеф добавил яичные белки и процедил его через марлю.",
            pos = "verb", semanticGroup = "food_techniques", fillInBlankExclusions = listOf(31901L, 31902L, 31904L, 31905L),
            fillInBlankDistractors = listOf("sweeten", "freeze", "chill", "burn", "dilute", "sear", "grill", "roast", "toast", "mince", "knead", "grate", "slice", "peel", "carve", "chop", "parboil", "fry"),
            quizConflicts = listOf(31923L, 31925L, 31918L)),

        WordEntity(id = 31904, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "temper", transliteration = "[ˈtɛmpər]", translation = "темперировать (стабилизировать структуру)",
            definition = "To heat and cool chocolate carefully so it sets shiny and crisp.",
            definitionNative = "Аккуратно нагреть и охладить шоколад, чтобы он застыл блестящим и хрустящим.",
            example = "If you temper chocolate properly, it sets with a glossy shine and a clean snap.",
            exampleNative = "Если правильно temper шоколад, он застынет с глянцевым блеском и будет чётко ломаться.",
            pos = "verb", semanticGroup = "food_techniques", fillInBlankExclusions = listOf(31901L, 31902L, 31903L, 31905L),
            fillInBlankDistractors = listOf("grate", "chop", "fry", "boil", "burn", "whip", "slice", "grill", "roast", "mince", "sieve", "knead", "parboil", "skim", "toast", "dissolve", "crumble", "sprinkle", "peel")),

        WordEntity(id = 31905, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "parboil", transliteration = "[ˈpɑrˌbɔɪl]", translation = "отварить до полуготовности",
            definition = "To cook food partly in bubbling water before finishing it another way.",
            definitionNative = "Подержать продукт в кипятке совсем недолго, чтобы потом запечь или пожарить.",
            example = "First parboil the potatoes for five minutes, then drain them and roast until crisp.",
            exampleNative = "Сначала parboil картофель пять минут, затем слей воду и запеки его до хруста.",
            pos = "verb", semanticGroup = "food_techniques", fillInBlankExclusions = listOf(31901L, 31902L, 31903L, 31904L),
            fillInBlankDistractors = listOf("grill", "bake", "toast", "sear", "barbecue", "caramelise", "mash", "purée", "grate", "mince", "whip", "freeze", "skim", "dredge", "fillet", "carve", "knead"),
            quizConflicts = listOf(31901L, 31902L)),

        // ── food_cuts (5) ─────────────────────────────────────────────────

        WordEntity(id = 31906, setId = 319, languagePair = "en-ru", rarity = "RARE",
            original = "fillet", transliteration = "[ˈfɪlɪt]", translation = "разделать на филе",
            definition = "To cut the soft flesh away from the bones of fish or meat.",
            definitionNative = "Срезать мягкую мякоть с костей рыбы или мяса.",
            example = "Use a thin, sharp knife to fillet the trout and lift the flesh off the bones.",
            exampleNative = "Возьми тонкий острый нож, чтобы fillet форель и снять мякоть с костей.",
            pos = "verb", semanticGroup = "food_cuts", fillInBlankExclusions = listOf(31907L, 31908L, 31909L, 31910L),
            fillInBlankDistractors = listOf("fry", "poach", "steam", "boil", "marinate", "sear", "smoke", "grill", "bake", "dredge", "freeze", "defrost", "roast", "simmer", "drizzle", "sprinkle", "whisk", "toast", "weigh"),
            quizConflicts = listOf(31907L, 31909L, 31910L)),

        WordEntity(id = 31907, setId = 319, languagePair = "en-ru", rarity = "RARE",
            original = "mince", transliteration = "[mɪns]", translation = "очень мелко рубить ножом",
            definition = "To chop food into tiny pieces, smaller than a regular dice.",
            definitionNative = "Порезать продукт на крошечные кусочки — гораздо меньше обычных кубиков.",
            example = "With a sharp knife, mince the garlic until the pieces are tiny.",
            exampleNative = "Острым ножом mince чеснок, пока кусочки не станут крошечными.",
            pos = "verb", semanticGroup = "food_cuts", fillInBlankExclusions = listOf(31906L, 31908L, 31909L, 31910L),
            fillInBlankDistractors = listOf("fry", "roast", "boil", "toast", "marinate", "soak", "sear", "simmer", "steam", "pickle", "grill", "bake", "freeze", "whisk", "knead", "drizzle", "skim", "infuse", "sieve"),
            quizConflicts = listOf(31914L, 31906L, 31911L)),

        WordEntity(id = 31908, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "dredge", transliteration = "[drɛʤ]", translation = "обвалять в муке (для жарки)",
            definition = "To coat food lightly with flour or breadcrumbs before frying it.",
            definitionNative = "Слегка покрыть кусочки мяса или рыбы сухой панировкой, прежде чем класть в масло.",
            example = "Before frying, dredge the fish in flour and shake off any extra.",
            exampleNative = "Перед жаркой dredge рыбу в муке и стряхни лишнее.",
            pos = "verb", semanticGroup = "food_cuts", fillInBlankExclusions = listOf(31906L, 31907L, 31909L, 31910L),
            fillInBlankDistractors = listOf("boil", "simmer", "poach", "steam", "grill", "roast", "sear", "fillet", "debone", "slice", "mince", "carve", "freeze", "whisk", "grate", "skim", "drizzle", "infuse", "melt", "knead"),
            quizConflicts = listOf(31922L)),

        WordEntity(id = 31909, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "debone", transliteration = "[diˈboʊn]", translation = "удалить кости из мяса/рыбы",
            definition = "To remove the hard inner parts from meat or fish before cooking.",
            definitionNative = "Вынуть из тушки или окорочка всё твёрдое, чтобы осталась одна мякоть.",
            example = "Use tweezers to debone the salmon so that nobody chokes at dinner.",
            exampleNative = "Возьми пинцет и debone лосося, чтобы за ужином никто не подавился.",
            pos = "verb", semanticGroup = "food_cuts", fillInBlankExclusions = listOf(31906L, 31907L, 31908L, 31910L),
            fillInBlankDistractors = listOf("fry", "boil", "marinate", "smoke", "roast", "steam", "poach", "season", "sear", "dredge", "mince", "stuff", "salt", "bake", "grill", "freeze", "defrost", "weigh"),
            quizConflicts = listOf(31906L, 31910L)),

        WordEntity(id = 31910, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "spatchcock", transliteration = "[ˈspæʧˌkɑk]", translation = "распластать птицу для жарки",
            definition = "To split a whole bird along the back and flatten it for fast roasting.",
            definitionNative = "Разрезать курицу или индейку вдоль спины и сплющить для быстрого запекания.",
            example = "To spatchcock a chicken, cut out its backbone and press the bird flat.",
            exampleNative = "Чтобы spatchcock курицу, вырежи ей хребет и расплющи тушку.",
            pos = "verb", semanticGroup = "food_cuts", fillInBlankExclusions = listOf(31905L, 31906L, 31907L, 31908L, 31909L),
            quizConflicts = listOf(31906L, 31909L),
            fillInBlankDistractors = listOf("stuff", "marinate", "baste", "season", "truss", "pluck", "defrost", "chill", "feed", "weigh", "catch", "hatch", "breed", "chase", "scare")),

        // ── food_tools (5) ────────────────────────────────────────────────

        WordEntity(id = 31911, setId = 319, languagePair = "en-ru", rarity = "RARE",
            original = "cleaver", transliteration = "[ˈklivər]", translation = "тяжёлый нож-секач",
            definition = "A heavy knife with a broad rectangular blade, used to chop through bones and tough meat.",
            definitionNative = "Широкое прямоугольное лезвие с ручкой, которым мясник рубит кости.",
            example = "The butcher chopped through the thick bone with one blow of his cleaver.",
            exampleNative = "Мясник разрубил толстую кость одним ударом своего cleaver.",
            pos = "noun", semanticGroup = "food_tools", fillInBlankExclusions = listOf(31912L, 31913L, 31914L, 31915L),
            fillInBlankDistractors = listOf("sieve", "skillet", "ladle", "whisk", "peeler", "grater", "rolling pin", "spatula", "mandoline", "colander", "saucepan", "fork", "teaspoon", "corkscrew", "tin opener", "butter knife", "chopping board", "ramekin", "apron"),
            quizConflicts = listOf(31914L, 31907L)),

        WordEntity(id = 31912, setId = 319, languagePair = "en-ru", rarity = "RARE",
            original = "sieve", transliteration = "[sɪv]", translation = "сито для процеживания",
            definition = "A bowl with a mesh bottom that lets liquid pass but holds solids.",
            definitionNative = "Чаша с сетчатым дном — пропускает жидкость, задерживает твёрдое.",
            example = "Pour the soup through a fine sieve to catch the seeds and lumps.",
            exampleNative = "Процеди суп через мелкое sieve, чтобы задержать семена и комки.",
            pos = "noun", semanticGroup = "food_tools", fillInBlankExclusions = listOf(31911L, 31913L, 31914L, 31915L),
            fillInBlankDistractors = listOf("skillet", "cleaver", "ladle", "whisk", "ramekin", "saucepan", "rolling pin", "spatula", "peeler", "jug", "mixing bowl", "baking tray", "chopping board", "lid", "kettle", "teapot", "corkscrew", "tin opener", "oven glove")),

        WordEntity(id = 31913, setId = 319, languagePair = "en-ru", rarity = "RARE",
            original = "skillet", transliteration = "[ˈskɪlɪt]", translation = "чугунная сковорода с ручкой",
            definition = "A heavy iron pan with sloped sides used for frying over high heat.",
            definitionNative = "Тяжёлая посуда со скошенными бортиками, на которой жарят на сильном огне.",
            example = "She fried two eggs and some bacon in a cast-iron skillet.",
            exampleNative = "Она поджарила два яйца и немного бекона на чугунной skillet.",
            pos = "noun", semanticGroup = "food_tools", fillInBlankExclusions = listOf(31911L, 31912L, 31914L, 31915L),
            fillInBlankDistractors = listOf("kettle", "sieve", "ramekin", "teapot", "colander", "grater", "cleaver", "rolling pin", "whisk", "ladle", "peeler", "mandoline", "corkscrew", "jug", "coffee pot", "chopping board", "radiator", "bucket"),
            quizConflicts = listOf(31915L, 31901L)),

        WordEntity(id = 31914, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "mandoline", transliteration = "[ˌmændəˈlɪn]", translation = "ручной слайсер для тонкой нарезки",
            definition = "A flat tool with a sharp blade for slicing vegetables very thinly.",
            definitionNative = "Плоская кухонная доска с лезвием: водишь по ней овощом — выходят прозрачные ломтики.",
            example = "Mind your fingers: the mandoline slices potatoes thin enough for crisps.",
            exampleNative = "Береги пальцы: mandoline режет картофель достаточно тонко для чипсов.",
            pos = "noun", semanticGroup = "food_tools", fillInBlankExclusions = listOf(31911L, 31912L, 31913L, 31915L),
            fillInBlankDistractors = listOf("rolling pin", "ladle", "colander", "whisk", "skillet", "ramekin", "sieve", "spatula", "saucepan", "pepper mill", "measuring jug", "baking tray", "corkscrew", "kettle", "teapot", "tin opener", "oven glove", "toaster"),
            quizConflicts = listOf(31907L, 31911L)),

        WordEntity(id = 31915, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "ramekin", transliteration = "[ˈræmɪkɪn]", translation = "рамекин (порционная керамическая формочка)",
            definition = "A small round ceramic dish used for baking individual servings.",
            definitionNative = "Маленькая круглая посудинка, в которой запекают десерт на одного человека.",
            example = "Each guest got a chocolate soufflé baked in a little white ramekin.",
            exampleNative = "Каждый гость получил шоколадное суфле, запечённое в маленьком белом ramekin.",
            pos = "noun", semanticGroup = "food_tools", fillInBlankExclusions = listOf(31911L, 31912L, 31913L, 31914L),
            fillInBlankDistractors = listOf("sieve", "colander", "cleaver", "ladle", "teapot", "whisk", "grater", "kettle", "decanter", "spatula", "rolling pin", "peeler", "corkscrew", "wine glass", "napkin", "candlestick", "vase", "bucket", "lunch box"),
            quizConflicts = listOf(31913L)),

        // ── food_concepts (5) ─────────────────────────────────────────────

        WordEntity(id = 31916, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "aspic", transliteration = "[ˈæspɪk]", translation = "заливное (желе из бульона)",
            definition = "A clear savoury jelly made from bone broth that sets around cold meats.",
            definitionNative = "Прозрачная дрожащая масса, в которой подают холодное мясо или рыбу.",
            example = "Slices of cold tongue trembled in clear aspic on the festive table.",
            exampleNative = "Ломтики холодного языка дрожали в прозрачном aspic на праздничном столе.",
            pos = "noun", semanticGroup = "food_concepts", fillInBlankExclusions = listOf(31917L, 31918L, 31919L),
            fillInBlankDistractors = listOf("custard", "mayonnaise", "mustard", "velouté", "batter", "pastry", "sour cream", "ketchup", "pesto", "hummus", "butter", "dough", "cheese", "flour", "icing", "yoghurt", "rice", "porridge"),
            quizConflicts = listOf(31918L)),

        WordEntity(id = 31917, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "doneness", transliteration = "[ˈdənnəs]", translation = "степень прожарки/готовности",
            definition = "The degree to which food is cooked, from rare and pink to fully cooked through.",
            definitionNative = "Состояние куска мяса внутри — от розового центра до ровного серого цвета.",
            example = "Cut into the middle of the steak to check its doneness: pink means rare.",
            exampleNative = "Надрежь стейк посередине, чтобы проверить его doneness: розовый — значит с кровью.",
            pos = "noun", semanticGroup = "food_concepts", fillInBlankExclusions = listOf(31916L, 31918L, 31919L),
            fillInBlankDistractors = listOf("saltiness", "spiciness", "sweetness", "sourness", "bitterness", "crunchiness", "weight", "price", "size", "shape", "width", "origin", "recipe", "packaging", "sell-by date", "popularity", "sharpness"),
            quizConflicts = listOf(31901L)),

        WordEntity(id = 31918, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "consommé", transliteration = "[ˌkɑnsəˈmeɪ]", translation = "консоме (осветлённый прозрачный бульон)",
            definition = "A clear soup made by simmering meat with egg whites that catch the cloudy bits.",
            definitionNative = "Лёгкий суп, чистый как стекло: всю муть из него вытянули яичные белки.",
            example = "The consommé was so clear that you could see the bottom of the bowl.",
            exampleNative = "В миске было видно дно — таким прозрачным был consommé.",
            pos = "noun", semanticGroup = "food_concepts", fillInBlankExclusions = listOf(31916L, 31917L, 31919L),
            fillInBlankDistractors = listOf("velouté", "gravy", "porridge", "custard", "stew", "chowder", "goulash", "purée", "curry", "risotto", "roux", "mayonnaise", "mustard", "batter", "pesto", "mashed potato", "hummus", "ketchup", "yoghurt"),
            quizConflicts = listOf(31916L, 31903L)),

        WordEntity(id = 31919, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "roux", transliteration = "[ru]", translation = "ру (мука с маслом — основа соусов)",
            definition = "Flour cooked in fat that forms the base for many thick sauces.",
            definitionNative = "Обжаренная на сковороде светлая или тёмная смесь, которой загущают подливки и супы.",
            example = "Cook the butter and flour into a smooth roux before you slowly add the milk.",
            exampleNative = "Прогрей масло с мукой до гладкого roux, прежде чем медленно вливать молоко.",
            pos = "noun", semanticGroup = "food_concepts", fillInBlankExclusions = listOf(31916L, 31917L, 31918L),
            fillInBlankDistractors = listOf("broth", "consommé", "stew", "marinade", "salsa", "dressing", "syrup", "jelly", "aspic", "meringue", "mousse", "omelette", "pancake", "soufflé", "biscuit", "salad", "sorbet", "jam")),

        WordEntity(id = 31920, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "ganache", transliteration = "[ɡəˈnæʃ]", translation = "ганаш (шоколадный крем)",
            definition = "A smooth mixture of melted chocolate and warm cream, used to fill or cover cakes.",
            definitionNative = "Густая смесь какао-массы и горячих сливок: ею покрывают торты и начиняют конфеты.",
            example = "Pour hot cream over chopped dark chocolate and stir until you have a glossy ganache.",
            exampleNative = "Залей горячими сливками рубленый тёмный шоколад и мешай, пока не получится блестящий ganache.",
            pos = "noun", semanticGroup = "food_concepts",
            fillInBlankDistractors = listOf("broth", "vinaigrette", "mayonnaise", "marinade", "pesto", "salsa", "meringue", "salad", "jam", "stew", "gravy", "consommé", "roux", "curry", "dough", "pancake", "sorbet", "teapot")),

        // ── food_finishing (5) ────────────────────────────────────────────

        WordEntity(id = 31921, setId = 319, languagePair = "en-ru", rarity = "RARE",
            original = "drizzle", transliteration = "[ˈdrɪzəl]", translation = "тонкой струйкой полить сверху",
            definition = "To pour a liquid in a thin slow stream over a finished dish.",
            definitionNative = "Медленно украсить готовое блюдо ниточкой масла, мёда или соуса.",
            example = "Just before serving, drizzle a thin stream of honey over the warm pancakes.",
            exampleNative = "Перед самой подачей drizzle тонкую струйку мёда на тёплые блинчики.",
            pos = "verb", semanticGroup = "food_finishing", fillInBlankExclusions = listOf(31922L, 31923L, 31925L),
            fillInBlankDistractors = listOf("grate", "slice", "chop", "mince", "crumble", "skim", "sear", "knead", "roast", "peel", "bake", "fry", "freeze", "sieve", "boil", "whip", "dredge", "carve", "fillet", "toast"),
            quizConflicts = listOf(31922L, 31925L)),

        WordEntity(id = 31922, setId = 319, languagePair = "en-ru", rarity = "RARE",
            original = "sprinkle", transliteration = "[ˈsprɪŋkəl]", translation = "посыпать сверху небольшим количеством",
            definition = "To scatter a small amount of something lightly over a dish.",
            definitionNative = "Лёгким движением разбросать по блюду щепотку соли, сахара или зелени.",
            example = "For extra crunch, sprinkle a handful of chopped nuts over the yoghurt.",
            exampleNative = "Для пущего хруста sprinkle горсть рубленых орехов на йогурт.",
            pos = "verb", semanticGroup = "food_finishing", fillInBlankExclusions = listOf(31921L, 31923L, 31925L),
            quizConflicts = listOf(31921L, 31908L),
            fillInBlankDistractors = listOf("drizzle", "skim", "infuse", "boil", "whisk", "knead", "sear", "melt", "decant", "fillet", "simmer", "carve", "poach", "parboil", "freeze", "debone", "squeeze", "brew", "steam")),

        WordEntity(id = 31923, setId = 319, languagePair = "en-ru", rarity = "RARE",
            original = "skim", transliteration = "[skɪm]", translation = "снимать пену/жир с поверхности",
            definition = "To lift foam or fat off the top of a hot liquid with a spoon.",
            definitionNative = "Аккуратно убирать ложкой то, что всплыло на кипящем бульоне.",
            example = "Use a spoon to skim the grey foam off the boiling broth.",
            exampleNative = "Ложкой skim серую пену с кипящего бульона.",
            pos = "verb", semanticGroup = "food_finishing", fillInBlankExclusions = listOf(31921L, 31922L, 31925L),
            fillInBlankDistractors = listOf("drizzle", "sprinkle", "fry", "chop", "knead", "sear", "bake", "grate", "mince", "roast", "infuse", "toast", "grill", "slice", "fillet", "pickle", "season", "dredge", "freeze"),
            quizConflicts = listOf(31925L, 31903L)),

        WordEntity(id = 31924, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "dollop", transliteration = "[ˈdɑləp]", translation = "ложка с горкой (чего-то мягкого)",
            definition = "A soft round spoonful of something thick like cream or yoghurt.",
            definitionNative = "Щедрый густой комочек сметаны, йогурта или крема поверх блюда.",
            example = "She dropped a generous dollop of whipped cream onto her slice of pie.",
            exampleNative = "Она положила щедрый dollop взбитых сливок на свой кусок пирога.",
            pos = "noun", semanticGroup = "food_finishing",
            fillInBlankDistractors = listOf("pinch", "sheet", "loaf", "sprig", "clove", "rasher", "bunch", "cube", "bar", "grain", "stick", "crumb", "stalk", "fillet", "strip", "pod", "kernel", "branch")),

        WordEntity(id = 31925, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "decant", transliteration = "[dɪˈkænt]", translation = "осторожно перелить жидкость",
            definition = "To pour a liquid slowly from one container to another, leaving the sediment behind.",
            definitionNative = "Неспешно наполнить графин вином из бутылки так, чтобы весь осадок остался в ней.",
            example = "Slowly decant the old wine into a glass jug, leaving the sediment in the bottle.",
            exampleNative = "Медленно decant старое вино в стеклянный кувшин, оставив осадок в бутылке.",
            pos = "verb", semanticGroup = "food_finishing", fillInBlankExclusions = listOf(31903L, 31921L, 31922L, 31923L),
            fillInBlankDistractors = listOf("freeze", "boil", "brew", "ferment", "chill", "dilute", "heat", "sweeten", "thicken", "simmer", "infuse", "skim", "sprinkle", "shake", "sip", "taste", "uncork", "sear"),
            quizConflicts = listOf(31921L, 31923L, 31903L)),
    )
}
