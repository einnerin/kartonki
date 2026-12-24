package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Кино и сериалы: жанры и сабжанры.
 * Set 456 (L2-L3, UNCOMMON+RARE) — расширение темы «Кино и сериалы»
 * (наряду с L1-L5: 395, 396, 397, 398, 399). Фокус — конкретные жанровые
 * подвиды и форматы, не пересекающиеся со старыми сетами темы.
 *
 * Уже занятые в L1-L5 и потому обойдённые: rom-com, slasher, period drama,
 * noir, tear-jerker, neo-noir, found-footage, body horror, kitchen-sink drama,
 * art-house, biopic, ensemble cast, mockumentary (Entertainment), sitcom
 * (Entertainment), anthology (Expanded), magical realism (EntertainmentL5),
 * anthology series (EntertainmentL5), satire (Base), parody (Expanded),
 * whodunit (Literature), anime (Entertainment).
 *
 * Все 25 слов проверены grep'ом по `original = "..."` против всех
 * WordDataEnglish*.kt — дублей нет.
 *
 * Распределение редкости: 17 UNCOMMON + 8 RARE — два смежных уровня (B1 + B2).
 *
 * SemanticGroups (5 × 5):
 *   cinema_genres_comedy_subtypes  — dark comedy, screwball comedy, cringe comedy, buddy comedy, dramedy
 *   cinema_genres_drama_subtypes   — melodrama, courtroom drama, legal drama, medical drama, costume drama
 *   cinema_genres_thriller_horror  — spy thriller, psychological thriller, heist film, supernatural horror, monster movie
 *   cinema_genres_tv_formats       — soap opera, procedural, miniseries, docuseries, limited series
 *   cinema_genres_hybrid_intl      — K-drama, telenovela, road movie, spaghetti western, disaster film
 *
 * Word IDs: setId × 100 + position (45601..45625).
 *
 * fillInBlankExclusions / isFillInBlankSafe заполнятся через FILL_IN_BLANK
 * pipeline после валидации (известный баг: если задать заранее, pipeline
 * пропустит запись).
 */
object WordDataEnglishCinemaGenres {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 456,
            languagePair = "en-ru",
            orderIndex = 456,
            name = "Кино и сериалы",
            description = "Жанры и поджанры кино: от ромкома до псевдодокументалки",
            topic = "Кино и сериалы",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 456 — Кино и сериалы: жанры и сабжанры (L2-L3, UNCOMMON+RARE)║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── cinema_genres_comedy_subtypes (5) ─────────────────────────────

        WordEntity(id = 45601, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "dark comedy", transliteration = "[dɑrk ˈkɑmədi]", translation = "чёрная комедия",
            definition = "A funny film about gloomy or painful topics like death, illness or crime.",
            definitionNative = "Смешной фильм про мрачные или больные темы — смерть, болезнь, преступление.",
            example = "A film that jokes about death and funerals is called a dark comedy.",
            exampleNative = "Фильм, в котором шутят о смерти и похоронах, называют dark comedy.",
            pos = "noun", semanticGroup = "cinema_genres_comedy_subtypes", fillInBlankExclusions = listOf(45602L, 45603L, 45604L, 45605L),
            fillInBlankDistractors = listOf("romantic comedy", "spy thriller", "courtroom drama", "medical drama", "road movie", "disaster film", "soap opera", "western", "musical", "war film", "sports film", "superhero film", "nature documentary", "quiz show", "cooking show", "talk show", "travel show"),
            quizConflicts = listOf(45602L, 45603L, 45604L, 45605L)),

        WordEntity(id = 45602, setId = 456, languagePair = "en-ru", rarity = "RARE",
            original = "screwball comedy", transliteration = "[ˈskruˌbɔl ˈkɑmədi]", translation = "эксцентрическая комедия",
            definition = "A wild fast-talking film style from old Hollywood about clashing romantic partners.",
            definitionNative = "Безумное кино старого Голливуда с быстрыми остроумными диалогами о паре, которая вечно ссорится и спорит.",
            example = "A 1930s Hollywood film about lovers and their fast, silly quarrels is a screwball comedy.",
            exampleNative = "Голливудский фильм 1930-х о влюблённых и их быстрых, нелепых перепалках — это screwball comedy.",
            pos = "noun", semanticGroup = "cinema_genres_comedy_subtypes", fillInBlankExclusions = listOf(45601L, 45603L, 45604L, 45605L),
            fillInBlankDistractors = listOf("dark comedy", "spy thriller", "courtroom drama", "medical drama", "disaster film", "monster movie", "heist film", "spaghetti western", "supernatural horror", "war film", "gangster film", "nature documentary", "docuseries", "quiz show", "cooking show", "sports film", "superhero film"),
            quizConflicts = listOf(45601L, 45603L, 45604L, 45605L)),

