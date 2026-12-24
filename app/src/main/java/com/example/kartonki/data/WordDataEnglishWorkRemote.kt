package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 470.
 * Работа и карьера: удалёнка, фриланс и agile (L3 / UNCOMMON + RARE).
 *
 * Расширение темы «Работа и карьера». Дополняет существующие сеты:
 *   - 22, 41    — базовая офисная лексика (job, office, career, deadline, overtime).
 *   - 69        — корпоративная иерархия (hierarchy, bureaucracy, workflow, induction).
 *   - 203, 243  — профессии (chef, plumber, prosecutor, actuary).
 *   - 255       — поиск работы и HR (CV, applicant, recruiter, probation, onboarding).
 *   - 260       — деловая переписка (subject line, follow-up, memo).
 *   - 338 (L3)  — углублённая лексика (onboard, mentor, telecommute, retainer, backlog,
 *                 milestone, sabbatical, kickoff, micromanager).
 *   - 339 (L5)  — редкая корпоративная лексика (sinecure, doyen, factotum).
 *
 * Подтема — современные практики цифровой работы (середина 2020-х):
 *   удалёнка и гибрид (remote work, hybrid, digital nomad, co-working, time zone),
 *   фриланс и gig economy (freelance, contractor, hourly rate, side hustle,
 *     scope creep, gig economy),
 *   agile / scrum-практики (kanban, scrum, MVP, demo, async),
 *   культура и баланс (work-life balance, deep work, flexible hours, offboarding,
 *     productivity hack),
 *   распределённые команды и форматы (focus block, output-driven,
 *     decentralized team, all-hands).
 *
 * НЕ дубли с другими en-ru сетами (проверено grep по всем WordDataEnglish*.kt):
 *   telecommute, backlog, milestone, onboard, retainer (все в 338),
 *   onboarding (255), agile/standup/deliverable (422 Бизнес — namespace бизнеса,
 *   а не remote-work), invoice (214 Финансы), portfolio (61 — инвестпортфель),
 *   burnout (354 — выгорание), iteration (303 — итерация дизайна),
 *   sprint (210/346 — бег), retrospective (358 — ретроспектива в кино),
 *   gig (317 — концерт музыкальный) — взято gig economy как отдельное phrase.
 *
 * Распределение редкости (2 смежных уровня по `validate_rarity_spread`):
 *   UNCOMMON — 11 слов (вошедшие в мейнстрим к 2026: remote work, hybrid,
 *              freelance, contractor, time zone, work-life balance, deep work,
 *              flexible hours, demo, scrum, MVP).
 *   RARE     — 14 слов (отраслевой жаргон: digital nomad, co-working, async,
 *              kanban, hourly rate, side hustle, scope creep, gig economy,
 *              offboarding, productivity hack, focus block, output-driven,
 *              decentralized team, all-hands).
 *
 * Пять семантических подгрупп:
 *   work_remote_setup        — формат и инфраструктура удалёнки (5 слов)
 *   work_remote_freelance    — фриланс и подработка (6 слов)
 *   work_remote_agile        — agile/scrum практики (5 слов)
 *   work_remote_culture      — культура труда и баланс (5 слов)
 *   work_remote_deliverables — распределённые команды и форматы работы (4 слова)
 *
 * Word IDs: 47001..47025 (setId × 100 + position).
 */
