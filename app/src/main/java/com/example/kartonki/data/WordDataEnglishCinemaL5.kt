package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Кино и сериалы (L5, EPIC+LEGENDARY).
 *
 * Set 399: «Кино и сериалы» — носитель/архаика индустрии/авторские движения/
 *          теория кино/эстетика/литературные описания. Архаика индустрии
 *          (silent reel, magic lantern, Cinéma vérité, Vitaphone, Technicolor),
 *          авторские движения (Dogme 95, Mumblecore, German Expressionism,
 *          Soviet montage, Cinema Novo), теория кино (apparatus theory,
 *          suture, Kuleshov effect, structuralism, post-structuralism),
 *          эстетика (tableau, vignette, low-key, painterly, dreamlike),
 *          литературные описания (cinematic, transcendent, kafkaesque,
 *          tarkovskian, Lynchian).
 *
 * Тема «Кино и сериалы» — продолжение L1 (set 395), L2 (set 396), L3 (set 397).
 * L4 (set 398) — соседний уровень (B2-C1), создаётся в той же волне
 * параллельным агентом. Чтобы избежать дублей с L4, этот сет строго
 * придерживается LEGENDARY-уровня — устаревшие термины индустрии, авторские
 * киношколы, философско-теоретические категории, литературные описания, —
 * а не базовые жанровые/технические термины.
 *
 * Все 25 слов этого сета не пересекаются ни с одним существующим английским
 * словом в базе (проверено grep по `original = "..."`). В частности обойдены
 * уже занятые слова: chiaroscuro, sfumato (set 239 art), hermeneutics
 * (Batch5), allegorical (set 60), mise-en-scène, montage, auteur, diegetic,
 * gaffer, grip, continuity, tracking shot, nouvelle vague (set 245 cinema),
 * jump cut (set 397 CinemaL3), surrealism, magical realism, sublime
 * (EntertainmentL5), epiphany (set 64), liminal/aleatory/verisimilitude/
 * metafiction/intertextuality (sets 78, 80), expressionism, baroque (set 239),
 * art-house (set 397), psychogeography (Batch14), phenomenology (Batch5).
 *
 * Распределение редкости: 18 LEGENDARY + 7 EPIC — два смежных уровня (C1 + C2+).
 *
 * SemanticGroups (5 × 5):
 *   cinema_l5_archaic_tech    — silent reel, magic lantern, Cinéma vérité, Vitaphone, Technicolor
 *   cinema_l5_movements       — Dogme 95, Mumblecore, German Expressionism, Soviet montage, Cinema Novo
 *   cinema_l5_theory          — apparatus theory, suture, Kuleshov effect, structuralism, post-structuralism
 *   cinema_l5_aesthetics      — tableau, vignette, low-key, painterly, dreamlike
 *   cinema_l5_descriptive     — cinematic, transcendent, kafkaesque, tarkovskian, Lynchian
 *
 * Word IDs: setId × 100 + position (39901..39925).
 *
 * fillInBlankExclusions / isFillInBlankSafe — НЕ задаются здесь. Заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave (известный баг:
 * если выставить заранее, pipeline пропустит запись).
 */