        WordEntity(id = 45603, setId = 456, languagePair = "en-ru", rarity = "RARE",
            original = "cringe comedy", transliteration = "[krɪnʤ ˈkɑmədi]", translation = "комедия неловкости",
            definition = "A style built on awkward social moments that make you wince and laugh together.",
            definitionNative = "Юмор, построенный на стыдных ситуациях в общении, от которых одновременно морщишься и смеёшься.",
            example = "A show where you laugh because the hero keeps embarrassing himself is a cringe comedy.",
            exampleNative = "Сериал, где ты смеёшься, потому что герой постоянно позорится, — это cringe comedy.",
            pos = "noun", semanticGroup = "cinema_genres_comedy_subtypes", fillInBlankExclusions = listOf(45601L, 45602L, 45604L, 45605L),
            fillInBlankDistractors = listOf("medical drama", "courtroom drama", "costume drama", "spy thriller", "psychological thriller", "supernatural horror", "soap opera", "melodrama", "docuseries", "telenovela", "western", "nature documentary", "news bulletin", "war drama", "cooking show", "travel show"),
            quizConflicts = listOf(45601L, 45602L, 45604L, 45605L)),

        WordEntity(id = 45604, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "buddy comedy", transliteration = "[ˈbʌdi ˈkɑmədi]", translation = "комедия о напарниках",
            definition = "A funny film about two mismatched friends who travel or work together.",
            definitionNative = "Смешной фильм про двух непохожих друзей, которые куда-то едут или работают вместе.",
            example = "A funny film about two very different cops who become friends is a buddy comedy.",
            exampleNative = "Смешной фильм о двух очень разных полицейских, которые становятся друзьями, — это buddy comedy.",
            pos = "noun", semanticGroup = "cinema_genres_comedy_subtypes", fillInBlankExclusions = listOf(45601L, 45602L, 45603L, 45605L),
            fillInBlankDistractors = listOf("romantic comedy", "costume drama", "medical drama", "courtroom drama", "monster movie", "supernatural horror", "disaster film", "spaghetti western", "melodrama", "soap opera", "telenovela", "musical", "war film", "sports film", "silent film", "nature documentary", "quiz show", "talk show"),
            quizConflicts = listOf(45601L, 45602L, 45603L, 45605L, 45623L)),

        WordEntity(id = 45605, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "dramedy", transliteration = "[ˈdrɑmədi]", translation = "драмеди",
            definition = "A film or show that is sad and serious one minute and funny the next.",
            definitionNative = "Фильм или сериал, где грустного и серьёзного столько же, сколько весёлого.",
            example = "A show that is half serious drama and half comedy is called a dramedy.",
            exampleNative = "Сериал, который наполовину серьёзная драма, а наполовину комедия, называют dramedy.",
            pos = "noun", semanticGroup = "cinema_genres_comedy_subtypes", fillInBlankExclusions = listOf(45601L, 45602L, 45603L, 45604L),
            fillInBlankDistractors = listOf("melodrama", "docuseries", "soap opera", "procedural", "spy thriller", "medical drama", "courtroom drama", "supernatural horror", "documentary", "western", "cartoon", "musical", "quiz show", "talk show", "game show", "cooking show", "news bulletin"),
            quizConflicts = listOf(45601L, 45602L, 45603L, 45604L, 45606L)),

        // ── cinema_genres_drama_subtypes (5) ──────────────────────────────

