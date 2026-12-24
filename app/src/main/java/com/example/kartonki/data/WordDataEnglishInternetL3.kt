package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Интернет и соцсети (L3, RARE+EPIC).
 *
 * Set 392: «Интернет и соцсети» — углублённый.
 *          Алгоритмы платформ, инфраструктура хостинга, сетевые феномены и
 *          бизнес-метрики B2-C1. Лексика обзоров, пресс-релизов и
 *          специализированных статей о работе соцсетей и веба.
 *
 * Тема — продолжение L1 (set 390) и L2 (set 391, создаётся параллельно).
 * L1 покрывает базовые действия (webpage, scroll, swipe, follow, login),
 * L2 — повседневные понятия B1 уровня. L3 строго придерживается B2/C1.
 *
 * Все 25 слов этого сета не пересекаются с уже существующими английскими
 * словами в базе (проверено grep'ом по `original = "..."`). Обойдены, в
 * частности: bandwidth, latency, throughput, encryption, packet, server,
 * cache, protocol, firewall, malware, phishing, metadata, algorithm,
 * cookie (это set 209/235/247/39/72), а также viral, influencer, clickbait,
 * disinformation, paywall, subscription, broadcast, audience (set 51),
 * conversion, retention (Shopping), shadowban, upvote, impressions, reach,
 * curate, engagement (Batch5), trending, notification (set 209) — все они
 * уже есть в других наборах.
 *
 * Распределение редкости: 18 RARE + 7 EPIC — два смежных уровня (B2 + C1).
 *
 * SemanticGroups (5 × 5):
 *   internet_l3_infrastructure — hosting, throttling, indexing, uptime, outage
 *   internet_l3_algorithms     — recommendation, filter bubble, echo chamber, curation, deplatforming
 *   internet_l3_culture        — doxxing, gatekeeping, lurker, memetic, brigading
 *   internet_l3_business       — monetization, click-through, churn, engagement rate, funnel
 *   internet_l3_phenomena      — cyberbullying, catfishing, trolling, ghosting, gaslighting
 *
 * Word IDs: setId × 100 + position (39201..39225).
 *
 * fillInBlankExclusions / isFillInBlankSafe — не выставлены здесь (defaults в
 * WordEntity). FILL_IN_BLANK pipeline инжектит их централизованно после wave;
 * если поставить их заранее, pipeline пропустит запись (известный баг).
 */
object WordDataEnglishInternetL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 392,
            languagePair = "en-ru",
            orderIndex = 392,
            name = "Интернет и соцсети",
            description = "Алгоритмы, инфраструктура и интернет-феномены",
            topic = "Интернет и соцсети",
            level = 3,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 392 — Интернет и соцсети: углублённый (L3, RARE+EPIC)        ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── internet_l3_infrastructure (5) ────────────────────────────────

        WordEntity(id = 39201, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "hosting", transliteration = "[ˈhoʊstɪŋ]", translation = "хостинг",
            definition = "The paid service of keeping a website's files on a computer that's always online.",
            definitionNative = "Платная услуга — хранить файлы сайта на постоянно включённом компьютере.",
            example = "They pay ten pounds a month for hosting to keep their website online.",
            exampleNative = "Они платят десять фунтов в месяц за hosting, чтобы их сайт оставался в сети.",
            pos = "noun", semanticGroup = "internet_l3_infrastructure", fillInBlankExclusions = listOf(39202L, 39203L, 39204L, 39205L),
            fillInBlankDistractors = listOf("blogging", "gaming", "streaming", "phishing", "hacking", "scrolling", "texting", "typing", "shopping", "spelling", "catering", "parking", "plumbing", "packaging", "lighting", "gardening", "heating"),
            quizConflicts = listOf(39204L)),

        WordEntity(id = 39202, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "throttling", transliteration = "[ˈθrɑtəlɪŋ]", translation = "ограничение скорости соединения",
            definition = "When a provider slows your connection on purpose after you reach a limit.",
            definitionNative = "Когда провайдер нарочно замедляет интернет, как только исчерпан лимит трафика.",
            example = "Because of throttling by the provider, my mobile internet crawls after ten gigabytes.",
            exampleNative = "Из-за throttling со стороны провайдера мой мобильный интернет еле ползёт после десяти гигабайт.",
            pos = "noun", semanticGroup = "internet_l3_infrastructure", fillInBlankExclusions = listOf(39201L, 39203L, 39204L, 39205L),
            quizConflicts = listOf(39205L),
            fillInBlankDistractors = listOf("blogging", "phishing", "trolling", "branding", "scrolling", "tagging", "vlogging", "podcasting", "networking", "editing", "gaming", "recycling", "gardening", "parking", "catering", "bullying")),

        WordEntity(id = 39203, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "indexing", transliteration = "[ˈɪnˌdɛksɪŋ]", translation = "индексация",
            definition = "The process by which a search engine reads a page and adds it to its catalogue.",
            definitionNative = "Процесс, при котором поисковик читает страницу и заносит её в свой каталог.",
            example = "Search engines use indexing to add new web pages to their results.",
            exampleNative = "Поисковики используют indexing, чтобы добавлять новые веб-страницы в свою выдачу.",
            pos = "noun", semanticGroup = "internet_l3_infrastructure", fillInBlankExclusions = listOf(39201L, 39202L, 39204L, 39205L, 39206L, 39209L, 39216L),
            fillInBlankDistractors = listOf("blogging", "trolling", "phishing", "streaming", "ghosting", "catfishing", "podcasting", "vlogging", "cyberbullying", "gaming", "shopping", "texting", "camping", "gardening", "tailoring", "knitting", "catering", "lip-reading"),
            quizConflicts = listOf(39209L)),

        WordEntity(id = 39204, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "uptime", transliteration = "[ˈʌpˌtaɪm]", translation = "время бесперебойной работы",
            definition = "How long a service stays online and responds to users without breaking, often given as a percentage.",
            definitionNative = "Показатель того, как долго сайт остаётся в сети и исправно отвечает пользователям.",
            example = "The site boasts 99.9 per cent uptime and has hardly ever crashed.",
            exampleNative = "Сайт хвастается 99,9-процентным uptime и почти никогда не падал.",
            pos = "noun", semanticGroup = "internet_l3_infrastructure", fillInBlankExclusions = listOf(39201L, 39202L, 39203L, 39205L),
            fillInBlankDistractors = listOf("traffic", "bandwidth", "spam", "storage", "malware", "broadband", "software", "content", "hardware", "feedback", "publicity", "screen time", "footage", "coding", "clutter", "airtime", "overtime", "teamwork"),
            quizConflicts = listOf(39201L, 39205L)),

        WordEntity(id = 39205, setId = 392, languagePair = "en-ru", rarity = "EPIC",
            original = "outage", transliteration = "[ˈaʊtəʤ]", translation = "сбой / отключение сервиса",
            definition = "A period when a service stops working for everyone — like the whole site going dark.",
            definitionNative = "Период, когда сайт или сеть не работает ни у кого — будто всё разом погасло.",
            example = "Engineers rushed to fix the outage that had knocked the site offline for hours.",
            exampleNative = "Инженеры бросились устранять outage, из-за которого сайт на несколько часов ушёл в офлайн.",
            pos = "noun", semanticGroup = "internet_l3_infrastructure", fillInBlankExclusions = listOf(39201L, 39202L, 39203L, 39204L),
            fillInBlankDistractors = listOf("hashtag", "newsletter", "podcast", "webinar", "livestream", "thumbnail", "username", "subscription", "password", "wallpaper", "emoji", "tutorial", "follower", "giveaway", "influencer", "slogan", "logo", "playlist", "bookmark"),
            quizConflicts = listOf(39202L, 39204L)),

        // ── internet_l3_algorithms (5) ────────────────────────────────────

        WordEntity(id = 39206, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "recommendation", transliteration = "[ˌrɛkəmənˈdeɪʃən]", translation = "рекомендация (алгоритма)",
            definition = "A post or video the platform's program picks for you based on what you've watched before.",
            definitionNative = "Пост или ролик, который программа сайта подбирает по тому, что ты уже смотрел.",
            example = "After I watched one cooking video, the app's next recommendation was another recipe.",
            exampleNative = "После того как я посмотрел одно кулинарное видео, следующей recommendation приложения стал ещё один рецепт.",
            pos = "noun", semanticGroup = "internet_l3_algorithms", fillInBlankExclusions = listOf(39203L, 39207L, 39208L, 39209L, 39210L),
            fillInBlankDistractors = listOf("password", "username", "outage", "subscription", "login", "upgrade", "glitch", "browser", "server", "firewall", "refund", "deadline", "complaint", "signature", "keyboard", "invoice", "developer", "database", "crash"),
            quizConflicts = listOf(39209L, 39207L)),

        WordEntity(id = 39207, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "filter bubble", transliteration = "[ˈfɪltər ˈbəbəl]", translation = "информационный пузырь",
            definition = "A narrow stream of content the algorithm shows you because it matches your past clicks.",
            definitionNative = "Узкий поток контента, который алгоритм показывает тебе, потому что он совпадает с твоими прошлыми кликами.",
            example = "The algorithm hid opposing views and left him in a filter bubble of familiar opinions.",
            exampleNative = "Алгоритм спрятал противоположные взгляды и оставил его в filter bubble из привычных мнений.",
            pos = "noun", semanticGroup = "internet_l3_algorithms", fillInBlankExclusions = listOf(39206L, 39209L, 39210L),
            fillInBlankDistractors = listOf("flame war", "pop-up window", "search engine", "video call", "password manager", "web browser", "control panel", "help desk", "waiting list", "phone box", "job interview", "power cut", "shopping basket", "training course", "price war", "blind date", "car park", "weather forecast"),
            quizConflicts = listOf(39208L, 39206L)),

        WordEntity(id = 39208, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "echo chamber", transliteration = "[ˈɛkoʊ ˈʧeɪmbər]", translation = "эхо-камера",
            definition = "An online space where the same opinion bounces back and forth without any real challenge.",
            definitionNative = "Сетевое пространство, где одно и то же мнение отскакивает туда-сюда, и никто его не оспаривает.",
            example = "The forum is just one big echo chamber where everyone repeats the same opinion.",
            exampleNative = "Форум — просто одна большая echo chamber, где все повторяют одно и то же мнение.",
            pos = "noun", semanticGroup = "internet_l3_algorithms",
            quizConflicts = listOf(39207L),
            fillInBlankDistractors = listOf("search engine", "spam folder", "password manager", "web browser", "control panel", "privacy setting", "virus scan", "software update", "data centre", "power cut", "waiting list", "shopping basket", "price war", "photo album", "job interview", "crossword puzzle", "credit card", "gift shop")),

        WordEntity(id = 39209, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "curation", transliteration = "[kjʊˈreɪʃən]", translation = "курирование контента",
            definition = "Careful picking and ordering of posts or items so the best ones rise to the top.",
            definitionNative = "Тщательная работа редактора: оставить лучшие посты или вещи и разложить их по порядку.",
            example = "The playlist shows careful curation: every song was hand-picked by an expert.",
            exampleNative = "В плейлисте видна тщательная curation: каждую песню вручную выбрал эксперт.",
            pos = "noun", semanticGroup = "internet_l3_algorithms", fillInBlankExclusions = listOf(39206L, 39207L, 39208L, 39210L, 39212L),
            fillInBlankDistractors = listOf("encryption", "navigation", "compression", "automation", "installation", "duplication", "hacking", "maintenance", "parking", "driving", "packaging", "spelling", "punctuation", "translation", "pronunciation", "calibration", "cultivation", "negotiation", "handwriting", "hygiene"),
            quizConflicts = listOf(39203L, 39212L, 39206L)),

        WordEntity(id = 39210, setId = 392, languagePair = "en-ru", rarity = "EPIC",
            original = "deplatforming", transliteration = "[diˈplætˌfɔrmɪŋ]", translation = "деплатформинг (блокировка на площадках)",
            definition = "Banning a person from a major service so they can no longer reach their audience there.",
            definitionNative = "Когда человека изгоняют с крупных сервисов и он теряет там свою аудиторию.",
            example = "Critics called it deplatforming when every major site deleted his accounts.",
            exampleNative = "Критики назвали это deplatforming, когда все крупные сайты удалили его аккаунты.",
            pos = "noun", semanticGroup = "internet_l3_algorithms", fillInBlankExclusions = listOf(39206L, 39207L, 39208L, 39209L, 39211L, 39215L, 39221L, 39223L, 39225L),
            fillInBlankDistractors = listOf("blogging", "networking", "crowdfunding", "livestreaming", "podcasting", "vlogging", "phishing", "catfishing", "gaming", "multitasking", "matchmaking", "branding", "marketing", "fundraising", "outsourcing", "speed dating", "brainstorming", "recycling", "upcycling"),
            quizConflicts = listOf(39212L)),

        // ── internet_l3_culture (5) ───────────────────────────────────────

        WordEntity(id = 39211, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "doxxing", transliteration = "[ˈdɑksɪŋ]", translation = "доксинг (слив личных данных)",
            definition = "Publishing someone's private information online so a crowd can find and harass them.",
            definitionNative = "Когда чужой адрес, телефон или место работы выкладывают в сеть, чтобы человека преследовали.",
            example = "She was a victim of doxxing: strangers posted her home address online.",
            exampleNative = "Она стала жертвой doxxing: незнакомцы выложили в сеть её домашний адрес.",
            pos = "noun", semanticGroup = "internet_l3_culture", fillInBlankExclusions = listOf(39212L, 39213L, 39215L, 39221L, 39223L, 39225L),
            fillInBlankDistractors = listOf("ghosting", "catfishing", "malware", "plagiarism", "credit card fraud", "match-fixing", "burglary", "shoplifting", "kidnapping", "vandalism", "smuggling", "arson", "pickpocketing", "food poisoning", "typecasting", "overbooking", "insomnia", "mugging"),
            quizConflicts = listOf(39225L, 39221L, 39215L)),

        WordEntity(id = 39212, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "gatekeeping", transliteration = "[ˈɡeɪtˌkipɪŋ]", translation = "гейткипинг (контроль доступа в сообщество)",
            definition = "Acting as if only \"real\" fans deserve to enter a hobby and judging newcomers harshly.",
            definitionNative = "Когда «старожилы» увлечения решают, кто тут настоящий фанат, и свысока встречают новичков.",
            example = "Telling beginners they aren't real fans is just gatekeeping.",
            exampleNative = "Говорить новичкам, что они не настоящие фанаты, — это просто gatekeeping.",
            pos = "noun", semanticGroup = "internet_l3_culture", fillInBlankExclusions = listOf(39208L, 39209L, 39210L, 39211L, 39213L, 39215L, 39216L, 39221L, 39222L, 39223L, 39225L),
            fillInBlankDistractors = listOf("phishing", "hacking", "streaming", "spamming", "blogging", "indexing", "crowdfunding", "networking", "multitasking", "gambling", "daydreaming", "eavesdropping", "plagiarism", "matchmaking", "recycling", "window shopping", "procrastination", "budgeting", "lip-reading", "shoplifting"),
            quizConflicts = listOf(39209L, 39210L, 39221L, 39223L)),

        WordEntity(id = 39213, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "lurker", transliteration = "[ˈlərkər]", translation = "молчаливый наблюдатель (в сети)",
            definition = "Someone who reads a forum or chat for a long time but never writes anything themselves.",
            definitionNative = "Человек, который подолгу сидит на форуме или в чате, но сам не оставляет ни слова.",
            example = "As a silent lurker, he reads the whole forum but never posts a word.",
            exampleNative = "Как молчаливый lurker, он читает весь форум, но никогда не пишет ни слова.",
            pos = "noun", semanticGroup = "internet_l3_culture", fillInBlankExclusions = listOf(39211L, 39212L, 39215L),
            fillInBlankDistractors = listOf("spammer", "vlogger", "podcaster", "streamer", "web designer", "programmer", "advertiser", "telemarketer", "newsreader", "commentator", "broadcaster", "columnist", "salesman", "lecturer", "narrator", "spokesman", "presenter", "comedian", "tour guide"),
            quizConflicts = listOf(39224L)),

        WordEntity(id = 39214, setId = 392, languagePair = "en-ru", rarity = "EPIC",
            original = "memetic", transliteration = "[mɪˈmɛtɪk]", translation = "мемный, относящийся к мемам",
            definition = "Spreading from person to person on the internet the way a catchy idea or joke does.",
            definitionNative = "Расходящийся от человека к человеку в интернете так, как разлетается яркая идея или шутка.",
            example = "The joke had real memetic power: within days, everyone was posting their own version.",
            exampleNative = "У шутки была настоящая memetic сила: через несколько дней все выкладывали свою версию.",
            pos = "adjective", semanticGroup = "internet_l3_culture",
            fillInBlankDistractors = listOf("electronic", "cryptographic", "analytical", "computational", "technological", "electrical", "hydraulic", "nuclear", "solar", "military", "judicial", "mechanical", "muscular", "geothermal", "financial", "industrial", "thermal")),

        WordEntity(id = 39215, setId = 392, languagePair = "en-ru", rarity = "EPIC",
            original = "brigading", transliteration = "[brɪˈɡeɪdɪŋ]", translation = "сетевой рейд (скоординированная атака)",
            definition = "When members of one community join forces to swarm someone else's post or forum.",
            definitionNative = "Когда участники одного сообщества сговариваются и толпой наваливаются на чужой пост или форум.",
            example = "Moderators blamed brigading when hundreds of members of a rival forum swarmed one thread.",
            exampleNative = "Модераторы винили brigading, когда сотни участников конкурирующего форума набросились на одну тему.",
            pos = "noun", semanticGroup = "internet_l3_culture", fillInBlankExclusions = listOf(39211L, 39212L, 39213L, 39221L, 39223L, 39225L),
            fillInBlankDistractors = listOf("indexing", "hosting", "blogging", "crowdfunding", "encryption", "throttling", "podcasting", "file sharing", "data mining", "buffering", "web design", "shoplifting", "online dating", "budgeting", "multitasking", "plagiarism", "parking", "insomnia", "catering"),
            quizConflicts = listOf(39211L, 39221L, 39222L, 39223L, 39225L)),

        // ── internet_l3_business (5) ──────────────────────────────────────

        WordEntity(id = 39216, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "monetisation", transliteration = "[ˌmɑnətəˈzeɪʃən]", translation = "монетизация",
            definition = "The process of turning a free audience or product into a steady source of income.",
            definitionNative = "Процесс превращения бесплатной аудитории или продукта в стабильный источник денег.",
            example = "Thanks to monetisation, her channel now earns enough to pay the rent.",
            exampleNative = "Благодаря monetisation её канал теперь приносит достаточно, чтобы платить за аренду.",
            pos = "noun", semanticGroup = "internet_l3_business", fillInBlankExclusions = listOf(39217L, 39218L, 39219L, 39220L),
            quizConflicts = listOf(39220L),
            fillInBlankDistractors = listOf("encryption", "censorship", "buffering", "throttling", "malware", "downtime", "procrastination", "vandalism", "hibernation", "navigation", "punctuation", "gentrification", "compression", "pronunciation", "evaporation", "deforestation")),

        WordEntity(id = 39217, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "bounce rate", transliteration = "[baʊns reɪt]", translation = "показатель отказов",
            definition = "The share of visitors who leave a website after viewing only a single page.",
            definitionNative = "Доля посетителей, которые уходят с сайта, посмотрев лишь одну страницу.",
            example = "Most visitors left after one page, so the site's bounce rate was far too high.",
            exampleNative = "Большинство посетителей уходили после одной страницы, поэтому bounce rate сайта был слишком высоким.",
            pos = "noun", semanticGroup = "internet_l3_business", fillInBlankExclusions = listOf(39216L, 39218L, 39219L, 39220L),
            fillInBlankDistractors = listOf("success rate", "growth rate", "search ranking", "storage capacity", "screen resolution", "sound quality", "exchange rate", "interest rate", "birth rate", "tax rate", "heart rate", "crime rate", "unemployment rate", "inflation rate", "battery life", "boiling point", "blood pressure", "credit limit"),
            quizConflicts = listOf(39218L, 39219L, 39220L)),

        WordEntity(id = 39218, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "churn", transliteration = "[ʧərn]", translation = "отток клиентов",
            definition = "How quickly paying users cancel a service over a given month or year.",
            definitionNative = "Скорость, с которой подписчики бросают платный сервис за месяц или год.",
            example = "The streaming service cut churn by giving subscribers reasons not to cancel.",
            exampleNative = "Стриминговый сервис снизил churn, дав подписчикам поводы не отменять подписку.",
            pos = "noun", semanticGroup = "internet_l3_business", fillInBlankExclusions = listOf(39216L, 39217L, 39219L, 39220L),
            fillInBlankDistractors = listOf("traffic", "bandwidth", "revenue", "spam", "downtime", "latency", "content", "storage", "feedback", "electricity", "pollution", "paperwork", "loyalty", "publicity", "congestion", "overtime", "footage", "inventory", "innovation"),
            quizConflicts = listOf(39217L, 39219L, 39220L)),

        WordEntity(id = 39219, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "engagement rate", transliteration = "[ɛnˈɡeɪʤmənt reɪt]", translation = "уровень вовлечённости",
            definition = "The share of viewers who actively like, share or comment on a post — not just see it.",
            definitionNative = "Доля зрителей, которые активно лайкают, репостят или комментируют пост, а не просто его видят.",
            example = "With so many likes and comments per view, her engagement rate is impressive.",
            exampleNative = "При таком числе лайков и комментариев на каждый просмотр её engagement rate впечатляет.",
            pos = "noun", semanticGroup = "internet_l3_business",
            fillInBlankDistractors = listOf("bounce rate", "download speed", "storage space", "screen resolution", "loading time", "typing speed", "battery life", "heart rate", "interest rate", "exchange rate", "tax rate", "birth rate", "hourly rate", "crime rate", "inflation rate", "blood pressure", "credit score", "word count", "mortality rate"),
            quizConflicts = listOf(39217L, 39218L)),

        WordEntity(id = 39220, setId = 392, languagePair = "en-ru", rarity = "EPIC",
            original = "funnel", transliteration = "[ˈfənəl]", translation = "воронка продаж",
            definition = "The step-by-step path that turns a curious visitor into a paying customer over time.",
            definitionNative = "Пошаговый путь, который со временем превращает любопытного посетителя в платящего клиента.",
            example = "Our sales funnel leads people step by step from the first ad to the checkout.",
            exampleNative = "Наша funnel продаж шаг за шагом ведёт людей от первой рекламы до оформления заказа.",
            pos = "noun", semanticGroup = "internet_l3_business", fillInBlankExclusions = listOf(39216L, 39217L, 39218L, 39219L),
            fillInBlankDistractors = listOf("target", "forecast", "report", "contract", "quota", "budget", "invoice", "spreadsheet", "commission", "tax", "meeting", "conference", "receipt", "chart", "bonus", "ledger", "record", "slump", "total", "award"),
            quizConflicts = listOf(39216L, 39217L, 39218L)),

        // ── internet_l3_phenomena (5) ─────────────────────────────────────

        WordEntity(id = 39221, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "cyberbullying", transliteration = "[ˈsaɪbərˌbʊliɪŋ]", translation = "кибербуллинг",
            definition = "Cruel teasing or threats sent through messages, posts and comments instead of in person.",
            definitionNative = "Жестокие насмешки или угрозы, посылаемые в сообщениях, постах и комментариях, а не в лицо.",
            example = "The girl reported the cyberbullying after weeks of cruel messages from classmates.",
            exampleNative = "Девочка сообщила о cyberbullying после нескольких недель жестоких сообщений от одноклассников.",
            pos = "noun", semanticGroup = "internet_l3_phenomena", fillInBlankExclusions = listOf(39211L, 39215L, 39222L, 39223L, 39224L, 39225L),
            fillInBlankDistractors = listOf("blogging", "streaming", "vlogging", "gaming", "podcasting", "crowdfunding", "indexing", "hosting", "buffering", "file sharing", "coding", "online shopping", "web design", "video editing", "typing", "proofreading", "tutoring", "networking", "data entry"),
            quizConflicts = listOf(39211L, 39212L, 39215L, 39222L, 39223L, 39225L)),

        WordEntity(id = 39222, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "flame war", transliteration = "[fleɪm wɔr]", translation = "флейм, словесная перепалка",
            definition = "A long, angry online argument where users keep insulting each other instead of discussing.",
            definitionNative = "Долгий злой спор в сети, где участники без конца оскорбляют друг друга, забыв о теме.",
            example = "The thread turned into a bitter flame war, with users hurling insults for days.",
            exampleNative = "Обсуждение переросло в ожесточённую flame war: пользователи несколько дней осыпали друг друга оскорблениями.",
            pos = "noun", semanticGroup = "internet_l3_phenomena", fillInBlankExclusions = listOf(39210L, 39215L, 39221L, 39223L, 39224L, 39225L),
            quizConflicts = listOf(39223L, 39225L, 39221L, 39215L),
            fillInBlankDistractors = listOf("video call", "search engine", "software update", "pop-up window", "virus scan", "online course", "photo contest", "press release", "blind date", "job interview", "power cut", "group photo", "book club", "shopping spree", "guessing game", "charity auction", "cooking class", "quiz night", "job advert")),

        WordEntity(id = 39223, setId = 392, languagePair = "en-ru", rarity = "RARE",
            original = "trolling", transliteration = "[ˈtroʊlɪŋ]", translation = "троллинг",
            definition = "Posting nasty or silly comments on purpose to make other people angry online.",
            definitionNative = "Когда нарочно пишут гадкие или нелепые комментарии в сети, чтобы разозлить других.",
            example = "Posting rude jokes just to make strangers angry is trolling, not humour.",
            exampleNative = "Писать грубые шутки, только чтобы разозлить незнакомцев, — это trolling, а не юмор.",
            pos = "noun", semanticGroup = "internet_l3_phenomena", fillInBlankExclusions = listOf(39211L, 39212L, 39215L, 39221L, 39222L, 39224L, 39225L),
            fillInBlankDistractors = listOf("phishing", "hosting", "indexing", "buffering", "streaming", "crowdfunding", "podcasting", "throttling", "encryption", "piracy", "coding", "gaming", "networking", "web design", "proofreading", "online banking", "budgeting", "data entry", "plagiarism", "multitasking"),
            quizConflicts = listOf(39212L, 39215L, 39221L, 39222L, 39225L)),

        WordEntity(id = 39224, setId = 392, languagePair = "en-ru", rarity = "EPIC",
            original = "ghosting", transliteration = "[ˈɡoʊstɪŋ]", translation = "гостинг (резкое исчезновение из переписки)",
            definition = "Suddenly stopping all replies in a chat without ever explaining why.",
            definitionNative = "Когда собеседник вдруг перестаёт отвечать в чате и ничего не объясняет.",
            example = "He never replied to her again after their third date — classic ghosting.",
            exampleNative = "После третьего свидания он ей больше ни разу не ответил — классический ghosting.",
            pos = "noun", semanticGroup = "internet_l3_phenomena", fillInBlankExclusions = listOf(39212L, 39221L, 39222L, 39223L, 39225L),
            fillInBlankDistractors = listOf("phishing", "doxxing", "gatekeeping", "blogging", "hosting", "indexing", "streaming", "crowdfunding", "networking", "matchmaking", "multitasking", "eavesdropping", "babysitting", "shoplifting", "daydreaming", "plagiarism", "recycling", "window-shopping", "overspending"),
            quizConflicts = listOf(39213L)),

        WordEntity(id = 39225, setId = 392, languagePair = "en-ru", rarity = "EPIC",
            original = "pile-on", transliteration = "[ˈpaɪl ɑn]", translation = "массовая травля в сети",
            definition = "A wave of hostile replies aimed at one person all at once after a single bad post.",
            definitionNative = "Волна враждебных ответов, обрушивающаяся разом на одного человека после одного неудачного поста.",
            example = "One clumsy joke led to a huge pile-on, with thousands of strangers attacking her.",
            exampleNative = "Одна неуклюжая шутка привела к огромной pile-on: её атаковали тысячи незнакомцев.",
            pos = "noun", semanticGroup = "internet_l3_phenomena", fillInBlankExclusions = listOf(39221L, 39222L, 39223L, 39224L),
            fillInBlankDistractors = listOf("giveaway", "download", "upgrade", "subscription", "database", "newsletter", "webinar", "firewall", "playlist", "search engine", "discount", "spreadsheet", "promotion", "refund", "crossword", "traffic jam", "makeover", "merger"),
            quizConflicts = listOf(39211L, 39215L, 39221L, 39222L, 39223L)),
    )
}
