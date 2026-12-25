package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Шоппинг и покупки (L4, профессиональный уровень).
 *
 * Set:
 *   - 356 (L4, EPIC + LEGENDARY) — углублённая профессиональная лексика:
 *       e-commerce, supply chain, retail analytics, потребительское поведение,
 *       премиум-сегмент.
 *
 * Тема «Шоппинг и покупки» уже представлена сетами 348 (L1), 349 (L2), 350 (L3).
 * В этом сете слова более узкоспециализированные — термины из retail,
 * e-commerce и поведенческой экономики.
 *
 * Кросс-топиковые пересечения (politика «между темами разрешено»):
 *   - "procurement" есть в setId=61 (Финансы)
 *   - "planogram" есть в setId=240 (Дом и быт)
 *   - "distributor" есть в setId=240 (Дом и быт)
 *   - "bespoke" есть в setId=223 (Одежда)
 * Внутри темы «Шоппинг и покупки» все original'ы уникальны.
 *
 * SemanticGroups (5 × 5):
 *   shopping_ecommerce        — e-commerce-механики
 *   shopping_supply_chain     — снабжение и склады
 *   shopping_retail_analytics — аналитика розницы
 *   shopping_consumer_behavior — поведение покупателя
 *   shopping_premium          — премиум-сегмент
 *
 * Word IDs: setId * 100 + position (35601..35625).
 *
 * isFillInBlankSafe = false для всех 25 слов: многие термины — многословные
 * фразы (checkout-funnel, customer-lifetime-value, click-and-collect-style),
 * где FILL_IN_BLANK pipeline ещё не размечен. Будет переведено в safe после
 * Phase 3 FILL_IN_BLANK exclusions.
 */
