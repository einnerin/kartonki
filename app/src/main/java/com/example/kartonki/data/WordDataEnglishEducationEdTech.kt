package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 472.
 * Образование: онлайн-обучение и EdTech (L4 / RARE + EPIC).
 *
 * Расширение темы «Образование». Дополняет существующие en-ru сеты:
 *   - 7, 15, 27    — школьная лексика (L1-L2): teacher, lesson, exam, homework,
 *                    classroom, blackboard, chalk.
 *   - 43, 44       — учебные навыки (L2-L3): essay, research, study, summarise,
 *                    outline, citation.
 *   - 59           — академический дискурс (L3): paradigm, hypothesise, premise,
 *                    refute, posit, methodology.
 *   - 326 (L5)     — архаика и теория педагогики: pedagogy, didactic, Socratic,
 *                    andragogy, scholastic, hermeneutic.
 *
 * Подтема — современная цифровая педагогика 2020-х:
 *   онлайн-форматы (MOOC, webinar, blended learning, self-paced, cohort-based),
 *   инструменты EdTech (LMS, virtual classroom, breakout room, whiteboard,
 *     captioning),
 *   современные методики (flipped classroom, gamification, adaptive learning,
 *     scaffolding, mastery learning),
 *   проектная и оценочная педагогика (project-based learning, inquiry-based
 *     learning, formative assessment, summative assessment, differentiation),
 *   контент и сертификация (OER, modular curriculum, learning path, digital
 *     badge, microcredential).
 *
 * НЕ дубли (проверено grep по всем WordDataEnglish*.kt):
 *   polling (Expanded — другая тема), peer review (Entertainment L5), andragogy
 *   и Socratic (EducationL5), milestone (Holidays/Work). Все эти слова
 *   исключены и заменены. Остальные 25 — впервые в базе.
 *
 * Распределение редкости (2 смежных уровня по `validate_rarity_spread`):
 *   RARE — 13 слов (отраслевой стандарт онлайн-обучения, узнаваем большинством
 *          практиков EdTech).
 *   EPIC — 12 слов (профлексика методиста: формативное/суммативное оценивание,
 *          scaffolding, mastery learning, OER, microcredential).
 *
 * Пять семантических подгрупп (по 5 слов):
 *   edu_edtech_formats   — онлайн-форматы курсов
 *   edu_edtech_tools     — инструменты виртуального класса
 *   edu_edtech_methods   — современные методики преподавания
 *   edu_edtech_pedagogy  — проектная и оценочная педагогика
 *   edu_edtech_content   — контент и сертификация
 *
 * Word IDs: 47201..47225 (setId × 100 + position).
 */
