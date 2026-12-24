package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Кино и сериалы (L4, RARE+EPIC).
 *
 * Set 398: «Кино и сериалы» — профессиональный.
 *          Продвинутые операторские/монтажные техники (depth of field, rack focus,
 *          match cut, long take, shallow focus), теория жанров (genre conventions,
 *          monomyth, narratology, stock character, world-building), углублённая
 *          индустрия (greenlight, in development, principal photography, theatrical
 *          run, residuals), история кино (silent era, New Hollywood, French New Wave,
 *          Italian neorealism, Soviet Montage), критическая теория (reception theory,
 *          gaze theory, formalism, structuralism, spectatorship) — лексика B2-C1
 *          для разговоров о фильмах на уровне статьи в Sight & Sound или Cahiers
 *          du Cinéma.
 *
 * Тема «Кино и сериалы» — продолжение L1 (set 395), L2 (set 396), L3 (set 397).
 * Все 25 слов проверены grep'ом по `original = "..."` против WordDataEnglish*.kt:
 *   - Кандидаты, оказавшиеся занятыми и заменённые: tracking shot (Expanded),
 *     post-production (EntertainmentL4), mise-en-scène (EntertainmentL5),
 *     ideology (Abstract set 42 — иной топик, но во избежание путаницы),
 *     paradigm (set 59 academic), nouvelle vague (Expanded), premiere (Expanded),
 *     archetypal (есть archetype в set 225), tropes (есть trope в EntL1L2L3),
 *     narrative tradition (есть narrative arc в set 245), cinephilia
 *     (есть cinephile в CinemaL3 — однокоренное в смежном сете темы), semiotics
 *     (есть semiotic reading в EntertainmentL5).
 *   - Принятые: depth of field, rack focus, match cut, long take, shallow focus,
 *     genre conventions, monomyth, narratology, stock character, world-building,
 *     greenlight, in development, principal photography, theatrical run, residuals,
 *     silent era, New Hollywood, French New Wave, Italian neorealism, Soviet Montage,
 *     reception theory, gaze theory, formalism, structuralism, spectatorship.
 *
 * Распределение редкости: 17 EPIC + 8 RARE — два смежных уровня (B2 + C1).
 *
 * SemanticGroups (5 × 5):
 *   cinema_l4_techniques_advanced — depth of field, rack focus, match cut,
 *                                   long take, shallow focus
 *   cinema_l4_genre_studies       — genre conventions, monomyth, narratology,
 *                                   stock character, world-building
 *   cinema_l4_industry_advanced   — greenlight, in development,
 *                                   principal photography, theatrical run,
 *                                   residuals
 *   cinema_l4_history             — silent era, New Hollywood, French New Wave,
 *                                   Italian neorealism, Soviet Montage
 *   cinema_l4_critique_advanced   — reception theory, gaze theory, formalism,
 *                                   structuralism, spectatorship
 *
 * Word IDs: setId × 100 + position (39801..39825).
 *
 * fillInBlankExclusions / isFillInBlankSafe — не выставлены здесь (defaults в
 * WordEntity). FILL_IN_BLANK pipeline инжектит их централизованно после wave;
 * если поставить их заранее, pipeline пропустит запись (известный баг).
 */