object WordDataEnglishShoppingL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 356, name = "Шоппинг и покупки",
            description = "Как магазины заставляют нас покупать: наценки, уловки, ажиотаж и психология покупателя",
            languagePair = "en-ru",
            topic = "Шоппинг и покупки", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ═══════════════════════════════════════════════════════════════════
        // Set 356 — L4, EPIC + LEGENDARY
        // ═══════════════════════════════════════════════════════════════════

        // ── shopping_ecommerce (5) ────────────────────────────────────────

        WordEntity(id = 35601, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "markup", transliteration = "[ˈmɑrˌkʌp]", translation = "наценка (надбавка к закупочной цене)",
            definition = "The extra amount a store adds on top of what it paid for an item.",
            definitionNative = "Сумма, на которую магазин продаёт вещь дороже, чем сам за неё заплатил.",
            example = "That coffee costs them 30 cents, so a five-dollar price is a huge markup.",
            exampleNative = "Этот кофе обходится им в 30 центов, так что цена в пять долларов — огромная markup.",
            pos = "noun", semanticGroup = "selling_prices",
            fillInBlankDistractors = listOf("subsidy", "refund", "dividend", "deposit", "vacancy", "grievance", "pension", "stipend", "lawsuit", "bankruptcy", "warranty", "scholarship", "verdict", "referendum", "mortgage"),
            quizConflicts = listOf(35604L, 35609L)),

        WordEntity(id = 35602, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "markdown", transliteration = "[ˈmɑrkˌdaʊn]", translation = "уценка (понижение цены)",
            definition = "A cut in the asking price to clear out goods that are not selling.",
            definitionNative = "Скидка на залежавшийся товар, чтобы его поскорее разобрали.",
            example = "The winter coats didn't sell, so in March they got a big markdown.",
            exampleNative = "Зимние пальто не продавались, поэтому в марте на них сделали большую markdown.",
            pos = "noun", semanticGroup = "selling_prices",
            quizConflicts = listOf(35615L),
            fillInBlankDistractors = listOf("surcharge", "dividend", "pension", "trademark", "grievance", "inheritance", "renovation", "royalty", "bankruptcy", "verdict", "tariff", "nomination", "lawsuit", "vacancy", "diploma")),

        WordEntity(id = 35603, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "dropshipping", transliteration = "[ˈdrɑpˌʃɪpɪŋ]", translation = "дропшиппинг (продажа без склада)",
            definition = "Selling goods that the supplier mails straight to the buyer, so you keep no stock.",
            definitionNative = "Торговля, при которой товар покупателю высылает не магазин, а сам поставщик.",
            example = "With dropshipping, her store sells shoes that she never stores or even sees.",
            exampleNative = "При dropshipping её магазин торгует обувью, которую она не хранит и даже не видит.",
            pos = "noun", semanticGroup = "selling_business",
            fillInBlankDistractors = listOf("embezzlement", "bookkeeping", "vandalism", "craftsmanship", "procrastination", "litigation", "truancy", "apprenticeship", "carpentry", "etiquette", "irrigation", "extortion", "patriotism", "absenteeism", "censorship")),

        WordEntity(id = 35604, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "price gouging", transliteration = "[ˈpraɪs ˌgaʊʤɪŋ]", translation = "взвинчивание цен",
            definition = "Charging unfairly huge amounts when people have no other choice.",
            definitionNative = "Когда продавец пользуется чужой бедой и просит за товар втридорога.",
            example = "Ten dollars for a bottle of water after the hurricane? That's price gouging!",
            exampleNative = "Десять долларов за бутылку воды после урагана? Это же price gouging!",
            pos = "noun", semanticGroup = "selling_prices",
            quizConflicts = listOf(35601L, 35618L, 35620L),
            fillInBlankDistractors = listOf("embezzlement", "shoplifting", "vandalism", "perjury", "nepotism", "plagiarism", "censorship", "espionage", "arson", "litigation", "procrastination", "forgery", "trespassing", "bribery", "absenteeism")),

        WordEntity(id = 35605, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "gimmick", transliteration = "[ˈgɪmɪk]", translation = "рекламная уловка",
            definition = "A clever trick that gets attention and makes people want to buy something.",
            definitionNative = "Яркий трюк, чтобы привлечь внимание и заставить купить не очень-то нужную вещь.",
            example = "The free phone was a gimmick: you had to pay \$200 for the case.",
            exampleNative = "Бесплатный телефон был gimmick: за чехол нужно было заплатить 200 долларов.",
            pos = "noun", semanticGroup = "selling_tactics",
            quizConflicts = listOf(35606L, 35607L, 35615L, 35616L, 35620L, 35625L),
            fillInBlankDistractors = listOf("dividend", "tariff", "mortgage", "subsidy", "pension", "warranty", "lawsuit", "grievance", "verdict", "vacancy", "patent", "franchise", "shareholder", "bankruptcy", "trademark")),

        // ── shopping_supply_chain (5) ─────────────────────────────────────

        WordEntity(id = 35606, setId = 356, languagePair = "en-ru", rarity = "RARE",
            original = "hype", transliteration = "[haɪp]", translation = "ажиотаж, шумиха (вокруг товара)",
            definition = "Noisy excitement in ads and the media that makes something seem better than it is.",
            definitionNative = "Когда о новинке так громко кричат со всех сторон, что её хочется всем.",
            example = "There was so much hype around the new phone that people lined up overnight.",
            exampleNative = "Вокруг нового телефона был такой hype, что люди стояли в очереди всю ночь.",
            pos = "noun", semanticGroup = "selling_tactics",
            quizConflicts = listOf(35605L, 35608L, 35609L, 35616L, 35620L),
            fillInBlankDistractors = listOf("indifference", "silence", "boredom", "poverty", "privacy", "humidity", "pollution", "disappointment", "laziness", "regret", "sympathy", "loneliness", "hesitation", "grief", "embarrassment")),

        WordEntity(id = 35607, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "decoy effect", transliteration = "[ˈdikɔɪ ɪˈfɛkt]", translation = "эффект приманки",
            definition = "When a useless third option pushes you toward the more expensive one.",
            definitionNative = "Приём, когда бесполезный третий вариант подталкивает взять тот, что дороже.",
            example = "Overpriced medium popcorn creates the decoy effect and makes the large one seem cheap.",
            exampleNative = "Слишком дорогой средний попкорн создаёт decoy effect, и большой кажется дешёвым.",
            pos = "noun", semanticGroup = "selling_psychology",
            fillInBlankDistractors = listOf("placebo effect", "heat-island effect", "network effect", "housing shortage", "greenhouse effect", "ozone layer", "trade deficit", "supply chain", "status quo", "power outage", "data breach", "learning curve", "carbon footprint", "trade secret", "generation gap"),
            quizConflicts = listOf(35605L, 35615L, 35622L, 35625L)),

        WordEntity(id = 35608, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "bandwagon effect", transliteration = "[ˈbændˌwægən ɪˈfɛkt]", translation = "эффект присоединения к большинству (эффект толпы)",
            definition = "The pull people feel toward something just because everyone else is choosing it.",
            definitionNative = "Тяга людей к чему-то только потому, что все остальные тоже это выбирают.",
            example = "He bought the sneakers only because everyone had them: a clear bandwagon effect.",
            exampleNative = "Он купил кроссовки только потому, что они были у всех: явный bandwagon effect.",
            pos = "noun", semanticGroup = "selling_psychology",
            quizConflicts = listOf(35606L, 35610L, 35616L),
            fillInBlankDistractors = listOf("placebo effect", "clerical error", "parking violation", "data breach", "miscarriage of justice", "trade secret", "plea bargain", "profit margin", "civil suit", "greenhouse effect", "power of attorney", "tax return", "conflict of interest", "language barrier", "generation gap")),

        WordEntity(id = 35609, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "brand equity", transliteration = "[ˈbrænd ˈɛkwəti]", translation = "капитал бренда",
            definition = "The extra value a familiar name adds to an otherwise plain product.",
            definitionNative = "Дополнительная ценность, которую узнаваемое имя добавляет обычному товару.",
            example = "The company has so much brand equity that its logo alone doubles the price.",
            exampleNative = "У компании такой brand equity, что один только её логотип удваивает цену.",
            pos = "noun", semanticGroup = "selling_business",
            fillInBlankDistractors = listOf("red tape", "small talk", "congestion", "absenteeism", "nepotism", "litigation", "timidity", "insulation", "paperwork", "office space", "drainage", "shrinkage", "overtime", "procurement", "austerity"),
            quizConflicts = listOf(35601L, 35606L, 35610L)),

        WordEntity(id = 35610, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "halo effect", transliteration = "[ˈheɪloʊ ɪˈfɛkt]", translation = "эффект ореола (гало-эффект)",
            definition = "The tendency to think everything is great because one thing is.",
            definitionNative = "Склонность из-за одного хорошего качества считать прекрасным и всё остальное.",
            example = "The brand's great phones create a halo effect: shoppers trust its headphones too.",
            exampleNative = "Отличные телефоны бренда создают halo effect: покупатели доверяют и его наушникам.",
            pos = "noun", semanticGroup = "selling_psychology",
            quizConflicts = listOf(35608L, 35609L),
            fillInBlankDistractors = listOf("placebo effect", "data breach", "power outage", "moral hazard", "conflict of interest", "trade deficit", "language barrier", "housing shortage", "food desert", "greenhouse effect", "conspiracy theory", "carbon footprint", "class action", "miscarriage of justice", "race condition")),

        // ── shopping_retail_analytics (5) ─────────────────────────────────

        WordEntity(id = 35611, setId = 356, languagePair = "en-ru", rarity = "RARE",
            original = "fine print", transliteration = "[ˈfaɪn ˈprɪnt]", translation = "мелкий шрифт (в договоре, рекламе)",
            definition = "The part of a contract with important details that few people bother to read.",
            definitionNative = "Важные условия в самом низу документа, которые мало кто дочитывает.",
            example = "The trial was free, but the fine print said they would charge me monthly.",
            exampleNative = "Пробный период был бесплатным, но fine print предупреждал, что платить придётся ежемесячно.",
            pos = "noun", semanticGroup = "selling_terms",
            fillInBlankDistractors = listOf("weather forecast", "eye chart", "sheet music", "photo album", "road sign", "horoscope", "crossword puzzle", "alarm clock", "dress code", "greeting card", "family tree", "nursery rhyme", "license plate", "weather map", "front door")),

        WordEntity(id = 35612, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "loss aversion", transliteration = "[ˈlɔs əˌvɜrʒən]", translation = "неприятие потерь",
            definition = "The urge to keep what you have rather than risk it for an equal gain.",
            definitionNative = "Страх лишиться своего сильнее, чем желание получить столько же.",
            example = "Losing \$10 upsets us more than finding \$10 pleases us: that's loss aversion.",
            exampleNative = "Пропажа 10 долларов огорчает нас сильнее, чем радует находка 10 долларов: это и есть loss aversion.",
            pos = "noun", semanticGroup = "selling_psychology",
            quizConflicts = listOf(35617L, 35620L),
            fillInBlankDistractors = listOf("homesickness", "stage fright", "claustrophobia", "jet lag", "sleep deprivation", "nepotism", "plagiarism", "procrastination", "culture shock", "insomnia", "sibling rivalry", "absenteeism", "cultural appropriation", "malnutrition", "small talk")),

        WordEntity(id = 35613, setId = 356, languagePair = "en-ru", rarity = "RARE",
            original = "retention", transliteration = "[riˈtɛnʃən]", translation = "удержание (клиентов)",
            definition = "Success at keeping the buyers you already have, so that they do not leave.",
            definitionNative = "Умение сделать так, чтобы прежние покупатели возвращались, а не уходили к другим.",
            example = "The gym's customer retention improved: far fewer members quit after a month.",
            exampleNative = "В спортзале улучшилось retention клиентов: после первого месяца уходило гораздо меньше людей.",
            pos = "noun", semanticGroup = "selling_business",
            quizConflicts = listOf(35614L),
            fillInBlankDistractors = listOf("taxation", "packaging", "gravity", "storage", "poverty", "bankruptcy", "unemployment", "recycling", "evolution", "transportation", "heritage", "manufacturing", "inflation", "vegetation", "construction")),

        WordEntity(id = 35614, setId = 356, languagePair = "en-ru", rarity = "RARE",
            original = "conversion rate", transliteration = "[kənˈvɜrʒən ˌreɪt]", translation = "коэффициент конверсии",
            definition = "The percentage of visitors who actually pay, out of everyone who came.",
            definitionNative = "Какая доля посетителей сайта не просто заглянула, а что-то купила.",
            example = "Only 2 of 100 visitors bought something, so our conversion rate is two percent.",
            exampleNative = "Из 100 посетителей что-то купили только двое, так что наш conversion rate — два процента.",
            pos = "noun", semanticGroup = "selling_business",
            quizConflicts = listOf(35613L),
            fillInBlankDistractors = listOf("exchange rate", "vacancy rate", "tax rate", "inflation rate", "unemployment rate", "birth rate", "crime rate", "heart rate", "death rate", "divorce rate", "literacy rate", "sales tax", "survival rate", "infection rate", "voter turnout")),

        WordEntity(id = 35615, setId = 356, languagePair = "en-ru", rarity = "RARE",
            original = "anchor pricing", transliteration = "[ˈæŋkər ˌpraɪsɪŋ]", translation = "якорное ценообразование",
            definition = "Showing a high number first so that the real one feels like a bargain.",
            definitionNative = "Приём: сначала показать высокую сумму, чтобы настоящая казалась выгодной.",
            example = "A crossed-out \$200 next to the real \$90 is classic anchor pricing.",
            exampleNative = "Зачёркнутые 200 долларов рядом с настоящими 90 — классическое anchor pricing.",
            pos = "noun", semanticGroup = "selling_prices",
            quizConflicts = listOf(35602L, 35605L, 35607L, 35618L),
            fillInBlankDistractors = listOf("bulk buying", "market research", "customer service", "product placement", "money laundering", "tax evasion", "insider trading", "online banking", "debt collection", "word of mouth", "jury selection", "shoplifting", "quality control", "home delivery", "identity theft")),

        // ── shopping_consumer_behavior (5) ────────────────────────────────

        WordEntity(id = 35616, setId = 356, languagePair = "en-ru", rarity = "RARE",
            original = "social proof", transliteration = "[ˈsoʊʃəl ˈpruf]", translation = "социальное доказательство",
            definition = "A sign that many other people already chose this thing, so it must be good.",
            definitionNative = "Отзывы, рейтинги и толпа довольных: раз взяли они, можно брать и мне.",
            example = "Ten thousand good reviews are strong social proof that the blender is worth buying.",
            exampleNative = "Десять тысяч хороших отзывов — убедительное social proof того, что блендер стоит купить.",
            pos = "noun", semanticGroup = "selling_psychology",
            quizConflicts = listOf(35605L, 35606L, 35608L),
            fillInBlankDistractors = listOf("common sense", "public transportation", "small talk", "sick pay", "spare change", "health insurance", "raw material", "tax relief", "staff training", "background noise", "first aid", "free will", "manual labor", "natural gas", "body language")),

        WordEntity(id = 35617, setId = 356, languagePair = "en-ru", rarity = "RARE",
            original = "choice paralysis", transliteration = "[ˈʧɔɪs pəˈræləsəs]", translation = "паралич выбора",
            definition = "Being unable to decide because there are simply too many options.",
            definitionNative = "Неспособность решиться и что-то взять, когда вариантов слишком много.",
            example = "Faced with forty kinds of jam, she got choice paralysis and bought nothing.",
            exampleNative = "При виде сорока сортов джема у неё случился choice paralysis, и она ничего не купила.",
            pos = "noun", semanticGroup = "selling_psychology",
            quizConflicts = listOf(35612L),
            fillInBlankDistractors = listOf("travel insurance", "legal advice", "hay fever", "jet lag", "sunburn", "frostbite", "maternity leave", "work experience", "financial aid", "jury duty", "junk mail", "medical advice", "home insurance", "parental leave", "overtime pay")),

        WordEntity(id = 35618, setId = 356, languagePair = "en-ru", rarity = "RARE",
            original = "dynamic pricing", transliteration = "[daɪˈnæmɪk ˈpraɪsɪŋ]", translation = "динамическое ценообразование",
            definition = "A system where the cost shifts hour by hour, based on demand.",
            definitionNative = "Когда утром просят одно, а в час пик — вдвое больше: всё решает спрос.",
            example = "With dynamic pricing, the same ride costs \$12 at noon and \$30 at midnight.",
            exampleNative = "При dynamic pricing одна и та же поездка стоит 12 долларов в полдень и 30 в полночь.",
            pos = "noun", semanticGroup = "selling_prices",
            quizConflicts = listOf(35604L, 35615L),
            fillInBlankDistractors = listOf("free delivery", "bulk buying", "online banking", "market research", "product placement", "quality control", "travel insurance", "carry-on luggage", "contactless payment", "tax relief", "air conditioning", "home insurance", "self-service", "sign language", "debt collection")),

        WordEntity(id = 35619, setId = 356, languagePair = "en-ru", rarity = "RARE",
            original = "cooling-off period", transliteration = "[ˈkulɪŋ ˌɔf ˈpɪriəd]", translation = "период охлаждения (срок для отказа от покупки)",
            definition = "A few days after a purchase when you can still change your mind and cancel.",
            definitionNative = "Несколько дней, когда ещё можно передумать и вернуть все деньги.",
            example = "You can still cancel the gym contract: the cooling-off period ends on Friday.",
            exampleNative = "Вы ещё можете расторгнуть договор со спортзалом: cooling-off period заканчивается в пятницу.",
            pos = "noun", semanticGroup = "selling_terms",
            fillInBlankDistractors = listOf("trade fair", "business trip", "breeding season", "hunger strike", "language course", "harvest season", "summer camp", "jail sentence", "rainy season", "film festival", "art exhibition", "hunting season", "soccer season", "school year", "trade embargo")),

        WordEntity(id = 35620, setId = 356, languagePair = "en-ru", rarity = "RARE",
            original = "scarcity", transliteration = "[ˈskɛrsəti]", translation = "дефицит (нехватка как маркетинговый приём)",
            definition = "A shortage, real or invented, that makes buyers hurry.",
            definitionNative = "Когда товара почти не осталось (или нам так внушают) и все торопятся его взять.",
            example = "The label 'only two left' creates a feeling of scarcity and hurries buyers.",
            exampleNative = "Надпись «осталось всего две штуки» создаёт ощущение scarcity и подгоняет покупателей.",
            pos = "noun", semanticGroup = "selling_psychology",
            quizConflicts = listOf(35604L, 35605L, 35606L, 35612L),
            fillInBlankDistractors = listOf("abundance", "generosity", "boredom", "calm", "privacy", "nostalgia", "equality", "friendship", "gratitude", "justice", "laziness", "pride", "comfort", "relaxation", "indifference")),

        // ── shopping_premium (5) ──────────────────────────────────────────

        WordEntity(id = 35621, setId = 356, languagePair = "en-ru", rarity = "RARE",
            original = "abandoned cart", transliteration = "[əˈbændənd ˈkɑrt]", translation = "брошенная корзина",
            definition = "Goods picked on a website by someone who left without paying.",
            definitionNative = "Товары, которые посетитель сайта выбрал, но так и не оплатил.",
            example = "He picked three shirts online but never paid: one more abandoned cart.",
            exampleNative = "Он выбрал на сайте три рубашки, но так и не заплатил: ещё одна abandoned cart.",
            pos = "noun", semanticGroup = "selling_business",
            fillInBlankDistractors = listOf("lost package", "late delivery", "faulty item", "gift certificate", "wrong address", "product review", "price tag", "job application", "burglar alarm", "power outage", "cash refund", "traffic jam", "shopping mall", "price war", "home delivery")),

        WordEntity(id = 35622, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "upsell", transliteration = "[ˈʌpˌsɛl]", translation = "уговорить на более дорогой вариант",
            definition = "To talk a buyer into a pricier version of the same thing.",
            definitionNative = "Подтолкнуть покупателя взять модель покруче, чтобы он заплатил больше.",
            example = "I came for a basic phone, but the salesman managed to upsell me.",
            exampleNative = "Я пришёл за простым телефоном, но продавец сумел меня upsell.",
            pos = "verb", semanticGroup = "selling_tactics",
            fillInBlankDistractors = listOf("extradite", "impeach", "impersonate", "outlive", "baptize", "evict", "deport", "reimburse", "nominate", "sue", "acquit", "inherit", "disenfranchise", "interrogate", "exile"),
            quizConflicts = listOf(35607L, 35623L, 35624L, 35625L)),

        WordEntity(id = 35623, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "cross-sell", transliteration = "[ˈkrɔsˌsɛl]", translation = "предлагать сопутствующий товар",
            definition = "To offer an extra item that goes with what the buyer already chose.",
            definitionNative = "Советовать к уже выбранной вещи что-то ещё — скажем, чехол к телефону.",
            example = "The cashier loves to cross-sell: buy boots, and she'll suggest shoe polish.",
            exampleNative = "Кассирша обожает cross-sell: купишь ботинки — она посоветует крем для обуви.",
            pos = "verb", semanticGroup = "selling_tactics",
            quizConflicts = listOf(35622L, 35624L, 35625L),
            fillInBlankDistractors = listOf("procrastinate", "hibernate", "eavesdrop", "meditate", "litigate", "emigrate", "abstain", "daydream", "abscond", "hallucinate", "plagiarize", "migrate", "testify", "reminisce", "persevere")),

        WordEntity(id = 35624, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "entice", transliteration = "[ɪnˈtaɪs]", translation = "заманивать, соблазнять",
            definition = "To make someone want to come in or buy by offering something pleasant.",
            definitionNative = "Приятным запахом, подарком или скидкой пробуждать желание зайти и купить.",
            example = "Bakeries use the smell of fresh bread to entice people inside.",
            exampleNative = "Пекарни используют запах свежего хлеба, чтобы entice людей внутрь.",
            pos = "verb", semanticGroup = "selling_tactics",
            quizConflicts = listOf(35622L, 35623L, 35625L),
            fillInBlankDistractors = listOf("evict", "banish", "impeach", "acquit", "extradite", "outlive", "interrogate", "subpoena", "castigate", "impersonate", "reimburse", "indict", "exonerate", "discredit", "disenfranchise")),

        WordEntity(id = 35625, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "lure", transliteration = "[lʊr]", translation = "приманивать",
            definition = "To draw someone in with something tempting, often into a trap.",
            definitionNative = "Завлекать обещанием чего-то вкусного или ценного, порой прямо в ловушку.",
            example = "The toy store put a giant robot by the door to lure kids.",
            exampleNative = "Магазин игрушек поставил у входа огромного робота, чтобы lure детей.",
            pos = "verb", semanticGroup = "selling_tactics",
            fillInBlankDistractors = listOf("outlive", "disenfranchise", "exonerate", "indict", "acquit", "reimburse", "deport", "impeach", "exile", "denounce", "illustrate", "extradite", "vindicate", "subpoena", "evict"),
            quizConflicts = listOf(35605L, 35607L, 35622L, 35623L, 35624L)),
    )
}
