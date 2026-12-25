package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary: AI и ML, level 1 (1 set, 25 words).
 * Базовая лексика искусственного интеллекта и машинного обучения для уровня
 * A1-A2/B1: основные понятия (data, model, algorithm), действия (learn,
 * training, generate), интерфейс (chatbot, prompt) и системы (computer, robot).
 *
 * Set 415 — основы темы AI и ML на английском.
 * Распределение редкостей: 12 COMMON + 13 UNCOMMON.
 *
 * Шесть подгрупп по 3-5 слов:
 *   ai_ml_data         — что подаётся на вход (data, number, word, picture)
 *   ai_ml_models       — структурные элементы (model, algorithm, neural, network)
 *   ai_ml_actions      — что делает система (learn, training, classify, ...)
 *   ai_ml_metrics      — измерение и разметка (accuracy, feature, label)
 *   ai_ml_interaction  — общение с моделью (AI, chatbot, prompt, answer)
 *   ai_ml_systems      — устройства и проверка (smart, computer, robot, ...)
 */
object WordDataEnglishAiMlL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 415,
            languagePair = "en-ru",
            orderIndex = 415,
            name = "Искусственный интеллект",
            description = "Базовая лексика ИИ: данные, модели, обучение, чат-боты",
            topic = "Искусственный интеллект",
            level = 1,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 415 — AI и ML: основы (L1, COMMON+UNCOMMON)                  ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── ai_ml_data (4) ────────────────────────────────────────────────

        WordEntity(id = 41501, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "data", transliteration = "[ˈdeɪtə]", translation = "данные",
            definition = "Information that a computer collects, stores or processes.",
            definitionNative = "Информация, которую компьютер собирает, хранит или обрабатывает.",
            example = "This fitness watch collects data about your sleep and sends it to your phone.",
            exampleNative = "Эти фитнес-часы собирают data о вашем сне и отправляют их на ваш телефон.",
            pos = "noun", semanticGroup = "ai_ml_data",
            fillInBlankDistractors = listOf("software", "hardware", "equipment", "electricity", "technology", "traffic", "money", "furniture", "luggage", "homework", "weather", "clothing", "jewellery", "petrol", "music", "noise", "paper"),
            quizConflicts = listOf(41504L, 41515L)),

        WordEntity(id = 41502, setId = 415, languagePair = "en-ru", rarity = "COMMON",
            original = "number", transliteration = "[ˈnʌmbər]", translation = "число",
            definition = "A symbol or word that shows how many things there are.",
            definitionNative = "Знак или слово, которое показывает количество: два, семь, сто.",
            example = "Think of a number between one and ten.",
            exampleNative = "Загадай number от одного до десяти.",
            pos = "noun", semanticGroup = "ai_ml_data",
            fillInBlankDistractors = listOf("letter", "word", "sound", "shape", "colour", "name", "language", "country", "city", "song", "fruit", "picture", "film", "sport", "planet", "flower", "river", "person"),
            quizConflicts = listOf(41503L)),

        WordEntity(id = 41503, setId = 415, languagePair = "en-ru", rarity = "COMMON",
            original = "word", transliteration = "[wɜːrd]", translation = "слово",
            definition = "A unit of language with meaning, made of letters or sounds.",
            definitionNative = "Единица языка со значением — из букв или звуков.",
            example = "The longest word in this sentence has eight letters.",
            exampleNative = "В самом длинном word этого английского предложения восемь букв.",
            pos = "noun", semanticGroup = "ai_ml_data",
            quizConflicts = listOf(41516L, 41502L, 41519L),
            fillInBlankDistractors = listOf("picture", "computer", "robot", "teacher", "student", "school", "phone", "pencil", "notebook", "lesson", "desk", "song", "film", "game", "address", "neighbour", "bag")),

        WordEntity(id = 41504, setId = 415, languagePair = "en-ru", rarity = "COMMON",
            original = "picture", transliteration = "[ˈpɪktʃər]", translation = "картинка, изображение",
            definition = "A drawing, painting or photo of someone or something.",
            definitionNative = "Рисунок или фотография — то, что рассматривают на бумаге или экране.",
            example = "The child drew a picture of a big red house.",
            exampleNative = "Ребёнок нарисовал picture большого красного дома.",
            pos = "noun", semanticGroup = "ai_ml_data",
            quizConflicts = listOf(41501L),
            fillInBlankDistractors = listOf("mirror", "clock", "lamp", "shelf", "carpet", "song", "word", "number", "test", "computer", "coat", "key", "game", "towel", "bell")),

        // ── ai_ml_models (4) ──────────────────────────────────────────────

        WordEntity(id = 41505, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "model", transliteration = "[ˈmɒdl]", translation = "модель",
            definition = "A program trained on examples that gives replies or makes decisions.",
            definitionNative = "Программа, которую обучили на примерах: она даёт ответы или принимает решения.",
            example = "After seeing thousands of photos, the model learned to tell cats from dogs.",
            exampleNative = "Увидев тысячи фотографий, model научилась отличать кошек от собак.",
            pos = "noun", semanticGroup = "ai_ml_models",
            fillInBlankDistractors = listOf("keyboard", "password", "screen", "prompt", "label", "file", "folder", "printer", "battery", "cable", "button", "message", "monitor", "icon", "charger", "website", "link", "email"),
            quizConflicts = listOf(41506L, 41508L, 41517L, 41518L, 41522L)),

        WordEntity(id = 41506, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "algorithm", transliteration = "[ˈælɡərɪðəm]", translation = "алгоритм",
            definition = "A step-by-step recipe a computer follows to solve a problem.",
            definitionNative = "Пошаговый рецепт, по которому компьютер решает задачу.",
            example = "This algorithm puts thousands of names in alphabetical order in a second.",
            exampleNative = "Этот algorithm за секунду расставляет тысячи имён в алфавитном порядке.",
            pos = "noun", semanticGroup = "ai_ml_models",
            fillInBlankDistractors = listOf("password", "keyboard", "label", "picture", "message", "screen", "battery", "prediction", "cable", "monitor", "email", "charger", "headline", "photo", "microphone"),
            quizConflicts = listOf(41505L, 41517L, 41518L)),

        WordEntity(id = 41507, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "neural", transliteration = "[ˈnʊərəl]", translation = "нейронный",
            definition = "Connected to brain cells or to software that imitates them.",
            definitionNative = "Связанный с клетками мозга или с программой, которая им подражает.",
            example = "Signals travel along neural pathways from the eye to the brain.",
            exampleNative = "Сигналы идут по neural путям от глаза к мозгу.",
            pos = "adjective", semanticGroup = "ai_ml_models",
            fillInBlankDistractors = listOf("digital", "wireless", "mechanical", "industrial", "dental", "financial", "rural", "coastal", "legal", "musical", "commercial", "historical", "floral", "seasonal", "postal", "military", "muddy", "theatrical"),
            quizConflicts = listOf(41508L, 41517L)),

        WordEntity(id = 41508, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "network", transliteration = "[ˈnetwɜːrk]", translation = "сеть",
            definition = "A group of items connected together — like brain cells or computers.",
            definitionNative = "Группа связанных элементов — клеток мозга или машин.",
            example = "All the computers in the office are linked by one fast network.",
            exampleNative = "Все компьютеры в офисе связаны одной быстрой network.",
            pos = "noun", semanticGroup = "ai_ml_models",
            fillInBlankDistractors = listOf("printer", "monitor", "keyboard", "charger", "battery", "folder", "camera", "password", "message", "button", "prediction", "picture", "engine", "car", "lift", "train", "answer", "test"),
            quizConflicts = listOf(41505L, 41507L, 41517L)),

        // ── ai_ml_actions (5) ─────────────────────────────────────────────

        WordEntity(id = 41509, setId = 415, languagePair = "en-ru", rarity = "COMMON",
            original = "learn", transliteration = "[lɜːrn]", translation = "учить, учиться",
            definition = "To get new knowledge or skills by reading, watching or trying.",
            definitionNative = "Получать новые знания или навыки — через чтение, наблюдение или практику.",
            example = "I want to learn French before our trip to Paris.",
            exampleNative = "Я хочу learn французский до нашей поездки в Париж.",
            pos = "verb", semanticGroup = "ai_ml_actions",
            fillInBlankDistractors = listOf("draw", "count", "play", "visit", "drive", "wash", "build", "open", "carry", "cut", "meet", "break", "clean", "paint", "catch", "throw", "fix", "push"),
            quizConflicts = listOf(41510L)),

        WordEntity(id = 41510, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "training", transliteration = "[ˈtreɪnɪŋ]", translation = "обучение, тренировка",
            definition = "The process of teaching a person, an animal or a computer system to do something well.",
            definitionNative = "Занятия, на которых человек, животное или программа осваивают нужные навыки.",
            example = "New bus drivers get two weeks of training before their first trip.",
            exampleNative = "Новые водители автобуса проходят две недели training перед первой поездкой.",
            pos = "noun", semanticGroup = "ai_ml_actions",
            fillInBlankDistractors = listOf("data", "accuracy", "software", "music", "art", "furniture", "bread", "luggage", "clothing", "jewellery", "weather", "electricity", "paper", "sugar", "soap", "hair", "milk"),
            quizConflicts = listOf(41525L, 41509L)),

        WordEntity(id = 41511, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "classify", transliteration = "[ˈklæsɪfaɪ]", translation = "классифицировать",
            definition = "To put items into groups by their type or category.",
            definitionNative = "Раскладывать предметы по группам — по типу или категории.",
            example = "Librarians classify books by subject so readers can find them quickly.",
            exampleNative = "Библиотекари classify книги по темам, чтобы читатели быстро их находили.",
            pos = "verb", semanticGroup = "ai_ml_actions",
            fillInBlankDistractors = listOf("translate", "borrow", "print", "illustrate", "generate", "download", "predict", "sign", "wrap", "weigh", "repair", "recycle", "damage", "burn", "hide", "forget", "invent", "swallow"),
            quizConflicts = listOf(41516L)),

        WordEntity(id = 41512, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "generate", transliteration = "[ˈdʒenəreɪt]", translation = "генерировать, создавать",
            definition = "To create something new, like text, music or pictures.",
            definitionNative = "Выдавать что-то новое — текст, музыку или картинки.",
            example = "Type in a few words, and the program will generate a picture for you.",
            exampleNative = "Введи несколько слов, и программа generate для тебя картинку.",
            pos = "verb", semanticGroup = "ai_ml_actions",
            fillInBlankDistractors = listOf("predict", "answer", "learn", "translate", "teach", "persuade", "interview", "refuse", "ignore", "obey", "invite", "forget", "borrow", "break", "cook", "wear", "wash", "punish")),

        WordEntity(id = 41513, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "prediction", transliteration = "[prɪˈdɪkʃən]", translation = "предсказание, прогноз",
            definition = "A guess about what will happen, based on examples we already have.",
            definitionNative = "Догадка о том, что случится, — по примерам, которые уже есть.",
            example = "Grandad's prediction came true: it snowed on the first day of December.",
            exampleNative = "Дедушкино prediction сбылось: в первый день декабря пошёл снег.",
            pos = "noun", semanticGroup = "ai_ml_actions",
            fillInBlankDistractors = listOf("answer", "question", "opinion", "decision", "explanation", "advice", "complaint", "apology", "memory", "address", "password", "recipe", "hobby", "medicine", "picture", "label", "training"),
            quizConflicts = listOf(41520L)),

        // ── ai_ml_metrics (3) ─────────────────────────────────────────────

        WordEntity(id = 41514, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "accuracy", transliteration = "[ˈækjərəsi]", translation = "точность",
            definition = "How close to the correct result something turns out to be.",
            definitionNative = "Насколько результат близок к правильному значению.",
            example = "The archer is famous for her accuracy: every arrow hits the centre.",
            exampleNative = "Лучница славится своей accuracy: каждая стрела попадает в центр.",
            pos = "noun", semanticGroup = "ai_ml_metrics",
            fillInBlankDistractors = listOf("patience", "honesty", "kindness", "generosity", "politeness", "wisdom", "creativity", "curiosity", "beauty", "humour", "wealth", "laziness", "shyness", "loneliness", "jewellery", "cooking", "singing", "handwriting"),
            quizConflicts = listOf(41525L)),

        WordEntity(id = 41515, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "feature", transliteration = "[ˈfiːtʃər]", translation = "признак, характерная черта",
            definition = "A detail that helps to tell one thing from another, like colour or size.",
            definitionNative = "Деталь, по которой одно отличают от другого, — например, цвет или размер.",
            example = "Size is the main feature that helps the program tell apples from cherries.",
            exampleNative = "Размер — главный feature, который помогает программе отличать яблоки от вишен.",
            pos = "noun", semanticGroup = "ai_ml_metrics",
            fillInBlankDistractors = listOf("mistake", "error", "password", "prompt", "chatbot", "robot", "keyboard", "folder", "button", "printer", "network", "engine", "customer", "teacher", "holiday", "disease", "recipe", "delay"),
            quizConflicts = listOf(41516L, 41501L)),

        WordEntity(id = 41516, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "label", transliteration = "[ˈleɪbl]", translation = "метка, этикетка",
            definition = "A short note on a thing or an example that says what it is.",
            definitionNative = "Короткая подпись на предмете или примере, которая говорит, что это такое.",
            example = "Read the label on the bottle to see how much sugar it contains.",
            exampleNative = "Прочитай label на бутылке, чтобы узнать, сколько в ней сахара.",
            pos = "noun", semanticGroup = "ai_ml_metrics",
            fillInBlankDistractors = listOf("letter", "email", "prompt", "menu", "story", "novel", "poem", "newspaper", "magazine", "map", "diary", "calendar", "password", "ticket", "contract", "chapter", "timetable", "postcard"),
            quizConflicts = listOf(41515L, 41503L, 41511L)),

        // ── ai_ml_interaction (4) ─────────────────────────────────────────

        WordEntity(id = 41517, setId = 415, languagePair = "en-ru", rarity = "COMMON",
            original = "AI", transliteration = "[eɪ aɪ]", translation = "искусственный интеллект (ИИ)",
            definition = "Technology that lets computers do tasks that usually need human thinking.",
            definitionNative = "Технология, благодаря которой компьютер решает задачи, где обычно нужен человеческий ум.",
            example = "In many films, AI becomes smarter than people and takes control.",
            exampleNative = "Во многих фильмах AI становится умнее людей и берёт власть в свои руки.",
            pos = "noun", semanticGroup = "ai_ml_interaction",
            fillInBlankDistractors = listOf("data", "electricity", "music", "water", "furniture", "money", "food", "weather", "homework", "traffic", "medicine", "art", "sport", "sugar", "paper", "history", "coffee", "bread"),
            quizConflicts = listOf(41505L, 41506L, 41507L, 41508L, 41518L, 41521L, 41522L, 41523L)),

        WordEntity(id = 41518, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "chatbot", transliteration = "[ˈtʃætbɒt]", translation = "чат-бот",
            definition = "A program that talks with people through short text messages.",
            definitionNative = "Программа, которая общается с людьми короткими текстовыми сообщениями.",
            example = "The shop's chatbot answers customers' messages at night, when all the staff are asleep.",
            exampleNative = "Ночью, когда все сотрудники спят, chatbot магазина отвечает на сообщения покупателей.",
            pos = "noun", semanticGroup = "ai_ml_interaction",
            fillInBlankDistractors = listOf("printer", "keyboard", "password", "label", "prompt", "camera", "calculator", "scanner", "screen", "fridge", "freezer", "window", "door", "lamp", "shelf", "sign", "basket", "trolley"),
            quizConflicts = listOf(41505L, 41506L, 41523L, 41517L)),

        WordEntity(id = 41519, setId = 415, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "prompt", transliteration = "[prɒmpt]", translation = "промпт, запрос",
            definition = "The text or question you write to a chatbot to get a reply.",
            definitionNative = "Текст, который пишут чат-боту, чтобы он что-то сделал или ответил.",
            example = "The chatbot misunderstood me, so I wrote a longer prompt with more details.",
            exampleNative = "Чат-бот меня не понял, поэтому я написал более длинный prompt с подробностями.",
            pos = "noun", semanticGroup = "ai_ml_interaction",
            fillInBlankDistractors = listOf("password", "label", "prediction", "headline", "contract", "receipt", "recipe", "menu", "novel", "poem", "song", "diary", "calendar", "timetable", "postcard", "cheque", "alphabet"),
            quizConflicts = listOf(41520L, 41503L)),

        WordEntity(id = 41520, setId = 415, languagePair = "en-ru", rarity = "COMMON",
            original = "answer", transliteration = "[ˈɑːnsər]", translation = "ответ",
            definition = "The reply someone gives to a question or problem.",
            definitionNative = "То, что говорят или пишут, когда задан вопрос.",
            example = "The teacher asked a question, but nobody knew the answer.",
            exampleNative = "Учитель задал вопрос, но никто не знал answer.",
            pos = "noun", semanticGroup = "ai_ml_interaction",
            quizConflicts = listOf(41513L, 41519L),
            fillInBlankDistractors = listOf("exam", "notebook", "picture", "pencil", "desk", "school", "computer", "robot", "machine", "window", "chair", "door", "bag", "weather", "break")),

        // ── ai_ml_systems (5) ─────────────────────────────────────────────

        WordEntity(id = 41521, setId = 415, languagePair = "en-ru", rarity = "COMMON",
            original = "smart", transliteration = "[smɑːrt]", translation = "умный",
            definition = "Able to think and solve problems quickly, like a clever person.",
            definitionNative = "Способный быстро думать и решать задачи — как сообразительный человек.",
            example = "Our dog is so smart that it can open doors by itself.",
            exampleNative = "Наша собака такая smart, что может сама открывать двери.",
            pos = "adjective", semanticGroup = "ai_ml_systems",
            fillInBlankDistractors = listOf("lazy", "slow", "shy", "quiet", "boring", "afraid", "weak", "tired", "sleepy", "sad", "ill", "old", "fat", "dirty", "wet", "cold", "ugly", "cheap"),
            quizConflicts = listOf(41517L)),

        WordEntity(id = 41522, setId = 415, languagePair = "en-ru", rarity = "COMMON",
            original = "computer", transliteration = "[kəmˈpjuːtər]", translation = "компьютер",
            definition = "An electronic device that runs programs and stores files.",
            definitionNative = "Электронное устройство, которое запускает программы и хранит файлы.",
            example = "My computer is slow: it takes ten minutes to open a file.",
            exampleNative = "Мой computer медленный: он открывает файл десять минут.",
            pos = "noun", semanticGroup = "ai_ml_systems",
            fillInBlankDistractors = listOf("radio", "clock", "lamp", "fridge", "kettle", "oven", "shower", "car", "bike", "sofa", "kitchen", "garden", "window", "desk", "umbrella", "picture", "bag", "piano"),
            quizConflicts = listOf(41505L, 41523L, 41524L, 41517L)),

        WordEntity(id = 41523, setId = 415, languagePair = "en-ru", rarity = "COMMON",
            original = "robot", transliteration = "[ˈroʊbɒt]", translation = "робот",
            definition = "A device built to do work like a person, often automatic.",
            definitionNative = "Устройство, которое делает работу за человека — обычно автоматически.",
            example = "This robot paints cars all night and never gets tired.",
            exampleNative = "Этот robot всю ночь красит машины и никогда не устаёт.",
            pos = "noun", semanticGroup = "ai_ml_systems",
            fillInBlankDistractors = listOf("lorry", "engine", "wheel", "train", "bus", "camera", "phone", "network", "brush", "picture", "number", "word", "lamp", "window", "door", "key", "chair", "bottle"),
            quizConflicts = listOf(41522L, 41524L, 41517L, 41518L)),

        WordEntity(id = 41524, setId = 415, languagePair = "en-ru", rarity = "COMMON",
            original = "machine", transliteration = "[məˈʃiːn]", translation = "машина, автомат",
            definition = "A device with moving parts that helps people do work.",
            definitionNative = "Устройство с движущимися частями, помогающее людям выполнять работу.",
            example = "A machine at the station sells tickets and gives change.",
            exampleNative = "На вокзале machine продаёт билеты и даёт сдачу.",
            pos = "noun", semanticGroup = "ai_ml_systems",
            fillInBlankDistractors = listOf("train", "platform", "bench", "seat", "sign", "clock", "poster", "map", "suitcase", "bag", "door", "wall", "lamp", "picture", "number", "word", "tree", "chair"),
            quizConflicts = listOf(41522L, 41523L)),

        WordEntity(id = 41525, setId = 415, languagePair = "en-ru", rarity = "COMMON",
            original = "test", transliteration = "[test]", translation = "тест, проверка",
            definition = "A short check of what you know or of how well something works.",
            definitionNative = "Короткое испытание: что ты знаешь или хорошо ли что-то работает.",
            example = "We have a maths test tomorrow, so I must study tonight.",
            exampleNative = "Завтра у нас test по математике, поэтому вечером мне надо заниматься.",
            pos = "noun", semanticGroup = "ai_ml_systems",
            quizConflicts = listOf(41514L, 41510L),
            fillInBlankDistractors = listOf("book", "notebook", "answer", "word", "number", "picture", "page", "pencil", "desk", "classroom", "school", "computer", "robot", "machine", "key", "bag", "door")),
    )
}