        WordEntity(id = 45606, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "melodrama", transliteration = "[ˈmɛləˌdrɑmə]", translation = "мелодрама",
            definition = "An emotional film with strong feelings, sudden tears and a clear villain to hate.",
            definitionNative = "Эмоциональный фильм о бурных чувствах, где много слёз и есть злодей, которого хочется ненавидеть.",
            example = "A film full of tears, passion and exaggerated feelings is called a melodrama.",
            exampleNative = "Фильм, полный слёз, страстей и преувеличенных чувств, называют melodrama.",
            pos = "noun", semanticGroup = "cinema_genres_drama_subtypes", fillInBlankExclusions = listOf(45607L, 45608L, 45609L, 45610L),
            fillInBlankDistractors = listOf("spy thriller", "heist film", "monster movie", "disaster film", "road movie", "spaghetti western", "buddy comedy", "procedural", "documentary", "western", "war film", "superhero film", "silent film", "cartoon", "sports film", "nature documentary", "sitcom"),
            quizConflicts = listOf(45605L, 45610L, 45616L, 45621L, 45622L)),

        WordEntity(id = 45607, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "courtroom drama", transliteration = "[ˈkɔrtˌrum ˈdrɑmə]", translation = "судебная драма",
            definition = "A serious film that takes place mostly during a trial, with lawyers, witnesses and a jury.",
            definitionNative = "Серьёзный фильм, который почти целиком проходит в зале заседаний — с адвокатами, свидетелями и присяжными.",
            example = "A film set almost entirely at a murder trial is a classic courtroom drama.",
            exampleNative = "Фильм, действие которого почти целиком проходит на процессе об убийстве, — это классическая courtroom drama.",
            pos = "noun", semanticGroup = "cinema_genres_drama_subtypes", fillInBlankExclusions = listOf(45606L, 45608L, 45609L, 45610L),
            fillInBlankDistractors = listOf("medical drama", "costume drama", "road movie", "monster movie", "disaster film", "heist film", "spy thriller", "supernatural horror", "spaghetti western", "buddy comedy", "romantic comedy", "soap opera", "war film", "sports film", "superhero film", "musical", "nature documentary"),
            quizConflicts = listOf(45608L, 45617L)),

        WordEntity(id = 45608, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "legal drama", transliteration = "[ˈliɡəl ˈdrɑmə]", translation = "юридическая драма",
            definition = "A serious film or show about lawyers, court cases and the rules they fight over.",
            definitionNative = "Серьёзный фильм или сериал про адвокатов, их дела и законы, о которых они спорят.",
            example = "A serious TV show about the daily work of a law firm is called a legal drama.",
            exampleNative = "Серьёзный сериал о буднях адвокатской фирмы называют legal drama.",
            pos = "noun", semanticGroup = "cinema_genres_drama_subtypes", fillInBlankExclusions = listOf(45606L, 45607L, 45609L, 45610L),
            fillInBlankDistractors = listOf("medical drama", "costume drama", "period drama", "war drama", "spy thriller", "supernatural horror", "monster movie", "road movie", "disaster film", "spaghetti western", "romantic comedy", "sitcom", "cartoon", "game show", "talk show", "cooking show", "nature documentary"),
            quizConflicts = listOf(45617L, 45607L)),

        WordEntity(id = 45609, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "medical drama", transliteration = "[ˈmɛdɪkəl ˈdrɑmə]", translation = "медицинская драма",
            definition = "A serious show set in a hospital around doctors, nurses and very sick patients.",
            definitionNative = "Серьёзный сериал о жизни больницы: врачи, операции и тяжёлые пациенты.",
            example = "With its surgeons, nurses and urgent operations, the series is a typical medical drama.",
            exampleNative = "Со своими хирургами, медсёстрами и срочными операциями этот сериал — типичная medical drama.",
            pos = "noun", semanticGroup = "cinema_genres_drama_subtypes", fillInBlankExclusions = listOf(45606L, 45607L, 45608L, 45610L),
            fillInBlankDistractors = listOf("courtroom drama", "legal drama", "costume drama", "spy thriller", "supernatural horror", "space opera", "spaghetti western", "police procedural", "romantic comedy", "sitcom", "cartoon", "western", "quiz show", "talk show", "cooking show", "travel show", "nature documentary"),
            quizConflicts = listOf(45616L, 45617L)),

