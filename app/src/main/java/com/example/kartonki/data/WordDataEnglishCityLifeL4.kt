package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Городская жизнь и услуги (level 4, профессиональный).
 *
 * Set 368: «Городская жизнь и услуги» — профессиональная лексика
 * (бюрократия, городское планирование, civic services, базовое право,
 * муниципальная инфраструктура).
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY — два смежных уровня шкалы.
 *
 * Тема намеренно отделена от темы «Город» (sets 287–291): здесь — административный,
 * процедурный и сервисный слой городской жизни (бумаги, слушания, ордера на пандус),
 * а не пространственная морфология.
 *
 * Слова setId=368 не пересекаются ни с одним из существующих сетов «Город» (288–291),
 * «Право» (220–221) или «Политика» (236–237, 330–331) — проверено grep.
 *
 * SemanticGroups (5 × 5):
 *   city_bureaucracy        — application form, processing time, supporting documents,
 *                             eligibility criteria, expiration date
 *   city_planning           — floor area ratio, master plan, urban renewal,
 *                             mixed-use development, density bonus
 *   city_civic_services     — civic duty, voter registration, town hall meeting,
 *                             public hearing, freedom of information
 *   city_legal_basics       — power of attorney, notarized copy, sworn statement,
 *                             legal standing, statute of limitations
 *   city_infrastructure     — public works, water main, fiber rollout,
 *                             accessibility ramp, road resurfacing
 *
 * Word IDs: 36801..36825 (setId × 100 + position).
 *
 * Все 25 слов помечены isFillInBlankSafe = false: примеры из бюрократическо-
 * административной лексики неизбежно содержат generic-конструкции типа
 * «You must submit a ___» / «Please bring a ___», где в пропуск встаёт
 * любой из соседей. fillInBlankExclusions заполняется pipeline-ом после фиксации.
 */
