package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Городская жизнь и услуги (level 5, носитель языка).
 *
 * Set 369: «Городская жизнь и услуги» — высокая лексика уровня носителя:
 * governance, public administration, юридическая лексика, urban planning
 * advanced terms, муниципальные финансы.
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY — два смежных уровня шкалы.
 *
 * Параллельно создаются L1–L4 (365–368) — базовая, продвинутая, углублённая
 * и профессиональная лексика. Слова setId=369 не пересекаются ни с L1–L4
 * темы «Городская жизнь и услуги», ни с темами «Финансы» (344, 214),
 * «Право» (220–221), «Политика» (236, 237, 363).
 *
 * Замены при подготовке (объявленные конфликты):
 *   - escrow      → home rule       (escrow в Финансы L5, set 344)
 *   - due process → civic engagement (due process в Право, set 221)
 *   - fiscal year → general fund    (fiscal year в Финансы L3, set 214)
 *
 * SemanticGroups (5 × 5):
 *   city_governance         — ombudsman, civic engagement, separation of powers,
 *                             procurement law, public-private partnership
 *   city_advanced_legal     — eminent domain, easement, encumbrance, home rule, lien
 *   city_admin              — adjudication, statutory body, regulatory framework,
 *                             comptroller, audit trail
 *   city_planning_advanced  — transit-oriented development, smart city,
 *                             green infrastructure, walkability index, place-making
 *   city_advanced_finance   — municipal bond, property tax assessment,
 *                             cost-of-living index, general fund, levy
 *
 * isFillInBlankSafe = false на всех 25 словах: лексика governance/legal —
 * многие термины формально подходят в чужие пропуски (regulatory framework
 * vs. statutory body и т.п.). FILL_IN_BLANK pipeline решит точечно.
 *
 * Word IDs: 36901..36925 (setId × 100 + position).
 */