        WordEntity(id = 45610, setId = 456, languagePair = "en-ru", rarity = "RARE",
            original = "costume drama", transliteration = "[ˈkɑstum ˈdrɑmə]", translation = "костюмированная драма",
            definition = "A film set in the past where lavish historical clothing carries half the story.",
            definitionNative = "Фильм о прошлых веках, где пышные старинные наряды важны не меньше сюжета.",
            example = "With its corsets, carriages and candlelit balls, the film is a typical costume drama.",
            exampleNative = "Со своими корсетами, каретами и балами при свечах этот фильм — типичная costume drama.",
            pos = "noun", semanticGroup = "cinema_genres_drama_subtypes", fillInBlankExclusions = listOf(45606L, 45607L, 45608L, 45609L),
            fillInBlankDistractors = listOf("medical drama", "courtroom drama", "legal drama", "spy thriller", "heist film", "road movie", "monster movie", "disaster film", "spaghetti western", "buddy comedy", "teen comedy", "war film", "sports film", "gangster film", "superhero film", "nature documentary", "zombie film"),
            quizConflicts = listOf(45606L)),

        // ── cinema_genres_thriller_horror (5) ─────────────────────────────

        WordEntity(id = 45611, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "spy thriller", transliteration = "[spaɪ ˈθrɪlər]", translation = "шпионский триллер",
            definition = "A tense film about secret agents, hidden codes and dangerous foreign missions.",
            definitionNative = "Напряжённый фильм про тайных агентов, шифры и опасные миссии за рубежом.",
            example = "A tense film about secret agents and stolen codes is called a spy thriller.",
            exampleNative = "Напряжённый фильм о тайных агентах и украденных шифрах называют spy thriller.",
            pos = "noun", semanticGroup = "cinema_genres_thriller_horror", fillInBlankExclusions = listOf(45612L, 45613L, 45614L, 45615L),
            fillInBlankDistractors = listOf("medical drama", "courtroom drama", "costume drama", "supernatural horror", "monster movie", "disaster film", "road movie", "spaghetti western", "romantic comedy", "melodrama", "soap opera", "musical", "western", "sports film", "zombie film", "nature documentary", "cartoon"),
            quizConflicts = listOf(45612L, 45613L)),

        WordEntity(id = 45612, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "psychological thriller", transliteration = "[ˌsaɪkəˈlɑʤɪkəl ˈθrɪlər]", translation = "психологический триллер",
            definition = "A tense film that scares the viewer through twisted minds rather than open violence.",
            definitionNative = "Напряжённый фильм, который пугает опасными играми с разумом, а не открытой жестокостью.",
            example = "A film that scares you through a character's troubled mind is a psychological thriller.",
            exampleNative = "Фильм, который пугает смятенным сознанием героя, — это psychological thriller.",
            pos = "noun", semanticGroup = "cinema_genres_thriller_horror", fillInBlankExclusions = listOf(45611L, 45613L, 45614L, 45615L),
            fillInBlankDistractors = listOf("spy thriller", "heist film", "disaster film", "road movie", "courtroom drama", "costume drama", "medical drama", "spaghetti western", "buddy comedy", "romantic comedy", "soap opera", "musical", "war film", "sports film", "superhero film", "nature documentary", "quiz show"),
            quizConflicts = listOf(45611L, 45614L, 45615L)),

        WordEntity(id = 45613, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "heist film", transliteration = "[haɪst fɪlm]", translation = "фильм-ограбление",
            definition = "A movie about a clever team that plans and pulls off a big robbery together.",
            definitionNative = "Кино про ловкую команду, которая вместе планирует и проворачивает крупную кражу.",
            example = "A film about a gang planning to rob a casino is a classic heist film.",
            exampleNative = "Фильм о банде, которая задумала ограбить казино, — это классический heist film.",
            pos = "noun", semanticGroup = "cinema_genres_thriller_horror", fillInBlankExclusions = listOf(45611L, 45612L, 45614L, 45615L),
            fillInBlankDistractors = listOf("disaster film", "monster movie", "road movie", "courtroom drama", "medical drama", "costume drama", "supernatural horror", "spaghetti western", "romantic comedy", "melodrama", "soap opera", "war film", "sports film", "superhero film", "zombie film", "nature documentary", "musical"),
            quizConflicts = listOf(45611L)),