object WordDataEnglishEducationEdTech {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 472,
            name = "Образование",
            description = "Онлайн-обучение: форматы, платформы и современные методики",
            languagePair = "en-ru",
            orderIndex = 472,
            topic = "Образование",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── edu_edtech_formats (онлайн-форматы курсов) ────────────────────────
        WordEntity(
            id = 47201, original = "MOOC", transliteration = "[muːk]", translation = "массовый открытый онлайн-курс",
            definition = "An internet class that thousands of people anywhere can join, usually for free.",
            definitionNative = "Занятия в интернете, куда обычно бесплатно записываются тысячи людей со всего мира.",
            example = "Thousands of strangers worldwide enrolled in the same free MOOC on astronomy.",
            exampleNative = "Тысячи незнакомых людей по всему миру записались на один и тот же бесплатный MOOC по астрономии.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "noun",
            semanticGroup = "edu_edtech_formats", fillInBlankExclusions = listOf(47202L),
            fillInBlankDistractors = listOf("LMS", "PDF", "FAQ", "URL", "VPN", "API", "DVD", "CV", "CD", "USB", "GPS", "ATM", "PIN", "SIM", "NGO", "LED", "GIF", "CPU"),
            quizConflicts = listOf(47202L, 47205L, 47207L, 47221L)),
        WordEntity(
            id = 47202, original = "webinar", transliteration = "[ˈwɛbɪnɑːr]", translation = "вебинар",
            definition = "A live online talk where the speaker shows slides and people ask questions in chat.",
            definitionNative = "Живое выступление в интернете: ведущий показывает слайды, а зрители пишут вопросы в чат.",
            example = "Join the live webinar at six, watch the expert's slides and ask questions in the chat.",
            exampleNative = "Подключайтесь к живому webinar в шесть, смотрите слайды эксперта и задавайте вопросы в чате.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "noun",
            semanticGroup = "edu_edtech_formats", fillInBlankExclusions = listOf(47201L),
            fillInBlankDistractors = listOf("textbook", "e-book", "worksheet", "syllabus", "timetable", "handout", "transcript", "essay", "diploma", "scholarship", "dictionary", "username", "password", "inbox", "spreadsheet", "screenshot", "keyboard"),
            quizConflicts = listOf(47201L, 47207L)),
        WordEntity(
            id = 47203, original = "blended learning", transliteration = "[ˈblɛndɪd ˈlɜːrnɪŋ]", translation = "смешанное обучение",
            definition = "Studying partly in a real classroom and partly online within one course.",
            definitionNative = "Формат, в котором часть занятий проходит очно, а часть — в интернете.",
            example = "Our course uses blended learning: some lessons are in the classroom, the rest are online.",
            exampleNative = "В нашем курсе используется blended learning: часть уроков проходит в классе, остальные — онлайн.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_formats", fillInBlankExclusions = listOf(47204L, 47205L),
            fillInBlankDistractors = listOf("rote learning", "mastery learning", "adaptive learning", "peer tutoring", "team teaching", "peer review", "continuous assessment", "role play", "group discussion", "speed reading", "sleep learning", "handwriting practice", "choral singing", "corporal punishment", "background music", "voice recognition", "word games"),
            quizConflicts = listOf(47211L, 47207L)),
        WordEntity(
            id = 47204, original = "self-paced", transliteration = "[sɛlf peɪst]", translation = "в своём темпе",
            definition = "Done as fast or as slowly as you like, with no fixed deadlines.",
            definitionNative = "Такой, где сам решаешь, с какой скоростью заниматься и когда закончить.",
            example = "The course is self-paced: no deadlines, and you study as fast or slowly as you like.",
            exampleNative = "Этот курс self-paced: никаких дедлайнов, занимаешься так быстро или медленно, как хочешь.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "adjective",
            semanticGroup = "edu_edtech_formats", fillInBlankExclusions = listOf(47203L, 47205L),
            fillInBlankDistractors = listOf("cohort-based", "teacher-led", "face-to-face", "classroom-based", "full-time", "intensive", "compulsory", "strict", "timed", "weekly", "fully booked", "crowded", "noisy", "outdated", "overpriced", "exhausting", "cancelled"),
            quizConflicts = listOf(47213L, 47215L)),
        WordEntity(
            id = 47205, original = "cohort-based", transliteration = "[ˈkoʊhɔːrt beɪst]", translation = "когортный",
            definition = "Taken by one group of students who start, study and finish together.",
            definitionNative = "Такой, где все слушатели начинают, занимаются и заканчивают вместе, одним потоком.",
            example = "This course is cohort-based: everyone starts on the same day and moves forward together.",
            exampleNative = "Этот курс cohort-based: все начинают в один день и движутся вперёд вместе.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "adjective",
            semanticGroup = "edu_edtech_formats", fillInBlankExclusions = listOf(47203L, 47204L),
            fillInBlankDistractors = listOf("self-paced", "one-to-one", "individual", "on-demand", "pre-recorded", "self-taught", "asynchronous", "personalised", "open-ended", "paper-based", "computer-marked", "bilingual", "outdated", "error-free", "overpriced", "cancelled", "half-finished"),
            quizConflicts = listOf(47201L)),

