package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Образование (level 5, носитель языка).
 *
 * Set 326: «Образование: носитель языка» — высокая академическая лексика
 * (педагогика, образовательная теория, академические звания и архаика).
 *
 * Распределение редкости: 22 LEGENDARY + 3 EPIC — два смежных уровня шкалы.
 *
 * Дополняет существующие сеты темы «Образование»:
 *   - Set 279 (WordDataEnglishBatch12.kt) — L1 COMMON/UNCOMMON (школьные предметы и канцелярия).
 *   - Set 27  (WordDataEnglish.kt)         — L2 UNCOMMON (университетская жизнь).
 *   - Set 44  (WordDataEnglish.kt)         — L3 RARE (учебные действия и навыки).
 *   - Set 59  (WordDataEnglish.kt)         — L4 EPIC (академический дискурс).
 *
 * Слова setId=326 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   education_pedagogy   — pedagogy, andragogy, propaedeutic, mnemonic, catechism
 *   education_titles     — emeritus, valedictorian, salutatorian, baccalaureate, matriculation
 *   education_practices  — disquisition, encyclical, cathedra, tutelage, exegesis
 *   education_theory     — Socratic, scholastic, hermeneutic, sophist, sapience
 *   education_archaic    — preceptor, autodidact, polymath, savant, prodigy
 *
 * Word IDs: 32601..32625 (setId × 100 + position).
 */
