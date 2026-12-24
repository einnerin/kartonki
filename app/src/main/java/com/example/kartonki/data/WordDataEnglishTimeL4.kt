package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Время и календарь (L4, RARE+EPIC).
 *
 * Set 388: «Время и календарь» — профессиональный.
 *          Продвинутая хронология, специальные календарные системы (Gregorian,
 *          Julian, lunisolar, paschal), темпоральные явления (perihelion,
 *          aphelion, precession), формальные ориентиры (heretofore, hitherto,
 *          hereinafter), продвинутые фазы (perpetuity, transience, ephemerality)
 *          — лексика уровня B2-C1, какой пользуются юристы, астрономы,
 *          историки, философы.
 *
 * Тема «Время и календарь» — продолжение L1 (set 385), L2 (set 386), L3 (set 387).
 * Все 25 слов проверены на отсутствие в наборах 31, 63, 70, 72, 76, 77, 80, 82,
 * 216, 233, 242, 385-387 и других файлах WordData*.kt (grep по `original = "..."`).
 * В частности обойдены anachronism (Expanded), retrospective (EntertainmentL4),
 * solstice (Expanded), posterity (Batch13), chronicle (WordDataEnglish),
 * imminent / transient / perennial / interim / ephemeral / nascent / incipient
 * (WordDataEnglish), antiquated (TimeL3), hourly (TimeL2), antiquarian (HistoryL4),
 * jubilee (Expanded) и crepuscular / gloaming (WeatherL5) — все они уже есть.
 *
 * Распределение редкости: 17 EPIC + 8 RARE — два смежных уровня (B2 + C1).
 *
 * SemanticGroups (5 × 5):
 *   time_l4_chronology_pro    — anachronistic, chronicler, posthumous, antedate, postdate
 *   time_l4_calendar_advanced — gregorian, julian, lunisolar, intercalary, paschal
 *   time_l4_temporal_phenomena — precession, analemma, perihelion, aphelion, sidereal
 *   time_l4_relative_formal   — heretofore, hitherto, hereinafter, forthwith, henceforward
 *   time_l4_phases_pro        — recurrence, perpetuity, transience, fleetingness, ephemerality
 *
 * Word IDs: setId × 100 + position (38801..38825).
 *
 * fillInBlankExclusions / isFillInBlankSafe — не выставлены здесь (defaults в
 * WordEntity). FILL_IN_BLANK pipeline инжектит их централизованно после wave;
 * если поставить их заранее, pipeline пропустит запись (известный баг).
 */