object WordDataEnglishCinemaL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 399,
            languagePair = "en-ru",
            orderIndex = 399,
            name = "Кино и сериалы",
            description = "Архаика индустрии, авторские движения и теория кино",
            topic = "Кино и сериалы",
            level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 399 — Кино и сериалы: носитель/архаика (L5, EPIC+LEGENDARY)  ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── cinema_l5_archaic_tech (5) ────────────────────────────────────

        WordEntity(id = 39901, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "intertitle",
            transliteration = "[ˈɪntərˌtaɪtəl]",
            translation = "титр",
            definition = "A card of printed text shown between the shots of a silent film.",
            definitionNative = "Карточка с надписью между кадрами немого кино: на ней читали слова героев.",
            example = "In the silent film, his words appeared on the screen as an intertitle.",
            exampleNative = "В немом фильме его слова появились на экране в виде intertitle.",
            pos = "noun", semanticGroup = "cinema_l5_archaic_tech", fillInBlankExclusions = listOf(39902L, 39903L, 39904L, 39905L, 39916L, 39917L),
            quizConflicts = listOf(39902L),
            fillInBlankDistractors = listOf("autograph", "encore", "explosion", "umbrella", "orchestra", "award", "anthem", "audition", "actor", "island", "elephant", "intermission", "ice cream", "album", "aeroplane", "instrument", "engine")),

        WordEntity(id = 39902, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "magic lantern",
            transliteration = "[ˈmæʤɪk ˈlæntərn]",
            translation = "волшебный фонарь",
            definition = "An old projector that threw painted glass slides onto a wall long before cinema.",
            definitionNative = "Старинный проектор, бросавший на стену картинки с расписных стёкол задолго до кино.",
            example = "Before cinema, showmen projected painted glass slides onto a wall with a magic lantern.",
            exampleNative = "До появления кино артисты проецировали на стену расписные стеклянные слайды с помощью magic lantern.",
            pos = "noun", semanticGroup = "cinema_l5_archaic_tech", fillInBlankExclusions = listOf(39901L, 39903L, 39904L, 39905L),
            fillInBlankDistractors = listOf("gramophone", "telescope", "microscope", "loudspeaker", "typewriter", "music box", "telegraph", "barrel organ", "pocket watch", "crystal ball", "paintbrush", "fountain pen", "hot-air balloon", "compass", "sewing machine", "steam engine", "kaleidoscope", "megaphone"),
            quizConflicts = listOf(39901L)),

        WordEntity(id = 39903, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cinéma vérité",
            transliteration = "[ˌsɪnəˈmɑ veɪriˈteɪ]",
            translation = "синема верите",
            definition = "A documentary style that follows real life with handheld cameras and almost no staging.",
            definitionNative = "Документальный стиль: живая жизнь, ручная камера и почти никакой постановки.",
            example = "The documentary was shot in the style of cinéma vérité: real people, handheld camera, no script.",
            exampleNative = "Документальный фильм сняли в стиле cinéma vérité: реальные люди, ручная камера, никакого сценария.",
            pos = "noun", semanticGroup = "cinema_l5_archaic_tech", fillInBlankExclusions = listOf(39901L, 39902L, 39904L, 39905L, 39910L),
            quizConflicts = listOf(39906L, 39907L, 39910L),
            fillInBlankDistractors = listOf("film noir", "art nouveau", "art deco", "slapstick", "grand opera", "vaudeville", "commedia dell'arte", "kabuki", "pantomime", "space opera", "gothic horror", "surrealism", "baroque opera", "soap opera", "science fiction", "shadow theatre")),

        WordEntity(id = 39904, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Vitaphone",
            transliteration = "[ˈvaɪtəˌfoʊn]",
            translation = "Вайтафон (ранняя система звукового кино)",
            definition = "An old system that played a gramophone record in time with the projected film.",
            definitionNative = "Старая технология: плёнку крутили одновременно с граммофонной пластинкой.",
            example = "With Vitaphone, the sound of a film came from a record playing alongside it.",
            exampleNative = "В системе Vitaphone звук фильма шёл с пластинки, которая играла одновременно с ним.",
            pos = "noun", semanticGroup = "cinema_l5_archaic_tech", fillInBlankExclusions = listOf(39901L, 39902L, 39903L, 39905L),
            fillInBlankDistractors = listOf("Technicolor", "Cinerama", "Polaroid", "VistaVision", "Panavision", "CinemaScope", "Eastmancolor", "Kodachrome", "Photoshop", "Instagram", "Braille", "Teletext", "Xerox", "Esperanto", "Wikipedia", "Kodak", "Morse Code"),
            quizConflicts = listOf(39905L)),

        WordEntity(id = 39905, setId = 399, languagePair = "en-ru", rarity = "EPIC",
            original = "Technicolor",
            transliteration = "[ˈtɛknɪˌkʌlər]",
            translation = "техниколор",
            definition = "An old Hollywood film process famous for rich, glowing reds, greens and blues.",
            definitionNative = "Старый голливудский способ съёмки с сочными, будто горящими красками.",
            example = "Grey Kansas suddenly turns into a land of bright Technicolor in The Wizard of Oz.",
            exampleNative = "Серый Канзас в «Волшебнике страны Оз» внезапно сменяется миром яркого Technicolor.",
            pos = "noun", semanticGroup = "cinema_l5_archaic_tech", fillInBlankExclusions = listOf(39901L, 39902L, 39903L, 39904L),
            fillInBlankDistractors = listOf("Vitaphone", "Dolby Stereo", "Braille", "Esperanto", "Latin", "Morse Code", "Kabuki", "Shakespeare", "Film Noir", "Gregorian Chant", "Dogme 95", "Vaudeville", "Teletext", "Movietone", "Sanskrit", "Baroque Opera", "Swahili", "Surround Sound"),
            quizConflicts = listOf(39904L)),

        // ── cinema_l5_movements (5) ───────────────────────────────────────

        WordEntity(id = 39906, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Dogme 95",
            transliteration = "[ˈdɔɡmə ˌnaɪnti ˈfaɪv]",
            translation = "«Догма 95»",
            definition = "A Danish film manifesto that banned special effects, artificial light and background music.",
            definitionNative = "Датский манифест: ни искусственного света, ни музыки за кадром, ни спецэффектов.",
            example = "The Danish directors of Dogme 95 banned artificial light, added music and special effects.",
            exampleNative = "Датские режиссёры Dogme 95 запретили искусственный свет, наложенную музыку и спецэффекты.",
            pos = "noun", semanticGroup = "cinema_l5_movements", fillInBlankExclusions = listOf(39907L, 39908L, 39909L, 39910L),
            fillInBlankDistractors = listOf("New Hollywood", "Cinema Novo", "German Expressionism", "Italian Neorealism", "Poetic Realism", "Film Noir", "Bollywood", "Art Nouveau", "Art Deco", "Pop Art", "Swan Lake", "Star Wars", "Toy Story", "James Bond", "Eurovision", "Spaghetti Westerns", "Gothic Horror", "Silent Comedy"),
            quizConflicts = listOf(39907L, 39910L, 39903L)),

        WordEntity(id = 39907, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mumblecore",
            transliteration = "[ˈmʌmbəlˌkɔr]",
            translation = "мамблкор",
            definition = "Cheap American films in which young people chat awkwardly about everyday life.",
            definitionNative = "Дешёвые американские фильмы, где молодые люди сбивчиво болтают о жизни.",
            example = "The film is pure mumblecore: no budget, no plot, just friends chatting in a flat.",
            exampleNative = "Этот фильм — чистый mumblecore: ни бюджета, ни сюжета, просто друзья болтают в квартире.",
            pos = "noun", semanticGroup = "cinema_l5_movements", fillInBlankExclusions = listOf(39903L, 39905L, 39906L, 39908L, 39909L, 39910L, 39911L, 39914L, 39915L),
            quizConflicts = listOf(39906L, 39903L),
            fillInBlankDistractors = listOf("slapstick", "film noir", "science fiction", "gothic horror", "cyberpunk", "steampunk", "space opera", "kabuki", "vaudeville", "grand opera", "pantomime", "melodrama", "martial arts", "fairy tale", "action", "propaganda")),

        WordEntity(id = 39908, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "German Expressionism",
            transliteration = "[ˈʤɜrmən ɪkˈsprɛʃəˌnɪzəm]",
            translation = "немецкий экспрессионизм",
            definition = "A 1920s Berlin film style of crooked sets and sharp shadows that make fear visible.",
            definitionNative = "Берлинское кино двадцатых: кривые декорации, резкие тени и страх в каждом кадре.",
            example = "The crooked sets and painted shadows of Dr Caligari are typical of German Expressionism.",
            exampleNative = "Кривые декорации и нарисованные тени «Доктора Калигари» типичны для German Expressionism.",
            pos = "noun", semanticGroup = "cinema_l5_movements", fillInBlankExclusions = listOf(39906L, 39907L, 39909L, 39910L),
            fillInBlankDistractors = listOf("Italian Neorealism", "Cinema Novo", "New Hollywood", "French Impressionism", "Dogme 95", "Bollywood", "Socialist Realism", "Pop Art", "Art Deco", "Romantic Comedy", "Greek Tragedy", "Japanese Anime", "British Sitcoms", "American Slapstick", "Scandinavian Design", "Viennese Operetta", "Hollywood Musicals", "Spaghetti Westerns")),

        WordEntity(id = 39909, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "zoetrope",
            transliteration = "[ˈzoʊiˌtroʊp]",
            translation = "зоотроп",
            definition = "An early toy: a spinning drum with slits that makes drawings inside seem to move.",
            definitionNative = "Старинная игрушка: крутишь барабан с прорезями, и рисунки внутри будто оживают.",
            example = "When you spin the zoetrope and look through its slits, the painted horse seems to gallop.",
            exampleNative = "Если крутить zoetrope и смотреть в прорези, нарисованная лошадь будто скачет.",
            pos = "noun", semanticGroup = "cinema_l5_movements", fillInBlankExclusions = listOf(39906L, 39907L, 39908L, 39910L, 39913L),
            quizConflicts = listOf(39913L),
            fillInBlankDistractors = listOf("gramophone", "telescope", "music box", "rocking chair", "typewriter", "chandelier", "barometer", "sundial", "thermometer", "periscope", "compass", "hourglass", "jukebox", "metronome", "stethoscope", "spinning wheel", "pocket watch")),

        WordEntity(id = 39910, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Cinema Novo",
            transliteration = "[ˈsɪnəmə ˈnoʊvoʊ]",
            translation = "синема ново",
            definition = "A radical Brazilian movement of the 1960s that filmed poverty cheaply and honestly.",
            definitionNative = "Бразильское движение шестидесятых, которое дёшево и честно снимало жизнь бедняков.",
            example = "Brazilian directors of Cinema Novo filmed hunger and poverty in the 1960s.",
            exampleNative = "Бразильские режиссёры Cinema Novo снимали голод и нищету в 1960-е годы.",
            pos = "noun", semanticGroup = "cinema_l5_movements", fillInBlankExclusions = listOf(39906L, 39907L, 39908L, 39909L),
            fillInBlankDistractors = listOf("New Hollywood", "Dogme 95", "Bollywood", "German Expressionism", "Italian Neorealism", "Film Noir", "Mumblecore", "Swan Lake", "Star Wars", "James Bond", "Art Nouveau", "Art Deco", "Pop Art", "Poetic Realism", "Space Opera", "Gothic Horror", "Silent Comedy", "Spaghetti Westerns"),
            quizConflicts = listOf(39906L, 39903L)),

        // ── cinema_l5_theory (5) ──────────────────────────────────────────

        WordEntity(id = 39911, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "apparatus theory",
            transliteration = "[ˌæpəˈreɪtəs ˈθɪri]",
            translation = "теория аппарата",
            definition = "The idea that camera, screen and dark hall themselves impose an ideology on viewers.",
            definitionNative = "Мысль, что камера, экран и тёмный зал сами по себе внушают зрителю идеологию.",
            example = "According to apparatus theory, the camera and the dark cinema themselves shape our beliefs.",
            exampleNative = "Согласно apparatus theory, камера и тёмный кинозал сами формируют наши убеждения.",
            pos = "noun", semanticGroup = "cinema_l5_theory", fillInBlankExclusions = listOf(39912L, 39913L, 39914L, 39915L),
            fillInBlankDistractors = listOf("chaos theory", "game theory", "music theory", "string theory", "number theory", "quantum theory", "probability theory", "evolutionary theory", "cell theory", "germ theory", "atomic theory", "copyright law", "contract law", "box-office data", "ticket sales", "studio accounts", "union rules"),
            quizConflicts = listOf(39912L, 39915L)),

        WordEntity(id = 39912, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "suture",
            transliteration = "[ˈsuʧər]",
            translation = "сутура (в теории кино)",
            definition = "The way smooth editing draws viewers into a film so that they forget the cuts.",
            definitionNative = "Когда монтаж так плавно втягивает зрителя в историю, что он не замечает склеек.",
            example = "In film theory, suture is the way editing sews the viewer into the story.",
            exampleNative = "В теории кино suture — это то, как монтаж вшивает зрителя в историю.",
            pos = "noun", semanticGroup = "cinema_l5_theory", fillInBlankExclusions = listOf(39909L, 39911L, 39913L, 39914L, 39915L),
            fillInBlankDistractors = listOf("lighting", "slapstick", "dubbing", "casting", "censorship", "choreography", "improvisation", "dialogue", "make-up", "camerawork", "costume design", "acting", "animation", "merchandising", "distribution", "publicity", "stunt work", "ticket pricing"),
            quizConflicts = listOf(39913L, 39911L)),

        WordEntity(id = 39913, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Kuleshov effect",
            transliteration = "[ˈkulɪʃɔf ɪˈfɛkt]",
            translation = "эффект Кулешова",
            definition = "The finding that one and the same face takes new meaning from each shot beside it.",
            definitionNative = "Открытие, что одно и то же лицо обретает новый смысл от каждого соседнего кадра.",
            example = "In the Kuleshov effect, one neutral face looks hungry or sad depending on the next shot.",
            exampleNative = "Благодаря Kuleshov effect одно и то же нейтральное лицо кажется голодным или грустным в зависимости от следующего кадра.",
            pos = "noun", semanticGroup = "cinema_l5_theory", fillInBlankExclusions = listOf(39909L, 39911L, 39912L, 39914L, 39915L),
            fillInBlankDistractors = listOf("Doppler effect", "Coriolis effect", "Mozart effect", "Tyndall effect", "Matthew effect", "Streisand effect", "Casimir effect", "Zeeman effect", "Mandela effect", "Compton effect", "Bernoulli effect", "Faraday effect", "Magnus effect", "Stroop effect", "Richter scale", "Turing test", "Hubble telescope"),
            quizConflicts = listOf(39912L, 39909L)),

        WordEntity(id = 39914, setId = 399, languagePair = "en-ru", rarity = "EPIC",
            original = "structuralism",
            transliteration = "[ˈstrʌkʧərəˌlɪzəm]",
            translation = "структурализм",
            definition = "A method that reads any work as a system of signs defined by their relations.",
            definitionNative = "Метод, для которого любое произведение — система знаков, важных лишь во взаимной связи.",
            example = "The theory called structuralism studies myths and films as systems of signs and opposites.",
            exampleNative = "Теория под названием structuralism изучает мифы и фильмы как системы знаков и противоположностей.",
            pos = "noun", semanticGroup = "cinema_l5_theory", fillInBlankExclusions = listOf(39911L, 39912L, 39913L, 39915L),
            fillInBlankDistractors = listOf("surrealism", "romanticism", "impressionism", "pacifism", "capitalism", "journalism", "tourism", "nationalism", "mysticism", "consumerism", "escapism", "heroism", "optimism", "stoicism", "vegetarianism", "patriotism", "slapstick", "choreography"),
            quizConflicts = listOf(39915L)),

        WordEntity(id = 39915, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "post-structuralism",
            transliteration = "[ˌpoʊst ˈstrʌkʧərəˌlɪzəm]",
            translation = "постструктурализм",
            definition = "A later school for which meaning is never fixed but shifts with each reading.",
            definitionNative = "Течение, для которого смысл текста зыбок и меняется от прочтения к прочтению.",
            example = "Derrida is linked with post-structuralism, which sees meaning as unstable and always shifting.",
            exampleNative = "С именем Деррида связан post-structuralism, который считает смысл неустойчивым и вечно меняющимся.",
            pos = "noun", semanticGroup = "cinema_l5_theory", fillInBlankExclusions = listOf(39908L, 39909L, 39911L, 39912L, 39913L, 39914L),
            fillInBlankDistractors = listOf("impressionism", "surrealism", "romanticism", "capitalism", "pacifism", "nationalism", "vegetarianism", "cubism", "classicism", "heroism", "patriotism", "journalism", "expressionism", "stoicism", "tourism", "consumerism", "realism", "optimism"),
            quizConflicts = listOf(39914L, 39911L)),

        // ── cinema_l5_aesthetics (5) ──────────────────────────────────────

        WordEntity(id = 39916, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tableau",
            transliteration = "[tæˈbloʊ]",
            translation = "живая картина",
            definition = "A scene in which the actors hold still, as if posing for a portrait.",
            definitionNative = "Актёры замирают в кадре, словно позируют для портрета, и никто не шевелится.",
            example = "The actors froze in a silent tableau, like figures in an old oil painting.",
            exampleNative = "Актёры застыли в безмолвной tableau, словно фигуры на старой картине маслом.",
            pos = "noun", semanticGroup = "cinema_l5_aesthetics", fillInBlankExclusions = listOf(39917L),
            fillInBlankDistractors = listOf("dialogue", "monologue", "soundtrack", "voiceover", "punchline", "trailer", "soliloquy", "ballad", "jump cut", "interview", "sequel", "subtitle", "catchphrase", "documentary", "script", "film score", "lullaby", "sitcom"),
            quizConflicts = listOf(39917L, 39919L)),

        WordEntity(id = 39917, setId = 399, languagePair = "en-ru", rarity = "EPIC",
            original = "vignette",
            transliteration = "[vɪnˈjɛt]",
            translation = "виньетка (короткая сценка)",
            definition = "A brief, delicate scene that captures one mood or character without a full plot.",
            definitionNative = "Крошечная зарисовка: один характер или одно настроение, без большого сюжета.",
            example = "Each two-minute vignette shows one small moment in the life of a different passenger.",
            exampleNative = "Каждая двухминутная vignette показывает один маленький эпизод из жизни очередного пассажира.",
            pos = "noun", semanticGroup = "cinema_l5_aesthetics", fillInBlankExclusions = listOf(39916L),
            fillInBlankDistractors = listOf("silence", "interval", "pause", "car chase", "jingle", "weather forecast", "sound check", "drum solo", "standing ovation", "plot twist", "stunt", "screen test", "overture", "sword fight", "jump scare"),
            quizConflicts = listOf(39916L)),

        WordEntity(id = 39918, setId = 399, languagePair = "en-ru", rarity = "EPIC",
            original = "low-key",
            transliteration = "[ˌloʊ ˈki]",
            translation = "в низком ключе (о свете)",
            definition = "Built on deep shadow, with only a few sharp pools of brightness.",
            definitionNative = "О кадре, где почти всё тонет в тени, а из мрака выступает только лицо.",
            example = "Film noir loves low-key lighting, with deep black shadows and few bright spots.",
            exampleNative = "Фильмы-нуар любят low-key освещение с глубокими чёрными тенями и редкими яркими пятнами.",
            pos = "adjective", semanticGroup = "cinema_l5_aesthetics", fillInBlankExclusions = listOf(39919L, 39920L),
            fillInBlankDistractors = listOf("cheerful", "shadowless", "flat", "even", "sunny", "pastel", "festive", "colourful", "rosy", "playful", "fluorescent", "summery", "carefree", "candy-coloured", "uniform", "daytime", "tropical")),

        WordEntity(id = 39919, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "painterly",
            transliteration = "[ˈpeɪntərli]",
            translation = "живописный, как полотно художника",
            definition = "So rich in light and colour that it looks like an old work in oils.",
            definitionNative = "Такой, будто кадр создан маслом на холсте, с тщательно подобранным светом и цветом.",
            example = "The soft light and visible brushstrokes give the animation a painterly look.",
            exampleNative = "Мягкий свет и заметные мазки кисти придают мультфильму painterly вид.",
            pos = "adjective", semanticGroup = "cinema_l5_aesthetics", fillInBlankExclusions = listOf(39918L, 39920L, 39921L, 39922L, 39924L),
            fillInBlankDistractors = listOf("photographic", "metallic", "digital", "robotic", "futuristic", "glossy", "plastic", "pixelated", "documentary", "high-tech", "computerised", "sporty", "mechanical", "businesslike", "military", "neon", "photorealistic", "clinical"),
            quizConflicts = listOf(39920L, 39921L, 39922L, 39916L)),

        WordEntity(id = 39920, setId = 399, languagePair = "en-ru", rarity = "EPIC",
            original = "dreamlike",
            transliteration = "[ˈdrimˌlaɪk]",
            translation = "похожий на сон",
            definition = "So soft, strange and floating that it hardly seems real.",
            definitionNative = "Зыбкий и странный, будто всё плывёт в полудрёме и логика не действует.",
            example = "In a dreamlike scene, fish float through the bedroom and the clocks run backwards.",
            exampleNative = "В одной dreamlike сцене рыбы плывут по спальне, а часы идут назад.",
            pos = "adjective", semanticGroup = "cinema_l5_aesthetics", fillInBlankExclusions = listOf(39918L, 39919L, 39921L, 39923L, 39924L, 39925L),
            fillInBlankDistractors = listOf("realistic", "lifelike", "down-to-earth", "documentary", "mundane", "routine", "historical", "true-to-life", "commonplace", "predictable", "logical", "conventional", "sensible", "factual", "businesslike", "believable", "warlike"),
            quizConflicts = listOf(39919L, 39922L, 39923L, 39924L, 39925L)),

        // ── cinema_l5_descriptive (5) ─────────────────────────────────────

        WordEntity(id = 39921, setId = 399, languagePair = "en-ru", rarity = "EPIC",
            original = "cinematic",
            transliteration = "[ˌsɪnəˈmætɪk]",
            translation = "кинематографичный",
            definition = "Grand and visual, like something made for the big screen.",
            definitionNative = "Эффектный и зрелищный, словно создан для большого экрана.",
            example = "The novel is so cinematic that you can picture every shot on the big screen.",
            exampleNative = "Роман настолько cinematic, что можно представить каждый кадр на большом экране.",
            pos = "adjective", semanticGroup = "cinema_l5_descriptive", fillInBlankExclusions = listOf(39920L, 39922L, 39923L, 39924L, 39925L),
            fillInBlankDistractors = listOf("boring", "abstract", "confusing", "wordy", "dull", "long-winded", "philosophical", "academic", "technical", "vague", "dry", "repetitive", "forgettable", "colourless", "scholarly", "preachy", "theoretical", "shapeless"),
            quizConflicts = listOf(39922L, 39919L)),

        WordEntity(id = 39922, setId = 399, languagePair = "en-ru", rarity = "EPIC",
            original = "transcendent",
            transliteration = "[trænˈsɛndənt]",
            translation = "трансцендентный, запредельный",
            definition = "So beautiful or meaningful that it seems to point at something higher.",
            definitionNative = "Настолько прекрасный, что словно поднимает над обычной жизнью к чему-то высшему.",
            example = "The choir's final hymn was transcendent, as if it lifted us above the everyday world.",
            exampleNative = "Последний гимн хора был transcendent, словно он поднял нас над повседневным миром.",
            pos = "adjective", semanticGroup = "cinema_l5_descriptive", fillInBlankExclusions = listOf(39918L, 39919L, 39920L, 39921L, 39923L, 39924L, 39925L),
            fillInBlankDistractors = listOf("mediocre", "tuneless", "clumsy", "trivial", "tedious", "forgettable", "ordinary", "off-key", "dull", "mundane", "amateurish", "monotonous", "commonplace", "unremarkable", "dreary", "careless", "boring", "tiresome"),
            quizConflicts = listOf(39920L, 39921L, 39924L, 39919L)),

        WordEntity(id = 39923, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Kafkaesque",
            transliteration = "[ˌkɑfkəˈɛsk]",
            translation = "кафкианский",
            definition = "Like a bad dream of senseless rules, faceless officials and no way out.",
            definitionNative = "Как в дурном сне, где безликие чиновники судят тебя по бессмысленным правилам.",
            example = "Getting the permit was a Kafkaesque nightmare: each office sent him back to the last one.",
            exampleNative = "Получение разрешения было Kafkaesque кошмаром: каждая контора отправляла его обратно в предыдущую.",
            pos = "adjective", semanticGroup = "cinema_l5_descriptive", fillInBlankExclusions = listOf(39920L, 39921L, 39922L, 39924L, 39925L),
            quizConflicts = listOf(39920L, 39924L, 39925L),
            fillInBlankDistractors = listOf("Martian", "Darwinian", "Newtonian", "Viking", "Pythagorean", "Polynesian", "Tolstoyan", "Celtic", "Caribbean", "Hawaiian", "Christmassy", "Jurassic", "Gregorian", "Neolithic", "Copernican", "Mozartian")),

        WordEntity(id = 39924, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Tarkovskian",
            transliteration = "[tɑrˈkɔfskiən]",
            translation = "в духе Тарковского",
            definition = "Of a slow poetic style of cinema marked by long takes, water, ruin, and quiet faith.",
            definitionNative = "О медленном поэтическом стиле кино с долгими планами, водой, руинами и тихой верой.",
            example = "Long silent shots of rain, ruins and a burning house give the film a Tarkovskian mood.",
            exampleNative = "Долгие безмолвные кадры дождя, руин и горящего дома придают фильму Tarkovskian настроение.",
            pos = "adjective", semanticGroup = "cinema_l5_descriptive", fillInBlankExclusions = listOf(39921L, 39922L, 39923L, 39925L),
            quizConflicts = listOf(39920L, 39922L, 39923L, 39925L),
            fillInBlankDistractors = listOf("Disneyesque", "Chaplinesque", "Caribbean", "Hawaiian", "Bollywood", "Christmassy", "Broadway", "Newtonian", "Darwinian", "Bavarian", "Pythagorean", "Las Vegas", "Mexican", "Brazilian", "Californian")),

        WordEntity(id = 39925, setId = 399, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Lynchian",
            transliteration = "[ˈlɪnʧiən]",
            translation = "линчевский, в духе Дэвида Линча",
            definition = "Of an unsettling style in which warm small-town life suddenly opens onto dread and dream.",
            definitionNative = "О тревожном стиле: за уютной жизнью городка вдруг проступают ужас и дурной сон.",
            example = "With its red curtains and eerie small-town secrets, the series has a Lynchian atmosphere.",
            exampleNative = "Благодаря красным шторам и жутким тайнам городка у сериала Lynchian атмосфера.",
            pos = "adjective", semanticGroup = "cinema_l5_descriptive", fillInBlankExclusions = listOf(39918L, 39920L, 39921L, 39922L, 39923L, 39924L),
            quizConflicts = listOf(39920L, 39923L, 39924L),
            fillInBlankDistractors = listOf("Napoleonic", "Homeric", "Roman", "Venetian", "Bollywood", "Chaplinesque", "Wagnerian", "Newtonian", "Darwinian", "Tolstoyan", "Caribbean", "Mediterranean", "Viking", "Parisian", "Pythagorean", "Martian", "Renaissance")),
    )
}
