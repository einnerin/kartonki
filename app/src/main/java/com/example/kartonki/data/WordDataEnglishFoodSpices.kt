package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 461.
 * Еда и кулинария: специи, пряности и ароматические травы (L3 / RARE + EPIC).
 *
 * Расширение темы «Еда и кулинария». Дополняет:
 *   - 9, 10 (L1) — базовые продукты и напитки
 *   - 230, 250, 263, 273 (L1-L2) — продукты, овощи, рестораны, завтрак
 *   - 207, 231 (L3) — готовка и профессиональная кухня
 *   - 319, 320 (L4-L5) — гастрономия высокого уровня
 *
 * Подтема — узкоспециальная лексика про специи и пряные травы:
 * семена (cumin, peppercorn), тёплые ноты (clove, star anise),
 * зелёные травы (basil, thyme, sage), редкие/экзотические
 * (fenugreek, sumac, lemongrass, garam masala).
 *
 * Слова saffron, cardamom, turmeric, paprika, cinnamon, nutmeg,
 * coriander, dill, bay leaf уже заняты setId=230, parsley — setId=263.
 */
object WordDataEnglishFoodSpices {

    val sets = listOf(
        WordSetEntity(
            id = 461,
            name = "Еда и кулинария",
            description = "Специи, пряности и травы",
            languagePair = "en-ru",
            orderIndex = 461,
            topic = "Еда и кулинария",
            level = 3,
        ),
    )

