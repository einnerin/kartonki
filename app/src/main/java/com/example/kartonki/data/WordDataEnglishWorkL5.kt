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
            description = "Высокая лексика трудовых отношений: организационная теория, корпоративная архаика, идиоматика",
            languagePair = "en-ru",
            topic = "Работа и карьера", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── work_org_theory (5) ───────────────────────────────────────────

        WordEntity(id = 33901, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "meritocracy", transliteration = "[ˌmɛrɪˈtɑkrəsi]", translation = "меритократия (власть достойных)",
            definition = "A system where people rise through talent and hard work, not birth or wealth.",
            definitionNative = "Строй, где самые способные добиваются успеха благодаря таланту, а не рождению или богатству.",
            example = "In a true meritocracy, the best worker gets promoted, not the boss's nephew.",
            exampleNative = "В настоящей meritocracy повышают лучшего работника, а не племянника начальника.",
            pos = "noun", semanticGroup = "work_org_theory",
            fillInBlankExclusions = listOf(33902L, 33903L, 33904L, 33905L),
            fillInBlankDistractors = listOf("monarchy", "dictatorship", "bureaucracy", "autocracy", "aristocracy", "oligarchy", "plutocracy", "theocracy", "monopoly", "cartel", "kingdom", "colony", "empire", "tyranny", "franchise", "sweatshop", "conglomerate"),
            quizConflicts = listOf(33904L, 33905L)),

        WordEntity(id = 33902, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cronyism", transliteration = "[ˈkroʊniɪzəm]", translation = "кумовство (продвижение друзей)",
            definition = "The practice of giving good jobs to friends rather than to qualified candidates.",
            definitionNative = "Практика раздавать хорошие должности приятелям, а не подходящим кандидатам.",
            example = "It was pure cronyism: the new director gave every top job to his old school friends.",
            exampleNative = "Это был чистый cronyism: новый директор раздал все высокие посты своим школьным друзьям.",
            pos = "noun", semanticGroup = "work_org_theory",
            fillInBlankExclusions = listOf(33901L, 33903L, 33904L, 33905L),
            fillInBlankDistractors = listOf("bureaucracy", "absenteeism", "groupthink", "negligence", "espionage", "plagiarism", "blackmail", "bankruptcy", "speculation", "perfectionism", "vandalism", "pessimism", "inflation", "philanthropy", "piracy", "shoplifting", "patriotism"),
            quizConflicts = listOf(33904L, 33917L)),

        WordEntity(id = 33903, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sinecure", transliteration = "[ˈsaɪnɪˌkjʊr]", translation = "синекура (оплачиваемая должность без обязанностей)",
            definition = "A well-paid position that demands little real work from its holder.",
            definitionNative = "Тёплое местечко: деньги приличные, а делать почти ничего не нужно.",
            example = "His post was a sinecure: he drew a full salary and hardly ever came to work.",
            exampleNative = "Его пост был sinecure: он получал полный оклад и почти никогда не приходил на работу.",
            pos = "noun", semanticGroup = "work_org_theory",
            fillInBlankExclusions = listOf(33901L, 33902L, 33904L, 33905L),
            fillInBlankDistractors = listOf("challenge", "demotion", "vocation", "calling", "partnership", "vacancy", "responsibility", "burden", "struggle", "sacrifice", "bottleneck", "milestone", "monopoly", "gamble", "breakthrough", "franchise", "startup"),
            quizConflicts = listOf(33916L, 33925L, 33918L)),

        WordEntity(id = 33904, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "oligarchy", transliteration = "[ˈɑləˌɡɑrki]", translation = "олигархия (власть узкой верхушки)",
            definition = "Rule by a small inner circle of powerful people or families.",
            definitionNative = "Строй, при котором всем распоряжаются несколько влиятельных семей или людей.",
            example = "In the story, a small oligarchy of five noble families rules the whole island.",
            exampleNative = "В этой истории небольшая oligarchy из пяти знатных семей правит всем островом.",
            pos = "noun", semanticGroup = "work_org_theory",
            fillInBlankExclusions = listOf(33901L, 33902L, 33903L, 33905L),
            quizConflicts = listOf(33905L, 33901L, 33902L),
            fillInBlankDistractors = listOf("democracy", "monarchy", "theocracy", "bureaucracy", "autocracy", "meritocracy", "referendum", "constitution", "province", "election", "treaty", "rebellion", "embassy", "revolution", "tournament", "ceremony")),

        WordEntity(id = 33905, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "plutocracy", transliteration = "[pluˈtɑkrəsi]", translation = "плутократия (власть богачей)",
            definition = "A system in which the wealthiest people hold all the real power.",
            definitionNative = "Строй, при котором всё решают деньги: правят самые состоятельные.",
            example = "In the fairy-tale city only millionaires may rule, so it is a true plutocracy.",
            exampleNative = "В сказочном городе править могут только миллионеры, так что это настоящая plutocracy.",
            pos = "noun", semanticGroup = "work_org_theory",
            fillInBlankExclusions = listOf(33901L, 33902L, 33903L, 33904L),
            quizConflicts = listOf(33904L, 33901L),
            fillInBlankDistractors = listOf("democracy", "monarchy", "theocracy", "meritocracy", "autocracy", "technocracy", "dictatorship", "bureaucracy", "matriarchy", "colony", "federation", "commune", "monastery", "province", "charity")),

        // ── work_archaic_roles (5) ────────────────────────────────────────

        WordEntity(id = 33906, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "apprentice", transliteration = "[əˈprɛntɪs]", translation = "ученик ремесленника",
            definition = "A young learner bound to a master to study a trade for several years.",
            definitionNative = "Юноша, который годами работает у мастера и перенимает его дело.",
            example = "The baker took on a young apprentice to teach him the trade from scratch.",
            exampleNative = "Пекарь взял молодого apprentice, чтобы с нуля обучить его ремеслу.",
            pos = "noun", semanticGroup = "work_archaic_roles",
            fillInBlankExclusions = listOf(33907L, 33908L, 33909L, 33910L),
            quizConflicts = listOf(33921L, 33907L, 33908L, 33909L, 33910L),
            fillInBlankDistractors = listOf("customer", "employer", "supplier", "creditor", "accountant", "investor", "shareholder", "inspector", "landlord", "pensioner", "buyer", "lawyer", "dentist", "auditor", "magistrate", "judge")),

        WordEntity(id = 33907, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "journeyman", transliteration = "[ˈʤərniˌmæn]", translation = "подмастерье (наёмный мастер после ученичества)",
            definition = "A trained craftsman who works for daily wages but has not yet become a master.",
            definitionNative = "Ремесленник, который своё дело уже освоил, но пока трудится на хозяина за подённую плату.",
            example = "No longer an apprentice but not yet a master, the journeyman worked for daily wages.",
            exampleNative = "Уже не ученик, но ещё не мастер, journeyman работал за подённую плату.",
            pos = "noun", semanticGroup = "work_archaic_roles",
            fillInBlankExclusions = listOf(33906L, 33908L, 33909L, 33910L),
            fillInBlankDistractors = listOf("merchant", "shopkeeper", "banker", "moneylender", "innkeeper", "tycoon", "magnate", "landlord", "knight", "nobleman", "squire", "monk", "priest", "abbot", "beggar", "pilgrim", "shepherd", "heir"),
            quizConflicts = listOf(33906L, 33909L)),

        WordEntity(id = 33908, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "indenture", transliteration = "[ɪnˈdɛnʧər]", translation = "договор ученика с мастером (на годы работы)",
            definition = "An old binding contract that tied a learner to a master for fixed years of service.",
            definitionNative = "Старинная бумага: подросток обязан служить хозяину, а тот — передать ему своё ремесло.",
            example = "Under his indenture, the boy had to serve the blacksmith for seven years.",
            exampleNative = "По своему indenture мальчик должен был служить кузнецу семь лет.",
            pos = "noun", semanticGroup = "work_archaic_roles",
            fillInBlankExclusions = listOf(33906L, 33907L, 33909L, 33910L),
            fillInBlankDistractors = listOf("salary", "pension", "licence", "diploma", "certificate", "bonus", "patent", "invoice", "receipt", "warranty", "mortgage", "insurance", "passport", "visa", "prescription", "subscription", "overdraft"),
            quizConflicts = listOf(33906L)),

        WordEntity(id = 33909, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "guildsman", transliteration = "[ˈɡɪldzmən]", translation = "член ремесленной гильдии",
            definition = "A sworn member of a medieval craft brotherhood that ruled prices and standards.",
            definitionNative = "Средневековый мастер, вступивший в цеховое братство со своими ценами и правилами.",
            example = "As a loyal guildsman, the weaver charged only the prices his craft brotherhood had agreed.",
            exampleNative = "Как верный guildsman, ткач брал только те цены, о которых договорилось его цеховое братство.",
            pos = "noun", semanticGroup = "work_archaic_roles",
            fillInBlankExclusions = listOf(33906L, 33907L, 33908L, 33910L),
            fillInBlankDistractors = listOf("courtier", "nobleman", "soldier", "knight", "peasant", "landlord", "smuggler", "beggar", "monk", "shepherd", "pilgrim", "hermit", "gambler", "sailor", "bishop", "outlaw", "pirate", "minstrel", "widower"),
            quizConflicts = listOf(33906L, 33907L)),

        WordEntity(id = 33910, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "factotum", transliteration = "[fækˈtoʊtəm]", translation = "доверенный слуга на все руки",
            definition = "A trusted servant who handles every kind of small task for a powerful man.",
            definitionNative = "Незаменимый помощник важного господина: и письма отвезёт, и замок починит, и ужин закажет.",
            example = "The count's loyal factotum did every odd job, from driving the car to mending clothes.",
            exampleNative = "Верный factotum графа брался за любую работу: от вождения машины до починки одежды.",
            pos = "noun", semanticGroup = "work_archaic_roles",
            fillInBlankExclusions = listOf(33906L, 33907L, 33908L, 33909L),
            quizConflicts = listOf(33921L, 33906L),
            fillInBlankDistractors = listOf("banker", "lawyer", "accountant", "physician", "ambassador", "biographer", "creditor", "jeweller", "astrologer", "patron", "dentist", "heir", "opponent", "composer", "sculptor")),

        // ── work_corporate_speak (5) ──────────────────────────────────────

        WordEntity(id = 33911, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "synergy", transliteration = "[ˈsɪnərʤi]", translation = "синергия (сложение усилий)",
            definition = "The extra effect achieved when two teams work jointly and gain more than apart.",
            definitionNative = "Выгода от того, что две команды вместе добиваются большего, чем по отдельности.",
            example = "The two teams have great synergy: together they achieve far more than they would apart.",
            exampleNative = "У этих двух команд отличная synergy: вместе они добиваются куда большего, чем порознь.",
            pos = "noun", semanticGroup = "work_corporate_speak",
            fillInBlankExclusions = listOf(33912L, 33913L, 33914L, 33915L),
            fillInBlankDistractors = listOf("rivalry", "bureaucracy", "autonomy", "punctuality", "responsibility", "hostility", "jealousy", "anxiety", "patience", "wealth", "eloquence", "modesty", "curiosity", "nostalgia", "indifference", "secrecy")),

        WordEntity(id = 33912, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "monetize", transliteration = "[ˈmɑnəˌtaɪz]", translation = "монетизировать (превращать в источник дохода)",
            definition = "To find a way to earn steady money from something that did not pay before.",
            definitionNative = "Найти способ зарабатывать на том, что раньше не приносило денег.",
            example = "The blogger wants to monetize her channel by selling adverts before each video.",
            exampleNative = "Блогер хочет monetize свой канал, продавая рекламу перед каждым видео.",
            pos = "verb", semanticGroup = "work_corporate_speak",
            fillInBlankExclusions = listOf(33911L, 33913L, 33914L, 33915L),
            fillInBlankDistractors = listOf("audit", "abandon", "delete", "rename", "close", "translate", "encrypt", "censor", "hack", "forget", "ban", "boycott", "criticise", "neglect", "conceal", "shorten", "postpone", "donate"),
            quizConflicts = listOf(33913L)),

        WordEntity(id = 33913, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "scalable", transliteration = "[ˈskeɪləbəl]", translation = "масштабируемый (готовый к росту)",
            definition = "Able to grow many times in size without losing speed or quality of work.",
            definitionNative = "Такой, который легко увеличить во много раз, не теряя скорости и качества.",
            example = "Our software is scalable: it runs equally smoothly with ten users or ten million.",
            exampleNative = "Наша программа scalable: она одинаково гладко работает и с десятью пользователями, и с десятью миллионами.",
            pos = "adjective", semanticGroup = "work_corporate_speak",
            fillInBlankExclusions = listOf(33911L, 33912L, 33914L, 33915L),
            fillInBlankDistractors = listOf("outdated", "redundant", "negotiable", "confidential", "experimental", "overpriced", "defective", "fragile", "expensive", "temporary", "unfinished", "illegal", "seasonal", "handmade", "optional", "disposable", "primitive", "bilingual"),
            quizConflicts = listOf(33912L)),

        WordEntity(id = 33914, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "kaizen", transliteration = "[ˈkaɪzən]", translation = "кайдзэн (постоянное улучшение мелкими шагами)",
            definition = "A Japanese workplace philosophy of constant small improvements made by everyone.",
            definitionNative = "Японский подход к работе: все сотрудники день за днём понемногу совершенствуют своё дело.",
            example = "Following the Japanese idea of kaizen, the workers improve one small thing every day.",
            exampleNative = "Следуя японской идее kaizen, рабочие каждый день улучшают какую-нибудь одну мелочь.",
            pos = "noun", semanticGroup = "work_corporate_speak",
            fillInBlankExclusions = listOf(33911L, 33912L, 33913L, 33915L),
            fillInBlankDistractors = listOf("karate", "judo", "ikebana", "origami", "haiku", "bonsai", "outsourcing", "overtime", "bankruptcy", "kabuki", "manga", "karaoke", "sumo", "aikido", "anime", "sushi")),

        WordEntity(id = 33915, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "groupthink", transliteration = "[ˈɡrupˌθɪŋk]", translation = "групповое мышление (подавление инакомыслия)",
            definition = "A team mistake where members agree too easily and stop questioning bad ideas.",
            definitionNative = "Ситуация, когда в команде все слишком легко соглашаются друг с другом и перестают спорить.",
            example = "Everyone agreed just to avoid an argument, and this groupthink led to a terrible decision.",
            exampleNative = "Все согласились, лишь бы не спорить, и это groupthink привело к ужасному решению.",
            pos = "noun", semanticGroup = "work_corporate_speak",
            fillInBlankExclusions = listOf(33911L, 33912L, 33913L, 33914L),
            fillInBlankDistractors = listOf("absenteeism", "bureaucracy", "nepotism", "meritocracy", "punctuality", "creativity", "overtime", "perfectionism", "inflation", "honesty", "curiosity", "insomnia", "nostalgia", "vandalism", "homesickness", "boredom", "shoplifting", "generosity")),

        // ── work_career_concepts (5) ──────────────────────────────────────

        WordEntity(id = 33916, setId = 339, languagePair = "en-ru", rarity = "EPIC",
            original = "tenure", transliteration = "[ˈtɛnjər]", translation = "бессрочная штатная должность (особ. преподавателя)",
            definition = "A guaranteed permanent post that protects a senior worker from sudden firing.",
            definitionNative = "Положение учёного или педагога, при котором его нельзя внезапно уволить до самой пенсии.",
            example = "Now that she has tenure, the professor cannot be dismissed without a very serious reason.",
            exampleNative = "Теперь, когда у профессора есть tenure, её нельзя уволить без очень серьёзной причины.",
            pos = "noun", semanticGroup = "work_career_concepts",
            fillInBlankExclusions = listOf(33917L, 33918L, 33919L, 33920L),
            quizConflicts = listOf(33903L),
            fillInBlankDistractors = listOf("overtime", "competition", "ambition", "charisma", "paperwork", "homework", "insomnia", "debt", "luggage", "jet lag", "curiosity", "sunburn", "clutter", "jewellery", "furniture", "stationery")),

        WordEntity(id = 33917, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "patronage", transliteration = "[ˈpætrənɪʤ]", translation = "покровительство (поддержка влиятельной персоны)",
            definition = "Powerful support that opens doors to jobs, contracts or favourable posts.",
            definitionNative = "Помощь богатого или знатного человека, которая открывает двери к должностям и заказам.",
            example = "Under the duke's patronage, the poor painter could work without worrying about money.",
            exampleNative = "Под patronage герцога бедный художник мог работать, не беспокоясь о деньгах.",
            pos = "noun", semanticGroup = "work_career_concepts",
            fillInBlankExclusions = listOf(33916L, 33918L, 33919L, 33920L),
            fillInBlankDistractors = listOf("oppression", "dictatorship", "tyranny", "disapproval", "punishment", "surveillance", "suspicion", "interrogation", "hostility", "taxation", "blockade", "curse", "carriage", "balcony", "portrait", "signature"),
            quizConflicts = listOf(33918L, 33902L)),

        WordEntity(id = 33918, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "perquisite", transliteration = "[ˈpɜrkwɪzɪt]", translation = "привилегия должности (особая льгота)",
            definition = "An extra benefit that comes with a high post — a car, club access, fine lunches.",
            definitionNative = "Приятное дополнение к зарплате начальника: машина, клуб, обеды за счёт фирмы.",
            example = "Free use of the company yacht is a perquisite reserved for the top directors.",
            exampleNative = "Бесплатное пользование яхтой компании — это perquisite, доступная только высшим директорам.",
            pos = "noun", semanticGroup = "work_career_concepts",
            fillInBlankExclusions = listOf(33916L, 33917L, 33919L, 33920L),
            fillInBlankDistractors = listOf("penalty", "punishment", "demotion", "burden", "nuisance", "sacrifice", "hardship", "qualification", "vacancy", "deadline", "warranty", "fine", "tax", "handicap", "loan", "tariff", "mortgage"),
            quizConflicts = listOf(33920L, 33925L, 33903L, 33917L, 33919L)),

        WordEntity(id = 33919, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "stipend", transliteration = "[ˈstaɪpɛnd]", translation = "регулярная выплата (стипендия, скромное жалованье)",
            definition = "A modest fixed sum paid out at set times to a student, fellow or junior cleric.",
            definitionNative = "Небольшая сумма, которую каждый месяц получает на жизнь студент, стажёр или священник.",
            example = "The university pays each young researcher a modest monthly stipend to live on.",
            exampleNative = "Университет платит каждому молодому исследователю скромную ежемесячную stipend на жизнь.",
            pos = "noun", semanticGroup = "work_career_concepts",
            fillInBlankExclusions = listOf(33916L, 33917L, 33918L, 33920L),
            quizConflicts = listOf(33920L, 33925L, 33918L),
            fillInBlankDistractors = listOf("fine", "tax", "invoice", "debt", "penalty", "bill", "tariff", "mortgage", "ransom", "visit", "toll", "compliment", "fare", "discount", "subscription", "overdraft")),

        WordEntity(id = 33920, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "honorarium", transliteration = "[ˌɑnəˈrɛriəm]", translation = "символический гонорар (за разовое выступление)",
            definition = "A modest token payment given for a single talk, paper or short consultation.",
            definitionNative = "Скромная сумма в знак благодарности за лекцию, статью или консультацию.",
            example = "The guest speaker received a small honorarium as a thank-you for her single lecture.",
            exampleNative = "Приглашённый лектор получила небольшой honorarium в благодарность за свою единственную лекцию.",
            pos = "noun", semanticGroup = "work_career_concepts",
            fillInBlankExclusions = listOf(33916L, 33917L, 33918L, 33919L),
            quizConflicts = listOf(33925L, 33918L, 33919L),
            fillInBlankDistractors = listOf("fine", "penalty", "invoice", "pension", "dividend", "loan", "tax", "debt", "mortgage", "overdraft", "ransom", "complaint", "warning", "vacancy", "reprimand", "lawsuit")),

        // ── work_idioms_concepts (5) ──────────────────────────────────────

        WordEntity(id = 33921, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "amanuensis", transliteration = "[əˌmænjuˈɛnsɪs]", translation = "личный секретарь-переписчик",
            definition = "A devoted assistant who writes down the words of a great scholar or author.",
            definitionNative = "Преданный помощник, который заносит на бумагу всё, что диктует учёный или автор.",
            example = "The blind poet hired her as his amanuensis to write down every line he dictated.",
            exampleNative = "Слепой поэт нанял её своим amanuensis, чтобы она записывала каждую продиктованную строку.",
            pos = "noun", semanticGroup = "work_idioms_concepts",
            fillInBlankExclusions = listOf(33922L, 33923L, 33924L, 33925L),
            quizConflicts = listOf(33906L, 33910L),
            fillInBlankDistractors = listOf("gardener", "tailor", "butcher", "dentist", "bodyguard", "cook", "chauffeur", "lawyer", "accountant", "hairdresser", "plumber", "carpenter", "jeweller", "gamekeeper", "architect", "babysitter")),

        WordEntity(id = 33922, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "magnate", transliteration = "[ˈmæɡˌneɪt]", translation = "магнат (влиятельный делец крупного капитала)",
            definition = "A rich and powerful man who controls a whole branch of trade or industry.",
            definitionNative = "Богач, в чьих руках целая отрасль торговли или промышленности.",
            example = "The oil magnate owns refineries, pipelines and a fleet of tankers on three continents.",
            exampleNative = "Нефтяной magnate владеет заводами, трубопроводами и флотом танкеров на трёх континентах.",
            pos = "noun", semanticGroup = "work_idioms_concepts",
            fillInBlankExclusions = listOf(33921L, 33923L, 33924L, 33925L),
            fillInBlankDistractors = listOf("engineer", "worker", "driller", "inspector", "analyst", "geologist", "consultant", "mechanic", "lobbyist", "painter", "shortage", "crisis", "price", "spill", "leak", "lamp", "filter"),
            quizConflicts = listOf(33923L, 33924L)),

        WordEntity(id = 33923, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tycoon", transliteration = "[taɪˈkun]", translation = "воротила / промышленный король",
            definition = "An enormously rich businessman who built up a private empire by force of will.",
            definitionNative = "Невероятно богатый делец, построивший частную империю силой характера.",
            example = "The property tycoon started with one small flat and now owns half the city's skyscrapers.",
            exampleNative = "Этот tycoon рынка недвижимости начинал с одной маленькой квартиры, а теперь владеет половиной небоскрёбов города.",
            pos = "noun", semanticGroup = "work_idioms_concepts",
            fillInBlankExclusions = listOf(33921L, 33922L, 33924L, 33925L),
            quizConflicts = listOf(33922L),
            fillInBlankDistractors = listOf("inspector", "insurer", "clerk", "tenant", "caretaker", "journalist", "guard", "cleaner", "burglar", "market", "boom", "crisis", "tax", "dispute", "deed")),

        WordEntity(id = 33924, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "doyen", transliteration = "[ˈdɔɪən]", translation = "старейшина профессии (признанный авторитет)",
            definition = "The oldest and most respected member of a learned trade or scholarly field.",
            definitionNative = "Самый опытный и почитаемый человек в своём деле, к чьему мнению прислушиваются коллеги.",
            example = "At eighty, he is still respected by younger critics as the doyen of British theatre.",
            exampleNative = "Ему восемьдесят, а молодые критики по-прежнему уважают его как doyen британского театра.",
            pos = "noun", semanticGroup = "work_idioms_concepts",
            fillInBlankExclusions = listOf(33921L, 33922L, 33923L, 33925L),
            fillInBlankDistractors = listOf("newcomer", "apprentice", "beginner", "trainee", "intern", "rookie", "amateur", "receptionist", "cashier", "cleaner", "caretaker", "landlord", "tenant", "enemy", "villain", "orphan", "audience", "opponent"),
            quizConflicts = listOf(33922L)),

        WordEntity(id = 33925, setId = 339, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "emolument", transliteration = "[ɪˈmɑljəmənt]", translation = "вознаграждение по должности (формальное)",
            definition = "A formal word for any pay or benefit that comes with holding an office.",
            definitionNative = "Официальное слово для любых денег и выгод, которые человек получает за свою службу.",
            example = "The old charter lists each emolument of the post: a salary, a house and firewood.",
            exampleNative = "В старой грамоте перечислен каждый emolument этого поста: оклад, дом и дрова.",
            pos = "noun", semanticGroup = "work_idioms_concepts",
            fillInBlankExclusions = listOf(33921L, 33922L, 33923L, 33924L),
            fillInBlankDistractors = listOf("duty", "obligation", "applicant", "holder", "vacancy", "predecessor", "drawback", "disadvantage", "danger", "burden", "risk", "hardship", "rival", "inspection", "deadline", "opponent", "punishment", "sacrifice"),
            quizConflicts = listOf(33920L, 33919L, 33918L, 33903L)),
    )
}
