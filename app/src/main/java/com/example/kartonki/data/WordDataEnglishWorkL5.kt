package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Работа и карьера (level 5, носитель языка).
 *
 * Set 339: «Работа и карьера: носитель языка» — высокая лексика трудовых
 * отношений: организационная теория, корпоративная архаика, идиоматика (C2+).
 *
 * Распределение редкости: 20 LEGENDARY + 5 EPIC — два смежных уровня шкалы,
 * с преобладанием LEGENDARY.
 *
 * Дополняет уже существующие сеты темы «Работа и карьера»:
 *   - Set 280 (WordDataEnglishBatch12.kt) — L1 распространённые профессии.
 *   - Set 203 (WordDataEnglishExpanded.kt) — L2 профессии и специальности.
 *   - Set 255 (WordDataEnglishBatch4.kt)   — L2 поиск работы и интервью.
 *   - Set 243 (WordDataEnglishExpanded.kt) — L4 редкие специализированные профессии.
 *   - Set 69  (WordDataEnglish.kt)         — L4 управление и организация.
 *   - Set 338 (параллельный L3)            — B2 onboard/KPI/peer/stakeholder и т. д.
 *
 * Слова setId=339 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   work_org_theory          — meritocracy, cronyism, sinecure, oligarchy, plutocracy
 *   work_archaic_roles       — apprentice, journeyman, indenture, guildsman, factotum
 *   work_corporate_speak     — synergy, monetize, scalable, kaizen, groupthink
 *   work_career_concepts     — tenure, attrition, sabbatical, stipend, retainer
 *   work_idioms_concepts     — amanuensis, magnate, tycoon, doyen, emolument
 *
 * Word IDs: 33901..33925 (setId × 100 + position).
 */
