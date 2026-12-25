package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Работа и карьера (level 3, углублённый).
 *
 * Set 338: «Работа и карьера: углублённая лексика».
 * Процессы, карьерные движения, оценка результата, корпоративные отношения и
 * современные форматы занятости (B2).
 *
 * Распределение редкости: 22 RARE + 3 UNCOMMON — два смежных уровня шкалы.
 *
 * Дополняет уже существующие сеты темы «Работа и карьера»:
 *   - Set 280 (WordDataEnglishBatch12.kt)   — L1 COMMON (базовые профессии).
 *   - Set 203 (WordDataEnglishExpanded.kt)  — L2 COMMON/UNCOMMON (распространённые профессии).
 *   - Set 243 (WordDataEnglishExpanded.kt)  — L4 RARE (узкоспециализированные профессии).
 *   - Set 339 (WordDataEnglishWorkL5.kt)    — L5 LEGENDARY (создаётся параллельно).
 *
 * Слова setId=338 не пересекаются с другими сетами темы (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   work_processes        — onboard, mentor, prioritize, debrief, expedite
 *   work_career_moves     — secondment, sabbatical, retainer, attrition, relocate
 *   work_evaluation       — backlog, bottleneck, milestone, punctuality, absenteeism
 *   work_relations        — counterpart, underling, protege, micromanager, whistleblower
 *   work_modes            — moonlight, telecommute, upskill, reskill, kickoff
 *
 * Word IDs: 33801..33825 (setId × 100 + position).
 */
object WordDataEnglishWorkL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 338, name = "Работа и карьера",
            description = "Проекты и люди в команде: этапы, приоритеты, наставники, трудоголики и разоблачители",
            languagePair = "en-ru",
            orderIndex = 301,
            topic = "Работа и карьера", level = 3),
    )

    val words: List<WordEntity> = listOf(

        // ── work_processes (5) ────────────────────────────────────────────

        WordEntity(id = 33801, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "mentor", transliteration = "[ˈmɛnˌtɔr]", translation = "наставлять (быть наставником)",
            definition = "To guide and teach a less experienced colleague over a long time.",
            definitionNative = "Долгое время направлять менее опытного коллегу и делиться с ним знаниями.",
            example = "Experienced nurses mentor the trainees, sharing advice and encouraging them every week.",
            exampleNative = "Опытные медсёстры mentor стажёров, делятся советами и подбадривают их каждую неделю.",
            pos = "verb", semanticGroup = "work_growth",
            fillInBlankDistractors = listOf("dismiss", "deceive", "imitate", "ignore", "evict", "betray", "insult", "bribe", "evade", "bully", "envy", "abandon", "kidnap", "overcharge", "blackmail"),
            quizConflicts = listOf(33803L, 33805L, 33806L, 33812L)),

        WordEntity(id = 33802, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "prioritize", transliteration = "[praɪˈɔrəˌtaɪz]", translation = "расставлять приоритеты",
            definition = "To decide which tasks are most urgent and should be done first.",
            definitionNative = "Решать, какие задачи важнее всего и должны быть сделаны первыми.",
            example = "You can't do everything today, so prioritize and start with the urgent tasks.",
            exampleNative = "Вы не сможете сделать всё сегодня, поэтому prioritize и начните со срочных задач.",
            pos = "verb", semanticGroup = "work_tasks",
            quizConflicts = listOf(33803L, 33804L, 33805L, 33821L, 33824L),
            fillInBlankDistractors = listOf("panic", "complain", "quarrel", "hibernate", "celebrate", "gossip", "surrender", "daydream", "hesitate", "procrastinate", "oversleep", "faint", "sunbathe", "emigrate", "eavesdrop")),

        WordEntity(id = 33803, setId = 338, languagePair = "en-ru", rarity = "EPIC",
            original = "debrief", transliteration = "[diˈbrif]", translation = "подводить итоги (после задания)",
            definition = "To meet after a project and discuss what went well or wrong.",
            definitionNative = "Собираться, когда работа закончена, и разбирать, что удалось, а что нет.",
            example = "After every rescue, we meet to debrief and discuss what went wrong.",
            exampleNative = "После каждой спасательной операции мы собираемся, чтобы debrief и обсудить, что пошло не так.",
            pos = "verb", semanticGroup = "work_meetings",
            quizConflicts = listOf(33801L, 33802L, 33806L, 33821L),
            fillInBlankDistractors = listOf("procrastinate", "hibernate", "capitulate", "abscond", "loiter", "hitchhike", "stagger", "moonlight", "migrate", "meander", "stammer", "flee", "eavesdrop", "gloat", "elope")),

        WordEntity(id = 33804, setId = 338, languagePair = "en-ru", rarity = "EPIC",
            original = "expedite", transliteration = "[ˈɛkspəˌdaɪt]", translation = "ускорять (выполнение задачи)",
            definition = "To make a process happen sooner or move forward more quickly.",
            definitionNative = "Делать так, чтобы дело двигалось быстрее и закончилось раньше.",
            example = "Paying extra will expedite your delivery, so the package comes tomorrow, not next week.",
            exampleNative = "Доплата expedite вашу доставку, так что посылка придёт завтра, а не на следующей неделе.",
            pos = "verb", semanticGroup = "work_tasks",
            quizConflicts = listOf(33802L, 33824L),
            fillInBlankDistractors = listOf("hinder", "impede", "jeopardize", "thwart", "nullify", "forfeit", "disrupt", "prolong", "misplace", "obstruct", "sabotage", "squander", "relinquish", "contaminate", "complicate")),

        WordEntity(id = 33805, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "upskill", transliteration = "[ˌʌpˈskɪl]", translation = "повышать квалификацию",
            definition = "To learn new abilities so that you can do harder tasks in your job.",
            definitionNative = "Осваивать новые навыки, чтобы в своей же профессии браться за более сложные задачи.",
            example = "She took evening courses to upskill and now handles more complex projects.",
            exampleNative = "Она ходила на вечерние курсы, чтобы upskill, и теперь ведёт более сложные проекты.",
            pos = "verb", semanticGroup = "work_growth",
            quizConflicts = listOf(33801L, 33802L, 33806L),
            fillInBlankDistractors = listOf("retire", "hibernate", "gossip", "oversleep", "procrastinate", "eavesdrop", "trespass", "hitchhike", "sunbathe", "overeat", "panic", "quarrel", "faint", "shoplift")),

        // ── work_career_moves (5) ─────────────────────────────────────────

        WordEntity(id = 33806, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "recruit", transliteration = "[rɪˈkrut]", translation = "набирать (сотрудников)",
            definition = "To find new people and persuade them to join a company, team or army.",
            definitionNative = "Искать подходящих людей и приглашать их в фирму, армию или клуб.",
            example = "We need to recruit ten new engineers before the factory opens this fall.",
            exampleNative = "Нам нужно recruit десять новых инженеров до открытия завода этой осенью.",
            pos = "verb", semanticGroup = "work_growth",
            fillInBlankDistractors = listOf("evict", "bribe", "deport", "betray", "imitate", "insult", "hypnotize", "sue", "adopt", "blackmail", "export", "photocopy", "download", "disguise", "outlive"),
            quizConflicts = listOf(33801L, 33803L, 33805L, 33815L, 33824L)),

        WordEntity(id = 33807, setId = 338, languagePair = "en-ru", rarity = "EPIC",
            original = "stipulate", transliteration = "[ˈstɪpjəˌleɪt]", translation = "оговаривать, предусматривать (в договоре)",
            definition = "To state clearly in a contract or set of rules that something is required.",
            definitionNative = "Чётко прописывать обязательное требование в контракте, законе или правилах.",
            example = "The riding club's rules stipulate that every member must wear a helmet.",
            exampleNative = "Правила конного клуба stipulate, что каждый член клуба обязан носить шлем.",
            pos = "verb", semanticGroup = "work_tasks",
            quizConflicts = listOf(33824L),
            fillInBlankDistractors = listOf("speculate", "conjecture", "lament", "muse", "quip", "grumble", "ruminate", "brag", "marvel", "confess", "overhear", "gloat", "hallucinate", "whine", "fantasize")),

        WordEntity(id = 33808, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "bottleneck", transliteration = "[ˈbɑtəlˌnɛk]", translation = "узкое место (тормозящий этап)",
            definition = "A stage in a process that slows everything down because it cannot keep up.",
            definitionNative = "Участок в цепочке работ, который не справляется с нагрузкой и задерживает остальных.",
            example = "With just one cashier, the checkout became a bottleneck, and long lines formed.",
            exampleNative = "Кассир был всего один, поэтому касса стала bottleneck, и выстроились длинные очереди.",
            pos = "noun", semanticGroup = "work_projects",
            quizConflicts = listOf(33809L),
            fillInBlankDistractors = listOf("shortcut", "masterpiece", "franchise", "monopoly", "breakthrough", "partnership", "vacancy", "hoax", "souvenir", "hobby", "pension", "discount", "password", "lawsuit", "bargain")),

        WordEntity(id = 33809, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "milestone", transliteration = "[ˈmaɪlˌstoʊn]", translation = "веха, важный этап",
            definition = "A key point in a project that marks meaningful progress toward the goal.",
            definitionNative = "Значимая точка на пути к цели, по которой видно, как далеко продвинулась работа.",
            example = "Selling its millionth loaf was a major milestone for the small family bakery.",
            exampleNative = "Продажа миллионной буханки стала важной milestone для маленькой семейной пекарни.",
            pos = "noun", semanticGroup = "work_projects",
            quizConflicts = listOf(33808L, 33810L),
            fillInBlankDistractors = listOf("shortage", "lawsuit", "burglary", "epidemic", "drought", "renovation", "merger", "strike", "tariff", "warranty", "vacancy", "obstacle", "injury", "earthquake", "loan")),

        WordEntity(id = 33810, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "kickoff", transliteration = "[ˈkɪkˌɔf]", translation = "стартовая встреча (по проекту)",
            definition = "The first meeting that opens a project and sets goals for everyone.",
            definitionNative = "Первый общий сбор, на котором команде объясняют цели новой работы.",
            example = "At the project kickoff, teammates met for the first time and set goals.",
            exampleNative = "На kickoff по проекту коллеги познакомились и поставили цели.",
            pos = "noun", semanticGroup = "work_meetings",
            quizConflicts = listOf(33809L, 33817L, 33818L),
            fillInBlankDistractors = listOf("invoice", "payroll", "vacancy", "warranty", "overdraft", "salary", "pension", "refund", "bankruptcy", "mortgage", "divorce", "eviction", "lawsuit", "alimony", "funeral")),

        // ── work_evaluation (5) ───────────────────────────────────────────

        WordEntity(id = 33811, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "counterpart", transliteration = "[ˈkaʊntərˌpɑrt]", translation = "коллега того же ранга (в другой организации)",
            definition = "A person with the same position as yours in a different company or country.",
            definitionNative = "Человек с такой же должностью, как у вас, но из чужой компании или страны.",
            example = "Our head nurse often calls her counterpart, the head nurse at the children's hospital.",
            exampleNative = "Наша старшая медсестра часто звонит своей counterpart — старшей медсестре детской больницы.",
            pos = "noun", semanticGroup = "work_people",
            quizConflicts = listOf(33812L, 33815L, 33816L),
            fillInBlankDistractors = listOf("trainee", "intern", "apprentice", "accountant", "chauffeur", "janitor", "bodyguard", "babysitter", "plumber", "lawyer", "hairdresser", "gardener", "veterinarian", "optician", "mechanic")),

        WordEntity(id = 33812, setId = 338, languagePair = "en-ru", rarity = "EPIC",
            original = "protege", transliteration = "[ˈproʊtəˌʒeɪ]", translation = "протеже, подопечный",
            definition = "A young person guided in their career by an experienced senior figure.",
            definitionNative = "Начинающий специалист, чью карьеру продвигает опытный и влиятельный покровитель.",
            example = "The old violinist taught his young protege everything and launched the boy's career.",
            exampleNative = "Старый скрипач научил своего юного protege всему и дал старт карьере мальчика.",
            pos = "noun", semanticGroup = "work_people",
            fillInBlankDistractors = listOf("ombudsman", "plaintiff", "predecessor", "creditor", "magistrate", "tycoon", "tyrant", "dictator", "superior", "defendant", "traitor", "shareholder", "usurper", "impostor", "assailant"),
            quizConflicts = listOf(33801L, 33811L, 33816L)),

        WordEntity(id = 33813, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "micromanager", transliteration = "[ˈmaɪkroʊˌmænɪʤər]", translation = "микроменеджер (лезет во все мелочи)",
            definition = "A boss who controls every tiny detail and rarely lets staff act alone.",
            definitionNative = "Начальник, который следит за каждым шагом сотрудников и не даёт им решать самим.",
            example = "My boss is a micromanager: she checks every email before I can send it.",
            exampleNative = "Моя начальница — micromanager: она проверяет каждое письмо, прежде чем я его отправлю.",
            pos = "noun", semanticGroup = "work_people",
            quizConflicts = listOf(33825L),
            fillInBlankDistractors = listOf("pushover", "daydreamer", "vegetarian", "freelancer", "slacker", "prankster", "recluse", "millionaire", "bookworm", "procrastinator", "gambler", "celebrity", "miser", "volunteer", "chatterbox")),

        WordEntity(id = 33814, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "whistleblower", transliteration = "[ˈwɪsəlˌbloʊər]", translation = "разоблачитель (нарушений в компании)",
            definition = "A worker who reports illegal or dishonest acts by their own employer.",
            definitionNative = "Сотрудник, который сообщает прессе или полиции о незаконных делах своей фирмы.",
            example = "The engineer became a whistleblower when he told reporters about his employer's fraud.",
            exampleNative = "Инженер стал whistleblower, когда рассказал журналистам о мошенничестве своего работодателя.",
            pos = "noun", semanticGroup = "work_people",
            fillInBlankDistractors = listOf("shareholder", "supplier", "bookkeeper", "founder", "landlord", "tenant", "shoplifter", "smuggler", "tycoon", "burglar", "billionaire", "trainee", "receptionist", "bodyguard", "chauffeur")),

        WordEntity(id = 33815, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "headhunter", transliteration = "[ˈhɛdˌhʌntər]", translation = "хедхантер (охотник за специалистами)",
            definition = "Someone paid to find top managers and lure them to a different employer.",
            definitionNative = "Тот, кто сам находит и переманивает лучших руководителей в другие компании.",
            example = "A headhunter called and offered her a top job at a rival bank.",
            exampleNative = "Позвонил headhunter и предложил ей высокую должность в банке-конкуренте.",
            pos = "noun", semanticGroup = "work_people",
            fillInBlankDistractors = listOf("trainee", "cashier", "courier", "plumber", "waiter", "librarian", "babysitter", "tourist", "dentist", "florist", "locksmith", "janitor", "patient", "paramedic", "burglar"),
            quizConflicts = listOf(33806L, 33811L)),

        // ── work_relations (5) ────────────────────────────────────────────

        WordEntity(id = 33816, setId = 338, languagePair = "en-ru", rarity = "EPIC",
            original = "underling", transliteration = "[ˈʌndərlɪŋ]", translation = "подчинённый (пренебрежительно)",
            definition = "A person of low rank whom the boss does not treat as important.",
            definitionNative = "Работник рангом ниже, которого начальник не слишком уважает.",
            example = "The director never makes his own coffee; he orders some underling to fetch it.",
            exampleNative = "Директор никогда не варит себе кофе сам: он приказывает какому-нибудь underling принести его.",
            pos = "noun", semanticGroup = "work_people",
            quizConflicts = listOf(33811L, 33812L),
            fillInBlankDistractors = listOf("magistrate", "tycoon", "potentate", "ambassador", "creditor", "shareholder", "adversary", "connoisseur", "superior", "philanthropist", "sovereign", "nemesis", "patriarch", "archbishop", "dignitary")),

        WordEntity(id = 33817, setId = 338, languagePair = "en-ru", rarity = "EPIC",
            original = "sign-off", transliteration = "[ˈsaɪnˌɔf]", translation = "одобрение, согласование",
            definition = "Official approval that a document or plan is finished and can go ahead.",
            definitionNative = "Официальное «да» от начальства или клиента: всё проверено, можно запускать.",
            example = "We can't print the brochure until the client gives us the final sign-off.",
            exampleNative = "Мы не можем печатать брошюру, пока клиент не даст нам окончательное sign-off.",
            pos = "noun", semanticGroup = "work_projects",
            quizConflicts = listOf(33810L, 33824L),
            fillInBlankDistractors = listOf("tourniquet", "alibi", "heirloom", "antidote", "ransom", "inheritance", "diagnosis", "vendetta", "bequest", "sedative", "subpoena", "dowry", "keepsake", "placebo", "scalpel")),

        WordEntity(id = 33818, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "all-hands", transliteration = "[ˌɔlˈhændz]", translation = "общее собрание (компании)",
            definition = "A meeting where every employee hears news and plans from the top managers.",
            definitionNative = "Встреча, куда зовут и стажёров, и директоров, чтобы рассказать новости фирмы.",
            example = "The CEO told the whole company about next year's plans at Monday's all-hands.",
            exampleNative = "Гендиректор рассказал всей компании о планах на следующий год на all-hands в понедельник.",
            pos = "noun", semanticGroup = "work_meetings",
            quizConflicts = listOf(33810L),
            fillInBlankDistractors = listOf("funeral", "auction", "haircut", "math quiz", "audition", "trial", "piano lesson", "job interview", "driving test", "eye exam", "dress rehearsal", "chess match", "blood test", "spelling bee", "flea market")),

        WordEntity(id = 33819, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "workflow", transliteration = "[ˈwɜrkˌfloʊ]", translation = "рабочий процесс",
            definition = "The order of steps a task goes through, from start to finish.",
            definitionNative = "Порядок шагов, которые проходит задача от начала до конца.",
            example = "A new app automated our entire workflow, from booking clients to sending invoices.",
            exampleNative = "Новое приложение автоматизировало весь наш workflow — от записи клиентов до отправки счетов.",
            pos = "noun", semanticGroup = "work_projects",
            fillInBlankDistractors = listOf("friendship", "courage", "heritage", "childhood", "neighborhood", "marriage", "vacation", "audience", "ancestry", "reputation", "honeymoon", "loyalty", "curiosity", "adolescence", "citizenship")),

        WordEntity(id = 33820, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "groupthink", transliteration = "[ˈgrupˌθɪŋk]", translation = "групповое мышление (страх возразить большинству)",
            definition = "A team mistake where members agree too easily and stop questioning bad ideas.",
            definitionNative = "Ситуация, когда в команде все слишком легко соглашаются друг с другом и перестают спорить.",
            example = "Nobody dared to disagree, and this groupthink led to a terrible decision.",
            exampleNative = "Никто не посмел спорить, и это groupthink привело к ужасному решению.",
            pos = "noun", semanticGroup = "work_culture",
            fillInBlankDistractors = listOf("gluttony", "punctuality", "overtime", "inflation", "insomnia", "nostalgia", "vandalism", "homesickness", "shoplifting", "plagiarism", "sunburn", "jealousy", "perfectionism", "unemployment", "amnesia")),

        // ── work_modes (5) ────────────────────────────────────────────────

        WordEntity(id = 33821, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "brainstorm", transliteration = "[ˈbreɪnˌstɔrm]", translation = "проводить мозговой штурм",
            definition = "To come up with many ideas quickly as a team, without judging them.",
            definitionNative = "Вместе накидывать как можно больше идей, не критикуя их сразу.",
            example = "We had no ideas for the ad, so we met to brainstorm over pizza.",
            exampleNative = "Идей для рекламы у нас не было, поэтому мы собрались brainstorm за пиццей.",
            pos = "verb", semanticGroup = "work_meetings",
            quizConflicts = listOf(33802L, 33803L),
            fillInBlankDistractors = listOf("surrender", "hibernate", "sleepwalk", "retire", "elope", "kneel", "snore", "weep", "wrestle", "yawn", "stutter", "sunbathe", "mourn", "skydive", "jog")),

        WordEntity(id = 33822, setId = 338, languagePair = "en-ru", rarity = "EPIC",
            original = "sabbatical", transliteration = "[səˈbætɪkəl]", translation = "творческий отпуск (длительный)",
            definition = "A long break from work, often paid, used for study, travel or rest.",
            definitionNative = "Перерыв в работе на несколько месяцев или год, чтобы написать книгу или путешествовать.",
            example = "Tired of teaching, the professor took a sabbatical to travel and write a novel.",
            exampleNative = "Устав от преподавания, профессор взял sabbatical, чтобы путешествовать и написать роман.",
            pos = "noun", semanticGroup = "work_culture",
            fillInBlankDistractors = listOf("subpoena", "verdict", "reprimand", "dividend", "grievance", "referendum", "hypothesis", "tribunal", "backlog", "syllabus", "rebuttal", "surcharge", "census", "curfew", "sermon")),

        WordEntity(id = 33823, setId = 338, languagePair = "en-ru", rarity = "EPIC",
            original = "absenteeism", transliteration = "[ˌæbsənˈtiɪzəm]", translation = "прогулы (систематическое отсутствие на работе)",
            definition = "The problem of staff repeatedly missing work, often without a good reason.",
            definitionNative = "Привычка сотрудников то и дело пропускать свои смены без уважительной причины.",
            example = "With half the staff missing every Monday, absenteeism was the factory's biggest problem.",
            exampleNative = "Каждый понедельник не хватало половины сотрудников, и главной проблемой фабрики были absenteeism.",
            pos = "noun", semanticGroup = "work_culture",
            fillInBlankDistractors = listOf("nepotism", "embezzlement", "overstaffing", "bureaucracy", "extortion", "forgery", "bribery", "plagiarism", "counterfeiting", "piracy", "erosion", "censorship", "favoritism", "slander", "espionage")),

        WordEntity(id = 33824, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "authorize", transliteration = "[ˈɔθəˌraɪz]", translation = "официально разрешать, санкционировать",
            definition = "To give formal permission for something to happen or be done.",
            definitionNative = "Своей властью давать добро на что-то: на трату, поездку или сделку.",
            example = "Only the finance director can authorize payments over ten thousand dollars.",
            exampleNative = "Только финансовый директор может authorize платежи на сумму свыше десяти тысяч долларов.",
            pos = "verb", semanticGroup = "work_tasks",
            quizConflicts = listOf(33802L, 33804L, 33806L, 33807L, 33817L),
            fillInBlankDistractors = listOf("rehearse", "imitate", "decorate", "outlive", "cultivate", "evict", "translate", "interview", "befriend", "persuade", "overhear", "memorize", "interrogate", "illustrate", "exaggerate")),

        WordEntity(id = 33825, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "workaholic", transliteration = "[ˌwɜrkəˈhɑlɪk]", translation = "трудоголик",
            definition = "A person who cannot stop doing their job, even on weekends and vacations.",
            definitionNative = "Человек, который не умеет отдыхать: он и в выходные сидит за делами.",
            example = "Dad is a real workaholic: he answers office emails even on Christmas morning.",
            exampleNative = "Папа — настоящий workaholic: он отвечает на рабочие письма даже рождественским утром.",
            pos = "noun", semanticGroup = "work_people",
            quizConflicts = listOf(33813L),
            fillInBlankDistractors = listOf("pessimist", "braggart", "vegetarian", "gambler", "spendthrift", "daydreamer", "slacker", "dropout", "miser", "hypochondriac", "prankster", "glutton", "quitter", "freeloader", "snob")),
    )
}
