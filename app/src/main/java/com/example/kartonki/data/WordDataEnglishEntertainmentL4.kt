package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Развлечения и досуг (level 4, профессиональный).
 *
 * Set 358: «Развлечения и досуг» — профессиональный (L4, EPIC + LEGENDARY):
 *          производство, фестивали, gaming-индустрия, streaming, креативные индустрии.
 *
 * Слова не повторяются с Entertainment L1L2L3 (351, 352, 353): заменены
 * speedrun → microtransaction, indie game → battle pass, binge-watch → simulcast,
 * чтобы исключить пересечения с уже существующими сетами темы.
 *
 * Cross-topic совпадения (допустимо — разные темы):
 *   - premiere (cinema, set 206) и foley (cinema, set 245) встречаются как
 *     отдельные слова; здесь идут многословные термины «world premiere» и
 *     «foley artist», что само по себе уникально и относится к теме
 *     «Развлечения», а не «Культура и искусство».
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY (спред 1, на границе L4-L5).
 *
 * SemanticGroups (5 × 5):
 *   entertainment_production   — production company, executive producer, location scouting, post-production, sound design
 *   entertainment_festivals    — film festival, world premiere, official selection, retrospective, audience award
 *   entertainment_gaming       — esports tournament, battle pass, microtransaction, downloadable content, season pass
 *   entertainment_streaming    — streaming platform, original series, watch party, simulcast, viewership rating
 *   entertainment_creative     — script doctor, location manager, casting director, foley artist, intimacy coordinator
 *
 * Word IDs: setId × 100 + position (35801..35825).
 *
 * isFillInBlankSafe = false — все слова многословные термины, в FILL_IN_BLANK
 * пропуск создаётся механической заменой и для двусловных терминов «protekает»
 * либо неоднозначен. Pipeline позже подберёт exclusions и при необходимости
 * флипнет флаг в Phase 3.
 */