object WordDataEnglishTimeL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 388,
            languagePair = "en-ru",
            orderIndex = 388,
            name = "Время и календарь",
            description = "Хронологические термины, астрономические явления и формальные ориентиры",
            topic = "Время и календарь",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 388 — Время и календарь: профессиональный (L4, RARE+EPIC)    ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── time_l4_chronology_pro (5) ────────────────────────────────────

        WordEntity(id = 38801, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "anachronistic", transliteration = "[əˌnækrəˈnɪstɪk]", translation = "анахроничный, не соответствующий эпохе",
            definition = "Out of place in time — like a wristwatch worn by a Roman soldier in a film.",
            definitionNative = "Не на своём месте во времени — как наручные часы у римского легионера в фильме.",
            example = "The smartphone in the film about medieval knights was clearly anachronistic.",
            exampleNative = "Смартфон в фильме о средневековых рыцарях был явно anachronistic.",
            pos = "adjective", semanticGroup = "time_l4_chronology_pro", fillInBlankExclusions = listOf(38803L),
            fillInBlankDistractors = listOf("posthumous", "centennial", "perennial", "seasonal", "annual", "hourly", "ancestral", "nocturnal", "lunar", "hereditary", "feudal", "monastic", "geological", "migratory", "extinct", "edible", "prenatal", "biennial")),

        WordEntity(id = 38802, setId = 388, languagePair = "en-ru", rarity = "RARE",
            original = "chronicler", transliteration = "[ˈkrɑnɪklər]", translation = "летописец, хронист",
            definition = "A person who writes down events in the order they happen, year after year.",
            definitionNative = "Человек, который год за годом заносит в книгу всё важное по порядку.",
            example = "As the king's official chronicler, he had to write down the events of each year.",
            exampleNative = "Как официальный chronicler короля, он должен был записывать события каждого года.",
            pos = "noun", semanticGroup = "time_l4_chronology_pro",
            fillInBlankDistractors = listOf("jester", "falconer", "executioner", "armourer", "treasurer", "messenger", "physician", "bodyguard", "coachman", "huntsman", "cook", "gardener", "tailor", "barber", "musician", "blacksmith", "taster", "baker")),

        WordEntity(id = 38803, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "posthumous", transliteration = "[ˈpɑsʧəməs]", translation = "посмертный",
            definition = "Happening or given after a person has died — like a medal awarded to a fallen soldier.",
            definitionNative = "Случившийся или полученный, когда человека уже нет в живых, — как медаль павшему солдату.",
            example = "The painter died poor and unknown; his posthumous fame came decades later.",
            exampleNative = "Художник умер бедным и безвестным; его posthumous слава пришла десятилетия спустя.",
            pos = "adjective", semanticGroup = "time_l4_chronology_pro",
            fillInBlankDistractors = listOf("lifelong", "childhood", "teenage", "youthful", "boyhood", "ancestral", "prenatal", "hereditary", "medieval", "prehistoric", "seasonal", "yearly", "weekly", "nightly", "hourly", "daytime", "lunar", "infant")),

        WordEntity(id = 38804, setId = 388, languagePair = "en-ru", rarity = "RARE",
            original = "antedate", transliteration = "[ˈæntɪˌdeɪt]", translation = "помечать задним числом, предшествовать",
            definition = "To come earlier in time than something else, or to put a past day on a paper.",
            definitionNative = "Поставить на бумаге более раннюю дату, чем сегодня, или быть раньше чего-то по времени.",
            example = "The cave paintings antedate the invention of writing by thousands of years.",
            exampleNative = "Наскальные рисунки на тысячи лет antedate изобретению письменности.",
            pos = "verb", semanticGroup = "time_l4_chronology_pro", fillInBlankExclusions = listOf(38805L),
            fillInBlankDistractors = listOf("outnumber", "commemorate", "celebrate", "schedule", "record", "repeat", "renew", "rewind", "interrupt", "forecast", "measure", "imitate", "illustrate", "translate", "outweigh", "overtake", "cancel", "forget")),

        WordEntity(id = 38805, setId = 388, languagePair = "en-ru", rarity = "RARE",
            original = "postdate", transliteration = "[ˌpoʊstˈdeɪt]", translation = "датировать будущим числом",
            definition = "To write a day that has not come yet on a cheque, so nobody can use it before then.",
            definitionNative = "Поставить на чеке или бумаге день, который ещё не наступил.",
            example = "He asked me to postdate the cheque so it couldn't be cashed until Friday.",
            exampleNative = "Он попросил меня postdate чек, чтобы его нельзя было обналичить до пятницы.",
            pos = "verb", semanticGroup = "time_l4_chronology_pro", fillInBlankExclusions = listOf(38804L),
            fillInBlankDistractors = listOf("refund", "memorise", "commemorate", "prolong", "adjourn", "rewind", "rehearse", "recite", "interrupt", "recharge", "inflate", "unpack", "harvest", "overtake", "translate", "punctuate")),

        // ── time_l4_calendar_advanced (5) ─────────────────────────────────

        WordEntity(id = 38806, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "Gregorian", transliteration = "[ɡrɪˈɡɔriən]", translation = "григорианский",
            definition = "Of the calendar most countries use today, fixed by a Pope in 1582.",
            definitionNative = "Относящийся к календарю, который папа римский ввёл в 1582 году; по нему живёт почти весь мир.",
            example = "Most of the world now uses the Gregorian calendar, introduced by a pope in 1582.",
            exampleNative = "Почти весь мир сейчас пользуется Gregorian календарём, который ввёл папа римский в 1582 году.",
            pos = "adjective", semanticGroup = "time_l4_calendar_advanced", fillInBlankExclusions = listOf(38807L, 38808L, 38809L, 38810L),
            fillInBlankDistractors = listOf("Julian", "Hebrew", "Chinese", "Islamic", "Mayan", "Aztec", "Persian", "Babylonian", "Hindu", "Buddhist", "Coptic", "Celtic", "Viking", "Athenian", "Olympic", "Victorian", "Georgian")),

        WordEntity(id = 38807, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "Julian", transliteration = "[ˈʤuljən]", translation = "юлианский",
            definition = "Of the older Roman calendar brought in by Caesar — still used by some churches.",
            definitionNative = "Относящийся к старому римскому календарю, который ввёл Цезарь; по нему живут некоторые церкви.",
            example = "Named after Caesar, the Julian calendar served Europe for some sixteen centuries.",
            exampleNative = "Названный в честь Цезаря, Julian календарь служил Европе около шестнадцати веков.",
            pos = "adjective", semanticGroup = "time_l4_calendar_advanced", fillInBlankExclusions = listOf(38806L, 38808L, 38809L, 38810L),
            fillInBlankDistractors = listOf("Gregorian", "Hebrew", "Chinese", "Islamic", "Mayan", "Aztec", "Persian", "Babylonian", "Hindu", "Buddhist", "Coptic", "Celtic", "Viking", "Athenian", "Olympic", "Victorian", "Georgian")),

        WordEntity(id = 38808, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "lunisolar", transliteration = "[ˌluːnɪˈsoʊlər]", translation = "лунно-солнечный",
            definition = "Of a calendar that follows both the moon's phases and the sun's seasons at once.",
            definitionNative = "О календаре, который учитывает и фазы ночного светила, и смену времён года.",
            example = "A lunisolar calendar follows both the moon's phases and the sun's yearly path.",
            exampleNative = "В основе lunisolar календаря — и фазы луны, и годовой путь солнца.",
            pos = "adjective", semanticGroup = "time_l4_calendar_advanced", fillInBlankExclusions = listOf(38806L, 38807L, 38810L),
            fillInBlankDistractors = listOf("stellar", "terrestrial", "galactic", "nocturnal", "fiscal", "weekly", "monthly", "school", "sporting", "magnetic", "business", "solar", "lunar", "Gregorian", "Julian", "racing", "football")),

        WordEntity(id = 38809, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "intercalary", transliteration = "[ɪnˈtɜːrkəˌlɛri]", translation = "вставной, дополнительный (о дне, месяце)",
            definition = "Of an extra day or month added to a calendar to keep it in step with the seasons.",
            definitionNative = "Добавленный к обычному году, чтобы счёт времени совпадал с природой, — как 29 февраля.",
            example = "Leap years need one intercalary day to keep the calendar in step with the seasons.",
            exampleNative = "Високосным годам нужен один intercalary день, чтобы календарь не расходился с временами года.",
            pos = "adjective", semanticGroup = "time_l4_calendar_advanced", fillInBlankExclusions = listOf(38806L, 38807L, 38808L, 38810L),
            fillInBlankDistractors = listOf("sidereal", "nocturnal", "festive", "memorial", "ordinary", "eventful", "rainy", "sunny", "stormy", "foggy", "cloudless", "lucky", "sleepless", "lazy", "quiet", "wasted", "posthumous", "paschal")),

        WordEntity(id = 38810, setId = 388, languagePair = "en-ru", rarity = "RARE",
            original = "paschal", transliteration = "[ˈpæskəl]", translation = "пасхальный",
            definition = "Of the church holiday of Easter — used for special candles, services and dates.",
            definitionNative = "Связанный с весенним церковным праздником, на который пекут куличи и красят яйца.",
            example = "At Easter the priest lights the tall paschal candle, a symbol of the risen Christ.",
            exampleNative = "На Пасху священник зажигает высокую paschal свечу — символ воскресшего Христа.",
            pos = "adjective", semanticGroup = "time_l4_calendar_advanced", fillInBlankExclusions = listOf(38806L, 38807L, 38808L, 38809L),
            fillInBlankDistractors = listOf("pagan", "heathen", "secular", "nuptial", "bridal", "funeral", "harvest", "midsummer", "autumnal", "birthday", "anniversary", "wartime", "patriotic", "nautical", "culinary", "lunar", "lunisolar", "edible")),

        // ── time_l4_temporal_phenomena (5) ────────────────────────────────

        WordEntity(id = 38811, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "precession", transliteration = "[priˈsɛʃən]", translation = "прецессия",
            definition = "The very slow wobble of the Earth's axis, like a dying spinning top, over many centuries.",
            definitionNative = "Очень медленное круговое движение земной оси, как у волчка, который вот-вот упадёт.",
            example = "Because of precession, the Earth's axis slowly traces a circle, like a spinning top.",
            exampleNative = "Из-за precession земная ось медленно описывает круг, как вращающийся волчок.",
            pos = "noun", semanticGroup = "time_l4_temporal_phenomena", fillInBlankExclusions = listOf(38812L, 38813L, 38814L),
            fillInBlankDistractors = listOf("erosion", "evaporation", "condensation", "radiation", "humidity", "lightning", "photosynthesis", "combustion", "pollution", "hibernation", "migration", "fermentation", "navigation", "ventilation", "vegetation", "irrigation", "insulation", "digestion")),

        WordEntity(id = 38812, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "analemma", transliteration = "[ˌænəˈlɛmə]", translation = "аналемма",
            definition = "The figure-of-eight loop the sun traces in the sky if you photograph it at noon all year.",
            definitionNative = "Вытянутая восьмёрка, которую солнце рисует на небе, если снимать его в полдень круглый год.",
            example = "Photographed at the same hour all year, the sun draws a figure-of-eight called the analemma.",
            exampleNative = "Если снимать солнце в один и тот же час весь год, оно рисует восьмёрку под названием analemma.",
            pos = "noun", semanticGroup = "time_l4_temporal_phenomena", fillInBlankExclusions = listOf(38811L, 38813L, 38814L),
            fillInBlankDistractors = listOf("equator", "horizon", "eclipse", "solstice", "equinox", "zodiac", "meridian", "corona", "aurora", "crescent", "comet", "constellation", "zenith", "perihelion", "axis", "pole star", "galaxy", "new moon")),

        WordEntity(id = 38813, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "perihelion", transliteration = "[ˌpɛrɪˈhiːliən]", translation = "перигелий",
            definition = "The point in a planet's orbit where it comes the closest to the sun.",
            definitionNative = "Точка на орбите планеты, где она ближе всего подходит к солнцу.",
            example = "At perihelion, a planet is closer to the Sun than anywhere else on its orbit.",
            exampleNative = "В perihelion планета ближе к Солнцу, чем где-либо ещё на своей орбите.",
            pos = "noun", semanticGroup = "time_l4_temporal_phenomena", fillInBlankExclusions = listOf(38811L, 38812L, 38814L),
            fillInBlankDistractors = listOf("aphelion", "equinox", "full moon", "midnight", "noon", "midday", "dawn", "daybreak", "sunrise", "sunset", "dusk", "twilight", "nightfall", "sea level", "bedtime", "breakfast", "half-time")),

        WordEntity(id = 38814, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "aphelion", transliteration = "[æˈfiːliən]", translation = "афелий",
            definition = "The point in a planet's orbit where it is the farthest from the sun.",
            definitionNative = "Точка на орбите планеты, где она дальше всего от солнца.",
            example = "A planet moves most slowly at aphelion, its farthest point from the Sun.",
            exampleNative = "Медленнее всего планета движется в aphelion, самой далёкой от Солнца точке.",
            pos = "noun", semanticGroup = "time_l4_temporal_phenomena", fillInBlankExclusions = listOf(38811L, 38812L, 38813L),
            fillInBlankDistractors = listOf("perihelion", "equinox", "full moon", "midnight", "noon", "midday", "dawn", "daybreak", "sunrise", "sunset", "dusk", "twilight", "nightfall", "sea level", "bedtime", "breakfast", "half-time")),

        WordEntity(id = 38815, setId = 388, languagePair = "en-ru", rarity = "RARE",
            original = "sidereal", transliteration = "[saɪˈdɪriəl]", translation = "сидерический, звёздный",
            definition = "Measured by the stars, not the sun — used by astronomers for precise time.",
            definitionNative = "Отмеряемый не по солнцу, а по далёким светилам, — такие сутки нужны астрономам.",
            example = "Astronomers use sidereal time, based on the stars rather than the Sun.",
            exampleNative = "Астрономы пользуются sidereal временем, которое отсчитывают по звёздам, а не по Солнцу.",
            pos = "adjective", semanticGroup = "time_l4_temporal_phenomena", fillInBlankExclusions = listOf(38807L),
            fillInBlankDistractors = listOf("seasonal", "lunar", "summer", "prime", "peak", "spare", "leisure", "holiday", "closing", "opening", "waiting", "office", "lunch", "injury", "rehearsal", "quality", "cooking", "travel")),

        // ── time_l4_relative_formal (5) ───────────────────────────────────

        WordEntity(id = 38816, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "heretofore", transliteration = "[ˌhɪrtuˈfɔːr]", translation = "до сих пор, ранее",
            definition = "Up to this point in time — a stiff, old-fashioned word found in legal papers.",
            definitionNative = "До этого момента — чопорное старомодное слово, что встречается в юридических бумагах.",
            example = "Letters heretofore kept secret were finally read out in court.",
            exampleNative = "Письма, heretofore хранившиеся в тайне, наконец зачитали в суде.",
            pos = "adverb", semanticGroup = "time_l4_relative_formal", fillInBlankExclusions = listOf(38817L, 38818L, 38819L, 38820L),
            fillInBlankDistractors = listOf("hereinafter", "forthwith", "tomorrow", "simultaneously", "instantly", "abruptly", "hourly", "nightly", "weekly", "annually", "punctually", "hastily", "clockwise", "sideways", "loudly", "aloud", "politely", "fluently"),
            quizConflicts = listOf(38817L)),

        WordEntity(id = 38817, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "hitherto", transliteration = "[ˌhɪðərˈtuː]", translation = "до сего времени",
            definition = "Until now — a formal way to say something has been true up to the present.",
            definitionNative = "Вплоть до этой минуты — книжный способ сказать, что раньше всё было именно так.",
            example = "The telescope revealed distant galaxies hitherto unknown to science.",
            exampleNative = "Телескоп открыл далёкие галактики, hitherto неизвестные науке.",
            pos = "adverb", semanticGroup = "time_l4_relative_formal", fillInBlankExclusions = listOf(38816L, 38818L, 38819L, 38820L),
            fillInBlankDistractors = listOf("hereinafter", "forthwith", "hourly", "nightly", "weekly", "annually", "punctually", "promptly", "hastily", "seldom", "clockwise", "patiently", "eagerly", "politely", "loudly", "jointly", "cheaply", "fluently"),
            quizConflicts = listOf(38816L)),

        WordEntity(id = 38818, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "hereinafter", transliteration = "[ˌhɪrɪnˈæftər]", translation = "далее (по тексту)",
            definition = "From this point on in a written paper — a formal pointer used by lawyers.",
            definitionNative = "С этого места и до конца документа — формальный указатель, которым пользуются юристы.",
            example = "The buyer, hereinafter referred to as the Client, accepts the terms below.",
            exampleNative = "Покупатель, hereinafter именуемый Клиентом, принимает изложенные ниже условия.",
            pos = "adverb", semanticGroup = "time_l4_relative_formal", fillInBlankExclusions = listOf(38816L, 38817L, 38819L, 38820L),
            fillInBlankDistractors = listOf("annually", "hourly", "nightly", "weekly", "punctually", "overnight", "hastily", "barely", "yesterday", "tomorrow", "clockwise", "backwards", "sideways", "silently", "patiently", "fluently", "indoors", "upstairs"),
            quizConflicts = listOf(38820L)),

        WordEntity(id = 38819, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "forthwith", transliteration = "[ˌfɔːrθˈwɪθ]", translation = "немедленно, тотчас же",
            definition = "Right now without any delay — a stern, formal way of saying at once.",
            definitionNative = "Прямо сейчас, без всяких задержек — так строго пишут в приказах.",
            example = "The judge ordered the innocent man to be released forthwith, without a moment's delay.",
            exampleNative = "Судья приказал освободить невиновного forthwith, без малейшего промедления.",
            pos = "adverb", semanticGroup = "time_l4_relative_formal", fillInBlankExclusions = listOf(38816L, 38817L, 38818L, 38820L),
            fillInBlankDistractors = listOf("hitherto", "heretofore", "hereinafter", "formerly", "previously", "recently", "lately", "yesterday", "long ago", "seldom", "rarely", "sometimes", "hourly", "nightly", "weekly", "monthly", "yearly", "annually"),
            quizConflicts = listOf(38820L)),

        WordEntity(id = 38820, setId = 388, languagePair = "en-ru", rarity = "RARE",
            original = "thereafter", transliteration = "[ðɛrˈæftər]", translation = "после этого, в дальнейшем",
            definition = "Following that moment or event — a formal word common in contracts and biographies.",
            definitionNative = "С того момента, о котором только что шла речь, — слово из договоров и биографий.",
            example = "She moved to Paris in 1920 and lived there for ten years thereafter.",
            exampleNative = "Она переехала в Париж в 1920 году и thereafter прожила там десять лет.",
            pos = "adverb", semanticGroup = "time_l4_relative_formal", fillInBlankExclusions = listOf(38816L, 38817L, 38818L, 38819L),
            quizConflicts = listOf(38818L, 38819L),
            fillInBlankDistractors = listOf("hitherto", "heretofore", "beforehand", "previously", "yesterday", "tomorrow", "tonight", "seldom", "hourly", "weekly", "simultaneously", "instantly", "formerly", "yet", "lately", "overnight")),

        // ── time_l4_phases_pro (5) ────────────────────────────────────────

        WordEntity(id = 38821, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "recurrence", transliteration = "[rɪˈkɜːrəns]", translation = "повторение, рецидив",
            definition = "Something happening again, often in a pattern — like a fever returning each spring.",
            definitionNative = "Когда нечто случается снова, часто по образцу — как жар, что возвращается каждой весной.",
            example = "After treatment, doctors watched the patient closely for any recurrence of the cancer.",
            exampleNative = "После лечения врачи внимательно следили, нет ли у пациента recurrence рака.",
            pos = "noun", semanticGroup = "time_l4_phases_pro", fillInBlankExclusions = listOf(38822L, 38823L, 38824L, 38825L),
            fillInBlankDistractors = listOf("simultaneity", "duration", "chronology", "anniversary", "commemoration", "postponement", "cancellation", "precession", "inheritance", "celebration", "rehearsal", "imitation", "translation", "invention", "approval", "abundance", "punctuality", "nostalgia")),

        WordEntity(id = 38822, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "perpetuity", transliteration = "[ˌpɜːrpəˈtuːəti]", translation = "вечность, бессрочность",
            definition = "A state that lasts for all time without end — used in legal and formal speech.",
            definitionNative = "Состояние, что длится во все времена без конца — встречается в юридической и высокой речи.",
            example = "The land was granted to the family in perpetuity, so it is theirs for ever.",
            exampleNative = "Землю пожаловали семье in perpetuity, так что она принадлежит им навсегда.",
            pos = "noun", semanticGroup = "time_l4_phases_pro", fillInBlankExclusions = listOf(38821L, 38823L, 38824L, 38825L),
            fillInBlankDistractors = listOf("abeyance", "hindsight", "infancy", "adolescence", "slow motion", "rotation", "transit", "captivity", "disguise", "miniature", "reverse", "unison", "bloom", "moderation", "mid-air", "retreat", "flames")),

        WordEntity(id = 38823, setId = 388, languagePair = "en-ru", rarity = "EPIC",
            original = "transience", transliteration = "[ˈtrænziəns]", translation = "быстротечность, недолговечность",
            definition = "The quality of being short-lived — like flowers that bloom for only a day.",
            definitionNative = "Когда всё в жизни проходит, не задерживаясь, — как цветы, что распускаются всего на день.",
            example = "Autumn leaves remind the poet of the transience of life: nothing lasts for long.",
            exampleNative = "Осенние листья напоминают поэту о transience жизни: ничто не длится долго.",
            pos = "noun", semanticGroup = "time_l4_phases_pro", fillInBlankExclusions = listOf(38821L, 38822L, 38824L, 38825L),
            fillInBlankDistractors = listOf("perpetuity", "eternity", "longevity", "continuity", "recurrence", "antiquity", "chronology", "stability", "seniority", "punctuality", "abundance", "complexity", "generosity", "variety", "symmetry", "warmth", "loudness", "equality"),
            quizConflicts = listOf(38824L, 38825L)),

        WordEntity(id = 38824, setId = 388, languagePair = "en-ru", rarity = "RARE",
            original = "fleetingness", transliteration = "[ˈfliːtɪŋnəs]", translation = "мимолётность",
            definition = "The way a thing or moment slips by very fast and is gone before you grasp it.",
            definitionNative = "Свойство вещи или мига проскальзывать очень быстро и исчезать раньше, чем ты успел ухватить.",
            example = "The fleetingness of childhood struck her: one moment a baby, the next a grown man.",
            exampleNative = "Её поразила fleetingness детства: только что младенец, а вот уже взрослый мужчина.",
            pos = "noun", semanticGroup = "time_l4_phases_pro", fillInBlankExclusions = listOf(38821L, 38822L, 38823L, 38825L),
            fillInBlankDistractors = listOf("endlessness", "permanence", "slowness", "duration", "length", "recurrence", "monotony", "stillness", "routine", "boredom", "innocence", "loneliness", "cruelty", "safety", "warmth", "silence", "punctuality", "carelessness"),
            quizConflicts = listOf(38825L, 38823L)),

        WordEntity(id = 38825, setId = 388, languagePair = "en-ru", rarity = "RARE",
            original = "ephemerality", transliteration = "[ɪˌfɛməˈrælɪti]", translation = "эфемерность",
            definition = "The quality of lasting only a very short time — like a soap bubble or a sunset.",
            definitionNative = "Свойство существовать совсем недолго — как мыльный пузырь или закат.",
            example = "Sandcastles are admired for their ephemerality: the next tide washes them away.",
            exampleNative = "Песочными замками восхищаются за их ephemerality: следующий прилив их смывает.",
            pos = "noun", semanticGroup = "time_l4_phases_pro", fillInBlankExclusions = listOf(38821L, 38822L, 38823L, 38824L),
            fillInBlankDistractors = listOf("durability", "permanence", "longevity", "antiquity", "timelessness", "endurance", "sturdiness", "seniority", "punctuality", "usefulness", "accuracy", "fertility", "hospitality", "loyalty", "fluency", "loudness", "honesty", "generosity"),
            quizConflicts = listOf(38824L, 38823L)),
    )
}