        // ── edu_edtech_tools (инструменты виртуального класса) ────────────────
        WordEntity(
            id = 47206, original = "LMS", transliteration = "[ˌɛl ɛm ˈɛs]", translation = "система управления обучением",
            definition = "Software where a school posts lessons, collects homework and stores marks.",
            definitionNative = "Программа, где школа или вуз выкладывает задания, собирает работы и хранит оценки.",
            example = "Teachers upload homework and marks to the school's LMS, where every pupil can log in.",
            exampleNative = "Учителя загружают домашние задания и оценки в школьную LMS, куда может войти каждый ученик.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "noun",
            semanticGroup = "edu_edtech_tools", fillInBlankExclusions = listOf(47209L, 47210L),
            quizConflicts = listOf(47207L),
            fillInBlankDistractors = listOf("PDF", "FAQ", "PTA", "CCTV", "CPU", "DVD", "GIF", "GPS", "PIN", "ATM", "CEO", "SIM", "LED", "CV", "MP3", "UFO")),
        WordEntity(
            id = 47207, original = "virtual classroom", transliteration = "[ˈvɜːrtʃuəl ˈklæsruːm]", translation = "виртуальный класс",
            definition = "A live video space where a teacher and students meet from different places.",
            definitionNative = "Пространство для живых уроков по видеосвязи: педагог и ребята сидят по домам.",
            example = "Snow closed the school, so pupils joined lessons from home in a virtual classroom.",
            exampleNative = "Из-за снега школу закрыли, поэтому ученики подключались к урокам из дома в virtual classroom.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_tools", fillInBlankExclusions = listOf(47208L),
            fillInBlankDistractors = listOf("language lab", "science lab", "lecture hall", "school library", "staff room", "sports hall", "school canteen", "school bus", "boarding school", "summer camp", "changing room", "waiting room", "church hall", "swimming pool", "museum gallery", "shopping centre", "hotel lobby"),
            quizConflicts = listOf(47201L, 47202L, 47203L, 47206L, 47208L, 47209L, 47211L)),
        WordEntity(
            id = 47208, original = "breakout room", transliteration = "[ˈbreɪkaʊt ruːm]", translation = "комната для работы в группах",
            definition = "A small separate video space where part of a class talks for a few minutes.",
            definitionNative = "Отдельное видеопространство, куда ведущий на время отправляет несколько участников звонка.",
            example = "On the video call, each pair of students talked privately in a separate breakout room.",
            exampleNative = "Во время видеозвонка каждая пара студентов общалась наедине в отдельной breakout room.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_tools", fillInBlankExclusions = listOf(47207L),
            fillInBlankDistractors = listOf("web page", "search engine", "user profile", "profile picture", "email address", "login page", "video clip", "news feed", "touch screen", "computer screen", "memory card", "power cable", "lesson plan", "school report", "photo album", "shopping basket", "pencil case"),
            quizConflicts = listOf(47207L)),
        WordEntity(
            id = 47209, original = "whiteboard", transliteration = "[ˈwaɪtbɔːrd]", translation = "онлайн-доска",
            definition = "A shared on-screen space where a class can draw, write and add sticky notes together.",
            definitionNative = "Общее поле на экране, где вся группа вместе рисует, пишет и клеит стикеры.",
            example = "Everyone in the video lesson used a mouse to draw on the shared whiteboard.",
            exampleNative = "Все на видеоуроке рисовали мышкой на общей whiteboard.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "noun",
            semanticGroup = "edu_edtech_tools", fillInBlankExclusions = listOf(47206L, 47210L),
            fillInBlankDistractors = listOf("keyboard", "webcam", "headset", "microphone", "loudspeaker", "password", "username", "inbox", "playlist", "podcast", "chatbot", "search bar", "router", "server", "charger", "battery", "soundtrack"),
            quizConflicts = listOf(47207L)),
        WordEntity(
            id = 47210, original = "captioning", transliteration = "[ˈkæpʃənɪŋ]", translation = "субтитрирование",
            definition = "Turning the speech in a video into text shown on the screen.",
            definitionNative = "Показ речи в виде текста на экране — например, для глухих зрителей.",
            example = "Live captioning lets deaf students read the teacher's words on screen during an online lesson.",
            exampleNative = "Благодаря captioning в реальном времени глухие студенты читают слова преподавателя на экране во время онлайн-урока.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "noun",
            semanticGroup = "edu_edtech_tools", fillInBlankExclusions = listOf(47206L, 47209L),
            fillInBlankDistractors = listOf("commentary", "narration", "dubbing", "recording", "radio", "audio", "storytelling", "music", "singing", "drumming", "dancing", "theatre", "comedy", "football", "gaming", "coding", "applause")),

