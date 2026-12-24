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
            description = "Высокая академическая лексика: педагогика, теория обучения, звания и архаика",
            languagePair = "en-ru",
            orderIndex = 300,
            topic = "Образование", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── education_pedagogy (5) ────────────────────────────────────────

        WordEntity(id = 32601, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "pedagogy", transliteration = "[ˈpɛdəˌɡoʊʤi]", translation = "педагогика (как наука)",
            definition = "The art and science of teaching — methods, theory and practice of instruction.",
            definitionNative = "Всё о том, как преподавать: методы, теория и приёмы работы с классом.",
            example = "As an expert in pedagogy, she advises schools on better ways to teach.",
            exampleNative = "Как эксперт по pedagogy, она советует школам, как лучше преподавать.",
            pos = "noun", semanticGroup = "education_pedagogy",
            fillInBlankExclusions = listOf(32602L, 32603L, 32604L, 32605L),
            fillInBlankDistractors = listOf("philology", "theology", "archaeology", "astronomy", "botany", "geology", "economics", "zoology", "anatomy", "meteorology", "chemistry", "accounting", "architecture", "journalism", "engineering", "medicine", "agriculture"),
            quizConflicts = listOf(32602L, 32605L, 32614L)),

        WordEntity(id = 32602, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "andragogy", transliteration = "[ˈændrəˌɡoʊʤi]", translation = "андрагогика (обучение взрослых)",
            definition = "The branch of teaching theory that studies how grown-ups learn best.",
            definitionNative = "Наука о том, как преподавать тем, кто снова сел за парту в зрелом возрасте.",
            example = "Unlike teaching methods for children, andragogy builds on a grown-up's life experience.",
            exampleNative = "В отличие от методов преподавания для детей, andragogy опирается на жизненный опыт взрослого.",
            pos = "noun", semanticGroup = "education_pedagogy",
            fillInBlankExclusions = listOf(32601L, 32603L, 32604L, 32605L),
            fillInBlankDistractors = listOf("grammar", "algebra", "spelling", "punctuation", "plagiarism", "truancy", "calligraphy", "botany", "astronomy", "archaeology", "gymnastics", "accounting", "geometry", "handwriting", "attendance", "bullying", "zoology"),
            quizConflicts = listOf(32601L, 32614L)),

        WordEntity(id = 32603, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "propaedeutic", transliteration = "[ˌproʊpɪˈdutɪk]", translation = "пропедевтический, вводный",
            definition = "Serving as a basic introduction that prepares one for deeper study.",
            definitionNative = "Такой, что даёт азы и готовит к серьёзному изучению предмета.",
            example = "Beginners take a propaedeutic course in logic before they study philosophy in depth.",
            exampleNative = "Новички проходят propaedeutic курс логики, прежде чем углублённо изучать философию.",
            pos = "adjective", semanticGroup = "education_pedagogy",
            fillInBlankExclusions = listOf(32601L, 32602L, 32604L, 32605L),
            fillInBlankDistractors = listOf("tenured", "studious", "literate", "bookish", "knowledgeable", "diligent", "forgetful", "talkative", "homesick", "sleepy", "gullible", "barefoot", "retired", "muddy", "hungry")),

        WordEntity(id = 32604, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "mnemonic", transliteration = "[nɪˈmɑnɪk]", translation = "мнемонический приём",
            definition = "A short trick — a rhyme or phrase — that helps your memory hold facts.",
            definitionNative = "Рифма, фраза или другая хитрость, которая помогает памяти удержать факты.",
            example = "The rhyme is a handy mnemonic for remembering how many days each month has.",
            exampleNative = "Этот стишок — удобный mnemonic, чтобы запомнить, сколько дней в каждом месяце.",
            pos = "noun", semanticGroup = "education_pedagogy",
            fillInBlankExclusions = listOf(32601L, 32602L, 32603L, 32605L),
            fillInBlankDistractors = listOf("textbook", "dictionary", "syllabus", "thesis", "curriculum", "glossary", "bibliography", "diploma", "scholarship", "footnote", "seminar", "timetable", "notebook", "classroom", "blackboard", "certificate", "backpack")),

        WordEntity(id = 32605, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "catechism", transliteration = "[ˈkætəˌkɪzəm]", translation = "катехизис (учение в форме вопросов)",
            definition = "A book of Christian teaching set out as questions with answers to learn by heart.",
            definitionNative = "Книга об основах христианской веры, построенная как диалог; её запоминают наизусть.",
            example = "In the catechism, every question about faith has a short answer to learn by heart.",
            exampleNative = "В catechism на каждый вопрос о вере есть короткий ответ, который учат наизусть.",
            pos = "noun", semanticGroup = "education_pedagogy",
            fillInBlankExclusions = listOf(32601L, 32602L, 32603L, 32604L),
            fillInBlankDistractors = listOf("hymn", "altar", "belfry", "steeple", "procession", "crypt", "pilgrimage", "anthem", "candlestick", "cemetery", "lullaby", "timetable", "ballad", "melody", "atlas", "limerick", "cloister"),
            quizConflicts = listOf(32601L, 32611L, 32612L)),

        // ── education_titles (5) ──────────────────────────────────────────

        WordEntity(id = 32606, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "emeritus", transliteration = "[ɪˈmɛrətəs]", translation = "почётный (в отставке, о профессоре)",
            definition = "Retired from a university post but still allowed to keep the title as an honour.",
            definitionNative = "Уже ушедший с работы в университете, но сохранивший звание в знак уважения.",
            example = "The emeritus professor retired years ago but keeps an office at the university.",
            exampleNative = "Этот emeritus профессор давно вышел на пенсию, но сохраняет кабинет в университете.",
            pos = "adjective", semanticGroup = "education_titles",
            fillInBlankExclusions = listOf(32607L, 32608L, 32609L, 32610L),
            fillInBlankDistractors = listOf("aspiring", "prospective", "trainee", "novice", "budding", "fledgling", "future", "teenage", "newborn", "unborn", "underage", "adolescent", "illiterate", "edible", "wooden", "inflatable", "truant")),

        WordEntity(id = 32607, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "valedictorian", transliteration = "[ˌvælədɪkˈtɔriən]", translation = "лучший выпускник (с прощальной речью)",
            definition = "The top-ranked graduating student who delivers the farewell speech to classmates.",
            definitionNative = "Отличник номер один на курсе: от имени всех говорит «до свидания» школе или вузу.",
            example = "The valedictorian, the student with the highest marks, gave the farewell speech at graduation.",
            exampleNative = "Прощальную речь на выпускном произнёс valedictorian — ученик с самыми высокими оценками.",
            pos = "noun", semanticGroup = "education_titles",
            fillInBlankExclusions = listOf(32606L, 32608L, 32609L, 32610L),
            fillInBlankDistractors = listOf("dropout", "truant", "latecomer", "newcomer", "beginner", "examiner", "headmaster", "caretaker", "librarian", "lecturer", "bursar", "chancellor", "referee", "photographer", "cook", "receptionist", "plumber"),
            quizConflicts = listOf(32608L, 32625L)),

        WordEntity(id = 32608, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "salutatorian", transliteration = "[səˌlutəˈtɔriən]", translation = "второй по оценкам выпускник (с приветственной речью)",
            definition = "The second-ranked graduating student, who opens the ceremony with a welcome.",
            definitionNative = "Отличник номер два на курсе: открывает церемонию словами «добро пожаловать».",
            example = "The salutatorian, second only to one classmate in marks, opened the ceremony with a welcome.",
            exampleNative = "Церемонию приветствием открыл salutatorian, уступивший по оценкам лишь одному однокласснику.",
            pos = "noun", semanticGroup = "education_titles",
            fillInBlankExclusions = listOf(32606L, 32607L, 32609L, 32610L),
            fillInBlankDistractors = listOf("dropout", "truant", "latecomer", "beginner", "examiner", "headmaster", "newcomer", "caretaker", "librarian", "lecturer", "bursar", "chancellor", "referee", "photographer", "gardener", "receptionist", "electrician"),
            quizConflicts = listOf(32607L)),

        WordEntity(id = 32609, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "baccalaureate", transliteration = "[ˌbækəˈlɔriət]", translation = "степень бакалавра",
            definition = "The first university degree, awarded after three or four years of study.",
            definitionNative = "Первое звание, которое присуждает университет после трёх-четырёх лет учёбы.",
            example = "She earned a baccalaureate in history after four years at university.",
            exampleNative = "Она получила baccalaureate по истории после четырёх лет в университете.",
            pos = "noun", semanticGroup = "education_titles",
            fillInBlankExclusions = listOf(32606L, 32607L, 32608L, 32610L),
            fillInBlankDistractors = listOf("syllabus", "timetable", "textbook", "semester", "curriculum", "faculty", "campus", "classroom", "dormitory", "blackboard", "library", "playground", "laboratory", "corridor", "bookshelf", "notebook", "dictionary"),
            quizConflicts = listOf(32610L)),

        WordEntity(id = 32610, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "matriculation", transliteration = "[məˌtrɪkjəˈleɪʃən]", translation = "зачисление в вуз (с занесением в реестр)",
            definition = "The formal act of enrolling at a university and being entered on its rolls.",
            definitionNative = "Торжественный приём новичков в студенты: их имена вписывают в списки университета.",
            example = "After matriculation, her name was on the university register and she was officially a student.",
            exampleNative = "После matriculation её имя было в реестре университета, и она официально стала студенткой.",
            pos = "noun", semanticGroup = "education_titles",
            fillInBlankExclusions = listOf(32606L, 32607L, 32608L, 32609L),
            fillInBlankDistractors = listOf("expulsion", "plagiarism", "truancy", "revision", "detention", "homework", "resignation", "retirement", "divorce", "cremation", "deportation", "breakfast", "surgery", "bankruptcy", "imprisonment", "puberty", "lunchtime"),
            quizConflicts = listOf(32609L)),

        // ── education_practices (5) ───────────────────────────────────────

        WordEntity(id = 32611, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "disquisition", transliteration = "[ˌdɪskwəˈzɪʃən]", translation = "учёный трактат / обстоятельное рассуждение",
            definition = "A long, careful written or spoken inquiry into one chosen topic.",
            definitionNative = "Долгий и подробный разбор одной темы — на бумаге или вслух.",
            example = "Instead of a short answer, the professor gave us a long disquisition on ancient coins.",
            exampleNative = "Вместо короткого ответа профессор выдал нам длинный disquisition о древних монетах.",
            pos = "noun", semanticGroup = "education_practices",
            fillInBlankExclusions = listOf(32612L, 32613L, 32614L, 32615L),
            fillInBlankDistractors = listOf("semester", "diploma", "scholarship", "detention", "blackboard", "timetable", "degree", "register", "corridor", "holiday", "ruler", "hug", "bookshelf", "silence", "nap", "queue", "handshake"),
            quizConflicts = listOf(32612L, 32605L, 32615L)),

        WordEntity(id = 32612, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "encyclical", transliteration = "[ɛnˈsɪklɪkəl]", translation = "энциклика (послание папы римского)",
            definition = "A formal pastoral letter sent by the pope to teach all bishops at once.",
            definitionNative = "Торжественное письмо из Ватикана ко всем епископам о вопросах веры и морали.",
            example = "The Pope's encyclical on caring for the poor was read by bishops worldwide.",
            exampleNative = "Епископы по всему миру прочли encyclical Папы о заботе о бедных.",
            pos = "noun", semanticGroup = "education_practices",
            fillInBlankExclusions = listOf(32611L, 32613L, 32614L, 32615L),
            fillInBlankDistractors = listOf("pilgrimage", "procession", "baptism", "altar", "cathedral", "monastery", "robe", "throne", "choir", "chapel", "ring", "palace", "garden", "bodyguard", "limousine", "candle", "balcony"),
            quizConflicts = listOf(32611L, 32605L, 32615L)),

        WordEntity(id = 32613, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cathedra", transliteration = "[kəˈθidrə]", translation = "кафедра (трон в соборе)",
            definition = "The official seat of a bishop or master from which he teaches with full authority.",
            definitionNative = "Почётное кресло епископа в главном храме — знак его власти наставлять верующих.",
            example = "Only the bishop may sit on the cathedra, the carved throne beside the altar.",
            exampleNative = "Только епископ может сидеть на cathedra — резном троне рядом с алтарём.",
            pos = "noun", semanticGroup = "education_practices",
            fillInBlankExclusions = listOf(32611L, 32612L, 32614L, 32615L),
            fillInBlankDistractors = listOf("belfry", "steeple", "crypt", "organ", "candlestick", "gravestone", "bell", "staircase", "doormat", "cradle", "tombstone", "windowsill", "pavement", "fountain", "roof", "bonfire", "chandelier")),

        WordEntity(id = 32614, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tutelage", transliteration = "[ˈtutələʤ]", translation = "опека / наставничество",
            definition = "The careful guidance of a younger learner by a more experienced teacher.",
            definitionNative = "Внимательное руководство младшим со стороны того, кто знает и умеет больше.",
            example = "Under her tutelage, the shy beginner became a confident pianist in three years.",
            exampleNative = "Под её tutelage робкий новичок за три года стал уверенным пианистом.",
            pos = "noun", semanticGroup = "education_practices",
            fillInBlankExclusions = listOf(32611L, 32612L, 32613L, 32615L),
            fillInBlankDistractors = listOf("diploma", "homework", "textbook", "handwriting", "truancy", "plagiarism", "ignorance", "timetable", "blackboard", "umbrella", "pillow", "blanket", "jealousy", "retirement", "hat", "skirt", "absence"),
            quizConflicts = listOf(32601L, 32602L, 32621L)),

        WordEntity(id = 32615, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "exegesis", transliteration = "[ˌɛksəˈʤisɪs]", translation = "экзегеза (толкование текста)",
            definition = "A close, scholarly explanation of a difficult written passage, often sacred.",
            definitionNative = "Подробное учёное разъяснение трудного письменного отрывка, часто священного.",
            example = "The scholar's exegesis of one short Bible verse filled forty pages.",
            exampleNative = "У учёного exegesis одного короткого стиха из Библии заняла сорок страниц.",
            pos = "noun", semanticGroup = "education_practices",
            fillInBlankExclusions = listOf(32611L, 32612L, 32613L, 32614L),
            fillInBlankDistractors = listOf("enrolment", "graduation", "diploma", "recital", "pronunciation", "ignorance", "semester", "timetable", "detention", "tuition", "dormitory", "bookshelf", "silence", "whisper", "blackboard", "sabbatical", "salary"),
            quizConflicts = listOf(32618L, 32611L, 32612L)),

        // ── education_theory (5) ──────────────────────────────────────────

        WordEntity(id = 32616, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Socratic", transliteration = "[səˈkrætɪk]", translation = "сократический (о методе вопросов)",
            definition = "Using patient questions that lead the student to find the truth alone.",
            definitionNative = "Такой, при котором ученика не поучают, а ведут к истине, заставляя думать самому.",
            example = "In the Socratic method, the teacher asks question after question instead of giving answers.",
            exampleNative = "При Socratic методе учитель задаёт вопрос за вопросом, а не даёт ответы.",
            pos = "adjective", semanticGroup = "education_theory",
            fillInBlankExclusions = listOf(32617L, 32618L, 32619L, 32620L),
            fillInBlankDistractors = listOf("Newtonian", "Darwinian", "Pythagorean", "Euclidean", "Copernican", "Archimedean", "Byzantine", "Victorian", "Gothic", "Baltic", "Olympic", "Arctic", "Viking", "Baroque", "Egyptian", "Alpine", "Cyrillic"),
            quizConflicts = listOf(32617L)),

        WordEntity(id = 32617, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "scholastic", transliteration = "[skəˈlæstɪk]", translation = "схоластический (о средневековой философии)",
            definition = "Belonging to the medieval tradition that joined Christian faith with strict logic.",
            definitionNative = "Связанный с учёностью монахов и богословов, которые обосновывали веру строгой логикой.",
            example = "Medieval thinkers used the scholastic method to defend Christian faith with strict logic.",
            exampleNative = "Средневековые мыслители применяли scholastic метод, чтобы защищать христианскую веру строгой логикой.",
            pos = "adjective", semanticGroup = "education_theory",
            fillInBlankExclusions = listOf(32616L, 32618L, 32619L, 32620L),
            fillInBlankDistractors = listOf("vocational", "remedial", "extracurricular", "preschool", "postgraduate", "musical", "statistical", "digital", "surgical", "culinary", "athletic", "agricultural", "nautical", "photographic", "veterinary", "electronic", "cosmetic"),
            quizConflicts = listOf(32616L, 32618L)),

        WordEntity(id = 32618, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hermeneutic", transliteration = "[ˌhɜrməˈnjutɪk]", translation = "герменевтический (о толковании)",
            definition = "Concerned with the careful art of explaining what an old text really means.",
            definitionNative = "Связанный с искусством понимать, что на самом деле значит старый текст.",
            example = "Reading ancient texts raises a hermeneutic problem: what did the author really mean?",
            exampleNative = "Чтение древних текстов ставит hermeneutic проблему: что автор на самом деле имел в виду?",
            pos = "adjective", semanticGroup = "education_theory",
            fillInBlankExclusions = listOf(32616L, 32617L, 32619L, 32620L),
            fillInBlankDistractors = listOf("mathematical", "disciplinary", "geographical", "statistical", "botanical", "financial", "genetic", "dental", "digestive", "nutritional", "mechanical", "chemical", "romantic", "parental", "culinary", "nautical", "medical"),
            quizConflicts = listOf(32617L, 32615L)),

        WordEntity(id = 32619, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sophist", transliteration = "[ˈsɑfɪst]", translation = "софист (учитель красноречия Древней Греции)",
            definition = "An ancient Greek teacher of rhetoric, paid to argue any side of a question.",
            definitionNative = "Мудрец античных Афин, за плату готовый доказать любую точку зрения.",
            example = "In ancient Athens, a sophist taught young men to win any argument, for a fee.",
            exampleNative = "В древних Афинах sophist за плату учил молодых людей побеждать в любом споре.",
            pos = "noun", semanticGroup = "education_theory",
            fillInBlankExclusions = listOf(32616L, 32617L, 32618L, 32620L),
            fillInBlankDistractors = listOf("sculptor", "gladiator", "priestess", "charioteer", "potter", "sailor", "merchant", "shepherd", "blacksmith", "beggar", "fisherman", "butcher", "baker", "midwife", "farmer", "carpenter", "goddess"),
            quizConflicts = listOf(32624L, 32621L, 32623L)),

        WordEntity(id = 32620, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sapience", transliteration = "[ˈseɪpiəns]", translation = "глубокая мудрость (книжно)",
            definition = "Deep, weighed understanding of life — the calm wisdom of long study and years.",
            definitionNative = "Взвешенное понимание жизни, которое приходит с годами и долгой учёбой.",
            example = "Kings travelled for days to seek advice from the old hermit, famed for his sapience.",
            exampleNative = "Короли ехали много дней за советом к старому отшельнику, известному своей sapience.",
            pos = "noun", semanticGroup = "education_theory",
            fillInBlankExclusions = listOf(32616L, 32617L, 32618L, 32619L),
            fillInBlankDistractors = listOf("ignorance", "stupidity", "naivety", "illiteracy", "gullibility", "forgetfulness", "laziness", "greed", "clumsiness", "vanity", "cruelty", "cowardice", "rudeness", "gluttony", "stubbornness", "baldness", "handwriting")),

        // ── education_archaic (5) ─────────────────────────────────────────

        WordEntity(id = 32621, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "preceptor", transliteration = "[prɪˈsɛptər]", translation = "наставник / учитель (книжно)",
            definition = "A senior teacher who guides one student or a small group with personal care.",
            definitionNative = "Опытный преподаватель, индивидуально работающий с одним подопечным или малой группой.",
            example = "The duty of the prince's preceptor was to teach the boy Latin and history.",
            exampleNative = "По долгу службы preceptor принца учил мальчика латыни и истории.",
            pos = "noun", semanticGroup = "education_archaic",
            fillInBlankExclusions = listOf(32622L, 32623L, 32624L, 32625L),
            quizConflicts = listOf(32624L, 32619L, 32614L),
            fillInBlankDistractors = listOf("pupil", "classmate", "examiner", "caretaker", "publisher", "trainee", "chef", "barber", "tailor", "gardener", "bodyguard", "coachman", "butler", "jeweller", "dentist", "hairdresser")),

        WordEntity(id = 32622, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "autodidact", transliteration = "[ˌɔtoʊˈdaɪdækt]", translation = "самоучка (книжно)",
            definition = "Someone who has taught themselves a subject without going to a school for it.",
            definitionNative = "Тот, кто овладел предметом в одиночку, без школы, вуза и преподавателей.",
            example = "She learned five languages without a single lesson, like a true autodidact.",
            exampleNative = "Она выучила пять языков без единого урока, как настоящий autodidact.",
            pos = "noun", semanticGroup = "education_archaic",
            fillInBlankExclusions = listOf(32621L, 32623L, 32624L, 32625L),
            fillInBlankDistractors = listOf("lecturer", "headmistress", "examiner", "dunce", "truant", "caretaker", "substitute", "gossip", "coward", "miser", "vegetarian", "hypochondriac", "pessimist", "snob", "bully", "pickpocket", "sprinter"),
            quizConflicts = listOf(32624L, 32625L, 32623L)),

        WordEntity(id = 32623, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "polymath", transliteration = "[ˈpɑliˌmæθ]", translation = "эрудит во многих науках",
            definition = "A person of deep learning across many widely different fields of study.",
            definitionNative = "Человек глубоких знаний в самых разных областях — от анатомии до живописи.",
            example = "Leonardo da Vinci was a polymath: a painter, an engineer and an anatomist.",
            exampleNative = "Леонардо да Винчи был polymath: художником, инженером и анатомом.",
            pos = "noun", semanticGroup = "education_archaic",
            fillInBlankExclusions = listOf(32621L, 32622L, 32624L, 32625L),
            fillInBlankDistractors = listOf("beginner", "novice", "dunce", "truant", "freshman", "headmaster", "librarian", "hermit", "monarch", "gladiator", "bishop", "shepherd", "sailor", "hairdresser", "missionary", "conqueror", "toddler"),
            quizConflicts = listOf(32624L, 32625L, 32619L, 32622L)),

        WordEntity(id = 32624, setId = 326, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "savant", transliteration = "[səˈvɑnt]", translation = "учёный муж / гений в одной сфере",
            definition = "A scholar of unusual depth — or a person with one stunning, narrow gift.",
            definitionNative = "Знаток необычайной глубины — или человек с одним поразительным узким даром.",
            example = "Only a savant could multiply such huge numbers in his head in seconds.",
            exampleNative = "Только savant мог бы за секунды перемножить в уме такие огромные числа.",
            pos = "noun", semanticGroup = "education_archaic",
            fillInBlankExclusions = listOf(32621L, 32622L, 32623L, 32625L),
            fillInBlankDistractors = listOf("beginner", "dunce", "truant", "dropout", "novice", "freshman", "librarian", "toddler", "caretaker", "gossip", "coward", "hermit", "bookseller", "footballer", "miser", "snob", "bishop"),
            quizConflicts = listOf(32619L, 32621L, 32622L, 32623L, 32625L)),

        WordEntity(id = 32625, setId = 326, languagePair = "en-ru", rarity = "EPIC",
            original = "prodigy", transliteration = "[ˈprɑdəʤi]", translation = "вундеркинд / одарённый ребёнок",
            definition = "A young person whose gift in a craft or science amazes far older masters.",
            definitionNative = "Юный талант, который уже в детстве поражает взрослых мастеров.",
            example = "Mozart was a prodigy who was already composing music at the age of five.",
            exampleNative = "Моцарт был prodigy, который уже в пять лет сочинял музыку.",
            pos = "noun", semanticGroup = "education_archaic", fillInBlankExclusions = listOf(32621L, 32622L, 32623L, 32624L),
            fillInBlankDistractors = listOf("dunce", "headmaster", "lecturer", "freshman", "truant", "professor", "postgraduate", "pensioner", "veteran", "grandfather", "bachelor", "widower", "bishop", "caretaker", "shepherd", "latecomer", "dropout"),
            quizConflicts = listOf(32624L, 32623L, 32622L, 32607L)),
    )
}
