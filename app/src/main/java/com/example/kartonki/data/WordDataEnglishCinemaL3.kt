package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Кино и сериалы (L3, RARE+EPIC).
 *
 * Set 397: «Кино и сериалы» — углублённый.
 *          Техники съёмки профи, нарративные приёмы, авторское кино, продвинутые
 *          жанры и язык кинокритики уровня B2-C1. Лексика рецензий, фестивальных
 *          обзоров и серьёзных статей о киноязыке.
 *
 * Тема — продолжение L1 (set 395) и L2 (set 396, создаётся параллельно).
 * L1 покрывает базовую лексику A1-A2 (flick, horror, fantasy, sci-fi, actress,
 * villain, series, rating, remake, dubbed). L2 — повседневные понятия B1.
 * L3 строго придерживается B2/C1 — терминология кинопроизводства и критики.
 *
 * Все 25 слов этого сета не пересекаются с уже существующими английскими
 * словами в базе (проверено grep'ом по `original = "..."`). Обойдены, в
 * частности: montage, cinematography, tracking shot, auteur, mise-en-scène,
 * chiaroscuro (set 245/239/Batch15/EntertainmentL5), foreshadowing, subplot,
 * denouement, foil, diegesis, fourth wall, in medias res, mockumentary,
 * antihero, fandom, binge-watch, finale, prequel, sequel, cliffhanger,
 * spoiler, framing — все они уже есть в других наборах.
 *
 * Распределение редкости: 18 RARE + 7 EPIC — два смежных уровня (B2 + C1).
 *
 * SemanticGroups (5 × 5):
 *   cinema_l3_techniques_pro    — jump cut, dolly shot, crane shot, deep focus, smash cut
 *   cinema_l3_narrative         — red herring, exposition, character arc, subtext, MacGuffin
 *   cinema_l3_industry_pro      — ensemble cast, indie, art-house, B-movie, biopic
 *   cinema_l3_genres_advanced   — neo-noir, found-footage, body horror, kitchen-sink drama, slow cinema
 *   cinema_l3_critique          — cinephile, panning, accolade, breakthrough role, critical darling
 *
 * Word IDs: setId × 100 + position (39701..39725).
 *
 * fillInBlankExclusions / isFillInBlankSafe — не выставлены здесь (defaults в
 * WordEntity). FILL_IN_BLANK pipeline инжектит их централизованно после wave;
 * если поставить их заранее, pipeline пропустит запись (известный баг).
 */
object WordDataEnglishCinemaL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 397,
            languagePair = "en-ru",
            orderIndex = 397,
            name = "Кино и сериалы",
            description = "Техники съёмки, нарратив, авторское кино и критика",
            topic = "Кино и сериалы",
            level = 3,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 397 — Кино и сериалы: углублённый (L3, RARE+EPIC)            ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── cinema_l3_techniques_pro (5) ──────────────────────────────────

        WordEntity(id = 39701, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "jump cut", transliteration = "[ʤʌmp kʌt]", translation = "джамп-кат (резкий монтажный скачок)",
            definition = "An abrupt edit within one scene, as if a few seconds of film had vanished.",
            definitionNative = "Склейка внутри одной сцены, будто из неё выбросили пару секунд.",
            example = "A sudden jump cut makes it look as if she teleports across the room.",
            exampleNative = "Из-за внезапного jump cut кажется, будто она телепортируется в другой конец комнаты.",
            pos = "noun", semanticGroup = "cinema_l3_techniques_pro", fillInBlankExclusions = listOf(39702L, 39703L, 39704L, 39705L, 39717L),
            fillInBlankDistractors = listOf("dolly shot", "crane shot", "long take", "close-up", "freeze frame", "voiceover", "plot twist", "monologue", "soundtrack", "subtitle", "punchline", "opening title", "spotlight", "audition", "costume", "melody", "whisper"),
            quizConflicts = listOf(39705L)),

        WordEntity(id = 39702, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "dolly shot", transliteration = "[ˈdɑli ʃɑt]", translation = "проезд камеры на тележке",
            definition = "Smoothly moving footage filmed by a camera rolling on wheels or tracks.",
            definitionNative = "Кадр, снятый с платформы на колёсах, которая плавно катится к герою или от него.",
            example = "They laid tracks along the street for the dolly shot, and the camera rolled smoothly.",
            exampleNative = "Вдоль улицы проложили рельсы для dolly shot, и камера плавно покатилась.",
            pos = "noun", semanticGroup = "cinema_l3_techniques_pro", fillInBlankExclusions = listOf(39701L, 39703L, 39704L, 39705L),
            fillInBlankDistractors = listOf("aerial shot", "drone shot", "static shot", "freeze frame", "jump cut", "voiceover", "soundtrack", "end credits", "screen test", "still photo", "dress rehearsal", "sound check", "costume test", "casting call", "script reading", "radio play"),
            quizConflicts = listOf(39703L)),

        WordEntity(id = 39703, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "crane shot", transliteration = "[kreɪn ʃɑt]", translation = "съёмка с операторского крана",
            definition = "A view filmed from a long mechanical arm that lifts the camera high above the action.",
            definitionNative = "Кадр, снятый камерой на длинной механической стреле, которая поднимает её высоко над действием.",
            example = "In the crane shot, a mechanical arm lifts the camera from the street to the rooftops.",
            exampleNative = "В этом crane shot механическая стрела поднимает камеру с улицы к крышам.",
            pos = "noun", semanticGroup = "cinema_l3_techniques_pro", fillInBlankExclusions = listOf(39701L, 39702L, 39704L, 39705L),
            fillInBlankDistractors = listOf("close-up", "dolly shot", "handheld shot", "static shot", "drone shot", "underwater shot", "reaction shot", "jump cut", "smash cut", "freeze frame", "voiceover", "soundtrack", "dialogue", "screenplay", "sound effect", "phone call", "mugshot"),
            quizConflicts = listOf(39702L)),

        WordEntity(id = 39704, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "deep focus", transliteration = "[dip ˈfoʊkəs]", translation = "большая глубина резкости",
            definition = "A way of shooting in which the foreground and the far background stay equally sharp.",
            definitionNative = "Способ съёмки, при котором и близкие, и далёкие предметы видны одинаково чётко.",
            example = "Thanks to deep focus, both the flowers up close and the distant mountains are sharp.",
            exampleNative = "Благодаря deep focus резкими получаются и цветы вблизи, и далёкие горы.",
            pos = "noun", semanticGroup = "cinema_l3_techniques_pro", fillInBlankExclusions = listOf(39701L, 39702L, 39703L, 39705L),
            fillInBlankDistractors = listOf("soft focus", "shallow focus", "slow motion", "stop motion", "motion capture", "fast cutting", "background music", "surround sound", "dubbing", "method acting", "stunt work", "clever dialogue", "improvisation", "casting", "make-up", "black comedy")),

        WordEntity(id = 39705, setId = 397, languagePair = "en-ru", rarity = "EPIC",
            original = "smash cut", transliteration = "[smæʃ kʌt]", translation = "резкий контрастный монтажный стык",
            definition = "A jarring edit that slams from one mood or scene straight into a very different one.",
            definitionNative = "Внезапный переход от тишины к грохоту или от нежности к ужасу без всякой паузы.",
            example = "With a smash cut, his quiet prayer instantly turns into a deafening explosion.",
            exampleNative = "Благодаря smash cut его тихая молитва мгновенно сменяется оглушительным взрывом.",
            pos = "noun", semanticGroup = "cinema_l3_techniques_pro", fillInBlankExclusions = listOf(39701L, 39702L, 39703L, 39704L),
            quizConflicts = listOf(39701L),
            fillInBlankDistractors = listOf("slow fade", "slow dissolve", "long take", "freeze frame", "camera angle", "character arc", "red herring", "plot hole", "subtitle", "stunt double", "film poster", "biopic", "costume", "film critic", "long pause", "happy ending")),

        // ── cinema_l3_narrative (5) ───────────────────────────────────────

        WordEntity(id = 39706, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "red herring", transliteration = "[rɛd ˈhɛrɪŋ]", translation = "ложный след (в сюжете)",
            definition = "A false clue that the writer plants to send the audience guessing in the wrong direction.",
            definitionNative = "Подсказка-обманка, которую автор подбрасывает, чтобы зритель заподозрил не того.",
            example = "The butler looked guilty, but he was just a red herring to mislead the audience.",
            exampleNative = "Дворецкий казался виновным, но был лишь red herring, чтобы запутать зрителей.",
            pos = "noun", semanticGroup = "cinema_l3_narrative", fillInBlankExclusions = listOf(39707L, 39708L, 39709L, 39710L),
            quizConflicts = listOf(39710L),
            fillInBlankDistractors = listOf("plot hole", "flashback", "voiceover", "main character", "happy ending", "lead role", "stuntman", "jump scare", "special effect", "punchline", "director's cut", "true story", "film critic", "soundtrack", "jump cut")),

        WordEntity(id = 39707, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "exposition", transliteration = "[ˌɛkspəˈzɪʃən]", translation = "экспозиция (введение в сюжет)",
            definition = "The opening passages that explain who the characters are and how the world works.",
            definitionNative = "Начальные эпизоды, объясняющие, кто герои и как устроен их мир.",
            example = "The first scenes are full of exposition about who everyone is and where they live.",
            exampleNative = "Первые сцены полны exposition о том, кто все эти люди и где они живут.",
            pos = "noun", semanticGroup = "cinema_l3_narrative", fillInBlankExclusions = listOf(39706L, 39708L, 39709L, 39710L),
            quizConflicts = listOf(39708L),
            fillInBlankDistractors = listOf("slow motion", "camerawork", "stunt work", "choreography", "slapstick", "animation", "lighting", "editing", "product placement", "action", "violence", "make-up", "gunfire", "dancing", "applause", "popcorn")),

        WordEntity(id = 39708, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "character arc", transliteration = "[ˈkɛrɪktər ɑrk]", translation = "арка персонажа",
            definition = "The path along which a hero's beliefs or behaviour change from start to finish.",
            definitionNative = "Путь, по которому убеждения или поведение героя меняются от начала истории к финалу.",
            example = "Over three films, her character arc takes her from a shy schoolgirl to a fearless leader.",
            exampleNative = "За три фильма character arc превращает её из робкой школьницы в бесстрашного лидера.",
            pos = "noun", semanticGroup = "cinema_l3_narrative", fillInBlankExclusions = listOf(39706L, 39707L, 39709L, 39710L, 39724L),
            fillInBlankDistractors = listOf("stunt double", "film crew", "film score", "costume designer", "make-up artist", "camera crew", "sound engineer", "screen test", "dolly shot", "dressing room", "running time", "box office", "catchphrase", "autograph", "film poster"),
            quizConflicts = listOf(39707L)),

        WordEntity(id = 39709, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "subtext", transliteration = "[ˈsʌbˌtɛkst]", translation = "подтекст",
            definition = "The unspoken meaning hiding under the lines a character actually says aloud.",
            definitionNative = "Невысказанный смысл, скрытый под репликами, которые персонаж произносит вслух.",
            example = "They talk about the weather, but the subtext is clear: they are still in love.",
            exampleNative = "Они говорят о погоде, но subtext ясен: они всё ещё любят друг друга.",
            pos = "noun", semanticGroup = "cinema_l3_narrative", fillInBlankExclusions = listOf(39706L, 39707L, 39708L, 39710L),
            fillInBlankDistractors = listOf("camera angle", "editing", "close-up", "costume", "set design", "soundtrack", "budget", "running time", "lighting", "special effect", "background noise", "make-up", "spotlight", "accent", "pronunciation", "spelling", "rhyme")),

        WordEntity(id = 39710, setId = 397, languagePair = "en-ru", rarity = "EPIC",
            original = "MacGuffin", transliteration = "[məˈɡʌfɪn]", translation = "макгаффин (предмет-двигатель сюжета)",
            definition = "An object the heroes desperately chase, even though its real nature barely matters.",
            definitionNative = "Вещь, за которой отчаянно гонятся герои, хотя её суть почти не важна.",
            example = "The stolen diamond is just a MacGuffin: everyone chases it, but it hardly matters.",
            exampleNative = "Украденный бриллиант — просто MacGuffin: все за ним гонятся, но он почти не важен.",
            pos = "noun", semanticGroup = "cinema_l3_narrative", fillInBlankExclusions = listOf(39706L, 39707L, 39708L, 39709L),
            quizConflicts = listOf(39706L),
            fillInBlankDistractors = listOf("Bond villain", "Hollywood ending", "Shakespeare play", "Disney cartoon", "Greek tragedy", "Broadway musical", "Bollywood film", "French farce", "Hitchcock film", "Netflix series", "BBC documentary", "Spielberg film", "Victorian novel", "Marvel film", "Viking saga")),

        // ── cinema_l3_industry_pro (5) ────────────────────────────────────

        WordEntity(id = 39711, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "ensemble cast", transliteration = "[ɑnˈsɑmbəl kæst]", translation = "ансамблевый актёрский состав",
            definition = "A group of leading actors who share the screen instead of one star carrying the film.",
            definitionNative = "Несколько звёзд с одинаково важными ролями вместо одного главного героя.",
            example = "With no single star, the film relies on its ensemble cast of ten equally famous actors.",
            exampleNative = "Без единственной звезды фильм держится на своём ensemble cast из десяти одинаково известных актёров.",
            pos = "noun", semanticGroup = "cinema_l3_industry_pro", fillInBlankExclusions = listOf(39712L, 39713L, 39714L, 39715L),
            fillInBlankDistractors = listOf("film crew", "camera crew", "stunt team", "sound team", "lead actress", "title character", "child star", "guest star", "stunt double", "film score", "special effects", "opening scene", "love triangle", "target audience", "costume department", "marketing budget", "running time", "box office")),

        WordEntity(id = 39712, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "indie", transliteration = "[ˈɪndi]", translation = "инди, независимое кино",
            definition = "A film made outside the big studios on a small budget and with creative freedom.",
            definitionNative = "Фильм, снятый вне больших студий, на маленький бюджет и с творческой свободой.",
            example = "Unlike big studio blockbusters, this indie was made by four friends with their own money.",
            exampleNative = "В отличие от блокбастеров больших студий, это indie сняли четверо друзей на свои деньги.",
            pos = "noun", semanticGroup = "cinema_l3_industry_pro", fillInBlankExclusions = listOf(39711L, 39713L, 39714L, 39715L, 39716L, 39719L),
            fillInBlankDistractors = listOf("blockbuster", "film studio", "cinema chain", "multiplex", "box office", "premiere", "red carpet", "award ceremony", "jump cut", "close-up", "film critic", "audience", "superstar", "stuntman", "theme park", "broadcaster"),
            quizConflicts = listOf(39713L, 39714L)),

        WordEntity(id = 39713, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "aspect ratio", transliteration = "[ˈæˌspɛkt ˈreɪʃiˌoʊ]", translation = "соотношение сторон (кадра)",
            definition = "How wide a film image is compared with how tall it is — 16:9, for example.",
            definitionNative = "Во сколько раз ширина картинки на экране больше её высоты — например, 16:9.",
            example = "The film was shot in an almost square aspect ratio, like old television shows.",
            exampleNative = "Фильм сняли с почти квадратным aspect ratio, как старые телепередачи.",
            pos = "noun", semanticGroup = "cinema_l3_industry_pro", fillInBlankExclusions = listOf(39711L, 39712L, 39714L, 39715L),
            quizConflicts = listOf(39712L, 39720L),
            fillInBlankDistractors = listOf("character arc", "plot twist", "jump cut", "film score", "opening line", "red herring", "box office", "sound effect", "press review", "happy ending", "film critic", "voice actor", "running time", "love story", "fan club", "ticket price", "shooting schedule")),

        WordEntity(id = 39714, setId = 397, languagePair = "en-ru", rarity = "EPIC",
            original = "B-movie", transliteration = "[bi ˈmuvi]", translation = "малобюджетный фильм категории «Б»",
            definition = "A cheap, fast-made film once shown as the second feature on a double bill.",
            definitionNative = "Дешёвое кино, снятое наскоро, — раньше его показывали вторым на сдвоенном сеансе.",
            example = "The monster's rubber costume and wobbly sets are typical of a 1950s B-movie.",
            exampleNative = "Резиновый костюм монстра и шаткие декорации типичны для B-movie пятидесятых.",
            pos = "noun", semanticGroup = "cinema_l3_industry_pro", fillInBlankExclusions = listOf(39711L, 39712L, 39713L, 39715L, 39716L, 39718L),
            fillInBlankDistractors = listOf("biopic", "kitchen-sink drama", "courtroom drama", "nature documentary", "newsreel", "news bulletin", "radio play", "quiz show", "love song", "jazz concert", "ballet", "fashion show", "football match", "newspaper", "cookbook", "radio show"),
            quizConflicts = listOf(39712L)),

        WordEntity(id = 39715, setId = 397, languagePair = "en-ru", rarity = "EPIC",
            original = "biopic", transliteration = "[ˈbaɪoʊˌpɪk]", translation = "байопик (фильм-биография)",
            definition = "A dramatic film that tells the life story of a real, often famous person.",
            definitionNative = "Игровое кино о судьбе реального, часто известного человека.",
            example = "The biopic follows Mozart from his childhood to his early death.",
            exampleNative = "Этот biopic рассказывает о Моцарте с детства до его ранней смерти.",
            pos = "noun", semanticGroup = "cinema_l3_industry_pro", fillInBlankExclusions = listOf(39711L, 39712L, 39713L, 39714L, 39716L, 39719L),
            fillInBlankDistractors = listOf("neo-noir", "slasher", "rom-com", "western", "heist film", "spy thriller", "disaster film", "zombie film", "monster film", "superhero film", "sci-fi film", "space opera", "sitcom", "fairy tale", "nature documentary", "quiz show", "cookery show", "travel show")),

        // ── cinema_l3_genres_advanced (5) ─────────────────────────────────

        WordEntity(id = 39716, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "neo-noir", transliteration = "[ˌnioʊ ˈnwɑr]", translation = "неонуар",
            definition = "A modern film in the cynical, shadowy style of 1940s detective stories.",
            definitionNative = "Современное кино в духе мрачных детективов сороковых годов: цинизм, тени и преступления.",
            example = "With its cynical detective and dark, rainy streets, this film is a classic neo-noir.",
            exampleNative = "Циничный детектив, тёмные улицы и дождь: этот фильм — классический neo-noir.",
            pos = "noun", semanticGroup = "cinema_l3_genres_advanced", fillInBlankExclusions = listOf(39712L, 39713L, 39714L, 39718L, 39719L, 39720L),
            fillInBlankDistractors = listOf("rom-com", "fairy tale", "period drama", "costume drama", "sports drama", "war film", "slapstick comedy", "children's cartoon", "nature documentary", "ballet", "talent show", "cooking show", "game show", "quiz show", "travel show", "news programme")),

        WordEntity(id = 39717, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "found-footage", transliteration = "[faʊnd ˈfʊtəʤ]", translation = "псевдодокументальный (в стиле «найденной плёнки»)",
            definition = "Made to look like real amateur recordings discovered after something terrible happened.",
            definitionNative = "Снятый так, будто это настоящая любительская запись, уцелевшая после страшных событий.",
            example = "The found-footage horror looks like a real video from a missing student's camera.",
            exampleNative = "Этот found-footage хоррор похож на настоящее видео с камеры пропавшего студента.",
            pos = "adjective", semanticGroup = "cinema_l3_genres_advanced", fillInBlankExclusions = listOf(39712L, 39713L, 39714L),
            quizConflicts = listOf(39718L),
            fillInBlankDistractors = listOf("stop-motion", "hand-drawn", "animated", "star-studded", "musical", "comic-book", "cartoon", "puppet", "fairy-tale", "Victorian", "medieval", "1930s", "glossy", "claymation", "Shakespearean")),

        WordEntity(id = 39718, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "body horror", transliteration = "[ˈbɑdi ˈhɔrər]", translation = "боди-хоррор (телесный ужас)",
            definition = "A scary genre in which people's flesh mutates, rots or changes in disgusting ways.",
            definitionNative = "Пугающий жанр, где человеческая плоть мутирует, гниёт и жутко меняется на глазах.",
            example = "In classic body horror, a man slowly turns into a giant insect.",
            exampleNative = "В классическом body horror человек медленно превращается в гигантское насекомое.",
            pos = "noun", semanticGroup = "cinema_l3_genres_advanced", fillInBlankExclusions = listOf(39701L, 39712L, 39713L, 39714L, 39715L, 39716L, 39717L, 39719L, 39720L),
            fillInBlankDistractors = listOf("slapstick", "romantic comedy", "film noir", "slow cinema", "kitchen-sink drama", "courtroom drama", "period drama", "sports drama", "costume drama", "romance", "detective fiction", "crime fiction", "reality TV", "stand-up comedy", "travel writing", "opera", "jazz"),
            quizConflicts = listOf(39717L)),

        WordEntity(id = 39719, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "kitchen-sink drama", transliteration = "[ˈkɪʧən sɪŋk ˈdrɑmə]", translation = "бытовая социальная драма",
            definition = "A British style of film or play showing the hard daily life of working-class families.",
            definitionNative = "Британские фильмы и пьесы о тяжёлых буднях рабочих семей, без прикрас.",
            example = "The kitchen-sink drama shows a miner's family arguing about rent in their cramped flat.",
            exampleNative = "Эта kitchen-sink drama показывает, как семья шахтёра спорит о квартплате в своей тесной квартире.",
            pos = "noun", semanticGroup = "cinema_l3_genres_advanced", fillInBlankExclusions = listOf(39712L, 39713L, 39714L, 39715L, 39716L, 39718L, 39720L),
            fillInBlankDistractors = listOf("spy thriller", "western", "disaster film", "superhero film", "sci-fi film", "zombie film", "heist film", "monster film", "pirate film", "war epic", "space opera", "fantasy series", "fairy tale", "nature documentary", "quiz show", "cookery show", "talent show", "travel show")),

        WordEntity(id = 39720, setId = 397, languagePair = "en-ru", rarity = "EPIC",
            original = "slow cinema", transliteration = "[sloʊ ˈsɪnəmə]", translation = "медленное кино",
            definition = "A patient style that lingers on long, quiet shots and asks the viewer to wait.",
            definitionNative = "Стиль, в котором почти ничего не происходит: долгие тихие кадры и неспешный ритм.",
            example = "In slow cinema, a single shot of an empty road can last ten minutes.",
            exampleNative = "В slow cinema один-единственный кадр пустой дороги может длиться десять минут.",
            pos = "noun", semanticGroup = "cinema_l3_genres_advanced", fillInBlankExclusions = listOf(39712L, 39713L, 39714L, 39715L, 39716L, 39718L, 39719L),
            fillInBlankDistractors = listOf("action cinema", "action films", "superhero films", "teen comedies", "film trailers", "slapstick", "body horror", "music videos", "TV advertising", "sitcoms", "children's cartoons", "stand-up comedy", "radio drama", "news bulletins", "breaking news", "sports coverage", "quiz shows", "game shows"),
            quizConflicts = listOf(39713L)),

        // ── cinema_l3_critique (5) ────────────────────────────────────────

        WordEntity(id = 39721, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "cinephile", transliteration = "[ˈsɪnəfaɪl]", translation = "киноман",
            definition = "A person who loves films deeply and watches them with serious attention.",
            definitionNative = "Человек, который обожает фильмы и разбирается в них до мелочей.",
            example = "A true cinephile, he watches old French films every night and knows every director.",
            exampleNative = "Настоящий cinephile, он каждый вечер смотрит старые французские фильмы и знает всех режиссёров.",
            pos = "noun", semanticGroup = "cinema_l3_critique", fillInBlankExclusions = listOf(39722L, 39723L, 39724L, 39725L),
            fillInBlankDistractors = listOf("music lover", "bookworm", "football fan", "musician", "nature lover", "animal lover", "gourmet", "gardener", "athlete", "sportsman", "adventurer", "mathematician", "vegetarian", "minimalist", "bargain hunter", "coward")),

        WordEntity(id = 39722, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "panning", transliteration = "[ˈpænɪŋ]", translation = "разгромная критика",
            definition = "A harsh public dismissal of a film by reviewers who almost universally dislike it.",
            definitionNative = "Жёсткие публичные отзывы, когда почти все рецензенты не приняли фильм.",
            example = "After a merciless panning in every newspaper, the film disappeared from cinemas within a week.",
            exampleNative = "После беспощадного panning во всех газетах фильм исчез из кинотеатров за неделю.",
            pos = "noun", semanticGroup = "cinema_l3_critique", fillInBlankExclusions = listOf(39721L, 39723L, 39724L, 39725L),
            fillInBlankDistractors = listOf("premiere", "standing ovation", "tribute", "nomination", "award", "screening", "trailer", "box-office hit", "masterpiece", "recommendation", "compliment", "audition", "rehearsal", "photo shoot", "happy ending", "soundtrack", "sequel")),

        WordEntity(id = 39723, setId = 397, languagePair = "en-ru", rarity = "RARE",
            original = "accolade", transliteration = "[ˈækəˌleɪd]", translation = "почётная награда, высокая похвала",
            definition = "A high public honour or strong praise given for outstanding work.",
            definitionNative = "Торжественное признание за выдающуюся работу — например, приз или звание.",
            example = "For many actors, an Oscar is the highest accolade of their career.",
            exampleNative = "Для многих актёров «Оскар» — высшая accolade в карьере.",
            pos = "noun", semanticGroup = "cinema_l3_critique", fillInBlankExclusions = listOf(39721L, 39722L, 39724L, 39725L),
            fillInBlankDistractors = listOf("salary", "fee", "budget", "ticket price", "viewing figure", "box-office total", "balcony", "cost", "risk", "fine", "debt", "penalty", "barrier", "rent", "speed", "temperature", "shelf")),

        WordEntity(id = 39724, setId = 397, languagePair = "en-ru", rarity = "EPIC",
            original = "breakthrough role", transliteration = "[ˈbreɪkˌθru roʊl]", translation = "прорывная роль",
            definition = "The performance that finally turns a little-known actor into a recognised name.",
            definitionNative = "Работа в фильме, после которой малоизвестный актёр просыпается знаменитым.",
            example = "Nobody knew her name before this breakthrough role made her a star overnight.",
            exampleNative = "Никто не знал её имени, пока эта breakthrough role не сделала её звездой за одну ночь.",
            pos = "noun", semanticGroup = "cinema_l3_critique", fillInBlankExclusions = listOf(39721L, 39722L, 39723L, 39725L),
            fillInBlankDistractors = listOf("failed audition", "box-office flop", "bad review", "stunt double", "body double", "film crew", "crane shot", "smash cut", "plot hole", "running time", "dress rehearsal", "costume fitting", "critical failure", "red carpet", "minor injury", "parking ticket", "dental appointment")),

        WordEntity(id = 39725, setId = 397, languagePair = "en-ru", rarity = "EPIC",
            original = "critical darling", transliteration = "[ˈkrɪtɪkəl ˈdɑrlɪŋ]", translation = "любимец критиков",
            definition = "A film or actor that reviewers adore even when wider audiences stay away.",
            definitionNative = "Фильм или актёр, которого хвалят все рецензенты, даже если публика равнодушна.",
            example = "The film was a critical darling: every reviewer loved it, though few people bought tickets.",
            exampleNative = "Фильм был critical darling: его обожали все рецензенты, хотя билеты покупали немногие.",
            pos = "noun", semanticGroup = "cinema_l3_critique", fillInBlankExclusions = listOf(39714L, 39715L, 39716L, 39719L, 39721L, 39722L, 39724L),
            fillInBlankDistractors = listOf("critical failure", "critical disaster", "critical flop", "box-office hit", "box-office smash", "commercial success", "commercial triumph", "summer blockbuster", "crowd-pleaser", "public favourite", "popular favourite", "global sensation", "money-spinner", "cash cow", "complete flop", "total failure", "laughing stock", "household name")),
    )
}