object WordDataEnglishCinemaL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 398,
            languagePair = "en-ru",
            orderIndex = 398,
            name = "Кино и сериалы",
            description = "Продвинутые техники, история, теория жанров и критика",
            topic = "Кино и сериалы",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 398 — Кино и сериалы: профессиональный (L4, RARE+EPIC)       ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── cinema_l4_techniques_advanced (5) ─────────────────────────────

        WordEntity(id = 39801, setId = 398, languagePair = "en-ru", rarity = "RARE",
            original = "depth of field", transliteration = "[dɛpθ əv fild]", translation = "глубина резкости",
            definition = "The range of distance within which things in a shot look sharp, not blurred.",
            definitionNative = "Расстояние, в пределах которого предметы в кадре выходят чёткими, а не размытыми.",
            example = "The portrait has a shallow depth of field: the face is sharp, the background blurred.",
            exampleNative = "У портрета малая depth of field: лицо резкое, а фон размыт.",
            pos = "noun", semanticGroup = "cinema_l4_techniques_advanced", fillInBlankExclusions = listOf(39802L, 39803L, 39804L, 39805L),
            fillInBlankDistractors = listOf("focal length", "frame rate", "aspect ratio", "shutter speed", "running time", "film score", "jump cut", "voiceover", "plot twist", "dolly shot", "sound effect", "title card", "storyboard", "screen test", "stunt double", "film set", "subtitle", "freeze frame"),
            quizConflicts = listOf(39802L, 39805L)),

        WordEntity(id = 39802, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "rack focus", transliteration = "[ræk ˈfoʊkəs]", translation = "перевод фокуса",
            definition = "A trick where the lens shifts sharpness from one object to another mid-shot.",
            definitionNative = "Приём, когда чёткость на глазах у зрителя уходит с одного предмета на другой.",
            example = "In a single shot, a rack focus moves the sharpness from the gun to her face.",
            exampleNative = "В одном кадре rack focus переносит резкость с пистолета на её лицо.",
            pos = "noun", semanticGroup = "cinema_l4_techniques_advanced", fillInBlankExclusions = listOf(39801L, 39803L, 39804L, 39805L),
            fillInBlankDistractors = listOf("dolly shot", "crane shot", "freeze frame", "voiceover", "film score", "sound effect", "plot twist", "casting call", "stunt double", "costume change", "title card", "fight scene", "screen test", "jump cut", "long take", "soundtrack", "subtitle", "monologue"),
            quizConflicts = listOf(39801L, 39805L)),

        WordEntity(id = 39803, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "match cut", transliteration = "[mæʧ kʌt]", translation = "монтажная склейка по сходству",
            definition = "A clever edit where two shots line up by shape or motion to feel like one.",
            definitionNative = "Переход, при котором, скажем, летящий мяч сменяется такой же круглой луной.",
            example = "The match cut links two similar shapes: a round wheel turns straight into a full moon.",
            exampleNative = "Этот match cut связывает две похожие формы: круглое колесо сразу превращается в полную луну.",
            pos = "noun", semanticGroup = "cinema_l4_techniques_advanced", fillInBlankExclusions = listOf(39801L, 39802L, 39804L, 39805L),
            fillInBlankDistractors = listOf("long take", "freeze frame", "voiceover", "film score", "sound effect", "plot hole", "stunt double", "title card", "monologue", "punchline", "cliffhanger", "casting call", "screen test", "running time", "catchphrase", "soundtrack", "box office", "spotlight"),
            quizConflicts = listOf(39820L)),

        WordEntity(id = 39804, setId = 398, languagePair = "en-ru", rarity = "RARE",
            original = "long take", translation = "длинный непрерывный план",
            transliteration = "[lɔŋ teɪk]",
            definition = "A single shot that runs without a cut for many minutes at a time.",
            definitionNative = "Один кадр, что идёт без монтажной склейки помногу минут подряд.",
            example = "The camera follows her for ten minutes without one cut in a single long take.",
            exampleNative = "Камера следует за ней десять минут без единой склейки, одним long take.",
            pos = "noun", semanticGroup = "cinema_l4_techniques_advanced", fillInBlankExclusions = listOf(39801L, 39802L, 39803L, 39805L),
            fillInBlankDistractors = listOf("jump cut", "smash cut", "match cut", "freeze frame", "still photo", "voiceover", "title card", "film score", "sound effect", "punchline", "radio play", "costume", "catchphrase", "film poster", "subtitle", "photograph", "casting call", "cinema ticket")),

        WordEntity(id = 39805, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "shallow focus", transliteration = "[ˈʃæloʊ ˈfoʊkəs]", translation = "малая глубина резкости",
            definition = "A look where only one plane is sharp while everything else dissolves softly.",
            definitionNative = "Когда чёткое в кадре что-то одно — скажем, лицо, — а всё прочее расплывается.",
            example = "Thanks to shallow focus, only her eyes are sharp, and everything behind them is a blur.",
            exampleNative = "Благодаря shallow focus резкие только её глаза, а всё за ними размыто.",
            pos = "noun", semanticGroup = "cinema_l4_techniques_advanced", fillInBlankExclusions = listOf(39801L, 39802L, 39803L, 39804L),
            fillInBlankDistractors = listOf("deep focus", "slow motion", "stop motion", "fast cutting", "method acting", "surround sound", "background music", "voice acting", "stunt work", "product placement", "dubbing", "improvisation", "clever dialogue", "motion capture", "choreography", "comic relief"),
            quizConflicts = listOf(39801L, 39802L)),

        // ── cinema_l4_genre_studies (5) ───────────────────────────────────

        WordEntity(id = 39806, setId = 398, languagePair = "en-ru", rarity = "RARE",
            original = "genre conventions", transliteration = "[ˈʒɑnrə kənˈvɛnʃənz]", translation = "жанровые условности",
            definition = "The unwritten rules an audience expects a certain kind of film to follow.",
            definitionNative = "Негласные правила, соблюдения которых зритель ждёт от вестерна или детектива.",
            example = "The lone rider and the duel at noon are typical genre conventions of the western.",
            exampleNative = "Одинокий всадник и дуэль в полдень — типичные genre conventions вестерна.",
            pos = "noun", semanticGroup = "cinema_l4_genre_studies", fillInBlankExclusions = listOf(39807L, 39808L, 39809L, 39810L),
            fillInBlankDistractors = listOf("film critics", "sound effects", "ticket sales", "costume designers", "stunt doubles", "end credits", "film festivals", "camera lenses", "running times", "target audiences", "film posters", "release dates", "casting calls", "film studios", "aspect ratios", "shooting schedules", "production costs", "opening nights"),
            quizConflicts = listOf(39809L, 39807L)),

        WordEntity(id = 39807, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "monomyth", transliteration = "[ˈmɑnəˌmɪθ]", translation = "мономиф (путь героя)",
            definition = "Campbell's idea of one shared story shape behind every hero tale on Earth.",
            definitionNative = "Идея Кэмпбелла: в основе преданий всех народов лежит один и тот же сюжет.",
            example = "Star Wars follows the monomyth: a hero leaves home, faces trials and returns changed.",
            exampleNative = "«Звёздные войны» следуют схеме monomyth: герой покидает дом, проходит испытания и возвращается другим.",
            pos = "noun", semanticGroup = "cinema_l4_genre_studies", fillInBlankExclusions = listOf(39806L, 39808L, 39809L, 39810L),
            fillInBlankDistractors = listOf("voiceover", "soundtrack", "epilogue", "punchline", "catchphrase", "plot hole", "cliffhanger", "monologue", "love triangle", "anticlimax", "film score", "spotlight", "premiere", "cameo", "subtitle", "blooper", "parody", "close-up"),
            quizConflicts = listOf(39808L, 39809L, 39806L)),

        WordEntity(id = 39808, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "narratology", transliteration = "[ˌnɛrəˈtɑləʤi]", translation = "нарратология (наука о повествовании)",
            definition = "The branch of theory that studies how stories are built and how they work.",
            definitionNative = "Раздел теории, что изучает, как истории устроены и как они работают.",
            example = "In her course on narratology, students analyse how stories are told and who tells them.",
            exampleNative = "На её курсе по narratology студенты разбирают, как рассказаны истории и кто их рассказывает.",
            pos = "noun", semanticGroup = "cinema_l4_genre_studies", fillInBlankExclusions = listOf(39806L, 39807L, 39809L, 39810L, 39821L, 39823L, 39824L),
            fillInBlankDistractors = listOf("costume design", "set design", "sound recording", "film marketing", "copyright law", "stage lighting", "acoustics", "phonetics", "typography", "musicology", "choreography", "architecture", "geology", "statistics", "stunt work", "stage make-up", "ballet", "spelling"),
            quizConflicts = listOf(39823L, 39807L)),

        WordEntity(id = 39809, setId = 398, languagePair = "en-ru", rarity = "RARE",
            original = "stock character", transliteration = "[stɑk ˈkɛrɪktər]", translation = "шаблонный персонаж",
            definition = "A familiar role figure — like the wise mentor — that audiences spot at once.",
            definitionNative = "Знакомая зрителю фигура без сюрпризов — мудрый наставник или ворчливый босс.",
            example = "The mad scientist with wild hair is a stock character in countless old horror films.",
            exampleNative = "Безумный учёный с растрёпанными волосами — stock character бесчисленных старых ужастиков.",
            pos = "noun", semanticGroup = "cinema_l4_genre_studies", fillInBlankExclusions = listOf(39806L, 39807L, 39808L, 39810L),
            fillInBlankDistractors = listOf("plot hole", "sound effect", "camera angle", "film score", "love triangle", "crime scene", "chase scene", "happy ending", "stunt double", "voice actor", "film critic", "box office", "film poster", "costume designer", "plot twist", "title song", "screen test", "musical number"),
            quizConflicts = listOf(39806L, 39807L)),

        WordEntity(id = 39810, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "world-building", transliteration = "[ˈwɜrldˌbɪldɪŋ]", translation = "построение вымышленного мира",
            definition = "The careful crafting of a fictional setting with its own rules and history.",
            definitionNative = "Когда автор придумывает целую страну или планету: её карту, языки и законы.",
            example = "Tolkien is famous for his world-building, with its invented languages, maps and legends.",
            exampleNative = "Толкин знаменит своим world-building с его придуманными языками, картами и легендами.",
            pos = "noun", semanticGroup = "cinema_l4_genre_studies", fillInBlankExclusions = listOf(39806L, 39807L, 39808L, 39809L),
            fillInBlankDistractors = listOf("camerawork", "stunt work", "slapstick", "acting", "tap dancing", "film-making", "voice acting", "stand-up comedy", "choreography", "costume design", "set design", "stage lighting", "puppetry", "proofreading", "sculpture", "juggling", "portrait painting", "improvisation")),

        // ── cinema_l4_industry_advanced (5) ───────────────────────────────

        WordEntity(id = 39811, setId = 398, languagePair = "en-ru", rarity = "RARE",
            original = "green light", transliteration = "[ˈɡrinˌlaɪt]", translation = "зелёный свет (одобрение проекта)",
            definition = "The studio's formal go-ahead that allows a film to enter real production.",
            definitionNative = "Официальное «да» от студии, после которого фильм начинают делать всерьёз.",
            example = "The studio finally gave the project the green light, so filming starts in May.",
            exampleNative = "Студия наконец дала проекту green light, так что съёмки начнутся в мае.",
            pos = "noun", semanticGroup = "cinema_l4_industry_advanced", fillInBlankExclusions = listOf(39813L, 39814L, 39815L),
            fillInBlankDistractors = listOf("box office", "soundtrack", "autograph", "screen test", "stunt double", "film poster", "voiceover", "plot twist", "rehearsal", "red carpet", "trailer", "sequel", "costume", "premiere", "monologue", "close-up", "subtitle", "punchline"),
            quizConflicts = listOf(39812L)),

        WordEntity(id = 39812, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "in development", transliteration = "[ɪn dɪˈvɛləpmənt]", translation = "в разработке (о проекте)",
            definition = "Still being written and planned, with no filming yet.",
            definitionNative = "Ещё на бумаге: сценарий пишут, деньги ищут, а камеры пока не включали.",
            example = "The film is still in development: there is no script, no cast and no director yet.",
            exampleNative = "Фильм всё ещё in development: пока нет ни сценария, ни актёров, ни режиссёра.",
            pos = "adjective", semanticGroup = "cinema_l4_industry_advanced",
            fillInBlankDistractors = listOf("in cinemas", "in colour", "in slow motion", "in stereo", "on screen", "on air", "on stage", "on DVD", "on tour", "in print", "out of print", "in focus", "in costume", "in tears", "on sale", "on television", "in the charts", "sold out"),
            quizConflicts = listOf(39811L, 39813L)),

        WordEntity(id = 39813, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "principal photography", transliteration = "[ˈprɪnsəpəl fəˈtɑɡrəfi]", translation = "основной съёмочный период",
            definition = "The main shooting phase when most of the film is actually filmed on set.",
            definitionNative = "Недели на площадке, когда актёры играют перед камерой почти весь фильм.",
            example = "After sixty days of shooting, principal photography was over and the cast flew home.",
            exampleNative = "После шестидесяти дней съёмок principal photography закончился, и актёры улетели домой.",
            pos = "noun", semanticGroup = "cinema_l4_industry_advanced", fillInBlankExclusions = listOf(39811L, 39814L, 39815L),
            fillInBlankDistractors = listOf("film criticism", "film distribution", "product placement", "subtitle translation", "film marketing", "script writing", "stage lighting", "surround sound", "copyright law", "costume design", "background music", "stand-up comedy", "ticket pricing", "poster design", "method acting", "film history", "voice training", "street theatre"),
            quizConflicts = listOf(39812L, 39814L)),

        WordEntity(id = 39814, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "theatrical run", transliteration = "[θiˈætrɪkəl rʌn]", translation = "прокат в кинотеатрах",
            definition = "The weeks a film spends showing in cinemas before it moves to TV or streaming.",
            definitionNative = "Недели, когда фильм идёт на большом экране, а не по телевизору или в сети.",
            example = "After a ten-week theatrical run, the film left cinemas and went to streaming.",
            exampleNative = "После десятинедельного theatrical run фильм ушёл из кинотеатров на стриминг.",
            pos = "noun", semanticGroup = "cinema_l4_industry_advanced", fillInBlankExclusions = listOf(39811L, 39813L, 39815L),
            fillInBlankDistractors = listOf("plot twist", "screen test", "sound check", "acting course", "dress rehearsal", "casting call", "script meeting", "camera test", "film score", "voiceover", "tea break", "press conference", "opening scene", "jump cut", "costume fitting", "flashback", "photo shoot", "standing ovation"),
            quizConflicts = listOf(39813L)),

        WordEntity(id = 39815, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "residuals", transliteration = "[rɪˈzɪʤuəlz]", translation = "отчисления за повторные показы",
            definition = "The ongoing pay actors and writers get whenever their old work runs again.",
            definitionNative = "Регулярные выплаты актёрам и сценаристам всякий раз, когда их старая работа идёт снова.",
            example = "The actors still earn residuals each time the old sitcom is repeated on television.",
            exampleNative = "Актёры до сих пор получают residuals каждый раз, когда старый ситком повторяют по телевизору.",
            pos = "noun", semanticGroup = "cinema_l4_industry_advanced", fillInBlankExclusions = listOf(39811L, 39813L, 39814L),
            fillInBlankDistractors = listOf("refunds", "loans", "subtitles", "auditions", "costumes", "rehearsals", "trailers", "props", "taxes", "invoices", "stuntmen", "sequels", "microphones", "spotlights", "parking fines", "understudies", "cinema tickets", "scripts")),

        // ── cinema_l4_history (5) ─────────────────────────────────────────

        WordEntity(id = 39816, setId = 398, languagePair = "en-ru", rarity = "RARE",
            original = "silent era", transliteration = "[ˈsaɪlənt ˈɪrə]", translation = "эпоха немого кино",
            definition = "The early decades of cinema before sound, when titles carried the dialogue.",
            definitionNative = "Первые десятилетия экрана, когда вместо голосов актёров зритель читал надписи.",
            example = "Chaplin was a star of the silent era, when films had no recorded voices.",
            exampleNative = "Чаплин был звездой silent era, когда в фильмах не было записанных голосов.",
            pos = "noun", semanticGroup = "cinema_l4_history", fillInBlankExclusions = listOf(39817L, 39818L, 39819L, 39820L),
            fillInBlankDistractors = listOf("digital age", "space age", "streaming era", "television era", "computer age", "internet age", "video era", "stone age", "ice age", "disco era", "information age", "new millennium", "nuclear age", "jet age", "late seventies", "early nineties", "swinging sixties")),

        WordEntity(id = 39817, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "New Hollywood", transliteration = "[nu ˈhɑliˌwʊd]", translation = "Новый Голливуд",
            definition = "The generation of young American directors who broke studio rules from the late 1960s.",
            definitionNative = "Молодые американские режиссёры, которые с конца 60-х ломали правила студий.",
            example = "The Godfather and Taxi Driver are classic American films of New Hollywood.",
            exampleNative = "«Крёстный отец» и «Таксист» — классические американские фильмы New Hollywood.",
            pos = "noun", semanticGroup = "cinema_l4_history", fillInBlankExclusions = listOf(39816L, 39818L, 39819L, 39820L),
            fillInBlankDistractors = listOf("Dogme 95", "Cinema Novo", "Italian Neorealism", "German Expressionism", "Soviet Montage", "Bollywood", "Poetic Realism", "Socialist Realism", "Art Nouveau", "Art Deco", "Pop Art", "Surrealism", "Romanticism", "Cubism", "Impressionism", "Baroque Opera", "Silent Comedy")),

        WordEntity(id = 39818, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "French New Wave", transliteration = "[frɛnʧ nu weɪv]", translation = "французская новая волна",
            definition = "A movement around 1960 whose Paris directors shot fast, cheaply and personally.",
            definitionNative = "Движение около 1960 года: молодые парижане снимали быстро, дёшево и по-своему.",
            example = "Godard and Truffaut made the French New Wave famous with films shot on Paris streets.",
            exampleNative = "Годар и Трюффо прославили French New Wave фильмами, снятыми на улицах Парижа.",
            pos = "noun", semanticGroup = "cinema_l4_history", fillInBlankExclusions = listOf(39816L, 39817L, 39819L, 39820L),
            fillInBlankDistractors = listOf("Czech New Wave", "British New Wave", "Hong Kong New Wave", "Harlem Renaissance", "Italian Renaissance", "Russian Avant-Garde", "Beat Generation", "Bolshoi Ballet", "Royal Ballet", "Industrial Revolution", "Ottoman Empire", "Roman Empire", "Bloomsbury Group", "Berlin Wall", "Cold War", "Baroque Era", "Silent Era")),

        WordEntity(id = 39819, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "Italian neorealism", transliteration = "[ɪˈtæljən ˌnioʊˈriəˌlɪzəm]", translation = "итальянский неореализм",
            definition = "Post-war cinema from Rome: real streets, ordinary people as actors, harsh truth.",
            definitionNative = "Послевоенное кино из Рима: живые улицы, непрофессиональные актёры, бедность без прикрас.",
            example = "Bicycle Thieves, shot on the poor streets of Rome, is a classic of Italian neorealism.",
            exampleNative = "Фильм «Похитители велосипедов», снятый на бедных улицах Рима, — классика Italian neorealism.",
            pos = "noun", semanticGroup = "cinema_l4_history", fillInBlankExclusions = listOf(39816L, 39817L, 39818L, 39820L),
            fillInBlankDistractors = listOf("German expressionism", "Soviet montage", "French surrealism", "American slapstick", "Japanese anime", "Indian melodrama", "Russian ballet", "Spanish flamenco", "Brazilian samba", "Viennese operetta", "American film noir", "Chinese opera", "Swedish pop", "Greek tragedy", "French impressionism", "Victorian melodrama", "British science fiction")),

        WordEntity(id = 39820, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "Soviet montage", transliteration = "[ˈsoʊviət mɒnˈtɑʒ]", translation = "советская школа монтажа",
            definition = "A 1920s Moscow movement that built meaning by clashing one shot against another.",
            definitionNative = "Подход Эйзенштейна и его коллег: новый смысл рождается, когда сталкиваются два кадра.",
            example = "Eisenstein's Battleship Potemkin, with its rapid editing, is a famous example of Soviet montage.",
            exampleNative = "«Броненосец „Потёмкин“» Эйзенштейна с его быстрыми склейками — знаменитый пример Soviet montage.",
            pos = "noun", semanticGroup = "cinema_l4_history", fillInBlankExclusions = listOf(39816L, 39817L, 39818L, 39819L),
            quizConflicts = listOf(39803L),
            fillInBlankDistractors = listOf("Italian neorealism", "German expressionism", "French surrealism", "American slapstick", "Japanese anime", "Indian melodrama", "French impressionism", "American film noir", "Chinese opera", "Victorian melodrama", "British science fiction", "Gothic horror", "Hollywood glamour", "Swedish pop", "Spanish flamenco", "Greek tragedy")),

        // ── cinema_l4_critique_advanced (5) ───────────────────────────────

        WordEntity(id = 39821, setId = 398, languagePair = "en-ru", rarity = "RARE",
            original = "reception theory", transliteration = "[rɪˈsɛpʃən ˈθɪri]", translation = "теория рецепции (восприятия)",
            definition = "The study of how different audiences make sense of the same film.",
            definitionNative = "Изучение того, как разные зрители понимают один и тот же фильм по-своему.",
            example = "According to reception theory, each audience finds its own meaning in the same film.",
            exampleNative = "Согласно reception theory, каждая аудитория находит в одном и том же фильме свой смысл.",
            pos = "noun", semanticGroup = "cinema_l4_critique_advanced", fillInBlankExclusions = listOf(39822L, 39823L, 39824L, 39825L),
            fillInBlankDistractors = listOf("chaos theory", "game theory", "colour theory", "music theory", "string theory", "number theory", "quantum theory", "probability theory", "evolutionary theory", "cell theory", "germ theory", "copyright law", "contract law", "box-office data", "ticket sales", "studio accounts", "union rules"),
            quizConflicts = listOf(39824L, 39825L, 39822L, 39823L)),

        WordEntity(id = 39822, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "gaze theory", transliteration = "[ɡeɪz ˈθɪri]", translation = "теория взгляда",
            definition = "A school that asks whose eyes the camera takes on and whose body it studies.",
            definitionNative = "Школа, что спрашивает, чьими глазами смотрит камера и чьё тело она изучает.",
            example = "Using gaze theory, she shows how the camera watches women through men's eyes.",
            exampleNative = "С помощью gaze theory она показывает, как камера смотрит на женщин глазами мужчин.",
            pos = "noun", semanticGroup = "cinema_l4_critique_advanced", fillInBlankExclusions = listOf(39821L, 39823L, 39824L, 39825L),
            fillInBlankDistractors = listOf("chaos theory", "game theory", "string theory", "colour theory", "music theory", "number theory", "germ theory", "cell theory", "quantum theory", "probability theory", "surround sound", "stage make-up", "film marketing", "sound editing", "product placement", "copyright law"),
            quizConflicts = listOf(39824L, 39825L, 39821L, 39823L)),

        WordEntity(id = 39823, setId = 398, languagePair = "en-ru", rarity = "RARE",
            original = "formalism", transliteration = "[ˈfɔrməˌlɪzəm]", translation = "формализм",
            definition = "An approach that reads a film through its shape, rhythm and craft, not its message.",
            definitionNative = "Подход критика, которому важнее, как фильм снят и смонтирован, чем о чём он.",
            example = "The critical method called formalism studies a film's technique and ignores its message.",
            exampleNative = "Критический метод под названием formalism изучает технику фильма и не обращает внимания на его идею.",
            pos = "noun", semanticGroup = "cinema_l4_critique_advanced", fillInBlankExclusions = listOf(39821L, 39822L, 39824L, 39825L),
            fillInBlankDistractors = listOf("surrealism", "romanticism", "impressionism", "pacifism", "capitalism", "journalism", "tourism", "nationalism", "mysticism", "idealism", "consumerism", "escapism", "heroism", "stoicism", "optimism", "slapstick", "melodrama", "choreography"),
            quizConflicts = listOf(39808L, 39824L, 39821L, 39822L)),

        WordEntity(id = 39824, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "psychoanalytic theory", transliteration = "[ˌsaɪkoʊˌænəˈlɪtɪk ˈθɪəri]", translation = "психоаналитическая теория",
            definition = "A school that reads a film through hidden desires, dreams and the work of the unconscious.",
            definitionNative = "Школа, что читает фильм через скрытые желания, сны и работу бессознательного.",
            example = "Drawing on Freud, psychoanalytic theory treats a film like a dream full of hidden desires.",
            exampleNative = "Опираясь на Фрейда, psychoanalytic theory рассматривает фильм как сон, полный скрытых желаний.",
            pos = "noun", semanticGroup = "cinema_l4_critique_advanced", fillInBlankExclusions = listOf(39821L, 39822L, 39823L, 39825L),
            fillInBlankDistractors = listOf("quantum theory", "chaos theory", "game theory", "music theory", "string theory", "evolutionary theory", "atomic theory", "probability theory", "monetary theory", "colour theory", "number theory", "cell theory", "electromagnetic theory", "copyright law", "sound editing", "film marketing", "costume design", "stage lighting"),
            quizConflicts = listOf(39825L, 39821L, 39822L, 39823L)),

        WordEntity(id = 39825, setId = 398, languagePair = "en-ru", rarity = "EPIC",
            original = "spectatorship", transliteration = "[spɛkˈteɪtərˌʃɪp]", translation = "зрительская позиция",
            definition = "The active role of the viewer in shaping what a film comes to mean.",
            definitionNative = "Активная роль того, кто смотрит фильм: он сам достраивает смысл картины.",
            example = "The study of spectatorship asks what viewers do and feel while watching a film.",
            exampleNative = "Исследования spectatorship выясняют, что делают и чувствуют зрители во время просмотра фильма.",
            pos = "noun", semanticGroup = "cinema_l4_critique_advanced", fillInBlankExclusions = listOf(39821L, 39822L, 39823L, 39824L),
            fillInBlankDistractors = listOf("citizenship", "leadership", "sponsorship", "ownership", "apprenticeship", "sportsmanship", "craftsmanship", "film finance", "copyright", "casting", "costume design", "set design", "stunt work", "choreography", "distribution", "screenwriting", "ticket pricing"),
            quizConflicts = listOf(39824L, 39821L, 39822L)),
    )
}