    val words = listOf(

        // ── food_spices_seeds (семенные специи) ───────────────────────────────
        WordEntity(
            id = 46101, original = "cumin", transliteration = "[ˈkjuːmɪn]", translation = "зира (кумин)",
            definition = "A warm, earthy seed spice ground into curries, chilli, and Middle Eastern stews.",
            definitionNative = "Пряность из семян с тёплым землистым ароматом — для карри, чили и ближневосточных рагу.",
            example = "Toast the long, thin seeds of cumin in a dry pan to make an earthy curry.",
            exampleNative = "Обжарь длинные тонкие семена cumin на сухой сковороде, чтобы приготовить карри с землистым вкусом.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_seeds", fillInBlankExclusions = listOf(46102L, 46103L, 46104L),
            fillInBlankDistractors = listOf("ginger", "garlic", "cinnamon", "saffron", "turmeric", "lemongrass", "mint", "rosemary", "sage", "thyme", "allspice", "horseradish", "seaweed", "honey", "salt", "yeast", "vinegar"),
            quizConflicts = listOf(46122L, 46125L, 46102L, 46103L, 46106L)),
        WordEntity(
            id = 46102, original = "fennel seed", transliteration = "[ˈfenəl siːd]", translation = "семена фенхеля",
            definition = "A small green-brown grain with a soft liquorice taste, popular in sausages and tea.",
            definitionNative = "Зеленоватые зёрнышки с мягким лакричным вкусом — их кладут в колбасы и чай.",
            example = "This Italian sausage gets its liquorice taste from fennel seed.",
            exampleNative = "Эта итальянская колбаска получает лакричный вкус от fennel seed.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_seeds", fillInBlankExclusions = listOf(46101L, 46103L, 46104L),
            fillInBlankDistractors = listOf("mustard seed", "celery seed", "sesame seed", "poppy seed", "black pepper", "smoked paprika", "garlic powder", "onion powder", "chilli flakes", "cumin", "nutmeg", "rosemary", "sage", "thyme", "oregano", "sea salt", "lemon zest", "brown sugar"),
            quizConflicts = listOf(46122L, 46101L, 46103L, 46106L, 46108L)),
        WordEntity(
            id = 46103, original = "mustard seed", transliteration = "[ˈmʌstərd siːd]", translation = "горчичное зерно",
            definition = "A tiny round grain that crackles in hot oil and gives Indian dishes a sharp bite.",
            definitionNative = "Маленький жёлтый или тёмный шарик: трещит в горячем масле и придаёт блюдам остроту.",
            example = "They grind yellow mustard seed with vinegar to make the sauce for hot dogs.",
            exampleNative = "Жёлтое mustard seed перемалывают с уксусом, чтобы получить соус для хот-догов.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_seeds", fillInBlankExclusions = listOf(46101L, 46102L, 46104L),
            fillInBlankDistractors = listOf("fennel seed", "poppy seed", "sesame seed", "coriander seed", "pumpkin seed", "sunflower seed", "vanilla bean", "cinnamon", "nutmeg", "saffron", "ginger", "cocoa", "lemon peel", "rice flour", "cheese", "sugar", "oats"),
            quizConflicts = listOf(46122L, 46125L, 46101L, 46102L, 46104L)),
        WordEntity(
            id = 46104, original = "peppercorn", transliteration = "[ˈpepərkɔːrn]", translation = "горошина перца",
            definition = "A small dried berry that is ground to give heat and bite to food.",
            definitionNative = "Маленькая сушёная ягода, которую перемалывают для остроты и пикантности в еде.",
            example = "I bit on a hard black peppercorn in the salami, and my tongue burned.",
            exampleNative = "Я раскусил в салями твёрдый чёрный peppercorn, и язык обожгло.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_seeds", fillInBlankExclusions = listOf(46101L, 46102L, 46103L),
            fillInBlankDistractors = listOf("vanilla bean", "poppy seed", "pumpkin seed", "bay leaf", "coffee bean", "lentil", "truffle", "mushroom", "raisin", "prune", "sultana", "grape", "cherry", "blackberry", "blackcurrant", "walnut", "hazelnut", "breadcrumb"),
            quizConflicts = listOf(46123L, 46107L, 46103L)),

        // ── food_spices_warm (тёплые/древесные ноты) ──────────────────────────
        WordEntity(
            id = 46105, original = "clove", transliteration = "[kloʊv]", translation = "гвоздика",
            definition = "A dried flower bud that looks like a tiny nail and tastes sharply sweet.",
            definitionNative = "Сушёный цветочный бутон на тонкой ножке, сладковатый и жгучий на вкус.",
            example = "Push each clove into the orange skin like a little nail.",
            exampleNative = "Воткни каждую clove в кожуру апельсина, как маленький гвоздь.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_warm", fillInBlankExclusions = listOf(46108L, 46109L),
            fillInBlankDistractors = listOf("bay leaf", "star anise", "vanilla bean", "cardamom pod", "nutmeg", "mint leaf", "basil leaf", "sesame seed", "garlic bulb", "ginger root", "chilli", "raisin", "walnut", "cherry", "mushroom", "onion", "sugar cube", "lemon slice"),
            quizConflicts = listOf(46107L)),
        WordEntity(
            id = 46106, original = "anise", transliteration = "[ˈænɪs]", translation = "анис",
            definition = "A seed with a liquorice-like flavour, used in baking, liqueurs and herbal tea.",
            definitionNative = "Семечко со вкусом лакрицы — для выпечки, ликёров и травяного чая.",
            example = "These biscuits taste of liquorice because the baker used anise.",
            exampleNative = "Это печенье отдаёт лакрицей, потому что пекарь положил anise.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_warm", fillInBlankExclusions = listOf(46105L, 46107L, 46108L, 46109L),
            fillInBlankDistractors = listOf("cinnamon", "vanilla", "ginger", "nutmeg", "allspice", "cardamom", "saffron", "sesame", "mint", "cocoa", "honey", "coconut", "lemon zest", "orange peel", "maple syrup", "poppy seeds", "sea salt"),
            quizConflicts = listOf(46116L, 46119L, 46122L, 46101L, 46102L, 46108L)),
        WordEntity(
            id = 46107, original = "allspice", transliteration = "[ˈɔːlspaɪs]", translation = "душистый перец",
            definition = "A dried Caribbean berry that tastes like a mix of cinnamon and nutmeg.",
            definitionNative = "Сушёная ягода с Карибских островов: на вкус как смесь корицы и мускатного ореха.",
            example = "Despite its name, allspice is a single dried berry, not a mixture.",
            exampleNative = "Несмотря на название, allspice — это одна сушёная ягода, а не смесь.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_warm", fillInBlankExclusions = listOf(46105L, 46106L, 46108L, 46109L),
            fillInBlankDistractors = listOf("cinnamon", "nutmeg", "cumin", "saffron", "paprika", "ginger", "turmeric", "vanilla", "mace", "cardamom", "basil", "oregano", "mustard", "curry powder", "garam masala", "garlic powder", "sea salt", "baking powder"),
            quizConflicts = listOf(46104L, 46105L, 46123L, 46109L)),
        WordEntity(
            id = 46108, original = "star anise", transliteration = "[stɑːr ˈænɪs]", translation = "бадьян",
            definition = "A dark eight-pointed pod from China, used in pho broth and Chinese five-spice.",
            definitionNative = "Тёмный восьмиконечный плод из Китая — его кладут в бульон фо и смесь пяти специй.",
            example = "Eight-pointed star anise floats in the bowl of pho like a small wooden flower.",
            exampleNative = "В миске супа фо, словно деревянный цветочек, плавает восьмиконечный star anise.",
            rarity = "EPIC", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_warm", fillInBlankExclusions = listOf(46105L, 46106L, 46107L, 46109L),
            fillInBlankDistractors = listOf("cinnamon", "cardamom", "ginger", "lemongrass", "garlic", "saffron", "turmeric", "nutmeg", "coriander", "basil", "mint", "dill", "parsley", "rosemary", "chilli", "spring onion", "seaweed", "tofu"),
            quizConflicts = listOf(46106L, 46102L)),
        WordEntity(
            id = 46109, original = "mace", transliteration = "[meɪs]", translation = "мускатный цвет",
            definition = "A bright red net around the seed of a tropical tree, with a mild, delicate taste.",
            definitionNative = "Ярко-красная сетка вокруг семени тропического дерева с мягким, тонким вкусом.",
            example = "The lacy red cover around a nutmeg is dried and sold as mace.",
            exampleNative = "Кружевную красную оболочку мускатного ореха сушат и продают как mace.",
            rarity = "EPIC", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_warm", fillInBlankExclusions = listOf(46105L, 46106L, 46107L, 46108L),
            fillInBlankDistractors = listOf("paprika", "saffron", "cinnamon", "cardamom", "sumac", "chilli", "turmeric", "cumin", "ginger", "allspice", "vanilla", "pepper", "star anise", "basil", "tarragon", "cocoa", "tea"),
            quizConflicts = listOf(46107L)),

        // ── food_spices_herbs_green (зелёные ароматические травы) ─────────────
        WordEntity(
            id = 46110, original = "basil", transliteration = "[ˈbeɪzəl]", translation = "базилик",
            definition = "A green leafy herb at the heart of Italian pesto and Thai stir-fries.",
            definitionNative = "Зелёная листовая трава — основа итальянского соуса песто.",
            example = "Classic Italian pesto is made from fresh basil, pine nuts, cheese and olive oil.",
            exampleNative = "Классический итальянский песто делают из свежего basil, кедровых орешков, сыра и оливкового масла.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_herbs_green", fillInBlankExclusions = listOf(46111L, 46112L, 46113L, 46114L, 46115L),
            fillInBlankDistractors = listOf("mint", "sage", "rosemary", "thyme", "dill", "marjoram", "tarragon", "lemongrass", "ginger", "horseradish", "bay leaves", "vanilla", "cinnamon", "celery", "cabbage", "lettuce", "cucumber", "seaweed"),
            quizConflicts = listOf(46115L, 46111L)),
        WordEntity(
            id = 46111, original = "oregano", transliteration = "[əˈreɡənoʊ]", translation = "орегано (душица)",
            definition = "A small-leaved Mediterranean herb that gives pizza its familiar warm aroma.",
            definitionNative = "Средиземноморская трава с мелкими листьями — даёт пицце привычный тёплый аромат.",
            example = "The chef sprinkles dried oregano over pizza and Greek salad.",
            exampleNative = "Повар посыпает сушёным oregano пиццу и греческий салат.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_herbs_green", fillInBlankExclusions = listOf(46110L, 46112L, 46113L, 46114L, 46115L),
            fillInBlankDistractors = listOf("cinnamon", "ginger", "nutmeg", "saffron", "turmeric", "cardamom", "fenugreek", "garam masala", "star anise", "lemongrass", "vanilla", "cloves", "horseradish", "lavender", "cocoa", "coconut", "yeast", "tea"),
            quizConflicts = listOf(46113L, 46117L, 46110L)),
        WordEntity(
            id = 46112, original = "rosemary", transliteration = "[ˈroʊzməri]", translation = "розмарин",
            definition = "A piney evergreen herb whose needle-shaped leaves pair well with lamb and potatoes.",
            definitionNative = "Вечнозелёная трава с листьями-иголочками и хвойным ароматом — отлично подходит к баранине и картофелю.",
            example = "The leaves of rosemary look like short pine needles and smell great with roast lamb.",
            exampleNative = "Листья rosemary похожи на короткие сосновые иголки и чудесно пахнут с запечённой бараниной.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_herbs_green", fillInBlankExclusions = listOf(46110L, 46111L, 46113L, 46114L, 46115L),
            fillInBlankDistractors = listOf("basil", "mint", "sage", "parsley", "oregano", "coriander", "chervil", "marjoram", "bay", "lemon balm", "spinach", "lettuce", "rocket", "celery", "cabbage", "nettle", "ivy", "tea"),
            quizConflicts = listOf(46113L)),
        WordEntity(
            id = 46113, original = "thyme", transliteration = "[taɪm]", translation = "тимьян (чабрец)",
            definition = "A garden herb with tiny leaves and an earthy note, often used in soups and stews.",
            definitionNative = "Огородная трава с крошечными листочками и землистой нотой — для супов и рагу.",
            example = "The name of the herb thyme sounds exactly like the word 'time'.",
            exampleNative = "Название травы thyme звучит точно так же, как слово «time».",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_herbs_green", fillInBlankExclusions = listOf(46110L, 46111L, 46112L, 46114L, 46115L),
            fillInBlankDistractors = listOf("basil", "mint", "sage", "rosemary", "oregano", "parsley", "dill", "tarragon", "marjoram", "chervil", "coriander", "lavender", "fennel", "sorrel", "lovage", "lemongrass", "chamomile"),
            quizConflicts = listOf(46112L, 46119L, 46117L, 46111L)),
        WordEntity(
            id = 46114, original = "sage", transliteration = "[seɪdʒ]", translation = "шалфей",
            definition = "A grey-green velvety herb whose savoury punch shines in stuffing and brown butter.",
            definitionNative = "Серо-зелёная бархатистая трава: её жарят в сливочном масле и кладут в начинку для птицы.",
            example = "The soft, velvety grey-green leaves of sage turn crisp in hot butter.",
            exampleNative = "Мягкие бархатистые серо-зелёные листья sage становятся хрустящими в горячем сливочном масле.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_herbs_green", fillInBlankExclusions = listOf(46110L, 46111L, 46112L, 46113L, 46115L),
            fillInBlankDistractors = listOf("basil", "parsley", "coriander", "dill", "chervil", "tarragon", "rosemary", "lemongrass", "bay", "spinach", "lettuce", "rocket", "celery", "watercress", "cabbage", "beetroot", "tea")),
        WordEntity(
            id = 46115, original = "mint", transliteration = "[mɪnt]", translation = "мята",
            definition = "A cool, fresh-tasting herb chopped into tabbouleh, mojitos, and lamb sauces.",
            definitionNative = "Трава с холодящим свежим вкусом — её кладут в чай, мохито и соус к баранине.",
            example = "The bartender crushes lime and fresh mint for a classic mojito.",
            exampleNative = "Бармен разминает лайм и свежую mint для классического мохито.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_herbs_green", fillInBlankExclusions = listOf(46110L, 46111L, 46112L, 46113L, 46114L),
            fillInBlankDistractors = listOf("sage", "rosemary", "thyme", "oregano", "tarragon", "marjoram", "chervil", "parsley", "dill", "coriander", "garlic", "horseradish", "spinach", "cabbage", "lettuce", "celery", "sorrel", "watercress", "seaweed"),
            quizConflicts = listOf(46110L)),

        // ── food_spices_herbs_special (редкие травы) ──────────────────────────
        WordEntity(
            id = 46116, original = "tarragon", transliteration = "[ˈtærəɡən]", translation = "эстрагон (тархун)",
            definition = "A slender herb with a soft liquorice note, classic in French chicken sauces.",
            definitionNative = "Тонкая трава с мягкой лакричной нотой — классика французских куриных соусов.",
            example = "The chef chopped fresh green tarragon and sprinkled the leaves over the chicken.",
            exampleNative = "Повар нарезал свежий зелёный tarragon и посыпал листьями курицу.",
            rarity = "EPIC", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_herbs_special", fillInBlankExclusions = listOf(46117L, 46118L, 46119L),
            quizConflicts = listOf(46106L, 46119L),
            fillInBlankDistractors = listOf("cinnamon", "nutmeg", "turmeric", "paprika", "saffron", "vanilla", "garlic", "sesame", "honey", "sugar", "salt", "butter", "cream", "vinegar", "flour", "popcorn")),
        WordEntity(
            id = 46117, original = "marjoram", transliteration = "[ˈmɑːrdʒərəm]", translation = "майоран",
            definition = "A sweeter, milder cousin of oregano, often added to sausages.",
            definitionNative = "Более сладкий и мягкий собрат орегано — часто кладут в колбасы и паштеты.",
            example = "Cooks use marjoram, a close relative of oregano, when they want a milder, sweeter taste.",
            exampleNative = "Повара берут marjoram, близкого родственника орегано, когда хотят более мягкий и сладкий вкус.",
            rarity = "EPIC", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_herbs_special", fillInBlankExclusions = listOf(46116L, 46118L, 46119L),
            fillInBlankDistractors = listOf("parsley", "dill", "chervil", "tarragon", "coriander", "fennel", "ginger", "garlic", "cinnamon", "vanilla", "cumin", "saffron", "turmeric", "paprika", "nutmeg", "mustard", "lemongrass", "horseradish"),
            quizConflicts = listOf(46113L, 46111L)),
        WordEntity(
            id = 46118, original = "chive", transliteration = "[tʃaɪv]", translation = "шнитт-лук",
            definition = "A thin hollow green shoot with a mild onion flavour, snipped over soups and eggs.",
            definitionNative = "Тонкий полый зелёный стебелёк с мягкой остринкой — его режут в супы и яичницу.",
            example = "Snip each thin chive with scissors: it is hollow like a straw and tastes of onion.",
            exampleNative = "Режь ножницами каждый тонкий chive: он полый, как соломинка, и отдаёт луком.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_herbs_special", fillInBlankExclusions = listOf(46116L, 46117L, 46119L),
            fillInBlankDistractors = listOf("bay leaf", "basil leaf", "parsley stalk", "celery stalk", "lettuce leaf", "vanilla bean", "cinnamon stick", "asparagus spear", "green bean", "chilli", "carrot", "radish", "parsnip", "cucumber slice", "lemon slice", "mushroom", "noodle", "breadstick", "pancake")),
        WordEntity(
            id = 46119, original = "chervil", transliteration = "[ˈtʃɜːrvɪl]", translation = "кервель",
            definition = "A lacy, mild French herb tasting faintly of parsley and liquorice at once.",
            definitionNative = "Кружевная мягкая французская трава со слабым вкусом петрушки и лакрицы одновременно.",
            example = "Delicate chervil looks like lacy parsley but tastes faintly of liquorice.",
            exampleNative = "Нежный chervil похож на кружевную петрушку, но слегка отдаёт лакрицей.",
            rarity = "EPIC", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_herbs_special", fillInBlankExclusions = listOf(46116L, 46117L, 46118L),
            fillInBlankDistractors = listOf("basil", "sage", "mint", "rosemary", "thyme", "oregano", "marjoram", "lemongrass", "garlic", "ginger", "horseradish", "nutmeg", "cinnamon", "spinach", "cabbage", "lettuce", "watercress", "seaweed"),
            quizConflicts = listOf(46113L, 46106L, 46116L)),

        // ── food_spices_exotic (восточные и экзотические) ─────────────────────
        WordEntity(
            id = 46120, original = "ginger", transliteration = "[ˈdʒɪndʒər]", translation = "имбирь",
            definition = "A knobby underground stem with a hot, fresh bite, used in tea, curry, and baking.",
            definitionNative = "Узловатый подземный стебель с острой свежей нотой — для чая, карри и выпечки.",
            example = "Thin pink slices of pickled ginger often come with sushi.",
            exampleNative = "К суши часто подают тонкие розовые ломтики маринованного ginger.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_exotic", fillInBlankExclusions = listOf(46121L, 46122L, 46123L, 46124L, 46125L),
            fillInBlankDistractors = listOf("garlic", "lemongrass", "celery", "cucumber", "cabbage", "carrot", "aubergine", "cauliflower", "courgette", "asparagus", "pumpkin", "rhubarb", "watermelon", "mango", "apple")),
        WordEntity(
            id = 46121, original = "vanilla bean", transliteration = "[vəˈnɪlə biːn]", translation = "стручок ванили",
            definition = "A long, dark, leathery pod whose tiny seeds perfume custards and ice cream.",
            definitionNative = "Длинный тёмный кожистый плод: его крошечные семена ароматизируют крем и мороженое.",
            example = "Split the long vanilla bean and scrape its tiny black seeds into the ice cream mix.",
            exampleNative = "Разрежь длинный vanilla bean и соскреби его крошечные чёрные семена в смесь для мороженого.",
            rarity = "RARE", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_exotic", fillInBlankExclusions = listOf(46120L, 46122L, 46123L, 46124L, 46125L),
            fillInBlankDistractors = listOf("cinnamon stick", "bay leaf", "mint leaf", "lemongrass stalk", "garlic clove", "peppercorn", "coffee bean", "green bean", "celery stalk", "rhubarb stalk", "spring onion", "leek", "carrot", "cucumber", "almond", "walnut", "breadstick", "candy cane")),
        WordEntity(
            id = 46122, original = "fenugreek", transliteration = "[ˈfenjuːɡriːk]", translation = "пажитник",
            definition = "A small bitter-sweet seed used in Indian curries that smells slightly of maple syrup.",
            definitionNative = "Маленькое горько-сладкое семечко для индийских карри — слегка пахнет кленовым сиропом.",
            example = "The bitter yellow seeds of fenugreek smell like maple syrup and go into curry.",
            exampleNative = "Горькие жёлтые семена fenugreek пахнут кленовым сиропом, и их кладут в карри.",
            rarity = "EPIC", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_exotic", fillInBlankExclusions = listOf(46120L, 46121L, 46123L, 46124L, 46125L),
            fillInBlankDistractors = listOf("ginger", "garlic", "cinnamon", "saffron", "turmeric", "nutmeg", "mace", "sumac", "paprika", "lemongrass", "basil", "mint", "sage", "rosemary", "thyme", "tarragon", "oregano", "parsley", "horseradish"),
            quizConflicts = listOf(46125L, 46101L, 46102L, 46103L, 46106L)),
        WordEntity(
            id = 46123, original = "sumac", transliteration = "[ˈsuːmæk]", translation = "сумах",
            definition = "A sour red berry, dried and ground into a powder for Middle Eastern salads.",
            definitionNative = "Кислая красная ягода: её сушат и мелют в порошок для ближневосточных салатов.",
            example = "Middle Eastern cooks sprinkle dark red sumac on salads for a sour, lemony taste.",
            exampleNative = "Ближневосточные повара посыпают салаты тёмно-красным sumac ради кислого лимонного вкуса.",
            rarity = "EPIC", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_exotic", fillInBlankExclusions = listOf(46120L, 46121L, 46122L, 46124L, 46125L),
            fillInBlankDistractors = listOf("paprika", "chilli", "cinnamon", "saffron", "turmeric", "nutmeg", "mace", "ginger", "cumin", "cardamom", "fenugreek", "allspice", "garam masala", "garlic", "basil", "vanilla", "cocoa", "sugar", "sea salt"),
            quizConflicts = listOf(46104L, 46107L)),
        WordEntity(
            id = 46124, original = "lemongrass", transliteration = "[ˈleməngræs]", translation = "лемонграсс",
            definition = "A tough green stalk with a citrus scent, crushed into Thai soups and curries.",
            definitionNative = "Жёсткий зелёный стебель с ароматом цитруса — его кладут в тайские супы и карри.",
            example = "Thai tom yum soup gets its citrus smell from crushed stalks of lemongrass.",
            exampleNative = "Тайский суп том-ям получает цитрусовый аромат от раздавленных стеблей lemongrass.",
            rarity = "EPIC", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_exotic", fillInBlankExclusions = listOf(46120L, 46121L, 46122L, 46123L, 46125L),
            fillInBlankDistractors = listOf("celery", "rhubarb", "asparagus", "fennel", "dill", "parsley", "basil", "mint", "rosemary", "sage", "tarragon", "oregano", "leek", "spinach", "broccoli", "sugar cane", "bamboo", "seaweed")),
        WordEntity(
            id = 46125, original = "garam masala", transliteration = "[ɡəˈrɑːm məˈsɑːlə]", translation = "гарам масала",
            definition = "An Indian blend of warm ground spices, often stirred in near the end of cooking.",
            definitionNative = "Индийская смесь молотых согревающих пряностей — её часто добавляют в конце готовки.",
            example = "Grind cinnamon, cardamom, cloves and pepper together to make Indian garam masala.",
            exampleNative = "Смели вместе корицу, кардамон, гвоздику и перец, чтобы получить индийскую garam masala.",
            rarity = "EPIC", setId = 461, languagePair = "en-ru", pos = "noun",
            semanticGroup = "food_spices_exotic", fillInBlankExclusions = listOf(46120L, 46121L, 46122L, 46123L, 46124L),
            fillInBlankDistractors = listOf("saffron", "turmeric", "ginger", "star anise", "sumac", "basil", "vanilla", "lemongrass", "mustard oil", "sesame oil", "mint sauce", "soy sauce", "tomato paste", "coconut milk", "yoghurt", "butter", "flatbread", "rice pudding", "wheat flour"),
            quizConflicts = listOf(46122L, 46101L, 46103L)),
    )
}