        WordEntity(id = 45614, setId = 456, languagePair = "en-ru", rarity = "RARE",
            original = "supernatural horror", transliteration = "[ˌsupərˈnæʧərəl ˈhɔrər]", translation = "мистический хоррор",
            definition = "A scary film driven by ghosts, demons or other forces from beyond our world.",
            definitionNative = "Страшный фильм, в котором людей пугают призраки, демоны и другие потусторонние силы.",
            example = "A frightening film about ghosts and demons is called a supernatural horror.",
            exampleNative = "Пугающий фильм о призраках и демонах называют supernatural horror.",
            pos = "noun", semanticGroup = "cinema_genres_thriller_horror", fillInBlankExclusions = listOf(45611L, 45612L, 45613L, 45615L),
            fillInBlankDistractors = listOf("spy thriller", "heist film", "disaster film", "road movie", "courtroom drama", "medical drama", "costume drama", "spaghetti western", "romantic comedy", "buddy comedy", "soap opera", "musical", "war film", "gangster film", "sports film", "nature documentary", "legal drama"),
            quizConflicts = listOf(45612L, 45615L)),

        WordEntity(id = 45615, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "monster movie", transliteration = "[ˈmɑnstər ˈmuvi]", translation = "фильм о монстрах",
            definition = "A loud scary film built around a giant creature that destroys cities and people.",
            definitionNative = "Громкое страшное кино про огромное существо, которое разносит города и нападает на людей.",
            example = "A film where a giant creature attacks the city is a classic monster movie.",
            exampleNative = "Фильм, где гигантское существо нападает на город, — это классический monster movie.",
            pos = "noun", semanticGroup = "cinema_genres_thriller_horror", fillInBlankExclusions = listOf(45611L, 45612L, 45613L, 45614L),
            fillInBlankDistractors = listOf("road movie", "heist film", "spy thriller", "courtroom drama", "medical drama", "costume drama", "psychological thriller", "spaghetti western", "romantic comedy", "buddy comedy", "melodrama", "soap opera", "musical", "gangster film", "sports film", "nature documentary", "war film"),
            quizConflicts = listOf(45625L, 45612L, 45614L)),

        // ── cinema_genres_tv_formats (5) ──────────────────────────────────

        WordEntity(id = 45616, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "soap opera", transliteration = "[soʊp ˈɑpərə]", translation = "мыльная опера",
            definition = "A long emotional show with many families, secret affairs and never-ending storylines.",
            definitionNative = "Длинный эмоциональный сериал со множеством семей, тайных романов и бесконечных сюжетов.",
            example = "A daily series that runs for decades, full of family secrets, is a soap opera.",
            exampleNative = "Ежедневный сериал, который идёт десятилетиями и полон семейных тайн, — это soap opera.",
            pos = "noun", semanticGroup = "cinema_genres_tv_formats", fillInBlankExclusions = listOf(45617L, 45618L, 45619L, 45620L),
            fillInBlankDistractors = listOf("miniseries", "limited series", "docuseries", "procedural", "road movie", "heist film", "monster movie", "disaster film", "spy thriller", "cooking show", "quiz show", "talk show", "game show", "news bulletin", "nature documentary", "travel show", "weather forecast"),
            quizConflicts = listOf(45622L, 45609L, 45621L, 45606L)),

        WordEntity(id = 45617, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "procedural", transliteration = "[prəˈsiʤərəl]", translation = "процедурал",
            definition = "A show where a fresh case opens and closes inside almost every single episode.",
            definitionNative = "Сериал, в котором каждое новое дело открывается и закрывается в пределах одной серии.",
            example = "A detective series with one new case to solve in each episode is a procedural.",
            exampleNative = "Детективный сериал, где в каждой серии нужно раскрыть одно новое дело, — это procedural.",
            pos = "noun", semanticGroup = "cinema_genres_tv_formats", fillInBlankExclusions = listOf(45616L, 45618L, 45619L, 45620L),
            fillInBlankDistractors = listOf("soap opera", "telenovela", "melodrama", "medical drama", "costume drama", "road movie", "disaster film", "monster movie", "spaghetti western", "musical", "documentary", "sitcom", "cartoon", "western", "talk show", "quiz show", "cooking show"),
            quizConflicts = listOf(45608L, 45609L, 45607L)),