object WordDataEnglishEducationL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 326, name = "Образование",
            description = "Учёность и наставничество: педагогика, эрудиты и самоучки, почётные звания, толкование текстов",
            languagePair = "en-ru",
            orderIndex = 300,
            topic = "Образование", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── education_pedagogy (5) ────────────────────────────────────────

        WordEntity(id = 32601, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "pedagogy", transliteration = "[ˈpɛdəˌgoʊʤi]", translation = "педагогика",
            definition = "The theory and practice of helping others learn: how to plan and give lessons.",
            definitionNative = "Всё о том, как преподавать: методы, теория и приёмы работы с классом.",
            example = "As an expert in pedagogy, she advises schools on better ways to teach.",
            exampleNative = "Она эксперт по pedagogy и советует школам, как лучше преподавать.",
            pos = "noun", semanticGroup = "edu_teaching",
            quizConflicts = listOf(32611L, 32622L),
            fillInBlankDistractors = listOf("horticulture", "meteorology", "oceanography", "cryptography", "microbiology", "gastronomy", "cinematography", "cartography", "masonry", "upholstery", "glaciology", "jurisprudence", "epigraphy", "forestry", "botany")),

        WordEntity(id = 32602, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "luminary", transliteration = "[ˈluməˌnɛri]", translation = "светило (науки), корифей",
            definition = "A famous person whose work inspires everyone else in the same field.",
            definitionNative = "Знаменитость в своём деле: на такого человека коллеги смотрят снизу вверх.",
            example = "Young physicists lined up to see the luminary whose discoveries inspired them.",
            exampleNative = "Молодые физики выстроились в очередь, чтобы увидеть luminary, чьи открытия их вдохновили.",
            pos = "noun", semanticGroup = "edu_great_minds",
            quizConflicts = listOf(32616L, 32618L, 32619L, 32620L, 32621L),
            fillInBlankDistractors = listOf("panhandler", "stowaway", "cheapskate", "squatter", "bellhop", "chambermaid", "vagrant", "prizefighter", "spendthrift", "sycophant", "gadabout", "footman", "hawker", "freeloader", "pickpocket")),

        WordEntity(id = 32603, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "mnemonic", transliteration = "[nɪˈmɑnɪk]", translation = "мнемонический приём",
            definition = "A short rhyme, phrase or other trick that helps your memory hold on to facts.",
            definitionNative = "Рифма, фраза или другая хитрость, которая помогает памяти удержать факты.",
            example = "The rhyme is a handy mnemonic for remembering how many days each month has.",
            exampleNative = "Этот стишок — удобный mnemonic, чтобы запомнить, сколько дней в каждом месяце.",
            pos = "noun", semanticGroup = "edu_teaching",
            quizConflicts = listOf(32623L),
            fillInBlankDistractors = listOf("syllabus", "thesis", "bibliography", "stipend", "epitaph", "elegy", "lament", "alibi", "sonata", "hypothesis", "manifesto", "obituary", "prologue", "ultimatum", "verdict")),

        WordEntity(id = 32604, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "catechism", transliteration = "[ˈkætəˌkɪzəm]", translation = "катехизис",
            definition = "A book of Christian teaching set out as questions with answers to learn by heart.",
            definitionNative = "Книга об основах христианской веры, построенная как диалог; её запоминают наизусть.",
            example = "In the catechism, each question about faith has a short answer to memorize.",
            exampleNative = "В catechism на каждый вопрос о вере есть короткий ответ, который нужно выучить наизусть.",
            pos = "noun", semanticGroup = "edu_texts",
            quizConflicts = listOf(32612L, 32624L),
            fillInBlankDistractors = listOf("cloister", "sarcophagus", "limerick", "tapestry", "apse", "nave", "minaret", "colonnade", "transept", "necropolis", "vestment", "balustrade", "crypt", "belfry", "mausoleum")),

        WordEntity(id = 32605, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "emeritus", transliteration = "[ɪˈmɛrətəs]", translation = "почётный (в отставке, о профессоре)",
            definition = "Retired from a university post but still keeping the title as an honor.",
            definitionNative = "Ушедший из университета на покой, но сохранивший звание в знак уважения.",
            example = "The emeritus professor retired years ago but still keeps an office on campus.",
            exampleNative = "Этот emeritus профессор давно на пенсии, но всё ещё сохраняет кабинет в университете.",
            pos = "adjective", semanticGroup = "edu_university",
            quizConflicts = listOf(32614L, 32625L),
            fillInBlankDistractors = listOf("nascent", "embryonic", "callow", "incipient", "probationary", "incumbent", "perishable", "prefabricated", "deciduous", "fungible", "indelible", "underage", "fledgling", "budding", "adolescent")),

        // ── education_titles (5) ──────────────────────────────────────────

        WordEntity(id = 32606, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "valedictorian", transliteration = "[ˌvælədɪkˈtɔriən]", translation = "лучший выпускник (с прощальной речью)",
            definition = "The student with the best grades, who gives the farewell speech at graduation.",
            definitionNative = "Отличник номер один: на церемонии от имени всех говорит школе «до свидания».",
            example = "The valedictorian, the student with the highest grades, gave the farewell speech.",
            exampleNative = "Прощальную речь произнёс valedictorian — ученик с самыми высокими оценками.",
            pos = "noun", semanticGroup = "edu_university",
            quizConflicts = listOf(32607L, 32619L, 32620L, 32621L),
            fillInBlankDistractors = listOf("auctioneer", "locksmith", "chauffeur", "undertaker", "sommelier", "coroner", "midwife", "bellhop", "magistrate", "upholsterer", "stevedore", "coachman", "actuary", "chaperone", "superintendent")),

        WordEntity(id = 32607, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "salutatorian", transliteration = "[səˌlutəˈtɔriən]", translation = "второй по оценкам выпускник (с приветственной речью)",
            definition = "The student with the second-best grades, who opens graduation with a welcome speech.",
            definitionNative = "Отличник номер два: открывает торжество словами «добро пожаловать».",
            example = "The salutatorian, second only to one classmate in grades, gave the welcome speech.",
            exampleNative = "Приветственную речь произнёс salutatorian, уступивший по баллам лишь одному однокласснику.",
            pos = "noun", semanticGroup = "edu_university",
            quizConflicts = listOf(32606L, 32619L, 32620L, 32621L),
            fillInBlankDistractors = listOf("apothecary", "chambermaid", "comptroller", "alderman", "footman", "seamstress", "valet", "hotelier", "radiologist", "panhandler", "linesman", "conquistador", "janitor", "custodian", "paramedic")),

        WordEntity(id = 32608, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "baccalaureate", transliteration = "[ˌbækəˈlɔriət]", translation = "степень бакалавра",
            definition = "The first degree a student earns at a university, usually after four years of study.",
            definitionNative = "Первое звание, которое присуждает университет, обычно после четырёх лет учёбы.",
            example = "She earned a baccalaureate in history after four years at the university.",
            exampleNative = "Она получила baccalaureate по истории после четырёх лет в университете.",
            pos = "noun", semanticGroup = "edu_university",
            fillInBlankDistractors = listOf("syllabus", "semester", "curriculum", "faculty", "dormitory", "lectern", "mortarboard", "corridor", "monologue", "chancellor", "questionnaire", "postscript", "semicolon", "vestibule", "campus")),

        WordEntity(id = 32609, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "matriculation", transliteration = "[məˌtrɪkjəˈleɪʃən]", translation = "зачисление в вуз",
            definition = "The formal act of becoming a university student and being put on its official list.",
            definitionNative = "Торжественный приём новичков в студенты: их имена вносят в списки университета.",
            example = "Only after matriculation is a newcomer officially a student of the university.",
            exampleNative = "Только после matriculation новичок официально считается студентом университета.",
            pos = "noun", semanticGroup = "edu_university",
            fillInBlankDistractors = listOf("eviction", "embezzlement", "bereavement", "insolvency", "abdication", "annexation", "extradition", "infatuation", "devaluation", "incineration", "pollination", "disbarment", "deportation", "expulsion", "cremation")),

        WordEntity(id = 32610, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "disquisition", transliteration = "[ˌdɪskwəˈzɪʃən]", translation = "обстоятельное рассуждение, трактат",
            definition = "A long and very detailed speech or piece of writing on one topic.",
            definitionNative = "Долгий и подробный разбор одной темы — на бумаге или вслух.",
            example = "Instead of a short answer, we got a long disquisition on ancient coins.",
            exampleNative = "Вместо короткого ответа мы получили длинное disquisition о древних монетах.",
            pos = "noun", semanticGroup = "edu_texts",
            quizConflicts = listOf(32612L, 32622L, 32624L),
            fillInBlankDistractors = listOf("hiatus", "sabbatical", "pilgrimage", "armistice", "interregnum", "convalescence", "sojourn", "drawdown", "soiree", "regatta", "courtship", "banquet", "siege", "ceasefire", "intermission")),

        // ── education_practices (5) ───────────────────────────────────────

        WordEntity(id = 32611, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tutelage", transliteration = "[ˈtutəlɪʤ]", translation = "наставничество, опека",
            definition = "The careful guidance of a younger learner by a more experienced person.",
            definitionNative = "Когда опытный человек ведёт новичка за собой: учит, направляет, поправляет.",
            example = "Under her tutelage, the shy beginner became a confident pianist in three years.",
            exampleNative = "Под её tutelage робкий новичок за три года стал уверенным пианистом.",
            pos = "noun", semanticGroup = "edu_teaching",
            quizConflicts = listOf(32601L, 32617L),
            fillInBlankDistractors = listOf("contempt", "embezzlement", "avarice", "slander", "cynicism", "lassitude", "hubris", "ennui", "torpor", "misconduct", "usury", "treachery", "gluttony", "negligence", "cowardice")),

        WordEntity(id = 32612, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "exegesis", transliteration = "[ˌɛksəˈʤisɪs]", translation = "экзегеза (толкование текста)",
            definition = "A scholar's detailed explanation of a difficult written passage, often a sacred one.",
            definitionNative = "Подробный учёный разбор трудного отрывка, часто священного, — слово за словом.",
            example = "The scholar's exegesis of one short Bible verse filled forty pages.",
            exampleNative = "Сорок страниц заняла у учёного exegesis одного короткого стиха из Библии.",
            pos = "noun", semanticGroup = "edu_texts",
            quizConflicts = listOf(32604L, 32610L, 32615L, 32624L),
            fillInBlankDistractors = listOf("incineration", "eviction", "abduction", "embezzlement", "extradition", "abdication", "pollination", "foreclosure", "amortization", "expropriation", "germination", "dereliction", "burial", "theft", "inhalation")),

        WordEntity(id = 32613, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Socratic", transliteration = "[səˈkrætɪk]", translation = "сократический (о методе вопросов)",
            definition = "Based on patient questions that lead students to find the truth on their own.",
            definitionNative = "Такой, при котором ученика не поучают, а ведут к истине, заставляя думать самому.",
            example = "In the Socratic method, the teacher asks question after question and gives no answers.",
            exampleNative = "При Socratic методе учитель задаёт вопрос за вопросом и не даёт ответов.",
            pos = "adjective", semanticGroup = "edu_teaching",
            quizConflicts = listOf(32614L, 32615L),
            fillInBlankDistractors = listOf("Byzantine", "Gregorian", "Etruscan", "Phoenician", "Corinthian", "Doric", "Carolingian", "Akkadian", "Sumerian", "Hittite", "Minoan", "Palladian", "Babylonian", "Gothic", "Olympic")),

        WordEntity(id = 32614, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "scholastic", transliteration = "[skəˈlæstɪk]", translation = "схоластический (о средневековой философии)",
            definition = "Belonging to the medieval tradition that joined Christian faith with strict logic.",
            definitionNative = "Как у богословов, которые доказывали истины веры строгой логикой.",
            example = "Medieval theologians used the scholastic method to defend Christian faith with logic.",
            exampleNative = "Средневековые богословы применяли scholastic метод, защищая христианскую веру логикой.",
            pos = "adjective", semanticGroup = "edu_texts",
            quizConflicts = listOf(32605L, 32613L, 32615L, 32625L),
            fillInBlankDistractors = listOf("gastronomic", "nautical", "seismic", "geothermal", "anaerobic", "tectonic", "plyometric", "barometric", "ketogenic", "molecular", "catabolic", "culinary", "surgical", "cosmetic", "hydraulic")),

        WordEntity(id = 32615, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hermeneutic", transliteration = "[ˌhɜrməˈnutɪk]", translation = "герменевтический (о толковании)",
            definition = "Concerned with working out what an old text really means.",
            definitionNative = "Связанный с искусством понимать, что на самом деле значит старый текст.",
            example = "Ancient texts raise a hermeneutic problem: what did the author really mean?",
            exampleNative = "Древние тексты ставят hermeneutic проблему: что автор на самом деле имел в виду?",
            pos = "adjective", semanticGroup = "edu_texts",
            quizConflicts = listOf(32612L, 32613L, 32614L),
            fillInBlankDistractors = listOf("fiscal", "neural", "monetary", "glycemic", "sartorial", "mercantile", "gustatory", "pituitary", "gastronomic", "nautical", "digestive", "respiratory", "hormonal", "botanical", "dermatological")),

        // ── education_theory (5) ──────────────────────────────────────────

        WordEntity(id = 32616, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sophist", transliteration = "[ˈsɑfɪst]", translation = "софист (учитель красноречия Древней Греции)",
            definition = "An ancient Greek teacher of public speaking, paid to argue any side of a question.",
            definitionNative = "Мудрец античных Афин, за плату готовый доказать любую точку зрения.",
            example = "In ancient Athens, a well-paid sophist taught young men to win any argument.",
            exampleNative = "В древних Афинах sophist за хорошие деньги учил юношей побеждать в любом споре.",
            pos = "noun", semanticGroup = "edu_rhetoric",
            quizConflicts = listOf(32602L, 32617L, 32619L, 32620L, 32622L),
            fillInBlankDistractors = listOf("midwife", "seamstress", "peddler", "foundling", "vagrant", "vagabond", "stevedore", "hawker", "herbalist", "metallurgist", "scullion", "spinner", "shepherd", "potter", "blacksmith")),

        WordEntity(id = 32617, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "preceptor", transliteration = "[prɪˈsɛptər]", translation = "наставник, учитель",
            definition = "A teacher who personally trains one student or a small group.",
            definitionNative = "Преподаватель, который лично ведёт одного подопечного или маленькую группу.",
            example = "As the prince's preceptor, he gave the boy daily lessons in Latin and history.",
            exampleNative = "Будучи preceptor принца, он каждый день давал мальчику уроки латыни и истории.",
            pos = "noun", semanticGroup = "edu_teaching",
            quizConflicts = listOf(32611L, 32616L, 32619L, 32620L),
            fillInBlankDistractors = listOf("coachman", "footman", "valet", "postilion", "scullion", "chambermaid", "locksmith", "seamstress", "sommelier", "chauffeur", "upholsterer", "jester", "falconer", "executioner", "bodyguard")),

        WordEntity(id = 32618, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "autodidact", transliteration = "[ˌɔtoʊˈdaɪdækt]", translation = "самоучка",
            definition = "Someone who has learned a subject alone, with no school or teacher.",
            definitionNative = "Тот, кто овладел предметом в одиночку, без школы, вуза и преподавателей.",
            example = "She learned five languages without a single lesson, like a true autodidact.",
            exampleNative = "Она выучила пять языков без единого урока, как настоящая autodidact.",
            pos = "noun", semanticGroup = "edu_great_minds",
            quizConflicts = listOf(32602L, 32619L, 32620L, 32621L),
            fillInBlankDistractors = listOf("pyromaniac", "spendthrift", "teetotaler", "gourmand", "sycophant", "libertine", "demagogue", "stowaway", "southpaw", "castaway", "potentate", "seamstress", "hypochondriac", "kleptomaniac", "glutton")),

        WordEntity(id = 32619, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "polymath", transliteration = "[ˈpɑliˌmæθ]", translation = "полимат, эрудит",
            definition = "A person with deep knowledge of many very different fields.",
            definitionNative = "Человек глубоких знаний в самых разных областях — от музыки до физики.",
            example = "Leonardo da Vinci was a polymath: a painter, an engineer and an anatomist.",
            exampleNative = "Леонардо да Винчи был polymath: художником, инженером и анатомом.",
            pos = "noun", semanticGroup = "edu_great_minds",
            quizConflicts = listOf(32602L, 32606L, 32607L, 32616L, 32617L, 32618L, 32620L, 32621L, 32625L),
            fillInBlankDistractors = listOf("conquistador", "centurion", "prizefighter", "stevedore", "satrap", "potentate", "panhandler", "locksmith", "midwife", "hoplite", "coachman", "chauffeur", "gladiator", "missionary", "buccaneer")),

        WordEntity(id = 32620, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "savant", transliteration = "[səˈvɑnt]", translation = "савант (гений в одной области)",
            definition = "A person with one amazing mental gift, such as a perfect memory or instant math.",
            definitionNative = "Обладатель единственного, но поразительного дара: скажем, мгновенно считает.",
            example = "Only a savant could multiply such huge numbers in his head in seconds.",
            exampleNative = "Только savant мог бы за секунды перемножить в уме такие огромные числа.",
            pos = "noun", semanticGroup = "edu_great_minds",
            quizConflicts = listOf(32602L, 32606L, 32607L, 32616L, 32617L, 32618L, 32619L, 32621L),
            fillInBlankDistractors = listOf("castaway", "bellhop", "sommelier", "seamstress", "damsel", "suitor", "gourmand", "misanthrope", "spendthrift", "courtier", "wayfarer", "vagabond", "florist", "lumberjack", "sleepwalker")),

        // ── education_archaic (5) ─────────────────────────────────────────

        WordEntity(id = 32621, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "prodigy", transliteration = "[ˈprɑdəʤi]", translation = "вундеркинд",
            definition = "A child whose amazing talent matches the skill of gifted adults.",
            definitionNative = "Ребёнок с таким талантом, что ему удивляются взрослые мастера.",
            example = "Mozart was a prodigy who was already composing music at the age of five.",
            exampleNative = "Моцарт был prodigy: уже в пять лет он сочинял музыку.",
            pos = "noun", semanticGroup = "edu_great_minds",
            quizConflicts = listOf(32602L, 32606L, 32607L, 32618L, 32619L, 32620L),
            fillInBlankDistractors = listOf("matriarch", "chauffeur", "magistrate", "coroner", "tycoon", "hotelier", "bureaucrat", "locksmith", "squatter", "stowaway", "castaway", "veteran", "widower", "pensioner", "retiree")),

        WordEntity(id = 32622, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "oratory", transliteration = "[ˈɔrəˌtɔri]", translation = "ораторское искусство",
            definition = "The skill of speaking in public, especially to persuade a crowd.",
            definitionNative = "Мастерство публичной речи — особенно умение убедить и увлечь толпу.",
            example = "A master of oratory, he could move any crowd to tears with one speech.",
            exampleNative = "Мастер oratory, он мог одной речью растрогать до слёз любую толпу.",
            pos = "noun", semanticGroup = "edu_rhetoric",
            quizConflicts = listOf(32601L, 32610L, 32616L),
            fillInBlankDistractors = listOf("embroidery", "horticulture", "masonry", "cryptography", "upholstery", "distillation", "cartography", "carpentry", "archery", "geometry", "algebra", "camouflage", "capoeira", "calligraphy", "espionage")),

        WordEntity(id = 32623, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "maxim", transliteration = "[ˈmæksəm]", translation = "изречение, максима",
            definition = "A short saying that states a truth or a rule to live by.",
            definitionNative = "Короткая фраза, в которой спрессована жизненная истина или правило поведения.",
            example = "'Measure twice, cut once' was my grandfather's favorite maxim.",
            exampleNative = "Любимым maxim моего деда было «Семь раз отмерь, один раз отрежь».",
            pos = "noun", semanticGroup = "edu_texts",
            quizConflicts = listOf(32603L),
            fillInBlankDistractors = listOf("genre", "fresco", "glossary", "mosaic", "alibi", "heirloom", "constellation", "sculpture", "condiment", "liqueur", "landmark", "tapestry", "delicacy", "pastime", "chandelier")),

        WordEntity(id = 32624, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "compendium", transliteration = "[kəmˈpɛndiəm]", translation = "компендиум, сборник",
            definition = "A short but full collection of information on one subject.",
            definitionNative = "Всё главное по одной теме — кратко, но полно, под одной обложкой.",
            example = "This slim compendium covers everything a beginner needs to know about mushrooms.",
            exampleNative = "Этот тонкий compendium охватывает всё, что новичку нужно знать о грибах.",
            pos = "noun", semanticGroup = "edu_texts",
            quizConflicts = listOf(32604L, 32610L, 32612L),
            fillInBlankDistractors = listOf("invoice", "epitaph", "limerick", "haiku", "inscription", "monogram", "autograph", "tenet", "motif", "inference", "alibi", "ultimatum", "eulogy", "certificate", "syllable")),

        WordEntity(id = 32625, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "erudite", transliteration = "[ˈɛrəˌdaɪt]", translation = "эрудированный, начитанный",
            definition = "Having wide and deep knowledge gained from books and study.",
            definitionNative = "Много знающий благодаря книгам и учёбе: о чём ни спроси — расскажет.",
            example = "Our erudite guide quoted poets and historians at every old building we passed.",
            exampleNative = "Наш erudite гид цитировал поэтов и историков у каждого старинного здания на нашем пути.",
            pos = "adjective", semanticGroup = "edu_great_minds",
            quizConflicts = listOf(32605L, 32614L, 32619L),
            fillInBlankDistractors = listOf("posthumous", "taciturn", "ignorant", "fungible", "embryonic", "perishable", "latent", "tacit", "deciduous", "negligible", "illiterate", "inarticulate", "tongue-tied", "speechless", "uneducated")),
    )
}
