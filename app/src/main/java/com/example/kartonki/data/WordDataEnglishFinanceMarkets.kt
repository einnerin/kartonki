package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 468.
 * Финансы: рынки капитала и инвестиции (L4 / RARE + EPIC).
 *
 * Расширение темы «Финансы». Дополняет существующие сеты:
 *   - 24, 46, 61, 214 (общая бизнес/финансовая лексика).
 *   - 251        — банковская розничная лексика.
 *   - 343 (L1)   — деньги, монеты, простые операции.
 *   - 344 (L5)   — продвинутая академическая финтерминология.
 *
 * Подтема — финансовые рынки, ценные бумаги и инвестиции:
 *   инструменты (treasury bond, ETF, futures contract, commodity),
 *   события и действия (IPO, short selling, margin call),
 *   участники (broker, trader, regulator, market maker),
 *   метрики (P/E ratio, beta, dividend yield, spread),
 *   стратегии (asset allocation, portfolio diversification, risk premium).
 *
 * НЕ банковская розничная лексика (251), НЕ общая бизнес-лексика (24, 46),
 * НЕ продвинутые финансовые феномены (344: liquidity, volatility, swap...).
 *
 * Пять семантических групп:
 *   finance_markets_instruments  — treasury bond, mutual fund, ETF,
 *                                  futures contract, commodity, securities,
 *                                  call option, put option
 *   finance_markets_events       — IPO, short selling, speculation,
 *                                  margin call, prospectus
 *   finance_markets_participants — broker, trader, regulator, market maker
 *   finance_markets_metrics      — spread, dividend yield, P/E ratio,
 *                                  beta, market capitalization
 *   finance_markets_strategy     — asset allocation,
 *                                  portfolio diversification, risk premium
 *
 * Исключены из набора кандидатов (уже есть в других сетах):
 *   - stock, bond, share, equity, debenture (24, 46, 36, FinanceL5);
 *   - derivative, warrant, swap, tranche, hedge fund, bear market,
 *     bull market, liquidity, volatility, solvency, drawdown,
 *     contango, backwardation, bullion, recapitalization,
 *     underwrite, underwriter, moral hazard, fungibility (FinanceL5, 243);
 *   - leverage, valuation, hedging, capital gain, futures,
 *     portfolio, yield, arbitrage, dividend (46, 61, 214);
 *   - hedge, speculate (47 — communication verbs).
 *
 * Word IDs: 46801..46825 (setId × 100 + position).
 */
object WordDataEnglishFinanceMarkets {

    val sets = listOf(
        WordSetEntity(
            id = 468,
            name = "Финансы",
            description = "Рынки капитала и инвестиции: акции, облигации, биржа, показатели",
            languagePair = "en-ru",
            orderIndex = 468,
            topic = "Финансы",
            level = 4,
        ),
    )

