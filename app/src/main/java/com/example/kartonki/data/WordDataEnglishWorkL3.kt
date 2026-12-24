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
            description = "Углублённая лексика работы: дедлайны, корпоративная динамика, профразвитие",
            languagePair = "en-ru",
            orderIndex = 301,
            topic = "Работа и карьера", level = 3),
    )

    val words: List<WordEntity> = listOf(

        // ── work_processes (5) ────────────────────────────────────────────

        WordEntity(id = 33801, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "onboard", transliteration = "[ˌɑnˈbɔrd]", translation = "вводить в курс дела (нового сотрудника)",
            definition = "To guide a new hire through training so they settle into their role.",
            definitionNative = "Помочь человеку освоиться на работе в первые дни: познакомить с коллегами, обучить и всё показать.",
            example = "HR will onboard the new starters with a tour, some training and a welcome pack.",
            exampleNative = "Отдел кадров будет onboard новичков с помощью экскурсии, обучения и приветственного набора.",
            pos = "verb", semanticGroup = "work_processes", fillInBlankExclusions = listOf(33802L, 33803L, 33804L, 33805L, 33810L, 33823L, 33824L),
            fillInBlankDistractors = listOf("sack", "dismiss", "demote", "outsource", "bankrupt", "audit", "postpone", "negotiate", "submit", "draft", "launch", "export", "refund", "merge", "renovate", "download", "cancel"),
            quizConflicts = listOf(33824L, 33825L, 33802L, 33823L)),

        WordEntity(id = 33802, setId = 338, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "mentor", transliteration = "[ˈmɛnˌtɔr]", translation = "наставлять (быть наставником)",
            definition = "To guide and teach a less experienced colleague over a long time.",
            definitionNative = "Долгое время направлять менее опытного коллегу и делиться с ним знаниями.",
            example = "Experienced nurses mentor the trainees, sharing advice and encouraging them every week.",
            exampleNative = "Опытные медсёстры mentor стажёров, делятся советами и подбадривают их каждую неделю.",
            pos = "verb", semanticGroup = "work_processes", fillInBlankExclusions = listOf(33801L, 33803L, 33804L, 33805L, 33810L, 33823L, 33824L),
            fillInBlankDistractors = listOf("sack", "dismiss", "demote", "outsource", "postpone", "negotiate", "draft", "submit", "launch", "refund", "export", "merge", "forge", "renovate", "withdraw", "renew", "download"),
            quizConflicts = listOf(33824L, 33801L, 33818L, 33823L)),

        WordEntity(id = 33803, setId = 338, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "prioritize", transliteration = "[praɪˈɔrəˌtaɪz]", translation = "расставлять приоритеты",
            definition = "To decide which tasks are most urgent and should be done first.",
            definitionNative = "Решать, какие задачи важнее всего и должны быть сделаны первыми.",
            example = "Hospital doctors prioritize serious injuries over coughs and colds.",
            exampleNative = "Врачи в больнице prioritize: серьёзные травмы для них важнее кашля и простуды.",
            pos = "verb", semanticGroup = "work_processes", fillInBlankExclusions = listOf(33801L, 33802L, 33804L, 33805L),
            fillInBlankDistractors = listOf("postpone", "cancel", "schedule", "delay", "ignore", "report", "diagnose", "cause", "prevent", "record", "describe", "discuss", "hide", "organise", "invent", "forget", "imitate"),
            quizConflicts = listOf(33805L)),

        WordEntity(id = 33804, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "debrief", transliteration = "[diˈbrif]", translation = "подводить итоги с командой (после задания)",
            definition = "To meet after a project and discuss what went well or wrong.",
            definitionNative = "Собрать участников, когда проект завершён, и разобрать, что удалось, а что нет.",
            example = "After the rescue, the chief sat down to debrief the crew on every mistake.",
            exampleNative = "После спасательной операции начальник сел debrief с бригадой по каждой ошибке.",
            pos = "verb", semanticGroup = "work_processes", fillInBlankExclusions = listOf(33801L, 33802L, 33803L, 33805L, 33810L, 33823L, 33824L),
            fillInBlankDistractors = listOf("recruit", "promote", "replace", "hire", "dismiss", "onboard", "sue", "pay", "reward", "suspend", "relocate", "appoint", "demote", "evacuate", "outsource", "headhunt", "overtake"),
            quizConflicts = listOf(33825L, 33813L)),

        WordEntity(id = 33805, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "expedite", transliteration = "[ˈɛkspəˌdaɪt]", translation = "ускорять (выполнение задачи)",
            definition = "To make a process happen sooner or move forward more quickly.",
            definitionNative = "Делать так, чтобы дело двигалось быстрее и закончилось раньше.",
            example = "Paying extra will expedite your delivery, so the parcel comes tomorrow instead of next week.",
            exampleNative = "Доплата поможет expedite доставку, и посылка придёт завтра, а не на следующей неделе.",
            pos = "verb", semanticGroup = "work_processes", fillInBlankExclusions = listOf(33801L, 33802L, 33803L, 33804L),
            fillInBlankDistractors = listOf("delay", "postpone", "cancel", "suspend", "refund", "withdraw", "hinder", "disrupt", "complicate", "reject", "lose", "reduce", "negotiate", "replace", "outsource", "damage"),
            quizConflicts = listOf(33803L)),

        // ── work_career_moves (5) ─────────────────────────────────────────

        WordEntity(id = 33806, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "secondment", transliteration = "[sɪˈkɑndmənt]", translation = "временный перевод (в другой отдел/филиал)",
            definition = "A temporary move of a worker to another team or branch for a fixed period.",
            definitionNative = "Работа в чужой команде или городе на оговорённый срок, а потом — возвращение.",
            example = "After a six-month secondment to the Paris office, she returned to her old job in London.",
            exampleNative = "После полугодового secondment в парижский офис она вернулась на прежнюю работу в Лондоне.",
            pos = "noun", semanticGroup = "work_career_moves", fillInBlankExclusions = listOf(33807L, 33808L, 33809L),
            quizConflicts = listOf(33810L, 33807L),
            fillInBlankDistractors = listOf("salary", "bonus", "deadline", "pension", "probation", "retirement", "backlog", "audit", "invoice", "warranty", "subscription", "discount", "overdraft", "mortgage", "refund", "shortage")),

        WordEntity(id = 33807, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "sabbatical", transliteration = "[səˈbætɪkəl]", translation = "длительный отпуск (на учёбу, творчество или отдых)",
            definition = "A long break from work, often paid, used for study, travel or rest.",
            definitionNative = "Перерыв в работе на несколько месяцев или год, чтобы написать книгу или путешествовать.",
            example = "The professor is on a year's sabbatical, writing a novel instead of giving lectures.",
            exampleNative = "Профессор сейчас в годовом sabbatical: пишет роман, вместо того чтобы читать лекции.",
            pos = "noun", semanticGroup = "work_career_moves", fillInBlankExclusions = listOf(33806L, 33808L, 33809L),
            fillInBlankDistractors = listOf("deadline", "bonus", "payroll", "overtime", "promotion", "resignation", "appraisal", "backlog", "invoice", "commission", "workload", "turnover", "interview", "timetable", "pension", "audit", "recruitment"),
            quizConflicts = listOf(33806L)),

        WordEntity(id = 33808, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "retainer", transliteration = "[rɪˈteɪnər]", translation = "регулярный гонорар (за постоянное обслуживание)",
            definition = "A fixed fee paid in advance to keep an expert's services available.",
            definitionNative = "Фиксированная сумма, которую платят специалисту заранее, чтобы он всегда был готов помочь.",
            example = "The company pays its lawyer a monthly retainer to be available whenever legal problems arise.",
            exampleNative = "Компания платит своему юристу ежемесячный retainer, чтобы он был доступен при любых правовых проблемах.",
            pos = "noun", semanticGroup = "work_career_moves", fillInBlankExclusions = listOf(33806L, 33807L, 33809L),
            fillInBlankDistractors = listOf("fine", "tax", "invoice", "penalty", "dividend", "debt", "rent", "ransom", "mortgage", "toll", "visit", "compliment", "loan", "fare", "discount", "tariff", "refund")),

        WordEntity(id = 33809, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "attrition", transliteration = "[əˈtrɪʃən]", translation = "естественная убыль (сотрудников)",
            definition = "The slow loss of staff as people retire or leave and are not replaced.",
            definitionNative = "Медленное сокращение штата: люди уходят сами или на пенсию, а новых не берут.",
            example = "Nobody was sacked: the staff shrank slowly through attrition as older workers retired.",
            exampleNative = "Никого не уволили: штат медленно сокращался за счёт attrition, когда старшие работники уходили на пенсию.",
            pos = "noun", semanticGroup = "work_career_moves", fillInBlankExclusions = listOf(33806L, 33807L, 33808L, 33815L),
            fillInBlankDistractors = listOf("recruitment", "promotion", "training", "overtime", "expansion", "teamwork", "productivity", "inflation", "competition", "negotiation", "motivation", "immigration", "ambition", "leadership", "supervision", "investment", "discipline", "nepotism"),
            quizConflicts = listOf(33815L)),

        WordEntity(id = 33810, setId = 338, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "relocate", transliteration = "[ˌriˈloʊˌkeɪt]", translation = "переезжать (по работе)",
            definition = "To move to a new city or country in order to take a job there.",
            definitionNative = "Сменить город или страну проживания ради новой должности.",
            example = "When the head office moved, staff had to relocate from London to Edinburgh.",
            exampleNative = "Когда головной офис переехал, сотрудникам пришлось relocate из Лондона в Эдинбург.",
            pos = "verb", semanticGroup = "work_career_moves",
            fillInBlankDistractors = listOf("resign", "retire", "strike", "negotiate", "compete", "collaborate", "specialise", "invest", "bargain", "apologise", "hesitate", "graduate", "vote", "argue", "complain", "participate", "concentrate", "improvise"),
            quizConflicts = listOf(33806L)),

        // ── work_evaluation (5) ───────────────────────────────────────────

        WordEntity(id = 33811, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "backlog", transliteration = "[ˈbækˌlɔɡ]", translation = "невыполненные задачи (накопленный список)",
            definition = "A pile of unfinished tasks waiting in line for the team to handle.",
            definitionNative = "Куча дел, до которых у команды пока не дошли руки.",
            example = "After a week off sick, I came back to a huge backlog of unanswered emails.",
            exampleNative = "После недели на больничном меня ждал огромный backlog писем без ответа.",
            pos = "noun", semanticGroup = "work_evaluation", fillInBlankExclusions = listOf(33812L, 33813L, 33814L, 33815L),
            fillInBlankDistractors = listOf("deadline", "salary", "bonus", "promotion", "contract", "budget", "workforce", "discount", "refund", "profit", "agreement", "loan", "invoice", "debt", "turnover", "merger", "strike", "delay"),
            quizConflicts = listOf(33812L)),

        WordEntity(id = 33812, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "bottleneck", transliteration = "[ˈbɑtəlˌnɛk]", translation = "узкое место (тормозящий этап)",
            definition = "A stage in a process that slows everything down because it cannot keep up.",
            definitionNative = "Участок процесса, который не справляется с нагрузкой и задерживает всё остальное.",
            example = "With only one cashier, the checkout became a bottleneck and the queue stretched to the door.",
            exampleNative = "При единственном кассире касса стала bottleneck, и очередь растянулась до двери.",
            pos = "noun", semanticGroup = "work_evaluation", fillInBlankExclusions = listOf(33811L, 33813L, 33814L, 33815L),
            fillInBlankDistractors = listOf("milestone", "shortcut", "deadline", "contract", "merger", "partnership", "promotion", "vacancy", "franchise", "takeover", "monopoly", "bargain", "profit", "masterpiece", "salary", "refund", "breakthrough", "pension", "discount"),
            quizConflicts = listOf(33811L, 33813L)),

        WordEntity(id = 33813, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "milestone", transliteration = "[ˈmaɪlˌstoʊn]", translation = "контрольная веха (важный этап проекта)",
            definition = "A key point in a project that marks meaningful progress toward the goal.",
            definitionNative = "Значимая точка на пути к цели, по которой видно, как далеко продвинулась работа.",
            example = "Serving its millionth customer was a major milestone for the small family bakery.",
            exampleNative = "Обслуживание миллионного покупателя стало важным milestone для маленькой семейной пекарни.",
            pos = "noun", semanticGroup = "work_evaluation", fillInBlankExclusions = listOf(33811L, 33812L, 33814L, 33815L),
            fillInBlankDistractors = listOf("bottleneck", "deadline", "shortage", "merger", "takeover", "audit", "vacancy", "partnership", "invoice", "loan", "refund", "warranty", "shortcut", "strike", "tariff", "lawsuit", "debt", "pension", "auction"),
            quizConflicts = listOf(33825L, 33804L, 33812L)),

        WordEntity(id = 33814, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "punctuality", transliteration = "[ˌpʌŋkʧuˈæləti]", translation = "пунктуальность",
            definition = "The habit of arriving and finishing things at the agreed time.",
            definitionNative = "Привычка приходить и заканчивать дела в условленное время.",
            example = "Her punctuality is remarkable: in ten years she has never been late for work.",
            exampleNative = "Её punctuality поражает: за десять лет она ни разу не опоздала на работу.",
            pos = "noun", semanticGroup = "work_evaluation", fillInBlankExclusions = listOf(33811L, 33812L, 33813L, 33815L),
            fillInBlankDistractors = listOf("honesty", "creativity", "flexibility", "leadership", "productivity", "ambition", "patience", "politeness", "generosity", "curiosity", "modesty", "kindness", "confidence", "handwriting", "eloquence", "courage", "optimism", "salary")),

        WordEntity(id = 33815, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "absenteeism", transliteration = "[ˌæbsənˈtiɪzəm]", translation = "прогулы (систематическое отсутствие на работе)",
            definition = "The problem of staff repeatedly missing work, often without a good reason.",
            definitionNative = "Привычка сотрудников то и дело пропускать свои смены без уважительной причины.",
            example = "With half the staff missing every Monday, absenteeism was the factory's biggest problem.",
            exampleNative = "Каждый понедельник не хватало половины сотрудников, и главной проблемой фабрики были absenteeism.",
            pos = "noun", semanticGroup = "work_evaluation", fillInBlankExclusions = listOf(33809L, 33811L, 33812L, 33813L, 33814L),
            fillInBlankDistractors = listOf("overtime", "bureaucracy", "nepotism", "bullying", "harassment", "overproduction", "inflation", "competition", "corruption", "theft", "unemployment", "pollution", "noise", "shoplifting", "vandalism", "debt", "taxation"),
            quizConflicts = listOf(33809L)),

        // ── work_relations (5) ────────────────────────────────────────────

        WordEntity(id = 33816, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "counterpart", transliteration = "[ˈkaʊntərˌpɑrt]", translation = "коллега того же ранга (в другом офисе или организации)",
            definition = "Someone who holds an equivalent role in a different team or firm.",
            definitionNative = "Человек, занимающий равноценную должность в соседней команде или чужой компании.",
            example = "Our sales manager in London speaks daily with her counterpart, the sales manager in Madrid.",
            exampleNative = "Наш менеджер по продажам в Лондоне ежедневно говорит со своим counterpart — менеджером по продажам в Мадриде.",
            pos = "noun", semanticGroup = "work_relations", fillInBlankExclusions = listOf(33817L, 33818L, 33819L, 33820L),
            quizConflicts = listOf(33817L, 33818L),
            fillInBlankDistractors = listOf("assistant", "trainee", "secretary", "intern", "accountant", "shareholder", "recruiter", "applicant", "apprentice", "investor", "lawyer", "landlord", "tenant", "creditor", "cleaner", "bodyguard", "babysitter")),

        WordEntity(id = 33817, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "underling", transliteration = "[ˈʌndərlɪŋ]", translation = "подчинённый (с оттенком пренебрежения)",
            definition = "A worker of lower rank, often spoken of with a slight tone of contempt.",
            definitionNative = "Работник рангом ниже, которого начальник не слишком уважает.",
            example = "The director never makes his own coffee; he orders some underling to fetch it.",
            exampleNative = "Директор никогда не варит себе кофе сам: он приказывает какому-нибудь underling его принести.",
            pos = "noun", semanticGroup = "work_relations", fillInBlankExclusions = listOf(33816L, 33818L, 33819L, 33820L),
            fillInBlankDistractors = listOf("superior", "supervisor", "boss", "chairman", "president", "shareholder", "employer", "founder", "investor", "auditor", "inspector", "customer", "landlord", "rival", "mayor", "ambassador", "millionaire", "celebrity", "judge"),
            quizConflicts = listOf(33816L, 33818L)),

        WordEntity(id = 33818, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "protege", transliteration = "[ˈproʊtəˌʒeɪ]", translation = "протеже (молодой подопечный наставника)",
            definition = "A young person guided in their career by an experienced senior figure.",
            definitionNative = "Начинающий специалист, чью карьеру продвигает опытный старший коллега.",
            example = "The old violinist taught his young protege everything and proudly launched the boy's career.",
            exampleNative = "Старый скрипач научил своего молодого protege всему и с гордостью дал старт карьере мальчика.",
            pos = "noun", semanticGroup = "work_relations", fillInBlankExclusions = listOf(33816L, 33817L, 33819L, 33820L),
            quizConflicts = listOf(33816L, 33817L, 33802L),
            fillInBlankDistractors = listOf("boss", "employer", "supervisor", "predecessor", "agent", "investor", "sponsor", "rival", "critic", "opponent", "patron", "landlord", "creditor", "customer", "dentist", "babysitter")),

        WordEntity(id = 33819, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "micromanager", transliteration = "[ˈmaɪkroʊˌmænɪʤər]", translation = "руководитель, лезущий в каждую мелочь",
            definition = "A boss who controls every tiny detail and rarely lets staff act alone.",
            definitionNative = "Начальник, который следит за любым действием сотрудников и не даёт им решать самим.",
            example = "My boss is a micromanager: she checks every email before I can send it.",
            exampleNative = "Моя начальница — micromanager: она проверяет каждое письмо, прежде чем я могу его отправить.",
            pos = "noun", semanticGroup = "work_relations", fillInBlankExclusions = listOf(33816L, 33817L, 33818L, 33820L),
            fillInBlankDistractors = listOf("freelancer", "newcomer", "trainee", "recruit", "volunteer", "procrastinator", "visionary", "pushover", "beginner", "daydreamer", "pessimist", "genius", "coward", "pensioner", "millionaire", "vegetarian", "celebrity", "dropout")),

        WordEntity(id = 33820, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "whistleblower", transliteration = "[ˈwɪsəlˌbloʊər]", translation = "разоблачитель (сообщающий о нарушениях)",
            definition = "A worker who publicly reveals wrongdoing inside the company they serve.",
            definitionNative = "Сотрудник, который открыто рассказывает о незаконных делах внутри своей компании.",
            example = "The engineer became a whistleblower when he told reporters about his employer's fraud.",
            exampleNative = "Инженер стал whistleblower, когда рассказал журналистам о мошенничестве своего работодателя.",
            pos = "noun", semanticGroup = "work_relations", fillInBlankExclusions = listOf(33816L, 33817L, 33818L, 33819L),
            fillInBlankDistractors = listOf("shareholder", "customer", "supplier", "competitor", "headhunter", "founder", "chairman", "landlord", "tenant", "shoplifter", "fraudster", "pensioner", "buyer", "burglar", "tycoon", "smuggler")),

        // ── work_modes (5) ────────────────────────────────────────────────

        WordEntity(id = 33821, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "moonlight", transliteration = "[ˈmunˌlaɪt]", translation = "подрабатывать (после основной работы)",
            definition = "To hold a second job after the main one, often quietly in the evening.",
            definitionNative = "Вечерами трудиться ещё где-то, часто втайне от начальства, чтобы получать больше денег.",
            example = "Many young actors moonlight as waiters because acting alone doesn't pay the rent.",
            exampleNative = "Многие молодые актёры moonlight официантами, потому что одной игрой на сцене за квартиру не заплатить.",
            pos = "verb", semanticGroup = "work_modes", fillInBlankExclusions = listOf(33822L, 33823L, 33824L),
            fillInBlankDistractors = listOf("retire", "strike", "commute", "compete", "negotiate", "invest", "collaborate", "relocate", "participate", "overspend", "apologise", "graduate", "hesitate", "complain", "succeed", "borrow", "interfere", "quarrel"),
            quizConflicts = listOf(33822L)),

        WordEntity(id = 33822, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "telecommute", transliteration = "[ˈtɛləkəˌmjut]", translation = "работать удалённо (через интернет)",
            definition = "To do the job from home using a computer instead of going to the office.",
            definitionNative = "Выполнять свои обязанности из дома за компьютером, не приезжая в офис.",
            example = "Thanks to fast internet, she can telecommute from her cottage and rarely visits the office.",
            exampleNative = "Благодаря быстрому интернету она может telecommute из своего загородного домика и редко бывает в офисе.",
            pos = "verb", semanticGroup = "work_modes", fillInBlankExclusions = listOf(33802L, 33821L, 33823L, 33824L),
            fillInBlankDistractors = listOf("resign", "retire", "relocate", "strike", "overwork", "specialise", "merge", "emigrate", "escape", "hesitate", "queue", "trespass", "hitchhike", "collapse", "retreat", "overspend", "sleepwalk"),
            quizConflicts = listOf(33821L)),

        WordEntity(id = 33823, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "upskill", transliteration = "[ˌʌpˈskɪl]", translation = "повышать квалификацию",
            definition = "To learn new abilities so that you can take on harder tasks in your current job.",
            definitionNative = "Осваивать новые навыки, чтобы в своей же профессии браться за более сложные задачи.",
            example = "Take an evening course to upskill so that you can handle more complex projects.",
            exampleNative = "Запишитесь на вечерние курсы, чтобы upskill и справляться с более сложными проектами.",
            pos = "verb", semanticGroup = "work_modes", fillInBlankExclusions = listOf(33821L, 33822L, 33824L),
            fillInBlankDistractors = listOf("retire", "resign", "strike", "commute", "overwork", "underperform", "moonlight", "procrastinate", "oversleep", "gossip", "quarrel", "emigrate", "trespass", "queue", "vote", "overspend", "sunbathe", "hitchhike"),
            quizConflicts = listOf(33824L, 33801L, 33802L)),

        WordEntity(id = 33824, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "reskill", transliteration = "[ˌriˈskɪl]", translation = "переобучаться (на новую профессию)",
            definition = "To train for a different trade when your old role is no longer needed.",
            definitionNative = "Осваивать другую специальность, когда прежняя роль больше не нужна.",
            example = "When the coal mine closed, the miners had to reskill as electricians and plumbers.",
            exampleNative = "Когда угольная шахта закрылась, шахтёрам пришлось reskill на электриков и сантехников.",
            pos = "verb", semanticGroup = "work_modes", fillInBlankExclusions = listOf(33810L, 33821L, 33822L, 33823L),
            fillInBlankDistractors = listOf("resign", "strike", "commute", "negotiate", "overwork", "invest", "bargain", "protest", "vote", "apologise", "hesitate", "queue", "complain", "gossip", "quarrel", "celebrate", "overspend", "procrastinate"),
            quizConflicts = listOf(33801L, 33802L, 33823L)),

        WordEntity(id = 33825, setId = 338, languagePair = "en-ru", rarity = "RARE",
            original = "kick-off", transliteration = "[ˈkɪˌkɔf]", translation = "стартовая встреча (по проекту)",
            definition = "The first meeting that opens a project and sets goals for everyone.",
            definitionNative = "Первый общий сбор, на котором команде объясняют цели новой работы.",
            example = "At Monday's project kick-off, the new team met for the first time and agreed its goals.",
            exampleNative = "В понедельник на kick-off проекта новая команда впервые встретилась и согласовала цели.",
            pos = "noun", semanticGroup = "work_modes", fillInBlankExclusions = listOf(33813L),
            fillInBlankDistractors = listOf("budget", "backlog", "contract", "bottleneck", "payroll", "merger", "invoice", "bonus", "salary", "vacancy", "lawsuit", "shortage", "resignation", "retirement", "redundancy", "overdraft", "refund", "strike"),
            quizConflicts = listOf(33801L, 33804L, 33813L)),
    )
}
