package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Время и календарь (L2, UNCOMMON+RARE).
 *
 * Set 386: «Время и календарь» — продвинутый уровень.
 *          Эпохи, расписания, дополнительные части суток и продвинутые
 *          ориентиры/частотные наречия уровня A2-B2 (UNCOMMON+RARE).
 *          Не пересекается с L1 (set 385) и старыми наборами по времени
 *          (Batch7 «Повседневная жизнь», Batch12/13, Holidays и др.).
 *
 * Распределение редкости: 18 UNCOMMON + 7 RARE — два смежных уровня (A2-B1 + B2).
 *
 * SemanticGroups (5 × 5):
 *   time_l2_periods         — lifetime, millennium, epoch, chronology, duration
 *   time_l2_calendar_pro    — countdown, reschedule, postpone, punctual, fortnightly
 *   time_l2_dayparts_extra  — nightfall, daybreak, midsummer, weeknight, workweek
 *   time_l2_relative_pro    — eventually, meanwhile, beforehand, afterward, henceforth
 *   time_l2_freq_pro        — frequently, seldom, occasionally, constantly, hourly
 *
 * Word IDs: setId × 100 + position (38601..38625).
 *
 * fillInBlankExclusions / isFillInBlankSafe не задаются — заполнятся через
 * FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishTimeL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 386,
            languagePair = "en-ru",
            orderIndex = 386,
            name = "Время и календарь",
            description = "Эпохи, расписания и продвинутые ориентиры во времени",
            topic = "Время и календарь",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 386 — Время и календарь: продвинутый (L2, UNCOMMON+RARE)     ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── time_l2_periods (5) ───────────────────────────────────────────

        WordEntity(id = 38601, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "lifetime", transliteration = "[ˈlaɪfˌtaɪm]", translation = "вся жизнь, время жизни",
            definition = "All the years a person or thing exists — from birth to the very end.",
            definitionNative = "Все годы, что человек или вещь существуют — от рождения и до самого конца.",
            example = "In his ninety-year lifetime, Grandpa lived in five different countries.",
            exampleNative = "За свою девяностолетнюю lifetime дедушка пожил в пяти разных странах.",
            pos = "noun", semanticGroup = "time_l2_periods", fillInBlankExclusions = listOf(38602L, 38603L, 38605L, 38614L),
            fillInBlankDistractors = listOf("childhood", "adolescence", "fortnight", "weekend", "gap year", "semester", "summer", "winter", "morning", "evening", "holiday", "honeymoon", "lunch break", "night shift", "coffee break", "school trip", "birthday"),
            quizConflicts = listOf(38602L, 38603L, 38604L)),

        WordEntity(id = 38602, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "duration", transliteration = "[dʊˈreɪʃən]", translation = "продолжительность",
            definition = "The length of time something lasts — from the moment it starts until it ends.",
            definitionNative = "Длина отрезка, в течение которого что-то идёт — от начала до конца события.",
            example = "The duration of the film is two hours and ten minutes.",
            exampleNative = "У фильма duration — два часа десять минут.",
            pos = "noun", semanticGroup = "time_l2_periods", fillInBlankExclusions = listOf(38601L, 38603L, 38604L, 38605L),
            quizConflicts = listOf(38601L, 38604L),
            fillInBlankDistractors = listOf("start time", "deadline", "date", "frequency", "speed", "price", "title", "plot", "director", "budget", "genre", "screen", "poster", "quality", "language", "age limit")),

        WordEntity(id = 38603, setId = 386, languagePair = "en-ru", rarity = "RARE",
            original = "millennium", transliteration = "[məˈlɛniəm]", translation = "тысячелетие",
            definition = "A period of one thousand years — like a huge step in human history.",
            definitionNative = "Десять веков подряд — огромный шаг в истории человечества.",
            example = "The cathedral turned one thousand this year — it has stood for a whole millennium.",
            exampleNative = "В этом году собору исполнилась тысяча лет — он стоит уже целое millennium.",
            pos = "noun", semanticGroup = "time_l2_periods", fillInBlankExclusions = listOf(38601L, 38602L, 38605L, 38614L),
            fillInBlankDistractors = listOf("decade", "century", "fortnight", "month", "season", "week", "weekend", "semester", "generation", "minute", "summer", "afternoon", "quarter", "night", "winter", "day", "morning"),
            quizConflicts = listOf(38601L, 38604L)),

        WordEntity(id = 38604, setId = 386, languagePair = "en-ru", rarity = "RARE",
            original = "epoch", transliteration = "[ˈɛpək]", translation = "эпоха (значимый период)",
            definition = "A long stretch of history marked by something important — wars, kings or new ideas.",
            definitionNative = "Длинный кусок истории, отмеченный чем-то важным — войнами, королями или новыми идеями.",
            example = "The invention of the wheel began a new epoch for humankind.",
            exampleNative = "Изобретение колеса открыло для человечества новую epoch.",
            pos = "noun", semanticGroup = "time_l2_periods", fillInBlankExclusions = listOf(38601L, 38602L, 38603L, 38605L, 38606L),
            fillInBlankDistractors = listOf("weekend", "semester", "weekday", "fortnight", "midnight", "nightfall", "midsummer", "lifetime", "duration", "deadline", "timetable", "lunch break", "birthday", "appointment", "queue", "workshop", "meeting"),
            quizConflicts = listOf(38601L, 38602L, 38603L, 38605L)),

        WordEntity(id = 38605, setId = 386, languagePair = "en-ru", rarity = "RARE",
            original = "chronology", transliteration = "[krəˈnɑləʤi]", translation = "хронология",
            definition = "A list of events in the exact order they happened in time.",
            definitionNative = "Список событий в точном порядке, в каком они шли во времени.",
            example = "With a date beside every event, the chronology of her life is easy to follow.",
            exampleNative = "Когда возле каждого события стоит дата, chronology её жизни легко проследить.",
            pos = "noun", semanticGroup = "time_l2_periods", fillInBlankExclusions = listOf(38601L, 38602L, 38603L, 38604L),
            fillInBlankDistractors = listOf("duration", "length", "speed", "frequency", "deadline", "meaning", "purpose", "cost", "quality", "secret", "joy", "beauty", "goal", "danger", "value", "price", "comfort"),
            quizConflicts = listOf(38604L)),

        // ── time_l2_calendar_pro (5) ──────────────────────────────────────

        WordEntity(id = 38606, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "countdown", transliteration = "[ˈkaʊntˌdaʊn]", translation = "обратный отсчёт",
            definition = "Saying numbers backwards — three, two, one — just before something big starts.",
            definitionNative = "Когда вслух называют числа от большего к меньшему — три, два, один — перед стартом.",
            example = "Everyone shouted the countdown: three, two, one, Happy New Year!",
            exampleNative = "Все хором кричали countdown: три, два, один, с Новым годом!",
            pos = "noun", semanticGroup = "time_l2_calendar_pro",
            fillInBlankDistractors = listOf("date", "deadline", "timetable", "calendar", "duration", "chronology", "alphabet", "password", "address", "weather", "headline", "nickname", "question", "recipe", "warning", "forecast", "menu")),

        WordEntity(id = 38607, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "reschedule", transliteration = "[riˈskɛʤʊl]", translation = "перенести (встречу)",
            definition = "To move a planned meeting or event to a different day or time.",
            definitionNative = "Сдвинуть запланированное событие на новый день или час.",
            example = "We must reschedule today's meeting for Friday because the boss is ill.",
            exampleNative = "Нам нужно reschedule сегодняшнюю встречу на пятницу, потому что начальник заболел.",
            pos = "verb", semanticGroup = "time_l2_calendar_pro", fillInBlankExclusions = listOf(38608L),
            quizConflicts = listOf(38608L),
            fillInBlankDistractors = listOf("attend", "start", "finish", "interrupt", "miss", "join", "enjoy", "celebrate", "describe", "remember", "discuss", "ignore", "count", "hurry", "waste", "predict")),

        WordEntity(id = 38608, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "postpone", transliteration = "[poʊstˈpoʊn]", translation = "отложить (на потом)",
            definition = "To push an event to a later date — not today, maybe next week.",
            definitionNative = "Передвинуть событие на более поздний срок — не сегодня, может быть, на следующую неделю.",
            example = "The storm was so strong that they had to postpone the wedding until spring.",
            exampleNative = "Буря была такой сильной, что им пришлось postpone свадьбу до весны.",
            pos = "verb", semanticGroup = "time_l2_calendar_pro", fillInBlankExclusions = listOf(38607L),
            quizConflicts = listOf(38607L),
            fillInBlankDistractors = listOf("attend", "begin", "finish", "celebrate", "hurry", "miss", "repeat", "enjoy", "film", "host", "remember", "describe", "photograph", "decorate", "ruin", "watch", "invite")),

        WordEntity(id = 38609, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "punctual", transliteration = "[ˈpʌŋkʧuəl]", translation = "пунктуальный",
            definition = "Always arriving exactly at the agreed time — never a minute late.",
            definitionNative = "Всегда приходящий ровно в назначенный час — ни на минуту не опаздывая.",
            example = "Anna is always punctual: she has never been a minute late.",
            exampleNative = "Анна всегда punctual: она ещё ни разу не опоздала ни на минуту.",
            pos = "adjective", semanticGroup = "time_l2_calendar_pro",
            fillInBlankDistractors = listOf("polite", "patient", "tidy", "honest", "hard-working", "forgetful", "lazy", "generous", "cheerful", "friendly", "confident", "shy", "brave", "calm", "curious", "creative", "quiet", "modest")),

        WordEntity(id = 38610, setId = 386, languagePair = "en-ru", rarity = "RARE",
            original = "fortnightly", transliteration = "[ˈfɔrtˌnaɪtli]", translation = "раз в две недели",
            definition = "Once every two weeks — for example, on every second Friday.",
            definitionNative = "Каждые четырнадцать дней — например, по пятницам через одну.",
            example = "Our book club meets fortnightly, so I have two weeks to finish each novel.",
            exampleNative = "Наш книжный клуб собирается fortnightly, так что у меня две недели, чтобы дочитать каждый роман.",
            pos = "adverb", semanticGroup = "time_l2_calendar_pro", fillInBlankExclusions = listOf(38621L, 38622L, 38623L, 38624L, 38625L),
            fillInBlankDistractors = listOf("daily", "weekly", "hourly", "monthly", "yearly", "nightly", "annually", "quarterly", "twice a week", "every morning", "every evening", "every weekend", "every hour", "every ten years", "non-stop", "continuously", "constantly"),
            quizConflicts = listOf(38623L)),

        // ── time_l2_dayparts_extra (5) ────────────────────────────────────

        WordEntity(id = 38611, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "nightfall", transliteration = "[ˈnaɪtˌfɔl]", translation = "наступление ночи",
            definition = "The moment when the sky turns dark and the day quietly ends.",
            definitionNative = "Миг, когда небо темнеет и день тихо подходит к концу.",
            example = "At nightfall, the sky grew dark and the first stars came out.",
            exampleNative = "С nightfall небо потемнело и появились первые звёзды.",
            pos = "noun", semanticGroup = "time_l2_dayparts_extra", fillInBlankExclusions = listOf(38612L, 38613L, 38614L, 38615L),
            fillInBlankDistractors = listOf("daybreak", "sunrise", "dawn", "noon", "midday", "first light", "mid-morning", "lunchtime", "midsummer", "breakfast", "lunch", "brunch", "playtime", "break time", "twelve noon", "ten in the morning"),
            quizConflicts = listOf(38613L)),

        WordEntity(id = 38612, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "daybreak", transliteration = "[ˈdeɪˌbreɪk]", translation = "рассвет",
            definition = "The very first light in the sky — when birds begin to sing.",
            definitionNative = "Самый первый свет на небе — когда птицы только начинают петь.",
            example = "We left at daybreak, when the sun was just coming up.",
            exampleNative = "Мы выехали на daybreak, когда солнце только вставало.",
            pos = "noun", semanticGroup = "time_l2_dayparts_extra", fillInBlankExclusions = listOf(38611L, 38613L, 38614L, 38615L),
            fillInBlankDistractors = listOf("nightfall", "dusk", "sunset", "midnight", "noon", "midday", "mid-afternoon", "bedtime", "lunchtime", "teatime", "dinnertime", "lunch", "supper", "closing time", "playtime", "break time", "ten at night")),

        WordEntity(id = 38613, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "weeknight", transliteration = "[ˈwiːkˌnaɪt]", translation = "вечер буднего дня",
            definition = "Any evening from Monday to Thursday, when people have to get up early the next day.",
            definitionNative = "Время после ужина с понедельника по четверг, когда завтра снова рано вставать.",
            example = "It's a weeknight, so the children must go to bed early for school.",
            exampleNative = "Сегодня weeknight, так что дети должны рано лечь спать из-за школы.",
            pos = "noun", semanticGroup = "time_l2_dayparts_extra", fillInBlankExclusions = listOf(38611L, 38612L, 38614L, 38615L),
            fillInBlankDistractors = listOf("weekend", "Saturday", "bank holiday", "public holiday", "day off", "morning", "lunchtime", "leap year", "lifetime", "century", "countdown", "birthday", "festival", "picnic", "wedding", "sleepover", "concert", "carnival"),
            quizConflicts = listOf(38611L, 38614L)),

        WordEntity(id = 38614, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "working week", transliteration = "[ˈwɜːrkˌwiːk]", translation = "рабочая неделя",
            definition = "The days from Monday to Friday, when most people do their jobs.",
            definitionNative = "Пять дней подряд, когда взрослые заняты в офисах и на заводах, а потом идут выходные.",
            example = "Our working week runs from Monday to Friday, and we rest at weekends.",
            exampleNative = "Наша working week длится с понедельника по пятницу, а по выходным мы отдыхаем.",
            pos = "noun", semanticGroup = "time_l2_dayparts_extra", fillInBlankExclusions = listOf(38611L, 38612L, 38613L, 38615L),
            fillInBlankDistractors = listOf("weekend", "fortnight", "day off", "bank holiday", "lunch break", "coffee break", "weeknight", "school year", "leap year", "decade", "century", "lifetime", "evening", "honeymoon", "birthday", "breakfast", "marathon"),
            quizConflicts = listOf(38613L)),

        WordEntity(id = 38615, setId = 386, languagePair = "en-ru", rarity = "RARE",
            original = "midsummer", transliteration = "[ˌmɪdˈsʌmər]", translation = "середина лета",
            definition = "The time around the longest days of the year, in late June.",
            definitionNative = "Пора самых длинных дней в году — примерно конец июня.",
            example = "At midsummer, the days are at their longest and the nights are short.",
            exampleNative = "В midsummer дни самые длинные, а ночи короткие.",
            pos = "noun", semanticGroup = "time_l2_dayparts_extra", fillInBlankExclusions = listOf(38611L, 38612L, 38613L, 38614L),
            fillInBlankDistractors = listOf("midwinter", "Christmas", "New Year", "Halloween", "nightfall", "daybreak", "noon", "midday", "midnight", "dawn", "dusk", "sunrise", "sunset", "lunchtime", "breakfast", "bedtime", "teatime", "half-time")),

        // ── time_l2_relative_pro (5) ──────────────────────────────────────

        WordEntity(id = 38616, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "eventually", transliteration = "[ɪˈvɛnʧuəli]", translation = "в конце концов",
            definition = "After a long while — when something finally happens after delays.",
            definitionNative = "Спустя долгое время — когда что-то всё же случается после задержек и неудач.",
            example = "After five failed attempts, she eventually passed her driving test.",
            exampleNative = "После пяти неудачных попыток она eventually сдала на права.",
            pos = "adverb", semanticGroup = "time_l2_relative_pro", fillInBlankExclusions = listOf(38617L, 38618L, 38619L, 38620L, 38623L),
            fillInBlankDistractors = listOf("seldom", "frequently", "constantly", "occasionally", "rarely", "often", "usually", "sometimes", "regularly", "hourly", "weekly", "monthly", "annually", "nightly", "fortnightly", "henceforth", "beforehand"),
            quizConflicts = listOf(38617L, 38618L)),

        WordEntity(id = 38617, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "meanwhile", transliteration = "[ˈminˌwaɪl]", translation = "тем временем",
            definition = "During the same period, as another thing is still going on.",
            definitionNative = "Параллельно с другим действием — один моет посуду, а другой её вытирает.",
            example = "Dad was still cooking dinner; meanwhile, the children laid the table.",
            exampleNative = "Папа ещё готовил ужин; meanwhile дети накрыли на стол.",
            pos = "adverb", semanticGroup = "time_l2_relative_pro", fillInBlankExclusions = listOf(38616L, 38618L, 38619L, 38620L, 38621L, 38622L, 38623L, 38624L),
            fillInBlankDistractors = listOf("henceforth", "hourly", "weekly", "fortnightly", "annually", "seldom", "rarely", "long ago", "next week", "in the future", "once upon a time", "otherwise", "for example", "in other words", "in conclusion", "on the contrary", "in short"),
            quizConflicts = listOf(38616L, 38618L)),

        WordEntity(id = 38618, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "afterwards", transliteration = "[ˈæftərwərd]", translation = "потом, после этого",
            definition = "Later, when the thing you were just talking about is over.",
            definitionNative = "Позже — когда то, о чём только что шла речь, уже закончилось.",
            example = "We had dinner first and went for a long walk afterwards.",
            exampleNative = "Сначала мы поужинали, а afterwards пошли на долгую прогулку.",
            pos = "adverb", semanticGroup = "time_l2_relative_pro", fillInBlankExclusions = listOf(38610L, 38616L, 38617L, 38619L, 38620L, 38621L, 38623L, 38624L),
            fillInBlankDistractors = listOf("beforehand", "previously", "earlier", "before", "formerly", "already", "henceforth", "lately", "nowadays", "tomorrow", "so far", "until now", "forever", "hourly", "annually", "seldom", "fortnightly"),
            quizConflicts = listOf(38616L, 38617L, 38620L)),

        WordEntity(id = 38619, setId = 386, languagePair = "en-ru", rarity = "RARE",
            original = "beforehand", transliteration = "[bɪˈfɔrˌhænd]", translation = "заранее",
            definition = "Earlier than the main event, so that you have time to get ready.",
            definitionNative = "До того, как событие началось — чтобы успеть подготовиться.",
            example = "The film is popular, so buy your tickets beforehand, not at the door.",
            exampleNative = "Фильм популярный, так что купи билеты beforehand, а не у входа.",
            pos = "adverb", semanticGroup = "time_l2_relative_pro", fillInBlankExclusions = listOf(38610L, 38616L, 38617L, 38618L, 38620L, 38621L, 38623L, 38624L, 38625L),
            fillInBlankDistractors = listOf("afterwards", "later", "eventually", "henceforth", "at the last minute", "after the show", "too late", "next year", "someday", "lately", "hourly", "constantly", "occasionally", "annually", "seldom", "fortnightly", "forever", "nightly")),

        WordEntity(id = 38620, setId = 386, languagePair = "en-ru", rarity = "RARE",
            original = "henceforth", transliteration = "[ˌhɛnsˈfɔrθ]", translation = "отныне, впредь",
            definition = "From this moment on — used in formal speech for new rules.",
            definitionNative = "С этого момента и далее — употребляется в формальной речи для новых правил.",
            example = "The king declared that henceforth every seventh day would be a day of rest.",
            exampleNative = "Король объявил, что henceforth каждый седьмой день будет днём отдыха.",
            pos = "adverb", semanticGroup = "time_l2_relative_pro", fillInBlankExclusions = listOf(38616L, 38617L, 38618L, 38619L, 38623L),
            quizConflicts = listOf(38618L),
            fillInBlankDistractors = listOf("formerly", "previously", "beforehand", "yesterday", "last year", "long ago", "lately", "recently", "earlier", "already", "just now", "so far", "in the past", "seldom", "rarely", "hourly", "constantly")),

        // ── time_l2_freq_pro (5) ──────────────────────────────────────────

        WordEntity(id = 38621, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "frequently", transliteration = "[ˈfrikwəntli]", translation = "часто",
            definition = "Many times in a given period — much more often than only sometimes.",
            definitionNative = "Много раз за какой-то промежуток, а не от случая к случаю.",
            example = "Buses to the airport leave frequently — there is one every few minutes.",
            exampleNative = "Автобусы в аэропорт отправляются frequently — каждые несколько минут есть рейс.",
            pos = "adverb", semanticGroup = "time_l2_freq_pro", fillInBlankExclusions = listOf(38610L, 38616L, 38622L, 38623L, 38624L, 38625L),
            fillInBlankDistractors = listOf("rarely", "seldom", "occasionally", "sometimes", "daily", "weekly", "monthly", "yearly", "annually", "fortnightly", "twice a week", "once a month", "every Friday", "every other day", "beforehand", "henceforth", "eventually"),
            quizConflicts = listOf(38624L, 38625L, 38623L)),

        WordEntity(id = 38622, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "seldom", transliteration = "[ˈsɛldəm]", translation = "редко",
            definition = "Almost never — perhaps just a few times in many months.",
            definitionNative = "Почти никогда — может быть, пару раз за много месяцев.",
            example = "He seldom eats meat — maybe once or twice a year.",
            exampleNative = "Он seldom ест мясо — может быть, раз или два в год.",
            pos = "adverb", semanticGroup = "time_l2_freq_pro", fillInBlankExclusions = listOf(38616L, 38621L, 38623L, 38624L, 38625L),
            fillInBlankDistractors = listOf("often", "always", "frequently", "usually", "constantly", "regularly", "normally", "generally", "continually", "typically", "repeatedly", "nearly always", "permanently", "hourly", "daily", "weekly", "eventually", "henceforth"),
            quizConflicts = listOf(38623L)),

        WordEntity(id = 38623, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "occasionally", transliteration = "[əˈkeɪʒənəli]", translation = "иногда, время от времени",
            definition = "Now and then — from time to time, but not on any regular plan.",
            definitionNative = "Несколько раз в месяц или в год, без твёрдого графика — просто когда придётся.",
            example = "We usually eat at home, but occasionally we go to a restaurant.",
            exampleNative = "Обычно мы едим дома, но occasionally ходим в ресторан.",
            pos = "adverb", semanticGroup = "time_l2_freq_pro", fillInBlankExclusions = listOf(38610L, 38616L, 38621L, 38622L, 38624L, 38625L),
            fillInBlankDistractors = listOf("always", "constantly", "continuously", "permanently", "forever", "normally", "generally", "hourly", "every hour", "every single day", "all day long", "non-stop", "henceforth", "beforehand", "formerly", "previously"),
            quizConflicts = listOf(38610L, 38621L, 38622L)),

        WordEntity(id = 38624, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "constantly", transliteration = "[ˈkɑnstəntli]", translation = "постоянно, непрерывно",
            definition = "All the time, again and again — it never seems to end.",
            definitionNative = "Всё время, снова и снова — кажется, что это никогда не закончится.",
            example = "My old fridge hums constantly, day and night, without a single pause.",
            exampleNative = "Мой старый холодильник гудит constantly, днём и ночью, без единой паузы.",
            pos = "adverb", semanticGroup = "time_l2_freq_pro", fillInBlankExclusions = listOf(38616L, 38621L, 38622L, 38623L, 38625L),
            fillInBlankDistractors = listOf("occasionally", "seldom", "rarely", "sometimes", "briefly", "now and then", "once a day", "hourly", "weekly", "fortnightly", "monthly", "yearly", "annually", "beforehand", "henceforth", "eventually", "afterwards"),
            quizConflicts = listOf(38625L, 38621L)),

        WordEntity(id = 38625, setId = 386, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hourly", transliteration = "[ˈaʊərli]", translation = "ежечасно, каждый час",
            definition = "Once every sixty minutes — like news on the radio.",
            definitionNative = "Раз в шестьдесят минут — например, так выходят новости по радио.",
            example = "The church bell rings hourly — at one, two, three and so on.",
            exampleNative = "Церковный колокол звонит hourly — в час, в два, в три и так далее.",
            pos = "adverb", semanticGroup = "time_l2_freq_pro", fillInBlankExclusions = listOf(38610L, 38621L, 38622L, 38623L, 38624L),
            fillInBlankDistractors = listOf("daily", "weekly", "monthly", "yearly", "nightly", "fortnightly", "annually", "every minute", "every second", "constantly", "continuously", "non-stop", "seldom", "rarely", "once a day", "at noon", "only at midnight", "beforehand"),
            quizConflicts = listOf(38624L, 38621L)),
    )
}
