package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Интернет и соцсети (L4, RARE+EPIC).
 *
 * Set 393: «Интернет и соцсети» — профессиональный.
 *          Сетевые протоколы (HTTPS, TLS, DNS, CDN, API gateway), профильная
 *          безопасность (spear-phishing, sandbox escape, exfiltration, hashing,
 *          cipher suite), работа с данными (telemetry pipeline, anonymization,
 *          aggregation, cookie consent, data minimization), регулирование (GDPR,
 *          takedown notice, content policy, right to erasure, safe harbor) и
 *          продвинутый бизнес-маркетинг (LTV, CAC, retention curve, attribution
 *          model, stickiness) — лексика B2-C1, какой пользуются инженеры,
 *          юристы и продакты в IT.
 *
 * Тема «Интернет и соцсети» — продолжение L1 (set 390), L2 (set 391), L3 (set 392).
 * Все 25 слов проверены grep'ом по `original = "..."` против WordDataEnglish*.kt:
 *   - HTTPS, TLS, DNS, CDN, "API gateway"     — отсутствуют
 *   - "spear-phishing", "sandbox escape"      — отсутствуют (sandbox занят, но фраза свободна)
 *   - exfiltration, "cipher suite", hashing   — отсутствуют
 *   - "telemetry pipeline", anonymization, aggregation, "cookie consent",
 *     "data minimization" — отсутствуют (telemetry есть в TechL5, "cookie" есть в food
 *     наборе, но составные фразы "telemetry pipeline" и "cookie consent" уникальны)
 *   - GDPR, "takedown notice", "content policy", "right to erasure", "safe harbor" —
 *     отсутствуют (takedown один в L2, "takedown notice" — отдельная лексема)
 *   - LTV, CAC, "retention curve", "attribution model", stickiness — отсутствуют
 *
 * Т.к. одиночные слова "telemetry", "takedown", "retention", "attribution", "sandbox",
 * "consent", "policy" заняты в других сетах, в L4 используются составные термины
 * ("telemetry pipeline", "takedown notice", "retention curve", "attribution model",
 * "sandbox escape", "cookie consent", "content policy"), которые в базе ещё нет.
 *
 * Распределение редкости: 17 EPIC + 8 RARE — два смежных уровня (B2 + C1).
 *
 * SemanticGroups (5 × 5):
 *   internet_l4_protocols       — HTTPS, TLS, DNS, CDN, "API gateway"
 *   internet_l4_security_pro    — "spear-phishing", "sandbox escape", exfiltration,
 *                                 hashing, "cipher suite"
 *   internet_l4_data            — "telemetry pipeline", anonymization, aggregation,
 *                                 "cookie consent", "data minimization"
 *   internet_l4_governance      — GDPR, "takedown notice", "content policy",
 *                                 "right to erasure", "safe harbor"
 *   internet_l4_business_pro    — LTV, CAC, "retention curve", "attribution model",
 *                                 stickiness
 *
 * Word IDs: setId × 100 + position (39301..39325).
 *
 * fillInBlankExclusions / isFillInBlankSafe — не выставлены здесь (defaults в
 * WordEntity). FILL_IN_BLANK pipeline инжектит их централизованно после wave;
 * если поставить их заранее, pipeline пропустит запись (известный баг).
 */