object WordDataEnglishWorkL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 339, name = "Работа и карьера",
            description = "Должности, жалованье и покровительство: синекура, гонорар, подмастерье, старейшина профессии",
            languagePair = "en-ru",
            topic = "Работа и карьера", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── work_org_theory (5) ───────────────────────────────────────────

        WordEntity(id = 33901, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "meritocracy", transliteration = "[ˌmɛrɪˈtɑkrəsi]", translation = "меритократия (власть достойных)",
            definition = "A system where people rise through talent and hard work, not birth or wealth.",
            definitionNative = "Порядок, при котором наверх поднимаются самые способные, а не самые богатые и знатные.",
            example = "In a true meritocracy, the best worker gets promoted, not the boss's nephew.",
            exampleNative = "При настоящей meritocracy повышают лучшего работника, а не племянника начальника.",
            pos = "noun", semanticGroup = "work_system",
            quizConflicts = listOf(33909L),
            fillInBlankDistractors = listOf("aristocracy", "oligarchy", "theocracy", "plutocracy", "autocracy", "dictatorship", "regency", "monarchy", "monopoly", "cartel", "stalemate", "recession", "famine", "dynasty", "quarantine")),

        WordEntity(id = 33902, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "tenure", transliteration = "[ˈtɛnjər]", translation = "бессрочная должность (преподавателя)",
            definition = "A guaranteed permanent post that protects a professor from being fired.",
            definitionNative = "Гарантия для профессора: место за ним до самой пенсии, и просто так его не уволят.",
            example = "Now that the professor has tenure, he can't be fired without a serious reason.",
            exampleNative = "Теперь, когда у профессора есть tenure, его нельзя уволить без серьёзной причины.",
            pos = "noun", semanticGroup = "work_position",
            quizConflicts = listOf(33903L, 33910L, 33918L),
            fillInBlankDistractors = listOf("tapestry", "nostalgia", "ventriloquism", "stationery", "dandruff", "clutter", "plagiarism", "turbulence", "embroidery", "sarcasm", "topography", "tonnage", "foliage", "upholstery", "jargon")),

        WordEntity(id = 33903, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "patronage", transliteration = "[ˈpætrənɪʤ]", translation = "покровительство (поддержка влиятельной персоны)",
            definition = "Support from a powerful person that opens doors to jobs and money.",
            definitionNative = "Помощь богатого или знатного человека, которая открывает двери к должностям и заказам.",
            example = "Under the duke's patronage, the poor painter could work without worrying about money.",
            exampleNative = "Под patronage герцога бедный художник мог работать, не беспокоясь о деньгах.",
            pos = "noun", semanticGroup = "work_system",
            quizConflicts = listOf(33902L, 33904L, 33909L, 33912L),
            fillInBlankDistractors = listOf("oppression", "tyranny", "surveillance", "interrogation", "hostility", "contempt", "scrutiny", "censure", "indictment", "extradition", "blockade", "forgery", "autopsy", "vendetta", "embargo")),

        WordEntity(id = 33904, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "stipend", transliteration = "[ˈstaɪpənd]", translation = "стипендия, регулярная выплата",
            definition = "A modest fixed sum paid regularly to a student, trainee or priest.",
            definitionNative = "Небольшие деньги, которые каждый месяц получает студент, стажёр или священник.",
            example = "The university pays each young researcher a modest monthly stipend to live on.",
            exampleNative = "Университет платит каждому молодому исследователю небольшую ежемесячную stipend на жизнь.",
            pos = "noun", semanticGroup = "work_pay",
            quizConflicts = listOf(33903L, 33906L, 33908L, 33914L, 33915L, 33918L, 33923L),
            fillInBlankDistractors = listOf("penalty", "ransom", "surcharge", "levy", "deficit", "mortgage", "subpoena", "overdraft", "toll", "invoice", "tariff", "reprimand", "embargo", "audit", "quorum")),

        WordEntity(id = 33905, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "tycoon", transliteration = "[taɪˈkun]", translation = "магнат, воротила",
            definition = "An extremely rich businessman who controls a large part of an industry.",
            definitionNative = "Невероятно богатый делец, который держит в руках чуть ли не целую отрасль.",
            example = "The real estate tycoon started with one apartment and now owns half the city.",
            exampleNative = "Этот tycoon в сфере недвижимости начинал с одной квартиры, а теперь владеет половиной города.",
            pos = "noun", semanticGroup = "work_status",
            quizConflicts = listOf(33917L),
            fillInBlankDistractors = listOf("castaway", "ledger", "prospectus", "coroner", "foreclosure", "stowaway", "moratorium", "depreciation", "embargo", "tribunal", "eviction", "umpire", "pallbearer", "recession", "soprano")),

        // ── work_archaic_roles (5) ────────────────────────────────────────

        WordEntity(id = 33906, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "retainer", transliteration = "[rɪˈteɪnər]", translation = "предварительный гонорар (юристу, консультанту)",
            definition = "A fee paid in advance so that an expert's services stay available to you.",
            definitionNative = "Деньги, которые специалист берёт вперёд, чтобы потом всегда быть готовым помочь.",
            example = "The lawyer won't start on the case until you pay her retainer.",
            exampleNative = "Адвокат не возьмётся за дело, пока вы не заплатите ей retainer.",
            pos = "noun", semanticGroup = "work_pay",
            quizConflicts = listOf(33904L, 33908L, 33913L, 33914L, 33915L, 33918L),
            fillInBlankDistractors = listOf("grievance", "seniority", "absenteeism", "turnover", "insolvency", "dissertation", "negligence", "embezzlement", "ledger", "audition", "letterhead", "verdict", "alibi", "testimony", "jury")),

        WordEntity(id = 33907, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "attrition", transliteration = "[əˈtrɪʃən]", translation = "естественная убыль (персонала)",
            definition = "The slow loss of staff as people retire or leave and are not replaced.",
            definitionNative = "Медленное сокращение штата: люди уходят сами или на пенсию, а новых не берут.",
            example = "Nobody was fired: the staff shrank slowly through attrition as older workers retired.",
            exampleNative = "Никого не уволили: штат понемногу сокращался за счёт attrition — пожилые уходили на пенсию.",
            pos = "noun", semanticGroup = "work_system",
            quizConflicts = listOf(33908L),
            fillInBlankDistractors = listOf("nepotism", "inflation", "seniority", "solvency", "procurement", "piracy", "recruitment", "accountability", "stewardship", "patronage", "delegation", "bureaucracy", "absolution", "arbitration", "expansion")),

        WordEntity(id = 33908, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "severance", transliteration = "[ˈsɛvərəns]", translation = "выходное пособие",
            definition = "Money a firm pays a worker who is being let go.",
            definitionNative = "Деньги, которые фирма даёт уволенному, чтобы он продержался, пока ищет новую работу.",
            example = "When the plant closed, every worker got severance worth six months' pay.",
            exampleNative = "Когда завод закрылся, каждый рабочий получил severance в размере зарплаты за полгода.",
            pos = "noun", semanticGroup = "work_pay",
            quizConflicts = listOf(33904L, 33906L, 33907L, 33914L, 33915L, 33918L),
            fillInBlankDistractors = listOf("seniority", "adherence", "solvency", "absolution", "probation", "criticism", "punctuality", "negligence", "expertise", "burnout", "accountability", "paperwork", "camaraderie", "obedience", "insomnia")),

        WordEntity(id = 33909, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cronyism", transliteration = "[ˈkroʊniˌɪzəm]", translation = "кумовство (продвижение друзей)",
            definition = "The practice of giving good jobs to friends rather than to qualified candidates.",
            definitionNative = "Лучшие места достаются не самым способным, а приятелям начальства.",
            example = "This is pure cronyism: the director gave every top job to his golf buddies.",
            exampleNative = "Это чистой воды cronyism: все высокие посты директор раздал приятелям по гольфу.",
            pos = "noun", semanticGroup = "work_system",
            quizConflicts = listOf(33901L, 33903L),
            fillInBlankDistractors = listOf("absenteeism", "asceticism", "stoicism", "plagiarism", "espionage", "insolvency", "austerity", "vandalism", "pacifism", "libel", "atavism", "meteorology", "abstention", "tautology", "piracy")),

        WordEntity(id = 33910, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sinecure", transliteration = "[ˈsaɪnɪˌkjʊr]", translation = "синекура (оплачиваемая должность без обязанностей)",
            definition = "A paid position that demands little or no real work from its holder.",
            definitionNative = "Тёплое местечко: деньги приличные, а делать почти ничего не нужно.",
            example = "His post was a sinecure: he drew a full salary but rarely showed up.",
            exampleNative = "Его должность была sinecure: он получал полный оклад, а на работе почти не показывался.",
            pos = "noun", semanticGroup = "work_position",
            quizConflicts = listOf(33902L, 33914L, 33918L, 33921L, 33922L, 33924L),
            fillInBlankDistractors = listOf("soliloquy", "crusade", "pilgrimage", "moratorium", "rebuke", "prerequisite", "crescendo", "quorum", "referendum", "gauntlet", "tribunal", "subsidiary", "limerick", "cenotaph", "treadmill")),

        // ── work_corporate_speak (5) ──────────────────────────────────────

        WordEntity(id = 33911, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "journeyman", transliteration = "[ˈʤɜrnimən]", translation = "подмастерье (обученный работник)",
            definition = "A trained craftsman who works for wages but has not yet become a master.",
            definitionNative = "Ремесло уже освоил, но своего дела пока нет: трудится на хозяина за подённую плату.",
            example = "No longer an apprentice but not yet a master, the journeyman earned daily wages.",
            exampleNative = "Уже не ученик, но ещё не мастер, journeyman получал подённую плату.",
            pos = "noun", semanticGroup = "work_craft",
            quizConflicts = listOf(33912L, 33913L),
            fillInBlankDistractors = listOf("courtier", "abbot", "sovereign", "monarch", "viscount", "conquistador", "matriarch", "tycoon", "usurper", "satrap", "aristocrat", "demagogue", "dowager", "libertine", "suitor")),

        WordEntity(id = 33912, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "indenture", transliteration = "[ɪnˈdɛnʧər]", translation = "договор об ученичестве (старинный)",
            definition = "An old contract that tied a learner to a master for a fixed number of years.",
            definitionNative = "Бумага, по которой подросток годами служит хозяину, а тот передаёт ему ремесло.",
            example = "Under his indenture, the boy had to serve the blacksmith for seven years.",
            exampleNative = "По своему indenture мальчик должен был семь лет служить у кузнеца.",
            pos = "noun", semanticGroup = "work_craft",
            quizConflicts = listOf(33903L, 33911L, 33919L),
            fillInBlankDistractors = listOf("epitaph", "soliloquy", "eulogy", "anthology", "aphorism", "tapestry", "limerick", "postscript", "odyssey", "antithesis", "alibi", "diploma", "euphoria", "souvenir", "silhouette")),

        WordEntity(id = 33913, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "factotum", transliteration = "[fækˈtoʊtəm]", translation = "слуга на все руки",
            definition = "A trusted servant who handles every kind of small task for one employer.",
            definitionNative = "И письма отвезёт, и замок починит, и ужин закажет — хозяину без него не обойтись.",
            example = "The old count's loyal factotum did everything from driving the car to mending clothes.",
            exampleNative = "Верный factotum делал для старого графа всё — от вождения машины до починки одежды.",
            pos = "noun", semanticGroup = "work_assistant",
            quizConflicts = listOf(33906L, 33911L, 33916L, 33922L),
            fillInBlankDistractors = listOf("nemesis", "creditor", "auctioneer", "conquistador", "cartographer", "lexicographer", "virtuoso", "paleontologist", "numismatist", "epidemiologist", "coroner", "umpire", "proofreader", "dermatologist", "luminary")),

        WordEntity(id = 33914, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "perquisite", transliteration = "[ˈpɜrkwəzɪt]", translation = "привилегия по должности, льгота",
            definition = "An extra benefit on top of salary, such as a free car or a club membership.",
            definitionNative = "Приятное дополнение к окладу начальника: машина с водителем, клуб, обеды за счёт фирмы.",
            example = "Free use of the company yacht is a perquisite reserved for top management.",
            exampleNative = "Бесплатно пользоваться яхтой компании — это perquisite, положенная только высшему руководству.",
            pos = "noun", semanticGroup = "work_pay",
            quizConflicts = listOf(33904L, 33906L, 33908L, 33910L, 33915L, 33918L),
            fillInBlankDistractors = listOf("prerequisite", "penalty", "hardship", "vendetta", "pilgrimage", "rebuke", "grievance", "contingency", "contraindication", "quorum", "demotion", "deterrent", "conundrum", "bereavement", "moratorium")),

        WordEntity(id = 33915, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "honorarium", transliteration = "[ˌɑnəˈrɛriəm]", translation = "символический гонорар (за разовое выступление)",
            definition = "A modest payment given as thanks for a single talk, paper or consultation.",
            definitionNative = "Скромная сумма в знак благодарности за лекцию, статью или консультацию.",
            example = "The guest speaker received a small honorarium as a thank-you for her lecture.",
            exampleNative = "В благодарность за лекцию приглашённая докладчица получила небольшой honorarium.",
            pos = "noun", semanticGroup = "work_pay",
            quizConflicts = listOf(33904L, 33906L, 33908L, 33914L, 33918L),
            fillInBlankDistractors = listOf("rebuke", "eviction", "grievance", "deficit", "embargo", "surcharge", "reprimand", "subpoena", "blemish", "conundrum", "hiatus", "hematoma", "lesion", "fiasco", "levy")),

        // ── work_career_concepts (5) ──────────────────────────────────────

        WordEntity(id = 33916, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "amanuensis", transliteration = "[əˌmænjuˈɛnsɪs]", translation = "личный секретарь-переписчик",
            definition = "An assistant who writes down what an author or scholar says aloud.",
            definitionNative = "Преданный помощник, который заносит на бумагу всё, что диктует учёный или автор.",
            example = "The blind poet dictated each line, and his amanuensis wrote it down.",
            exampleNative = "Слепой поэт диктовал каждую строку, а его amanuensis её записывал.",
            pos = "noun", semanticGroup = "work_assistant",
            quizConflicts = listOf(33913L),
            fillInBlankDistractors = listOf("pallbearer", "auctioneer", "gladiator", "coroner", "umpire", "usurper", "viscount", "conquistador", "soliloquy", "stevedore", "moratorium", "anesthesiologist", "tautology", "pseudonym", "satrap")),

        WordEntity(id = 33917, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "doyen", transliteration = "[ˈdɔɪən]", translation = "старейшина, признанный авторитет (в профессии)",
            definition = "The most senior and respected person in a field or group.",
            definitionNative = "Самый опытный и почитаемый человек в своём деле, к чьему мнению прислушиваются коллеги.",
            example = "At eighty, the critic is still honored as the doyen of American theater.",
            exampleNative = "Критику восемьдесят, и его по-прежнему чтят как doyen американского театра.",
            pos = "noun", semanticGroup = "work_status",
            quizConflicts = listOf(33905L, 33922L),
            fillInBlankDistractors = listOf("stowaway", "castaway", "bellhop", "vagabond", "coroner", "chambermaid", "vagrant", "proofreader", "sycophant", "squatter", "actuary", "locksmith", "newcomer", "trainee", "burglar")),

        WordEntity(id = 33918, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "emolument", transliteration = "[ɪˈmɑljəmənt]", translation = "вознаграждение по должности",
            definition = "A formal word for any pay or benefit that comes with holding an office.",
            definitionNative = "Официальное слово для любых денег и выгод, которые человек получает за свою службу.",
            example = "The mayor's emolument included a salary, a free house and firewood for the winter.",
            exampleNative = "В emolument мэра входили жалованье, бесплатный дом и дрова на зиму.",
            pos = "noun", semanticGroup = "work_pay",
            quizConflicts = listOf(33902L, 33904L, 33906L, 33908L, 33910L, 33914L, 33915L, 33923L),
            fillInBlankDistractors = listOf("predecessor", "abstention", "precedent", "adversary", "epiphany", "heresy", "euphemism", "escapade", "ailment", "rebuke", "confidant", "aversion", "liaison", "infatuation", "rival")),

        WordEntity(id = 33919, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "toil", transliteration = "[tɔɪl]", translation = "тяжкий труд",
            definition = "Long, hard physical work that leaves you worn out.",
            definitionNative = "Долгая изнурительная работа, от которой к вечеру валишься с ног.",
            example = "Years of toil in the coal mine had left his hands rough and scarred.",
            exampleNative = "После долгих лет toil в угольной шахте руки у него огрубели и покрылись шрамами.",
            pos = "noun", semanticGroup = "work_calling",
            quizConflicts = listOf(33912L, 33923L, 33925L),
            fillInBlankDistractors = listOf("leisure", "nostalgia", "serenity", "diplomacy", "hospitality", "etiquette", "philanthropy", "abstinence", "eloquence", "punctuality", "equanimity", "euphoria", "complacency", "astronomy", "prosperity")),

        WordEntity(id = 33920, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "actuary", transliteration = "[ˈækʧuˌɛri]", translation = "актуарий (оценщик рисков)",
            definition = "A specialist who works out how much risk an insurance company is taking.",
            definitionNative = "Математик, который считает для страховой компании вероятность аварий, пожаров и болезней.",
            example = "The insurance company's actuary calculated the risk of accidents among young drivers.",
            exampleNative = "Actuary страховой компании рассчитал риск аварий среди молодых водителей.",
            pos = "noun", semanticGroup = "work_assistant",
            fillInBlankDistractors = listOf("bellhop", "sommelier", "chambermaid", "stevedore", "seamstress", "locksmith", "coachman", "masseur", "lexicographer", "hotelier", "soprano", "sculptor", "upholsterer", "florist", "choirmaster")),

        // ── work_idioms_concepts (5) ──────────────────────────────────────

        WordEntity(id = 33921, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "vocation", transliteration = "[voʊˈkeɪʃən]", translation = "призвание",
            definition = "Work that you feel you were born to do.",
            definitionNative = "Дело, к которому лежит душа и ради которого человек, кажется, появился на свет.",
            example = "For her, nursing was not just a job but a true vocation.",
            exampleNative = "Уход за больными был для неё не просто работой, а настоящим vocation.",
            pos = "noun", semanticGroup = "work_calling",
            quizConflicts = listOf(33910L, 33923L, 33925L),
            fillInBlankDistractors = listOf("bottleneck", "ledger", "forgery", "quorum", "vacancy", "blueprint", "invoice", "turnover", "subsidiary", "letterhead", "placebo", "itinerary", "detour", "deficit", "hostage")),

        WordEntity(id = 33922, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "figurehead", transliteration = "[ˈfɪgjərˌhɛd]", translation = "номинальный глава (без реальной власти)",
            definition = "A person who holds the top title but has no real power.",
            definitionNative = "Начальник лишь на бумаге: кресло у него есть, а решают всё другие.",
            example = "The chairman was only a figurehead; his deputies made all the real decisions.",
            exampleNative = "Председатель был лишь figurehead: все настоящие решения принимали его заместители.",
            pos = "noun", semanticGroup = "work_status",
            quizConflicts = listOf(33910L, 33913L, 33917L),
            fillInBlankDistractors = listOf("virtuoso", "connoisseur", "soprano", "castaway", "stowaway", "coroner", "locksmith", "sommelier", "lumberjack", "neurologist", "stepfather", "pedestrian", "burglar", "masseur", "gladiator")),

        WordEntity(id = 33923, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "livelihood", transliteration = "[ˈlaɪvliˌhʊd]", translation = "средства к существованию",
            definition = "The work or income that pays for your food and home.",
            definitionNative = "То, что кормит семью: поле, лодка, лавка или обычная зарплата.",
            example = "When the fish disappeared, the whole village lost its livelihood.",
            exampleNative = "Когда рыба исчезла, вся деревня осталась без livelihood.",
            pos = "noun", semanticGroup = "work_calling",
            quizConflicts = listOf(33904L, 33918L, 33919L, 33921L),
            fillInBlankDistractors = listOf("alibi", "dissertation", "diploma", "postscript", "synopsis", "bibliography", "hypothesis", "monologue", "verdict", "invoice", "sequel", "autopsy", "curfew", "forgery", "blueprint")),

        WordEntity(id = 33924, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "boondoggle", transliteration = "[ˈbunˌdɑgəl]", translation = "бессмысленный проект (трата казённых денег)",
            definition = "An expensive public plan that wastes money and helps no one.",
            definitionNative = "Дорогая затея, от которой никому нет пользы, — зато бюджет освоен.",
            example = "The empty airport was a boondoggle: it cost millions, and nobody ever used it.",
            exampleNative = "Пустой аэропорт был boondoggle: он обошёлся в миллионы, но им так никто и не воспользовался.",
            pos = "noun", semanticGroup = "work_system",
            quizConflicts = listOf(33910L),
            fillInBlankDistractors = listOf("panacea", "eulogy", "crusade", "quorum", "soliloquy", "pilgrimage", "coup", "moratorium", "meritocracy", "limerick", "regency", "vendetta", "dynasty", "lullaby", "truce")),

        WordEntity(id = 33925, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "craftsmanship", transliteration = "[ˈkræftsmənˌʃɪp]", translation = "мастерство (ремесленника)",
            definition = "The great skill with which something is made by hand.",
            definitionNative = "Умение делать вещи руками — красиво, точно и на совесть.",
            example = "You can see the craftsmanship in every hand-carved detail of this old chair.",
            exampleNative = "В каждой вырезанной вручную детали этого старого стула видно craftsmanship.",
            pos = "noun", semanticGroup = "work_craft",
            quizConflicts = listOf(33919L, 33921L),
            fillInBlankDistractors = listOf("extradition", "turnover", "solvency", "hostility", "inflation", "bankruptcy", "punctuality", "camaraderie", "insomnia", "jurisdiction", "nepotism", "metabolism", "unemployment", "absolution", "eligibility")),
    )
}