object WordDataEnglishWorkRemote {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 470,
            name = "Работа и карьера",
            description = "Удалённая работа и фриланс: современные рабочие практики",
            languagePair = "en-ru",
            orderIndex = 470,
            topic = "Работа и карьера",
            level = 3,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── work_remote_setup (формат и инфраструктура удалёнки) ──────────────
        WordEntity(
            id = 47001, original = "remote work", transliteration = "[rɪˈmoʊt wɜːrk]", translation = "удалённая работа",
            definition = "An arrangement where employees do their job from home or anywhere outside the company office.",
            definitionNative = "Когда свои обязанности выполняют из дома или из любой точки вне офиса.",
            example = "Thanks to remote work, she lives by the sea and never visits the office.",
            exampleNative = "Благодаря remote work она живёт у моря и никогда не бывает в офисе.",
            rarity = "UNCOMMON", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_setup", fillInBlankExclusions = listOf(47002L, 47003L, 47005L, 47019L),
            fillInBlankDistractors = listOf("office politics", "face-to-face meetings", "job interviews", "team building", "staff training", "business lunches", "corporate parking", "desk sharing", "paperwork", "office furniture", "printed reports", "company uniforms", "manual labour", "rush hour", "heavy traffic", "public transport", "air conditioning"),
            quizConflicts = listOf(47019L, 47024L, 47002L, 47003L, 47004L)),
        WordEntity(
            id = 47002, original = "hybrid", transliteration = "[ˈhaɪbrɪd]", translation = "гибридный",
            definition = "Combining days in the office with days at home in the same week.",
            definitionNative = "Сочетающий офисные дни с домашними в течение одной недели.",
            example = "Our hybrid schedule means two days in the office and three at home.",
            exampleNative = "Наш hybrid график — это два дня в офисе и три дома.",
            rarity = "UNCOMMON", setId = 470, languagePair = "en-ru", pos = "adjective",
            semanticGroup = "work_remote_setup", fillInBlankExclusions = listOf(47020L),
            quizConflicts = listOf(47001L, 47019L),
            fillInBlankDistractors = listOf("overnight", "seasonal", "unpaid", "hourly", "voluntary", "virtual", "night-time", "paperless", "wireless", "handwritten", "bilingual", "overdue", "anonymous", "confidential", "automatic", "cashless")),
        WordEntity(
            id = 47003, original = "digital nomad", transliteration = "[ˈdɪdʒɪtəl ˈnoʊmæd]", translation = "цифровой кочевник",
            definition = "Someone who earns money online while travelling and changing countries every few months.",
            definitionNative = "Человек, зарабатывающий онлайн и меняющий страны каждые несколько месяцев.",
            example = "As a digital nomad, he codes from Bali in winter and Portugal in summer.",
            exampleNative = "Он digital nomad: зимой пишет код с Бали, а летом — из Португалии.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_setup", fillInBlankExclusions = listOf(47001L, 47005L, 47006L, 47007L),
            fillInBlankDistractors = listOf("daily commuter", "receptionist", "bank clerk", "shop assistant", "factory worker", "warehouse worker", "security guard", "civil servant", "tax inspector", "headteacher", "landlord", "city mayor", "bus driver", "postman", "hotel porter", "surgeon", "farmhand"),
            quizConflicts = listOf(47024L, 47001L, 47006L)),
        WordEntity(
            id = 47004, original = "co-working", transliteration = "[ˌkoʊˈwɜːrkɪŋ]", translation = "коворкинг",
            definition = "Renting a desk in a shared office next to people from other companies.",
            definitionNative = "Когда люди из разных компаний снимают столы в одном общем офисе.",
            example = "Tired of her kitchen table, she rents a desk in a co-working space.",
            exampleNative = "Устав от кухонного стола, она снимает рабочее место в co-working пространстве.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "noun",
            semanticGroup = "work_remote_setup",
            fillInBlankDistractors = listOf("parking", "storage", "loading", "waiting", "personal", "breathing", "laundry", "fitness", "dining", "sleeping", "changing", "cooking", "camping", "skating", "green", "disk", "playground"),
            quizConflicts = listOf(47001L)),
        WordEntity(
            id = 47005, original = "time zone", transliteration = "[ˈtaɪm zoʊn]", translation = "часовой пояс",
            definition = "An area of the world where all the clocks show the same hour.",
            definitionNative = "Область Земли, где местное время у всех одинаковое.",
            example = "Put your watch back an hour when we cross into the next time zone.",
            exampleNative = "Переведи часы на час назад, когда мы пересечём границу следующего time zone.",
            rarity = "UNCOMMON", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_setup", fillInBlankExclusions = listOf(47001L, 47003L),
            fillInBlankDistractors = listOf("climate zone", "parking zone", "pedestrian zone", "war zone", "comfort zone", "no-fly zone", "business district", "school district", "national park", "construction site", "shopping centre", "conference room", "bus lane", "parking space", "traffic jam", "car park", "suburb")),