        // ── edu_edtech_methods (современные методики преподавания) ────────────
        WordEntity(
            id = 47211, original = "flipped classroom", transliteration = "[flɪpt ˈklæsruːm]", translation = "перевёрнутый класс",
            definition = "A method where students watch lectures at home and do exercises at school.",
            definitionNative = "Метод: новую тему смотрят дома на видео, а упражнения делают в школе.",
            example = "In a flipped classroom, pupils watch the lecture at home and do the exercises at school.",
            exampleNative = "В flipped classroom ученики смотрят лекцию дома, а упражнения делают в школе.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_methods", fillInBlankExclusions = listOf(47212L, 47213L, 47215L, 47216L, 47217L),
            fillInBlankDistractors = listOf("traditional classroom", "boarding school", "nursery school", "language lab", "lecture hall", "driving school", "mock exam", "written exam", "multiple-choice test", "spelling test", "staff meeting", "parents' evening", "school play", "school canteen", "chess club", "summer camp", "gap year"),
            quizConflicts = listOf(47203L, 47207L)),
        WordEntity(
            id = 47212, original = "gamification", transliteration = "[ˌɡeɪmɪfɪˈkeɪʃən]", translation = "геймификация",
            definition = "Adding points, levels and prizes to lessons so that studying feels like play.",
            definitionNative = "Когда в урок добавляют очки, уровни и награды, чтобы заниматься было азартно.",
            example = "The app uses gamification: every finished lesson brings points, medals and a new level.",
            exampleNative = "В приложении используется gamification: каждый пройденный урок приносит очки, медали и новый уровень.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "noun",
            semanticGroup = "edu_edtech_methods", fillInBlankExclusions = listOf(47214L),
            fillInBlankDistractors = listOf("captioning", "dictation", "translation", "narration", "animation", "repetition", "autocorrect", "voice recognition", "rote learning", "encryption", "streaming", "punctuation", "handwriting", "censorship", "plagiarism", "humour", "slang"),
            quizConflicts = listOf(47224L)),
        WordEntity(
            id = 47213, original = "adaptive learning", transliteration = "[əˈdæptɪv ˈlɜːrnɪŋ]", translation = "адаптивное обучение",
            definition = "An approach where a program makes tasks easier or harder to match your answers.",
            definitionNative = "Подход, при котором программа сама подбирает сложность заданий под ответы студента.",
            example = "With adaptive learning, the program gives easier tasks after mistakes and harder ones after success.",
            exampleNative = "При adaptive learning программа даёт задания полегче после ошибок и посложнее после успехов.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_methods", fillInBlankExclusions = listOf(47211L, 47214L, 47215L),
            fillInBlankDistractors = listOf("rote learning", "project-based learning", "lifelong learning", "peer tutoring", "team teaching", "group work", "role play", "homeschooling", "speed reading", "summative assessment", "voice recognition", "spell checking", "word processing", "file sharing", "screen sharing", "data entry", "video editing", "online banking"),
            quizConflicts = listOf(47220L, 47223L, 47204L, 47215L)),
        WordEntity(
            id = 47214, original = "scaffolding", transliteration = "[ˈskæfəldɪŋ]", translation = "скаффолдинг, пошаговая поддержка",
            definition = "Temporary hints and models a teacher gives, then takes away bit by bit.",
            definitionNative = "Подсказки и образцы, которые преподаватель даёт вначале, а потом постепенно убирает.",
            example = "The teacher gives beginners scaffolding, such as hints and sentence starters, and later removes it.",
            exampleNative = "Учитель даёт новичкам scaffolding, например подсказки и начала фраз, а позже его убирает.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "noun",
            semanticGroup = "edu_edtech_methods", fillInBlankExclusions = listOf(47212L),
            fillInBlankDistractors = listOf("grading", "detention", "discipline", "punishment", "praise", "punctuation", "pronunciation", "gamification", "captioning", "handwriting", "literature", "criticism", "applause", "responsibility", "freedom", "silence", "pocket money", "plagiarism"),
            quizConflicts = listOf(47220L, 47223L)),
        WordEntity(
            id = 47215, original = "mastery learning", transliteration = "[ˈmæstəri ˈlɜːrnɪŋ]", translation = "обучение до полного усвоения",
            definition = "An approach where you start the next topic only when you know this one well.",
            definitionNative = "Подход: к новой теме переходят, только когда прошлая сдана почти без ошибок.",
            example = "Here, mastery learning means nobody starts a new topic before knowing the last one well.",
            exampleNative = "Здесь mastery learning означает, что никто не начинает новую тему, не зная хорошо предыдущую.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_methods", fillInBlankExclusions = listOf(47211L, 47213L),
            fillInBlankDistractors = listOf("distance learning", "project-based learning", "social learning", "lifelong learning", "outdoor learning", "sleep learning", "peer tutoring", "team teaching", "group work", "role play", "speed reading", "creative writing", "work experience", "public speaking", "screen sharing", "virtual reality", "remote working"),
            quizConflicts = listOf(47218L, 47204L, 47213L)),

