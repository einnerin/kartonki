package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Шоппинг и покупки (level 5, носитель языка).
 *
 * Set 357: «Шоппинг и покупки» — экспертная лексика на стыке маркетинга,
 * потребительского права и международной торговли: brand equity, consumer
 * protection, behavioral economics, business strategy, global trade.
 * (L5 / EPIC + LEGENDARY).
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY — два смежных уровня шкалы,
 * EPIC преобладает (узкоспециальная терминология бизнес-стратегии и права).
 *
 * Дополняет уже существующие сеты темы «Шоппинг и покупки»:
 *   - Set 348 (WordDataEnglishShoppingL1L2L3.kt) — L1, COMMON+UNCOMMON, базовая
 *                                                 лексика магазинов и оплаты.
 *   - Set 349 (WordDataEnglishShoppingL1L2L3.kt) — L2, UNCOMMON+RARE, бренды,
 *                                                 скидки, гарантии, онлайн-заказы.
 *   - Set 350 (WordDataEnglishShoppingL1L2L3.kt) — L3, RARE+EPIC, маркетинг,
 *                                                 лояльность, поведенческая экономика.
 *   - Set 356 (WordDataEnglishShoppingL4.kt)     — L4, RARE+EPIC, идёт параллельно.
 *
 * Слова setId=357 не пересекаются с setId=348/349/350. Кросс-топиковые
 * пересечения (consumer/equity/bias/cognitive/tariff/embargo с "Бизнес/
 * Политика/Право/Наука") допустимы по политике 2026-04-20.
 *
 * Все original — многословные термины (кроме `tariff`, `embargo`, `salience`,
 * `disintermediation`), что естественно для C2-уровня деловой лексики.
 *
 * isFillInBlankSafe = false — многословные термины часто дают form mismatch
 * или generic example; пометка снимает их с рассмотрения в FILL_IN_BLANK
 * до отдельного pipeline-прохода.
 *
 * SemanticGroups (5 × 5):
 *   shopping_brand_equity     — brand equity, share of voice, halo effect, top-of-mind, salience
 *   shopping_consumer_law     — consumer protection act, liability waiver, statutory right, recall notice, class action
 *   shopping_marketing_psych  — cognitive bias, loss aversion, social proof, reciprocity rule, choice paralysis
 *   shopping_strategy         — competitive positioning, blue ocean strategy, vertical integration, disintermediation, dynamic pricing
 *   shopping_global_trade     — tariff, customs duty, harmonized code, free trade agreement, embargo
 *
 * Word IDs: 35701..35725 (setId × 100 + position).
 */
object WordDataEnglishShoppingL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 357, name = "Шоппинг и покупки",
            description = "Уровень носителя: бизнес-стратегия, права потребителей, психология маркетинга",
            languagePair = "en-ru",
            topic = "Шоппинг и покупки", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── shopping_brand_equity (5) ─────────────────────────────────────

        WordEntity(id = 35701, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "brand equity", transliteration = "[brænd ˈɛkwəti]", translation = "капитал бренда",
            definition = "The extra value a familiar name adds to an otherwise plain product.",
            definitionNative = "Дополнительная ценность, которую узнаваемое имя добавляет обычному товару.",
            example = "Thanks to brand equity, people pay double for a plain T-shirt with that logo.",
            exampleNative = "Благодаря brand equity люди платят вдвое больше за простую футболку с этим логотипом.",
            pos = "noun", semanticGroup = "shopping_brand_equity", fillInBlankExclusions = listOf(35702L, 35703L, 35705L),
            fillInBlankDistractors = listOf("bulk buying", "free delivery", "stock control", "price competition", "tax relief", "cash flow", "online banking", "staff training", "data protection", "debt collection", "self-service", "public transport", "home insurance", "government aid", "crop rotation", "work experience", "recycling"),
            quizConflicts = listOf(35716L, 35702L, 35703L, 35704L, 35705L)),

        WordEntity(id = 35702, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "share of voice", transliteration = "[ʃɛr əv vɔɪs]", translation = "доля голоса (доля рекламного шума)",
            definition = "The portion of all advertising in a market that belongs to one company.",
            definitionNative = "Часть всех объявлений и роликов на рынке, которая приходится на одну фирму.",
            example = "Half of all coffee adverts are ours, so our share of voice is fifty per cent.",
            exampleNative = "Половина всей рекламы кофе — наша, поэтому share of voice у нас составляет пятьдесят процентов.",
            pos = "noun", semanticGroup = "shopping_brand_equity", fillInBlankExclusions = listOf(35701L, 35703L, 35705L),
            fillInBlankDistractors = listOf("rate of return", "margin of error", "rate of inflation", "cost of labour", "sales tax", "import duty", "service charge", "tax rate", "interest rate", "exchange rate", "occupancy rate", "failure rate", "pass rate", "staff turnover", "unemployment rate", "attendance rate", "delivery charge"),
            quizConflicts = listOf(35704L, 35705L, 35701L)),

        WordEntity(id = 35703, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "halo effect", transliteration = "[ˈheɪloʊ ɪˈfɛkt]", translation = "эффект ореола (гало-эффект)",
            definition = "The tendency to assume that everything is great because one thing is.",
            definitionNative = "Склонность из-за одного хорошего качества считать прекрасным и всё остальное.",
            example = "His charming smile creates a halo effect: everyone assumes he is honest and clever too.",
            exampleNative = "Обаятельная улыбка создаёт ему halo effect: все думают, что он ещё и честный, и умный.",
            pos = "noun", semanticGroup = "shopping_brand_equity", fillInBlankExclusions = listOf(35701L, 35702L, 35705L, 35713L),
            quizConflicts = listOf(35713L, 35701L, 35711L),
            fillInBlankDistractors = listOf("placebo effect", "greenhouse effect", "sound effect", "language barrier", "conflict of interest", "price war", "skills gap", "vicious circle", "legal problem", "power vacuum", "housing shortage", "trade deficit", "budget surplus", "traffic jam", "job vacancy")),

        WordEntity(id = 35704, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "top-of-mind", transliteration = "[tɑp əv maɪnd]", translation = "сразу всплывающий в памяти (о бренде)",
            definition = "Remembered before all others when people think of a type of product.",
            definitionNative = "Такой, который покупатель назовёт первым, едва речь зайдёт о нужном товаре.",
            example = "Say \"ketchup\" and everyone names Redpot first; no other sauce brand is so top-of-mind.",
            exampleNative = "Скажи «кетчуп» — и все первым назовут «Редпот»; ни одна другая марка соусов не настолько top-of-mind.",
            pos = "adjective", semanticGroup = "shopping_brand_equity",
            fillInBlankDistractors = listOf("little-known", "short-lived", "hard-to-find", "second-rate", "loss-making", "unprofitable", "unpopular", "out-of-date", "forgettable", "run-down", "short-staffed", "time-consuming", "disorganised", "far-fetched", "narrow-minded", "labour-intensive", "well-hidden"),
            quizConflicts = listOf(35705L, 35716L, 35701L, 35702L)),

        WordEntity(id = 35705, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "salience", transliteration = "[ˈseɪliəns]", translation = "заметность (бренда)",
            definition = "The quality of standing out at once and coming easily to mind when a shopper chooses.",
            definitionNative = "Свойство марки сразу бросаться в глаза и легко вспоминаться, когда человек стоит перед полкой.",
            example = "Bright packaging increases a product's salience, so shoppers' eyes go straight to it.",
            exampleNative = "Яркая упаковка повышает salience товара, и взгляд покупателей сразу падает на него.",
            pos = "noun", semanticGroup = "shopping_brand_equity", fillInBlankExclusions = listOf(35701L, 35702L, 35703L),
            fillInBlankDistractors = listOf("shelf life", "durability", "freshness", "purity", "sweetness", "warranty", "expiry date", "toxicity", "acidity", "elasticity", "humidity", "buoyancy", "moisture", "density", "accuracy", "flammability", "viscosity", "legality"),
            quizConflicts = listOf(35704L, 35716L, 35701L, 35702L)),

        // ── shopping_consumer_law (5) ─────────────────────────────────────

        WordEntity(id = 35706, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "consumer protection act", transliteration = "[kənˈsumər prəˈtɛkʃən ækt]", translation = "закон о защите прав потребителей",
            definition = "A national law shielding ordinary buyers from unfair sellers and faulty goods.",
            definitionNative = "Государственный документ, который оберегает покупателей от нечестных продавцов.",
            example = "The shop sold her a broken kettle, so she quoted the consumer protection act.",
            exampleNative = "Магазин продал ей сломанный чайник, поэтому она сослалась на consumer protection act.",
            pos = "noun", semanticGroup = "shopping_consumer_law", fillInBlankExclusions = listOf(35707L, 35708L, 35709L, 35710L),
            fillInBlankDistractors = listOf("data protection act", "animal welfare act", "road traffic act", "clean air act", "official secrets act", "highway code", "building regulations", "tenancy agreement", "dress code", "school rules", "offside rule", "marriage certificate", "shopping list", "weather forecast", "national anthem", "train timetable", "wine list"),
            quizConflicts = listOf(35707L, 35708L, 35710L)),

        WordEntity(id = 35707, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "liability waiver", transliteration = "[ˌlaɪəˈbɪlɪti ˈweɪvər]", translation = "отказ от ответственности",
            definition = "A signed paper saying the company will not pay if something goes wrong.",
            definitionNative = "Подписанная клиентом бумага: если что-то пойдёт не так, фирма не платит.",
            example = "Before the parachute jump we signed a liability waiver, promising not to sue if we're hurt.",
            exampleNative = "Перед прыжком с парашютом мы подписали liability waiver, пообещав не подавать в суд, если пострадаем.",
            pos = "noun", semanticGroup = "shopping_consumer_law", fillInBlankExclusions = listOf(35706L, 35708L, 35709L, 35710L),
            fillInBlankDistractors = listOf("tenancy agreement", "credit agreement", "purchase order", "delivery note", "mortgage agreement", "marriage certificate", "peace treaty", "job application", "birthday card", "petition", "love letter", "visitors' book", "cheque", "postcard", "sick note", "payslip", "gift voucher"),
            quizConflicts = listOf(35706L, 35710L)),

        WordEntity(id = 35708, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "statutory right", transliteration = "[ˈstæʧəˌtɔri raɪt]", translation = "право, установленное законом",
            definition = "A protection given to every buyer by the state — no shop can take it away.",
            definitionNative = "Защита, данная каждому покупателю государством — её не отменит ни один магазин.",
            example = "Shops cannot take this refund away: it is a statutory right, not a favour.",
            exampleNative = "Магазины не могут отнять этот возврат денег: это statutory right, а не одолжение.",
            pos = "noun", semanticGroup = "shopping_consumer_law", fillInBlankExclusions = listOf(35706L, 35707L, 35709L, 35710L),
            quizConflicts = listOf(35706L, 35710L),
            fillInBlankDistractors = listOf("seasonal discount", "gift voucher", "loyalty card", "free sample", "sales pitch", "polite gesture", "charity donation", "personal opinion", "price tag", "market trend", "typing error", "lucky guess", "practical joke", "white lie", "security risk")),

        WordEntity(id = 35709, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "recall notice", transliteration = "[ˈriˌkɔl ˈnoʊtɪs]", translation = "уведомление об отзыве (товара)",
            definition = "An official message asking buyers to return a dangerous item to the maker.",
            definitionNative = "Официальное сообщение: опасную вещь просят вернуть производителю.",
            example = "The toaster could catch fire, so the maker sent every owner a recall notice.",
            exampleNative = "Тостер мог загореться, поэтому производитель отправил каждому владельцу recall notice.",
            pos = "noun", semanticGroup = "shopping_consumer_law", fillInBlankExclusions = listOf(35706L, 35707L, 35708L, 35710L),
            fillInBlankDistractors = listOf("loyalty card", "customer survey", "price list", "sales brochure", "phone bill", "job offer", "birthday card", "wedding invitation", "marriage proposal", "parking ticket", "sick note", "train timetable", "shopping list", "holiday brochure", "thank-you note", "press pass")),

        WordEntity(id = 35710, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "cooling-off period", transliteration = "[ˈkuːlɪŋ ɒf ˈpɪərɪəd]", translation = "период охлаждения (срок для отказа от покупки)",
            definition = "A few days after the order when a buyer can cancel and get a full refund.",
            definitionNative = "Несколько дней, когда клиент ещё вправе передумать и вернуть все деньги.",
            example = "There is a cooling-off period of two weeks if you change your mind about the contract.",
            exampleNative = "На случай, если вы передумаете насчёт договора, есть cooling-off period в две недели.",
            pos = "noun", semanticGroup = "shopping_consumer_law", fillInBlankExclusions = listOf(35706L, 35707L, 35708L, 35709L),
            quizConflicts = listOf(35706L, 35707L, 35708L),
            fillInBlankDistractors = listOf("sales season", "trade fair", "shelf life", "business trip", "training course", "rehearsal period", "school holiday", "heatwave", "jail sentence", "dry spell", "honeymoon", "breeding season", "hunger strike", "summer camp", "language course", "harvest season", "driving ban")),

        // ── shopping_marketing_psych (5) ──────────────────────────────────

        WordEntity(id = 35711, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "framing effect", transliteration = "[ˈfreɪmɪŋ ɪˈfɛkt]", translation = "эффект фрейминга (подачи информации)",
            definition = "A change in people's choice caused only by how the same offer is worded.",
            definitionNative = "Перемена в решении людей оттого, что то же самое сказано другими словами.",
            example = "A label saying \"90% fat-free\" sells better than \"10% fat\" because of the framing effect.",
            exampleNative = "Надпись «на 90 % без жира» продаёт лучше, чем «10 % жира», из-за framing effect.",
            pos = "noun", semanticGroup = "shopping_marketing_psych", fillInBlankExclusions = listOf(35712L, 35713L, 35714L, 35715L),
            fillInBlankDistractors = listOf("greenhouse effect", "butterfly effect", "domino effect", "side effect", "sound effect", "price war", "sell-by date", "sales tax", "trade fair", "supply chain", "delivery charge", "exchange rate", "minimum wage", "black market", "trade deficit", "generation gap", "weather forecast", "housing market"),
            quizConflicts = listOf(35712L, 35715L, 35703L)),

        WordEntity(id = 35712, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "loss aversion", transliteration = "[lɔs əˈvərʒən]", translation = "неприятие потерь",
            definition = "The urge to keep what you have rather than risk it for an equal gain.",
            definitionNative = "Стремление сохранить имеющееся, а не рискнуть им ради равной по размеру прибыли.",
            example = "People fear dropping £10 more than they enjoy finding £10: psychologists call it loss aversion.",
            exampleNative = "Люди сильнее боятся обронить 10 фунтов, чем радуются найденным 10 фунтам: психологи называют это loss aversion.",
            pos = "noun", semanticGroup = "shopping_marketing_psych", fillInBlankExclusions = listOf(35711L, 35713L, 35714L, 35715L),
            fillInBlankDistractors = listOf("peer pressure", "social anxiety", "wishful thinking", "separation anxiety", "culture shock", "self-confidence", "sibling rivalry", "mass hysteria", "stage fright", "road rage", "sleep deprivation", "homesickness", "jet lag", "body language", "colour blindness", "claustrophobia", "insomnia"),
            quizConflicts = listOf(35711L)),

        WordEntity(id = 35713, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "social proof", transliteration = "[ˈsoʊʃəl pruf]", translation = "социальное доказательство",
            definition = "A signal that many other people already chose this thing — so it must be good.",
            definitionNative = "Сигнал, что многие другие уже выбрали эту вещь — значит, она хорошая.",
            example = "Shops show \"10,000 happy customers\" as social proof: if others bought it, it must be good.",
            exampleNative = "Магазины показывают «10 000 довольных клиентов» как social proof: раз другие купили, значит, вещь хорошая.",
            pos = "noun", semanticGroup = "shopping_marketing_psych", fillInBlankExclusions = listOf(35703L, 35711L, 35712L, 35714L, 35715L),
            quizConflicts = listOf(35714L, 35703L),
            fillInBlankDistractors = listOf("legal advice", "small print", "customer service", "free delivery", "quality control", "after-sales care", "price comparison", "cash payment", "medical advice", "health insurance", "tax relief", "staff training", "bank credit", "background music", "raw material", "spare change", "sick pay")),

        WordEntity(id = 35714, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "reciprocity rule", transliteration = "[ˌrɛsəˈprɑsɪti rul]", translation = "правило взаимности",
            definition = "A social habit where a small free favour pushes people to give back.",
            definitionNative = "Неписаный обычай: маленькая бесплатная услуга подталкивает человека отплатить тем же.",
            example = "The waiter's free mints use the reciprocity rule: given a gift, we want to give back.",
            exampleNative = "Бесплатные мятные конфеты от официанта используют reciprocity rule: получив подарок, мы хотим отплатить.",
            pos = "noun", semanticGroup = "shopping_marketing_psych", fillInBlankExclusions = listOf(35711L, 35712L, 35713L, 35715L),
            fillInBlankDistractors = listOf("returns policy", "price list", "credit limit", "exchange rate", "minimum wage", "supply chain", "tax system", "offside rule", "dress code", "highway code", "speed limit", "food chain", "smoking ban", "waiting list", "metric system", "school timetable", "fire drill", "golden ratio"),
            quizConflicts = listOf(35713L)),

        WordEntity(id = 35715, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "choice paralysis", transliteration = "[ʧɔɪs pəˈræləsɪs]", translation = "паралич выбора",
            definition = "Being unable to decide because there are simply too many options.",
            definitionNative = "Неспособность решиться и что-то взять, когда вариантов слишком много.",
            example = "Faced with forty kinds of jam, she got choice paralysis and left with nothing.",
            exampleNative = "Перед сорока видами варенья у неё случился choice paralysis, и она ушла ни с чем.",
            pos = "noun", semanticGroup = "shopping_marketing_psych", fillInBlankExclusions = listOf(35711L, 35712L, 35713L, 35714L),
            fillInBlankDistractors = listOf("free delivery", "customer service", "legal advice", "travel insurance", "home insurance", "junk mail", "planning permission", "public attention", "work experience", "maternity leave", "hay fever", "jet lag", "sunburn", "frostbite", "heatstroke", "toothache", "medical advice"),
            quizConflicts = listOf(35711L)),

        // ── shopping_strategy (5) ─────────────────────────────────────────

        WordEntity(id = 35716, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "competitive positioning", transliteration = "[kəmˈpɛtɪtɪv pəˈzɪʃənɪŋ]", translation = "конкурентное позиционирование",
            definition = "The unique slot a firm picks in a buyer's mind versus the rest of the field.",
            definitionNative = "Уникальное место, которое фирма занимает в голове покупателя на фоне соперников.",
            example = "Their competitive positioning is clear: rivals sell cheap phones, they sell the toughest ones.",
            exampleNative = "Их competitive positioning понятно: соперники продают дешёвые телефоны, а они — самые прочные.",
            pos = "noun", semanticGroup = "shopping_strategy", fillInBlankExclusions = listOf(35717L, 35718L, 35719L, 35720L),
            fillInBlankDistractors = listOf("returns policy", "delivery schedule", "customer helpline", "stock control", "payment method", "credit history", "tax return", "debt collection", "office address", "dress code", "staff canteen", "parking space", "fire drill", "car insurance", "holiday rota", "job advert", "weather forecast"),
            quizConflicts = listOf(35704L, 35705L, 35701L, 35717L)),

        WordEntity(id = 35717, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "blue ocean strategy", transliteration = "[blu ˈoʊʃən ˈstrætəʤi]", translation = "стратегия голубого океана (новый рынок без конкуренции)",
            definition = "A plan to create a fresh, empty market where no rivals are fighting yet.",
            definitionNative = "Подход, при котором фирма уходит туда, где соперников ещё нет.",
            example = "Its blue ocean strategy worked: the firm created a new market with no rivals at all.",
            exampleNative = "Её blue ocean strategy сработала: фирма создала новый рынок вообще без соперников.",
            pos = "noun", semanticGroup = "shopping_strategy", fillInBlankExclusions = listOf(35716L, 35718L, 35719L, 35720L),
            fillInBlankDistractors = listOf("cost-cutting plan", "wage freeze", "recruitment drive", "loyalty scheme", "debt repayment plan", "returns policy", "flexitime scheme", "energy-saving plan", "recycling scheme", "legal defence", "fire alarm", "spam filter", "back-up generator", "coffee machine", "burglar alarm", "conveyor belt", "heating system"),
            quizConflicts = listOf(35716L)),

        WordEntity(id = 35718, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "vertical integration", transliteration = "[ˈvərtɪkəl ˌɪntəˈgreɪʃən]", translation = "вертикальная интеграция (контроль всей цепочки)",
            definition = "The ownership of every step by one company, from raw material to shop sale.",
            definitionNative = "Положение, когда одной фирме принадлежит всё: от добычи сырья до продажи в магазине.",
            example = "The coffee chain owns the farms, the factory and the cafés: a case of vertical integration.",
            exampleNative = "Кофейная сеть владеет и фермами, и фабрикой, и кафе: пример vertical integration.",
            pos = "noun", semanticGroup = "shopping_strategy", fillInBlankExclusions = listOf(35716L, 35717L, 35719L, 35720L),
            fillInBlankDistractors = listOf("insider trading", "false advertising", "tax evasion", "money laundering", "bulk buying", "price discrimination", "identity theft", "data theft", "shoplifting", "overbooking", "mistaken identity", "food poisoning", "bad luck", "jet lag", "animal cruelty", "plagiarism", "unfair dismissal"),
            quizConflicts = listOf(35719L)),

        WordEntity(id = 35719, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "disintermediation", transliteration = "[dɪsˌɪntərˌmidiˈeɪʃən]", translation = "отказ от посредников (прямые продажи)",
            definition = "Cutting out middlemen so the maker reaches the final shopper directly.",
            definitionNative = "Исключение лишних звеньев: производитель сам доставляет товар покупателю.",
            example = "Farmers now sell straight to families online; this disintermediation has hurt wholesalers.",
            exampleNative = "Теперь фермеры продают продукты семьям напрямую через интернет; этот disintermediation ударил по оптовикам.",
            pos = "noun", semanticGroup = "shopping_strategy", fillInBlankExclusions = listOf(35716L, 35717L, 35718L, 35720L),
            fillInBlankDistractors = listOf("nationalisation", "overproduction", "hyperinflation", "bankruptcy", "tax evasion", "shoplifting", "unemployment", "standardisation", "deforestation", "overpopulation", "depopulation", "overcrowding", "malnutrition", "litigation", "contamination", "miscommunication", "crop failure"),
            quizConflicts = listOf(35718L)),

        WordEntity(id = 35720, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "dynamic pricing", transliteration = "[daɪˈnæmɪk ˈpraɪsɪŋ]", translation = "динамическое ценообразование",
            definition = "A system where the cost shifts hour by hour based on demand and stock.",
            definitionNative = "Система, где стоимость меняется час за часом в зависимости от спроса и запасов.",
            example = "With dynamic pricing, the same seat costs £40 in the morning and £90 by evening.",
            exampleNative = "При dynamic pricing одно и то же место утром стоит 40 фунтов, а к вечеру — 90.",
            pos = "noun", semanticGroup = "shopping_strategy", fillInBlankExclusions = listOf(35716L, 35717L, 35718L, 35719L),
            fillInBlankDistractors = listOf("free delivery", "bulk buying", "contactless payment", "online banking", "market research", "product placement", "quality control", "travel insurance", "hand luggage", "online check-in", "tax relief", "self-service", "public transport", "home insurance", "double glazing", "air conditioning", "cash payment")),

        // ── shopping_global_trade (5) ─────────────────────────────────────

        WordEntity(id = 35721, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "import quota", transliteration = "[ˈɪmpɔːrt ˈkwoʊtə]", translation = "квота на импорт",
            definition = "A legal cap on how much of a foreign product can enter a country yearly.",
            definitionNative = "Ограничение на количество иностранного товара, которое страна впускает за год.",
            example = "The import quota lets only a thousand foreign cars into the country each year.",
            exampleNative = "Ежегодно import quota пропускает в страну только тысячу иностранных машин.",
            pos = "noun", semanticGroup = "shopping_global_trade", fillInBlankExclusions = listOf(35725L),
            fillInBlankDistractors = listOf("exchange rate", "sales tax", "delivery charge", "interest rate", "profit margin", "minimum wage", "loyalty scheme", "car insurance", "speed limit", "price tag", "parking meter", "driving test", "repair shop", "highway code", "credit card", "number plate", "petrol station"),
            quizConflicts = listOf(35722L, 35724L, 35725L)),

        WordEntity(id = 35722, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "customs duty", transliteration = "[ˈkəstəmz ˈduti]", translation = "таможенная пошлина",
            definition = "Money the government takes when a parcel from abroad crosses the border.",
            definitionNative = "Деньги, которые государство берёт, когда посылка из-за рубежа пересекает границу.",
            example = "Her parcel came from abroad, so she had to pay customs duty at the border.",
            exampleNative = "Её посылка пришла из-за рубежа, поэтому ей пришлось заплатить customs duty на границе.",
            pos = "noun", semanticGroup = "shopping_global_trade", fillInBlankExclusions = listOf(35721L, 35723L, 35724L, 35725L),
            fillInBlankDistractors = listOf("income tax", "council tax", "road tax", "inheritance tax", "corporation tax", "property tax", "ground rent", "child support", "pocket money", "maternity pay", "alimony", "bail", "danger money", "overtime", "sick pay", "interest", "hush money"),
            quizConflicts = listOf(35721L, 35723L, 35724L)),

        WordEntity(id = 35723, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "harmonized code", transliteration = "[ˈhɑrməˌnaɪzd koʊd]", translation = "код Гармонизированной системы (международный код товара)",
            definition = "A worldwide number that tells customs exactly what kind of goods are inside.",
            definitionNative = "Всемирный номер, по которому любая таможня поймёт, что лежит в коробке.",
            example = "Customs officers everywhere read the harmonized code and know the box contains wooden toys.",
            exampleNative = "Таможенники в любой стране читают harmonized code и знают, что в коробке деревянные игрушки.",
            pos = "noun", semanticGroup = "shopping_global_trade", fillInBlankExclusions = listOf(35722L, 35724L),
            fillInBlankDistractors = listOf("discount code", "post code", "sort code", "expiry date", "phone number", "area code", "PIN code", "house number", "dress code", "highway code", "genetic code", "guest list", "wine list", "bus timetable", "weather map", "crossword", "horoscope", "visitors' book"),
            quizConflicts = listOf(35722L)),

        WordEntity(id = 35724, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "free trade agreement", transliteration = "[fri treɪd əˈgrimənt]", translation = "соглашение о свободной торговле",
            definition = "A pact between two countries to drop most taxes on goods crossing borders.",
            definitionNative = "Договор двух стран, отменяющий большинство налогов на товары, которые они продают друг другу.",
            example = "Under the free trade agreement, Norvia and Zelania sell each other goods without import taxes.",
            exampleNative = "По условиям free trade agreement Норвия и Зелания продают друг другу товары без ввозных налогов.",
            pos = "noun", semanticGroup = "shopping_global_trade", fillInBlankExclusions = listOf(35721L, 35722L, 35723L, 35725L),
            quizConflicts = listOf(35721L, 35722L, 35725L),
            fillInBlankDistractors = listOf("tenancy agreement", "credit agreement", "climate agreement", "extradition treaty", "arms embargo", "fishing ban", "travel ban", "copyright law", "nuclear test ban", "minimum wage", "marriage contract", "prisoner exchange", "data protection act", "smoking ban", "highway code", "dress code")),

        WordEntity(id = 35725, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "embargo", transliteration = "[ɛmˈbɑrgoʊ]", translation = "эмбарго (запрет на торговлю)",
            definition = "A government ban on buying from or selling to another country.",
            definitionNative = "Решение государства ничего не продавать другой стране и не покупать у неё.",
            example = "During the embargo, Norvia's ports stood empty: nobody could sell the country anything.",
            exampleNative = "Во время embargo порты Норвии стояли пустыми: никто не мог ничего продать этой стране.",
            pos = "noun", semanticGroup = "shopping_global_trade", fillInBlankExclusions = listOf(35721L, 35722L, 35723L, 35724L),
            fillInBlankDistractors = listOf("trade fair", "export boom", "gold rush", "auction", "price war", "sales season", "harvest", "tourist season", "festival", "carnival", "coronation", "heatwave", "census", "treasure hunt", "royal visit", "regatta", "concert", "housing boom"),
            quizConflicts = listOf(35721L, 35724L)),
    )
}