        // ── work_remote_freelance (фриланс и подработка) ──────────────────────
        WordEntity(
            id = 47006, original = "freelance", transliteration = "[ˈfriːlæns]", translation = "работать на фрилансе",
            definition = "To take separate paid projects from different clients instead of one full-time job.",
            definitionNative = "Брать отдельные заказы у разных клиентов вместо постоянного места в штате.",
            example = "Designers who freelance must find their own clients and send their own invoices.",
            exampleNative = "Дизайнерам, которые freelance, приходится самим искать клиентов и самим выставлять счета.",
            rarity = "UNCOMMON", setId = 470, languagePair = "en-ru", pos = "verb",
            semanticGroup = "work_remote_freelance",
            quizConflicts = listOf(47009L, 47011L, 47003L, 47007L),
            fillInBlankDistractors = listOf("retire", "commute", "volunteer", "strike", "procrastinate", "oversleep", "gossip", "daydream", "hesitate", "complain", "socialise", "eavesdrop", "faint", "sneeze", "snore")),
        WordEntity(
            id = 47007, original = "contractor", transliteration = "[ˈkɒntræktər]", translation = "подрядчик",
            definition = "An outside specialist hired for a fixed project who is not on the company's payroll.",
            definitionNative = "Внешний специалист, нанятый под конкретный проект и не оформленный в штат.",
            example = "The contractor finished the project, sent us an invoice and moved on to another client.",
            exampleNative = "Наш contractor закончил проект, выставил нам счёт и перешёл к другому клиенту.",
            rarity = "UNCOMMON", setId = 470, languagePair = "en-ru", pos = "noun",
            semanticGroup = "work_remote_freelance", fillInBlankExclusions = listOf(47003L),
            fillInBlankDistractors = listOf("intern", "trainee", "apprentice", "receptionist", "secretary", "job applicant", "shareholder", "investor", "customer", "competitor", "volunteer", "cashier", "tenant", "pensioner", "passenger", "referee", "jury"),
            quizConflicts = listOf(47006L)),
        WordEntity(
            id = 47008, original = "hourly rate", transliteration = "[ˈaʊərli reɪt]", translation = "почасовая ставка",
            definition = "How much a specialist charges for sixty minutes of work.",
            definitionNative = "Сколько специалист берёт за шестьдесят минут своего труда.",
            example = "Her hourly rate is fifty pounds, so a two-hour call costs a hundred.",
            exampleNative = "Её hourly rate — пятьдесят фунтов, поэтому двухчасовой созвон стоит сто.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_freelance", fillInBlankExclusions = listOf(47009L, 47010L, 47011L),
            fillInBlankDistractors = listOf("annual salary", "weekly wage", "yearly bonus", "monthly rent", "pay rise", "pension", "tax bill", "credit limit", "travel allowance", "membership fee", "delivery charge", "phone bill", "parking fine", "bus fare", "overdraft", "loyalty discount", "train ticket")),
        WordEntity(
            id = 47009, original = "side hustle", transliteration = "[ˈsaɪd ˈhʌsəl]", translation = "подработка",
            definition = "An extra way to earn money in the evenings or at weekends, on top of a main job.",
            definitionNative = "Занятие, которое приносит лишние деньги по вечерам и выходным помимо основной должности.",
            example = "By day she's a teacher; her side hustle is selling handmade candles online at weekends.",
            exampleNative = "Днём она учительница, а её side hustle — продажа свечей ручной работы онлайн по выходным.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_freelance", fillInBlankExclusions = listOf(47008L, 47010L, 47011L),
            fillInBlankDistractors = listOf("job title", "lunch break", "business trip", "job interview", "pay rise", "staff meeting", "notice period", "sick leave", "annual leave", "maternity leave", "career break", "commute", "pension", "tax return", "dress code", "office party", "day off", "homework"),
            quizConflicts = listOf(47011L, 47006L)),
        WordEntity(
            id = 47010, original = "scope creep", transliteration = "[skoʊp kriːp]", translation = "расползание рамок проекта",
            definition = "Gradual growth of a project's requirements beyond what was originally agreed and paid for.",
            definitionNative = "Когда клиент понемногу добавляет новые требования сверх того, о чём договорились.",
            example = "The client kept adding new features, and this scope creep delayed the launch by months.",
            exampleNative = "Клиент всё добавлял новые функции, и это scope creep задержало запуск на несколько месяцев.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_freelance", fillInBlankExclusions = listOf(47008L, 47009L, 47011L),
            fillInBlankDistractors = listOf("staff shortage", "budget cut", "brain drain", "price war", "market crash", "software bug", "network failure", "cyber attack", "computer virus", "typing error", "job loss", "burnout", "sick leave", "office gossip", "small talk", "postal strike", "power cut", "jet lag", "traffic jam")),
        WordEntity(
            id = 47011, original = "gig economy", transliteration = "[ɡɪɡ ɪˈkɒnəmi]", translation = "гиг-экономика",
            definition = "A job market built on short one-off tasks instead of steady full-time employment.",
            definitionNative = "Рынок труда, где вместо постоянной занятости — разовые заказы и короткие контракты.",
            example = "In the gig economy, couriers and drivers are paid per order, not per month.",
            exampleNative = "В gig economy курьерам и водителям платят за заказ, а не за месяц.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_freelance", fillInBlankExclusions = listOf(47008L, 47009L, 47010L),
            fillInBlankDistractors = listOf("public sector", "civil service", "armed forces", "stock market", "housing market", "welfare state", "trade union", "pension fund", "coal industry", "film industry", "art market", "head office", "boardroom", "foreign ministry", "annual report", "waiting room", "school canteen"),
            quizConflicts = listOf(47009L, 47006L)),

