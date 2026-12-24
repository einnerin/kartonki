package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Время и календарь (L3, RARE+EPIC).
 *
 * Set 387: «Время и календарь» — углублённый.
 *          Хронология, специальные единицы, научные временные термины,
 *          формальные/книжные ориентиры B2-C1.
 *
 * Тема «Время и календарь» — продолжение L1 (set 385) и L2 (set 386).
 * Все 25 слов этого сета не пересекаются с уже существующими английскими
 * словами в базе (проверено grep'ом по `original = "..."`). Обойдены, в
 * частности: lifetime, duration, millennium, epoch, chronology (это L2),
 * также perennial, equinox, solstice, lull, intermission, epilogue,
 * continuity, succession, transient, transitory, recurrent, ephemeral,
 * imminent, forthcoming, interim, interregnum, prolonged, intervene,
 * inception, sequel — все они уже есть в других наборах.
 *
 * Распределение редкости: 18 RARE + 7 EPIC — два смежных уровня (B2 + C1).
 *
 * SemanticGroups (5 × 5):
 *   time_l3_temporal_concepts — simultaneity, chronological, timeline, sequential, consecutive
 *   time_l3_calendar_archaic  — biennial, leap year, centennial, antiquated, antediluvian
 *   time_l3_phases_advanced   — interlude, prelude, hiatus, respite, cessation
 *   time_l3_relative_complex  — concurrently, retroactively, prematurely, sporadically, intermittently
 *   time_l3_units_specialized — millisecond, nanosecond, eon, aeon, picosecond
 *
 * Word IDs: setId × 100 + position (38701..38725).
 *
 * fillInBlankExclusions / isFillInBlankSafe — не выставлены здесь (defaults в
 * WordEntity). FILL_IN_BLANK pipeline инжектит их централизованно после wave;
 * если поставить их заранее, pipeline пропустит запись (известный баг).
 */
object WordDataEnglishTimeL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 387,
            languagePair = "en-ru",
            orderIndex = 387,
            name = "Время и календарь",
            description = "Хронология, специальные единицы и научные временные термины",
            topic = "Время и календарь",
            level = 3,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 387 — Время и календарь: углублённый (L3, RARE+EPIC)         ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── time_l3_temporal_concepts (5) ─────────────────────────────────

        WordEntity(id = 38701, setId = 387, languagePair = "en-ru", rarity = "EPIC",
            original = "simultaneity", transliteration = "[ˌsaɪməltəˈneɪəti]", translation = "одновременность",
            definition = "When two or more events happen in the very same instant.",
            definitionNative = "Когда два или больше событий случаются в один и тот же миг.",
            example = "The dancers jumped at exactly the same instant, and this perfect simultaneity amazed everyone.",
            exampleNative = "Танцоры прыгнули точно в один и тот же миг, и эта идеальная simultaneity всех поразила.",
            pos = "noun", semanticGroup = "time_l3_temporal_concepts", fillInBlankExclusions = listOf(38703L),
            fillInBlankDistractors = listOf("delay", "duration", "frequency", "slowness", "longevity", "antiquity", "eternity", "irregularity", "hesitation", "disorder", "chaos", "confusion", "solitude", "loneliness", "stillness", "laziness", "clumsiness"),
            quizConflicts = listOf(38716L)),

        WordEntity(id = 38702, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "chronological", transliteration = "[ˌkrɑnəˈlɑʤɪkəl]", translation = "хронологический",
            definition = "Arranged in the order in which events happened in time, from first to last.",
            definitionNative = "Расставленный в том порядке, в котором события шли во времени, от первого к последнему.",
            example = "Arrange the letters in chronological order, from the oldest to the newest.",
            exampleNative = "Разложи письма в chronological порядке — от самых старых до самых новых.",
            pos = "adjective", semanticGroup = "time_l3_temporal_concepts", fillInBlankExclusions = listOf(38704L, 38705L),
            fillInBlankDistractors = listOf("alphabetical", "numerical", "random", "seasonal", "annual", "biennial", "geographical", "mathematical", "grammatical", "astronomical", "biological", "musical", "medical", "chaotic", "digital", "personal", "poetic", "decorative"),
            quizConflicts = listOf(38704L, 38705L, 38703L)),

        WordEntity(id = 38703, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "timeline", transliteration = "[ˈtaɪmˌlaɪn]", translation = "временная шкала, лента времени",
            definition = "A drawing that shows when events happened, from the earliest to the latest.",
            definitionNative = "Чертёж, на котором события отмечены по датам — от самых ранних до самых поздних.",
            example = "On the timeline, Ancient Egypt comes before the Middle Ages.",
            exampleNative = "На timeline Древний Египет идёт раньше Средних веков.",
            pos = "noun", semanticGroup = "time_l3_temporal_concepts", fillInBlankExclusions = listOf(38701L),
            fillInBlankDistractors = listOf("stopwatch", "alarm clock", "wristwatch", "timer", "map", "globe", "compass", "photo", "postcard", "thermometer", "menu", "keyboard", "coin", "receipt", "ceiling", "price list", "flag", "ruler"),
            quizConflicts = listOf(38702L)),

        WordEntity(id = 38704, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "sequential", transliteration = "[sɪˈkwɛnʃəl]", translation = "последовательный",
            definition = "Following one after another in a clear order, like steps in a recipe.",
            definitionNative = "Идущий один за другим в ясном порядке, как шаги рецепта.",
            example = "Page numbers are sequential: after seven comes eight, then nine.",
            exampleNative = "Номера страниц sequential: после семи идёт восемь, затем девять.",
            pos = "adjective", semanticGroup = "time_l3_temporal_concepts", fillInBlankExclusions = listOf(38702L, 38705L, 38706L),
            fillInBlankDistractors = listOf("random", "even", "odd", "repeated", "scattered", "chaotic", "reversed", "unrelated", "identical", "equal", "negative", "sporadic", "alphabetical", "seasonal", "biennial", "accidental", "antiquated"),
            quizConflicts = listOf(38705L, 38702L)),

        WordEntity(id = 38705, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "consecutive", transliteration = "[kənˈsɛkjətɪv]", translation = "идущий подряд",
            definition = "Following each other without any gap — like three days in a row.",
            definitionNative = "Следующий сразу за предыдущим, без пропусков — как пятый, шестой и седьмой день.",
            example = "It rained on Monday, Tuesday and Wednesday — three consecutive days of bad weather.",
            exampleNative = "Дождь шёл в понедельник, вторник и среду — три consecutive дня плохой погоды.",
            pos = "adjective", semanticGroup = "time_l3_temporal_concepts", fillInBlankExclusions = listOf(38702L, 38704L),
            fillInBlankDistractors = listOf("alternate", "scattered", "random", "isolated", "sporadic", "simultaneous", "annual", "biennial", "upcoming", "future", "premature", "sunny", "dry", "cloudless", "missing", "imaginary", "antiquated", "cheerful"),
            quizConflicts = listOf(38704L, 38702L)),

        // ── time_l3_calendar_archaic (5) ──────────────────────────────────

        WordEntity(id = 38706, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "biennial", transliteration = "[baɪˈɛniəl]", translation = "проводимый раз в два года",
            definition = "Happening once every two years — like an art show held only in even years.",
            definitionNative = "Такой, что между событиями всегда проходит двадцать четыре месяца.",
            example = "The town's art show is biennial: it was held in 2020, 2022 and 2024.",
            exampleNative = "Городская художественная выставка — biennial: её проводили в 2020, 2022 и 2024 годах.",
            pos = "adjective", semanticGroup = "time_l3_calendar_archaic", fillInBlankExclusions = listOf(38709L, 38710L),
            fillInBlankDistractors = listOf("annual", "yearly", "half-yearly", "twice-yearly", "quarterly", "monthly", "fortnightly", "weekly", "daily", "nightly", "hourly", "centennial", "permanent", "continuous", "non-stop", "one-off")),

        WordEntity(id = 38707, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "leap year", transliteration = "[lip jɪr]", translation = "високосный год",
            definition = "A period of 366 days instead of the usual 365.",
            definitionNative = "Период в 366 дней вместо обычных 365.",
            example = "In a leap year, February has twenty-nine days.",
            exampleNative = "В leap year в феврале двадцать девять дней.",
            pos = "noun", semanticGroup = "time_l3_calendar_archaic", fillInBlankExclusions = listOf(38708L),
            fillInBlankDistractors = listOf("school year", "gap year", "tax year", "light year", "normal year", "decade", "century", "millennium", "fortnight", "semester", "quarter", "month", "season", "weekend", "weekday", "lifetime", "holiday")),

        WordEntity(id = 38708, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "centennial", transliteration = "[sɛnˈtɛniəl]", translation = "столетний юбилей",
            definition = "A celebration that marks one hundred years since something started.",
            definitionNative = "Торжество, когда городу, школе или другому месту исполняется ровно век.",
            example = "Founded in 1924, the school celebrated its centennial in 2024.",
            exampleNative = "Основанная в 1924 году, школа отметила свой centennial в 2024 году.",
            pos = "noun", semanticGroup = "time_l3_calendar_archaic", fillInBlankExclusions = listOf(38706L, 38707L),
            fillInBlankDistractors = listOf("golden jubilee", "silver jubilee", "diamond jubilee", "bicentenary", "millennium", "half-century", "first decade", "tenth birthday", "five hundredth anniversary", "leap year", "independence", "coronation", "christening", "wedding", "engagement", "honeymoon", "retirement", "harvest")),

        WordEntity(id = 38709, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "antiquated", transliteration = "[ˈæntəˌkweɪtəd]", translation = "устаревший",
            definition = "So old-fashioned that almost nobody uses it any more — like a typewriter.",
            definitionNative = "Настолько несовременный, что им уже почти никто не пользуется — как пишущая машинка.",
            example = "The office still uses antiquated computers from the 1980s.",
            exampleNative = "В офисе до сих пор пользуются antiquated компьютерами 1980-х годов.",
            pos = "adjective", semanticGroup = "time_l3_calendar_archaic", fillInBlankExclusions = listOf(38706L, 38710L),
            quizConflicts = listOf(38710L),
            fillInBlankDistractors = listOf("modern", "brand-new", "futuristic", "up-to-date", "cutting-edge", "state-of-the-art", "high-tech", "upcoming", "seasonal", "wireless", "foldable", "super-fast", "ultra-thin", "edible", "invisible")),

        WordEntity(id = 38710, setId = 387, languagePair = "en-ru", rarity = "EPIC",
            original = "antediluvian", transliteration = "[ˌæntɪdɪˈluviən]", translation = "допотопный",
            definition = "Extremely old-fashioned, as if from a time before the great flood in old stories.",
            definitionNative = "Невероятно старомодный — словно из времён Ноева ковчега.",
            example = "My uncle's views are antediluvian: he thinks girls don't need school.",
            exampleNative = "Взгляды моего дяди antediluvian: он считает, что девочкам не нужна школа.",
            pos = "adjective", semanticGroup = "time_l3_calendar_archaic", fillInBlankExclusions = listOf(38706L, 38709L),
            fillInBlankDistractors = listOf("modern", "progressive", "liberal", "futuristic", "innovative", "up-to-date", "forward-thinking", "trendy", "fresh", "revolutionary", "open-minded", "tolerant", "enlightened", "feminist", "scientific", "musical", "seasonal", "biennial"),
            quizConflicts = listOf(38709L)),

        // ── time_l3_phases_advanced (5) ───────────────────────────────────

        WordEntity(id = 38711, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "interlude", transliteration = "[ˈɪntərˌlud]", translation = "интерлюдия, краткое затишье",
            definition = "A short calm break in the middle of a long, busy stretch of time.",
            definitionNative = "Небольшое спокойное окно посреди долгого и бурного отрезка времени.",
            example = "The quiet weekend was a peaceful interlude between two very stressful weeks.",
            exampleNative = "Тихие выходные стали мирной interlude между двумя очень напряжёнными неделями.",
            pos = "noun", semanticGroup = "time_l3_phases_advanced", fillInBlankExclusions = listOf(38712L, 38713L, 38714L, 38715L),
            fillInBlankDistractors = listOf("countdown", "deadline", "timeline", "century", "decade", "millennium", "leap year", "sequence", "conclusion", "finale", "epilogue", "departure", "cessation", "retirement", "marathon", "funeral", "queue", "neighbour"),
            quizConflicts = listOf(38712L, 38713L, 38714L)),

        WordEntity(id = 38712, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "prelude", transliteration = "[ˈprɛˌlud]", translation = "прелюдия, преддверие",
            definition = "Something that happens just before a main event and prepares the way.",
            definitionNative = "То, что случается раньше главного события и готовит ему почву.",
            example = "The dark clouds were only a prelude to the terrible storm.",
            exampleNative = "Тёмные тучи были лишь prelude к страшной буре.",
            pos = "noun", semanticGroup = "time_l3_phases_advanced", fillInBlankExclusions = listOf(38713L, 38714L, 38715L),
            fillInBlankDistractors = listOf("conclusion", "sequel", "postscript", "farewell", "reaction", "response", "reply", "return", "solution", "cure", "barrier", "shortcut", "contribution", "monument", "visitor", "gift", "toast", "rival"),
            quizConflicts = listOf(38711L)),

        WordEntity(id = 38713, setId = 387, languagePair = "en-ru", rarity = "EPIC",
            original = "hiatus", transliteration = "[haɪˈeɪtəs]", translation = "длительный перерыв",
            definition = "A pause in a career, a TV series or another activity, sometimes for years.",
            definitionNative = "Пауза в карьере группы или в съёмках сериала — иногда на несколько лет.",
            example = "After a five-year hiatus, the band finally got back together and made an album.",
            exampleNative = "После пятилетнего hiatus группа наконец снова собралась и записала альбом.",
            pos = "noun", semanticGroup = "time_l3_phases_advanced", fillInBlankExclusions = listOf(38711L, 38712L, 38714L, 38715L),
            fillInBlankDistractors = listOf("tour", "career", "collaboration", "partnership", "reunion", "recording session", "rehearsal", "performance", "concert", "festival", "countdown", "celebration", "anniversary", "friendship", "honeymoon", "warranty", "lease", "mortgage"),
            quizConflicts = listOf(38720L, 38714L, 38715L, 38711L)),

        WordEntity(id = 38714, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "respite", transliteration = "[ˈrɛspət]", translation = "передышка",
            definition = "A short rest from something difficult or painful before it starts again.",
            definitionNative = "Короткий отдых от чего-то трудного или тяжёлого перед тем, как оно вернётся.",
            example = "The shade of the tree gave us a brief respite from the burning heat.",
            exampleNative = "Тень дерева дала нам короткую respite от палящей жары.",
            pos = "noun", semanticGroup = "time_l3_phases_advanced", fillInBlankExclusions = listOf(38711L, 38712L, 38713L, 38715L),
            fillInBlankDistractors = listOf("delay", "countdown", "deadline", "prelude", "journey", "visit", "message", "letter", "postcard", "phone call", "greeting", "speech", "quotation", "lesson", "answer", "signal", "interview", "reminder"),
            quizConflicts = listOf(38713L, 38715L, 38711L)),

        WordEntity(id = 38715, setId = 387, languagePair = "en-ru", rarity = "EPIC",
            original = "cessation", transliteration = "[sɛˈseɪʃən]", translation = "прекращение",
            definition = "The full stop of something that was going on — used in formal speech.",
            definitionNative = "Полная остановка того, что шло — употребляется в формальной речи.",
            example = "After the peace treaty, there was a complete cessation of fighting.",
            exampleNative = "После мирного договора наступило полное cessation боёв.",
            pos = "noun", semanticGroup = "time_l3_phases_advanced", fillInBlankExclusions = listOf(38712L, 38713L, 38714L),
            fillInBlankDistractors = listOf("continuation", "resumption", "renewal", "repetition", "escalation", "intensification", "acceleration", "expansion", "timeline", "chronology", "schedule", "victory", "celebration", "explanation", "understanding", "selection", "collection"),
            quizConflicts = listOf(38713L, 38714L)),

        // ── time_l3_relative_complex (5) ──────────────────────────────────

        WordEntity(id = 38716, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "concurrently", transliteration = "[kənˈkərəntli]", translation = "одновременно (с чем-то)",
            definition = "At the same time as something else — both running side by side.",
            definitionNative = "Параллельно с чем-то ещё — оба дела идут бок о бок.",
            example = "The two courses run concurrently, so you can't attend both of them.",
            exampleNative = "Эти два курса идут concurrently, поэтому посещать оба нельзя.",
            pos = "adverb", semanticGroup = "time_l3_relative_complex", fillInBlankExclusions = listOf(38717L, 38718L, 38719L, 38720L),
            quizConflicts = listOf(38701L),
            fillInBlankDistractors = listOf("consecutively", "sequentially", "in turn", "one by one", "one after another", "months apart", "years apart", "decades apart", "on different days", "in sequence", "alternately", "retroactively", "successively", "decades ago", "long ago")),

        WordEntity(id = 38717, setId = 387, languagePair = "en-ru", rarity = "EPIC",
            original = "retroactively", transliteration = "[ˌrɛtroʊˈæktɪvli]", translation = "задним числом",
            definition = "With effect from a date in the past — like a fee counted from last month.",
            definitionNative = "Так, что решение действует и на прошлое — например, плата считается с прошлого месяца.",
            example = "The pay rise was approved in May but applied retroactively from the previous January.",
            exampleNative = "Повышение зарплаты одобрили в мае, но применили retroactively — с прошлого января.",
            pos = "adverb", semanticGroup = "time_l3_relative_complex", fillInBlankExclusions = listOf(38716L, 38718L, 38719L, 38720L),
            fillInBlankDistractors = listOf("prematurely", "concurrently", "simultaneously", "eventually", "temporarily", "momentarily", "sporadically", "intermittently", "henceforth", "subsequently", "afterwards", "shortly", "in advance", "hourly", "biennially")),

        WordEntity(id = 38718, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "prematurely", transliteration = "[ˌpriməˈʧʊrli]", translation = "преждевременно",
            definition = "Earlier than the right or expected time — before things were really ready.",
            definitionNative = "Раньше, чем нужно или ожидалось — ещё до того, как всё было готово.",
            example = "The twins were born prematurely, two months before the due date.",
            exampleNative = "Близнецы родились prematurely — за два месяца до срока.",
            pos = "adverb", semanticGroup = "time_l3_relative_complex", fillInBlankExclusions = listOf(38716L, 38717L, 38719L, 38720L),
            fillInBlankDistractors = listOf("late", "belatedly", "on time", "right on time", "punctually", "on schedule", "a week late", "long after", "afterwards", "eventually", "retroactively", "sporadically", "intermittently", "annually", "hourly", "seldom", "centuries ago")),

        WordEntity(id = 38719, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "sporadically", transliteration = "[spəˈrædɪkli]", translation = "нерегулярно, эпизодически",
            definition = "Now and then with no clear pattern — happening only every so often.",
            definitionNative = "Лишь иногда и без всякого расписания — то дважды в день, то раз в месяц.",
            example = "We keep in touch only sporadically: a call in March, a message in October.",
            exampleNative = "Мы общаемся лишь sporadically: звонок в марте, сообщение в октябре.",
            pos = "adverb", semanticGroup = "time_l3_relative_complex", fillInBlankExclusions = listOf(38716L, 38717L, 38718L, 38720L),
            fillInBlankDistractors = listOf("daily", "hourly", "weekly", "monthly", "nightly", "constantly", "continuously", "permanently", "concurrently", "simultaneously", "prematurely", "retroactively", "every morning", "every evening", "every hour", "non-stop", "round the clock", "day and night"),
            quizConflicts = listOf(38720L)),

        WordEntity(id = 38720, setId = 387, languagePair = "en-ru", rarity = "EPIC",
            original = "intermittently", transliteration = "[ˌɪntərˈmɪtəntli]", translation = "с перерывами",
            definition = "In short bursts with pauses between them — not steadily.",
            definitionNative = "Короткими всплесками с паузами между ними — не ровно и не сплошь.",
            example = "The rain fell intermittently all day, stopping and starting every half hour.",
            exampleNative = "Дождь шёл intermittently весь день: каждые полчаса прекращался и начинался снова.",
            pos = "adverb", semanticGroup = "time_l3_relative_complex", fillInBlankExclusions = listOf(38716L, 38717L, 38718L, 38719L),
            fillInBlankDistractors = listOf("constantly", "continuously", "non-stop", "steadily", "endlessly", "incessantly", "ceaselessly", "relentlessly", "uninterruptedly", "permanently", "consecutively", "without a break", "without pause", "annually", "biennially", "prematurely", "retroactively"),
            quizConflicts = listOf(38713L, 38719L)),

        // ── time_l3_units_specialized (5) ─────────────────────────────────

        WordEntity(id = 38721, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "millisecond", transliteration = "[ˈmɪləˌsɛkənd]", translation = "миллисекунда",
            definition = "A tiny stretch of time, a thousand times shorter than one tick of a clock.",
            definitionNative = "Крошечный отрезок времени, в тысячу раз короче одного тиканья часов.",
            example = "A thousandth of a second, or one millisecond, decided the race.",
            exampleNative = "Исход гонки решила тысячная доля секунды, то есть одна millisecond.",
            pos = "noun", semanticGroup = "time_l3_units_specialized", fillInBlankExclusions = listOf(38722L, 38723L, 38724L, 38725L),
            fillInBlankDistractors = listOf("nanosecond", "microsecond", "picosecond", "minute", "hour", "week", "month", "quarter", "fortnight", "decade", "century", "millimetre", "milligram", "millilitre", "centimetre", "kilometre", "degree", "decibel")),

        WordEntity(id = 38722, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "nanosecond", transliteration = "[ˈnænoʊˌsɛkənd]", translation = "наносекунда",
            definition = "A tiny stretch of time, a billion times shorter than a clock's tick — used for computer speeds.",
            definitionNative = "Крошечный отрезок времени, в миллиард раз короче тиканья часов, — им измеряют скорость компьютеров.",
            example = "In one nanosecond, a billionth of a second, light travels about thirty centimetres.",
            exampleNative = "За одну nanosecond, миллиардную долю секунды, свет проходит около тридцати сантиметров.",
            pos = "noun", semanticGroup = "time_l3_units_specialized", fillInBlankExclusions = listOf(38721L, 38723L, 38724L, 38725L),
            fillInBlankDistractors = listOf("millisecond", "microsecond", "picosecond", "minute", "hour", "day", "week", "fortnight", "month", "year", "light year", "decade", "century", "lifetime", "heartbeat", "quarter of an hour")),

        WordEntity(id = 38723, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "heyday", transliteration = "[ˈheɪˌdeɪ]", translation = "расцвет, лучшие годы",
            definition = "The period when someone or something was most successful or popular.",
            definitionNative = "Пора наибольшего успеха, силы или популярности — потом о ней вспоминают с тоской.",
            example = "In its heyday, the seaside hotel was full of film stars every summer.",
            exampleNative = "В свой heyday приморский отель каждое лето был полон кинозвёзд.",
            pos = "noun", semanticGroup = "time_l3_units_specialized", fillInBlankExclusions = listOf(38724L),
            quizConflicts = listOf(38724L),
            fillInBlankDistractors = listOf("millisecond", "leap year", "timeline", "calendar", "weekday", "stopwatch", "deadline", "timetable", "countdown", "bankruptcy", "demolition", "birthday", "weekend", "midnight", "fortnight", "off-season", "final days")),

        WordEntity(id = 38724, setId = 387, languagePair = "en-ru", rarity = "EPIC",
            original = "aeon", transliteration = "[ˈiˌɑn]", translation = "эон, целая вечность",
            definition = "An immense span of time — so vast that mountains rise and disappear.",
            definitionNative = "Огромный промежуток, за который вырастают и исчезают горы.",
            example = "Billions of years passed — a whole aeon — before animals appeared on Earth.",
            exampleNative = "Прошли миллиарды лет — целый aeon, — прежде чем на Земле появились животные.",
            pos = "noun", semanticGroup = "time_l3_units_specialized", fillInBlankExclusions = listOf(38723L),
            fillInBlankDistractors = listOf("decade", "century", "millennium", "generation", "lifetime", "fortnight", "month", "week", "weekend", "semester", "season", "summer", "winter", "day", "night", "morning", "afternoon", "minute"),
            quizConflicts = listOf(38723L)),

        WordEntity(id = 38725, setId = 387, languagePair = "en-ru", rarity = "RARE",
            original = "picosecond", transliteration = "[ˈpikoʊˌsɛkənd]", translation = "пикосекунда",
            definition = "A tiny stretch of time, a trillion times shorter than a clock's tick — used in laser physics.",
            definitionNative = "Крошечный отрезок времени, в триллион раз короче тиканья часов, — применяется в лазерной физике.",
            example = "The laser flashed for one picosecond, just a trillionth of a second.",
            exampleNative = "Лазер вспыхнул на одну picosecond — всего на триллионную долю секунды.",
            pos = "noun", semanticGroup = "time_l3_units_specialized", fillInBlankExclusions = listOf(38721L, 38722L, 38723L, 38724L),
            fillInBlankDistractors = listOf("nanosecond", "millisecond", "microsecond", "minute", "quarter of an hour", "hour", "day", "night", "evening", "week", "weekend", "fortnight", "month", "season", "year", "decade", "century", "lifetime")),
    )
}
