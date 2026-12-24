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
            description = "Углублённый уровень: интернет-торговля, цепочки поставок, поведение покупателей",
            languagePair = "en-ru",
            topic = "Шоппинг и покупки", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ═══════════════════════════════════════════════════════════════════
        // Set 356 — L4, EPIC + LEGENDARY
        // ═══════════════════════════════════════════════════════════════════

        // ── shopping_ecommerce (5) ────────────────────────────────────────

        WordEntity(id = 35601, setId = 356, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "checkout funnel", transliteration = "[ˈʧɛˌkaʊt ˈfənəl]", translation = "воронка оформления заказа",
            definition = "The narrowing path of pages a buyer goes through before paying online.",
            definitionNative = "Цепочка страниц перед онлайн-оплатой: на каждом шаге часть покупателей уходит.",
            example = "The checkout funnel narrows at every step: basket, address, payment, and fewer buyers each time.",
            exampleNative = "На каждом шаге checkout funnel сужается: корзина, адрес, оплата — и покупателей каждый раз меньше.",
            pos = "noun", semanticGroup = "shopping_ecommerce", fillInBlankExclusions = listOf(35602L, 35603L, 35604L, 35605L),
            fillInBlankDistractors = listOf("loading bay", "gift voucher", "price tag", "shop window", "returns desk", "sales assistant", "fitting room", "loyalty card", "product review", "delivery van", "barcode scanner", "exchange rate", "car park", "tax refund", "warehouse roof", "shopping bag", "cash machine"),
            quizConflicts = listOf(35603L, 35605L)),

        WordEntity(id = 35602, setId = 356, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "abandoned cart", transliteration = "[əˈbændənd kɑrt]", translation = "брошенная корзина",
            definition = "A digital basket the visitor filled but left without paying anything.",
            definitionNative = "Товары, которые посетитель сайта выбрал, но так и не оплатил.",
            example = "Three shirts chosen, nothing paid for: the shop's software logged another abandoned cart.",
            exampleNative = "Три рубашки выбраны, ничего не оплачено: программа магазина отметила ещё одну abandoned cart.",
            pos = "noun", semanticGroup = "shopping_ecommerce", fillInBlankExclusions = listOf(35605L),
            fillInBlankDistractors = listOf("refund request", "late delivery", "product review", "lost parcel", "gift voucher", "wrong address", "stock shortage", "customer complaint", "price match", "positive review", "home delivery", "faulty item", "cash refund", "staff absence", "burglar alarm", "power cut", "job application"),
            quizConflicts = listOf(35609L)),

        WordEntity(id = 35603, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "conversion rate", transliteration = "[kənˈvərʒən reɪt]", translation = "коэффициент конверсии",
            definition = "The percent of visitors who actually pay, out of everyone who came.",
            definitionNative = "Процент посетителей, которые реально платят, из всех зашедших на сайт.",
            example = "Of a hundred visitors only two bought something, so the site's conversion rate was two per cent.",
            exampleNative = "Из ста посетителей что-то купили только двое, так что conversion rate сайта составил два процента.",
            pos = "noun", semanticGroup = "shopping_ecommerce", fillInBlankExclusions = listOf(35601L, 35602L, 35604L, 35605L, 35607L, 35612L, 35614L),
            fillInBlankDistractors = listOf("exchange rate", "interest rate", "tax rate", "inflation rate", "unemployment rate", "delivery charge", "sales tax", "birth rate", "crime rate", "heart rate", "death rate", "divorce rate", "literacy rate", "pass rate", "survival rate", "voter turnout", "infection rate"),
            quizConflicts = listOf(35601L, 35612L)),

        WordEntity(id = 35604, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "fulfilment centre", transliteration = "[fʊlˈfɪlmənt ˈsɛntər]", translation = "центр обработки заказов (фулфилмент-центр)",
            definition = "A huge warehouse where staff pick, pack and ship online orders all day.",
            definitionNative = "Огромное помещение, где целый день собирают, пакуют и отправляют интернет-покупки.",
            example = "At the fulfilment centre, hundreds of workers pick, pack and post online orders day and night.",
            exampleNative = "В fulfilment centre сотни работников днём и ночью собирают, пакуют и отправляют онлайн-заказы.",
            pos = "noun", semanticGroup = "shopping_ecommerce", fillInBlankExclusions = listOf(35601L, 35602L, 35603L, 35605L, 35606L),
            fillInBlankDistractors = listOf("charity shop", "call centre", "garden centre", "car showroom", "antique shop", "auction house", "fitting room", "petrol station", "tourist office", "lost property office", "job centre", "leisure centre", "fish market", "press office", "travel agency", "beauty salon", "police station"),
            quizConflicts = listOf(35610L, 35606L)),

        WordEntity(id = 35605, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "e-commerce platform", transliteration = "[i ˈkɑmərs ˈplætˌfɔrm]", translation = "платформа электронной коммерции",
            definition = "Software that lets a business build a web shop and sell to anyone online.",
            definitionNative = "Программа, с помощью которой бизнес открывает интернет-магазин и продаёт товары кому угодно.",
            example = "Instead of hiring programmers, the artist opened her web shop on a ready-made e-commerce platform.",
            exampleNative = "Вместо того чтобы нанимать программистов, художница открыла свой интернет-магазин на готовой e-commerce platform.",
            pos = "noun", semanticGroup = "shopping_ecommerce", fillInBlankExclusions = listOf(35601L, 35602L, 35603L, 35604L),
            fillInBlankDistractors = listOf("loyalty scheme", "price list", "payment terminal", "cash register", "display stand", "barcode scanner", "gift card", "business card", "delivery van", "price tag", "sales pitch", "conveyor belt", "shopping trolley", "packing crate", "photo album", "video game", "shopping list"),
            quizConflicts = listOf(35601L)),

        // ── shopping_supply_chain (5) ─────────────────────────────────────

        WordEntity(id = 35606, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "distributor", transliteration = "[dɪˈstrɪbjətər]", translation = "дистрибьютор (оптовый посредник)",
            definition = "A company that buys in bulk from a maker and resells to many shops.",
            definitionNative = "Компания, которая берёт товар у производителя большими партиями и перепродаёт магазинам.",
            example = "Our bike shop never deals with the factory directly; a distributor supplies us and forty others.",
            exampleNative = "Наш веломагазин никогда не работает с заводом напрямую: distributor снабжает нас и ещё сорок других.",
            pos = "noun", semanticGroup = "shopping_supply_chain", fillInBlankExclusions = listOf(35604L, 35607L, 35609L, 35610L),
            fillInBlankDistractors = listOf("cashier", "shop assistant", "shoplifter", "mystery shopper", "window cleaner", "security guard", "customs officer", "mechanic", "referee", "cyclist", "landlord", "babysitter", "pickpocket", "tailor", "recruiter", "bank clerk", "postman", "lifeguard"),
            quizConflicts = listOf(35610L, 35604L)),

        WordEntity(id = 35607, setId = 356, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "inventory turnover", transliteration = "[ˈɪnvənˌtɔri ˈtərˌnoʊvər]", translation = "оборачиваемость запасов",
            definition = "The number of times a shop sells out and refills its stock in a year.",
            definitionNative = "Число, которое показывает, сколько раз за год магазин распродаёт и обновляет весь товар.",
            example = "The shop sells all its stock and refills the shelves monthly, so inventory turnover is high.",
            exampleNative = "Каждый месяц магазин распродаёт весь товар и заново заполняет полки, поэтому inventory turnover высокая.",
            pos = "noun", semanticGroup = "shopping_supply_chain", fillInBlankExclusions = listOf(35606L, 35609L, 35610L),
            fillInBlankDistractors = listOf("staff absence", "consumer debt", "import duty", "credit risk", "office rent", "tax evasion", "wage inflation", "market volatility", "youth unemployment", "household debt", "water pressure", "population density", "air pollution", "voter turnout", "staff sickness", "blood pressure", "air humidity"),
            quizConflicts = listOf(35608L, 35613L)),

        WordEntity(id = 35608, setId = 356, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "just-in-time", transliteration = "[ʤəst ɪn taɪm]", translation = "точно в срок (поставка под спрос)",
            definition = "Arriving exactly when needed, so that nothing waits in a warehouse.",
            definitionNative = "Привезённый ровно тогда, когда понадобился, — чтобы ничего не лежало на складе.",
            example = "With just-in-time deliveries, the parts arrive the very hour they are needed, never earlier.",
            exampleNative = "При just-in-time поставках детали приходят в тот самый час, когда они нужны, и никогда раньше.",
            pos = "adjective", semanticGroup = "shopping_supply_chain",
            quizConflicts = listOf(35609L, 35607L),
            fillInBlankDistractors = listOf("overdue", "unscheduled", "seasonal", "duty-free", "second-hand", "tax-free", "illegal", "one-off", "unpaid", "half-empty", "careless", "unreliable", "old-fashioned", "haphazard", "long-delayed", "misdirected")),

        WordEntity(id = 35609, setId = 356, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "backorder", transliteration = "[ˈbækˌɔrdər]", translation = "заказ на отсутствующий товар (с поставкой позже)",
            definition = "A purchase placed for a sold-out item that the shop will mail later.",
            definitionNative = "Покупка вещи, которой сейчас нет в наличии: её пришлют, когда привезут.",
            example = "Those boots are sold out, so mine are on backorder until the factory makes more.",
            exampleNative = "Те ботинки распроданы, поэтому мои идут по backorder, пока фабрика не сошьёт ещё.",
            pos = "noun", semanticGroup = "shopping_supply_chain", fillInBlankExclusions = listOf(35606L, 35607L, 35610L),
            quizConflicts = listOf(35608L, 35602L),
            fillInBlankDistractors = listOf("trial", "credit", "commission", "lease", "expenses", "strike", "fire", "holiday", "duty", "parole", "tour", "probation", "guard", "patrol", "autopilot", "film", "tiptoe")),

        WordEntity(id = 35610, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "procurement", transliteration = "[proʊˈkjʊrmənt]", translation = "закупки (корпоративные)",
            definition = "All the work of finding suppliers and buying goods for a big company.",
            definitionNative = "Вся работа в большой компании по поиску поставщиков и приобретению нужных товаров.",
            example = "She works in procurement, so she finds suppliers and negotiates prices for the whole hospital.",
            exampleNative = "Она работает в procurement, поэтому ищет поставщиков и договаривается о ценах для всей больницы.",
            pos = "noun", semanticGroup = "shopping_supply_chain", fillInBlankExclusions = listOf(35606L, 35607L, 35609L),
            fillInBlankDistractors = listOf("advertising", "recruitment", "customer service", "public relations", "market research", "insurance", "publishing", "nursing", "journalism", "tourism", "forestry", "surgery", "television", "politics", "translation", "childcare", "law enforcement"),
            quizConflicts = listOf(35604L, 35606L)),

        // ── shopping_retail_analytics (5) ─────────────────────────────────

        WordEntity(id = 35611, setId = 356, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "basket analysis", transliteration = "[ˈbæskət əˈnæləsɪs]", translation = "анализ покупательской корзины",
            definition = "A study of which goods people tend to buy together in one shopping trip.",
            definitionNative = "Изучение того, какие товары люди чаще всего берут вместе за один поход в магазин.",
            example = "The supermarket's basket analysis showed that people who buy pasta usually pick up tomato sauce too.",
            exampleNative = "Проведённый супермаркетом basket analysis показал, что те, кто покупает макароны, обычно берут и томатный соус.",
            pos = "noun", semanticGroup = "shopping_retail_analytics", fillInBlankExclusions = listOf(35612L, 35613L, 35614L, 35615L),
            fillInBlankDistractors = listOf("price list", "window display", "health inspection", "refund policy", "stock delivery", "staff rota", "loading bay", "tax return", "fire alarm", "power cut", "delivery van", "car park", "insurance policy", "fire drill", "safety check", "spending limit", "name badge"),
            quizConflicts = listOf(35614L, 35615L)),

        WordEntity(id = 35612, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "customer lifetime value", transliteration = "[ˈkəstəmər ˈlaɪfˌtaɪm ˈvælju]", translation = "пожизненная ценность клиента",
            definition = "The total cash one buyer is expected to spend with a brand over the years.",
            definitionNative = "Общая сумма, которую один покупатель оставит у бренда за все годы.",
            example = "For a café, a daily regular has a far higher customer lifetime value than a passing tourist.",
            exampleNative = "Для кафе у ежедневного завсегдатая customer lifetime value намного выше, чем у случайного туриста.",
            pos = "noun", semanticGroup = "shopping_retail_analytics", fillInBlankExclusions = listOf(35603L, 35607L, 35611L, 35613L, 35614L, 35615L),
            fillInBlankDistractors = listOf("wholesale price", "delivery charge", "market share", "production cost", "stock level", "exchange rate", "import duty", "interest rate", "opening price", "tax rate", "staff turnover", "crime rate", "population density", "alcohol content", "boiling point", "birth rate", "failure rate"),
            quizConflicts = listOf(35617L, 35603L)),

        WordEntity(id = 35613, setId = 356, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "shrinkage rate", transliteration = "[ˈʃrɪŋkɪdʒ reɪt]", translation = "уровень товарных потерь (в магазине)",
            definition = "Share of stock lost to theft, damage or paperwork errors over a period.",
            definitionNative = "Доля запасов, пропавших из-за краж, порчи или ошибок учёта.",
            example = "After the shop put alarm tags on clothes, thefts fell and so did its shrinkage rate.",
            exampleNative = "После того как магазин повесил на одежду датчики, краж стало меньше, снизился и его shrinkage rate.",
            pos = "noun", semanticGroup = "shopping_retail_analytics", fillInBlankExclusions = listOf(35611L, 35612L, 35614L, 35615L),
            fillInBlankDistractors = listOf("interest rate", "exchange rate", "tax rate", "delivery charge", "heating bill", "occupancy rate", "wage rate", "birth rate", "inflation rate", "literacy rate", "unemployment rate", "divorce rate", "pass rate", "response time", "ground rent", "water pressure", "room temperature"),
            quizConflicts = listOf(35607L)),

        WordEntity(id = 35614, setId = 356, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dwell time", transliteration = "[dwɛl taɪm]", translation = "время пребывания (в магазине, у товара)",
            definition = "The number of minutes a shopper lingers in front of a product or display.",
            definitionNative = "Количество минут, которые покупатель проводит у полки или витрины.",
            example = "Slow music kept shoppers browsing longer, and the average dwell time rose by five minutes.",
            exampleNative = "Под медленную музыку покупатели дольше разглядывали товары, и среднее dwell time выросло на пять минут.",
            pos = "noun", semanticGroup = "shopping_retail_analytics", fillInBlankExclusions = listOf(35611L, 35612L, 35613L, 35615L),
            fillInBlankDistractors = listOf("delivery time", "response time", "journey time", "reaction time", "flight time", "cooking time", "lunch break", "phone call", "bus ride", "working day", "commute", "bedtime", "school run", "coffee break", "job interview", "football match", "train delay"),
            quizConflicts = listOf(35611L, 35615L)),

        WordEntity(id = 35615, setId = 356, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "heat map", transliteration = "[hit mæp]", translation = "тепловая карта (зон активности покупателей)",
            definition = "A coloured picture of a shop floor that shows the busiest spots in red.",
            definitionNative = "Цветной план магазина, на котором самые посещаемые места отмечены красным.",
            example = "On the shop's heat map, busy aisles glow red and the empty corner stays blue.",
            exampleNative = "На heat map магазина оживлённые ряды светятся красным, а пустой угол остаётся синим.",
            pos = "noun", semanticGroup = "shopping_retail_analytics", fillInBlankExclusions = listOf(35611L, 35612L, 35613L, 35614L),
            fillInBlankDistractors = listOf("price tag", "receipt", "loyalty card", "staff rota", "order form", "price list", "shop sign", "name badge", "delivery van", "carrier bag", "front door", "business card", "gift voucher", "barcode", "shopping list", "till roll", "tax return"),
            quizConflicts = listOf(35611L, 35614L)),

        // ── shopping_consumer_behavior (5) ────────────────────────────────

        WordEntity(id = 35616, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "impulse buying", transliteration = "[ˈɪmpəls ˈbaɪɪŋ]", translation = "импульсивные покупки",
            definition = "The habit of grabbing things on a sudden whim with no real plan.",
            definitionNative = "Привычка хватать вещи по внезапному порыву, без всякого плана.",
            example = "Sweets beside the till encourage impulse buying: you grab a bar without planning to.",
            exampleNative = "Сладости у кассы подталкивают к impulse buying: хватаешь батончик, хотя и не собирался.",
            pos = "noun", semanticGroup = "shopping_consumer_behavior", fillInBlankExclusions = listOf(35617L, 35618L, 35619L, 35620L),
            fillInBlankDistractors = listOf("haggling", "window shopping", "bulk buying", "comparison shopping", "bargaining", "careful budgeting", "online banking", "price fixing", "recycling", "healthy eating", "debt collection", "tax evasion", "fair trade", "money laundering", "product testing", "home cooking", "charity work"),
            quizConflicts = listOf(35619L, 35620L)),

        WordEntity(id = 35617, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "brand loyalty", transliteration = "[brænd ˈlɔɪəlti]", translation = "приверженность бренду",
            definition = "A buyer's lasting habit of choosing one maker over all the rivals.",
            definitionNative = "Стойкая привычка покупать у одного и того же производителя, а не у его конкурентов.",
            example = "Grandpa's brand loyalty is famous: for forty years he has bought only Nordhill boots.",
            exampleNative = "Дедушкина brand loyalty всем известна: уже сорок лет он покупает только ботинки «Нордхилл».",
            pos = "noun", semanticGroup = "shopping_consumer_behavior", fillInBlankExclusions = listOf(35616L, 35618L, 35619L, 35620L),
            fillInBlankDistractors = listOf("bank balance", "market research", "credit limit", "sales pitch", "customer service", "profit margin", "business plan", "tax bill", "debt collection", "job interview", "gift shop", "stage fright", "homesickness", "seasickness", "fear of flying", "sweet tooth", "eyesight"),
            quizConflicts = listOf(35622L, 35612L, 35620L)),

        WordEntity(id = 35618, setId = 356, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "anchor pricing", transliteration = "[ˈæŋkər ˈpraɪsɪŋ]", translation = "якорное ценообразование",
            definition = "Showing a high number first so that the real one feels like a bargain.",
            definitionNative = "Приём: сначала показать высокую сумму, чтобы настоящая казалась выгодной.",
            example = "The crossed-out £200 beside the real £90 is anchor pricing: ninety now looks like a bargain.",
            exampleNative = "Зачёркнутые 200 фунтов рядом с настоящими 90 — это anchor pricing: теперь девяносто кажутся выгодной ценой.",
            pos = "noun", semanticGroup = "shopping_consumer_behavior", fillInBlankExclusions = listOf(35616L, 35617L, 35619L, 35620L),
            fillInBlankDistractors = listOf("bulk buying", "free delivery", "market research", "customer service", "product placement", "stock control", "debt collection", "contactless payment", "money laundering", "insider trading", "tax evasion", "online banking", "cash flow", "fair trade", "word of mouth", "self-service", "quality control", "shoplifting"),
            quizConflicts = listOf(35619L)),

        WordEntity(id = 35619, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "decoy effect", transliteration = "[ˈdiˌkɔɪ ɪˈfɛkt]", translation = "эффект приманки",
            definition = "A trick where a useless third option pushes you towards the pricier one.",
            definitionNative = "Приём, когда бесполезный третий вариант подталкивает взять тот, что дороже.",
            example = "Nobody wants the medium popcorn; it uses the decoy effect to sell the large one.",
            exampleNative = "Средний попкорн никому не нужен: он с помощью decoy effect продаёт большой.",
            pos = "noun", semanticGroup = "shopping_consumer_behavior", fillInBlankExclusions = listOf(35616L, 35617L, 35618L, 35620L),
            fillInBlankDistractors = listOf("placebo effect", "domino effect", "greenhouse effect", "butterfly effect", "side effect", "sound effect", "ripple effect", "snowball effect", "supply chain", "exchange rate", "profit margin", "returns policy", "loading bay", "barcode scanner", "cash machine", "tax refund", "minimum wage"),
            quizConflicts = listOf(35616L, 35618L, 35620L)),

        WordEntity(id = 35620, setId = 356, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bandwagon effect", transliteration = "[ˈbændˌwæɡən ɪˈfɛkt]", translation = "эффект присоединения к большинству (эффект толпы)",
            definition = "The pull people feel toward something just because everyone else is choosing it.",
            definitionNative = "Тяга людей к чему-то только потому, что все остальные тоже это выбирают.",
            example = "He bought the gadget only because everyone else had one: the bandwagon effect in action.",
            exampleNative = "Этот гаджет он купил только потому, что он был у всех остальных: bandwagon effect в действии.",
            pos = "noun", semanticGroup = "shopping_consumer_behavior", fillInBlankExclusions = listOf(35616L, 35617L, 35618L, 35619L),
            fillInBlankDistractors = listOf("placebo effect", "greenhouse effect", "butterfly effect", "side effect", "sound effect", "cooling effect", "supply chain", "price war", "black market", "returns policy", "loyalty scheme", "food chain", "minimum wage", "exchange rate", "tax refund", "generation gap", "quality control"),
            quizConflicts = listOf(35616L, 35617L, 35619L)),

        // ── shopping_premium (5) ──────────────────────────────────────────

        WordEntity(id = 35621, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "luxury good", transliteration = "[ˈləkʃəri ɡʊd]", translation = "предмет роскоши",
            definition = "A pricey thing chosen for status and pleasure rather than daily need.",
            definitionNative = "Дорогая вещь, выбранная ради статуса и удовольствия, а не повседневной нужды.",
            example = "A diamond watch is a luxury good: people buy it for status, not to tell the time.",
            exampleNative = "Часы с бриллиантами — это luxury good: их покупают ради статуса, а не чтобы узнавать время.",
            pos = "noun", semanticGroup = "shopping_premium", fillInBlankExclusions = listOf(35622L, 35623L, 35625L),
            fillInBlankDistractors = listOf("basic necessity", "household appliance", "raw material", "free sample", "faulty product", "spare part", "perishable item", "loss leader", "bulk order", "disposable item", "medical device", "kitchen gadget", "cleaning product", "dairy product", "building material", "legal requirement", "fire hazard", "tax refund"),
            quizConflicts = listOf(35624L, 35622L, 35623L)),

        WordEntity(id = 35622, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "designer label", transliteration = "[dɪˈzaɪnər ˈleɪbəl]", translation = "дизайнерская марка (известного модельера)",
            definition = "A famous fashion name that people pay much more to have on their clothes.",
            definitionNative = "Громкое имя в мире стиля, ради которого за одежду платят гораздо дороже.",
            example = "The coat has a designer label from Paris, so it costs ten times more than usual.",
            exampleNative = "На пальто парижская designer label, поэтому оно стоит в десять раз дороже обычного.",
            pos = "noun", semanticGroup = "shopping_premium", fillInBlankExclusions = listOf(35621L, 35623L, 35625L),
            fillInBlankDistractors = listOf("security tag", "size chart", "washing symbol", "paper receipt", "plastic hanger", "spare button", "name tag", "broken zip", "coffee stain", "missing button", "loose thread", "barcode", "torn pocket", "safety pin", "lipstick mark", "moth hole", "bus ticket"),
            quizConflicts = listOf(35624L, 35617L, 35621L, 35623L)),

        WordEntity(id = 35623, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "limited edition", transliteration = "[ˈlɪmətəd ɪˈdɪʃən]", translation = "ограниченная серия",
            definition = "A small batch of items made only once, after which no more are produced.",
            definitionNative = "Маленькая партия вещей, выпущенная единожды, после чего их больше не делают.",
            example = "This print is a limited edition: only fifty were made, and no more will follow.",
            exampleNative = "Эта гравюра — limited edition: сделали всего пятьдесят штук, и больше не будет.",
            pos = "noun", semanticGroup = "shopping_premium", fillInBlankExclusions = listOf(35621L, 35622L, 35625L),
            quizConflicts = listOf(35624L, 35621L, 35622L),
            fillInBlankDistractors = listOf("gift voucher", "faulty product", "loss leader", "bulk purchase", "standard product", "global bestseller", "raw material", "household name", "trade fair", "shop window", "delivery note", "price tag", "daily newspaper", "cash refund", "loyalty card", "disposable item")),

        WordEntity(id = 35624, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "bespoke", transliteration = "[bɪˈspoʊk]", translation = "сшитый на заказ (по индивидуальной мерке)",
            definition = "Made one-off for a single client, exactly to their measurements and taste.",
            definitionNative = "Созданный в единственном экземпляре — точно под фигуру и вкус одного клиента.",
            example = "The tailor measured him three times to make a bespoke suit that fits nobody else.",
            exampleNative = "Портной трижды снял с него мерки, чтобы сшить bespoke костюм, который больше никому не подойдёт.",
            pos = "adjective", semanticGroup = "shopping_premium",
            quizConflicts = listOf(35621L, 35622L, 35623L),
            fillInBlankDistractors = listOf("ready-made", "second-hand", "mass-produced", "shop-bought", "factory-made", "hired", "discounted", "borrowed", "worn-out", "stolen", "disposable", "moth-eaten", "faded", "threadbare", "counterfeit", "stained")),

        WordEntity(id = 35625, setId = 356, languagePair = "en-ru", rarity = "EPIC",
            original = "concierge service", transliteration = "[kɑnsiˈɛrʒ ˈsərvəs]", translation = "консьерж-сервис (персональное обслуживание)",
            definition = "Round-the-clock help that arranges anything a wealthy client asks for.",
            definitionNative = "Круглосуточная помощь, где выполнят любую просьбу состоятельного клиента.",
            example = "At midnight the hotel's concierge service found us opera tickets, flowers and a private chef.",
            exampleNative = "В полночь concierge service отеля нашёл нам билеты в оперу, цветы и личного повара.",
            pos = "noun", semanticGroup = "shopping_premium", fillInBlankExclusions = listOf(35621L, 35622L, 35623L),
            fillInBlankDistractors = listOf("laundry service", "cleaning service", "shuttle bus", "breakfast menu", "swimming pool", "fitness centre", "wake-up call", "fire alarm", "car park", "dress code", "burglar alarm", "revolving door", "guest list", "heating system", "price list", "roof terrace", "dining room")),
    )
}