        // ── work_remote_agile (agile/scrum практики) ──────────────────────────
        WordEntity(
            id = 47012, original = "scrum", transliteration = "[skrʌm]", translation = "скрам",
            definition = "An agile framework where teams deliver software in short cycles guided by a few fixed roles.",
            definitionNative = "Agile-методика, где команды поставляют продукт короткими циклами с несколькими фиксированными ролями.",
            example = "In scrum, the team works in two-week sprints and holds a short stand-up every day.",
            exampleNative = "По scrum команда работает двухнедельными спринтами и каждый день проводит короткий стендап.",
            rarity = "UNCOMMON", setId = 470, languagePair = "en-ru", pos = "noun",
            semanticGroup = "work_remote_agile", fillInBlankExclusions = listOf(47013L, 47014L, 47015L),
            fillInBlankDistractors = listOf("bookkeeping", "accounting", "payroll", "banking", "insurance", "logistics", "freelancing", "retail", "catering", "tourism", "journalism", "farming", "gardening", "carpentry", "archaeology", "chess", "opera", "ballet", "cricket"),
            quizConflicts = listOf(47013L)),
        WordEntity(
            id = 47013, original = "kanban", transliteration = "[ˈkænbæn]", translation = "канбан",
            definition = "A visual workflow method where tasks move across columns like To Do, Doing and Done.",
            definitionNative = "Визуальный метод работы, при котором задачи движутся по колонкам вроде «Сделать», «В работе», «Готово».",
            example = "With kanban, every task is a card that moves across the board from left to right.",
            exampleNative = "В kanban каждая задача — это карточка, которая движется по доске слева направо.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "noun",
            semanticGroup = "work_remote_agile", fillInBlankExclusions = listOf(47012L, 47014L, 47015L, 47016L),
            fillInBlankDistractors = listOf("outsourcing", "freelancing", "hot-desking", "job sharing", "multitasking", "micromanagement", "mentoring", "networking", "telemarketing", "recruitment", "bookkeeping", "payroll", "overtime", "public speaking", "small talk", "time off", "burnout"),
            quizConflicts = listOf(47012L)),
        WordEntity(
            id = 47014, original = "MVP", transliteration = "[ˌɛm viː ˈpiː]", translation = "минимально жизнеспособный продукт",
            definition = "The simplest usable version of an app, built to test the idea with real people.",
            definitionNative = "Самая простая версия приложения или сервиса, чтобы проверить идею на первых пользователях.",
            example = "We launched the MVP with one basic feature just to see if anyone needed the app.",
            exampleNative = "Мы запустили MVP с одной базовой функцией, просто чтобы понять, нужно ли кому-то приложение.",
            rarity = "UNCOMMON", setId = 470, languagePair = "en-ru", pos = "noun",
            semanticGroup = "work_remote_agile", fillInBlankExclusions = listOf(47012L, 47013L, 47015L),
            fillInBlankDistractors = listOf("KPI", "ROI", "NDA", "CEO", "CFO", "HR", "CV", "VAT", "PIN", "ATM", "ID", "GDP", "MBA", "PhD", "VIP", "IQ", "DNA", "SOS"),
            quizConflicts = listOf(47015L)),
        WordEntity(
            id = 47015, original = "demo", transliteration = "[ˈdɛmoʊ]", translation = "демонстрация продукта",
            definition = "A short presentation at the end of a sprint where the team shows what they built.",
            definitionNative = "Короткая презентация в конце спринта, где команда показывает, что сделала.",
            example = "At Friday's demo, the team showed the client how the new app works.",
            exampleNative = "На пятничной demo команда показала клиенту, как работает новое приложение.",
            rarity = "UNCOMMON", setId = 470, languagePair = "en-ru", pos = "noun",
            semanticGroup = "work_remote_agile", fillInBlankExclusions = listOf(47012L, 47013L, 47014L, 47025L),
            fillInBlankDistractors = listOf("exam", "night shift", "timesheet", "invoice", "payslip", "fire drill", "strike", "auction", "weather forecast", "concert", "football match", "marathon", "lottery", "crossword", "blackout", "horror film", "wedding", "funeral"),
            quizConflicts = listOf(47025L, 47014L)),
        WordEntity(
            id = 47016, original = "async", transliteration = "[ˈeɪsɪŋk]", translation = "асинхронный",
            definition = "Happening without a live meeting, so everyone replies at a time that suits them.",
            definitionNative = "Такой, где не нужно быть на связи одновременно: каждый отвечает, когда удобно.",
            example = "Our updates are async: you record a video, and others watch it when they wake up.",
            exampleNative = "Наши отчёты — async: ты записываешь видео, а остальные смотрят его, когда проснутся.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "adjective",
            semanticGroup = "work_remote_agile",
            fillInBlankDistractors = listOf("face-to-face", "in-person", "handwritten", "printed", "part-time", "freelance", "unpaid", "overdue", "bilingual", "nationwide", "seasonal", "outdoor", "illegal", "fictional", "imaginary", "waterproof", "unemployed")),