        WordEntity(id = 45618, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "miniseries", transliteration = "[ˈmɪniˌsɪriz]", translation = "мини-сериал",
            definition = "A short show with a clear ending, usually only four to eight episodes long.",
            definitionNative = "Недлинная история для телевидения с чётким финалом — обычно от четырёх до восьми эпизодов.",
            example = "A show that tells its whole story in four or five episodes is a miniseries.",
            exampleNative = "Сериал, который рассказывает всю свою историю за четыре-пять серий, — это miniseries.",
            pos = "noun", semanticGroup = "cinema_genres_tv_formats", fillInBlankExclusions = listOf(45616L, 45617L, 45619L, 45620L),
            fillInBlankDistractors = listOf("soap opera", "telenovela", "sitcom", "road movie", "heist film", "disaster film", "monster movie", "feature film", "silent film", "talk show", "quiz show", "game show", "cooking show", "news bulletin", "weather forecast", "radio play", "short film"),
            quizConflicts = listOf(45619L, 45620L, 45621L, 45622L)),

        WordEntity(id = 45619, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "docuseries", transliteration = "[ˈdɑkjəˌsɪriz]", translation = "документальный сериал",
            definition = "A non-fiction show built from real footage that runs across several episodes.",
            definitionNative = "Многочастная история из реальных съёмок — про природу, людей или события.",
            example = "A true story told with real footage over several episodes is called a docuseries.",
            exampleNative = "Реальную историю, рассказанную в нескольких сериях с помощью настоящих съёмок, называют docuseries.",
            pos = "noun", semanticGroup = "cinema_genres_tv_formats", fillInBlankExclusions = listOf(45616L, 45617L, 45618L, 45620L),
            fillInBlankDistractors = listOf("soap opera", "sitcom", "telenovela", "procedural", "melodrama", "medical drama", "costume drama", "road movie", "monster movie", "spy thriller", "spaghetti western", "romantic comedy", "cartoon", "musical", "talk show", "quiz show", "game show"),
            quizConflicts = listOf(45618L, 45620L)),

        WordEntity(id = 45620, setId = 456, languagePair = "en-ru", rarity = "RARE",
            original = "limited series", transliteration = "[ˈlɪmətəd ˈsɪriz]", translation = "лимитированный сериал",
            definition = "A premium show planned from the start to wrap up in a single complete season.",
            definitionNative = "Дорогой телепроект, с самого начала задуманный так, чтобы завершить всю историю за один сезон.",
            example = "A show planned to end after just one season is called a limited series.",
            exampleNative = "Сериал, задуманный так, чтобы закончиться всего после одного сезона, называют limited series.",
            pos = "noun", semanticGroup = "cinema_genres_tv_formats", fillInBlankExclusions = listOf(45616L, 45617L, 45618L, 45619L),
            fillInBlankDistractors = listOf("soap opera", "sitcom", "procedural", "medical drama", "legal drama", "road movie", "heist film", "disaster film", "monster movie", "talk show", "quiz show", "game show", "cooking show", "news bulletin", "weather forecast", "reality show", "silent film"),
            quizConflicts = listOf(45618L, 45619L, 45621L, 45622L)),

        // ── cinema_genres_hybrid_intl (5) ─────────────────────────────────

        WordEntity(id = 45621, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "K-drama", transliteration = "[ˈkeɪ ˈdrɑmə]", translation = "корейская дорама",
            definition = "A South Korean show, usually romantic, with a closed plot inside one neat season.",
            definitionNative = "Сериал, снятый в Сеуле, обычно романтический, с законченной историей на один сезон.",
            example = "A romantic series made in Seoul for Korean television is called a K-drama.",
            exampleNative = "Романтический сериал, снятый в Сеуле для корейского телевидения, называют K-drama.",
            pos = "noun", semanticGroup = "cinema_genres_hybrid_intl", fillInBlankExclusions = listOf(45622L, 45623L, 45624L, 45625L),
            fillInBlankDistractors = listOf("Bollywood musical", "Hollywood western", "Disney cartoon", "Broadway musical", "Bond film", "Marvel film", "Shakespeare play", "Christmas film", "BBC documentary", "spaghetti western", "courtroom drama", "medical drama", "spy thriller", "monster movie", "road movie", "quiz show", "cooking show"),
            quizConflicts = listOf(45606L, 45616L, 45618L, 45620L, 45622L)),