        // ── edu_edtech_pedagogy (проектная и оценочная педагогика) ────────────
        WordEntity(
            id = 47216, original = "project-based learning", transliteration = "[ˈprɒʤɛkt beɪst ˈlɜːrnɪŋ]", translation = "проектное обучение",
            definition = "Studying by making something real as a team over several weeks.",
            definitionNative = "Метод, при котором студенты неделями создают что-то настоящее и так осваивают тему.",
            example = "In project-based learning, pupils spend weeks making something real, such as a robot or a garden.",
            exampleNative = "При project-based learning ученики неделями создают что-то настоящее, например робота или сад.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_pedagogy", fillInBlankExclusions = listOf(47217L, 47218L, 47219L),
            fillInBlankDistractors = listOf("rote learning", "mastery learning", "adaptive learning", "distance learning", "formative assessment", "summative assessment", "peer review", "exam revision", "speed reading", "sleep learning", "online tutoring", "mental arithmetic", "public speaking", "language immersion", "music theory", "religious education", "creative writing"),
            quizConflicts = listOf(47217L)),
        WordEntity(
            id = 47217, original = "inquiry-based learning", transliteration = "[ɪnˈkwaɪri beɪst ˈlɜːrnɪŋ]", translation = "исследовательское обучение",
            definition = "Studying by asking your own questions and looking for the answers yourself.",
            definitionNative = "Метод: ребята сами задают вопросы и ищут ответы, а педагог лишь направляет.",
            example = "She prefers inquiry-based learning: pupils ask the questions and find the answers themselves.",
            exampleNative = "Она предпочитает inquiry-based learning: ученики сами задают вопросы и сами находят ответы.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_pedagogy", fillInBlankExclusions = listOf(47216L, 47218L, 47219L),
            fillInBlankDistractors = listOf("rote learning", "distance learning", "mastery learning", "adaptive learning", "summative assessment", "standardised testing", "traditional lecturing", "teacher-led instruction", "silent reading", "choral repetition", "weekly dictation", "exam cramming", "handwriting practice", "spelling drills", "private tutoring", "strict discipline", "sleep learning"),
            quizConflicts = listOf(47216L)),
        WordEntity(
            id = 47218, original = "formative assessment", transliteration = "[ˈfɔːrmətɪv əˈsɛsmənt]", translation = "формирующее оценивание",
            definition = "A quick check during a topic that shows what students still don't understand.",
            definitionNative = "Быстрая проверка по ходу темы, чтобы увидеть, что студентам ещё непонятно.",
            example = "This quiz is only formative assessment: it shows what to explain again and gives no marks.",
            exampleNative = "Этот тест — лишь formative assessment: он показывает, что объяснить ещё раз, и отметок не даёт.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_pedagogy", fillInBlankExclusions = listOf(47216L, 47217L, 47219L),
            quizConflicts = listOf(47219L, 47215L),
            fillInBlankDistractors = listOf("rote learning", "distance learning", "project-based learning", "adaptive learning", "peer tutoring", "classroom discipline", "creative writing", "public speaking", "work experience", "exam cheating", "mass punishment", "peer pressure", "group therapy", "background noise", "free advertising", "school gossip", "wishful thinking")),
        WordEntity(
            id = 47219, original = "summative assessment", transliteration = "[ˈsʌmətɪv əˈsɛsmənt]", translation = "итоговое оценивание",
            definition = "A big final test that shows how much students know after a whole course.",
            definitionNative = "Большая проверка в конце темы или года: показывает, чему человек научился.",
            example = "The big exam in June is summative assessment: it gives the final mark for the year.",
            exampleNative = "Большой экзамен в июне — это summative assessment: он даёт окончательную отметку за год.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_pedagogy", fillInBlankExclusions = listOf(47216L, 47217L, 47218L),
            fillInBlankDistractors = listOf("rote learning", "distance learning", "adaptive learning", "inquiry-based learning", "peer tutoring", "private tutoring", "peer feedback", "homework help", "classroom discipline", "background reading", "outdoor education", "work experience", "voluntary work", "team building", "physical exercise", "light entertainment", "social networking", "legal advice"),
            quizConflicts = listOf(47218L)),
        WordEntity(
            id = 47220, original = "differentiation", transliteration = "[ˌdɪfərɛnʃiˈeɪʃən]", translation = "дифференциация",
            definition = "Giving stronger and weaker students in one class tasks that suit their level.",
            definitionNative = "Когда в одной группе сильные и слабые получают задания каждый по своему уровню.",
            example = "The teacher believes in differentiation, so stronger and weaker pupils get tasks at their own level.",
            exampleNative = "Учительница верит в differentiation, поэтому сильные и слабые ученики получают задания своего уровня.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "noun",
            semanticGroup = "edu_edtech_pedagogy",
            fillInBlankDistractors = listOf("standardisation", "uniformity", "memorisation", "repetition", "dictation", "gamification", "discipline", "detention", "punishment", "obedience", "strictness", "silence", "tradition", "censorship", "privatisation", "luck", "revenge"),
            quizConflicts = listOf(47213L, 47214L)),