        // ── work_remote_culture (культура труда и баланс) ─────────────────────
        WordEntity(
            id = 47017, original = "work-life balance", transliteration = "[ˈwɜːrk laɪf ˈbæləns]", translation = "баланс работы и личной жизни",
            definition = "A healthy split between hours spent on the job and time left for family, hobbies and rest.",
            definitionNative = "Здоровое соотношение между делами в офисе и временем на семью, хобби и отдых.",
            example = "Working every weekend ruined his work-life balance, and he hardly saw his children.",
            exampleNative = "Постоянная работа по выходным разрушила его work-life balance, и он почти не видел детей.",
            rarity = "UNCOMMON", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_culture", fillInBlankExclusions = listOf(47018L, 47019L, 47021L),
            fillInBlankDistractors = listOf("job title", "career ladder", "work permit", "business card", "dress code", "salary slip", "pension plan", "bank balance", "credit score", "tax return", "office chair", "email address", "driving licence", "passport photo", "blood type", "shoe size", "surname", "lunch menu")),
        WordEntity(
            id = 47018, original = "deep work", transliteration = "[diːp wɜːrk]", translation = "глубокая работа",
            definition = "Hours of total concentration on one hard task, with no distractions at all.",
            definitionNative = "Полная сосредоточенность на одной сложной задаче, когда ничто не отвлекает.",
            example = "Phones off, door closed: writing a novel takes hours of deep work.",
            exampleNative = "Телефоны выключены, дверь закрыта: чтобы написать роман, нужны часы deep work.",
            rarity = "UNCOMMON", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_culture", fillInBlankExclusions = listOf(47017L, 47019L, 47021L),
            fillInBlankDistractors = listOf("small talk", "paperwork", "data entry", "video calls", "team building", "customer service", "office gossip", "public speaking", "manual labour", "housework", "online shopping", "window shopping", "physical exercise", "group therapy", "heavy traffic", "air travel", "jet lag", "loud music"),
            quizConflicts = listOf(47021L, 47022L)),
        WordEntity(
            id = 47019, original = "flexible hours", transliteration = "[ˈflɛksəbəl ˈaʊərz]", translation = "гибкий график",
            definition = "An arrangement where staff choose when to start and end the day instead of fixed nine-to-five.",
            definitionNative = "Договорённость, при которой сотрудник сам выбирает начало и конец дня, а не работает с девяти до пяти.",
            example = "I have flexible hours, so I can start at seven or at eleven.",
            exampleNative = "У меня flexible hours, поэтому я могу начинать в семь или в одиннадцать.",
            rarity = "UNCOMMON", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_culture", fillInBlankExclusions = listOf(47017L, 47018L, 47021L),
            quizConflicts = listOf(47001L, 47002L),
            fillInBlankDistractors = listOf("strict deadlines", "long meetings", "job interviews", "noisy colleagues", "low wages", "good references", "business cards", "computer skills", "office shoes", "unpaid bills", "back problems", "reading glasses", "bad manners", "twin sisters", "sore eyes", "high heels")),
        WordEntity(
            id = 47020, original = "offboarding", transliteration = "[ˌɒfˈbɔːrdɪŋ]", translation = "офбординг",
            definition = "The process of closing access, returning gear and handing over tasks when an employee leaves.",
            definitionNative = "Процесс закрытия доступов, возврата техники и передачи задач при уходе сотрудника.",
            example = "On her last day, offboarding took an hour: she returned her laptop and her pass.",
            exampleNative = "В её последний день offboarding занял час: она вернула ноутбук и пропуск.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "noun",
            semanticGroup = "work_remote_culture",
            fillInBlankDistractors = listOf("onboarding", "recruitment", "brainstorming", "networking", "training", "payroll", "accounting", "overtime", "telemarketing", "commuting", "maternity leave", "jury duty", "parking", "breakfast", "shopping", "sightseeing", "housework", "gardening")),
        WordEntity(
            id = 47021, original = "productivity hack", transliteration = "[ˌprɒdʌkˈtɪvɪti hæk]", translation = "лайфхак для продуктивности",
            definition = "A small trick or habit that helps a person get more done in less time.",
            definitionNative = "Маленький приём или привычка, помогающие сделать больше за меньшее время.",
            example = "My favourite productivity hack is doing the hardest task first thing in the morning.",
            exampleNative = "Мой любимый productivity hack — делать самую трудную задачу с самого утра.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_culture", fillInBlankExclusions = listOf(47017L, 47018L, 47019L),
            fillInBlankDistractors = listOf("job title", "lunch break", "dress code", "meeting room", "business trip", "video call", "pay rise", "sick day", "time zone", "office plant", "email address", "computer game", "board game", "school subject", "public holiday", "coffee shop", "holiday resort", "bus route"),
            quizConflicts = listOf(47018L, 47022L)),