        WordEntity(id = 45622, setId = 456, languagePair = "en-ru", rarity = "RARE",
            original = "telenovela", transliteration = "[ˌtɛlənoʊˈvɛlə]", translation = "теленовелла",
            definition = "A Latin American emotional show that runs every weekday and ends after one big arc.",
            definitionNative = "Эмоциональный сериал из Мексики или Бразилии: идёт каждый будний день, но имеет чёткий финал.",
            example = "A daily love story on Mexican or Brazilian television is called a telenovela.",
            exampleNative = "Ежедневную любовную историю на мексиканском или бразильском телевидении называют telenovela.",
            pos = "noun", semanticGroup = "cinema_genres_hybrid_intl", fillInBlankExclusions = listOf(45621L, 45623L, 45624L, 45625L),
            fillInBlankDistractors = listOf("procedural", "docuseries", "sitcom", "medical drama", "courtroom drama", "spy thriller", "supernatural horror", "road movie", "spaghetti western", "documentary", "musical", "cartoon", "talk show", "quiz show", "game show", "cooking show", "news bulletin"),
            quizConflicts = listOf(45606L, 45616L, 45618L, 45620L, 45621L)),

        WordEntity(id = 45623, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "road movie", transliteration = "[roʊd ˈmuvi]", translation = "роуд-муви",
            definition = "A film whose heroes drive across long distances, changing inside as the miles pass.",
            definitionNative = "Фильм, герои которого долго едут на машине и за время пути меняются сами.",
            example = "A film where friends spend the whole story driving across America is a road movie.",
            exampleNative = "Фильм, где друзья от начала до конца едут на машине через Америку, — это road movie.",
            pos = "noun", semanticGroup = "cinema_genres_hybrid_intl", fillInBlankExclusions = listOf(45621L, 45622L, 45624L, 45625L),
            fillInBlankDistractors = listOf("monster movie", "disaster film", "heist film", "courtroom drama", "medical drama", "costume drama", "supernatural horror", "spaghetti western", "spy thriller", "soap opera", "telenovela", "war film", "gangster film", "superhero film", "silent film", "nature documentary", "quiz show"),
            quizConflicts = listOf(45624L, 45604L)),

        WordEntity(id = 45624, setId = 456, languagePair = "en-ru", rarity = "RARE",
            original = "spaghetti western", transliteration = "[spəˈɡɛti ˈwɛstərn]", translation = "спагетти-вестерн",
            definition = "A gritty cowboy film made by Italians in the sixties, often with a lone gunslinger.",
            definitionNative = "Жёсткий фильм про ковбоев, снятый итальянцами в шестидесятые, часто с одиноким стрелком.",
            example = "A cowboy film made by an Italian director in the 1960s is a spaghetti western.",
            exampleNative = "Фильм про ковбоев, снятый итальянским режиссёром в 1960-х, — это spaghetti western.",
            pos = "noun", semanticGroup = "cinema_genres_hybrid_intl", fillInBlankExclusions = listOf(45621L, 45622L, 45623L, 45625L),
            fillInBlankDistractors = listOf("spy thriller", "courtroom drama", "medical drama", "costume drama", "monster movie", "disaster film", "supernatural horror", "soap opera", "telenovela", "screwball comedy", "romantic comedy", "musical", "space opera", "superhero film", "zombie film", "cartoon", "nature documentary"),
            quizConflicts = listOf(45623L)),

        WordEntity(id = 45625, setId = 456, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "disaster film", transliteration = "[dɪˈzæstər fɪlm]", translation = "фильм-катастрофа",
            definition = "A loud, expensive movie about a huge crisis that hits a city — an earthquake, flood or fire.",
            definitionNative = "Громкое зрелищное кино про огромную беду, которая бьёт по городу: землетрясение, потоп или пожар.",
            example = "A film about a huge earthquake destroying a city is a typical disaster film.",
            exampleNative = "Фильм об огромном землетрясении, которое разрушает город, — это типичный disaster film.",
            pos = "noun", semanticGroup = "cinema_genres_hybrid_intl", fillInBlankExclusions = listOf(45621L, 45622L, 45623L, 45624L),
            fillInBlankDistractors = listOf("heist film", "road movie", "spy thriller", "courtroom drama", "medical drama", "costume drama", "psychological thriller", "spaghetti western", "buddy comedy", "romantic comedy", "soap opera", "musical", "gangster film", "sports film", "silent film", "vampire film", "legal drama"),
            quizConflicts = listOf(45615L)),
    )
}