object WordDataEnglishCityLifeL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 368,
            languagePair = "en-ru",
            orderIndex = 368,
            name = "Городская жизнь и услуги",
            description = "Профессиональный уровень: бюрократия, городское планирование, муниципальные услуги",
            topic = "Городская жизнь и услуги",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── city_bureaucracy (5) ──────────────────────────────────────────

        WordEntity(id = 36801, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "application form", transliteration = "[ˌæpləˈkeɪʃən fɔːrm]", translation = "анкета / бланк заявления",
            definition = "An official paper you fill in to ask for a permit, job or grant.",
            definitionNative = "Бумага или страница на сайте с пустыми полями: её заполняют, прося разрешение, работу или грант.",
            example = "Fill in every box on the application form, or we can't consider you for the job.",
            exampleNative = "Заполните все поля в application form, иначе мы не сможем рассмотреть вас на эту должность.",
            pos = "noun", semanticGroup = "city_bureaucracy", fillInBlankExclusions = listOf(36802L, 36803L, 36804L, 36805L, 36816L, 36818L),
            fillInBlankDistractors = listOf("business card", "name badge", "job advert", "price list", "phone bill", "safety notice", "floor plan", "road map", "train ticket", "birthday card", "press release", "street sign", "user manual", "number plate", "shop window", "parking fine", "coffee menu", "bank note"),
            quizConflicts = listOf(36803L)),

        WordEntity(id = 36802, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "processing time", transliteration = "[ˈprɑːsesɪŋ taɪm]", translation = "срок рассмотрения",
            definition = "The number of days an office needs to handle your paper request.",
            definitionNative = "Число дней, за которое ведомство обрабатывает поданную бумагу.",
            example = "The normal processing time for a visa is three weeks, so apply early.",
            exampleNative = "Обычный processing time для визы — три недели, поэтому подавайте документы заранее.",
            pos = "noun", semanticGroup = "city_bureaucracy", fillInBlankExclusions = listOf(36801L, 36803L, 36804L, 36805L),
            fillInBlankDistractors = listOf("application fee", "photo size", "reference number", "office address", "phone number", "entry fee", "service charge", "exchange rate", "price list", "front desk", "waiting room", "job title", "dress code", "baggage allowance", "sales tax", "email address", "seating plan", "room temperature"),
            quizConflicts = listOf(36820L, 36805L)),

        WordEntity(id = 36803, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "supporting documents", transliteration = "[səˈpɔːrtɪŋ ˈdɑːkjəmənts]", translation = "подтверждающие документы",
            definition = "Extra papers — bills, IDs, letters — that prove what your form claims.",
            definitionNative = "Дополнительные бумаги — счета, справки, письма, — которые доказывают, что вы написали правду.",
            example = "Send the form with supporting documents, such as a payslip and a copy of your passport.",
            exampleNative = "Отправьте бланк вместе с supporting documents, например расчётным листком и копией паспорта.",
            pos = "noun", semanticGroup = "city_bureaucracy", fillInBlankExclusions = listOf(36801L, 36802L, 36804L, 36805L),
            fillInBlankDistractors = listOf("opening hours", "safety instructions", "travel brochures", "business cards", "postage stamps", "sample questions", "wedding invitations", "greeting cards", "family photos", "theatre tickets", "shopping lists", "fashion magazines", "spare keys", "price tags", "concert posters", "crossword puzzles", "cooking recipes", "holiday postcards"),
            quizConflicts = listOf(36801L, 36818L, 36817L)),

        WordEntity(id = 36804, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "eligibility criteria", transliteration = "[ˌelɪdʒəˈbɪləti kraɪˈtɪriə]", translation = "критерии отбора",
            definition = "The list of rules a person must meet to qualify for a benefit.",
            definitionNative = "Требования, которые человек должен выполнить, чтобы получить льготу или право участвовать.",
            example = "He earned too much to meet the eligibility criteria for free housing.",
            exampleNative = "Он зарабатывал слишком много, чтобы соответствовать eligibility criteria для получения бесплатного жилья.",
            pos = "noun", semanticGroup = "city_bureaucracy", fillInBlankExclusions = listOf(36801L, 36802L, 36803L, 36805L),
            fillInBlankDistractors = listOf("opening hours", "safety instructions", "phone numbers", "job titles", "waiting rooms", "street names", "parking spaces", "email addresses", "building materials", "house keys", "spare rooms", "front doors", "night shifts", "bank holidays", "city maps", "garden fences", "train tickets", "road signs", "traffic lights"),
            quizConflicts = listOf(36819L)),

        WordEntity(id = 36805, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "expiration date", transliteration = "[ˌekspəˈreɪʃən deɪt]", translation = "дата окончания срока действия",
            definition = "The day after which a card, permit or paper no longer works.",
            definitionNative = "День, после которого карта, пропуск или паспорт уже не работают.",
            example = "The expiration date on this card was yesterday, so it no longer works.",
            exampleNative = "На этой карточке expiration date — вчерашнее число, поэтому она больше не работает.",
            pos = "noun", semanticGroup = "city_bureaucracy", fillInBlankExclusions = listOf(36801L, 36802L, 36803L, 36804L),
            fillInBlankDistractors = listOf("account number", "security code", "signature strip", "credit limit", "phone number", "bank logo", "home address", "surname", "first name", "job title", "branch name", "contact number", "magnetic strip", "barcode", "postcode", "hologram", "photo", "interest rate"),
            quizConflicts = listOf(36802L, 36820L)),

        // ── city_planning (5) ─────────────────────────────────────────────

        WordEntity(id = 36806, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "floor area ratio", transliteration = "[flɔːr ˈeriə ˈreɪʃoʊ]", translation = "коэффициент плотности застройки",
            definition = "A number comparing all the indoor space of a building with the size of its plot.",
            definitionNative = "Число, которое сравнивает площадь всех этажей здания с размером его участка.",
            example = "A higher floor area ratio lets builders add more storeys on the same plot.",
            exampleNative = "Более высокий floor area ratio позволяет строителям добавить этажей на том же участке.",
            pos = "noun", semanticGroup = "city_planning", fillInBlankExclusions = listOf(36807L, 36808L, 36809L, 36810L),
            fillInBlankDistractors = listOf("interest rate", "parking fee", "noise level", "crime rate", "speed limit", "water bill", "entrance fee", "heating bill", "sales tax", "minimum wage", "birth rate", "unemployment rate", "ticket price", "petrol price", "room temperature", "sea level", "wind speed", "test score"),
            quizConflicts = listOf(36809L, 36810L)),

        WordEntity(id = 36807, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "master plan", transliteration = "[ˈmæstər plæn]", translation = "генеральный план",
            definition = "A long-term map showing how a town will grow over twenty years.",
            definitionNative = "Долгосрочная карта, показывающая, как город будет расти лет двадцать.",
            example = "The city's master plan shows where new roads, parks and schools will go over twenty years.",
            exampleNative = "Городской master plan показывает, где за двадцать лет появятся новые дороги, парки и школы.",
            pos = "noun", semanticGroup = "city_planning", fillInBlankExclusions = listOf(36806L, 36808L, 36809L, 36810L),
            quizConflicts = listOf(36808L, 36809L),
            fillInBlankDistractors = listOf("bus timetable", "phone book", "water supply", "bus fleet", "main library", "train station", "crime rate", "birth rate", "coat of arms", "weather forecast", "fire brigade", "opera house", "football team", "night market", "swimming pool", "town clock", "food festival")),

        WordEntity(id = 36808, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "urban renewal", transliteration = "[ˈɜːrbən rɪˈnuːəl]", translation = "реновация городских районов",
            definition = "A big city programme to tear down old blocks and build modern ones.",
            definitionNative = "Программа властей: снести старые кварталы и поставить на их месте новые.",
            example = "The urban renewal project replaced empty factories with modern flats and small parks.",
            exampleNative = "В рамках проекта urban renewal пустующие заводы заменили современными квартирами и небольшими парками.",
            pos = "noun", semanticGroup = "city_planning", fillInBlankExclusions = listOf(36806L, 36807L, 36809L, 36810L, 36821L),
            fillInBlankDistractors = listOf("road safety", "noise reduction", "litter collection", "traffic control", "flu prevention", "street music", "beach cleaning", "oral history", "family history", "school theatre", "folk music", "language exchange", "blood donation", "bird watching", "film restoration", "wildlife photography", "polar research", "space exploration"),
            quizConflicts = listOf(36809L, 36821L, 36807L)),

        WordEntity(id = 36809, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mixed-use development", transliteration = "[ˌmɪkstˈjuːs dɪˈveləpmənt]", translation = "многофункциональный комплекс",
            definition = "A project that puts homes, shops and offices together in one area.",
            definitionNative = "Проект, где в одном квартале собраны жильё, магазины и офисы.",
            example = "Our mixed-use development has a bakery downstairs, offices above it and flats at the top.",
            exampleNative = "В нашем mixed-use development внизу пекарня, над ней офисы, а наверху квартиры.",
            pos = "noun", semanticGroup = "city_planning", fillInBlankExclusions = listOf(36806L, 36807L, 36808L, 36810L),
            fillInBlankDistractors = listOf("car park", "bus shelter", "football pitch", "swimming pool", "picnic area", "bicycle lane", "city square", "zebra crossing", "tennis court", "golf course", "stone bridge", "railway tunnel", "garden shed", "tree house", "phone box", "camping site", "mobile home", "ski slope"),
            quizConflicts = listOf(36808L, 36810L, 36806L, 36807L)),

        WordEntity(id = 36810, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "density bonus", transliteration = "[ˈdensəti ˈboʊnəs]", translation = "бонус к плотности застройки",
            definition = "Permission to build taller in exchange for cheap homes or green space.",
            definitionNative = "Право сделать дом выше обычной нормы в обмен на дешёвые квартиры или сквер.",
            example = "The density bonus let the developer add two extra floors in return for cheap flats.",
            exampleNative = "Благодаря density bonus застройщик смог добавить два дополнительных этажа в обмен на дешёвые квартиры.",
            pos = "noun", semanticGroup = "city_planning", fillInBlankExclusions = listOf(36806L, 36807L, 36809L),
            fillInBlankDistractors = listOf("parking fine", "noise complaint", "rent increase", "water bill", "price list", "burst pipe", "power cut", "job advert", "safety helmet", "swimming pool", "traffic jam", "bus strike", "street party", "fire alarm", "weather forecast", "lunch break", "train delay", "speeding ticket"),
            quizConflicts = listOf(36809L, 36806L)),

        // ── city_civic_services (5) ───────────────────────────────────────

        WordEntity(id = 36811, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "civic duty", transliteration = "[ˈsɪvɪk ˈduːti]", translation = "гражданский долг",
            definition = "Something people owe their community, such as voting, sitting on a jury or paying tax.",
            definitionNative = "То, чем каждый житель обязан обществу: например, платить налоги или быть присяжным.",
            example = "He reported the broken streetlight because he felt it was his civic duty.",
            exampleNative = "Он сообщил о сломанном фонаре, потому что считал это своим civic duty.",
            pos = "noun", semanticGroup = "city_civic_services", fillInBlankExclusions = listOf(36812L, 36813L, 36814L, 36815L),
            fillInBlankDistractors = listOf("job title", "home address", "family name", "natural talent", "travel insurance", "first language", "lunch break", "bank balance", "exam result", "summer holiday", "birthday present", "favourite song", "blood type", "shoe size", "musical taste", "secret recipe", "best friend", "winning ticket"),
            quizConflicts = listOf(36812L)),

        WordEntity(id = 36812, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "voter registration", transliteration = "[ˈvoʊtər ˌredʒɪˈstreɪʃən]", translation = "регистрация избирателей",
            definition = "Putting your name on the official list so you can cast a ballot.",
            definitionNative = "Внесение имени в официальный список, чтобы потом опустить бюллетень в урну.",
            example = "At the voter registration desk, they added her name to the list for the election.",
            exampleNative = "У стойки voter registration её имя внесли в список для выборов.",
            pos = "noun", semanticGroup = "city_civic_services", fillInBlankExclusions = listOf(36811L, 36813L, 36814L, 36815L),
            fillInBlankDistractors = listOf("lost property", "tourist information", "visa renewal", "tax refund", "medical records", "customer complaints", "parcel collection", "library returns", "currency exchange", "car hire", "baggage claim", "airport check-in", "hotel reception", "theatre booking", "ticket collection", "ski rental", "bike repair", "gift wrapping"),
            quizConflicts = listOf(36811L)),

        WordEntity(id = 36813, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "town hall meeting", transliteration = "[ˈtaʊn hɔːl ˈmiːtɪŋ]", translation = "встреча властей с горожанами",
            definition = "An open gathering where locals talk directly with their elected leaders.",
            definitionNative = "Открытое собрание, где жители напрямую задают вопросы мэру и чиновникам.",
            example = "The mayor held a town hall meeting to hear residents' complaints about the noisy bus station.",
            exampleNative = "Мэр провёл town hall meeting, чтобы выслушать жалобы жителей на шумный автовокзал.",
            pos = "noun", semanticGroup = "city_civic_services", fillInBlankExclusions = listOf(36811L, 36812L, 36814L, 36815L),
            quizConflicts = listOf(36814L),
            fillInBlankDistractors = listOf("charity auction", "book fair", "film festival", "flower show", "wedding reception", "fire drill", "garage sale", "cooking class", "birthday party", "dance contest", "chess tournament", "beauty contest", "wine tasting", "fashion show", "singing competition", "music concert", "surprise party")),

        WordEntity(id = 36814, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "public hearing", transliteration = "[ˈpʌblɪk ˈhɪrɪŋ]", translation = "публичные слушания",
            definition = "A legal session where any resident can speak before a decision is made.",
            definitionNative = "Официальное заседание, где любой житель может выступить до принятия решения.",
            example = "Residents spoke for and against the new road at a public hearing before the final decision.",
            exampleNative = "На public hearing перед окончательным решением жители высказались за и против новой дороги.",
            pos = "noun", semanticGroup = "city_civic_services", fillInBlankExclusions = listOf(36811L, 36812L, 36813L, 36815L),
            fillInBlankDistractors = listOf("school play", "film premiere", "flower show", "bake sale", "folk concert", "birthday party", "fashion show", "piano recital", "puppet show", "swimming race", "bicycle race", "boxing match", "ballet class", "chess final", "cooking contest", "magic show", "singing lesson", "wine tasting"),
            quizConflicts = listOf(36813L)),

        WordEntity(id = 36815, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "freedom of information", transliteration = "[ˈfriːdəm əv ˌɪnfərˈmeɪʃən]", translation = "свобода доступа к информации",
            definition = "The legal right of any person to ask for and get government records.",
            definitionNative = "Право любого гражданина запросить и получить документы из госорганов.",
            example = "The reporter sent a freedom of information request to see the council's old spending records.",
            exampleNative = "Журналист отправил запрос в рамках freedom of information, чтобы увидеть старые отчёты о расходах совета.",
            pos = "noun", semanticGroup = "city_civic_services", fillInBlankExclusions = listOf(36811L, 36812L, 36813L, 36814L, 36820L),
            fillInBlankDistractors = listOf("bank loan", "pay rise", "visa", "refund", "transfer", "parking", "credit card", "repair", "holiday", "room service", "table booking", "seat change", "late checkout", "pizza delivery", "blood test", "marriage", "song", "taxi"),
            quizConflicts = listOf(36819L)),

        // ── city_legal_basics (5) ─────────────────────────────────────────

        WordEntity(id = 36816, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "power of attorney", transliteration = "[ˈpaʊər əv əˈtɜːrni]", translation = "доверенность",
            definition = "A signed paper letting one person act legally on behalf of another.",
            definitionNative = "Подписанная бумага, которая позволяет одному человеку действовать за другого.",
            example = "She signed a power of attorney so her son could sell the house.",
            exampleNative = "Она подписала power of attorney, чтобы сын мог продать дом.",
            pos = "noun", semanticGroup = "city_legal_basics", fillInBlankExclusions = listOf(36817L, 36818L, 36819L, 36820L),
            quizConflicts = listOf(36817L, 36818L),
            fillInBlankDistractors = listOf("job offer", "book contract", "delivery note", "peace treaty", "record deal", "school report", "guest book", "library card", "parking ticket", "birthday card", "thank-you note", "postcard", "name badge", "football shirt", "concert programme", "photograph", "plaster cast")),

        WordEntity(id = 36817, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "notarized copy", transliteration = "[ˈnoʊtəraɪzd ˈkɑːpi]", translation = "нотариально заверенная копия",
            definition = "A duplicate paper stamped by a licensed official to prove it matches the original.",
            definitionNative = "Дубликат бумаги с печатью особого юриста: тот подтвердил, что всё совпадает с оригиналом.",
            example = "The bank won't accept a simple photo; it needs a notarized copy of your birth certificate.",
            exampleNative = "Банк не примет простое фото — ему нужна notarized copy вашего свидетельства о рождении.",
            pos = "noun", semanticGroup = "city_legal_basics", fillInBlankExclusions = listOf(36816L, 36818L, 36819L, 36820L),
            fillInBlankDistractors = listOf("rough draft", "quick summary", "vague description", "blurred photo", "false translation", "blank page", "missing page", "torn corner", "spoken version", "secret version", "handmade version", "pencil sketch", "funny drawing", "colourful poster", "plastic model", "comic version", "broken frame", "short history"),
            quizConflicts = listOf(36816L, 36818L, 36803L)),

        WordEntity(id = 36818, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sworn statement", transliteration = "[swɔːrn ˈsteɪtmənt]", translation = "письменные показания под присягой",
            definition = "A signed paper where you promise the words inside are fully true.",
            definitionNative = "Подписанная бумага, где человек клянётся, что всё написанное — правда.",
            example = "If her sworn statement is false, the witness could go to prison.",
            exampleNative = "Если её sworn statement окажутся ложными, свидетельница может попасть в тюрьму.",
            pos = "noun", semanticGroup = "city_legal_basics", fillInBlankExclusions = listOf(36803L, 36816L, 36817L, 36819L, 36820L),
            fillInBlankDistractors = listOf("book review", "restaurant review", "travel blog", "quiz answer", "crossword answer", "weather forecast", "opening line", "dinner invitation", "shopping list", "holiday plan", "bedtime story", "ghost story", "love poem", "birthday wish", "family recipe", "singing voice", "pearl necklace", "hair colour"),
            quizConflicts = listOf(36816L, 36817L, 36803L)),

        WordEntity(id = 36819, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "legal standing", transliteration = "[ˈliːɡəl ˈstændɪŋ]", translation = "право на обращение в суд",
            definition = "The right of a person or group to bring a complaint before a court.",
            definitionNative = "Возможность подать иск, потому что дело касается именно тебя.",
            example = "The judge said she had no legal standing because the dispute didn't concern her at all.",
            exampleNative = "Судья сказал, что у неё нет legal standing, потому что спор её совсем не касался.",
            pos = "noun", semanticGroup = "city_legal_basics", fillInBlankExclusions = listOf(36811L, 36816L, 36817L, 36818L, 36820L),
            fillInBlankDistractors = listOf("work experience", "medical training", "travel insurance", "driving licence", "birth certificate", "bank account", "family doctor", "spare time", "pocket money", "loose change", "musical talent", "table manners", "phone signal", "hot water", "running water", "fresh air", "front garden", "winter coat"),
            quizConflicts = listOf(36804L, 36815L)),

        WordEntity(id = 36820, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "statute of limitations", transliteration = "[ˈstætʃuːt əv ˌlɪməˈteɪʃənz]", translation = "срок исковой давности",
            definition = "The deadline after which a complaint can no longer be filed in court.",
            definitionNative = "Время, за которое нужно успеть подать жалобу судье: опоздал — и дело не примут.",
            example = "He sued twenty years too late and lost because of the statute of limitations.",
            exampleNative = "Он подал в суд на двадцать лет позже, чем нужно, и проиграл из-за statute of limitations.",
            pos = "noun", semanticGroup = "city_legal_basics", fillInBlankExclusions = listOf(36816L, 36817L, 36818L, 36819L),
            fillInBlankDistractors = listOf("shortage of chairs", "size of the room", "rules of chess", "laws of physics", "cost of petrol", "price of coffee", "lack of parking", "time of year", "state of the roads", "change of season", "sound of traffic", "smell of paint", "view from the window", "colour of his tie", "taste of the soup", "history of art", "speed of light", "choice of music"),
            quizConflicts = listOf(36802L, 36805L)),

        // ── city_infrastructure (5) ───────────────────────────────────────

        WordEntity(id = 36821, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "public works", transliteration = "[ˈpʌblɪk wɜːrks]", translation = "строительство общественных объектов",
            definition = "City building projects, like roads, sewers and bridges, paid for from the budget.",
            definitionNative = "Городские проекты — дороги, мосты, канализация — оплаченные из бюджета.",
            example = "The city spends this money on public works, such as bridges, roads and sewers.",
            exampleNative = "Город тратит эти деньги на public works, например на мосты, дороги и канализацию.",
            pos = "noun", semanticGroup = "city_infrastructure", fillInBlankExclusions = listOf(36808L, 36822L, 36823L, 36824L, 36825L),
            fillInBlankDistractors = listOf("street festivals", "police cars", "school lunches", "library books", "health checks", "staff uniforms", "evening classes", "summer concerts", "sports events", "firework displays", "Christmas lights", "office parties", "art classes", "language courses", "museum tickets", "holiday camps", "music lessons", "tourist maps"),
            quizConflicts = listOf(36808L, 36825L, 36822L, 36823L)),

        WordEntity(id = 36822, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "water main", transliteration = "[ˈwɔːtər meɪn]", translation = "водопроводная магистраль",
            definition = "The big underground pipe that feeds the taps of a whole street.",
            definitionNative = "Толстая труба под землёй, которая питает краны во всех домах улицы.",
            example = "When the water main burst, the street flooded and every kitchen tap ran dry.",
            exampleNative = "Когда прорвало water main, улицу затопило, а во всех кухонных кранах пропала вода.",
            pos = "noun", semanticGroup = "city_infrastructure", fillInBlankExclusions = listOf(36821L, 36823L, 36824L, 36825L),
            fillInBlankDistractors = listOf("car tyre", "bicycle tyre", "blood vessel", "shopping bag", "paper bag", "bin bag", "air bed", "beach ball", "rubber ring", "party balloon", "soap bubble", "football", "tennis ball", "cushion", "tomato", "sausage", "popcorn bag", "hot-air balloon"),
            quizConflicts = listOf(36821L)),

        WordEntity(id = 36823, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "fibre rollout", transliteration = "[ˈfaɪbər ˈroʊlaʊt]", translation = "прокладка оптоволокна",
            definition = "The work of laying fast internet cables street by street across town.",
            definitionNative = "Работы, при которых кабели быстрого интернета тянут улица за улицей по всему городу.",
            example = "Thanks to the fibre rollout, our village finally has fast internet in every house.",
            exampleNative = "Благодаря fibre rollout в каждом доме нашей деревни наконец есть быстрый интернет.",
            pos = "noun", semanticGroup = "city_infrastructure", fillInBlankExclusions = listOf(36808L, 36821L, 36822L, 36824L, 36825L),
            fillInBlankDistractors = listOf("bus service", "water supply", "street lighting", "heating system", "gas pipeline", "recycling scheme", "bridge repair", "road closure", "milk delivery", "flood barrier", "litter collection", "speed limit", "bus timetable", "harvest festival", "farmers' market", "bird sanctuary", "church choir", "swimming pool"),
            quizConflicts = listOf(36821L)),

        WordEntity(id = 36824, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "accessibility ramp", transliteration = "[əkˌsesəˈbɪləti ræmp]", translation = "пандус для маломобильных",
            definition = "A gentle slope built for wheelchairs and prams next to the steps.",
            definitionNative = "Пологий съезд рядом с лестницей — для инвалидных и детских колясок.",
            example = "He uses the accessibility ramp because his wheelchair can't go up the steps.",
            exampleNative = "Он пользуется accessibility ramp, потому что его коляска не может подняться по ступенькам.",
            pos = "noun", semanticGroup = "city_infrastructure",
            fillInBlankDistractors = listOf("fire escape", "spiral staircase", "stepladder", "front desk", "door handle", "bicycle rack", "coat rack", "letter box", "phone box", "ticket machine", "vending machine", "climbing wall", "diving board", "water slide", "hand dryer", "umbrella stand", "photo booth")),

        WordEntity(id = 36825, setId = 368, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "road resurfacing", transliteration = "[roʊd ˌriːˈsɜːrfəsɪŋ]", translation = "обновление дорожного покрытия",
            definition = "Laying a fresh top layer of asphalt over a tired old street.",
            definitionNative = "Укладка свежего слоя асфальта поверх старой разбитой улицы.",
            example = "After the road resurfacing, the bumpy street was as smooth as a skating rink.",
            exampleNative = "После road resurfacing ухабистая улица стала гладкой, как каток.",
            pos = "noun", semanticGroup = "city_infrastructure", fillInBlankExclusions = listOf(36808L, 36821L, 36822L, 36823L, 36824L),
            fillInBlankDistractors = listOf("bin collection", "window cleaning", "lamp replacement", "tree trimming", "roof repair", "house painting", "traffic jam", "burst pipe", "gas leak", "power cut", "bus strike", "street parade", "summer carnival", "car wash", "school run", "fun run", "fire drill", "noise complaint"),
            quizConflicts = listOf(36821L)),
    )
}
