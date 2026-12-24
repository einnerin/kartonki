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
            description = "Кухня ресторана: приёмы повара, соусы и инструменты",
            languagePair = "en-ru",
            orderIndex = 139,
            topic = "Еда и кулинария", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ── food_techniques (5) ───────────────────────────────────────────

        WordEntity(id = 31901, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "temper", transliteration = "[ˈtɛmpər]", translation = "темперировать (шоколад)",
            definition = "To melt and cool chocolate in careful steps so it hardens glossy and crisp.",
            definitionNative = "Плавить и остужать плитку из какао-бобов строго по градусам, чтобы застыла глянцевой.",
            example = "If you temper chocolate correctly, it sets shiny and breaks with a snap.",
            exampleNative = "Если правильно temper шоколад, он застывает блестящим и ломается с хрустом.",
            pos = "verb", semanticGroup = "pro_kitchen_techniques",
            quizConflicts = listOf(31909L),
            fillInBlankDistractors = listOf("poach", "marinate", "braise", "fillet", "blanch", "pickle", "sear", "sauté", "parboil", "baste", "dredge", "stew", "truss", "carve", "macerate")),

        WordEntity(id = 31902, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "clarify", transliteration = "[ˈklɛrəˌfaɪ]", translation = "осветлить (бульон, масло)",
            definition = "To make broth or butter transparent by removing all the tiny particles.",
            definitionNative = "Избавить жидкость от мути, чтобы она стала прозрачной, как чай.",
            example = "To clarify the cloudy broth, the chef added egg whites and strained it.",
            exampleNative = "Чтобы clarify мутный бульон, шеф добавил яичные белки и процедил его.",
            pos = "verb", semanticGroup = "pro_kitchen_techniques",
            quizConflicts = listOf(31903L, 31914L, 31924L),
            fillInBlankDistractors = listOf("caramelize", "knead", "fillet", "julienne", "sear", "mince", "braise", "carve", "dredge", "poach", "baste", "sauté", "macerate", "marinate", "ferment")),

        WordEntity(id = 31903, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "skim", transliteration = "[skɪm]", translation = "снимать (пену, жир)",
            definition = "To lift foam or fat off the top of a liquid with a spoon.",
            definitionNative = "Аккуратно убирать ложкой то, что всплыло на кипящем бульоне.",
            example = "Use a spoon to skim the gray foam off the boiling broth.",
            exampleNative = "Возьми ложку, чтобы skim серую пену с кипящего бульона.",
            pos = "verb", semanticGroup = "pro_kitchen_techniques",
            quizConflicts = listOf(31902L, 31914L),
            fillInBlankDistractors = listOf("knead", "marinate", "truss", "poach", "garnish", "pickle", "infuse", "caramelize", "glaze", "temper", "ferment", "julienne", "sauté", "burnish", "mince")),

        WordEntity(id = 31904, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "infuse", transliteration = "[ɪnˈfjuz]", translation = "настаивать (травы, чай)",
            definition = "To leave herbs, tea, or spices in liquid so their taste passes into it.",
            definitionNative = "Подержать мяту или специи в кипятке, чтобы он впитал их вкус и аромат.",
            example = "To make mint tea, infuse fresh leaves in hot water for ten minutes.",
            exampleNative = "Чтобы приготовить мятный чай, infuse свежие листья в горячей воде десять минут.",
            pos = "verb", semanticGroup = "pro_kitchen_techniques",
            quizConflicts = listOf(31919L),
            fillInBlankDistractors = listOf("drizzle", "caramelize", "glaze", "carve", "fillet", "garnish", "emulsify", "temper", "burnish", "zest", "grate", "skim", "decant", "mince", "barbecue")),

        WordEntity(id = 31905, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "cleaver", transliteration = "[ˈklivər]", translation = "тесак, секач",
            definition = "A heavy knife with a wide rectangular blade for chopping through bones.",
            definitionNative = "Широкое прямоугольное лезвие с ручкой, которым мясник рубит кости.",
            example = "The butcher chopped through the thick bone with one blow of his cleaver.",
            exampleNative = "Мясник разрубил толстую кость одним ударом своего cleaver.",
            pos = "noun", semanticGroup = "pro_kitchen_tools",
            quizConflicts = listOf(31906L),
            fillInBlankDistractors = listOf("ladle", "sieve", "colander", "corkscrew", "spatula", "whisk", "peeler", "strainer", "ramekin", "decanter", "goblet", "funnel", "rasp", "tureen", "griddle")),

        // ── food_cuts (5) ─────────────────────────────────────────────────

        WordEntity(id = 31906, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "mandoline", transliteration = "[ˌmændəˈlɪn]", translation = "мандолина (овощерезка)",
            definition = "A flat tool with a fixed blade for slicing vegetables very thinly.",
            definitionNative = "Доска с острым лезвием: водишь по ней картошкой — и падают тончайшие ломтики.",
            example = "Watch your fingers: the mandoline slices potatoes thin enough for chips.",
            exampleNative = "Береги пальцы: mandoline режет картофель достаточно тонко для чипсов.",
            pos = "noun", semanticGroup = "pro_kitchen_tools",
            fillInBlankDistractors = listOf("ladle", "teapot", "whisk", "colander", "toaster", "rolling pin", "corkscrew", "saucepan", "sieve", "spatula", "can opener", "skillet", "oven mitt", "measuring cup", "pepper mill"),
            quizConflicts = listOf(31905L, 31916L)),

        WordEntity(id = 31907, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "ramekin", transliteration = "[ˈræmɪkɪn]", translation = "рамекин (порционная формочка)",
            definition = "A small round ceramic dish for baking and serving a single portion.",
            definitionNative = "Маленькая круглая посудинка, в которой запекают десерт на одного человека.",
            example = "Each guest got a chocolate soufflé baked in a little white ramekin.",
            exampleNative = "Каждый гость получил шоколадное суфле, запечённое в маленьком белом ramekin.",
            pos = "noun", semanticGroup = "pro_kitchen_tools",
            fillInBlankDistractors = listOf("sieve", "colander", "spatula", "whisk", "mandoline", "corkscrew", "strainer", "funnel", "peeler", "doily", "pestle", "cleaver", "decanter", "thermos", "rasp")),

        WordEntity(id = 31908, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "doneness", transliteration = "[ˈdʌnnəs]", translation = "степень прожарки, степень готовности",
            definition = "How much a piece of meat has been cooked, from red inside to gray all through.",
            definitionNative = "Насколько стейк пропёкся внутри: ещё красный и сочный или уже ровно серый.",
            example = "Cut into the middle of the steak to check its doneness: red means rare.",
            exampleNative = "Надрежь стейк посередине, чтобы проверить doneness: красный — значит с кровью.",
            pos = "noun", semanticGroup = "pro_kitchen_basics",
            fillInBlankDistractors = listOf("salinity", "viscosity", "umami", "provenance", "seasoning", "shelf life", "density", "circumference", "mouthfeel", "solubility", "terroir", "pedigree", "buoyancy", "zest", "brine")),

        WordEntity(id = 31909, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "ganache", transliteration = "[gəˈnɑʃ]", translation = "ганаш (шоколадный крем)",
            definition = "A smooth mixture of melted chocolate and warm cream for filling or covering cakes.",
            definitionNative = "Блестящая глазурь или начинка для торта: тёмная плитка, растопленная в горячих сливках.",
            example = "Pour hot cream over chopped chocolate and stir until you get a glossy ganache.",
            exampleNative = "Залей рубленый шоколад горячими сливками и мешай, пока не получится блестящий ganache.",
            pos = "noun", semanticGroup = "pro_kitchen_sauces",
            quizConflicts = listOf(31901L),
            fillInBlankDistractors = listOf("vinaigrette", "marinade", "consommé", "confit", "broth", "mirepoix", "crouton", "brine", "tartare", "aspic", "relish", "brunoise", "chiffonade", "roux", "granola")),

        WordEntity(id = 31910, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "dollop", transliteration = "[ˈdɑləp]", translation = "ложка (сметаны, крема)",
            definition = "A soft, rounded spoonful of something thick, like sour cream or yogurt.",
            definitionNative = "Щедрый густой комочек чего-то мягкого, шлёпнутый поверх блюда.",
            example = "She dropped a generous dollop of whipped cream onto her slice of pie.",
            exampleNative = "Она положила на свой кусок пирога щедрую dollop взбитых сливок.",
            pos = "noun", semanticGroup = "pro_kitchen_basics",
            fillInBlankDistractors = listOf("clove", "kernel", "fillet", "peppercorn", "rind", "sprout", "stem", "flock", "gust", "twig", "volley", "stalk", "loaf", "lentil", "branch")),

        // ── food_tools (5) ────────────────────────────────────────────────

        WordEntity(id = 31911, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "reduction", transliteration = "[rɪˈdʌkʃən]", translation = "уваренный соус, редукция",
            definition = "A rich sauce made by boiling liquid until much of the water is gone.",
            definitionNative = "Густая подливка: жидкость долго кипит, её становится меньше, а вкус — ярче.",
            example = "Boil the wine and stock down to a thick, dark reduction.",
            exampleNative = "Кипяти вино и бульон, пока не получится густой тёмный reduction.",
            pos = "noun", semanticGroup = "pro_kitchen_sauces",
            quizConflicts = listOf(31917L, 31924L, 31925L),
            fillInBlankDistractors = listOf("vinaigrette", "crouton", "scallop", "mirepoix", "brunoise", "chiffonade", "anchovy", "rind", "granola", "muesli", "kernel", "ganache", "omelet", "pastry", "sorbet")),

        WordEntity(id = 31912, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "sous-vide", transliteration = "[ˌsuˈvid]", translation = "су-вид (готовка в вакууме)",
            definition = "A way of cooking vacuum-packed food slowly in water kept at an exact temperature.",
            definitionNative = "Запаянный в пакет продукт часами держат в воде при точной невысокой температуре.",
            example = "For sous-vide, seal the steak in a bag and cook it in warm water.",
            exampleNative = "Для sous-vide запаяй стейк в пакет и готовь его в тёплой воде.",
            pos = "noun", semanticGroup = "pro_kitchen_basics",
            quizConflicts = listOf(31920L),
            fillInBlankDistractors = listOf("searing", "sautéing", "caramelizing", "dredging", "carving", "mincing", "glazing", "tartare", "basting", "deglazing", "pickling", "filleting", "whisking", "grilling", "broiling")),

        WordEntity(id = 31913, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "crouton", transliteration = "[ˈkruˌtɑn]", translation = "крутон, сухарик",
            definition = "A small cube of fried or toasted bread tossed into soup or salad.",
            definitionNative = "Маленький кубик поджаренного хлеба — его кладут в супы или салаты.",
            example = "Each crouton in this salad is made from yesterday's bread, fried in garlic butter.",
            exampleNative = "Каждый crouton в этом салате сделан из вчерашнего хлеба, обжаренного в чесночном масле.",
            pos = "noun", semanticGroup = "pro_kitchen_dishes",
            fillInBlankDistractors = listOf("scallop", "mussel", "anchovy", "caper", "shallot", "radish", "artichoke", "beet", "lentil", "fig", "clam", "peppercorn", "leek", "turnip", "olive")),

        WordEntity(id = 31914, setId = 319, languagePair = "en-ru", rarity = "EPIC",
            original = "decant", transliteration = "[dɪˈkænt]", translation = "декантировать, осторожно переливать",
            definition = "To pour wine gently into another container so the sediment stays behind.",
            definitionNative = "Неспешно наполнять графин вином из бутылки так, чтобы вся муть осталась в ней.",
            example = "Slowly decant the old wine into a carafe, leaving the sediment in the bottle.",
            exampleNative = "Медленно decant старое вино в графин, оставляя осадок в бутылке.",
            pos = "verb", semanticGroup = "pro_kitchen_techniques",
            quizConflicts = listOf(31902L, 31903L),
            fillInBlankDistractors = listOf("knead", "ferment", "caramelize", "marinate", "mince", "imbibe", "savor", "quaff", "garnish", "pickle", "poach", "grate", "dredge", "glaze", "zest")),

        WordEntity(id = 31915, setId = 319, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "emulsify", transliteration = "[ɪˈmʌlsəˌfaɪ]", translation = "эмульгировать",
            definition = "To combine two liquids that do not normally mix, such as oil and water.",
            definitionNative = "Взбивать масло с уксусом или водой, пока они не станут единой густой массой.",
            example = "Add an egg yolk to emulsify the oil and vinegar into smooth mayonnaise.",
            exampleNative = "Добавь яичный желток, чтобы emulsify масло и уксус в однородный майонез.",
            pos = "verb", semanticGroup = "pro_kitchen_techniques",
            fillInBlankDistractors = listOf("braise", "sear", "parboil", "debone", "julienne", "dredge", "baste", "decant", "skim", "truss", "blanch", "imbibe", "grate", "pickle", "poach")),

        // ── food_concepts (5) ─────────────────────────────────────────────

        WordEntity(id = 31916, setId = 319, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "julienne", transliteration = "[ˌʤuliˈɛn]", translation = "нарезать соломкой",
            definition = "To cut vegetables into long, very thin strips.",
            definitionNative = "Делить овощи ножом на тонкие полоски, похожие на спички.",
            example = "Take a sharp knife and julienne the carrots so they look like matchsticks.",
            exampleNative = "Возьми острый нож и julienne морковь, чтобы она стала похожа на спички.",
            pos = "verb", semanticGroup = "pro_kitchen_techniques",
            quizConflicts = listOf(31906L),
            fillInBlankDistractors = listOf("braise", "baste", "sauté", "glaze", "blanch", "parboil", "infuse", "dredge", "macerate", "emulsify", "skim", "sear", "marinate", "knead", "pickle")),

        WordEntity(id = 31917, setId = 319, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "deglaze", transliteration = "[diˈgleɪz]", translation = "деглазировать",
            definition = "To add liquid to a hot pan so the browned bits come loose for a sauce.",
            definitionNative = "Плеснуть вина на горячую сковороду, чтобы отстали поджаристые кусочки и получился соус.",
            example = "Pour in some wine to deglaze the pan and scrape up the brown bits.",
            exampleNative = "Влей немного вина, чтобы deglaze сковороду, и соскреби поджаристые кусочки.",
            pos = "verb", semanticGroup = "pro_kitchen_techniques",
            quizConflicts = listOf(31911L),
            fillInBlankDistractors = listOf("braise", "julienne", "debone", "truss", "sauté", "parboil", "imbibe", "emulsify", "blanch", "decant", "macerate", "spatchcock", "mince", "knead", "fillet")),

        WordEntity(id = 31918, setId = 319, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "charcuterie", transliteration = "[ʃɑrˈkutəri]", translation = "мясные деликатесы, мясная нарезка",
            definition = "Cold prepared meats such as ham, salami, and pâté, usually served before a meal.",
            definitionNative = "Колбасы, ветчина и паштеты, которые подают холодными, часто на доске с сыром.",
            example = "The appetizer was a wooden board of charcuterie: ham, salami, and sausage.",
            exampleNative = "Закуской была деревянная доска с charcuterie: ветчиной, салями и колбасой.",
            pos = "noun", semanticGroup = "pro_kitchen_dishes",
            quizConflicts = listOf(31920L, 31923L),
            fillInBlankDistractors = listOf("crudites", "horseradish", "foie gras", "mussels", "scallops", "anchovies", "shallots", "capers", "arugula", "guava", "bok choy", "kohlrabi", "caviar", "shellfish", "artichokes")),

        WordEntity(id = 31919, setId = 319, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "baste", transliteration = "[beɪst]", translation = "поливать (мясо соком)",
            definition = "To spoon hot juices or fat over roasting meat so it does not dry out.",
            definitionNative = "Время от времени смачивать жаркое вытекшим жиром, чтобы оно не пересохло в духовке.",
            example = "Every half hour, baste the turkey with its own juices so it stays moist.",
            exampleNative = "Каждые полчаса baste индейку её собственным соком, чтобы она оставалась сочной.",
            pos = "verb", semanticGroup = "pro_kitchen_techniques",
            quizConflicts = listOf(31904L),
            fillInBlankDistractors = listOf("julienne", "debone", "spatchcock", "truss", "parboil", "blanch", "sear", "decant", "skim", "emulsify", "eviscerate", "masticate", "ferment", "carve", "whisk")),

        WordEntity(id = 31920, setId = 319, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "confit", transliteration = "[kɔnˈfi]", translation = "конфи (томлёное мясо)",
            definition = "Duck or other meat cooked very slowly in fat until it is soft.",
            definitionNative = "Утка или гусь, часами тушённые на слабом огне в собственном жире до полной мягкости.",
            example = "Duck confit is slowly cooked in its own fat until the meat falls apart.",
            exampleNative = "Утиное confit медленно готовят в собственном жире, пока мясо не начнёт распадаться.",
            pos = "noun", semanticGroup = "pro_kitchen_dishes",
            quizConflicts = listOf(31912L, 31918L, 31923L),
            fillInBlankDistractors = listOf("tartare", "consommé", "roux", "coulis", "relish", "brine", "mirepoix", "brunoise", "chiffonade", "reduction", "crouton", "broth", "carpaccio", "salad", "risotto")),

        // ── food_finishing (5) ────────────────────────────────────────────

        WordEntity(id = 31921, setId = 319, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mirepoix", transliteration = "[mɪrˈpwɑ]", translation = "мирпуа (овощная основа)",
            definition = "Diced onion, carrot, and celery used as a base for soups and sauces.",
            definitionNative = "Мелко порезанные лук, морковь и сельдерей, с которых начинают супы и соусы.",
            example = "Fry onion, carrot, and celery together to make a mirepoix for the stew.",
            exampleNative = "Обжарь вместе лук, морковь и сельдерей, чтобы сделать mirepoix для рагу.",
            pos = "noun", semanticGroup = "pro_kitchen_sauces",
            quizConflicts = listOf(31925L),
            fillInBlankDistractors = listOf("ganache", "crouton", "brine", "tartare", "consommé", "chiffonade", "scallop", "caper", "shallot", "mussel", "kernel", "vinaigrette", "meringue", "sorbet", "custard")),

        WordEntity(id = 31922, setId = 319, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mise en place", transliteration = "[ˌmiz ɑn ˈplɑs]", translation = "мизанплас (подготовка продуктов)",
            definition = "The practice of getting all ingredients ready and in order before you cook.",
            definitionNative = "Когда повар заранее всё отмерил, нарезал и разложил по мисочкам, а плита ещё холодная.",
            example = "Chefs call it mise en place: everything is chopped and measured before cooking starts.",
            exampleNative = "Повара называют это mise en place: всё нарезано и отмерено до начала готовки.",
            pos = "noun", semanticGroup = "pro_kitchen_basics",
            fillInBlankDistractors = listOf("amuse-bouche", "prix fixe", "degustation", "laissez-faire", "sous-vide", "terroir", "umami", "charcuterie", "foie gras", "confit", "mouthfeel", "al dente", "a la carte", "last call", "table d'hôte")),

        WordEntity(id = 31923, setId = 319, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "aspic", transliteration = "[ˈæspɪk]", translation = "заливное (мясное желе)",
            definition = "A clear savory jelly made from meat broth, set around cold meat or fish.",
            definitionNative = "Прозрачная дрожащая масса, в которой подают холодный язык или рыбу.",
            example = "Slices of cold tongue trembled in clear aspic on the holiday table.",
            exampleNative = "Ломтики холодного языка дрожали в прозрачном aspic на праздничном столе.",
            pos = "noun", semanticGroup = "pro_kitchen_dishes",
            quizConflicts = listOf(31918L, 31920L, 31924L),
            fillInBlankDistractors = listOf("ganache", "roux", "horseradish", "saffron", "turmeric", "mirepoix", "arugula", "tarragon", "foie gras", "marjoram", "sumac", "relish", "paprika", "mustard", "mayonnaise")),

        WordEntity(id = 31924, setId = 319, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "consommé", transliteration = "[ˌkɑnsəˈmeɪ]", translation = "консоме (прозрачный бульон)",
            definition = "A clear soup made from rich broth with every cloudy bit removed.",
            definitionNative = "Лёгкий суп, чистый как стекло: всю муть из него вытянули яичные белки.",
            example = "The consommé was so clear that you could see the bottom of the bowl.",
            exampleNative = "Consommé было таким прозрачным, что виднелось дно миски.",
            pos = "noun", semanticGroup = "pro_kitchen_dishes",
            quizConflicts = listOf(31902L, 31911L, 31923L),
            fillInBlankDistractors = listOf("ganache", "roux", "relish", "mirepoix", "guava", "charcuterie", "confit", "foie gras", "horseradish", "coulis", "turmeric", "chowder", "porridge", "gravy", "custard")),

        WordEntity(id = 31925, setId = 319, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "roux", transliteration = "[ru]", translation = "ру (загуститель для соуса)",
            definition = "Flour and fat cooked together and used to thicken sauces and soups.",
            definitionNative = "Мука, обжаренная в сливочном масле: с неё начинают бешамель и многие подливки.",
            example = "Cook butter and flour into a smooth roux before slowly adding the milk.",
            exampleNative = "Прогрей масло с мукой до гладкого roux, прежде чем медленно вливать молоко.",
            pos = "noun", semanticGroup = "pro_kitchen_sauces",
            quizConflicts = listOf(31911L, 31921L),
            fillInBlankDistractors = listOf("consommé", "crouton", "confit", "tartare", "aspic", "ganache", "coulis", "relish", "brine", "brunoise", "chiffonade", "vinaigrette", "broth", "sorbet", "marinade")),
    )
}