    val words = listOf(

        // ── finance_markets_instruments (инструменты рынка) ──────────────────
        WordEntity(
            id = 46801, original = "treasury bond", transliteration = "[ˈtrɛʒəri bɑːnd]", translation = "казначейская облигация",
            definition = "A long-term debt note issued by the government to finance public spending — paid back with interest.",
            definitionNative = "Долгосрочное долговое обязательство государства для финансирования бюджета — возвращается с процентами.",
            example = "By buying a treasury bond, you lend money to the government and earn regular interest.",
            exampleNative = "Покупая treasury bond, вы даёте деньги в долг государству и получаете регулярные проценты.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_instruments", fillInBlankExclusions = listOf(46802L, 46803L, 46804L, 46805L, 46806L, 46807L, 46808L),
            fillInBlankDistractors = listOf("company share", "call option", "put option", "futures contract", "gold bar", "commodity", "life insurance policy", "commercial property", "lottery ticket", "travel card", "gift card", "season ticket", "second home", "luxury watch", "train ticket", "stamp collection", "parking permit"),
            quizConflicts = listOf(46806L)),
        WordEntity(
            id = 46802, original = "mutual fund", transliteration = "[ˈmjuːtʃuəl fʌnd]", translation = "паевой инвестфонд",
            definition = "A pool of money from many people, run by a manager who buys a mix of shares and bonds.",
            definitionNative = "Объединённые деньги многих людей под управлением менеджера, покупающего набор акций и облигаций.",
            example = "In a mutual fund, a manager invests the pooled money of thousands of small savers.",
            exampleNative = "В mutual fund управляющий вкладывает общие деньги тысяч мелких вкладчиков.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_instruments", fillInBlankExclusions = listOf(46801L, 46803L, 46804L, 46805L, 46806L, 46807L, 46808L),
            fillInBlankDistractors = listOf("margin call", "stock split", "treasury bond", "call option", "put option", "futures contract", "takeover bid", "tax return", "bank loan", "credit check", "price war", "trade fair", "shopping centre", "job interview", "board meeting", "pay slip", "credit card", "market crash"),
            quizConflicts = listOf(46824L, 46803L, 46806L, 46823L)),
        WordEntity(
            id = 46803, original = "ETF", transliteration = "[ˌiː tiː ˈɛf]", translation = "биржевой фонд",
            definition = "A ready-made basket of assets you buy and sell like a single share, often copying an index.",
            definitionNative = "Готовый набор активов, который покупают и продают как одну акцию; часто повторяет индекс.",
            example = "This ETF copies a whole stock index, yet you can trade it like one share.",
            exampleNative = "Этот ETF повторяет целый фондовый индекс, но торговать им можно как одной акцией.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_instruments", fillInBlankExclusions = listOf(46801L, 46802L, 46804L, 46805L, 46806L, 46807L, 46808L),
            fillInBlankDistractors = listOf("IPO", "IOU", "CFO", "CEO", "KPI", "ATM", "PIN", "NDA", "NGO", "VIP", "MBA", "PDF", "SUV", "URL", "UFO", "CV", "GP"),
            quizConflicts = listOf(46824L, 46802L, 46806L)),
        WordEntity(
            id = 46804, original = "futures contract", transliteration = "[ˈfjuːtʃərz ˈkɒntrækt]", translation = "фьючерсный контракт",
            definition = "An agreement to buy or sell an asset at a fixed price on a set date later.",
            definitionNative = "Соглашение купить или продать актив по заранее оговорённой цене в назначенный день в будущем.",
            example = "In a futures contract, farmers agree today on the price of wheat delivered next autumn.",
            exampleNative = "В futures contract фермеры уже сегодня договариваются о цене пшеницы, которую поставят следующей осенью.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_instruments", fillInBlankExclusions = listOf(46801L, 46802L, 46803L, 46805L, 46806L, 46807L, 46808L),
            fillInBlankDistractors = listOf("treasury bond", "mutual fund", "margin call", "stock split", "dividend payment", "prospectus", "lottery ticket", "bank statement", "tax return", "credit check", "rental agreement", "work permit", "credit card", "job interview", "pay slip", "weather forecast", "marriage certificate"),
            quizConflicts = listOf(46808L, 46805L, 46806L, 46807L)),
        WordEntity(
            id = 46805, original = "commodity", transliteration = "[kəˈmɒdɪti]", translation = "сырьевой товар",
            definition = "A raw or basic good like oil, gold or grain that is bought and sold in bulk worldwide.",
            definitionNative = "Нефть, металл или зерно — то, что продают крупными партиями на мировых биржах.",
            example = "Wheat is a commodity, sold in bulk by the tonne on markets around the world.",
            exampleNative = "Пшеница — это commodity: её продают крупными партиями, тоннами, на рынках по всему миру.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_instruments", fillInBlankExclusions = listOf(46801L, 46802L, 46803L, 46804L, 46806L, 46807L, 46808L),
            fillInBlankDistractors = listOf("currency", "dividend", "broker", "shareholder", "loan", "mortgage", "pension", "subsidiary", "tax", "salary", "company", "brand", "factory", "customer", "licence", "warranty", "stock exchange", "service"),
            quizConflicts = listOf(46804L)),
        WordEntity(
            id = 46806, original = "securities", transliteration = "[sɪˈkjʊərɪtiz]", translation = "ценные бумаги",
            definition = "Tradable financial papers like shares or bonds that prove ownership or a right to be paid.",
            definitionNative = "Торгуемые финансовые документы (акции, облигации), удостоверяющие владение или право на платёж.",
            example = "Shares and bonds are both securities that investors can buy and sell on the stock market.",
            exampleNative = "И акции, и облигации — это securities, которые инвесторы могут покупать и продавать на фондовом рынке.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_instruments", fillInBlankExclusions = listOf(46801L, 46802L, 46803L, 46804L, 46805L, 46807L, 46808L),
            fillInBlankDistractors = listOf("currencies", "brokers", "traders", "regulators", "mortgages", "deposits", "pensions", "bank accounts", "loans", "salaries", "taxes", "banknotes", "coins", "receipts", "invoices", "credit cards", "insurance policies", "discounts"),
            quizConflicts = listOf(46801L, 46802L, 46803L, 46804L, 46807L, 46808L)),
        WordEntity(
            id = 46807, original = "call option", transliteration = "[kɔːl ˈɒpʃən]", translation = "опцион на покупку",
            definition = "A paid right, but no duty, to buy an asset at a set price before a chosen date.",
            definitionNative = "Платное право, но не обязанность, приобрести актив по оговорённой цене до выбранной даты.",
            example = "A call option lets you buy shares at an agreed price, even if they rise later.",
            exampleNative = "С call option можно купить акции по оговорённой цене, даже если позже они подорожают.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_instruments", fillInBlankExclusions = listOf(46801L, 46802L, 46803L, 46804L, 46805L, 46806L, 46808L),
            fillInBlankDistractors = listOf("treasury bond", "margin call", "dividend yield", "risk premium", "stock split", "credit rating", "trade deficit", "profit margin", "tax return", "credit check", "market crash", "bank statement", "price war", "balance sheet", "cash machine", "pay slip", "phone bill", "parking fine"),
            quizConflicts = listOf(46808L, 46804L, 46806L)),
        WordEntity(
            id = 46808, original = "put option", transliteration = "[pʊt ˈɒpʃən]", translation = "опцион на продажу",
            definition = "A paid right, but no duty, to sell an asset at a set price before a chosen date.",
            definitionNative = "Платное право, но не обязанность, сбыть актив по оговорённой цене до выбранной даты.",
            example = "With a put option, she could sell her falling shares at the price agreed earlier.",
            exampleNative = "Благодаря put option она могла продать свои дешевеющие акции по оговорённой ранее цене.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_instruments", fillInBlankExclusions = listOf(46801L, 46802L, 46803L, 46804L, 46805L, 46806L, 46807L),
            fillInBlankDistractors = listOf("treasury bond", "margin call", "mutual fund", "dividend yield", "prospectus", "risk premium", "savings account", "balance sheet", "bank loan", "tax return", "credit check", "credit card", "pay slip", "mortgage", "pension", "pay rise", "travel card", "phone bill"),
            quizConflicts = listOf(46810L, 46804L, 46806L, 46807L)),

        // ── finance_markets_events (события и действия на рынке) ─────────────
        WordEntity(
            id = 46809, original = "IPO", transliteration = "[ˌaɪ piː ˈoʊ]", translation = "первичное размещение акций",
            definition = "The first time a private company sells its shares on a stock exchange.",
            definitionNative = "Выход частной компании на биржу, где её доли начинают продавать всем желающим.",
            example = "Until the IPO, the company was private and its shares were not sold on the stock exchange.",
            exampleNative = "До IPO компания была частной, и её акции на бирже не продавались.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_events", fillInBlankExclusions = listOf(46810L, 46811L, 46812L, 46813L),
            fillInBlankDistractors = listOf("VAT", "IOU", "GDP", "KPI", "ROI", "ATM", "PIN", "NDA", "MBA", "URL", "PDF", "SMS", "CCTV", "GPS", "NGO", "FAQ", "SUV"),
            quizConflicts = listOf(46812L)),
        WordEntity(
            id = 46810, original = "short selling", transliteration = "[ʃɔːrt ˈsɛlɪŋ]", translation = "короткая продажа",
            definition = "A bet on a fall: you part with borrowed shares now and buy them back later for less.",
            definitionNative = "Ставка на падение: взять чужие акции взаймы, сбыть их и позже выкупить дешевле.",
            example = "In short selling, you borrow shares, get rid of them and buy them back cheaper.",
            exampleNative = "При short selling вы берёте акции взаймы, избавляетесь от них и выкупаете обратно дешевле.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_events", fillInBlankExclusions = listOf(46809L, 46811L, 46812L, 46813L),
            fillInBlankDistractors = listOf("asset allocation", "insider trading", "price fixing", "tax evasion", "money laundering", "debt collection", "bulk buying", "crowdfunding", "product placement", "cost cutting", "job sharing", "market research", "bookkeeping", "outsourcing", "house hunting", "window shopping", "public speaking", "online banking"),
            quizConflicts = listOf(46808L, 46813L)),
        WordEntity(
            id = 46811, original = "margin call", transliteration = "[ˈmɑːrdʒɪn kɔːl]", translation = "маржин-колл",
            definition = "An urgent demand from a broker to add money fast, or have your borrowed position closed.",
            definitionNative = "Срочное требование от брокера быстро довнести деньги, иначе позиция на заёмные средства закроется.",
            example = "When his shares fell, a margin call from the broker forced him to add cash immediately.",
            exampleNative = "Когда его акции упали, margin call от брокера вынудил его срочно внести деньги.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_events", fillInBlankExclusions = listOf(46809L, 46810L, 46812L, 46813L),
            fillInBlankDistractors = listOf("treasury bond", "call option", "put option", "mutual fund", "dividend yield", "stock split", "tax refund", "price list", "bonus", "discount", "pay rise", "job offer", "birthday card", "gift voucher", "compliment", "welcome pack", "business card", "thank-you note")),
        WordEntity(
            id = 46812, original = "prospectus", transliteration = "[prəˈspɛktəs]", translation = "проспект эмиссии",
            definition = "An official paper that tells investors about a company's new shares, who runs it, and what could go wrong.",
            definitionNative = "Официальный документ: рассказывает инвесторам о новом выпуске бумаг, руководстве компании и возможных рисках.",
            example = "Before buying the new shares, read the prospectus, where the company describes its plans and risks.",
            exampleNative = "Перед покупкой новых акций прочитайте prospectus, где компания описывает свои планы и риски.",
            rarity = "EPIC", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_events", fillInBlankExclusions = listOf(46809L, 46810L, 46811L, 46813L),
            fillInBlankDistractors = listOf("invoice", "receipt", "payslip", "bank statement", "tax return", "price tag", "lease", "warranty", "cheque", "menu", "timetable", "visa", "passport", "dictionary", "crossword", "weather forecast", "horoscope", "recipe", "boarding pass"),
            quizConflicts = listOf(46809L)),
        WordEntity(
            id = 46813, original = "speculation", transliteration = "[ˌspɛkjuˈleɪʃən]", translation = "спекуляция",
            definition = "Quick, risky buying and selling aimed at fast gains from price swings rather than long-term value.",
            definitionNative = "Быстрая рискованная купля-продажа ради скорой прибыли от колебаний цен, а не от долгого роста стоимости.",
            example = "Buying shares today only to sell them tomorrow for quick profit is speculation, not saving.",
            exampleNative = "Покупать акции сегодня, только чтобы завтра продать их ради быстрой прибыли, — это speculation, а не накопление.",
            rarity = "EPIC", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_events", fillInBlankExclusions = listOf(46809L, 46810L, 46811L, 46812L),
            fillInBlankDistractors = listOf("diversification", "taxation", "regulation", "bankruptcy", "inflation", "insurance", "insolvency", "budgeting", "charity", "accountancy", "sponsorship", "advertising", "production", "philanthropy", "recession", "retirement", "recruitment", "manufacturing"),
            quizConflicts = listOf(46810L, 46815L)),

        // ── finance_markets_participants (участники рынка) ───────────────────
        WordEntity(
            id = 46814, original = "broker", transliteration = "[ˈbroʊkər]", translation = "брокер",
            definition = "A licensed middleman who places orders to buy or sell securities on behalf of a client.",
            definitionNative = "Лицензированный посредник, размещающий заявки на покупку или продажу ценных бумаг от имени клиента.",
            example = "I told my broker to buy fifty shares for me, and he charged a small commission.",
            exampleNative = "Я велел своему broker купить для меня пятьдесят акций, и он взял небольшую комиссию.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_participants", fillInBlankExclusions = listOf(46815L, 46816L, 46817L),
            fillInBlankDistractors = listOf("regulator", "shareholder", "auditor", "cashier", "tax inspector", "debtor", "economist", "competitor", "dentist", "landlord", "plumber", "receptionist", "surgeon", "tenant", "interpreter", "optician", "gardener", "hairdresser", "lecturer"),
            quizConflicts = listOf(46817L, 46815L)),
        WordEntity(
            id = 46815, original = "trader", transliteration = "[ˈtreɪdər]", translation = "трейдер",
            definition = "A person who buys and sells assets for a living, often dozens of times in a single day.",
            definitionNative = "Человек, для которого купля-продажа активов — работа, часто десятки сделок в течение одного дня.",
            example = "As a professional trader, he makes his living by buying and selling shares every day.",
            exampleNative = "Как профессиональный trader, он зарабатывает на жизнь тем, что каждый день покупает и продаёт акции.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_participants", fillInBlankExclusions = listOf(46814L, 46816L, 46817L),
            fillInBlankDistractors = listOf("auditor", "regulator", "cashier", "economist", "accountant", "tax inspector", "debt collector", "mortgage adviser", "lawyer", "receptionist", "security guard", "secretary", "cleaner", "interpreter", "journalist", "recruiter", "courier"),
            quizConflicts = listOf(46817L, 46813L, 46814L)),
        WordEntity(
            id = 46816, original = "regulator", transliteration = "[ˈrɛɡjəleɪtər]", translation = "регулятор",
            definition = "A government body that writes rules for the markets and punishes firms that break them.",
            definitionNative = "Государственный орган, пишущий правила работы рынков и наказывающий фирмы за их нарушение.",
            example = "The financial regulator fined the bank for breaking the rules and misleading its customers.",
            exampleNative = "Финансовый regulator оштрафовал банк за нарушение правил и обман клиентов.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_participants", fillInBlankExclusions = listOf(46814L, 46815L, 46817L),
            fillInBlankDistractors = listOf("adviser", "analyst", "market", "director", "statement", "report", "crisis", "sector", "journalist", "assistant", "centre", "year", "loss", "plan", "problem", "reward", "future")),
        WordEntity(
            id = 46817, original = "market maker", transliteration = "[ˈmɑːrkɪt ˈmeɪkər]", translation = "маркет-мейкер",
            definition = "A firm that always quotes both a buy and a sell price, keeping trading smooth even in quiet hours.",
            definitionNative = "Фирма, которая постоянно выставляет цены и на покупку, и на продажу, чтобы торги не замирали.",
            example = "A market maker quotes prices to both buyers and sellers all day, so trading never stops.",
            exampleNative = "Такой market maker весь день называет цены и покупателям, и продавцам, поэтому торги не останавливаются.",
            rarity = "EPIC", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_participants", fillInBlankExclusions = listOf(46814L, 46815L, 46816L),
            quizConflicts = listOf(46814L, 46815L),
            fillInBlankDistractors = listOf("shareholder", "regulator", "treasury bond", "loan officer", "tax inspector", "debt collector", "bank cashier", "payroll clerk", "company secretary", "chief accountant", "credit agency", "cash machine", "personnel manager", "security guard", "press officer", "bank robber", "project manager", "trade union")),

        // ── finance_markets_metrics (метрики и аналитика) ────────────────────
        WordEntity(
            id = 46818, original = "spread", transliteration = "[sprɛd]", translation = "спред",
            definition = "The gap between the highest price buyers offer and the lowest price sellers ask for.",
            definitionNative = "Разрыв между самой высокой ценой покупателей и самой низкой ценой продавцов.",
            example = "When buyers and sellers almost agree on the price, the spread between their offers is tiny.",
            exampleNative = "Когда покупатели и продавцы почти сошлись в цене, spread между их предложениями крошечный.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_metrics", fillInBlankExclusions = listOf(46819L, 46820L, 46821L, 46822L),
            fillInBlankDistractors = listOf("broker", "dividend", "share", "commission", "bond", "index", "deposit", "loan", "tax", "bonus", "budget", "salary", "invoice", "debt", "receipt", "pension", "signature", "wallet", "mortgage", "refund"),
            quizConflicts = listOf(46825L)),
        WordEntity(
            id = 46819, original = "dividend yield", transliteration = "[ˈdɪvɪdɛnd jiːld]", translation = "дивидендная доходность",
            definition = "Yearly cash payment from a share compared with its current price, shown as a percent.",
            definitionNative = "Годовая выплата по акции, делённая на её текущую цену, выраженная в процентах.",
            example = "Its dividend yield is high: shareholders get large yearly payments relative to the share price.",
            exampleNative = "У компании высокая dividend yield: акционеры получают большие ежегодные выплаты относительно цены акции.",
            rarity = "RARE", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_metrics", fillInBlankExclusions = listOf(46818L, 46820L, 46821L, 46822L),
            fillInBlankDistractors = listOf("P/E ratio", "trading volume", "interest rate", "credit limit", "tax bill", "debt level", "production cost", "advertising budget", "staff turnover", "water bill", "carbon footprint", "entry fee", "birth rate", "crime rate", "failure rate", "fuel consumption", "phone bill", "unemployment rate"),
            quizConflicts = listOf(46825L, 46820L)),
        WordEntity(
            id = 46820, original = "P/E ratio", transliteration = "[ˌpiː ˈiː ˈreɪʃioʊ]", translation = "отношение цены к прибыли",
            definition = "What a share costs today divided by the yearly profit the company makes on it.",
            definitionNative = "Показывает, во сколько раз акция дороже годового заработка компании на неё.",
            example = "The P/E ratio compares the price of a share with the company's profit per share.",
            exampleNative = "Показатель P/E ratio сравнивает цену акции с прибылью компании на одну акцию.",
            rarity = "EPIC", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_metrics", fillInBlankExclusions = listOf(46818L, 46819L, 46821L, 46822L),
            fillInBlankDistractors = listOf("VAT rate", "GDP growth rate", "IPO date", "ETF fee", "ATM fee", "CEO bonus", "IT budget", "HR policy", "PIN code", "PR campaign", "USB cable", "GPS signal", "MBA course", "FAQ page", "VIP pass", "SMS alert", "UV index", "IQ test"),
            quizConflicts = listOf(46819L, 46822L)),
        WordEntity(
            id = 46821, original = "beta", transliteration = "[ˈbeɪtə]", translation = "коэффициент бета",
            definition = "A number showing how much a share moves compared to the wider market — above one means more swings.",
            definitionNative = "Число, показывающее, насколько акция колеблется относительно широкого рынка; больше единицы — сильнее.",
            example = "A high beta means that a share rises and falls more sharply than the market.",
            exampleNative = "Высокая beta означает, что акция растёт и падает резче, чем рынок.",
            rarity = "EPIC", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_metrics", fillInBlankExclusions = listOf(46818L, 46819L, 46820L, 46822L),
            fillInBlankDistractors = listOf("dividend", "commission", "tax", "deposit", "bonus", "salary", "fee", "profit", "rent", "pension", "fine", "wage", "ceiling", "temperature", "heel", "fence", "income tax")),
        WordEntity(
            id = 46822, original = "market capitalisation", transliteration = "[ˈmɑːrkɪt ˌkæpɪtəlaɪˈzeɪʃən]", translation = "рыночная капитализация",
            definition = "What all of a company's shares are worth together at today's price.",
            definitionNative = "Сколько стоят вместе все акции компании по сегодняшнему курсу.",
            example = "To find a company's market capitalisation, multiply its share price by the number of its shares.",
            exampleNative = "Чтобы узнать market capitalisation компании, умножьте цену её акции на количество акций.",
            rarity = "EPIC", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_metrics", fillInBlankExclusions = listOf(46818L, 46819L, 46820L, 46821L),
            fillInBlankDistractors = listOf("dividend yield", "P/E ratio", "profit margin", "credit rating", "annual turnover", "net profit", "debt level", "trading volume", "tax bill", "wage bill", "market share", "head office", "founding date", "staff turnover", "production cost", "carbon footprint", "advertising budget", "cash flow"),
            quizConflicts = listOf(46820L)),

        // ── finance_markets_strategy (стратегия портфеля) ────────────────────
        WordEntity(
            id = 46823, original = "asset allocation", transliteration = "[ˈæsɛt ˌæləˈkeɪʃən]", translation = "распределение активов",
            definition = "Splitting your money between shares, bonds and cash to match the level of risk you can stomach.",
            definitionNative = "Деление денег между акциями, облигациями и наличными согласно уровню риска, который вы готовы нести.",
            example = "Her asset allocation is cautious: most of her money is in bonds, with little in shares.",
            exampleNative = "У неё осторожное asset allocation: большая часть денег в облигациях и совсем немного в акциях.",
            rarity = "EPIC", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_strategy", fillInBlankExclusions = listOf(46824L, 46825L),
            fillInBlankDistractors = listOf("dividend yield", "credit rating", "risk premium", "tax return", "bank statement", "credit score", "market research", "sales pitch", "driving style", "job interview", "career choice", "medical advice", "legal advice", "pay slip", "weather forecast", "teaching method", "exam technique"),
            quizConflicts = listOf(46824L, 46802L)),
        WordEntity(
            id = 46824, original = "portfolio diversification", transliteration = "[pɔːrtˈfoʊlioʊ daɪˌvɜːrsɪfɪˈkeɪʃən]", translation = "диверсификация портфеля",
            definition = "Putting your money into many unrelated assets so that one bad bet cannot wipe everything out.",
            definitionNative = "Вложение денег во множество несвязанных активов, чтобы одна неудача не уничтожила всё.",
            example = "With portfolio diversification, you own many different investments, so one failure won't ruin you.",
            exampleNative = "При portfolio diversification у вас много разных вложений, поэтому одна неудача вас не разорит.",
            rarity = "EPIC", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_strategy", fillInBlankExclusions = listOf(46823L, 46825L),
            fillInBlankDistractors = listOf("short selling", "currency speculation", "insider trading", "tax evasion", "price fixing", "debt collection", "credit card debt", "financial fraud", "money laundering", "market research", "cost cutting", "job sharing", "product placement", "online banking", "bulk buying", "staff training", "crisis management", "brand loyalty"),
            quizConflicts = listOf(46802L, 46803L, 46823L)),
        WordEntity(
            id = 46825, original = "risk premium", transliteration = "[rɪsk ˈpriːmiəm]", translation = "премия за риск",
            definition = "The extra return investors demand for holding something uncertain instead of a safe asset.",
            definitionNative = "Дополнительная доходность, которую инвесторы хотят за ненадёжный актив вместо безопасного.",
            example = "Investors expect a risk premium, an extra return for choosing shares over safer government bonds.",
            exampleNative = "Инвесторы ждут risk premium — дополнительного дохода за выбор акций вместо более надёжных гособлигаций.",
            rarity = "EPIC", setId = 468, languagePair = "en-ru", pos = "noun",
            semanticGroup = "finance_markets_strategy", fillInBlankExclusions = listOf(46823L, 46824L),
            fillInBlankDistractors = listOf("margin call", "stock split", "treasury bond", "futures contract", "call option", "trade deficit", "market crash", "credit limit", "tax return", "credit check", "price war", "bank statement", "hostile takeover", "balance sheet", "mortgage payment", "board meeting", "tax inspection", "pay cut", "public holiday"),
            quizConflicts = listOf(46818L, 46819L)),
    )
}