        // ── edu_edtech_content (контент и сертификация) ───────────────────────
        WordEntity(
            id = 47221, original = "OER", transliteration = "[ˌoʊ iː ˈɑːr]", translation = "открытые образовательные ресурсы",
            definition = "Free teaching materials that anyone may legally copy, change and share.",
            definitionNative = "Бесплатные материалы для уроков, которые любой вправе копировать, менять и раздавать.",
            example = "Lessons published as OER cost nothing, and any teacher may change and share them.",
            exampleNative = "Уроки, опубликованные как OER, ничего не стоят, и любой учитель может менять их и делиться ими.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "noun",
            semanticGroup = "edu_edtech_content", fillInBlankExclusions = listOf(47225L),
            quizConflicts = listOf(47201L),
            fillInBlankDistractors = listOf("IT", "PE", "CGI", "RAM", "GPS", "CCTV", "DIY", "HR", "VAT", "GDP", "DNA", "PVC", "UV", "FM", "LCD", "BMI")),
        WordEntity(
            id = 47222, original = "modular curriculum", transliteration = "[ˈmɒʤʊlər kəˈrɪkjʊləm]", translation = "модульная учебная программа",
            definition = "A study plan built from short separate blocks you can take in any order.",
            definitionNative = "План занятий из отдельных блоков, которые можно проходить в любом порядке.",
            example = "The college has a modular curriculum, so students can take its separate units in any order.",
            exampleNative = "В колледже действует modular curriculum, поэтому студенты могут проходить её отдельные блоки в любом порядке.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_content", fillInBlankExclusions = listOf(47223L),
            fillInBlankDistractors = listOf("fixed syllabus", "strict timetable", "grading system", "marking scheme", "reading list", "digital library", "virtual classroom", "language lab", "student union", "student newspaper", "dress code", "careers service", "waiting list", "lecture hall", "football team", "swimming pool", "mission statement"),
            quizConflicts = listOf(47223L)),
        WordEntity(
            id = 47223, original = "learning path", transliteration = "[ˈlɜːrnɪŋ pæθ]", translation = "учебная траектория",
            definition = "A planned order of topics or courses that leads you step by step to a goal.",
            definitionNative = "Цепочка тем или курсов по порядку, которая шаг за шагом ведёт к цели.",
            example = "The website planned a learning path for me, from beginner lessons up to advanced courses.",
            exampleNative = "На сайте мне составили learning path: от уроков для начинающих до продвинутых курсов.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_content", fillInBlankExclusions = listOf(47222L, 47224L),
            fillInBlankDistractors = listOf("progress report", "driving test", "video call", "school trip", "study break", "book club", "job interview", "business meeting", "payment plan", "sleep schedule", "weekly menu", "walking route", "guided tour", "road trip", "welcome party", "family reunion", "charity concert"),
            quizConflicts = listOf(47213L, 47214L, 47222L)),
        WordEntity(
            id = 47224, original = "digital badge", transliteration = "[ˈdɪʤɪtəl bæʤ]", translation = "цифровой бейдж",
            definition = "A small online picture that proves you have finished a course or gained a skill.",
            definitionNative = "Картинка в онлайн-профиле, которая подтверждает пройденный курс или новый навык.",
            example = "After the online course, he got a digital badge, a small icon for his profile.",
            exampleNative = "После онлайн-курса он получил digital badge — маленькую иконку для своего профиля.",
            rarity = "RARE", setId = 472, languagePair = "en-ru", pos = "phrase",
            semanticGroup = "edu_edtech_content", fillInBlankExclusions = listOf(47223L, 47225L),
            fillInBlankDistractors = listOf("paper diploma", "printed certificate", "school report", "student card", "library card", "reference letter", "welcome letter", "gold medal", "silver trophy", "gift voucher", "business card", "birthday card", "job offer", "pay rise", "phone call", "text message", "school uniform"),
            quizConflicts = listOf(47225L, 47212L)),
        WordEntity(
            id = 47225, original = "microcredential", transliteration = "[ˌmaɪkroʊkrɪˈdɛnʃəl]", translation = "микросертификат",
            definition = "A short official qualification that proves one narrow skill, far smaller than a degree.",
            definitionNative = "Официальное подтверждение одного узкого навыка, полученное после короткой программы.",
            example = "Instead of a full degree, she earned a microcredential in data analysis within weeks.",
            exampleNative = "Вместо полного диплома она за несколько недель получила microcredential по анализу данных.",
            rarity = "EPIC", setId = 472, languagePair = "en-ru", pos = "noun",
            semanticGroup = "edu_edtech_content", fillInBlankExclusions = listOf(47224L),
            fillInBlankDistractors = listOf("webinar", "lecture", "tutorial", "seminar", "textbook", "workbook", "timetable", "syllabus", "semester", "classroom", "lecturer", "detention", "password", "profile", "laptop", "keyboard", "passport", "pension"),
            quizConflicts = listOf(47224L)),
    )
}