        // ── work_remote_deliverables (распределённые команды и форматы) ───────
        WordEntity(
            id = 47022, original = "focus block", transliteration = "[ˈfoʊkəs blɒk]", translation = "фокус-блок",
            definition = "A calendar slot reserved for one task with notifications off and no meetings allowed.",
            definitionNative = "Отрезок в календаре под одну задачу — без уведомлений и встреч.",
            example = "In my daily focus block, I mute all chats and write code without a break.",
            exampleNative = "Во время ежедневного focus block я отключаю все чаты и пишу код без перерыва.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_deliverables", fillInBlankExclusions = listOf(47024L),
            fillInBlankDistractors = listOf("stand-up", "team call", "staff meeting", "status update", "sales call", "sales report", "newsletter", "news bulletin", "weather report", "gym class", "English class", "piano lesson", "school run", "dog walk", "shopping trip", "language lesson", "nap"),
            quizConflicts = listOf(47018L, 47021L)),
        WordEntity(
            id = 47023, original = "output-driven", transliteration = "[ˈaʊtpʊt ˈdrɪvən]", translation = "ориентированный на результат",
            definition = "Judging staff by the results they deliver, not by the time they sit at a desk.",
            definitionNative = "Такой, где важно, что сделано, а не сколько часов человек просидел за столом.",
            example = "Our company is output-driven: finish your tasks, and nobody counts your hours at the desk.",
            exampleNative = "Наша компания output-driven: сделай свои задачи, и никто не считает твои часы за столом.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "adjective",
            semanticGroup = "work_remote_deliverables",
            fillInBlankDistractors = listOf("bureaucratic", "hierarchical", "old-fashioned", "overstaffed", "short-staffed", "family-owned", "foreign-owned", "government-funded", "non-profit", "profitable", "bankrupt", "insolvent", "international", "world-famous", "secretive", "paperless", "air-conditioned", "wheelchair-accessible")),
        WordEntity(
            id = 47024, original = "decentralised team", transliteration = "[diːˈsɛntrəlaɪzd tiːm]", translation = "распределённая команда",
            definition = "A group of colleagues spread across many cities or countries with no main office.",
            definitionNative = "Группа коллег, разбросанных по разным городам и странам без единого главного офиса.",
            example = "Nobody shares an office in our decentralised team: we live in twelve different countries.",
            exampleNative = "В нашей decentralised team ни у кого нет общего офиса: мы живём в двенадцати разных странах.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "work_remote_deliverables", fillInBlankExclusions = listOf(47022L),
            fillInBlankDistractors = listOf("head office", "local branch", "open-plan office", "business centre", "training centre", "meeting room", "reception area", "night shift", "factory canteen", "city council", "local library", "village shop", "street market", "school choir", "swimming club", "neighbourhood watch", "football stadium", "car park"),
            quizConflicts = listOf(47001L, 47003L)),
        WordEntity(
            id = 47025, original = "all-hands", transliteration = "[ˌɔːl ˈhændz]", translation = "общее собрание",
            definition = "A company-wide meeting where every employee joins to hear updates from leadership.",
            definitionNative = "Встреча всей компании, на которой руководство рассказывает новости.",
            example = "The CEO told the whole company about next year's plans at Monday's all-hands.",
            exampleNative = "Гендиректор рассказал всей компании о планах на следующий год на понедельничном all-hands.",
            rarity = "RARE", setId = 470, languagePair = "en-ru", pos = "noun",
            semanticGroup = "work_remote_deliverables",
            quizConflicts = listOf(47015L),
            fillInBlankDistractors = listOf("one-to-one", "job interview", "driving test", "fire drill", "piano lesson", "yoga class", "swimming lesson", "eye test", "blood test", "spelling test", "maths exam", "chess match", "football practice", "dress rehearsal", "school play", "marathon", "haircut")),
    )
}
