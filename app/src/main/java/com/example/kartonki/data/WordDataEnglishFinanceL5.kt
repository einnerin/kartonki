package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Финансы (level 5, носитель языка).
 *
 * Set 344: «Финансы» — высокая финансовая лексика: деривативы, корпоративные
 * действия, концепции платёжеспособности, архаика биржевой жизни (C2+).
 *
 * Распределение редкости: 18 LEGENDARY + 7 EPIC — два смежных уровня шкалы;
 * LEGENDARY преобладает (level 5 = носитель/архаика).
 *
 * Дополняет уже существующие сеты темы «Финансы»:
 *   - Set 24  (WordDataEnglish.kt)         — L2 UNCOMMON, базовый бизнес.
 *   - Set 26  (WordDataEnglish.kt)         — L2 UNCOMMON, экономика и налоги.
 *   - Set 46  (WordDataEnglish.kt)         — L3 RARE, бизнес-стратегия.
 *   - Set 61  (WordDataEnglish.kt)         — L4 EPIC, корпоративные термины
 *     (merger, acquisition, dividend, audit, fiduciary, yield, arbitrage и т. д.).
 *   - Set 214 (WordDataEnglishExpanded.kt) — L3 RARE, отчётность
 *     (futures, debenture, hedging, mezzanine finance, valuation и т. д.).
 *   - Set 251 (WordDataEnglishBatch3.kt)   — L2 UNCOMMON, банковская лексика.
 *
 * Параллельно создаётся L1 (343) — базовая бытовая финансовая лексика
 * (money, cash, salary, debt, account, bank, card …); в L5 эта лексика
 * сознательно не используется.
 *
 * Слова setId=344 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   finance_derivatives        — derivative, swap, warrant, tranche, fungible
 *   finance_corporate_actions  — spinoff, recapitalization, underwrite, covenant, moratorium
 *   finance_risk_metrics       — liquidity, solvency, volatility, drawdown, indemnity
 *   finance_archaic            — usury, bullion, specie, scrip, escrow
 *   finance_markets            — bear market, bull market, hedge fund, blue-chip, bourse
 *
 * Word IDs: 34401..34425 (setId × 100 + position).
 */
