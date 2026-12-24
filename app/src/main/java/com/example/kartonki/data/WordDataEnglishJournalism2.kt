package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Journalism (set 305, level 1).
 *
 * Set 305: Журналистика: основы (L1) — базовая лексика A1-B1 про газеты,
 * репортёров, телевидение, интервью, блоги и пресс-релизы.
 * Распределение редкости для L1 (основы): 10 COMMON + 15 UNCOMMON —
 * строго два смежных уровня по шкале валидатора.
 *
 * Существующие соседи по теме «Журналистика»:
 *  - Set 33 — UNCOMMON лексика (commentary, headline, editor, source, ...).
 *  - Set 51 — RARE лексика (broadcast, media, bias, censorship, ...).
 * Слова из этих наборов не дублируются здесь.
 */
object WordDataEnglishJournalism2 {

    val sets = listOf(
        WordSetEntity(
            id = 305,
            name = "Журналистика",
            description = "Основы: газета, журналист, новости, интервью",
            orderIndex = 125,
            languagePair = "en-ru",
            topic = "Журналистика",
            level = 1,
        ),
    )

    val words = listOf(

        // ── Set 305 — Журналистика: основы ─────────────────────────────────────

        // COMMON — press_content_text (что публикуют: новости, истории, интервью)
        WordEntity(
            id = 30501, original = "news", transliteration = "[nuz]", translation = "новости",
            rarity = "COMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_content_text",
            definition = "Reports about recent events — what happened today at home or abroad.",
            example = "We watch the news at seven to learn what happened today.",
            definitionNative = "Сведения о свежих событиях — что случилось сегодня в стране и мире.",
            exampleNative = "Мы смотрим news в семь, чтобы узнать, что произошло сегодня.",
         fillInBlankExclusions = listOf(30502L, 30503L, 30506L, 30507L, 30518L, 30519L, 30520L),
            fillInBlankDistractors = listOf("film", "cartoon", "comedy", "advert", "concert", "play", "ballet", "magazine", "camera", "circus", "sunset", "stars", "fireworks", "rain", "snow", "birds"),
            quizConflicts = listOf(30502L, 30506L, 30507L, 30510L, 30512L, 30520L)),
        WordEntity(
            id = 30502, original = "story", transliteration = "[ˈstɔri]", translation = "сюжет, материал (в СМИ)",
            rarity = "COMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_content_text",
            definition = "A single piece of news — one event written or filmed in detail.",
            example = "The paper printed a long story about a brave little dog.",
            definitionNative = "Отдельная новость — одно событие, описанное подробно в СМИ.",
            exampleNative = "Газета напечатала длинный story о храброй маленькой собаке.",
         fillInBlankExclusions = listOf(30501L, 30503L, 30508L, 30518L, 30519L, 30520L),
            fillInBlankDistractors = listOf("reader", "writer", "reporter", "camera", "radio", "microphone", "deadline", "price", "road", "street", "holiday", "menu", "river", "ticket", "shelf", "pencil"),
            quizConflicts = listOf(30501L, 30503L, 30518L, 30519L, 30520L, 30525L)),
        WordEntity(
            id = 30503, original = "interview", transliteration = "[ˈɪntərvˌju]", translation = "интервью",
            rarity = "COMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_content_text",
            definition = "A meeting where someone asks a guest questions to publish the answers.",
            example = "In the interview, the singer answered ten questions about her life.",
            definitionNative = "Беседа с гостем для печати или эфира — вопросы и его ответы.",
            exampleNative = "В interview певица ответила на десять вопросов о своей жизни.",
         fillInBlankExclusions = listOf(30501L, 30502L, 30518L, 30519L, 30520L),
            fillInBlankDistractors = listOf("photo", "title", "camera", "cover", "microphone", "picture", "deadline", "weather forecast", "menu", "map", "mirror", "recipe", "dictionary", "calendar", "painting", "ticket", "timetable"),
            quizConflicts = listOf(30502L)),

        // COMMON — press_people (кто пишет/читает)
        WordEntity(
            id = 30504, original = "writer", transliteration = "[ˈraɪtər]", translation = "автор, писатель",
            rarity = "COMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_people",
            definition = "A person who puts words on paper or a screen for other people to see.",
            example = "My favourite writer is Agatha Christie: I love her detective novels.",
            definitionNative = "Человек, который сочиняет тексты — статьи, книги, заметки для публики.",
            exampleNative = "Мой любимый writer — Агата Кристи: я обожаю её детективные романы.",
         fillInBlankExclusions = listOf(30505L, 30514L, 30521L, 30522L),
            fillInBlankDistractors = listOf("reader", "reporter", "anchor", "blogger", "photographer", "singer", "actress", "painter", "dancer", "teacher", "doctor", "swimmer", "cook", "nurse", "waitress", "scientist", "runner"),
            quizConflicts = listOf(30521L, 30514L, 30522L)),
        WordEntity(
            id = 30505, original = "reader", transliteration = "[ˈridər]", translation = "читатель",
            rarity = "COMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_people",
            definition = "A person who looks through a book, paper or screen to learn something.",
            example = "She is a fast reader and finishes two books a week.",
            definitionNative = "Человек, который знакомится с текстом — газетой, книгой или сайтом.",
            exampleNative = "Она быстрый reader и заканчивает две книги в неделю.",
         fillInBlankExclusions = listOf(30504L, 30514L, 30521L, 30522L),
            fillInBlankDistractors = listOf("reporter", "photographer", "singer", "dancer", "painter", "player", "driver", "runner", "swimmer", "cook", "cyclist", "waiter", "skier", "farmer", "baker", "cleaner", "tennis player"),
            quizConflicts = listOf(30521L)),

        // COMMON — press_broadcast (эфир: ТВ, радио)
        WordEntity(
            id = 30506, original = "TV", transliteration = "[ˌtiˈvi]", translation = "телевизор, телевидение",
            rarity = "COMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_broadcast",
            definition = "A device with a screen for watching films, programmes and live news.",
            example = "Our new TV has a big screen, so films look great.",
            definitionNative = "Устройство с экраном — показывает передачи, фильмы и прямые эфиры.",
            exampleNative = "У нашего нового TV большой экран, поэтому фильмы выглядят отлично.",
         fillInBlankExclusions = listOf(30507L, 30517L),
            fillInBlankDistractors = listOf("radio", "newspaper", "magazine", "microphone", "book", "clock", "lamp", "sofa", "fridge", "kettle", "garden", "kitchen", "bike", "table", "chair", "cooker"),
            quizConflicts = listOf(30507L, 30501L)),
        WordEntity(
            id = 30507, original = "radio", transliteration = "[ˈreɪdiˌoʊ]", translation = "радио",
            rarity = "COMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_broadcast",
            definition = "A small box that plays sound — music, talk shows and live news.",
            example = "In the car, we listen to songs on the radio.",
            definitionNative = "Коробочка с динамиком — передаёт звук, музыку, разговоры, эфир.",
            exampleNative = "В машине мы слушаем песни по radio.",
         fillInBlankExclusions = listOf(30501L, 30502L, 30503L, 30506L, 30517L),
            fillInBlankDistractors = listOf("newspaper", "magazine", "camera", "photo", "front page", "cover", "poster", "map", "ticket", "calendar", "postcard", "mirror", "shelf", "keyboard", "timetable", "menu", "stamp"),
            quizConflicts = listOf(30506L, 30517L, 30501L)),

        // COMMON — press_visual (визуальная часть: фото, страница)
        WordEntity(
            id = 30508, original = "photo", transliteration = "[ˈfoʊˌtoʊ]", translation = "фотография",
            rarity = "COMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_visual",
            definition = "A picture taken with a camera — it shows a moment exactly as it was.",
            example = "This old photo shows my grandparents on their wedding day.",
            definitionNative = "Снимок, сделанный камерой — точно показывает один миг жизни.",
            exampleNative = "На этой старой photo — мои бабушка и дедушка в день их свадьбы.",
         fillInBlankExclusions = listOf(30502L, 30515L, 30516L),
            quizConflicts = listOf(30515L, 30516L),
            fillInBlankDistractors = listOf("radio", "microphone", "map", "dictionary", "notebook", "menu", "ticket", "clock", "recipe", "song", "lamp", "bottle", "key", "coat", "suitcase", "umbrella")),
        WordEntity(
            id = 30509, original = "page", transliteration = "[peɪʤ]", translation = "страница",
            rarity = "COMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_visual",
            definition = "One side of a sheet in a book or paper — you turn it to see the next.",
            example = "Turn the page and read what happens next in the story.",
            definitionNative = "Одна сторона листа в книге или газете — её перелистывают дальше.",
            exampleNative = "Переверни page и прочитай, что дальше происходит в истории.",
         fillInBlankExclusions = listOf(30502L, 30508L, 30515L, 30516L, 30523L, 30524L),
            fillInBlankDistractors = listOf("writer", "reader", "camera", "radio", "microphone", "pen", "map", "key", "wheel", "handle", "cake", "door", "chair", "lamp", "bottle", "plate", "tap"),
            quizConflicts = listOf(30523L, 30516L)),

        // COMMON — press_outlet (где публикуется: газета)
        WordEntity(
            id = 30510, original = "newspaper", transliteration = "[ˈnuzˌpeɪpər]", translation = "газета",
            rarity = "COMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_outlet",
            definition = "Large folded sheets with daily stories, sold at the corner shop.",
            example = "My grandfather reads a newspaper with his coffee every morning.",
            definitionNative = "Большой сложенный лист с ежедневными материалами — продают в киоске.",
            exampleNative = "Мой дедушка каждое утро читает newspaper за чашкой кофе.",
         fillInBlankExclusions = listOf(30511L, 30512L, 30513L, 30525L),
            fillInBlankDistractors = listOf("radio", "camera", "microphone", "photo", "writer", "reporter", "reader", "film", "picture", "deadline", "song", "clock", "sandwich", "lamp", "spoon", "painting", "piano"),
            quizConflicts = listOf(30501L, 30511L, 30512L, 30513L, 30523L, 30524L)),

        // UNCOMMON — press_outlet (магазины, периодика)
        WordEntity(
            id = 30511, original = "magazine", transliteration = "[ˌmæɡəˈzin]", translation = "журнал",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_outlet",
            definition = "A thin book with glossy covers — it comes out each month or week.",
            example = "This fashion magazine comes out once a month and has glossy pages.",
            definitionNative = "Тонкая книжка с глянцевой обложкой — выходит раз в месяц или неделю.",
            exampleNative = "Этот модный magazine выходит раз в месяц, и у него глянцевые страницы.",
         fillInBlankExclusions = listOf(30502L, 30510L, 30512L, 30513L, 30519L, 30524L, 30525L),
            fillInBlankDistractors = listOf("interview", "programme", "channel", "reporter", "blogger", "photo", "press release", "front page", "headline", "radio", "camera", "microphone", "video", "show", "designer", "shop", "dress"),
            quizConflicts = listOf(30512L, 30513L, 30524L, 30510L)),
        WordEntity(
            id = 30512, original = "daily", transliteration = "[ˈdeɪli]", translation = "ежедневная газета",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_outlet",
            definition = "A paper that comes out every morning with the freshest stories.",
            example = "This popular daily comes out every morning except Sunday.",
            definitionNative = "Издание, которое выходит каждое утро и рассказывает о самом свежем.",
            exampleNative = "Эта популярная daily выходит каждое утро, кроме воскресенья.",
         fillInBlankExclusions = listOf(30510L, 30511L, 30513L, 30524L, 30525L),
            fillInBlankDistractors = listOf("weekly", "photo", "title", "cover", "deadline", "camera", "microphone", "poster", "novel", "dictionary", "guidebook", "calendar", "album", "textbook", "comedy", "atlas", "cookbook"),
            quizConflicts = listOf(30501L, 30510L, 30511L, 30513L, 30524L)),
        WordEntity(
            id = 30513, original = "weekly", transliteration = "[ˈwikli]", translation = "еженедельник",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_outlet",
            definition = "A paper or magazine that comes out once every seven days.",
            example = "He waits seven days for each new issue of his favourite business weekly.",
            definitionNative = "Издание, выходящее раз в семь дней — обычно крупный выпуск.",
            exampleNative = "Каждого нового номера любимого делового weekly он ждёт семь дней.",
         fillInBlankExclusions = listOf(30510L, 30511L, 30512L, 30519L, 30524L, 30525L),
            fillInBlankDistractors = listOf("daily", "interview", "deadline", "photo", "email", "camera", "meeting", "trip", "lunch", "suit", "card", "partner", "plan", "phone", "course", "office"),
            quizConflicts = listOf(30512L, 30524L, 30510L, 30511L)),

        // UNCOMMON — press_people (репортёр)
        WordEntity(
            id = 30514, original = "reporter", transliteration = "[rɪˈpɔrtər]", translation = "репортёр, корреспондент",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_people",
            definition = "A person who goes out, asks questions and writes about what happened.",
            example = "The newspaper sent a reporter to the flooded village to write about the damage.",
            definitionNative = "Сотрудник СМИ — выезжает на место, собирает факты и пишет материал.",
            exampleNative = "Газета отправила reporter в затопленную деревню написать об ущербе.",
         fillInBlankExclusions = listOf(30504L, 30505L, 30522L),
            fillInBlankDistractors = listOf("reader", "microphone", "camera", "pilot", "singer", "lawyer", "judge", "doctor", "plumber", "farmer", "dentist", "waiter", "tourist", "hairdresser", "nurse", "baker", "gardener"),
            quizConflicts = listOf(30504L, 30521L, 30522L)),

        // UNCOMMON — press_visual (камера, обложка)
        WordEntity(
            id = 30515, original = "camera", transliteration = "[ˈkæmərə]", translation = "камера, фотоаппарат",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_visual",
            definition = "A small box with a lens — you press a button and it saves a picture.",
            example = "Press this button on the camera to take a photo of us.",
            definitionNative = "Прибор с объективом — нажимаешь кнопку и сохраняешь изображение.",
            exampleNative = "Нажми эту кнопку на camera, чтобы сфотографировать нас.",
         fillInBlankExclusions = listOf(30508L, 30509L, 30516L, 30517L, 30523L),
            quizConflicts = listOf(30508L),
            fillInBlankDistractors = listOf("microphone", "radio", "newspaper", "magazine", "blog", "page", "printer", "dictionary", "bag", "cupboard", "box", "fridge", "garden", "cup", "oven", "drawer")),
        WordEntity(
            id = 30516, original = "cover", transliteration = "[ˈkəvər]", translation = "обложка",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_visual",
            definition = "The front outside part of a magazine — it shows a big picture and the title.",
            example = "The magazine has a photo of a famous actress on the cover.",
            definitionNative = "Внешняя лицевая сторона журнала — с крупным изображением и названием издания.",
            exampleNative = "На cover журнала — фотография известной актрисы.",
         fillInBlankExclusions = listOf(30508L, 30509L, 30515L, 30523L),
            fillInBlankDistractors = listOf("microphone", "radio", "camera", "deadline", "interview", "reporter", "reader", "ticket", "keyboard", "floor", "roof", "ceiling", "bottle", "desk", "shelf", "menu", "fridge"),
            quizConflicts = listOf(30523L, 30508L, 30509L, 30518L)),

        // UNCOMMON — press_broadcast (микрофон)
        WordEntity(
            id = 30517, original = "microphone", transliteration = "[ˈmaɪkrəˌfoʊn]", translation = "микрофон",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_broadcast",
            definition = "A small object you speak into so many people can hear your voice.",
            example = "Please speak into the microphone so people at the back can hear you.",
            definitionNative = "Небольшой предмет — говоришь в него, и голос слышат многие.",
            exampleNative = "Пожалуйста, говорите в microphone, чтобы люди сзади вас слышали.",
         fillInBlankExclusions = listOf(30506L, 30507L, 30508L, 30515L),
            quizConflicts = listOf(30507L),
            fillInBlankDistractors = listOf("newspaper", "magazine", "page", "photo", "keyboard", "screen", "printer", "blog", "mirror", "cup", "notebook", "lamp", "calendar", "bottle", "envelope", "drawer")),

        // UNCOMMON — press_content_text (название материала)
        WordEntity(
            id = 30518, original = "title", transliteration = "[ˈtaɪtəl]", translation = "название, заголовок",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_content_text",
            definition = "The short name at the top that tells you what a piece is about.",
            example = "The article was good, but its title was too long: fourteen words!",
            definitionNative = "Короткое имя сверху — сразу говорит, о чём пойдёт речь в тексте.",
            exampleNative = "Статья была хорошая, но её title оказалось слишком длинным: четырнадцать слов!",
         fillInBlankExclusions = listOf(30501L, 30502L, 30503L, 30519L, 30520L),
            fillInBlankDistractors = listOf("writer", "reader", "photo", "cover", "deadline", "reporter", "blogger", "camera", "microphone", "newspaper", "magazine", "radio", "price", "colour", "printer", "date", "map"),
            quizConflicts = listOf(30523L, 30516L, 30502L)),

        // UNCOMMON — press_content_text (блог и пресс-релиз — новые форматы материала)
        WordEntity(
            id = 30519, original = "blog", transliteration = "[blɑg]", translation = "блог",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_content_text",
            definition = "A personal site with short notes that the author adds every few days.",
            example = "Every week she writes a new post for her travel blog.",
            definitionNative = "Личный сайт с короткими заметками — автор добавляет их раз в несколько дней.",
            exampleNative = "Каждую неделю она пишет новый пост для своего blog о путешествиях.",
         fillInBlankExclusions = listOf(30501L, 30502L, 30503L, 30511L, 30513L, 30518L, 30520L),
            quizConflicts = listOf(30522L, 30502L),
            fillInBlankDistractors = listOf("camera", "photo", "radio", "microphone", "map", "ticket", "plan", "card", "bag", "bottle", "pillow", "adapter", "iron", "mug", "visa", "kit")),
        WordEntity(
            id = 30520, original = "press release", transliteration = "[prɛs rɪˈlis]", translation = "пресс-релиз",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_content_text",
            definition = "A short paper a company sends to all reporters to share official news.",
            example = "The company sent a press release to all newspapers about its new phone.",
            definitionNative = "Короткий документ — фирма рассылает его репортёрам, чтобы сообщить новость.",
            exampleNative = "Компания разослала всем газетам press release о своём новом телефоне.",
         fillInBlankExclusions = listOf(30501L, 30502L, 30518L, 30519L),
            fillInBlankDistractors = listOf("front page", "deadline", "camera", "microphone", "reader", "radio", "blog", "cover", "weather forecast", "phone bill", "shopping list", "birthday card", "love letter", "receipt", "timetable", "recipe", "boarding pass"),
            quizConflicts = listOf(30501L, 30502L)),

        // UNCOMMON — press_people (ведущий новостей и автор блога)
        WordEntity(
            id = 30521, original = "anchor", transliteration = "[ˈæŋkər]", translation = "ведущий новостей",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_people",
            definition = "The main person who reads stories from a desk in a TV studio.",
            example = "From her studio desk, the anchor reads the evening news to millions of viewers.",
            definitionNative = "Человек, который читает сюжеты за столом студии в прямом эфире.",
            exampleNative = "За столом в студии anchor читает вечерние новости миллионам зрителей.",
         fillInBlankExclusions = listOf(30504L, 30505L, 30514L, 30522L),
            quizConflicts = listOf(30504L, 30505L, 30514L),
            fillInBlankDistractors = listOf("viewer", "photographer", "designer", "singer", "cleaner", "secretary", "librarian", "nurse", "cook", "teacher", "dancer", "painter", "driver", "tourist", "goalkeeper", "waiter", "plumber")),
        WordEntity(
            id = 30522, original = "blogger", transliteration = "[ˈblɑɡər]", translation = "блогер",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_people",
            definition = "A person who writes short online notes for people who follow their site.",
            example = "To become a blogger, you just need a website and something to write about.",
            definitionNative = "Человек, который пишет короткие заметки в сети для своих читателей.",
            exampleNative = "Чтобы стать blogger, нужны только сайт и тема, о которой писать.",
         fillInBlankExclusions = listOf(30504L, 30505L, 30514L, 30521L),
            fillInBlankDistractors = listOf("cameraman", "singer", "dancer", "designer", "model", "lawyer", "judge", "pilot", "surgeon", "nurse", "dentist", "plumber", "farmer", "hairdresser", "mechanic", "bus driver", "police officer"),
            quizConflicts = listOf(30504L, 30514L, 30519L)),

        // UNCOMMON — press_visual (первая полоса — главное визуальное место)
        WordEntity(
            id = 30523, original = "front page", transliteration = "[frʌnt peɪʤ]", translation = "первая полоса",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_visual",
            definition = "The first sheet of a paper where the biggest story of the day goes.",
            example = "The newspaper always puts its biggest story on the front page.",
            definitionNative = "Место в газете, где печатают самую важную новость дня.",
            exampleNative = "Свой самый важный сюжет газета всегда помещает на front page.",
         fillInBlankExclusions = listOf(30508L, 30509L, 30515L, 30516L),
            fillInBlankDistractors = listOf("weather forecast", "crossword", "phone book", "price list", "shopping list", "microphone", "camera", "deadline", "birthday card", "business card", "train ticket", "bookshelf", "coffee table", "bus stop", "side street", "kitchen wall"),
            quizConflicts = listOf(30510L, 30516L, 30509L, 30518L)),

        // UNCOMMON — press_outlet (выпуск и срок сдачи — цикл публикации)
        WordEntity(
            id = 30524, original = "edition", transliteration = "[ɪˈdɪʃən]", translation = "выпуск (номер)",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_outlet",
            definition = "One run of a paper or magazine — all copies printed on the same day.",
            example = "The evening edition of the paper was already sold out by six o'clock.",
            definitionNative = "Один тираж газеты или журнала — экземпляры одной даты печати.",
            exampleNative = "Вечерний edition газеты был полностью распродан уже к шести часам.",
         fillInBlankExclusions = listOf(30510L, 30511L, 30512L, 30513L, 30525L),
            fillInBlankDistractors = listOf("reader", "reporter", "writer", "anchor", "interview", "photo", "title", "deadline", "camera", "microphone", "programme", "concert", "dress", "meal", "walk", "class", "shift"),
            quizConflicts = listOf(30512L, 30513L, 30510L, 30511L)),
        WordEntity(
            id = 30525, original = "deadline", transliteration = "[ˈdɛˌdlaɪn]", translation = "срок сдачи материала",
            rarity = "UNCOMMON", setId = 305, languagePair = "en-ru", pos = "noun",
            semanticGroup = "press_outlet",
            definition = "The last hour to hand in a story — after that, the paper goes to print.",
            example = "The editor gave me a tight deadline: the article must be ready by noon.",
            definitionNative = "Крайний час, когда текст ещё примут: потом газету уже печатают.",
            exampleNative = "Редактор дал мне жёсткий deadline: статья должна быть готова к полудню.",
         fillInBlankExclusions = listOf(30510L, 30511L, 30512L, 30513L, 30524L),
            fillInBlankDistractors = listOf("title", "cover", "photo", "headline", "reader", "interview", "camera", "microphone", "magazine", "phone call", "hug", "jacket", "shirt", "belt", "handshake", "ticket", "knot"),
            quizConflicts = listOf(30502L)),
    )
}