object WordDataEnglishInternetL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 393,
            languagePair = "en-ru",
            orderIndex = 393,
            name = "Интернет и соцсети",
            description = "Протоколы, безопасность профи, данные и регулирование",
            topic = "Интернет и соцсети",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 393 — Интернет и соцсети: профессиональный (L4, RARE+EPIC)   ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── internet_l4_protocols (5) ─────────────────────────────────────

        WordEntity(id = 39301, setId = 393, languagePair = "en-ru", rarity = "RARE",
            original = "HTTPS", transliteration = "[ˌeɪʧ ti ti pi ˈɛs]", translation = "защищённый веб-протокол",
            definition = "The secure way your browser exchanges pages with a site so outsiders can't read them.",
            definitionNative = "Способ обмена страницами между браузером и сайтом, при котором посторонние их не прочтут.",
            example = "Check that the bank's web address starts with HTTPS before you enter your password.",
            exampleNative = "Прежде чем вводить пароль, проверьте, что веб-адрес банка начинается с HTTPS.",
            pos = "noun", semanticGroup = "internet_l4_protocols", fillInBlankExclusions = listOf(39302L, 39303L, 39304L, 39305L),
            quizConflicts = listOf(39310L, 39302L, 39303L),
            fillInBlankDistractors = listOf("HTML", "CSS", "SEO", "SMS", "PDF", "RAM", "CPU", "GPS", "USB", "JPEG", "PIN", "LED", "SIM", "HDMI", "MP3", "CCTV", "FAQ", "ATM")),

        WordEntity(id = 39302, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "TLS", transliteration = "[ˌti ɛl ˈɛs]", translation = "протокол шифрования соединения",
            definition = "The standard that builds a secret tunnel between two computers, hiding the bytes from outsiders.",
            definitionNative = "Стандарт, который строит тайный туннель между двумя компьютерами и прячет байты от чужих глаз.",
            example = "The server uses TLS to encrypt data as it travels between two computers.",
            exampleNative = "Сервер использует TLS, чтобы шифровать данные на пути между двумя компьютерами.",
            pos = "noun", semanticGroup = "internet_l4_protocols", fillInBlankExclusions = listOf(39301L, 39303L, 39304L, 39305L),
            fillInBlankDistractors = listOf("HTML", "CSS", "RSS", "SEO", "SMS", "PDF", "OCR", "UX", "JPEG", "PNG", "GPS", "USB", "HDMI", "MP3", "LED", "CCTV", "LCD", "DVD", "CAD"),
            quizConflicts = listOf(39309L, 39301L, 39310L)),

        WordEntity(id = 39303, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "DNS", transliteration = "[ˌdi ɛn ˈɛs]", translation = "система доменных имён",
            definition = "The phonebook of the internet that turns addresses like example.com into numbers.",
            definitionNative = "Телефонная книга интернета, которая превращает адреса вроде example.com в числа.",
            example = "Without DNS, we would have to type long numbers instead of website names.",
            exampleNative = "Без DNS нам пришлось бы вводить длинные числа вместо названий сайтов.",
            pos = "noun", semanticGroup = "internet_l4_protocols", fillInBlankExclusions = listOf(39301L, 39302L, 39304L, 39305L),
            fillInBlankDistractors = listOf("HTML", "HTTPS", "TLS", "CSS", "VPN", "RSS", "SEO", "SMS", "GPS", "PDF", "USB", "CCTV", "RAM", "MP3", "HDMI", "JPEG", "LED", "CAD"),
            quizConflicts = listOf(39304L, 39305L, 39301L)),

        WordEntity(id = 39304, setId = 393, languagePair = "en-ru", rarity = "RARE",
            original = "CDN", transliteration = "[ˌsi di ˈɛn]", translation = "сеть доставки контента",
            definition = "A worldwide cluster of servers that keeps copies of files near every user for speed.",
            definitionNative = "Всемирная связка серверов, что держит копии файлов рядом с каждым пользователем для скорости.",
            example = "The firm uses a CDN to store copies of its videos close to viewers worldwide.",
            exampleNative = "Фирма использует CDN, чтобы хранить копии своих видео поближе к зрителям по всему миру.",
            pos = "noun", semanticGroup = "internet_l4_protocols", fillInBlankExclusions = listOf(39301L, 39302L, 39303L),
            fillInBlankDistractors = listOf("VPN", "PDF", "JPEG", "GIF", "CPU", "GUI", "QR code", "CSS file", "PIN", "GPS", "PhD", "CEO", "DJ", "CV", "VR headset", "DIY kit", "PR stunt"),
            quizConflicts = listOf(39305L, 39303L)),

        WordEntity(id = 39305, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "API gateway", transliteration = "[ˌeɪ pi ˈaɪ ˈɡeɪtˌweɪ]", translation = "шлюз программных интерфейсов",
            definition = "The single front door that routes app requests to the right back-end service inside.",
            definitionNative = "Единая входная дверь, что направляет запросы приложения в нужную внутреннюю службу.",
            example = "Every app request passes through the API gateway, which sends it to the right service.",
            exampleNative = "Каждый запрос приложения проходит через API gateway, который направляет его в нужный сервис.",
            pos = "noun", semanticGroup = "internet_l4_protocols", fillInBlankExclusions = listOf(39301L, 39302L, 39303L, 39304L),
            quizConflicts = listOf(39304L, 39303L),
            fillInBlankDistractors = listOf("search bar", "loading screen", "video player", "cookie banner", "user profile", "chat window", "status bar", "app icon", "user manual", "recycling bin", "privacy policy", "photo gallery", "backup disk", "comment section", "colour palette", "help page", "battery pack")),

        // ── internet_l4_security_pro (5) ──────────────────────────────────

        WordEntity(id = 39306, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "spear-phishing", transliteration = "[ˈspɪr ˈfɪʃɪŋ]", translation = "целевой фишинг",
            definition = "A scam that uses a message tailored to one named person, often a boss, with custom bait.",
            definitionNative = "Обман через письмо, написанное под конкретного человека, — с его именем и продуманной приманкой.",
            example = "The email used her name and job title to trick her: a case of spear-phishing.",
            exampleNative = "Чтобы обмануть её, в письме указали её имя и должность: это был случай spear-phishing.",
            pos = "noun", semanticGroup = "internet_l4_security_pro", fillInBlankExclusions = listOf(39307L, 39309L, 39310L),
            fillInBlankDistractors = listOf("card skimming", "piracy", "cyberbullying", "ghosting", "network failure", "insider trading", "money laundering", "shoplifting", "plagiarism", "food poisoning", "vandalism", "tax evasion", "jaywalking", "overbooking", "match-fixing", "pickpocketing", "burglary", "typecasting", "trespassing"),
            quizConflicts = listOf(39307L, 39308L)),

        WordEntity(id = 39307, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "sandbox escape", transliteration = "[ˈsændˌbɑks ɪˈskeɪp]", translation = "побег из песочницы (изолированной среды)",
            definition = "When malicious code breaks out of a safe walled-off area and reaches the real system.",
            definitionNative = "Когда вредоносный код вырывается из безопасной отгороженной зоны и добирается до настоящей системы.",
            example = "Using a sandbox escape, the malware broke out of the test area and infected the system.",
            exampleNative = "С помощью sandbox escape вредоносная программа вырвалась из тестовой зоны и заразила систему.",
            pos = "noun", semanticGroup = "internet_l4_security_pro", fillInBlankExclusions = listOf(39306L, 39309L, 39310L),
            fillInBlankDistractors = listOf("password reset", "software licence", "spam filter", "virus scan", "system restore", "disk cleanup", "strong password", "screen saver", "privacy policy", "search engine", "keyboard shortcut", "video call", "browser bookmark", "voice message", "loading screen", "cookie banner", "data plan"),
            quizConflicts = listOf(39306L, 39308L)),

        WordEntity(id = 39308, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "exfiltration", transliteration = "[ˌɛksfɪlˈtreɪʃən]", translation = "вывод украденных данных",
            definition = "The secret theft of files out of a network — like smuggling boxes past the guards.",
            definitionNative = "Когда злоумышленник незаметно выносит файлы из чужой сети — как контрабанду мимо охраны.",
            example = "Hackers hid the exfiltration by sending out stolen files in tiny pieces at night.",
            exampleNative = "Хакеры скрыли exfiltration, пересылая украденные файлы по ночам крошечными кусочками.",
            pos = "noun", semanticGroup = "internet_l4_security_pro", fillInBlankExclusions = listOf(39306L, 39307L, 39309L, 39310L),
            fillInBlankDistractors = listOf("installation", "authentication", "moderation", "navigation", "optimisation", "digitisation", "personalisation", "registration", "celebration", "renovation", "translation", "pronunciation", "illustration", "certification", "exhibition", "ventilation", "vaccination"),
            quizConflicts = listOf(39306L, 39307L)),

        WordEntity(id = 39309, setId = 393, languagePair = "en-ru", rarity = "RARE",
            original = "hashing", transliteration = "[ˈhæʃɪŋ]", translation = "хеширование",
            definition = "Turning a password into a fixed scramble of letters that can't be turned back into the original.",
            definitionNative = "Превращение пароля в постоянную мешанину букв, которую нельзя обратить в исходную форму.",
            example = "Thanks to hashing, the site stores scrambled codes instead of real passwords.",
            exampleNative = "Благодаря hashing сайт хранит запутанные коды вместо настоящих паролей.",
            pos = "noun", semanticGroup = "internet_l4_security_pro", fillInBlankExclusions = listOf(39306L, 39307L, 39308L, 39310L),
            fillInBlankDistractors = listOf("blogging", "streaming", "indexing", "buffering", "hosting", "throttling", "web design", "livestreaming", "gaming", "online shopping", "podcasting", "crowdfunding", "proofreading", "networking", "video editing", "scrolling", "branding", "budgeting"),
            quizConflicts = listOf(39312L, 39310L, 39302L)),

        WordEntity(id = 39310, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "cipher suite", transliteration = "[ˈsaɪfər swit]", translation = "набор шифров",
            definition = "The agreed list of methods a server and a visitor use to scramble the traffic between them.",
            definitionNative = "Согласованный список методов, которыми сервер и посетитель прячут свой трафик от чужих.",
            example = "The browser and server agree on a cipher suite before they encrypt any traffic.",
            exampleNative = "Браузер и сервер договариваются о cipher suite, прежде чем шифровать трафик.",
            pos = "noun", semanticGroup = "internet_l4_security_pro", fillInBlankExclusions = listOf(39306L, 39307L, 39308L, 39309L),
            fillInBlankDistractors = listOf("screen resolution", "search engine", "domain name", "font size", "file name", "browser theme", "cookie banner", "profile picture", "price tag", "colour scheme", "payment plan", "job title", "meeting room", "delivery date", "wedding venue", "dress code", "sales target", "marketing plan"),
            quizConflicts = listOf(39309L, 39301L, 39302L)),

        // ── internet_l4_data (5) ──────────────────────────────────────────

        WordEntity(id = 39311, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "telemetry pipeline", transliteration = "[təˈlɛmətri ˈpaɪpˌlaɪn]", translation = "конвейер телеметрии",
            definition = "The chain of tools that gathers raw signals from apps, cleans them and stores them for analysis.",
            definitionNative = "Цепочка инструментов, которая собирает сырые сигналы из приложений, очищает их и складывает для разбора.",
            example = "Through the telemetry pipeline, crash data from millions of phones flows into one database.",
            exampleNative = "Через telemetry pipeline данные о сбоях с миллионов телефонов стекаются в одну базу.",
            pos = "noun", semanticGroup = "internet_l4_data", fillInBlankExclusions = listOf(39312L, 39313L, 39314L, 39315L),
            quizConflicts = listOf(39313L),
            fillInBlankDistractors = listOf("loading screen", "splash screen", "colour palette", "privacy policy", "user manual", "screen saver", "home button", "recycle bin", "payment terminal", "shopping basket", "dress code", "photo gallery", "profile picture", "font size", "price list", "wedding venue")),

        WordEntity(id = 39312, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "anonymisation", transliteration = "[əˌnɑnəməˈzeɪʃən]", translation = "обезличивание данных",
            definition = "The careful stripping of names and clues from data so no person can be identified later.",
            definitionNative = "Когда из записей убирают имена и все зацепки, чтобы потом никого нельзя было опознать.",
            example = "After anonymisation, the survey results no longer showed anyone's name or address.",
            exampleNative = "После anonymisation в результатах опроса больше не было ничьих имён и адресов.",
            pos = "noun", semanticGroup = "internet_l4_data", fillInBlankExclusions = listOf(39311L, 39313L, 39314L, 39315L),
            fillInBlankDistractors = listOf("digitisation", "compression", "authentication", "optimisation", "monetisation", "duplication", "personalisation", "translation", "installation", "graduation", "vaccination", "registration", "negotiation", "illustration", "renovation", "certification", "celebration", "calibration"),
            quizConflicts = listOf(39309L, 39313L, 39315L, 39316L, 39319L)),

        WordEntity(id = 39313, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "aggregation", transliteration = "[ˌæɡrəˈɡeɪʃən]", translation = "агрегация (данных)",
            definition = "Combining many separate records into overall totals, so single rows are no longer visible.",
            definitionNative = "Сведение множества записей в общие итоги, за которыми отдельных строк уже не видно.",
            example = "Through aggregation, thousands of separate sales records become one monthly total.",
            exampleNative = "Благодаря aggregation тысячи отдельных записей о продажах превращаются в одну месячную сумму.",
            pos = "noun", semanticGroup = "internet_l4_data", fillInBlankExclusions = listOf(39309L, 39311L, 39312L, 39314L, 39315L),
            fillInBlankDistractors = listOf("authentication", "moderation", "personalisation", "censorship", "duplication", "buffering", "installation", "encryption", "translation", "hibernation", "navigation", "pronunciation", "decoration", "vaccination", "negotiation", "colonisation", "illustration", "evaporation", "ventilation"),
            quizConflicts = listOf(39312L, 39315L, 39311L)),

        WordEntity(id = 39314, setId = 393, languagePair = "en-ru", rarity = "RARE",
            original = "cookie consent", transliteration = "[ˈkʊki kənˈsɛnt]", translation = "согласие на куки-файлы",
            definition = "A visitor's permission for a site to store small tracking files in their browser.",
            definitionNative = "Разрешение посетителя на то, чтобы сайт хранил в его браузере небольшие записи о нём.",
            example = "The website asks for cookie consent before it stores tracking files in your browser.",
            exampleNative = "Сайт запрашивает cookie consent, прежде чем сохранить файлы слежения в вашем браузере.",
            pos = "noun", semanticGroup = "internet_l4_data", fillInBlankExclusions = listOf(39311L, 39312L, 39313L, 39315L, 39316L),
            quizConflicts = listOf(39316L, 39319L),
            fillInBlankDistractors = listOf("technical support", "spam protection", "network coverage", "mobile data", "software support", "photo editing", "screen time", "credit history", "travel insurance", "medical advice", "free delivery", "battery power", "public transport", "career advice", "financial aid", "video footage", "language practice")),

        WordEntity(id = 39315, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "data minimisation", transliteration = "[ˈdætə ˌmɪnəməˈzeɪʃən]", translation = "минимизация данных",
            definition = "The discipline of asking users for only the few fields the service truly needs.",
            definitionNative = "Правило просить у пользователя только те сведения, без которых сервису не обойтись.",
            example = "In the name of data minimisation, the form asks only for an email address.",
            exampleNative = "Ради data minimisation форма запрашивает только адрес электронной почты.",
            pos = "noun", semanticGroup = "internet_l4_data", fillInBlankExclusions = listOf(39311L, 39312L, 39313L, 39314L, 39316L),
            fillInBlankDistractors = listOf("data mining", "file sharing", "content creation", "video streaming", "brand awareness", "network speed", "search ranking", "web design", "public transport", "healthy eating", "product innovation", "sound quality", "animal welfare", "road safety", "online gaming", "screen resolution", "battery life", "team building"),
            quizConflicts = listOf(39312L, 39313L, 39316L)),

        // ── internet_l4_governance (5) ────────────────────────────────────

        WordEntity(id = 39316, setId = 393, languagePair = "en-ru", rarity = "RARE",
            original = "GDPR", transliteration = "[ˌʤi di pi ˈɑr]", translation = "европейский закон о защите данных",
            definition = "The EU's main set of rules on how companies may handle people's personal information.",
            definitionNative = "Главный набор правил ЕС о том, как компании должны обращаться с личными сведениями людей.",
            example = "The lawyer explained how GDPR protects the personal data of people in Europe.",
            exampleNative = "Юрист объяснил, как GDPR защищает персональные данные людей в Европе.",
            pos = "noun", semanticGroup = "internet_l4_governance", fillInBlankExclusions = listOf(39314L, 39315L, 39317L, 39318L, 39319L, 39320L),
            fillInBlankDistractors = listOf("SEO", "HTML", "PDF", "CSS", "SMS", "RSS", "VAT", "GPS", "MRI", "GDP", "NASA", "FIFA", "DNA", "USB", "LED", "HDMI", "JPEG"),
            quizConflicts = listOf(39312L, 39314L, 39315L, 39318L, 39319L, 39320L)),

        WordEntity(id = 39317, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "takedown notice", transliteration = "[ˈteɪkˌdaʊn ˈnoʊtəs]", translation = "требование удалить контент",
            definition = "A formal letter demanding a platform pull a post or video that breaks the rules or copyright.",
            definitionNative = "Официальное письмо площадке: снимите пост или видео, которое нарушает чужие права.",
            example = "The singer sent the site a takedown notice, and the stolen song was removed.",
            exampleNative = "Певица отправила сайту takedown notice, и украденную песню удалили.",
            pos = "noun", semanticGroup = "internet_l4_governance", fillInBlankExclusions = listOf(39316L, 39318L, 39319L, 39320L),
            fillInBlankDistractors = listOf("friend request", "product review", "press release", "customer survey", "job application", "cover letter", "birthday card", "gift voucher", "weather report", "shopping list", "group photo", "wedding invitation", "signed poster", "tour schedule", "holiday photo", "sales forecast", "backing track"),
            quizConflicts = listOf(39320L, 39318L, 39319L)),

        WordEntity(id = 39318, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "content policy", transliteration = "[ˈkɑntɛnt ˈpɑləsi]", translation = "правила публикации контента",
            definition = "The platform's written rules saying what posts are welcome and what will be removed.",
            definitionNative = "Перечень того, какие посты площадка разрешает, а какие удалит.",
            example = "The platform removed his video because it broke the content policy on violence.",
            exampleNative = "Платформа удалила его видео, потому что оно нарушило content policy в отношении насилия.",
            pos = "noun", semanticGroup = "internet_l4_governance", fillInBlankExclusions = listOf(39316L, 39317L, 39319L, 39320L),
            fillInBlankDistractors = listOf("refund policy", "search engine", "video player", "web browser", "login page", "file format", "mailing list", "loading speed", "dress code", "user manual", "price list", "weather forecast", "marketing plan", "tax return", "credit rating", "job description", "colour scheme", "delivery schedule"),
            quizConflicts = listOf(39320L, 39316L, 39317L)),

        WordEntity(id = 39319, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "right to erasure", transliteration = "[raɪt tu ɪˈreɪʒər]", translation = "право на удаление данных",
            definition = "A user's legal power to demand a company wipe all stored details about them.",
            definitionNative = "Возможность добиться, чтобы компания стёрла все сведения, которые хранит о тебе.",
            example = "Using her right to erasure, she had the site wipe all her old personal data.",
            exampleNative = "Воспользовавшись своим right to erasure, она добилась, чтобы сайт стёр все её старые личные данные.",
            pos = "noun", semanticGroup = "internet_l4_governance", fillInBlankExclusions = listOf(39316L, 39317L, 39318L, 39320L),
            quizConflicts = listOf(39312L, 39314L, 39316L, 39317L),
            fillInBlankDistractors = listOf("right to silence", "right to vote", "right to education", "right to strike", "right to work", "right to inherit", "right to housing", "right to travel", "right to protest", "right to free healthcare", "right of way", "freedom of speech", "freedom of movement", "sense of humour", "right to marry")),

        WordEntity(id = 39320, setId = 393, languagePair = "en-ru", rarity = "RARE",
            original = "safe harbour", transliteration = "[seɪf ˈhɑrbər]", translation = "безопасная гавань (защита от ответственности)",
            definition = "A legal shield that frees a platform from blame for what its users post if it follows rules.",
            definitionNative = "Юридическая поблажка: площадку не накажут за посты пользователей, если она вовремя убирает нарушения.",
            example = "The platform relied on safe harbour to avoid blame for its users' posts.",
            exampleNative = "Платформа сослалась на safe harbour, чтобы её не винили за посты пользователей.",
            pos = "noun", semanticGroup = "internet_l4_governance", fillInBlankExclusions = listOf(39316L, 39317L, 39318L, 39319L),
            fillInBlankDistractors = listOf("mobile data", "cloud storage", "online advertising", "web design", "video streaming", "search traffic", "technical support", "social media", "public transport", "customer loyalty", "free delivery", "solar power", "word of mouth", "market research", "venture capital", "remote work", "brand awareness", "product placement", "cheap labour"),
            quizConflicts = listOf(39316L, 39317L, 39318L)),

        // ── internet_l4_business_pro (5) ──────────────────────────────────

        WordEntity(id = 39321, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "LTV", transliteration = "[ˌɛl ti ˈvi]", translation = "пожизненная ценность клиента",
            definition = "The total money a single user is expected to bring during the whole time they stay.",
            definitionNative = "Сколько всего денег принесёт один пользователь за всё время, пока остаётся с сервисом.",
            example = "An average customer stays five years and spends £200 a year, so the LTV is £1,000.",
            exampleNative = "Средний клиент остаётся на пять лет и тратит 200 фунтов в год, поэтому LTV — 1000 фунтов.",
            pos = "noun", semanticGroup = "internet_l4_business_pro", fillInBlankExclusions = listOf(39322L, 39323L, 39324L, 39325L),
            fillInBlankDistractors = listOf("URL", "PDF", "FAQ", "VPN", "HTML", "CEO", "QR code", "CPU", "GPS", "PIN", "USB", "IQ", "GDP", "BMI", "RAM", "ETA", "MP3", "DNA"),
            quizConflicts = listOf(39322L, 39323L, 39325L)),

        WordEntity(id = 39322, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "CAC", transliteration = "[ˌsi eɪ ˈsi]", translation = "стоимость привлечения клиента",
            definition = "How much money the company must spend on ads and sales to win one new paying user.",
            definitionNative = "Сколько денег компания должна потратить на рекламу и продажи, чтобы заполучить одного нового платящего пользователя.",
            example = "We spent £5,000 on ads and won 100 new customers, so our CAC is £50.",
            exampleNative = "Мы потратили на рекламу 5000 фунтов и привлекли 100 новых клиентов, так что наш CAC — 50 фунтов.",
            pos = "noun", semanticGroup = "internet_l4_business_pro", fillInBlankExclusions = listOf(39321L, 39323L, 39324L, 39325L),
            fillInBlankDistractors = listOf("URL", "FAQ", "SEO", "CEO", "HTML", "VPN", "QR code", "CPU", "GPS", "PIN", "USB", "IQ", "GDP", "BMI", "RAM", "ETA", "MP3", "DNA"),
            quizConflicts = listOf(39321L, 39324L)),

        WordEntity(id = 39323, setId = 393, languagePair = "en-ru", rarity = "EPIC",
            original = "retention curve", transliteration = "[rɪˈtɛnʃən kɜrv]", translation = "кривая удержания",
            definition = "The chart showing what share of new users still come back after a day, week, and month.",
            definitionNative = "График, что показывает, какая доля новых пользователей ещё возвращается через день, неделю и месяц.",
            example = "The retention curve shows that half the new users had quit by day seven.",
            exampleNative = "По retention curve видно, что половина новых пользователей ушла к седьмому дню.",
            pos = "noun", semanticGroup = "internet_l4_business_pro", fillInBlankExclusions = listOf(39321L, 39322L, 39324L, 39325L),
            fillInBlankDistractors = listOf("login page", "privacy policy", "user manual", "keyword list", "ad banner", "word cloud", "sales receipt", "weather map", "price list", "family tree", "seating plan", "colour chart", "tax return", "train timetable", "recipe book", "sound wave", "product catalogue", "exchange rate"),
            quizConflicts = listOf(39321L, 39324L, 39325L)),

        WordEntity(id = 39324, setId = 393, languagePair = "en-ru", rarity = "RARE",
            original = "attribution model", transliteration = "[ˌætrɪˈbjuʃən ˈmɑdəl]", translation = "модель атрибуции",
            definition = "The rule that decides which ad gets the credit when a buyer saw several before paying.",
            definitionNative = "Правило, по которому решают, какой рекламе засчитать продажу, если человек видел несколько.",
            example = "Our attribution model gives the last ad most of the credit for each sale.",
            exampleNative = "Наша attribution model приписывает последней рекламе большую часть заслуги в каждой продаже.",
            pos = "noun", semanticGroup = "internet_l4_business_pro", fillInBlankExclusions = listOf(39321L, 39322L, 39323L, 39325L),
            fillInBlankDistractors = listOf("privacy policy", "mailing list", "spam filter", "refund policy", "login page", "web browser", "chat window", "loading screen", "video player", "user manual", "price list", "photo library", "delivery service", "payment terminal", "product catalogue", "weather app", "security camera", "dress code"),
            quizConflicts = listOf(39322L, 39323L)),

        WordEntity(id = 39325, setId = 393, languagePair = "en-ru", rarity = "RARE",
            original = "stickiness", transliteration = "[ˈstɪkinəs]", translation = "липкость продукта",
            definition = "How tightly an app glues users to itself — measured by daily over monthly active users.",
            definitionNative = "Насколько сильно приложение тянет пользователей заходить снова и снова, день за днём.",
            example = "The game's stickiness is remarkable: most players open it several times a day.",
            exampleNative = "У игры поразительная stickiness: большинство игроков открывают её несколько раз в день.",
            pos = "noun", semanticGroup = "internet_l4_business_pro", fillInBlankExclusions = listOf(39321L, 39322L, 39323L, 39324L),
            fillInBlankDistractors = listOf("slowness", "latency", "downtime", "buffering", "file size", "loading time", "encryption", "brightness", "ugliness", "dullness", "emptiness", "clumsiness", "loudness", "vagueness", "uselessness", "shortness", "blandness", "unfairness", "tiredness"),
            quizConflicts = listOf(39321L, 39323L)),
    )
}
