package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Кино и сериалы (L1, COMMON+UNCOMMON).
 *
 * Set 395: «Кино и сериалы» — основы.
 *          Базовая лексика A1-A2 о фильмах, сериалах, жанрах и просмотре.
 *          Слова, которые встречаются на афишах кинотеатра, в меню стриминга
 *          и в обычных разговорах «что вчера посмотрел».
 *
 * Тема пересекается с тремя уже существующими наборами: set 23 «Искусство»
 * (где живут scene, character, director, plot, composer, critic, stage), set 33
 * «Развлечения и досуг» (где живут review, editor, documentary, episode,
 * streaming) и set 206 «Cinema» в WordDataEnglishExpanded (film, actor, cinema,
 * blockbuster, comedy, sequel, premiere, screenplay, trailer, preview, subtitles,
 * cliffhanger, seat, cast, credits, box office). А также set 351-353
 * «Развлечения» (drama, thriller, sitcom, prequel, soundtrack, finale, fandom,
 * binge-watch, spoiler, antihero) и культурные/праздничные сеты (movie, cartoon).
 * Поэтому все 25 слов этого сета не пересекаются с существующими английскими
 * словами в базе (проверено grep'ом по `original = "..."`). Пришлось обойти
 * базовые лексемы (movie, film, actor, theater, ticket, screen, watch, scene,
 * episode, drama, comedy, thriller, action, hero, director, plot, character)
 * и взять смежные понятия того же уровня — flick, movie theater, watchlist,
 * horror, fantasy, western, actress, villain, series, rating, opener, dubbed,
 * remake и т.д.
 *
 * Распределение редкости: 18 COMMON + 7 UNCOMMON — два смежных уровня (A1 + A2).
 *
 * SemanticGroups (5 × 5):
 *   cinema_l1_basic     — flick, TV, movie night, movie theater, watchlist
 *   cinema_l1_genres    — horror, romance, fantasy, sci-fi, western
 *   cinema_l1_people    — actress, villain, good guy, fan, filmmaker
 *   cinema_l1_watching  — series, rating, recommend, opener, ending
 *   cinema_l1_streaming — remote, audio, dubbed, reboot, remake
 *
 * Word IDs: setId × 100 + position (39501..39525).
 *
 * isFillInBlankSafe = false на всех словах. fillInBlankExclusions пустые —
 * заполнятся через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishCinemaL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 395,
            languagePair = "en-ru",
            orderIndex = 395,
            name = "Кино и сериалы",
            description = "Фильмы, сериалы, жанры и базовый просмотр",
            topic = "Кино и сериалы",
            level = 1,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 395 — Кино и сериалы: основы (L1, COMMON+UNCOMMON)           ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── cinema_l1_basic (5) ───────────────────────────────────────────

        WordEntity(id = 39501, setId = 395, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "flick", transliteration = "[flɪk]", translation = "киношка, фильм (разг.)",
            definition = "An informal word for a film, often used for something fun and light.",
            definitionNative = "Неформальное название картины, которую смотрят на экране, — обычно лёгкой и развлекательной.",
            example = "We watched a ninety-minute action flick at the cinema.",
            exampleNative = "Мы посмотрели в кинотеатре девяностоминутный остросюжетный flick.",
            pos = "noun", semanticGroup = "cinema_l1_basic", fillInBlankExclusions = listOf(39502L, 39503L, 39504L, 39505L, 39506L, 39507L, 39508L, 39509L, 39510L, 39516L, 39524L, 39525L),
            fillInBlankDistractors = listOf("ticket", "poster", "script", "screen", "actor", "seat", "camera", "studio", "costume", "director", "stage", "microphone", "subtitle", "projector", "album", "magazine", "critic"),
            quizConflicts = listOf(39524L, 39525L, 39506L, 39507L, 39508L, 39509L, 39510L, 39516L)),

        WordEntity(id = 39502, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "TV", transliteration = "[ˌtiˈvi]", translation = "телевизор",
            definition = "The screen in your living room for watching programmes, news and films.",
            definitionNative = "Ящик в комнате, на котором показывают передачи и фильмы.",
            example = "We watched the football match on our new TV.",
            exampleNative = "Мы смотрели футбольный матч по нашему новому TV.",
            pos = "noun", semanticGroup = "cinema_l1_basic", fillInBlankExclusions = listOf(39501L, 39503L, 39504L, 39505L),
            fillInBlankDistractors = listOf("fridge", "lamp", "radio", "oven", "kettle", "mirror", "clock", "printer", "doorbell", "toaster", "microwave", "calculator", "piano", "washing machine", "bookshelf", "hairdryer", "heater"),
            quizConflicts = listOf(39516L)),

        WordEntity(id = 39503, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "movie night", transliteration = "[ˈmuvi naɪt]", translation = "киновечер",
            definition = "An evening at home when friends or family watch films together.",
            definitionNative = "Когда семья или друзья собираются дома и вместе смотрят фильмы.",
            example = "Friday is movie night: we make popcorn and watch a film.",
            exampleNative = "Пятница — это movie night: мы делаем попкорн и смотрим фильм.",
            pos = "noun", semanticGroup = "cinema_l1_basic", fillInBlankExclusions = listOf(39501L, 39502L, 39504L, 39505L, 39506L),
            fillInBlankDistractors = listOf("quiz night", "games night", "sports day", "exam day", "shopping day", "laundry day", "cleaning day", "market day", "bath night", "karaoke night", "poker night", "moving day", "bin day", "curry night", "choir practice", "football practice", "swimming practice"),
            quizConflicts = listOf(39504L)),

        WordEntity(id = 39504, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "movie theater", transliteration = "[ˈmuvi ˈθiətər]", translation = "кинотеатр",
            definition = "A big public place with many seats and a huge screen for new films.",
            definitionNative = "Большой зал с рядами кресел и огромным экраном, куда ходят на новые фильмы.",
            example = "The new movie theater has ten screens and sells popcorn.",
            exampleNative = "В новом movie theater десять экранов, и там продают попкорн.",
            pos = "noun", semanticGroup = "cinema_l1_basic", fillInBlankExclusions = listOf(39501L, 39502L, 39503L, 39505L),
            fillInBlankDistractors = listOf("train station", "swimming pool", "car park", "petrol station", "bus stop", "post office", "police station", "football pitch", "fire station", "language school", "art gallery", "hair salon", "phone shop", "shoe shop", "fish market", "dental clinic", "tennis court"),
            quizConflicts = listOf(39503L)),

        WordEntity(id = 39505, setId = 395, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "watchlist", transliteration = "[ˈwɑʧˌlɪst]", translation = "список для просмотра",
            definition = "The films and shows you have saved to see later.",
            definitionNative = "Фильмы и сериалы, которые ты отметил, чтобы увидеть их позже.",
            example = "I added the new drama to my watchlist so I won't forget to see it.",
            exampleNative = "Я добавил новую драму в свой watchlist, чтобы не забыть её посмотреть.",
            pos = "noun", semanticGroup = "cinema_l1_basic", fillInBlankExclusions = listOf(39501L, 39502L, 39503L, 39504L),
            fillInBlankDistractors = listOf("password", "inbox", "remote", "keyboard", "popcorn", "soundtrack", "ringtone", "wallet", "lunchbox", "microphone", "username", "webcam", "autograph", "costume", "headset", "credit card", "trailer")),

        // ── cinema_l1_genres (5) ──────────────────────────────────────────

        WordEntity(id = 39506, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "horror", transliteration = "[ˈhɔrər]", translation = "ужасы",
            definition = "A type of film that tries to scare you with monsters or ghosts.",
            definitionNative = "Жанр фильма, который старается напугать монстрами или привидениями.",
            example = "I never watch horror at night: ghosts and monsters scare me.",
            exampleNative = "Я никогда не смотрю horror на ночь: меня пугают призраки и монстры.",
            pos = "noun", semanticGroup = "cinema_l1_genres", fillInBlankExclusions = listOf(39502L, 39507L, 39508L, 39509L, 39510L),
            fillInBlankDistractors = listOf("comedy", "romance", "sport", "football", "ballet", "golf", "opera", "tennis", "cricket", "boxing", "adverts", "quiz shows", "figure skating", "music videos", "basketball", "chess", "cookery shows"),
            quizConflicts = listOf(39508L, 39501L)),

        WordEntity(id = 39507, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "romance", transliteration = "[ˈroʊˌmæns]", translation = "мелодрама, романтическое кино",
            definition = "A type of film about people falling in love and their feelings.",
            definitionNative = "Жанр фильма про любовь и чувства между людьми.",
            example = "It is a sweet romance: two neighbours meet and fall in love.",
            exampleNative = "Это милая romance: двое соседей знакомятся и влюбляются.",
            pos = "noun", semanticGroup = "cinema_l1_genres", fillInBlankExclusions = listOf(39501L, 39503L, 39506L, 39508L, 39509L, 39510L, 39516L, 39524L, 39525L),
            quizConflicts = listOf(39501L),
            fillInBlankDistractors = listOf("thriller", "war film", "horror film", "quiz show", "news report", "crime drama", "cookery show", "detective story", "disaster film", "spy film", "talk show", "weather forecast", "football match", "nature programme", "gangster film", "boxing match")),

        WordEntity(id = 39508, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "fantasy", transliteration = "[ˈfæntəsi]", translation = "фэнтези",
            definition = "A genre with magic, dragons and worlds that don't exist in real life.",
            definitionNative = "Жанр с магией, драконами и мирами, которых нет в реальной жизни.",
            example = "Dragons, elves and magic swords: my son reads only fantasy.",
            exampleNative = "Драконы, эльфы и волшебные мечи: мой сын читает только fantasy.",
            pos = "noun", semanticGroup = "cinema_l1_genres", fillInBlankExclusions = listOf(39506L, 39507L, 39509L, 39510L),
            fillInBlankDistractors = listOf("poetry", "history", "geography", "newspapers", "cookbooks", "biographies", "maths", "crime fiction", "philosophy", "dictionaries", "travel guides", "westerns", "love stories", "detective stories", "autobiographies", "recipes", "physics"),
            quizConflicts = listOf(39506L, 39509L, 39501L)),

        WordEntity(id = 39509, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "sci-fi", transliteration = "[ˈsaɪˌfaɪ]", translation = "научная фантастика",
            definition = "A genre about space, robots, the future and new technology.",
            definitionNative = "Жанр про космос, роботов, будущее и новые технологии.",
            example = "Robots, spaceships and aliens: my brother loves sci-fi.",
            exampleNative = "Роботы, космические корабли и пришельцы: мой брат обожает sci-fi.",
            pos = "noun", semanticGroup = "cinema_l1_genres", fillInBlankExclusions = listOf(39506L, 39507L, 39508L, 39510L),
            quizConflicts = listOf(39508L, 39501L),
            fillInBlankDistractors = listOf("romance", "poetry", "history", "ballet", "opera", "crime fiction", "realism", "jazz", "journalism", "politics", "geography", "sport", "detective fiction", "folk music", "cookery", "gardening", "love poetry")),

        WordEntity(id = 39510, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "western", transliteration = "[ˈwɛstərn]", translation = "вестерн",
            definition = "A film about cowboys, horses and sheriffs in old America.",
            definitionNative = "Фильм про ковбоев, шерифов и перестрелки на Диком Западе.",
            example = "The western is about two cowboys, a sheriff and stolen horses.",
            exampleNative = "Этот western — о двух ковбоях, шерифе и украденных лошадях.",
            pos = "noun", semanticGroup = "cinema_l1_genres", fillInBlankExclusions = listOf(39506L, 39507L, 39508L, 39509L),
            quizConflicts = listOf(39501L),
            fillInBlankDistractors = listOf("war film", "recipe", "spy film", "hospital drama", "cookery show", "weather forecast", "pirate film", "vampire film", "space film", "zombie film", "football match", "disaster film", "quiz show", "fashion show", "tennis match", "talent show")),

        // ── cinema_l1_people (5) ──────────────────────────────────────────

        WordEntity(id = 39511, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "actress", transliteration = "[ˈæktrəs]", translation = "актриса",
            definition = "A woman whose job is to play characters in films or on stage.",
            definitionNative = "Женщина, чья работа — играть персонажей в фильмах или на сцене.",
            example = "Which actress played the princess in that film?",
            exampleNative = "Какая actress сыграла принцессу в том фильме?",
            pos = "noun", semanticGroup = "cinema_l1_people", fillInBlankExclusions = listOf(39512L, 39513L, 39514L, 39515L),
            fillInBlankDistractors = listOf("camera", "ticket", "costume", "critic", "cameraman", "screen", "scene", "poster", "seat", "studio", "trailer", "script", "cinema", "audience", "microphone", "remote", "subtitle", "dress"),
            quizConflicts = listOf(39515L)),

        WordEntity(id = 39512, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "villain", transliteration = "[ˈvɪlən]", translation = "злодей",
            definition = "The bad person in a story whose plans the good characters fight against.",
            definitionNative = "Плохой персонаж, чьим коварным планам мешает главный герой.",
            example = "In the end, the hero beats the villain and saves the city.",
            exampleNative = "В конце герой побеждает villain и спасает город.",
            pos = "noun", semanticGroup = "cinema_l1_people", fillInBlankExclusions = listOf(39511L, 39513L, 39514L, 39515L),
            fillInBlankDistractors = listOf("audience", "director", "princess", "heroine", "narrator", "cameraman", "writer", "baby", "nurse", "journalist", "grandmother", "waitress", "actress", "puppy", "neighbour", "critic", "cleaner")),

        WordEntity(id = 39513, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "good guy", transliteration = "[ɡʊd ɡaɪ]", translation = "положительный герой",
            definition = "The kind, honest character that the audience wants to win.",
            definitionNative = "Добрый, честный персонаж, за чью победу болеет зритель.",
            example = "He is the good guy in this film: kind, honest and brave.",
            exampleNative = "В этом фильме он good guy: добрый, честный и смелый.",
            pos = "noun", semanticGroup = "cinema_l1_people", fillInBlankExclusions = listOf(39511L, 39512L, 39514L, 39515L),
            fillInBlankDistractors = listOf("bad guy", "evil king", "bank robber", "drug dealer", "car thief", "serial killer", "evil twin", "crime boss", "wicked witch", "cruel stepmother", "evil wizard", "cold-blooded killer", "evil queen", "masked killer", "crime lord")),

        WordEntity(id = 39514, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "fan", transliteration = "[fæn]", translation = "фанат",
            definition = "A person who loves a film, show or actor and follows everything about them.",
            definitionNative = "Человек, который обожает фильм, сериал или актёра и следит за ним.",
            example = "She is a huge fan of this band and knows every song.",
            exampleNative = "Она большой fan этой группы и знает каждую песню.",
            pos = "noun", semanticGroup = "cinema_l1_people", fillInBlankExclusions = listOf(39511L, 39512L, 39513L, 39515L),
            fillInBlankDistractors = listOf("rival", "neighbour", "stranger", "teacher", "nurse", "poster", "villain", "guest", "customer", "waitress", "driver", "cousin", "lawyer", "victim", "tourist", "witness", "visitor")),

        WordEntity(id = 39515, setId = 395, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "filmmaker", transliteration = "[ˈfɪlmˌmeɪkər]", translation = "кинорежиссёр, кинематографист",
            definition = "A person who creates movies, often directing and planning the whole project.",
            definitionNative = "Человек, который создаёт фильмы — от замысла до готовой картины.",
            example = "As a filmmaker, he chooses the actors, the music and every camera angle.",
            exampleNative = "Как filmmaker, он выбирает актёров, музыку и каждый ракурс камеры.",
            pos = "noun", semanticGroup = "cinema_l1_people", fillInBlankExclusions = listOf(39511L, 39512L, 39513L, 39514L),
            fillInBlankDistractors = listOf("critic", "cleaner", "spectator", "ticket seller", "waiter", "costume designer", "hairdresser", "stuntman", "pianist", "librarian", "bodyguard", "dentist", "viewer", "cashier", "make-up artist", "translator", "taxi driver"),
            quizConflicts = listOf(39511L)),

        // ── cinema_l1_watching (5) ────────────────────────────────────────

        WordEntity(id = 39516, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "series", transliteration = "[ˈsɪriz]", translation = "сериал",
            definition = "A show with many parts that tell one long story over time.",
            definitionNative = "Длинная история на экране, разделённая на много частей, которые выходят одна за другой.",
            example = "The series has ten episodes, and we watched them all.",
            exampleNative = "В этом series десять эпизодов, и мы посмотрели их все.",
            pos = "noun", semanticGroup = "cinema_l1_watching", fillInBlankExclusions = listOf(39501L, 39503L, 39505L, 39507L, 39508L, 39509L, 39510L, 39517L, 39519L, 39520L, 39522L, 39524L, 39525L),
            fillInBlankDistractors = listOf("film", "trailer", "poster", "ticket", "song", "photo", "advert", "concert", "cinema", "actor", "screen", "camera", "costume", "painting", "football match", "remote", "audience"),
            quizConflicts = listOf(39524L, 39501L, 39502L)),

        WordEntity(id = 39517, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "rating", transliteration = "[ˈreɪtɪŋ]", translation = "рейтинг",
            definition = "A score that shows how good a film is, based on viewers or critics.",
            definitionNative = "Оценка, которая показывает, насколько фильм хороший — по мнению зрителей или критиков.",
            example = "The film has a rating of nine out of ten.",
            exampleNative = "У этого фильма rating девять из десяти.",
            pos = "noun", semanticGroup = "cinema_l1_watching", fillInBlankExclusions = listOf(39516L, 39519L, 39520L),
            fillInBlankDistractors = listOf("poster", "title", "trailer", "villain", "budget", "sequel", "soundtrack", "scene", "hero", "ticket", "plot", "script", "cast", "length", "director", "costume", "price")),

        WordEntity(id = 39518, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "recommend", transliteration = "[ˌrɛkəˈmɛnd]", translation = "рекомендовать",
            definition = "To tell someone that a film or show is good and they should see it.",
            definitionNative = "Сказать кому-то, что фильм или сериал хороший и стоит посмотреть.",
            example = "Can you recommend a good film to watch tonight?",
            exampleNative = "Можешь recommend хороший фильм на сегодняшний вечер?",
            pos = "verb", semanticGroup = "cinema_l1_watching",
            fillInBlankDistractors = listOf("cook", "wear", "drink", "hate", "refuse", "forget", "paint", "drive", "invite", "clean", "wash", "smell", "carry", "count", "believe", "visit", "answer")),

        WordEntity(id = 39519, setId = 395, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "opener", transliteration = "[ˈoʊpənər]", translation = "вступительная сцена",
            definition = "The first scene of a film or show that pulls you in right away.",
            definitionNative = "Самый начальный эпизод фильма или сериала, который сразу тебя цепляет.",
            example = "The film's opener is a car chase that starts before the title appears.",
            exampleNative = "В этом фильме opener — автомобильная погоня, которая начинается ещё до появления названия.",
            pos = "noun", semanticGroup = "cinema_l1_watching", fillInBlankExclusions = listOf(39501L, 39516L, 39517L, 39520L, 39524L, 39525L),
            fillInBlankDistractors = listOf("ending", "sequel", "soundtrack", "poster", "budget", "villain", "audience", "director", "final scene", "cast", "script", "remake", "runtime", "critic", "narrator", "composer", "rating")),

        WordEntity(id = 39520, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "ending", transliteration = "[ˈɛndɪŋ]", translation = "концовка",
            definition = "The last part of a film or show — how the story finishes.",
            definitionNative = "Последняя часть фильма или сериала: здесь мы узнаём, чем всё завершилось.",
            example = "They get married in the last scene: what a happy ending!",
            exampleNative = "В последней сцене они женятся: какая счастливая ending!",
            pos = "noun", semanticGroup = "cinema_l1_watching", fillInBlankExclusions = listOf(39501L, 39506L, 39507L, 39508L, 39509L, 39510L, 39511L, 39512L, 39513L, 39515L, 39516L, 39517L, 39519L, 39524L, 39525L),
            fillInBlankDistractors = listOf("birthday", "villain", "trailer", "poster", "screen", "rating", "script", "childhood", "soundtrack", "costume", "sequel", "channel", "ticket", "camera", "microphone")),

        // ── cinema_l1_streaming (5) ───────────────────────────────────────

        WordEntity(id = 39521, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "remote", transliteration = "[rɪˈmoʊt]", translation = "пульт",
            definition = "The small device with buttons you use to control the TV from the couch.",
            definitionNative = "Маленькое устройство с кнопками, чтобы переключать каналы, не вставая с дивана.",
            example = "Pass me the remote; I want to change the channel.",
            exampleNative = "Передай мне remote, я хочу переключить канал.",
            pos = "noun", semanticGroup = "cinema_l1_streaming", fillInBlankExclusions = listOf(39522L, 39524L, 39525L),
            fillInBlankDistractors = listOf("popcorn", "blanket", "cushion", "salt", "ticket", "newspaper", "lamp", "spoon", "poster", "pillow", "umbrella", "cup", "key", "towel", "book", "calculator", "hammer")),

        WordEntity(id = 39522, setId = 395, languagePair = "en-ru", rarity = "COMMON",
            original = "audio", transliteration = "[ˈɔdiˌoʊ]", translation = "звук, звуковая дорожка",
            definition = "The sound part of a film — voices, music and noises you hear.",
            definitionNative = "Голоса, музыка и шумы, которые слышишь, пока смотришь фильм.",
            example = "The picture is clear, but the audio is too quiet.",
            exampleNative = "Картинка чёткая, но audio слишком тихий.",
            pos = "noun", semanticGroup = "cinema_l1_streaming", fillInBlankExclusions = listOf(39502L, 39521L, 39524L, 39525L),
            fillInBlankDistractors = listOf("screen", "light", "colour", "poster", "seat", "camera", "subtitle", "ticket", "lens", "window", "costume", "popcorn", "frame", "remote", "photo", "sofa", "title"),
            quizConflicts = listOf(39523L)),

        WordEntity(id = 39523, setId = 395, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "dubbed", transliteration = "[dʌbd]", translation = "дублированный",
            definition = "Given a new soundtrack in another language, with different voices replacing the original ones.",
            definitionNative = "Переведённый на другой язык так, что вместо голосов актёров звучат новые.",
            example = "We didn't need subtitles because the French film was dubbed.",
            exampleNative = "Субтитры нам не понадобились, потому что французский фильм был dubbed.",
            pos = "adjective", semanticGroup = "cinema_l1_streaming",
            quizConflicts = listOf(39522L),
            fillInBlankDistractors = listOf("boring", "short", "famous", "old", "expensive", "black-and-white", "funny", "sad", "award-winning", "popular", "scary", "unfinished", "long", "romantic", "violent", "colourful", "successful")),

        WordEntity(id = 39524, setId = 395, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "reboot", transliteration = "[ˈriˌbut]", translation = "перезапуск",
            definition = "A fresh start of an old film series, often with new actors and a new style.",
            definitionNative = "Когда старую серию фильмов начинают с чистого листа — часто с новыми актёрами и в новом стиле.",
            example = "The reboot starts the superhero's story from zero, with new actors and a new style.",
            exampleNative = "В reboot история супергероя начинается с нуля, с новыми актёрами и в новом стиле.",
            pos = "noun", semanticGroup = "cinema_l1_streaming", fillInBlankExclusions = listOf(39511L, 39512L, 39513L, 39515L, 39516L, 39520L, 39521L, 39522L, 39525L),
            fillInBlankDistractors = listOf("ticket", "audience", "soundtrack", "costume", "poster", "critic", "subtitle", "popcorn", "microphone", "screen", "autograph", "interview", "queue", "remote", "camera", "red carpet", "stuntman"),
            quizConflicts = listOf(39525L, 39516L, 39501L)),

        WordEntity(id = 39525, setId = 395, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "remake", transliteration = "[ˈriˌmeɪk]", translation = "ремейк",
            definition = "A new version of an older film that tells the same story again.",
            definitionNative = "Новая версия старого фильма, которая рассказывает ту же историю заново.",
            example = "This remake tells the same story as the 1960 original, but in colour.",
            exampleNative = "Этот remake рассказывает ту же историю, что и оригинал 1960 года, но в цвете.",
            pos = "noun", semanticGroup = "cinema_l1_streaming", fillInBlankExclusions = listOf(39511L, 39512L, 39513L, 39515L, 39519L, 39520L, 39521L, 39522L, 39524L),
            fillInBlankDistractors = listOf("ticket", "popcorn", "costume", "camera", "screen", "cinema", "studio", "audience", "microphone", "seat", "remote", "projector", "award", "festival", "stuntman", "channel", "autograph"),
            quizConflicts = listOf(39524L, 39501L)),
    )
}
