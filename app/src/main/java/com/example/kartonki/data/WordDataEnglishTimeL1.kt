package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Время и календарь (L1, COMMON+UNCOMMON).
 *
 * Set 385: «Время и календарь» — основы.
 *          Базовые понятия о времени и календаре: периоды, ориентиры в сутках,
 *          относительные слова и частотность. Без дней недели и месяцев —
 *          они уже покрыты старой темой «Повседневная жизнь» (set 264).
 *
 * Тема «Время и календарь» — отдельная от старой темы «Повседневная жизнь»
 * (set 264 «Дни недели, время суток и слова о времени»). Все 25 слов этого
 * сета не пересекаются с уже существующими английскими словами в базе
 * (проверено grep'ом по `original = "..."`). Поэтому пришлось обойти
 * базовые лексемы (hour, minute, day, week, month, year, today, tomorrow,
 * morning, evening, night, midnight, noon, dawn, dusk, weekend, always,
 * often, never, sometimes, now) и взять смежные понятия того же уровня.
 *
 * Распределение редкости: 18 COMMON + 7 UNCOMMON — два смежных уровня (A1 + A2).
 *
 * SemanticGroups (5 × 5):
 *   time_l1_units    — time, moment, period, age, timer
 *   time_l1_calendar — calendar, vacation, event, weekday, midweek
 *   time_l1_dayparts — midday, tonight, daytime, daylight, twilight
 *   time_l1_relative — soon, later, ago, still, recent
 *   time_l1_freq     — usually, rarely, regular, monthly, yearly
 *
 * Word IDs: setId × 100 + position (38501..38525).
 *
 * isFillInBlankSafe = false на всех словах. fillInBlankExclusions пустые —
 * заполнятся через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishTimeL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 385,
            languagePair = "en-ru",
            orderIndex = 385,
            name = "Время и календарь",
            description = "Часы, дни, месяцы и базовые ориентиры во времени",
            topic = "Время и календарь",
            level = 1,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 385 — Время и календарь: основы (L1, COMMON+UNCOMMON)        ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── time_l1_units (5) ─────────────────────────────────────────────

        WordEntity(id = 38501, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "time", transliteration = "[taɪm]", translation = "время",
            definition = "What clocks measure — the steady flow of seconds, minutes and hours.",
            definitionNative = "То, что показывают часы — ровный поток секунд, минут и часов.",
            example = "What time does the film start, at six or at seven?",
            exampleNative = "В какое time начинается фильм — в шесть или в семь?",
            pos = "noun", semanticGroup = "time_l1_units", fillInBlankExclusions = listOf(38502L, 38503L, 38504L, 38505L),
            fillInBlankDistractors = listOf("year", "month", "season", "week", "weekday", "age", "holiday", "calendar", "colour", "country", "city", "price", "size", "street", "school", "name", "weather"),
            quizConflicts = listOf(38504L, 38513L, 38502L, 38503L)),

        WordEntity(id = 38502, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "moment", transliteration = "[ˈmoʊmənt]", translation = "момент",
            definition = "A very short bit of time — just a heartbeat or two.",
            definitionNative = "Очень короткий отрезок времени — буквально на пару ударов сердца.",
            example = "Please wait here, the lift will come in a moment.",
            exampleNative = "Пожалуйста, подождите здесь, лифт приедет через moment.",
            pos = "noun", semanticGroup = "time_l1_units", fillInBlankExclusions = listOf(38501L, 38503L, 38505L),
            fillInBlankDistractors = listOf("year", "month", "week", "century", "decade", "fortnight", "season", "lifetime", "weekday", "holiday", "birthday", "calendar", "clock", "timer", "winter", "summer"),
            quizConflicts = listOf(38508L, 38501L, 38503L)),

        WordEntity(id = 38503, setId = 385, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "period", transliteration = "[ˈpɪriəd]", translation = "период",
            definition = "A stretch of time with a clear start and end — like a school lesson.",
            definitionNative = "Отрезок времени с понятным началом и концом — как один школьный урок.",
            example = "In England, the period from June to August is called summer.",
            exampleNative = "В Англии period с июня по август называют летом.",
            pos = "noun", semanticGroup = "time_l1_units", fillInBlankExclusions = listOf(38501L, 38502L, 38504L, 38505L),
            fillInBlankDistractors = listOf("moment", "minute", "hour", "second", "weekend", "weekday", "day", "date", "midday", "morning", "evening", "afternoon", "night", "midnight", "sunrise", "birthday", "calendar", "clock", "timer"),
            quizConflicts = listOf(38501L, 38502L, 38504L, 38507L, 38513L)),

        WordEntity(id = 38504, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "age", transliteration = "[eɪʤ]", translation = "возраст",
            definition = "How many years a person, animal or thing has already lived.",
            definitionNative = "Сколько лет уже прожил человек, животное или вещь.",
            example = "My grandmother lived to the age of ninety-five.",
            exampleNative = "Моя бабушка дожила до age девяноста пяти лет.",
            pos = "noun", semanticGroup = "time_l1_units", fillInBlankExclusions = listOf(38501L, 38502L, 38503L, 38505L),
            fillInBlankDistractors = listOf("year", "month", "week", "birthday", "date", "time", "day", "moment", "century", "hour", "minute", "season", "number", "height", "weight", "calendar", "name", "price", "street"),
            quizConflicts = listOf(38501L, 38503L)),

        WordEntity(id = 38505, setId = 385, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "timer", transliteration = "[ˈtaɪmər]", translation = "таймер",
            definition = "A small device that counts down the minutes and beeps at the end.",
            definitionNative = "Маленькое устройство, которое отсчитывает минуты и пищит, когда время вышло.",
            example = "Set the kitchen timer for ten minutes and take the eggs out when it beeps.",
            exampleNative = "Поставь кухонный timer на десять минут и достань яйца, когда он запищит.",
            pos = "noun", semanticGroup = "time_l1_units", fillInBlankExclusions = listOf(38501L, 38502L, 38503L),
            fillInBlankDistractors = listOf("calendar", "kettle", "fridge", "freezer", "scale", "lamp", "diary", "table", "tap", "sink", "plate", "knife", "spoon", "cupboard", "chair", "shelf", "bowl", "drawer")),

        // ── time_l1_calendar (5) ──────────────────────────────────────────

        WordEntity(id = 38506, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "calendar", transliteration = "[ˈkæləndər]", translation = "календарь",
            definition = "A grid of days and months that helps you plan the whole year.",
            definitionNative = "Сетка из дней и месяцев — помогает планировать весь год.",
            example = "This calendar shows all the days and months of the year.",
            exampleNative = "Этот calendar показывает все дни и месяцы года.",
            pos = "noun", semanticGroup = "time_l1_calendar", fillInBlankExclusions = listOf(38507L, 38508L, 38509L),
            fillInBlankDistractors = listOf("clock", "timer", "map", "thermometer", "dictionary", "ticket", "menu", "photo", "painting", "mirror", "window", "lamp", "camera", "envelope", "ruler", "stamp", "recipe")),

        WordEntity(id = 38507, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "vacation", transliteration = "[veɪˈkeɪʃən]", translation = "отпуск, каникулы",
            definition = "Days off from work or school — used to travel, relax or visit family.",
            definitionNative = "Дни без работы или учёбы — обычно для путешествий, отдыха или семьи.",
            example = "We spent our summer vacation at the seaside, swimming every day.",
            exampleNative = "Свой летний vacation мы провели у моря, купаясь каждый день.",
            pos = "noun", semanticGroup = "time_l1_calendar", fillInBlankExclusions = listOf(38506L, 38508L, 38509L),
            quizConflicts = listOf(38503L),
            fillInBlankDistractors = listOf("lesson", "exam", "meeting", "homework", "timetable", "calendar", "moment", "midday", "office", "classroom", "report", "uniform", "breakfast", "dinner", "weather", "clock", "ticket")),

        WordEntity(id = 38508, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "event", transliteration = "[ɪˈvɛnt]", translation = "событие",
            definition = "Something planned or important that happens on a specific date.",
            definitionNative = "Что-то запланированное или важное, что происходит в конкретную дату.",
            example = "The football final is the biggest sports event of the year.",
            exampleNative = "Футбольный финал — самое большое спортивное event года.",
            pos = "noun", semanticGroup = "time_l1_calendar", fillInBlankExclusions = listOf(38502L, 38506L, 38507L, 38509L),
            fillInBlankDistractors = listOf("club", "team", "centre", "hall", "field", "school", "magazine", "teacher", "coach", "trainer", "player", "star", "fan", "doctor", "shop", "bag", "jacket", "shirt"),
            quizConflicts = listOf(38502L)),

        WordEntity(id = 38509, setId = 385, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "weekday", transliteration = "[ˈwikˌdeɪ]", translation = "будний день",
            definition = "Not Saturday or Sunday, but the time when most people go to work.",
            definitionNative = "Понедельник, вторник, среда, четверг или пятница — когда большинство на работе.",
            example = "Tuesday is a weekday, so the children have to go to school.",
            exampleNative = "Вторник — это weekday, поэтому детям нужно идти в школу.",
            pos = "noun", semanticGroup = "time_l1_calendar", fillInBlankExclusions = listOf(38506L, 38507L),
            fillInBlankDistractors = listOf("weekend", "holiday", "vacation", "birthday", "month", "season", "week", "year", "century", "festival", "midday", "moment", "calendar", "clock", "lesson", "party", "teacher"),
            quizConflicts = listOf(38510L)),

        WordEntity(id = 38510, setId = 385, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "midweek", transliteration = "[ˌmɪdˈwik]", translation = "в середине недели",
            definition = "Around Wednesday — after Monday and Tuesday but before Friday.",
            definitionNative = "Где-то между вторником и четвергом — вдали и от прошлых, и от будущих выходных.",
            example = "Cinema tickets are cheaper midweek, on Wednesdays, than at the weekend.",
            exampleNative = "Билеты в кино midweek, по средам, дешевле, чем в выходные.",
            pos = "adverb", semanticGroup = "time_l1_calendar", fillInBlankExclusions = listOf(38511L, 38512L, 38516L, 38517L),
            fillInBlankDistractors = listOf("tonight", "tomorrow", "yesterday", "today", "monthly", "yearly", "annually", "hourly", "overnight", "soon", "lately", "recently", "once", "forever", "instantly", "afterwards"),
            quizConflicts = listOf(38509L, 38511L)),

        // ── time_l1_dayparts (5) ──────────────────────────────────────────

        WordEntity(id = 38511, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "midday", transliteration = "[ˌmɪdˈdeɪ]", translation = "полдень",
            definition = "Twelve o'clock, when the sun is at its highest.",
            definitionNative = "Середина светлого времени суток — когда солнце стоит выше всего.",
            example = "We always eat lunch at midday, when the clock shows twelve.",
            exampleNative = "Мы всегда обедаем в midday, когда часы показывают двенадцать.",
            pos = "noun", semanticGroup = "time_l1_dayparts", fillInBlankExclusions = listOf(38513L, 38514L, 38515L),
            quizConflicts = listOf(38513L, 38514L, 38510L),
            fillInBlankDistractors = listOf("sunset", "sunrise", "dawn", "dusk", "twilight", "nightfall", "daybreak", "bedtime", "teatime", "breakfast", "dinner", "six", "seven", "eight", "nine", "ten", "three")),

        WordEntity(id = 38512, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "tonight", transliteration = "[təˈnaɪt]", translation = "сегодня вечером",
            definition = "This evening, just a few hours from now.",
            definitionNative = "Через несколько часов, когда стемнеет, но ещё до завтрашнего утра.",
            example = "Go to bed early tonight, because your exam is tomorrow morning.",
            exampleNative = "Ложись tonight спать пораньше, потому что завтра утром у тебя экзамен.",
            pos = "adverb", semanticGroup = "time_l1_dayparts", fillInBlankExclusions = listOf(38510L, 38511L, 38517L),
            fillInBlankDistractors = listOf("yesterday", "last night", "last week", "last month", "next month", "next year", "recently", "lately", "already", "still", "usually", "rarely", "seldom", "monthly", "yearly", "annually"),
            quizConflicts = listOf(38515L, 38516L, 38517L)),

        WordEntity(id = 38513, setId = 385, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "daytime", transliteration = "[ˈdeɪˌtaɪm]", translation = "дневное время",
            definition = "The bright hours between sunrise and sunset.",
            definitionNative = "Светлые часы между восходом и закатом — пока солнце над горизонтом.",
            example = "In the daytime the sun shines, and at night we see the stars.",
            exampleNative = "В daytime светит солнце, а ночью мы видим звёзды.",
            pos = "noun", semanticGroup = "time_l1_dayparts", fillInBlankExclusions = listOf(38511L, 38514L, 38515L),
            fillInBlankDistractors = listOf("twilight", "dark", "darkness", "dusk", "moonlight", "nighttime", "gloom", "shade", "shadow", "fog", "rain", "storm", "basement", "cellar", "tunnel", "cave", "cupboard", "calendar"),
            quizConflicts = listOf(38503L, 38514L, 38501L, 38511L)),

        WordEntity(id = 38514, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "daylight", transliteration = "[ˈdeɪˌlaɪt]", translation = "дневной свет",
            definition = "What the sun gives us from morning until evening, without any lamps.",
            definitionNative = "То, что даёт нам солнце с утра до вечера, — без ламп и фонарей.",
            example = "We don't need the lamp: enough daylight comes through the big window.",
            exampleNative = "Лампа нам не нужна: через большое окно проходит достаточно daylight.",
            pos = "noun", semanticGroup = "time_l1_dayparts", fillInBlankExclusions = listOf(38511L, 38513L, 38515L),
            quizConflicts = listOf(38513L, 38515L, 38511L),
            fillInBlankDistractors = listOf("darkness", "fog", "smoke", "dust", "shade", "snow", "rain", "ice", "noise", "water", "sand", "mud", "paint", "furniture", "food", "bread", "money")),

        WordEntity(id = 38515, setId = 385, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "twilight", transliteration = "[ˈtwaɪˌlaɪt]", translation = "сумерки",
            definition = "The soft light right before night, when colours fade to grey.",
            definitionNative = "Мягкий свет перед самой ночью, когда цвета становятся серыми.",
            example = "The sun had just set, and in the soft twilight we could hardly see the path.",
            exampleNative = "Солнце только что село, и в мягких twilight мы едва различали тропинку.",
            pos = "noun", semanticGroup = "time_l1_dayparts", fillInBlankExclusions = listOf(38511L, 38513L, 38514L),
            fillInBlankDistractors = listOf("sunshine", "daylight", "sunlight", "daytime", "midday", "noon", "sunrise", "morning", "afternoon", "lightning", "rainbow", "weekday", "calendar", "carpet", "pillow", "blanket", "cushion"),
            quizConflicts = listOf(38512L, 38514L)),

        // ── time_l1_relative (5) ──────────────────────────────────────────

        WordEntity(id = 38516, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "soon", transliteration = "[sun]", translation = "скоро",
            definition = "After a short bit of time — not right now, but very close.",
            definitionNative = "Через короткое время — не сейчас, но уже вот-вот.",
            example = "Put your coat on, the taxi will be here soon!",
            exampleNative = "Надевай пальто, такси будет здесь soon!",
            pos = "adverb", semanticGroup = "time_l1_relative", fillInBlankExclusions = listOf(38510L, 38512L, 38517L, 38518L, 38519L),
            quizConflicts = listOf(38512L, 38517L),
            fillInBlankDistractors = listOf("yesterday", "recently", "lately", "rarely", "usually", "seldom", "never", "always", "often", "monthly", "yearly", "last week", "last night", "last month", "last year", "annually")),

        WordEntity(id = 38517, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "later", transliteration = "[ˈleɪtər]", translation = "позже",
            definition = "At some time after now — not immediately but at a future moment.",
            definitionNative = "Не сейчас и не сразу, а когда пройдёт какое-то время.",
            example = "I'm cooking now, so I'll read your letter later.",
            exampleNative = "Я сейчас готовлю, поэтому прочитаю твоё письмо later.",
            pos = "adverb", semanticGroup = "time_l1_relative", fillInBlankExclusions = listOf(38510L, 38512L, 38516L, 38518L, 38519L),
            quizConflicts = listOf(38512L, 38516L),
            fillInBlankDistractors = listOf("yesterday", "already", "earlier", "before", "recently", "lately", "still", "rarely", "usually", "seldom", "monthly", "yearly", "last week", "last night", "last month")),

        WordEntity(id = 38518, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "ago", transliteration = "[əˈɡoʊ]", translation = "тому назад",
            definition = "Used to count time passed since an event — three days, two years.",
            definitionNative = "Используется, чтобы посчитать, сколько прошло — три дня, два года.",
            example = "We moved to this flat two years ago, when I was six.",
            exampleNative = "Мы переехали в эту квартиру два года ago, когда мне было шесть.",
            pos = "adverb", semanticGroup = "time_l1_relative", fillInBlankExclusions = listOf(38516L, 38517L, 38519L),
            quizConflicts = listOf(38520L)),

        WordEntity(id = 38519, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "still", transliteration = "[stɪl]", translation = "всё ещё",
            definition = "Used when something keeps going on right up to now.",
            definitionNative = "Используется, когда что-то продолжается прямо до настоящего момента.",
            example = "It was raining this morning, and it is still raining now.",
            exampleNative = "Сегодня утром шёл дождь, и сейчас он still идёт.",
            pos = "adverb", semanticGroup = "time_l1_relative", fillInBlankExclusions = listOf(38516L, 38517L, 38518L, 38521L, 38522L),
            fillInBlankDistractors = listOf("rarely", "usually", "seldom", "never", "often", "sometimes", "soon", "later", "once", "recently", "yesterday", "tomorrow", "last night", "monthly", "yearly")),

        WordEntity(id = 38520, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "recent", transliteration = "[ˈrisənt]", translation = "недавний",
            definition = "Happening a short time before now — fresh in memory.",
            definitionNative = "Случившийся совсем незадолго до нынешнего дня — ещё свежий в памяти.",
            example = "These are recent photos: I took them only yesterday.",
            exampleNative = "Это recent фотографии: я сделал их только вчера.",
            pos = "adjective", semanticGroup = "time_l1_relative", fillInBlankExclusions = listOf(38523L, 38524L, 38525L),
            fillInBlankDistractors = listOf("old", "ancient", "historic", "future", "childhood", "outdated", "antique", "yearly", "monthly", "annual", "hourly", "former", "medieval", "prehistoric", "Victorian", "wartime"),
            quizConflicts = listOf(38518L)),

        // ── time_l1_freq (5) ──────────────────────────────────────────────

        WordEntity(id = 38521, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "usually", transliteration = "[ˈjuʒəwəli]", translation = "обычно",
            definition = "In most cases — about how things normally go.",
            definitionNative = "В большинстве случаев — про то, как чаще всего бывает.",
            example = "I usually walk to school, but today I'm going by bus.",
            exampleNative = "До школы я usually хожу пешком, но сегодня еду на автобусе.",
            pos = "adverb", semanticGroup = "time_l1_freq", fillInBlankExclusions = listOf(38519L, 38522L),
            quizConflicts = listOf(38523L),
            fillInBlankDistractors = listOf("soon", "later", "already", "recently", "lately", "suddenly", "nearly", "almost", "exactly", "extremely", "completely", "monthly", "yearly", "yesterday", "badly")),

        WordEntity(id = 38522, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "rarely", transliteration = "[ˈrɛrli]", translation = "редко",
            definition = "Almost never — only on a few days out of many.",
            definitionNative = "Почти никогда — может быть, пару раз за целый год.",
            example = "It rarely snows in Egypt, because it's hot and dry there.",
            exampleNative = "В Египте rarely идёт снег, потому что там жарко и сухо.",
            pos = "adverb", semanticGroup = "time_l1_freq", fillInBlankExclusions = listOf(38519L, 38521L),
            fillInBlankDistractors = listOf("usually", "often", "always", "regularly", "frequently", "constantly", "normally", "generally", "commonly", "still", "already", "soon", "later", "exactly", "completely")),

        WordEntity(id = 38523, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "regular", transliteration = "[ˈrɛɡjələr]", translation = "регулярный",
            definition = "Happening at the same times again and again — like clockwork.",
            definitionNative = "Происходящий снова и снова в одни и те же моменты — как по часам.",
            example = "I have regular piano lessons, every Monday and Thursday at five.",
            exampleNative = "У меня regular уроки фортепиано — каждый понедельник и четверг в пять.",
            pos = "adjective", semanticGroup = "time_l1_freq", fillInBlankExclusions = listOf(38520L, 38524L, 38525L),
            quizConflicts = listOf(38521L, 38524L, 38525L),
            fillInBlankDistractors = listOf("rare", "monthly", "yearly", "annual", "occasional", "daily", "nightly", "weekend", "midday", "recent", "past", "previous", "random", "unplanned", "seasonal", "ancient")),

        WordEntity(id = 38524, setId = 385, languagePair = "en-ru", rarity = "COMMON",
            original = "monthly", transliteration = "[ˈmənθli]", translation = "ежемесячный",
            definition = "Happening twelve times a year, like a salary.",
            definitionNative = "Повторяющийся двенадцать раз в год, как квартплата.",
            example = "This monthly magazine comes out twelve times a year.",
            exampleNative = "Этот monthly журнал выходит двенадцать раз в год.",
            pos = "adjective", semanticGroup = "time_l1_freq", fillInBlankExclusions = listOf(38523L, 38525L),
            fillInBlankDistractors = listOf("yearly", "annual", "daily", "weekly", "fortnightly", "hourly", "nightly", "seasonal", "one-off", "weekend", "Sunday", "Saturday", "Monday", "Christmas", "summer", "winter", "final"),
            quizConflicts = listOf(38523L, 38525L)),

        WordEntity(id = 38525, setId = 385, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "yearly", transliteration = "[ˈjɪrli]", translation = "ежегодный",
            definition = "Happening once every twelve months, like a birthday.",
            definitionNative = "Случающийся раз в двенадцать месяцев, как день рождения.",
            example = "The village holds its yearly festival every August, just before the harvest.",
            exampleNative = "Деревня устраивает свой yearly фестиваль каждый август, прямо перед сбором урожая.",
            pos = "adjective", semanticGroup = "time_l1_freq", fillInBlankExclusions = listOf(38520L, 38523L, 38524L),
            fillInBlankDistractors = listOf("monthly", "daily", "weekly", "hourly", "nightly", "fortnightly", "one-off", "recent", "previous", "spring", "winter", "Christmas", "Easter", "Halloween", "December", "January", "midwinter"),
            quizConflicts = listOf(38523L, 38524L)),
    )
}