object WordDataEnglishCityLifeL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 369, languagePair = "en-ru", orderIndex = 369,
            name = "Городская жизнь и услуги",
            description = "Уровень носителя: государственное управление, администрация, юридическая лексика",
            topic = "Городская жизнь и услуги", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── city_governance (5) ───────────────────────────────────────────

        WordEntity(id = 36901, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "ombudsman", transliteration = "[ˈɑmbədzmən]", translation = "омбудсмен (защитник прав граждан)",
            definition = "An official who hears complaints from citizens against public bodies.",
            definitionNative = "Чиновник, разбирающий жалобы горожан на работу государственных служб.",
            example = "When the council ignored her complaint, she took it to the ombudsman for a fair review.",
            exampleNative = "Когда совет проигнорировал её жалобу, она обратилась к ombudsman за справедливой проверкой.",
            pos = "noun", semanticGroup = "city_governance", fillInBlankExclusions = listOf(36902L, 36903L, 36904L, 36905L, 36912L, 36914L),
            fillInBlankDistractors = listOf("traffic warden", "land surveyor", "town crier", "caretaker", "librarian", "postman", "gardener", "weather forecaster", "tour guide", "lifeguard", "goalkeeper", "electrician", "plumber", "bricklayer", "hairdresser", "florist", "pastry chef", "tailor"),
            quizConflicts = listOf(36912L, 36914L)),

        WordEntity(id = 36902, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "civic engagement", transliteration = "[ˈsɪvɪk ɪnˈɡeɪʤmənt]", translation = "гражданское участие",
            definition = "Taking an active part in local life by voting, volunteering or going to meetings.",
            definitionNative = "Активность жителей: они ходят на собрания, голосуют и помогают в общих делах.",
            example = "Cleaning the park together and coming to council meetings are forms of civic engagement.",
            exampleNative = "Вместе убирать парк и приходить на заседания совета — это формы civic engagement.",
            pos = "noun", semanticGroup = "city_governance", fillInBlankExclusions = listOf(36901L, 36903L, 36904L, 36905L),
            fillInBlankDistractors = listOf("public transport", "property tax", "electronic payment", "renewable energy", "heavy industry", "air pollution", "tax fraud", "identity theft", "corporal punishment", "winter tourism", "online shopping", "light entertainment", "extreme sport", "physical therapy", "modern art", "classical music", "folk dance", "animal testing"),
            quizConflicts = listOf(36920L, 36909L)),

        WordEntity(id = 36903, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "separation of powers", transliteration = "[ˌsɛpəˈreɪʃən əv ˈpaʊərz]", translation = "разделение властей",
            definition = "Splitting government into branches so no one part rules alone.",
            definitionNative = "Принцип, по которому законы пишут одни, исполняют другие, а судят третьи.",
            example = "Thanks to the separation of powers, those who write the laws don't also judge the cases.",
            exampleNative = "Благодаря separation of powers те, кто пишет законы, не рассматривают заодно и судебные дела.",
            pos = "noun", semanticGroup = "city_governance", fillInBlankExclusions = listOf(36901L, 36902L, 36904L, 36905L),
            fillInBlankDistractors = listOf("freedom of movement", "balance of payments", "rate of inflation", "cost of living", "growth of tourism", "exchange of gifts", "state of the roads", "shortage of water", "price of oil", "quality of the air", "change of season", "rules of chess", "speed of light", "discovery of fire", "invention of the wheel", "beauty of nature", "sense of smell", "history of art"),
            quizConflicts = listOf(36909L)),

        WordEntity(id = 36904, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "procurement law", transliteration = "[prəˈkjʊrmənt lɔ]", translation = "законодательство о госзакупках",
            definition = "The rules a city must follow when buying goods or hiring contractors.",
            definitionNative = "Правила, по которым власти выбирают поставщиков и подрядчиков и платят им.",
            example = "Under procurement law, the city must compare several offers before it buys new buses.",
            exampleNative = "По procurement law город должен сравнить несколько предложений, прежде чем покупать новые автобусы.",
            pos = "noun", semanticGroup = "city_governance", fillInBlankExclusions = listOf(36901L, 36902L, 36903L, 36905L, 36906L, 36909L, 36913L),
            fillInBlankDistractors = listOf("family law", "divorce law", "marriage law", "adoption law", "inheritance law", "employment law", "immigration law", "asylum law", "traffic law", "maritime law", "military law", "space law", "privacy law", "copyright law", "trademark law", "libel law", "religious law", "wildlife law"),
            quizConflicts = listOf(36912L, 36913L)),

        WordEntity(id = 36905, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "public-private partnership", transliteration = "[ˈpʌblɪk ˈpraɪvət ˈpɑrtnərˌʃɪp]", translation = "государственно-частное партнёрство",
            definition = "A deal where a city and a firm share costs and risks of a project.",
            definitionNative = "Соглашение, где город и фирма делят расходы и риски проекта.",
            example = "The city and a building firm share the costs of the bridge in a public-private partnership.",
            exampleNative = "Город и строительная фирма делят расходы на мост в рамках public-private partnership.",
            pos = "noun", semanticGroup = "city_governance", fillInBlankExclusions = listOf(36902L, 36903L, 36904L, 36916L, 36921L),
            fillInBlankDistractors = listOf("hostile takeover", "price war", "bidding war", "trade dispute", "legal dispute", "property auction", "press conference", "phone survey", "court case", "job interview", "bank robbery", "traffic jam", "football league", "tennis match", "boxing match", "chess tournament", "singing competition", "beauty contest"),
            quizConflicts = listOf(36921L)),

        // ── city_advanced_legal (5) ────────────────────────────────────────

        WordEntity(id = 36906, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "eminent domain", transliteration = "[ˈɛmɪnənt dəˈmeɪn]", translation = "принудительное изъятие собственности государством",
            definition = "The right of the state to take private land for public use, with payment.",
            definitionNative = "Право властей забрать у владельца участок под дорогу или школу, заплатив ему.",
            example = "The state took his farm by eminent domain and paid him for the land.",
            exampleNative = "Государство забрало его ферму по праву eminent domain и заплатило ему за землю.",
            pos = "noun", semanticGroup = "city_advanced_legal", fillInBlankExclusions = listOf(36904L, 36905L, 36907L, 36908L, 36909L, 36910L, 36913L),
            fillInBlankDistractors = listOf("bank transfer", "direct debit", "online banking", "civil marriage", "public transport", "registered post", "express delivery", "home delivery", "special invitation", "word of mouth", "trial and error", "natural selection", "text message", "video call", "remote control", "night train", "air mail", "heart surgery"),
            quizConflicts = listOf(36907L, 36908L, 36910L)),

        WordEntity(id = 36907, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "easement", transliteration = "[ˈizmənt]", translation = "сервитут (право пользования чужим участком)",
            definition = "A legal right to use part of someone else's land for a set purpose.",
            definitionNative = "Законная возможность ходить через соседский двор или тянуть по нему кабель.",
            example = "The easement lets us cross our neighbour's field to reach the road.",
            exampleNative = "Этот easement позволяет нам переходить соседское поле, чтобы попасть на дорогу.",
            pos = "noun", semanticGroup = "city_advanced_legal", fillInBlankExclusions = listOf(36906L, 36908L),
            fillInBlankDistractors = listOf("mortgage", "inheritance", "insurance policy", "bank loan", "tax return", "lawsuit", "eviction", "subsidy", "pension", "divorce", "invoice", "receipt", "payslip", "refund", "dividend", "overdraft", "census", "warranty"),
            quizConflicts = listOf(36906L, 36908L, 36910L)),

        WordEntity(id = 36908, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "encumbrance", transliteration = "[ɛnˈkʌmbrəns]", translation = "обременение (на недвижимость)",
            definition = "A claim or limit on a property — like a mortgage or court order.",
            definitionNative = "Притязание или ограничение на участок — ипотека, арест и подобное.",
            example = "Before buying the flat, check for any encumbrance, such as an unpaid mortgage.",
            exampleNative = "Перед покупкой квартиры проверьте, нет ли на ней encumbrance, например невыплаченной ипотеки.",
            pos = "noun", semanticGroup = "city_advanced_legal", fillInBlankExclusions = listOf(36906L, 36907L, 36909L, 36910L, 36911L),
            fillInBlankDistractors = listOf("vacancy", "discount", "balcony", "burglar", "leak", "crack", "draught", "stain", "smell", "shortcut", "damp patch", "burst pipe", "blocked drain", "gas leak", "loose tile", "spare key", "missing key", "power cut"),
            quizConflicts = listOf(36906L, 36907L, 36910L)),

        WordEntity(id = 36909, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "home rule", transliteration = "[hoʊm rul]", translation = "местное самоуправление",
            definition = "A city's power to run its own affairs without asking the central government.",
            definitionNative = "Возможность города принимать свои нормы, не спрашивая центральные власти.",
            example = "Under home rule, the city decides local matters without asking the central government.",
            exampleNative = "При home rule город решает местные вопросы, не спрашивая центральное правительство.",
            pos = "noun", semanticGroup = "city_advanced_legal", fillInBlankExclusions = listOf(36906L, 36907L, 36908L, 36910L, 36913L),
            quizConflicts = listOf(36902L, 36903L),
            fillInBlankDistractors = listOf("house arrest", "police escort", "medical supervision", "lock and key", "general anaesthetic", "hypnosis", "water pressure", "bright sunlight", "warranty", "floodlights", "candlelight", "cross-examination", "parental supervision", "heavy snow", "moonlight", "running water")),

        WordEntity(id = 36910, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "lien", transliteration = "[lin]", translation = "залоговое право / право удержания",
            definition = "A creditor's right to hold property until a debt is paid.",
            definitionNative = "Возможность кредитора не отдавать машину или дом, пока хозяин не расплатится.",
            example = "The unpaid builder put a lien on the house, so it couldn't be sold.",
            exampleNative = "Строитель, которому не заплатили, наложил lien на дом, и его нельзя было продать.",
            pos = "noun", semanticGroup = "city_advanced_legal", fillInBlankExclusions = listOf(36909L, 36921L, 36925L),
            fillInBlankDistractors = listOf("price tag", "discount", "name plate", "burglar alarm", "security camera", "solar panel", "new roof", "balcony", "chimney", "gutter", "doorbell", "satellite dish", "flag", "lamp", "ladder", "welcome sign", "sundial", "birdhouse"),
            quizConflicts = listOf(36906L, 36907L, 36908L)),

        // ── city_admin (5) ─────────────────────────────────────────────────

        WordEntity(id = 36911, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "adjudication", transliteration = "[əˌʤudɪˈkeɪʃən]", translation = "вынесение решения (по делу)",
            definition = "The formal act of deciding a case or claim by a judge or board.",
            definitionNative = "Подведение итога спора судьёй или специальной комиссией.",
            example = "The neighbours couldn't agree, so the dispute went to a judge for adjudication.",
            exampleNative = "Соседи не смогли договориться, и спор передали судье для adjudication.",
            pos = "noun", semanticGroup = "city_admin", fillInBlankExclusions = listOf(36912L, 36913L, 36914L, 36915L),
            fillInBlankDistractors = listOf("publication", "translation", "insurance", "promotion", "donation", "demolition", "accommodation", "delivery", "storage", "repair", "recycling", "refurbishment", "exhibition", "rehearsal", "decoration", "celebration", "vaccination", "entertainment")),

        WordEntity(id = 36912, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "statutory body", transliteration = "[ˈstæʧəˌtɔri ˈbɑdi]", translation = "орган, учреждённый законом",
            definition = "An office or board created and given power by an act of law.",
            definitionNative = "Комиссия или агентство, чьи полномочия прописал парламент в особом акте.",
            example = "The water agency is a statutory body, created by a special act of parliament.",
            exampleNative = "Агентство по водоснабжению — это statutory body, созданный особым актом парламента.",
            pos = "noun", semanticGroup = "city_admin", fillInBlankExclusions = listOf(36905L, 36913L, 36914L),
            fillInBlankDistractors = listOf("family business", "family firm", "law firm", "small business", "voluntary group", "sports club", "youth movement", "charity shop", "secret society", "start-up", "book club", "fan club", "street gang", "criminal gang", "religious cult", "rock band", "pop group", "chess club"),
            quizConflicts = listOf(36904L, 36913L, 36901L)),

        WordEntity(id = 36913, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "regulatory framework", transliteration = "[ˈrɛɡjəˌlɛtɔri ˈfreɪmˌwɜrk]", translation = "нормативная база",
            definition = "The whole set of rules and bodies that govern a particular area.",
            definitionNative = "Совокупность правил и органов, управляющих какой-то сферой.",
            example = "Banks need a clear regulatory framework, so everyone knows which rules to follow.",
            exampleNative = "Банкам нужна понятная regulatory framework, чтобы все знали, каким правилам следовать.",
            pos = "noun", semanticGroup = "city_admin", fillInBlankExclusions = listOf(36904L, 36911L, 36912L, 36914L, 36915L, 36922L),
            fillInBlankDistractors = listOf("price list", "job advert", "brand logo", "phone signal", "radio signal", "street map", "shop window", "glass door", "parking space", "water supply", "weather forecast", "speaking voice", "singing voice", "family tree", "mountain view", "night sky", "photo album", "plastic bag"),
            quizConflicts = listOf(36904L, 36912L)),

        WordEntity(id = 36914, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "comptroller", transliteration = "[kənˈtroʊlər]", translation = "финансовый контролёр (города)",
            definition = "A senior officer who watches over public money and audits spending.",
            definitionNative = "Высокопоставленный чиновник, который следит за казной и проверяет траты.",
            example = "As comptroller, she checks every payment the city makes and signs off its accounts.",
            exampleNative = "На посту comptroller она проверяет каждый платёж города и утверждает его отчётность.",
            pos = "noun", semanticGroup = "city_admin", fillInBlankExclusions = listOf(36901L, 36911L, 36912L, 36913L, 36915L),
            fillInBlankDistractors = listOf("town planner", "traffic warden", "fire officer", "caretaker", "librarian", "interpreter", "tour guide", "bus driver", "weather forecaster", "gardener", "lifeguard", "paramedic", "midwife", "electrician", "florist", "hairdresser", "head chef", "goalkeeper"),
            quizConflicts = listOf(36915L, 36901L)),

        WordEntity(id = 36915, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "audit trail", transliteration = "[ˈɔdɪt treɪl]", translation = "журнал аудита / аудиторский след",
            definition = "A record showing who did what with money or papers, step by step.",
            definitionNative = "Запись, показывающая, кто и что делал с деньгами или бумагами.",
            example = "The system records every change, so the audit trail shows who edited the file and when.",
            exampleNative = "Система записывает каждое изменение, поэтому audit trail показывает, кто и когда редактировал файл.",
            pos = "noun", semanticGroup = "city_admin", fillInBlankExclusions = listOf(36911L, 36912L, 36913L, 36914L),
            quizConflicts = listOf(36914L),
            fillInBlankDistractors = listOf("search engine", "user manual", "price list", "password", "web address", "font size", "screen saver", "battery icon", "power button", "keyboard", "printer", "phone book", "job advert", "floor plan", "bus timetable", "wall calendar")),

        // ── city_planning_advanced (5) ─────────────────────────────────────

        WordEntity(id = 36916, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "transit-oriented development", transliteration = "[ˈtrænzɪt ˈɔriɛntəd dɪˈvɛləpmənt]", translation = "транспортно-ориентированная застройка",
            definition = "Building dense housing and shops near train or bus stations on purpose.",
            definitionNative = "Жильё, магазины и офисы, которые специально ставят у метро и вокзалов.",
            example = "With transit-oriented development, most people live near a station and don't need a car.",
            exampleNative = "При transit-oriented development большинство людей живёт рядом со станцией и не нуждается в машине.",
            pos = "noun", semanticGroup = "city_planning_advanced", fillInBlankExclusions = listOf(36917L, 36918L, 36919L, 36920L),
            quizConflicts = listOf(36920L, 36917L, 36918L),
            fillInBlankDistractors = listOf("urban sprawl", "motorway construction", "private parking", "heavy industry", "mass tourism", "wind power", "solar heating", "oil drilling", "organic farming", "online banking", "market research", "climate change", "space exploration", "satellite television", "video calling", "book publishing", "deep-sea fishing")),

        WordEntity(id = 36917, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "smart city", transliteration = "[smɑrt ˈsɪti]", translation = "умный город",
            definition = "A town that uses sensors and data to run traffic, lights and waste.",
            definitionNative = "Место, где датчики и данные управляют транспортом, светом и вывозом мусора.",
            example = "In a smart city, sensors tell drivers where to park and turn off unneeded street lights.",
            exampleNative = "В smart city датчики подсказывают водителям, где припарковаться, и выключают ненужные уличные фонари.",
            pos = "noun", semanticGroup = "city_planning_advanced", fillInBlankExclusions = listOf(36916L, 36918L, 36919L, 36920L),
            fillInBlankDistractors = listOf("ghost town", "mining town", "fishing village", "mountain village", "farming village", "remote village", "medieval castle", "country house", "nature reserve", "walled garden", "history museum", "tent camp", "coal mine", "Roman fort", "pine forest", "wheat field", "desert island", "fairy tale"),
            quizConflicts = listOf(36916L, 36918L)),

        WordEntity(id = 36918, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "green infrastructure", transliteration = "[ɡrin ˈɪnfrəˌstrʌkʧər]", translation = "зелёная инфраструктура",
            definition = "Parks, rain gardens and wetlands that handle water and clean the air.",
            definitionNative = "Парки, дождевые сады и болотца, которые впитывают ливни и очищают воздух.",
            example = "Rain gardens and grass roofs are green infrastructure that soaks up heavy rain in cities.",
            exampleNative = "Дождевые сады и травяные крыши — это green infrastructure, которая впитывает воду сильных дождей в городах.",
            pos = "noun", semanticGroup = "city_planning_advanced", fillInBlankExclusions = listOf(36916L, 36917L, 36919L, 36920L),
            fillInBlankDistractors = listOf("public transport", "road traffic", "heavy machinery", "farm machinery", "household waste", "toxic waste", "garden furniture", "office furniture", "computer hardware", "hotel accommodation", "street food", "protective clothing", "sports equipment", "medical equipment", "kitchen equipment", "camping gear", "hand luggage", "traditional jewellery"),
            quizConflicts = listOf(36920L, 36916L, 36917L)),

        WordEntity(id = 36919, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "walkability index", transliteration = "[ˌwɔkəˈbɪlɪti ˈɪnˌdɛks]", translation = "индекс пешеходной доступности",
            definition = "A score for how easy it is to reach shops or schools on foot.",
            definitionNative = "Оценка того, легко ли дойти на своих ногах до магазинов или школ.",
            example = "The walkability index is high here because you can reach shops and schools on foot.",
            exampleNative = "Здесь высокий walkability index, потому что до магазинов и школ можно добраться пешком.",
            pos = "noun", semanticGroup = "city_planning_advanced", fillInBlankExclusions = listOf(36916L, 36917L, 36918L, 36920L, 36923L),
            fillInBlankDistractors = listOf("crime rate", "birth rate", "unemployment rate", "inflation rate", "exchange rate", "divorce rate", "flood risk", "earthquake risk", "death rate", "infection rate", "sea level", "water pressure", "wind speed", "pollen count", "humidity level", "air temperature", "radiation level", "salt content"),
            quizConflicts = listOf(36923L)),

        WordEntity(id = 36920, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "place-making", transliteration = "[pleɪs ˈmeɪkɪŋ]", translation = "создание комфортных общественных пространств",
            definition = "Designing public spaces so people want to stop, sit and meet there.",
            definitionNative = "Превращение скучной площади в уголок, где хочется посидеть и встретиться.",
            example = "Thanks to clever place-making, the empty square now has benches, trees and happy crowds.",
            exampleNative = "Благодаря удачному place-making на пустой площади теперь есть скамейки, деревья и толпы довольных людей.",
            pos = "noun", semanticGroup = "city_planning_advanced", fillInBlankExclusions = listOf(36916L, 36917L, 36918L, 36919L),
            fillInBlankDistractors = listOf("storytelling", "film-making", "map-reading", "book-keeping", "time-keeping", "bargain-hunting", "song-writing", "dressmaking", "watchmaking", "toy-making", "cake-making", "wine-making", "code-breaking", "match-fixing", "shoplifting", "bird-watching", "fly-fishing", "ice-skating"),
            quizConflicts = listOf(36902L, 36916L, 36918L)),

        // ── city_advanced_finance (5) ──────────────────────────────────────

        WordEntity(id = 36921, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "municipal bond", transliteration = "[mjuˈnɪsəpəl bɑnd]", translation = "муниципальная облигация",
            definition = "A loan from the public to a town to pay for bridges or schools.",
            definitionNative = "Заём, который жители дают городу на мосты, школы и метро.",
            example = "She lent money to the city by buying a municipal bond that pays interest every year.",
            exampleNative = "Она одолжила деньги городу, купив municipal bond, которая каждый год приносит проценты.",
            pos = "noun", semanticGroup = "city_advanced_finance", fillInBlankExclusions = listOf(36922L, 36923L, 36924L, 36925L),
            fillInBlankDistractors = listOf("parking permit", "bus pass", "season ticket", "fishing licence", "library card", "lottery ticket", "raffle ticket", "train ticket", "museum ticket", "city map", "town house", "property guide", "guided tour", "phone card", "charity badge", "street painting", "souvenir mug", "second-hand car"),
            quizConflicts = listOf(36905L, 36924L, 36925L)),

        WordEntity(id = 36922, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "property tax assessment", transliteration = "[ˈprɑpərti tæks əˈsɛsmənt]", translation = "оценка имущества для налогообложения",
            definition = "The official estimate of what a home is worth, used to set the owner's yearly bill.",
            definitionNative = "Официальный расчёт цены жилья, от которой зависит ежегодный платёж владельца.",
            example = "The property tax assessment put the value of our house too high, so we complained.",
            exampleNative = "По property tax assessment стоимость нашего дома оказалась завышенной, поэтому мы пожаловались.",
            pos = "noun", semanticGroup = "city_advanced_finance", fillInBlankExclusions = listOf(36921L, 36923L, 36924L, 36925L),
            quizConflicts = listOf(36925L),
            fillInBlankDistractors = listOf("monthly phone bill", "electricity bill", "water meter", "parking fine", "phone contract", "health insurance card", "birth certificate", "driving test result", "school report", "speeding ticket", "medical check-up", "weather forecast", "bus timetable", "blood test", "job interview", "travel guide", "shopping list")),

        WordEntity(id = 36923, setId = 369, languagePair = "en-ru", rarity = "EPIC",
            original = "cost-of-living index", transliteration = "[kɔst əv ˈlɪvɪŋ ˈɪnˌdɛks]", translation = "индекс стоимости жизни",
            definition = "A number showing how expensive daily needs are in one place.",
            definitionNative = "Число, показывающее, насколько дороги еда, квартиры и транспорт в конкретном городе.",
            example = "The cost-of-living index went up because food, rent and bus fares became more expensive.",
            exampleNative = "Вырос cost-of-living index, потому что подорожали еда, аренда и проезд в автобусах.",
            pos = "noun", semanticGroup = "city_advanced_finance", fillInBlankExclusions = listOf(36919L, 36921L, 36922L, 36924L, 36925L),
            fillInBlankDistractors = listOf("birth rate", "literacy rate", "retirement age", "voting age", "speed limit", "exam pass mark", "noise level", "air-quality index", "sea level", "water level", "air temperature", "wind speed", "pollen count", "humidity level", "oxygen level", "blood-sugar level", "water pressure", "earthquake risk"),
            quizConflicts = listOf(36919L)),

        WordEntity(id = 36924, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "general fund", transliteration = "[ˈʤɛnərəl fʌnd]", translation = "общий фонд бюджета",
            definition = "The main pot of money a city uses for day-to-day services.",
            definitionNative = "Главный денежный котёл города для повседневных нужд.",
            example = "Street cleaning has no separate budget, so the city pays for it from the general fund.",
            exampleNative = "На уборку улиц нет отдельного бюджета, поэтому город оплачивает её из general fund.",
            pos = "noun", semanticGroup = "city_advanced_finance", fillInBlankExclusions = listOf(36921L, 36922L, 36923L, 36925L),
            quizConflicts = listOf(36921L, 36925L),
            fillInBlankDistractors = listOf("phone bill", "tax return", "price list", "bank statement", "front desk", "police station", "public library", "school canteen", "bus station", "car park", "main square", "town clock", "war memorial", "swimming pool", "recycling bin", "side entrance", "fire engine")),

        WordEntity(id = 36925, setId = 369, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "levy", transliteration = "[ˈlɛvi]", translation = "сбор / налог",
            definition = "A charge that an authority imposes on people to raise public money.",
            definitionNative = "Обязательный платёж, который власти требуют с людей на общие нужды.",
            example = "Every hotel guest pays a small levy, which the city spends on its parks and beaches.",
            exampleNative = "Каждый гость отеля платит небольшой levy, который город тратит на парки и пляжи.",
            pos = "noun", semanticGroup = "city_advanced_finance", fillInBlankExclusions = listOf(36921L, 36922L, 36923L, 36924L),
            quizConflicts = listOf(36921L, 36922L, 36924L),
            fillInBlankDistractors = listOf("salary", "wage", "pension", "dividend", "scholarship", "refund", "discount", "profit", "budget", "mortgage", "receipt", "coupon", "voucher", "payslip", "compliment", "visit", "passport")),
    )
}