object WordDataEnglishEntertainmentL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 358, languagePair = "en-ru", orderIndex = 358,
            name = "Развлечения и досуг",
            description = "Углублённый уровень: производство, фестивали, игровая индустрия, стриминг",
            topic = "Развлечения и досуг", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 358 — Развлечения и досуг: профессиональный (L4, EPIC+LEG)   ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── entertainment_production (5) ──────────────────────────────────

        WordEntity(id = 35801, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "production company", transliteration = "[prəˈdʌkʃən ˈkʌmpəni]",
            translation = "продюсерская компания",
            definition = "A firm that funds, organises and oversees the making of films or shows.",
            definitionNative = "Фирма, которая финансирует, организует и контролирует съёмки фильмов или сериалов.",
            example = "She runs a small production company: her team finds scripts, hires directors and shoots films.",
            exampleNative = "Она руководит небольшой production company: её команда находит сценарии, нанимает режиссёров и снимает фильмы.",
            pos = "noun", semanticGroup = "entertainment_production", fillInBlankExclusions = listOf(35802L, 35803L, 35804L, 35805L),
            fillInBlankDistractors = listOf("film festival", "cinema chain", "casting agency", "publishing house", "concert hall", "art gallery", "radio station", "travel agency", "law firm", "ticket office", "costume shop", "news agency", "insurance company", "modelling agency", "estate agency"),
            quizConflicts = listOf(35816L, 35817L, 35802L)),

        WordEntity(id = 35802, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "executive producer", transliteration = "[ɪɡˈzɛkjətɪv prəˈdusər]",
            translation = "исполнительный продюсер",
            definition = "The senior figure who secures financing and supervises an entire project.",
            definitionNative = "Главный человек в проекте: добывает деньги на съёмки и следит за всей работой.",
            example = "The executive producer secured the funding but left every creative decision to the director.",
            exampleNative = "Финансирование обеспечил executive producer, но все творческие решения он оставил режиссёру.",
            pos = "noun", semanticGroup = "entertainment_production", fillInBlankExclusions = listOf(35801L, 35803L, 35804L, 35805L),
            fillInBlankDistractors = listOf("stunt double", "sound engineer", "make-up artist", "costume designer", "camera operator", "casting director", "script doctor", "foley artist", "film editor", "set designer", "lighting technician", "film critic", "film composer", "body double", "voice coach", "hair stylist"),
            quizConflicts = listOf(35821L, 35822L, 35823L, 35825L, 35801L)),

        WordEntity(id = 35803, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "location scouting", transliteration = "[loʊˈkeɪʃən ˈskaʊtɪŋ]",
            translation = "поиск натуры для съёмок",
            definition = "The job of finding real places where a film or show can be shot.",
            definitionNative = "Разъезды по городам и сёлам, чтобы подобрать улицы, дома и пейзажи для будущего фильма.",
            example = "After weeks of location scouting, they finally found the perfect castle for the film.",
            exampleNative = "После нескольких недель location scouting они наконец нашли идеальный замок для фильма.",
            pos = "noun", semanticGroup = "entertainment_production", fillInBlankExclusions = listOf(35801L, 35802L, 35804L, 35805L),
            quizConflicts = listOf(35822L),
            fillInBlankDistractors = listOf("film editing", "sound mixing", "costume fitting", "voice acting", "stunt training", "colour grading", "script writing", "set building", "camera testing", "dialogue coaching", "film marketing", "ticket selling", "dance practice", "vocal training", "sword fighting")),

        WordEntity(id = 35804, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "post-production", transliteration = "[poʊst prəˈdʌkʃən]",
            translation = "постпродакшн (завершающий этап создания фильма)",
            definition = "Everything done to a film after shooting — editing, colour, music and effects.",
            definitionNative = "Всё, что делают с уже отснятым материалом: монтаж, цвет, музыка, эффекты.",
            example = "Shooting is over, so the music and visual effects will be added in post-production.",
            exampleNative = "Съёмки закончены, поэтому музыку и визуальные эффекты добавят на этапе post-production.",
            pos = "noun", semanticGroup = "entertainment_production", fillInBlankExclusions = listOf(35801L, 35802L, 35803L, 35805L),
            fillInBlankDistractors = listOf("pre-production", "rehearsal", "casting", "scriptwriting", "location scouting", "set construction", "costume design", "choreography", "stunt training", "make-up", "acting", "photography", "catering", "journalism", "ticket sales", "auditions"),
            quizConflicts = listOf(35805L)),

        WordEntity(id = 35805, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sound design", transliteration = "[saʊnd dɪˈzaɪn]",
            translation = "звуковое оформление, саунд-дизайн",
            definition = "The craft of building all the noises and atmosphere a film or game needs.",
            definitionNative = "Искусство создания всех шумов и атмосферы, нужных фильму или игре.",
            example = "The horror film won praise for its sound design, full of creaks, whispers and footsteps.",
            exampleNative = "Фильм ужасов хвалили за его sound design, полный скрипов, шёпота и шагов.",
            pos = "noun", semanticGroup = "entertainment_production", fillInBlankExclusions = listOf(35801L, 35802L, 35803L, 35804L),
            fillInBlankDistractors = listOf("costume design", "set design", "camera work", "lighting", "casting", "choreography", "colour palette", "make-up", "stunt work", "graphic design", "poster art", "photography", "wardrobe", "title font", "budget", "scenery"),
            quizConflicts = listOf(35824L, 35804L)),

        // ── entertainment_festivals (5) ───────────────────────────────────

        WordEntity(id = 35806, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "film festival", transliteration = "[fɪlm ˈfɛstɪvəl]",
            translation = "кинофестиваль",
            definition = "An event lasting several days where new works of cinema are shown and judged.",
            definitionNative = "Многодневное событие, где показывают новые фильмы, а жюри выбирает лучшие.",
            example = "The jury at the film festival watched thirty documentaries in just ten days.",
            exampleNative = "Жюри на film festival посмотрело тридцать документальных фильмов всего за десять дней.",
            pos = "noun", semanticGroup = "entertainment_festivals", fillInBlankExclusions = listOf(35807L, 35808L, 35809L, 35810L),
            fillInBlankDistractors = listOf("music festival", "fashion show", "talent show", "book fair", "song contest", "art exhibition", "beauty contest", "poetry contest", "dance competition", "esports tournament", "dog show", "flower show", "motor show", "science fair", "chess tournament", "cookery competition", "trade fair"),
            quizConflicts = listOf(35808L, 35809L, 35810L, 35807L)),

        WordEntity(id = 35807, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "world premiere", transliteration = "[wɜrld prɛˈmɪr]",
            translation = "мировая премьера",
            definition = "The very first public screening of a film anywhere on the globe.",
            definitionNative = "Самый первый публичный показ фильма: до этого его не видел ни один зритель на планете.",
            example = "Nobody outside the studio had seen the film before its world premiere in Cannes.",
            exampleNative = "Никто за пределами студии не видел фильм до его world premiere в Каннах.",
            pos = "noun", semanticGroup = "entertainment_festivals", fillInBlankExclusions = listOf(35806L, 35808L, 35809L, 35810L),
            fillInBlankDistractors = listOf("casting call", "script reading", "dress rehearsal", "audience award", "television repeat", "opening scene", "closing credits", "location shoot", "costume fitting", "second sequel", "guest appearance", "backstage tour", "farewell tour", "award speech", "winter season", "half-time show"),
            quizConflicts = listOf(35809L, 35818L, 35819L, 35806L)),

        WordEntity(id = 35808, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "official selection", transliteration = "[əˈfɪʃəl səˈlɛkʃən]",
            translation = "официальная программа (фестиваля)",
            definition = "The list of works a festival's organisers have chosen to show in the main programme.",
            definitionNative = "Список картин, которые отборочная комиссия приняла на крупный киносмотр.",
            example = "Of the three thousand films sent to the festival, only twenty reached the official selection.",
            exampleNative = "Из трёх тысяч фильмов, присланных на фестиваль, только двадцать попали в official selection.",
            pos = "noun", semanticGroup = "entertainment_festivals", fillInBlankExclusions = listOf(35806L, 35807L, 35809L, 35810L),
            quizConflicts = listOf(35809L, 35810L, 35806L),
            fillInBlankDistractors = listOf("guest list", "seating plan", "sponsor list", "ticket office", "opening speech", "dressing room", "VIP lounge", "souvenir shop", "sound booth", "waiting room", "dress code", "car park", "lost property", "coffee machine", "fire exit")),

        WordEntity(id = 35809, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "retrospective", transliteration = "[ˌrɛtrəˈspɛktɪv]",
            translation = "ретроспектива",
            definition = "A festival programme that revisits an artist's older works in one place.",
            definitionNative = "Показ картин разных лет одного режиссёра или актёра — от ранних до последних.",
            example = "The cinema marked the director's eightieth birthday with a retrospective of all his films.",
            exampleNative = "Кинотеатр отметил восьмидесятилетие режиссёра, устроив retrospective всех его фильмов.",
            pos = "noun", semanticGroup = "entertainment_festivals", fillInBlankExclusions = listOf(35806L, 35807L),
            fillInBlankDistractors = listOf("premiere", "remake", "sequel", "prequel", "rehearsal", "parody", "script", "casting", "translation", "biography", "costume", "sketch", "ban", "refund", "forecast", "robbery"),
            quizConflicts = listOf(35808L, 35806L, 35807L)),

        WordEntity(id = 35810, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "audience award", transliteration = "[ˈɔdiəns əˈwɔrd]",
            translation = "приз зрительских симпатий",
            definition = "A festival prize chosen by viewers' votes rather than by a jury.",
            definitionNative = "Награда фестиваля, которую присуждают голосованием сами посетители, а не жюри.",
            example = "In the end, the audience award went to the comedy that most viewers had voted for.",
            exampleNative = "В итоге audience award достался комедии, за которую проголосовало больше всего зрителей.",
            pos = "noun", semanticGroup = "entertainment_festivals", fillInBlankExclusions = listOf(35806L, 35807L, 35808L, 35809L),
            quizConflicts = listOf(35808L, 35806L),
            fillInBlankDistractors = listOf("lifetime award", "lead role", "poetry prize", "fashion award", "Nobel Prize", "science prize", "sports trophy", "chess title", "boxing title", "bravery medal", "lottery jackpot", "student grant", "world record", "tennis title", "cooking prize")),

        // ── entertainment_gaming (5) ──────────────────────────────────────

        WordEntity(id = 35811, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "esports tournament", transliteration = "[ˈiːˌspɔrts ˈtʊrnəmənt]",
            translation = "киберспортивный турнир",
            definition = "A professional contest where teams play video games against each other for prize money.",
            definitionNative = "Профессиональное соревнование, где команды сражаются в видеоиграх за денежные призы.",
            example = "Both teams brought their own keyboards and headsets to the esports tournament.",
            exampleNative = "Обе команды привезли на esports tournament собственные клавиатуры и гарнитуры.",
            pos = "noun", semanticGroup = "entertainment_gaming",
            fillInBlankDistractors = listOf("golf tournament", "volleyball tournament", "tennis final", "basketball final", "football derby", "rugby final", "hockey match", "boxing match", "cricket match", "wrestling match", "swimming gala", "cycling race", "relay race", "sailing race", "ski race", "rowing competition")),

        WordEntity(id = 35812, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "battle pass", transliteration = "[ˈbætəl pæs]",
            translation = "боевой пропуск",
            definition = "A paid track of seasonal rewards you unlock by playing daily missions.",
            definitionNative = "Платная линейка наград в игре: чем больше заданий выполнишь, тем больше откроешь.",
            example = "I finished every daily mission to unlock the last reward in my battle pass.",
            exampleNative = "Я выполнил все ежедневные задания, чтобы открыть последнюю награду в своём battle pass.",
            pos = "noun", semanticGroup = "entertainment_gaming", fillInBlankExclusions = listOf(35811L, 35813L, 35814L, 35815L),
            fillInBlankDistractors = listOf("game controller", "wireless headset", "backstage pass", "press pass", "concert ticket", "film script", "boarding pass", "bus pass", "ski pass", "train ticket", "library card", "credit card", "driving licence", "parking permit", "work visa", "birth certificate", "shopping basket"),
            quizConflicts = listOf(35813L, 35814L, 35815L)),

        WordEntity(id = 35813, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "microtransaction", transliteration = "[ˌmaɪkroʊtrænˈzækʃən]",
            translation = "микротранзакция, микроплатёж",
            definition = "A tiny in-app payment for cosmetics, currency or extra perks inside a game.",
            definitionNative = "Небольшая покупка прямо в игре — например, наряд для героя или горсть монет.",
            example = "The game is free, but every new outfit for your hero is a separate microtransaction.",
            exampleNative = "Игра бесплатная, но каждый новый наряд для героя — это отдельная microtransaction.",
            pos = "noun", semanticGroup = "entertainment_gaming", fillInBlankExclusions = listOf(35811L, 35812L, 35814L, 35815L),
            fillInBlankDistractors = listOf("boss", "enemy", "opponent", "server", "controller", "soundtrack", "cutscene", "sequel", "tutorial", "trailer", "prologue", "scoreboard", "username", "password", "keyboard", "tournament"),
            quizConflicts = listOf(35812L, 35814L, 35815L)),

        WordEntity(id = 35814, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "downloadable content", transliteration = "[ˌdaʊnˈloʊdəbəl ˈkɑntɛnt]",
            translation = "загружаемый контент",
            definition = "Extra missions, maps or items added to a game after the main release.",
            definitionNative = "Дополнительные миссии, карты или предметы, добавленные к игре после основного релиза.",
            example = "The game came out in May, and new maps arrived in June as downloadable content.",
            exampleNative = "Игра вышла в мае, а новые карты появились в июне как downloadable content.",
            pos = "noun", semanticGroup = "entertainment_gaming", fillInBlankExclusions = listOf(35811L, 35812L, 35813L, 35815L),
            fillInBlankDistractors = listOf("voice acting", "live commentary", "film music", "fan fiction", "background noise", "user feedback", "computer hardware", "product placement", "breaking news", "daytime television", "stand-up comedy", "classical music", "printed tickets", "spare parts", "stage equipment", "sports equipment"),
            quizConflicts = listOf(35812L, 35813L, 35815L)),

        WordEntity(id = 35815, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "season pass", transliteration = "[ˈsizən pæs]",
            translation = "сезонный пропуск",
            definition = "A single purchase that gives you all the planned add-ons for a game.",
            definitionNative = "Единая покупка, которая заранее открывает все будущие дополнения к игре.",
            example = "With the season pass, you get every future expansion of the game for one price.",
            exampleNative = "С season pass ты получаешь все будущие дополнения к игре по одной цене.",
            pos = "noun", semanticGroup = "entertainment_gaming", fillInBlankExclusions = listOf(35811L, 35812L, 35813L, 35814L),
            quizConflicts = listOf(35812L, 35813L, 35814L),
            fillInBlankDistractors = listOf("game controller", "graphics card", "memory card", "wireless headset", "gaming keyboard", "gaming chair", "final boss", "main character", "high score", "opening level", "boarding pass", "ski pass", "press pass", "bus pass", "parking permit", "library card")),

        // ── entertainment_streaming (5) ───────────────────────────────────

        WordEntity(id = 35816, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "streaming platform", transliteration = "[ˈstrimɪŋ ˈplætˌfɔrm]",
            translation = "стриминговый сервис, стриминговая платформа",
            definition = "An online service that delivers films and shows on demand to viewers.",
            definitionNative = "Сайт или приложение, где фильмы и шоу включают по подписке в любое время.",
            example = "We cancelled our cable TV and now watch everything on a streaming platform.",
            exampleNative = "Мы отказались от кабельного телевидения и теперь смотрим всё на streaming platform.",
            pos = "noun", semanticGroup = "entertainment_streaming", fillInBlankExclusions = listOf(35801L, 35817L, 35818L, 35819L, 35820L),
            quizConflicts = listOf(35801L, 35817L),
            fillInBlankDistractors = listOf("radio station", "film set", "theatre stage", "concert stage", "red carpet", "cinema ticket", "game controller", "gaming keyboard", "music festival", "printing press", "railway platform", "diving platform", "football pitch", "tennis court", "roller coaster", "walking tour")),

        WordEntity(id = 35817, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "original series", transliteration = "[əˈrɪʤənəl ˈsɪriz]",
            translation = "оригинальный сериал",
            definition = "A show made and owned by a streaming service rather than licensed in.",
            definitionNative = "Шоу из многих эпизодов, которое онлайн-платформа сняла сама, а не купила у других.",
            example = "All eight episodes of the platform's new original series were released on the same day.",
            exampleNative = "Все восемь серий нового original series этой платформы вышли в один день.",
            pos = "noun", semanticGroup = "entertainment_streaming", fillInBlankExclusions = listOf(35816L, 35818L, 35819L, 35820L),
            fillInBlankDistractors = listOf("feature film", "short film", "film trailer", "video clip", "music album", "pop song", "theatre play", "board game", "mobile app", "photo album", "weather forecast", "opening speech", "customer survey", "advertising slogan", "privacy policy", "price list", "user manual"),
            quizConflicts = listOf(35816L, 35801L)),

        WordEntity(id = 35818, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "watch party", transliteration = "[wɑʧ ˈpɑrti]",
            translation = "совместный онлайн-просмотр",
            definition = "An online session where friends view the same show together over chat.",
            definitionNative = "Встреча друзей в сети: все одновременно включают один и тот же фильм и болтают в чате.",
            example = "Let's have an online watch party: we'll all start the film together and chat about it.",
            exampleNative = "Давай устроим онлайн watch party: все вместе включим фильм и будем болтать о нём.",
            pos = "noun", semanticGroup = "entertainment_streaming", fillInBlankExclusions = listOf(35816L, 35819L, 35820L),
            quizConflicts = listOf(35819L, 35807L),
            fillInBlankDistractors = listOf("poker night", "chess tournament", "press conference", "charity auction", "dance class", "cookery class", "yoga class", "maths lesson", "staff meeting", "sales meeting", "job interview", "job fair", "spelling test", "blood test", "fire drill", "driving lesson")),

        WordEntity(id = 35819, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "simulcast", transliteration = "[ˈsaɪməlˌkæst]",
            translation = "одновременная трансляция, симулкаст",
            definition = "A programme shown on several channels or in several regions at exactly the same time.",
            definitionNative = "Показ передачи сразу на нескольких каналах или в разных странах, минута в минуту.",
            example = "Thanks to the simulcast, fans in Tokyo and London watched the concert at the same moment.",
            exampleNative = "Благодаря simulcast фанаты в Токио и Лондоне смотрели концерт в один и тот же момент.",
            pos = "noun", semanticGroup = "entertainment_streaming", fillInBlankExclusions = listOf(35807L, 35816L, 35817L, 35818L, 35820L),
            fillInBlankDistractors = listOf("encore", "rehearsal", "orchestra", "conductor", "guitarist", "microphone", "spotlight", "poster", "autograph", "backstage pass", "souvenir", "costume", "dress code", "choir", "bodyguard", "refund"),
            quizConflicts = listOf(35818L, 35807L)),

        WordEntity(id = 35820, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "viewership rating", transliteration = "[ˈvjuərʃɪp ˈreɪtɪŋ]",
            translation = "рейтинг просмотров",
            definition = "A number that shows how many people tuned in to a programme or stream.",
            definitionNative = "Число, показывающее, сколько людей подключились к программе или трансляции.",
            example = "The final episode drew ten million people, the show's highest viewership rating ever.",
            exampleNative = "Финальная серия собрала десять миллионов человек — это самый высокий viewership rating за всю историю шоу.",
            pos = "noun", semanticGroup = "entertainment_streaming", fillInBlankExclusions = listOf(35816L, 35817L, 35818L, 35819L),
            fillInBlankDistractors = listOf("production budget", "ticket price", "jury score", "sound level", "age limit", "video resolution", "monthly salary", "opening bid", "test score", "exam mark", "interest rate", "heart rate", "speed limit", "phone bill", "tax bill", "insurance claim")),

        // ── entertainment_creative (5) ────────────────────────────────────

        WordEntity(id = 35821, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "script doctor", transliteration = "[skrɪpt ˈdɑktər]",
            translation = "скрипт-доктор",
            definition = "A hired writer who quietly fixes weak scenes in another author's draft.",
            definitionNative = "Приглашённый сценарист, который незаметно исправляет слабые сцены в чужом тексте.",
            example = "The dialogue was so weak that the studio hired a script doctor to rewrite it.",
            exampleNative = "Диалоги были такими слабыми, что студия наняла script doctor, чтобы их переписать.",
            pos = "noun", semanticGroup = "entertainment_creative", fillInBlankExclusions = listOf(35822L, 35823L, 35824L),
            fillInBlankDistractors = listOf("stunt double", "casting director", "location manager", "foley artist", "costume designer", "sound engineer", "camera operator", "set designer", "make-up artist", "lighting technician", "film projectionist", "body double", "stage manager", "dance teacher", "security guard", "hair stylist"),
            quizConflicts = listOf(35802L, 35823L)),

        WordEntity(id = 35822, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "location manager", transliteration = "[loʊˈkeɪʃən ˈmænəʤər]",
            translation = "менеджер по локациям",
            definition = "The crew member who arranges permits and access for every shooting site.",
            definitionNative = "Член съёмочной группы, который добывает разрешения и доступ на каждую площадку.",
            example = "As location manager, she finds filming sites and arranges permits to use them.",
            exampleNative = "Работая location manager, она находит места для съёмок и оформляет разрешения на их использование.",
            pos = "noun", semanticGroup = "entertainment_creative", fillInBlankExclusions = listOf(35802L, 35821L, 35823L, 35824L, 35825L),
            fillInBlankDistractors = listOf("foley artist", "script doctor", "casting director", "costume designer", "sound engineer", "camera operator", "film editor", "make-up artist", "lighting technician", "film composer", "dialogue coach", "stunt double", "hair stylist", "film critic", "voice actor", "animal trainer"),
            quizConflicts = listOf(35825L, 35802L, 35803L, 35823L)),

        WordEntity(id = 35823, setId = 358, languagePair = "en-ru", rarity = "EPIC",
            original = "casting director", transliteration = "[ˈkæstɪŋ dɪˈrɛktər]",
            translation = "кастинг-директор",
            definition = "The pro who finds and chooses actors to play each role in a project.",
            definitionNative = "Специалист, который находит и подбирает актёров на каждую роль в проекте.",
            example = "The casting director saw fifty actors before choosing one for the lead role.",
            exampleNative = "Прежде чем выбрать одного актёра на главную роль, casting director посмотрел пятьдесят.",
            pos = "noun", semanticGroup = "entertainment_creative", fillInBlankExclusions = listOf(35821L, 35822L, 35824L, 35825L),
            fillInBlankDistractors = listOf("location manager", "script doctor", "foley artist", "costume designer", "sound engineer", "camera operator", "set designer", "film editor", "film composer", "film critic", "make-up artist", "lighting technician", "stunt double", "stunt driver", "hair stylist", "animal trainer", "ticket seller"),
            quizConflicts = listOf(35825L, 35802L, 35821L, 35822L)),

        WordEntity(id = 35824, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "foley artist", transliteration = "[ˈfoʊli ˈɑrtɪst]",
            translation = "шумовик, фоли-артист",
            definition = "A specialist who recreates everyday noises by hand for a film's audio track.",
            definitionNative = "Специалист, который вручную воссоздаёт для фильма шаги, скрип дверей и другие бытовые звуки.",
            example = "In the studio, the foley artist banged coconut shells together to imitate a horse.",
            exampleNative = "В студии foley artist стучал скорлупками кокоса друг о друга, изображая лошадь.",
            pos = "noun", semanticGroup = "entertainment_creative", fillInBlankExclusions = listOf(35821L, 35822L, 35823L, 35825L),
            fillInBlankDistractors = listOf("costume designer", "casting director", "script doctor", "location manager", "camera operator", "film editor", "set designer", "make-up artist", "lighting technician", "executive producer", "film critic", "dialogue coach", "stunt driver", "hair stylist", "body double", "ticket seller"),
            quizConflicts = listOf(35805L)),

        WordEntity(id = 35825, setId = 358, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "intimacy coordinator", transliteration = "[ˈɪntəməsi koʊˈɔrdəˌneɪtər]",
            translation = "координатор интимных сцен",
            definition = "An on-set pro who keeps actors safe and comfortable during sensitive scenes.",
            definitionNative = "Специалист, который следит, чтобы актёрам было спокойно и безопасно в постельных эпизодах.",
            example = "The intimacy coordinator planned every kiss with the actors so that nobody felt uncomfortable.",
            exampleNative = "Каждый поцелуй intimacy coordinator продумал с актёрами так, чтобы никому не было неловко.",
            pos = "noun", semanticGroup = "entertainment_creative", fillInBlankExclusions = listOf(35802L),
            fillInBlankDistractors = listOf("sound engineer", "foley artist", "location manager", "costume designer", "camera operator", "lighting technician", "set designer", "film editor", "film composer", "executive producer", "film critic", "animal trainer", "stunt driver", "hair stylist", "ticket seller", "security guard"),
            quizConflicts = listOf(35802L, 35822L, 35823L)),
    )
}