object WordDataEnglishFinanceL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 344, name = "Финансы",
            description = "Высокая финансовая лексика: деривативы, корпоративные финансы, архаика биржевой жизни",
            languagePair = "en-ru",
            topic = "Финансы", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── finance_derivatives (5) ───────────────────────────────────────

        WordEntity(id = 34401, setId = 344, languagePair = "en-ru", rarity = "EPIC",
            original = "derivative", transliteration = "[dɪˈrɪvətɪv]", translation = "дериватив (производный финансовый инструмент)",
            definition = "A contract whose price depends on the value of another asset.",
            definitionNative = "Контракт, цена которого зависит от стоимости другого актива.",
            example = "A futures contract is a derivative: its price follows the value of another asset.",
            exampleNative = "Фьючерсный контракт — это derivative: его цена следует за стоимостью другого актива.",
            pos = "noun", semanticGroup = "finance_derivatives", fillInBlankExclusions = listOf(34402L, 34403L, 34404L),
            fillInBlankDistractors = listOf("bond", "loan", "mortgage", "deposit", "dividend", "share", "currency", "subsidy", "pension", "salary", "receipt", "cheque", "tax", "refund", "budget", "wage", "grant"),
            quizConflicts = listOf(34402L, 34403L, 34404L)),

        WordEntity(id = 34402, setId = 344, languagePair = "en-ru", rarity = "EPIC",
            original = "swap", transliteration = "[swɑp]", translation = "своп (обмен платежами)",
            definition = "A deal where two parties exchange streams of payments — fixed for floating, say.",
            definitionNative = "Сделка: две стороны отдают друг другу денежные потоки, например фиксированный процент за плавающий.",
            example = "The two firms agreed a swap: one pays fixed interest, the other floating.",
            exampleNative = "Две фирмы договорились о swap: одна платит фиксированный процент, другая — плавающий.",
            pos = "noun", semanticGroup = "finance_derivatives", fillInBlankExclusions = listOf(34401L, 34403L, 34404L),
            fillInBlankDistractors = listOf("merger", "takeover", "dividend", "buyout", "bonus", "rebate", "discount", "refund", "budget", "pension", "salary", "sale", "grant", "donation", "deposit", "subsidy", "deadline", "timetable"),
            quizConflicts = listOf(34401L, 34403L)),

        WordEntity(id = 34403, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "warrant", transliteration = "[ˈwɔrənt]", translation = "варрант (право купить акцию)",
            definition = "A long-dated right to buy company shares at a fixed price in the future.",
            definitionNative = "Ценная бумага, по которой можно позже приобрести доли фирмы по заранее заданной цене.",
            example = "Each bond came with a warrant to buy the company's shares at a fixed price.",
            exampleNative = "К каждой облигации прилагался warrant на покупку акций компании по фиксированной цене.",
            pos = "noun", semanticGroup = "finance_derivatives", fillInBlankExclusions = listOf(34401L, 34402L, 34404L),
            fillInBlankDistractors = listOf("dividend", "mortgage", "debt", "rating", "premium", "penalty", "tax", "salary", "pension", "fee", "budget", "refund", "lawsuit", "forecast", "default"),
            quizConflicts = listOf(34401L, 34402L)),

        WordEntity(id = 34404, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tranche", transliteration = "[trɑnʃ]", translation = "транш (часть выпуска долга)",
            definition = "A portion of a loan or bond issue with its own level of risk and return.",
            definitionNative = "Доля займа или пакета облигаций со своим риском и доходностью.",
            example = "The safest tranche of the bond issue is repaid first but earns the least.",
            exampleNative = "Самый надёжный tranche выпуска облигаций погашают первым, но он приносит меньше всего.",
            pos = "noun", semanticGroup = "finance_derivatives", fillInBlankExclusions = listOf(34401L, 34402L, 34403L),
            fillInBlankDistractors = listOf("dividend", "currency", "broker", "deposit", "exchange", "merger", "bank", "vault", "trader", "salary", "budget", "tax", "auditor", "pension", "branch", "invoice", "receipt"),
            quizConflicts = listOf(34401L)),

        WordEntity(id = 34405, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "fungible", transliteration = "[ˈfʌnʤəbəl]", translation = "взаимозаменяемый",
            definition = "Such that any unit equals any other — like one dollar and another.",
            definitionNative = "Такой, что любая единица равна другой — как один доллар другому.",
            example = "Banknotes are fungible: any ten-pound note is as good as another.",
            exampleNative = "Банкноты fungible: любая купюра в десять фунтов ничем не хуже другой.",
            pos = "adjective", semanticGroup = "finance_derivatives",
            fillInBlankDistractors = listOf("taxable", "overdue", "bankrupt", "deductible", "volatile", "solvent", "insured", "unpaid", "mortgaged", "profitable", "lucrative", "obsolete", "scarce", "overpriced", "foreign", "illegal", "unique")),

        // ── finance_corporate_actions (5) ─────────────────────────────────

        WordEntity(id = 34406, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "spin-off", transliteration = "[ˈspɪnˌɔf]", translation = "спин-офф (выделение дочерней компании)",
            definition = "The move of turning part of a big company into a separate independent firm.",
            definitionNative = "Шаг, после которого часть большой корпорации становится отдельной независимой фирмой.",
            example = "The company turned its food division into a separate firm through a spin-off.",
            exampleNative = "Компания превратила своё продовольственное подразделение в отдельную фирму через spin-off.",
            pos = "noun", semanticGroup = "finance_corporate_actions", fillInBlankExclusions = listOf(34407L, 34409L, 34410L),
            fillInBlankDistractors = listOf("merger", "takeover", "dividend", "mortgage", "rebate", "discount", "deposit", "refund", "pension", "tariff", "bonus", "pay rise", "strike", "boycott", "recession", "monopoly"),
            quizConflicts = listOf(34407L)),

        WordEntity(id = 34407, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "recapitalization", transliteration = "[ˌrikæpɪtəlɪˈzeɪʃən]", translation = "рекапитализация (реструктуризация капитала)",
            definition = "A reshuffle of a firm's debt and equity to fix its balance sheet.",
            definitionNative = "Изменение соотношения заёмных и собственных средств фирмы, чтобы оздоровить баланс.",
            example = "The airline announced a recapitalization, turning much of its debt into new shares.",
            exampleNative = "Авиакомпания объявила о recapitalization, превратив большую часть своего долга в новые акции.",
            pos = "noun", semanticGroup = "finance_corporate_actions", fillInBlankExclusions = listOf(34402L, 34406L, 34409L, 34410L),
            fillInBlankDistractors = listOf("merger", "takeover", "dividend", "buyback", "profit", "loss", "bonus", "rebate", "discount", "refund", "tender", "tariff", "forecast", "strike", "delay", "timetable", "vacancy", "pay rise"),
            quizConflicts = listOf(34406L)),

        WordEntity(id = 34408, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "underwrite", transliteration = "[ˌʌndərˈraɪt]", translation = "гарантировать размещение (ценных бумаг)",
            definition = "To guarantee the sale of a new issue of shares or bonds for a fee.",
            definitionNative = "За вознаграждение пообещать выкупить новые акции или облигации, если их не возьмут инвесторы.",
            example = "The company paid two banks to underwrite its share issue and buy any unsold stock.",
            exampleNative = "Компания заплатила двум банкам, чтобы они согласились underwrite её выпуск акций и выкупить всё нераспроданное.",
            pos = "verb", semanticGroup = "finance_corporate_actions",
            fillInBlankDistractors = listOf("boycott", "forbid", "bankrupt", "devalue", "forfeit", "inherit", "repay", "deposit", "borrow", "overdraw", "embezzle", "deduct", "launder", "confiscate", "outlaw", "impose", "evict", "owe"),
            quizConflicts = listOf(34415L)),

        WordEntity(id = 34409, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "covenant", transliteration = "[ˈkʌvənənt]", translation = "ковенант (условие в кредитном договоре)",
            definition = "A binding promise by a borrower — break it and the lender can demand early repayment.",
            definitionNative = "Обещание заёмщика банку: нарушишь его — и деньги придётся вернуть досрочно.",
            example = "The loan agreement includes a covenant that forbids the firm from borrowing more.",
            exampleNative = "Кредитное соглашение включает covenant, который запрещает фирме занимать ещё.",
            pos = "noun", semanticGroup = "finance_corporate_actions", fillInBlankExclusions = listOf(34406L, 34407L, 34410L),
            fillInBlankDistractors = listOf("dividend", "deposit", "mortgage", "coupon", "refund", "rebate", "discount", "subsidy", "tariff", "pension", "salary", "bonus", "receipt", "broker", "vault", "signature"),
            quizConflicts = listOf(34410L, 34415L)),

        WordEntity(id = 34410, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "moratorium", transliteration = "[ˌmɔrəˈtɔriəm]", translation = "мораторий (временный запрет или отсрочка)",
            definition = "An official pause on payments or activity — usually during a crisis.",
            definitionNative = "Официальная пауза в платежах или деятельности — обычно в период кризиса.",
            example = "After the flood, the bank announced a moratorium on loan repayments for six months.",
            exampleNative = "После наводнения банк объявил moratorium на выплаты по кредитам на полгода.",
            pos = "noun", semanticGroup = "finance_corporate_actions", fillInBlankExclusions = listOf(34406L, 34407L, 34409L),
            fillInBlankDistractors = listOf("dividend", "mortgage", "monopoly", "merger", "takeover", "bid", "recession", "pension", "salary", "warranty", "boycott", "patent", "vacancy", "bet", "lecture", "competition"),
            quizConflicts = listOf(34409L)),

        // ── finance_risk_metrics (5) ──────────────────────────────────────

        WordEntity(id = 34411, setId = 344, languagePair = "en-ru", rarity = "EPIC",
            original = "liquidity", transliteration = "[lɪˈkwɪdɪti]", translation = "ликвидность",
            definition = "How easily an asset can be turned into cash without losing value.",
            definitionNative = "Насколько легко превратить актив в деньги, не потеряв в стоимости.",
            example = "Cash has perfect liquidity, while a house can take months to sell.",
            exampleNative = "У наличных идеальная liquidity, а дом можно продавать месяцами.",
            pos = "noun", semanticGroup = "finance_risk_metrics", fillInBlankExclusions = listOf(34412L, 34413L, 34414L, 34415L),
            fillInBlankDistractors = listOf("volatility", "inflation", "bankruptcy", "insolvency", "depreciation", "maturity", "taxation", "profitability", "ownership", "expenditure", "speculation", "productivity", "employment", "scarcity", "bookkeeping", "competition", "punctuality"),
            quizConflicts = listOf(34412L)),

        WordEntity(id = 34412, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "solvency", transliteration = "[ˈsɑlvənsi]", translation = "платёжеспособность",
            definition = "The ability of a firm to meet its long-term debts as they fall due.",
            definitionNative = "Запас прочности фирмы: её средств хватает, чтобы вовремя вернуть все долги.",
            example = "The company owes more than it owns, so its solvency is in doubt.",
            exampleNative = "Компания должна больше, чем имеет, поэтому её solvency под сомнением.",
            pos = "noun", semanticGroup = "finance_risk_metrics", fillInBlankExclusions = listOf(34411L, 34413L, 34414L, 34415L),
            quizConflicts = listOf(34411L),
            fillInBlankDistractors = listOf("volatility", "inflation", "taxation", "depreciation", "maturity", "currency", "expenditure", "monopoly", "usury", "invoice", "scarcity", "packaging", "punctuality", "nationality", "citizenship", "handwriting")),

        WordEntity(id = 34413, setId = 344, languagePair = "en-ru", rarity = "EPIC",
            original = "volatility", transliteration = "[ˌvɑləˈtɪlɪti]", translation = "волатильность (изменчивость цены)",
            definition = "How sharply the price of an asset jumps up and down over time.",
            definitionNative = "Насколько резко актив со временем дорожает и дешевеет.",
            example = "The stock is known for its volatility: the price jumps and crashes every week.",
            exampleNative = "Эта акция известна своей volatility: цена взлетает и рушится каждую неделю.",
            pos = "noun", semanticGroup = "finance_risk_metrics", fillInBlankExclusions = listOf(34411L, 34412L, 34414L, 34415L),
            fillInBlankDistractors = listOf("stability", "solvency", "maturity", "taxation", "ownership", "scarcity", "reliability", "transparency", "safety", "bookkeeping", "longevity", "durability", "accuracy", "simplicity", "fairness", "generosity", "modesty", "punctuality"),
            quizConflicts = listOf(34421L, 34414L)),

        WordEntity(id = 34414, setId = 344, languagePair = "en-ru", rarity = "EPIC",
            original = "drawdown", transliteration = "[ˈdrɔˌdaʊn]", translation = "просадка (падение от пика)",
            definition = "The drop in a fund's value from its peak before a new high is reached.",
            definitionNative = "Насколько подешевел фонд от своего максимума до самой низкой точки перед новым рекордом.",
            example = "The fund fell from its peak of £100 to £70 — a thirty-percent drawdown.",
            exampleNative = "Фонд упал с пика в 100 фунтов до 70 — это drawdown в тридцать процентов.",
            pos = "noun", semanticGroup = "finance_risk_metrics", fillInBlankExclusions = listOf(34411L, 34412L, 34413L, 34415L),
            fillInBlankDistractors = listOf("dividend", "profit", "return", "yield", "gain", "surplus", "upturn", "markup", "commission", "bonus", "rebate", "subsidy", "deposit", "refund", "tax", "tip", "pay rise"),
            quizConflicts = listOf(34421L, 34413L)),

        WordEntity(id = 34415, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "indemnity", transliteration = "[ɪnˈdɛmnɪti]", translation = "обязательство возместить убытки",
            definition = "A promise to pay for someone else's loss if a stated event happens.",
            definitionNative = "Обещание оплатить чужие потери, если случится заранее названное событие.",
            example = "The contract gives the landlord full indemnity for any damage caused by the tenant.",
            exampleNative = "Договор даёт арендодателю полное indemnity за любой ущерб, причинённый жильцом.",
            pos = "noun", semanticGroup = "finance_risk_metrics", fillInBlankExclusions = listOf(34411L, 34412L, 34413L, 34414L),
            fillInBlankDistractors = listOf("solvency", "liquidity", "inflation", "taxation", "bankruptcy", "depreciation", "expenditure", "ownership", "usury", "custody", "employment", "membership", "accommodation", "citizenship", "advertising", "publicity", "retirement"),
            quizConflicts = listOf(34408L, 34409L)),

        // ── finance_archaic (5) ───────────────────────────────────────────

        WordEntity(id = 34416, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "usury", transliteration = "[ˈjuʒəri]", translation = "ростовщичество (грабительский процент)",
            definition = "The old sin of lending money at a cruelly high rate of return.",
            definitionNative = "Старинный грех — давать в долг и требовать назад безжалостно много сверху.",
            example = "Lending money at three hundred percent interest is usury, plain and simple.",
            exampleNative = "Давать деньги в долг под триста процентов — это usury, вот и всё.",
            pos = "noun", semanticGroup = "finance_archaic", fillInBlankExclusions = listOf(34417L, 34418L, 34419L, 34420L),
            fillInBlankDistractors = listOf("inflation", "taxation", "forgery", "bribery", "embezzlement", "counterfeiting", "tax evasion", "bankruptcy", "insurance", "solvency", "smuggling", "perjury", "charity", "gambling", "espionage", "vandalism", "plagiarism")),

        WordEntity(id = 34417, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bullion", transliteration = "[ˈbʊljən]", translation = "золото или серебро в слитках",
            definition = "Pure gold or silver in heavy bars, valued by weight rather than by stamp.",
            definitionNative = "Драгоценный металл в тяжёлых брусках, который ценят по весу, а не по чеканке.",
            example = "The vault is stacked with gold bullion, and each bar weighs about twelve kilos.",
            exampleNative = "Хранилище заставлено золотым bullion, и каждый слиток весит около двенадцати килограммов.",
            pos = "noun", semanticGroup = "finance_archaic", fillInBlankExclusions = listOf(34416L, 34418L, 34419L, 34420L),
            fillInBlankDistractors = listOf("dust", "jewellery", "ore", "currency", "foil", "leaf", "plating", "wire", "thread", "cutlery", "powder", "paint", "glitter", "ribbon", "lace", "embroidery", "lettering"),
            quizConflicts = listOf(34418L)),

        WordEntity(id = 34418, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "specie", transliteration = "[ˈspiʃi]", translation = "звонкая монета (металлические деньги)",
            definition = "Hard money — coins of real metal — as opposed to paper notes.",
            definitionNative = "Наличность из настоящего золота, серебра или меди, а не из бумаги.",
            example = "The merchant refused banknotes and demanded payment in specie, meaning gold and silver coins.",
            exampleNative = "Купец отказался от банкнот и потребовал оплату в specie, то есть золотыми и серебряными монетами.",
            pos = "noun", semanticGroup = "finance_archaic", fillInBlankExclusions = listOf(34416L, 34417L, 34419L, 34420L),
            fillInBlankDistractors = listOf("scrip", "cheques", "shares", "bonds", "vouchers", "coupons", "stamps", "instalments", "grain", "salt", "silk", "wool", "wine", "spices", "livestock", "timber", "tobacco", "labour"),
            quizConflicts = listOf(34417L, 34419L)),

        WordEntity(id = 34419, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "scrip", transliteration = "[skrɪp]", translation = "денежный суррогат (боны, талоны)",
            definition = "A paper certificate used in place of real money, often by a company or town.",
            definitionNative = "Бумажные знаки фирмы или городка, которые ходят вместо наличных.",
            example = "The mine paid its workers in scrip, paper notes accepted only at its own shop.",
            exampleNative = "Шахта платила рабочим в scrip — бумажных знаках, которые принимали только в её собственном магазине.",
            pos = "noun", semanticGroup = "finance_archaic", fillInBlankExclusions = listOf(34416L, 34417L, 34418L, 34420L),
            fillInBlankDistractors = listOf("bullion", "specie", "gold", "silver", "sterling", "shares", "dividends", "dollars", "euros", "loans", "mortgages", "pensions", "instalments", "invoices", "taxes", "rent", "salt"),
            quizConflicts = listOf(34418L)),

        WordEntity(id = 34420, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "escrow", transliteration = "[ˈɛskroʊ]", translation = "эскроу (условное депонирование)",
            definition = "Money held by a neutral third party until the deal's terms are met.",
            definitionNative = "Деньги, которые хранит нейтральный посредник, пока стороны не выполнят обещанное.",
            example = "The buyer's deposit stays in escrow with a solicitor until the house sale is complete.",
            exampleNative = "Задаток покупателя остаётся в escrow у юриста, пока продажа дома не завершится.",
            pos = "noun", semanticGroup = "finance_archaic", fillInBlankExclusions = listOf(34416L, 34417L, 34418L, 34419L),
            fillInBlankDistractors = listOf("debt", "default", "arrears", "circulation", "bankruptcy", "liquidation", "deficit", "profit", "shares", "bullion", "inflation", "recession", "transit", "retirement", "production", "demand", "business", "fashion")),

        // ── finance_markets (5) ───────────────────────────────────────────

        WordEntity(id = 34421, setId = 344, languagePair = "en-ru", rarity = "EPIC",
            original = "bear market", transliteration = "[bɛr ˈmɑrkɪt]", translation = "медвежий рынок (падение цен)",
            definition = "A long stretch of falling prices on the stock exchange — gloom and selling.",
            definitionNative = "Долгая полоса на бирже, когда акции дешевеют, а инвесторы в унынии.",
            example = "Share prices have fallen for a year, and this bear market shows no sign of ending.",
            exampleNative = "Цены на акции падают уже год, и этот bear market никак не заканчивается.",
            pos = "noun", semanticGroup = "finance_markets", fillInBlankExclusions = listOf(34422L, 34423L, 34425L),
            fillInBlankDistractors = listOf("bull market", "trade surplus", "property boom", "housing boom", "gold rush", "spending spree", "hedge fund", "tax haven", "tax break", "pay rise", "trade fair", "stock exchange", "savings account", "pension plan", "credit card", "bank holiday", "baby boom", "lottery win"),
            quizConflicts = listOf(34413L, 34414L)),

        WordEntity(id = 34422, setId = 344, languagePair = "en-ru", rarity = "EPIC",
            original = "bull market", transliteration = "[bʊl ˈmɑrkɪt]", translation = "бычий рынок (рост цен)",
            definition = "A long stretch of rising prices on the stock exchange — optimism and buying.",
            definitionNative = "Долгая полоса на бирже, когда акции дорожают, а инвесторы полны оптимизма.",
            example = "Stocks kept climbing all year, and the long bull market made many investors rich.",
            exampleNative = "Акции росли весь год, и долгий bull market сделал многих инвесторов богатыми.",
            pos = "noun", semanticGroup = "finance_markets", fillInBlankExclusions = listOf(34421L, 34423L, 34425L),
            fillInBlankDistractors = listOf("bear market", "trade deficit", "credit crunch", "debt crisis", "currency crisis", "trade embargo", "trade war", "price freeze", "tax rise", "tax return", "pay cut", "hiring freeze", "general strike", "bank holiday", "bank robbery", "power cut")),

        WordEntity(id = 34423, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hedge fund", transliteration = "[hɛʤ fʌnd]", translation = "хедж-фонд (агрессивный инвестфонд)",
            definition = "A private pool of money that uses bold strategies to chase high returns.",
            definitionNative = "Частная компания, которая рискованно вкладывает деньги богатых клиентов ради большой прибыли.",
            example = "The hedge fund takes big risks with money from a few very rich investors.",
            exampleNative = "Этот hedge fund идёт на большой риск с деньгами нескольких очень богатых инвесторов.",
            pos = "noun", semanticGroup = "finance_markets", fillInBlankExclusions = listOf(34421L, 34422L, 34425L),
            fillInBlankDistractors = listOf("stock exchange", "central bank", "credit union", "building society", "savings account", "current account", "insurance policy", "price index", "tax office", "credit card", "cash machine", "trade union", "food bank", "blood bank", "charity shop", "post office", "job centre", "bank holiday")),

        WordEntity(id = 34424, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "blue-chip", transliteration = "[ˈblu ʧɪp]", translation = "первоклассный («голубые фишки»)",
            definition = "Said of shares in big, steady companies trusted by careful investors.",
            definitionNative = "Выпущенный крупной, устойчивой фирмой, которой доверяют осторожные инвесторы.",
            example = "Cautious investors prefer blue-chip shares in large, reliable companies.",
            exampleNative = "Осторожные инвесторы предпочитают blue-chip акции крупных надёжных компаний.",
            pos = "adjective", semanticGroup = "finance_markets", fillInBlankExclusions = listOf(34405L),
            fillInBlankDistractors = listOf("risky", "volatile", "speculative", "worthless", "bankrupt", "junk", "high-risk", "illiquid", "unprofitable", "toxic", "unstable", "counterfeit", "forged", "stolen", "doomed", "obscure")),

        WordEntity(id = 34425, setId = 344, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bourse", transliteration = "[bʊrs]", translation = "фондовая биржа (особенно европейская)",
            definition = "A stock exchange, especially one in continental Europe.",
            definitionNative = "Площадка, где торгуют акциями и облигациями, — например, в Париже или Франкфурте.",
            example = "The Paris bourse opened higher this morning as investors bought bank shares.",
            exampleNative = "Парижская bourse открылась сегодня утром ростом: инвесторы покупали акции банков.",
            pos = "noun", semanticGroup = "finance_markets", fillInBlankExclusions = listOf(34421L, 34422L, 34423L),
            fillInBlankDistractors = listOf("mint", "treasury", "casino", "tax office", "pawnshop", "embassy", "courthouse", "town hall", "museum", "opera", "metro", "cathedral", "library", "airport", "theatre", "gallery", "boutique")),
    )
}
