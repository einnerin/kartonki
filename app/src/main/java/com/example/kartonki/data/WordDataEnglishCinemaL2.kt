package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Кино и сериалы (L2, UNCOMMON+RARE).
 *
 * Set 396: «Кино и сериалы» — продвинутый уровень.
 *          Производство (script, crew, producer), продвинутые жанры
 *          (period drama, slasher, noir), техники (close-up, voiceover,
 *          opening credits) и индустрия (spin-off, art house, super-fan)
 *          уровня A2-B2 (UNCOMMON+RARE). Не пересекается с L1 (set 395)
 *          и со старыми «cinema/entertainment» сетами (23 «Кино», 33
 *          «Развлечения», 51 «Медиа-бизнес», 206/245 Expanded, 351-353
 *          EntertainmentL1L2L3, Batch5).
 *
 * Распределение редкости: 18 UNCOMMON + 7 RARE — два смежных уровня
 * (A2-B1 + B2).
 *
 * SemanticGroups (5 × 5):
 *   cinema_l2_production   — script, crew, producer, location, extras
 *   cinema_l2_genres_pro   — period drama, slasher, rom-com, noir, tear-jerker
 *   cinema_l2_techniques   — close-up, voiceover, opening credits, end credits, teaser
 *   cinema_l2_industry     — spin-off, low-budget, big screen, standalone, art house
 *   cinema_l2_audience     — fanbase, cliché, cult, nominee, super-fan
 *
 * Word IDs: setId × 100 + position (39601..39625).
 *
 * fillInBlankExclusions / isFillInBlankSafe не задаются — заполнятся через
 * FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishCinemaL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 396,
            languagePair = "en-ru",
            orderIndex = 396,
            name = "Кино и сериалы",
            description = "Производство, продвинутые жанры, техники и индустрия",
            topic = "Кино и сериалы",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 396 — Кино и сериалы: продвинутый (L2, UNCOMMON+RARE)        ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── cinema_l2_production (5) ──────────────────────────────────────

        WordEntity(id = 39601, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "script", transliteration = "[skrɪpt]", translation = "сценарий (текст реплик)",
            definition = "The written text of a film with all the words actors must say.",
            definitionNative = "Подробная запись будущего фильма: что делают и говорят герои от начала до конца.",
            example = "The actress learned her lines from the script on the train to the studio.",
            exampleNative = "Актриса учила свои реплики по script в поезде по дороге на студию.",
            pos = "noun", semanticGroup = "cinema_l2_production", fillInBlankExclusions = listOf(39602L, 39603L, 39604L, 39605L),
            fillInBlankDistractors = listOf("trailer", "poster", "camera", "costume", "microphone", "spotlight", "premiere", "award", "ticket", "audience", "curtain", "wig", "make-up", "popcorn", "mirror", "suitcase")),

        WordEntity(id = 39602, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "crew", transliteration = "[kru]", translation = "съёмочная группа",
            definition = "The full team of people who make a film together behind the camera.",
            definitionNative = "Все, кто делает фильм за кадром: операторы, осветители, гримёры и другие.",
            example = "Camera operators, sound engineers and lighting technicians are all part of the film crew.",
            exampleNative = "Операторы, звукорежиссёры и осветители — все они входят в crew фильма.",
            pos = "noun", semanticGroup = "cinema_l2_production", fillInBlankExclusions = listOf(39601L, 39603L, 39604L, 39605L),
            fillInBlankDistractors = listOf("audience", "script", "plot", "soundtrack", "trailer", "score", "dialogue", "poster", "review", "critic", "genre", "title", "ticket", "award", "character", "sequel"),
            quizConflicts = listOf(39605L)),

        WordEntity(id = 39603, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "producer", transliteration = "[prəˈdusər]", translation = "продюсер",
            definition = "The person who finds money for a film and runs the whole project.",
            definitionNative = "Человек, который находит деньги на фильм и управляет всем проектом.",
            example = "As the film's producer, she raised the money, hired the director and controlled the budget.",
            exampleNative = "Как producer фильма, она нашла деньги, наняла режиссёра и контролировала бюджет.",
            pos = "noun", semanticGroup = "cinema_l2_production", fillInBlankExclusions = listOf(39601L, 39602L, 39604L, 39605L),
            fillInBlankDistractors = listOf("narrator", "composer", "costume designer", "make-up artist", "stuntwoman", "camera operator", "sound engineer", "set designer", "critic", "villain", "heroine", "choreographer", "animator", "translator", "hairdresser", "photographer", "reviewer", "voice actor")),

        WordEntity(id = 39604, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "location", transliteration = "[loʊˈkeɪʃən]", translation = "локация (место съёмки)",
            definition = "A real place outside the studio where part of a film is shot.",
            definitionNative = "Настоящий город, замок или пляж, где киногруппа работает за пределами студии.",
            example = "An empty beach in Wales was the perfect location for the shipwreck scene.",
            exampleNative = "Пустой пляж в Уэльсе оказался идеальной location для сцены кораблекрушения.",
            pos = "noun", semanticGroup = "cinema_l2_production", fillInBlankExclusions = listOf(39601L, 39602L, 39603L, 39605L),
            fillInBlankDistractors = listOf("costume", "soundtrack", "script", "stuntman", "camera", "actor", "director", "narrator", "trailer", "sequel", "villain", "dialogue", "sound effect", "subtitle", "song", "melody", "hairstyle", "voice")),

        WordEntity(id = 39605, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "extras", transliteration = "[ˈɛkstrəz]", translation = "массовка",
            definition = "People hired for crowd scenes who walk past or stand without speaking.",
            definitionNative = "Люди, которые молча играют прохожих, солдат или гостей кафе на заднем плане.",
            example = "The battle scene needed five hundred extras dressed as Roman soldiers.",
            exampleNative = "Для сцены битвы понадобилось пятьсот extras, одетых римскими солдатами.",
            pos = "noun", semanticGroup = "cinema_l2_production", fillInBlankExclusions = listOf(39601L, 39602L, 39603L, 39604L),
            fillInBlankDistractors = listOf("directors", "producers", "critics", "screenwriters", "composers", "cameramen", "editors", "reviewers", "narrators", "investors", "make-up artists", "journalists", "photographers", "translators", "hairdressers", "cameras", "spotlights", "microphones"),
            quizConflicts = listOf(39602L)),

        // ── cinema_l2_genres_pro (5) ──────────────────────────────────────

        WordEntity(id = 39606, setId = 396, languagePair = "en-ru", rarity = "RARE",
            original = "period drama", transliteration = "[ˈpɪriəd ˈdrɑmə]", translation = "историческая драма",
            definition = "A serious film set in the past with old clothes, carriages and manners.",
            definitionNative = "Серьёзный фильм про прошлое — со старинной одеждой, каретами и манерами.",
            example = "With its carriages, corsets and country houses, this is a classic period drama.",
            exampleNative = "Кареты, корсеты и загородные усадьбы: это классическая period drama.",
            pos = "noun", semanticGroup = "cinema_l2_genres_pro", fillInBlankExclusions = listOf(39607L, 39608L, 39609L, 39610L),
            fillInBlankDistractors = listOf("disaster film", "superhero film", "zombie film", "space opera", "teen comedy", "sports documentary", "road movie", "talk show", "quiz show", "cooking show", "weather forecast", "nature documentary", "spy thriller", "gangster film", "kung fu film", "war film")),

        WordEntity(id = 39607, setId = 396, languagePair = "en-ru", rarity = "RARE",
            original = "slasher", transliteration = "[ˈslæʃər]", translation = "слэшер (хоррор с маньяком)",
            definition = "A horror film about a killer with a knife who chases young people.",
            definitionNative = "Фильм ужасов про убийцу с ножом, который гоняется за молодыми людьми.",
            example = "In this slasher, a masked killer with a knife hunts teenagers one by one.",
            exampleNative = "В этом slasher убийца в маске и с ножом охотится на подростков одного за другим.",
            pos = "noun", semanticGroup = "cinema_l2_genres_pro", fillInBlankExclusions = listOf(39601L, 39606L, 39608L, 39609L, 39610L, 39615L, 39616L),
            quizConflicts = listOf(39609L),
            fillInBlankDistractors = listOf("rom-com", "biopic", "western", "war film", "sports drama", "disaster film", "love story", "sitcom", "cartoon", "fairy tale", "nature documentary", "talk show", "cooking show", "travel show", "quiz show")),

        WordEntity(id = 39608, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "rom-com", transliteration = "[ˈrɑmˌkɑm]", translation = "ромком (романтическая комедия)",
            definition = "A light film that mixes a love story with funny everyday moments.",
            definitionNative = "Лёгкий фильм, в котором история любви соединяется со смешными бытовыми моментами.",
            example = "This light-hearted rom-com is about two rivals who fall in love at a wedding.",
            exampleNative = "Этот лёгкий rom-com — о двух соперниках, которые влюбляются друг в друга на свадьбе.",
            pos = "noun", semanticGroup = "cinema_l2_genres_pro", fillInBlankExclusions = listOf(39604L, 39606L, 39607L, 39609L, 39610L, 39616L),
            fillInBlankDistractors = listOf("slasher", "horror film", "war film", "zombie film", "disaster film", "crime thriller", "spy thriller", "survival film", "monster film", "courtroom drama", "nature documentary", "news report", "weather forecast", "cooking show", "quiz show", "football match", "history lecture")),

        WordEntity(id = 39609, setId = 396, languagePair = "en-ru", rarity = "RARE",
            original = "noir", transliteration = "[nwɑr]", translation = "нуар (мрачный детективный жанр)",
            definition = "A dark style of crime film with deep shadows, smoking sleuths and dangerous women.",
            definitionNative = "Криминальное кино с глубокими тенями, курящими сыщиками и роковыми женщинами.",
            example = "Classic noir is full of dark shadows, rainy streets and cynical private detectives.",
            exampleNative = "Классический noir полон тёмных теней, дождливых улиц и циничных частных детективов.",
            pos = "noun", semanticGroup = "cinema_l2_genres_pro", fillInBlankExclusions = listOf(39606L, 39607L, 39608L, 39610L, 39611L, 39615L, 39616L, 39620L, 39622L),
            fillInBlankDistractors = listOf("slapstick", "animation", "romance", "fantasy", "anime", "comedy", "costume drama", "satire", "children's television", "reality TV", "daytime TV", "stand-up comedy", "ballet", "opera", "pop music", "folk music", "poetry"),
            quizConflicts = listOf(39607L)),

        WordEntity(id = 39610, setId = 396, languagePair = "en-ru", rarity = "RARE",
            original = "tear-jerker", transliteration = "[ˈtɪrˌʤɜrkər]", translation = "слезливый фильм, слезовыжималка",
            definition = "A film made on purpose to make every viewer cry by the end.",
            definitionNative = "История на экране, которая к концу доводит зрителя до рыданий.",
            example = "The ending is so sad that everyone calls the film a real tear-jerker.",
            exampleNative = "Концовка такая грустная, что все называют этот фильм настоящим tear-jerker.",
            pos = "noun", semanticGroup = "cinema_l2_genres_pro", fillInBlankExclusions = listOf(39601L, 39606L, 39607L, 39608L, 39609L, 39616L),
            fillInBlankDistractors = listOf("quiz show", "cooking show", "game show", "slapstick comedy", "travel show", "fashion show", "fitness video", "spy film", "kung fu film", "heist film", "stand-up show", "gangster film", "feel-good film", "superhero film", "children's cartoon", "road movie")),

        // ── cinema_l2_techniques (5) ──────────────────────────────────────

        WordEntity(id = 39611, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "close-up", transliteration = "[ˈkloʊsˌʌp]", translation = "крупный план",
            definition = "A camera shot taken very near the subject so the face fills the screen.",
            definitionNative = "Кадр, снятый очень близко, так что лицо занимает весь экран.",
            example = "The camera moved in for a close-up of the tear on her cheek.",
            exampleNative = "Камера приблизилась, чтобы снять close-up слезы на её щеке.",
            pos = "noun", semanticGroup = "cinema_l2_techniques", fillInBlankExclusions = listOf(39612L, 39613L, 39614L, 39615L),
            fillInBlankDistractors = listOf("wide shot", "long shot", "car chase", "voiceover", "flashback", "soundtrack", "trailer", "stunt", "special effect", "subtitle", "happy ending", "sequel", "remake", "premiere", "rehearsal", "costume", "ticket", "punchline")),

        WordEntity(id = 39612, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "voiceover", transliteration = "[ˈvɔɪsˌoʊvər]", translation = "закадровый голос",
            definition = "The words of a narrator we hear during a film but never see.",
            definitionNative = "Слова рассказчика поверх картинки: его слышно, но на экране не видно.",
            example = "A calm voiceover by an unseen narrator explains what the animals are doing.",
            exampleNative = "Спокойный voiceover невидимого рассказчика объясняет, что делают животные.",
            pos = "noun", semanticGroup = "cinema_l2_techniques", fillInBlankExclusions = listOf(39611L, 39613L, 39614L, 39615L),
            fillInBlankDistractors = listOf("subtitle", "close-up", "soundtrack", "trailer", "special effect", "poster", "camera", "spotlight", "costume", "screen", "stuntman", "melody", "dance", "painting", "gesture", "smile", "ticket")),

        WordEntity(id = 39613, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "opening credits", transliteration = "[ˈoʊpənɪŋ ˈkrɛdɪts]", translation = "вступительные титры",
            definition = "The list of names shown at the very start of a film.",
            definitionNative = "Список имён, который показывают в самом начале фильма.",
            example = "Her name appears in the opening credits, in the very first minute of the film.",
            exampleNative = "Её имя появляется в opening credits, в самую первую минуту фильма.",
            pos = "noun", semanticGroup = "cinema_l2_techniques", fillInBlankExclusions = listOf(39611L, 39612L, 39614L, 39615L),
            quizConflicts = listOf(39614L),
            fillInBlankDistractors = listOf("end credits", "final scene", "happy ending", "closing song", "film reviews", "sound effects", "special effects", "costume department", "box office", "red carpet", "audience", "ticket office", "fan club", "curtain call", "lighting", "popcorn")),

        WordEntity(id = 39614, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "end credits", transliteration = "[ɛnd ˈkrɛdɪts]", translation = "финальные титры",
            definition = "The long list of names that scrolls up the screen when the film is over.",
            definitionNative = "Список имён, который ползёт по экрану после конца истории.",
            example = "When the film was over, hundreds of names rolled up the screen in the end credits.",
            exampleNative = "Когда фильм закончился, в end credits по экрану поползли сотни имён.",
            pos = "noun", semanticGroup = "cinema_l2_techniques", fillInBlankExclusions = listOf(39611L, 39612L, 39613L, 39615L),
            fillInBlankDistractors = listOf("opening credits", "opening scene", "first scene", "trailer", "prologue", "car chase", "love scene", "dream sequence", "special effects", "soundtrack", "subtitles", "flashbacks", "close-up", "script", "adverts", "box office", "red carpet", "weather forecast"),
            quizConflicts = listOf(39613L)),

        WordEntity(id = 39615, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "teaser", transliteration = "[ˈtizər]", translation = "тизер (короткий анонс)",
            definition = "A very short clip released early to get people excited about a film.",
            definitionNative = "Ролик на полминуты, который задолго до премьеры интригует зрителей.",
            example = "Fans watched the thirty-second teaser online and couldn't wait for the film to come out.",
            exampleNative = "Фанаты посмотрели в сети тридцатисекундный teaser и не могли дождаться выхода фильма.",
            pos = "noun", semanticGroup = "cinema_l2_techniques", fillInBlankExclusions = listOf(39611L, 39612L, 39613L, 39614L),
            fillInBlankDistractors = listOf("trilogy", "sequel", "miniseries", "documentary", "biopic", "blockbuster", "musical", "remake", "director's cut", "period drama", "final season", "box set", "premiere", "talk show", "concert", "opera", "football match", "marathon")),

        // ── cinema_l2_industry (5) ────────────────────────────────────────

        WordEntity(id = 39616, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "spin-off", transliteration = "[ˈspɪnˌɔf]", translation = "спин-офф (ответвление от сериала)",
            definition = "A new show built around a side character from a popular older show.",
            definitionNative = "Новая история о второстепенном герое, которого полюбили в популярном шоу.",
            example = "The spin-off is a new series about the funny neighbour from the original show.",
            exampleNative = "Этот spin-off — новый сериал о забавном соседе из оригинального шоу.",
            pos = "noun", semanticGroup = "cinema_l2_industry", fillInBlankExclusions = listOf(39601L, 39606L, 39607L, 39608L, 39609L, 39610L, 39618L, 39619L, 39620L),
            fillInBlankDistractors = listOf("soundtrack", "premiere", "screenplay", "plot twist", "cliffhanger", "flashback", "film score", "first scene", "close-up", "voiceover", "audition", "rehearsal", "audience", "film crew", "poster", "costume", "box office", "stuntman"),
            quizConflicts = listOf(39619L)),

        WordEntity(id = 39617, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "low-budget", transliteration = "[ˌloʊ ˈbʌʤɪt]", translation = "малобюджетный",
            definition = "Made with very little money compared to a normal big studio film.",
            definitionNative = "Снятый за скромные деньги, без дорогих декораций, спецэффектов и звёзд.",
            example = "With no money for stars or sets, they could only make a low-budget film.",
            exampleNative = "Без денег на звёзд и декорации они могли снять только low-budget фильм.",
            pos = "adjective", semanticGroup = "cinema_l2_industry", fillInBlankExclusions = listOf(39607L, 39609L, 39616L, 39619L, 39620L, 39623L),
            fillInBlankDistractors = listOf("big-budget", "star-studded", "lavish", "costly", "multi-million-pound", "high-grossing", "record-breaking", "luxurious", "glamorous", "glossy", "spectacular", "dazzling", "breathtaking", "world-famous", "prize-winning", "legendary", "sumptuous")),

        WordEntity(id = 39618, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "big screen", transliteration = "[bɪɡ skrin]", translation = "большой экран (кинотеатр)",
            definition = "The cinema as a place to watch a film, not a home TV or phone.",
            definitionNative = "Показ фильма в тёмном зале, полном зрителей, а не дома по телевизору.",
            example = "At the cinema, the space battles look amazing on the big screen.",
            exampleNative = "В кинотеатре космические битвы потрясающе смотрятся на big screen.",
            pos = "noun", semanticGroup = "cinema_l2_industry", fillInBlankExclusions = listOf(39616L, 39620L),
            fillInBlankDistractors = listOf("red carpet", "box office", "front row", "back row", "soundtrack", "stage", "balcony", "ticket", "popcorn stand", "guest list", "radio", "curtain", "aisle", "ceiling", "menu", "emergency exit", "car park")),

        WordEntity(id = 39619, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "standalone", transliteration = "[ˈstændəˌloʊn]", translation = "самостоятельный (не часть серии)",
            definition = "Made to be watched on its own without any other parts before or after.",
            definitionNative = "Законченный и понятный, даже если не смотреть ничего до или после.",
            example = "It's a standalone film — that means you can enjoy it without watching any others.",
            exampleNative = "Это standalone фильм — то есть его можно с удовольствием смотреть, не видя других.",
            pos = "adjective", semanticGroup = "cinema_l2_industry", fillInBlankExclusions = listOf(39607L, 39609L, 39610L, 39616L, 39617L, 39620L, 39623L),
            fillInBlankDistractors = listOf("low-budget", "big-budget", "silent", "black-and-white", "dubbed", "subtitled", "foreign", "live-action", "historical", "romantic", "violent", "scary", "sad", "musical", "serious", "boring", "cult", "two-part"),
            quizConflicts = listOf(39616L)),

        WordEntity(id = 39620, setId = 396, languagePair = "en-ru", rarity = "RARE",
            original = "art house", transliteration = "[ɑrt haʊs]", translation = "артхаус (авторское кино)",
            definition = "Slow, serious cinema made for ideas and style rather than big profits.",
            definitionNative = "Серьёзные неспешные фильмы, снятые ради идей и стиля, а не ради прибыли.",
            example = "Slow, strange films without a clear plot are typical of art house.",
            exampleNative = "Медленные странные фильмы без внятного сюжета типичны для art house.",
            pos = "noun", semanticGroup = "cinema_l2_industry", fillInBlankExclusions = listOf(39606L, 39609L, 39610L, 39616L, 39617L, 39618L, 39619L, 39623L),
            fillInBlankDistractors = listOf("mainstream cinema", "action cinema", "romantic comedy", "slapstick", "Hollywood", "Bollywood", "family entertainment", "television drama", "children's television", "reality TV", "daytime TV", "stand-up comedy", "advertising", "journalism", "breaking news", "sport", "pop music"),
            quizConflicts = listOf(39623L)),

        // ── cinema_l2_audience (5) ────────────────────────────────────────

        WordEntity(id = 39621, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fanbase", transliteration = "[ˈfænˌbeɪs]", translation = "фан-база (армия поклонников)",
            definition = "The whole group of regular viewers who love a film or actor.",
            definitionNative = "Вся группа постоянных зрителей, которые любят фильм или актёра.",
            example = "Thousands of people joined the show's online fanbase after the first season.",
            exampleNative = "Тысячи людей влились в онлайн-fanbase сериала после первого сезона.",
            pos = "noun", semanticGroup = "cinema_l2_audience", fillInBlankExclusions = listOf(39622L, 39624L, 39625L),
            fillInBlankDistractors = listOf("script", "plot", "trailer", "soundtrack", "villain", "ending", "theme tune", "main character", "cliffhanger", "budget", "poster", "costume", "episode", "title", "setting", "rating", "sequel"),
            quizConflicts = listOf(39625L)),

        WordEntity(id = 39622, setId = 396, languagePair = "en-ru", rarity = "RARE",
            original = "cliché", transliteration = "[kliˈʃeɪ]", translation = "клише (избитый приём)",
            definition = "A scene or line used so often in films that it feels boring now.",
            definitionNative = "Сцена или фраза, использованная в фильмах так часто, что уже надоела.",
            example = "Waking up and finding it was all a dream is a tired old film cliché.",
            exampleNative = "Проснуться и понять, что всё было сном, — это избитое старое киношное cliché.",
            pos = "noun", semanticGroup = "cinema_l2_audience", fillInBlankExclusions = listOf(39610L, 39621L, 39624L, 39625L),
            fillInBlankDistractors = listOf("trailer", "score", "review", "poster", "set", "studio", "festival", "award", "premiere", "director", "critic", "producer", "editor", "star", "crew", "ticket")),

        WordEntity(id = 39623, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "cult", transliteration = "[kʌlt]", translation = "культовый",
            definition = "Loved fiercely by a small group of viewers years after release.",
            definitionNative = "Страстно любимый небольшой группой зрителей даже через много лет после выхода.",
            example = "It failed in cinemas, but devoted fans have made it a cult film.",
            exampleNative = "В прокате он провалился, но преданные фанаты сделали из него cult фильм.",
            pos = "adjective", semanticGroup = "cinema_l2_audience", fillInBlankExclusions = listOf(39606L, 39607L, 39609L, 39610L, 39616L, 39617L, 39619L, 39620L),
            fillInBlankDistractors = listOf("low-budget", "silent", "black-and-white", "foreign", "dubbed", "live-action", "short", "two-part", "three-hour", "wartime", "forgotten", "forgettable", "little-known", "second-rate", "disappointing", "boring", "nameless"),
            quizConflicts = listOf(39620L)),

        WordEntity(id = 39624, setId = 396, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "nominee", transliteration = "[ˌnɑməˈni]", translation = "номинант (на премию)",
            definition = "A person or film picked for a possible award but maybe not the winner.",
            definitionNative = "Тот, кого выдвинули на награду, но кто может и не победить.",
            example = "As a nominee for Best Actor, he waited nervously while they opened the envelope.",
            exampleNative = "Как nominee на звание лучшего актёра, он нервно ждал, пока вскрывали конверт.",
            pos = "noun", semanticGroup = "cinema_l2_audience", fillInBlankExclusions = listOf(39603L, 39621L, 39622L, 39625L),
            fillInBlankDistractors = listOf("critic", "stuntman", "producer", "screenwriter", "composer", "cameraman", "narrator", "villain", "viewer", "spectator", "fan", "dancer", "photographer", "bodyguard", "hairdresser", "translator", "waiter", "driver")),

        WordEntity(id = 39625, setId = 396, languagePair = "en-ru", rarity = "RARE",
            original = "superfan", transliteration = "[ˈsupərˌfæn]", translation = "ярый фанат",
            definition = "Someone wildly devoted to a show who knows every tiny detail and never misses any news.",
            definitionNative = "Человек, который помнит каждую мелочь о любимом сериале и не пропустит ни одной новости.",
            example = "Only a true superfan would get the actor's face tattooed on his back.",
            exampleNative = "Только настоящий superfan набьёт себе на спине лицо актёра.",
            pos = "noun", semanticGroup = "cinema_l2_audience", fillInBlankExclusions = listOf(39621L, 39622L, 39624L),
            fillInBlankDistractors = listOf("critic", "rival", "sceptic", "stranger", "professional", "gentleman", "snob", "beginner", "leader", "diplomat", "scientist", "detective", "philosopher", "athlete", "accountant", "minimalist", "coward"),
            quizConflicts = listOf(39621L)),
    )
}
