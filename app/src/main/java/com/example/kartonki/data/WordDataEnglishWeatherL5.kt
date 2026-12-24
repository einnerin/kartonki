package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Погода и климат (L5, EPIC+LEGENDARY).
 *
 * Set 379: «Погода и климат» — носитель/архаика.
 *          Литературная и поэтическая лексика погоды: региональные ветра,
 *          архаичные сезонные прилагательные, поэтика света и сумерек,
 *          книжная зима, образные явления атмосферы (C1-C2+).
 *
 * Тема «Погода и климат» — продолжение L1 (set 375), L2 (set 376), L3 (set 377).
 * L4 (set 378) — соседний уровень (B2-C1), создаётся в той же волне.
 * Старые погодные наборы (sets 21, 226, 227) — занимают base lexicon.
 *
 * Все 25 слов этого сета не пересекаются ни с одним существующим английским
 * словом в базе (проверено grep по `original = "..."`). В частности обойдены
 * уже занятые архаичные/поэт. слова: zephyr, mistral, foehn, harmattan,
 * chinook (set 333 NatureL5); aurora, halo, alpenglow, petrichor, mirage
 * (set 333); sirocco, tempest (set 226); doldrums (EverydayL4); solstice,
 * equinox (set 216); drought (set 49); gust, squall (sets 226/227).
 *
 * Распределение редкости: 18 LEGENDARY + 7 EPIC — два смежных уровня (C1 + C2+).
 *
 * SemanticGroups (5 × 5):
 *   weather_l5_winds_archaic     — bora, khamsin, simoom, levanter, etesian
 *   weather_l5_seasons_archaic   — brumal, hyemal, estival, vernal, autumnal
 *   weather_l5_light_dusk        — crepuscular, gloaming, lambent, empyrean, firmament
 *   weather_l5_winter_archaic    — hoarfrost, rime, gelid, hyperborean, fimbulwinter
 *   weather_l5_atmosphere_poetic — susurrus, gossamer, thunderhead, tempestuous, maelstrom
 *
 * Word IDs: setId × 100 + position (37901..37925).
 *
 * fillInBlankExclusions / isFillInBlankSafe — НЕ задаются здесь. Заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave (известный баг:
 * если выставить заранее, pipeline пропустит запись).
 */
object WordDataEnglishWeatherL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 379,
            languagePair = "en-ru",
            orderIndex = 379,
            name = "Погода и климат",
            description = "Литературная и архаичная погодная лексика",
            topic = "Погода и климат",
            level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 379 — Погода и климат: носитель/архаика (L5, EPIC+LEGENDARY) ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── weather_l5_winds_archaic (5) ──────────────────────────────────

        WordEntity(id = 37901, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bora",
            transliteration = "[ˈbɔrə]",
            translation = "бора (холодный нисходящий ветер Адриатики)",
            definition = "A fierce cold wind that rushes down from the mountains to the Adriatic coast.",
            definitionNative = "Ледяной шквал, что срывается с гор на берега Хорватии и Триеста.",
            example = "Trieste is famous for the bora, an icy mountain wind that rushes down to the Adriatic.",
            exampleNative = "Триест знаменит своей bora — ледяным горным ветром, который обрушивается на Адриатику.",
            pos = "noun", semanticGroup = "weather_l5_winds_archaic", fillInBlankExclusions = listOf(37902L, 37903L, 37904L, 37905L, 37925L),
            fillInBlankDistractors = listOf("khamsin", "simoom", "levanter", "etesian", "sirocco", "harmattan", "chinook", "haboob", "monsoon", "typhoon", "tornado", "trade wind", "sea breeze", "jet stream", "sandstorm", "heatwave"),
            quizConflicts = listOf(37904L, 37905L, 37902L, 37903L)),

        WordEntity(id = 37902, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "khamsin",
            transliteration = "[xæmˈsiːn]",
            translation = "хамсин (жаркий сухой ветер Северной Африки)",
            definition = "A hot dry desert wind that covers Egypt in sand and dust for days in spring.",
            definitionNative = "Знойный поток пыли и песка из пустыни, что весной накрывает Египет на несколько дней.",
            example = "Every spring in Cairo, the hot khamsin blows dust in from the desert.",
            exampleNative = "Каждую весну в Каире горячий khamsin приносит пыль из пустыни.",
            pos = "noun", semanticGroup = "weather_l5_winds_archaic", fillInBlankExclusions = listOf(37901L, 37903L, 37904L, 37905L),
            fillInBlankDistractors = listOf("bora", "levanter", "mistral", "etesian", "chinook", "monsoon", "typhoon", "hurricane", "trade wind", "sea breeze", "jet stream", "blizzard", "snowstorm", "hailstorm", "fog bank", "Gulf Stream"),
            quizConflicts = listOf(37904L, 37905L, 37901L, 37903L)),

        WordEntity(id = 37903, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "simoom",
            transliteration = "[sɪˈmum]",
            translation = "самум (раскалённая пыльная буря)",
            definition = "A burning sand-laden gale of the Sahara and Arabian deserts, choking and blinding.",
            definitionNative = "Жгучий песчаный вихрь Сахары и Аравии — душит и слепит путника.",
            example = "The travellers lay face down in the Sahara until the burning simoom had passed.",
            exampleNative = "Путники лежали ничком в Сахаре, пока не пронёсся обжигающий simoom.",
            pos = "noun", semanticGroup = "weather_l5_winds_archaic", fillInBlankExclusions = listOf(37901L, 37902L, 37904L, 37905L),
            fillInBlankDistractors = listOf("bora", "mistral", "levanter", "etesian", "monsoon", "typhoon", "hurricane", "sea breeze", "blizzard", "snowstorm", "hailstorm", "ice storm", "cold snap", "fog bank", "sleet", "avalanche", "tsunami"),
            quizConflicts = listOf(37904L, 37905L, 37901L, 37902L)),

        WordEntity(id = 37904, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "levanter",
            transliteration = "[ləˈvæntər]",
            translation = "леванте (восточный ветер Средиземноморья)",
            definition = "A strong easterly that blows across the Strait of Gibraltar and the western Mediterranean.",
            definitionNative = "Сильный влажный поток воздуха со стороны восхода — дует через Гибралтар.",
            example = "The levanter, a damp east wind, often brings cloud to the Rock of Gibraltar.",
            exampleNative = "Влажный восточный ветер levanter часто приносит облака к Гибралтарской скале.",
            pos = "noun", semanticGroup = "weather_l5_winds_archaic", fillInBlankExclusions = listOf(37901L, 37902L, 37903L, 37905L),
            fillInBlankDistractors = listOf("khamsin", "bora", "simoom", "etesian", "mistral", "harmattan", "chinook", "haboob", "westerly", "monsoon", "typhoon", "tornado", "blizzard", "jet stream", "sandstorm", "heatwave"),
            quizConflicts = listOf(37905L, 37901L, 37902L, 37903L)),

        WordEntity(id = 37905, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "etesian",
            transliteration = "[ɪˈtiʒən]",
            translation = "этезии (северный летний ветер Эгейского моря)",
            definition = "A dry northerly that blows over the Aegean Sea every summer.",
            definitionNative = "Сухой поток воздуха, что каждый июль и август остужает греческие острова.",
            example = "In July and August, the dry etesian cools the Greek islands in the Aegean.",
            exampleNative = "В июле и августе сухие etesian охлаждают греческие острова в Эгейском море.",
            pos = "noun", semanticGroup = "weather_l5_winds_archaic", fillInBlankExclusions = listOf(37901L, 37902L, 37903L, 37904L),
            fillInBlankDistractors = listOf("khamsin", "simoom", "levanter", "harmattan", "chinook", "haboob", "monsoon", "typhoon", "hurricane", "tornado", "sandstorm", "heatwave", "blizzard", "snowstorm", "hailstorm", "fog bank"),
            quizConflicts = listOf(37904L, 37901L, 37902L, 37903L)),

        // ── weather_l5_seasons_archaic (5) ────────────────────────────────

        WordEntity(id = 37906, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "brumal",
            transliteration = "[ˈbruːməl]",
            translation = "зимний (поэтич./арх.)",
            definition = "Belonging to the coldest, darkest time of the year — a literary word.",
            definitionNative = "Относящийся к холодному тёмному времени года — книжное слово об этой поре.",
            example = "Under deep snow and a pale low sun, the brumal landscape lay silent.",
            exampleNative = "Под глубоким снегом и бледным низким солнцем безмолвно лежал brumal пейзаж.",
            pos = "adjective", semanticGroup = "weather_l5_seasons_archaic", fillInBlankExclusions = listOf(37907L, 37909L, 37911L, 37918L, 37919L),
            quizConflicts = listOf(37920L, 37907L, 37918L, 37919L),
            fillInBlankDistractors = listOf("estival", "vernal", "summery", "springlike", "balmy", "sultry", "torrid", "verdant", "tropical", "subtropical", "equatorial", "scorching", "sun-baked", "lush", "blossoming")),

        WordEntity(id = 37907, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hyemal",
            transliteration = "[ˈhaɪəməl]",
            translation = "зимний (книжн.)",
            definition = "Of the coldest months — a rare word used by poets and naturalists.",
            definitionNative = "О самых холодных месяцах года — редкое слово, любимое поэтами и натуралистами.",
            example = "In January the naturalist studied the hyemal sleep of bears under the snow.",
            exampleNative = "В январе натуралист изучал hyemal сон медведей под снегом.",
            pos = "adjective", semanticGroup = "weather_l5_seasons_archaic", fillInBlankExclusions = listOf(37906L, 37908L, 37909L, 37910L, 37911L, 37918L, 37919L),
            fillInBlankDistractors = listOf("estival", "vernal", "autumnal", "summery", "springlike", "midsummer", "balmy", "sultry", "lambent", "tropical", "subtropical", "equatorial", "sunlit", "marine", "seaside"),
            quizConflicts = listOf(37920L, 37906L, 37918L, 37919L)),

        WordEntity(id = 37908, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "estival",
            transliteration = "[ˈɛstɪvəl]",
            translation = "летний (поэтич./книжн.)",
            definition = "Of the warmest part of the year, with its hot bright months — a literary word.",
            definitionNative = "О самой тёплой части года, о жарких ясных месяцах — редкое слово.",
            example = "Long July days of swimming and ice cream were his favourite estival pleasures.",
            exampleNative = "Долгие июльские дни с купанием и мороженым были его любимыми estival радостями.",
            pos = "adjective", semanticGroup = "weather_l5_seasons_archaic", fillInBlankExclusions = listOf(37906L, 37907L, 37909L, 37910L, 37911L, 37913L, 37919L),
            fillInBlankDistractors = listOf("brumal", "hyemal", "vernal", "autumnal", "wintry", "springlike", "gelid", "hyperborean", "crepuscular", "nocturnal", "snowy", "frosty", "icy", "polar", "Arctic", "Antarctic", "midwinter")),

        WordEntity(id = 37909, setId = 379, languagePair = "en-ru", rarity = "EPIC",
            original = "vernal",
            transliteration = "[ˈvɜrnəl]",
            translation = "весенний (книжн.)",
            definition = "Of the season when buds open and birds return — a literary word.",
            definitionNative = "О времени года, когда раскрываются почки и возвращаются птицы, — возвышенное слово.",
            example = "Bluebells, fresh leaves and birdsong are the vernal delights of an April wood.",
            exampleNative = "Колокольчики, свежая листва и пение птиц — vernal радости апрельского леса.",
            pos = "adjective", semanticGroup = "weather_l5_seasons_archaic", fillInBlankExclusions = listOf(37906L, 37907L, 37911L, 37918L, 37919L),
            fillInBlankDistractors = listOf("brumal", "hyemal", "autumnal", "estival", "wintry", "gelid", "hyperborean", "snowbound", "frozen", "icy", "polar", "leafless", "barren", "lifeless", "petrified", "scorched", "submerged")),

        WordEntity(id = 37910, setId = 379, languagePair = "en-ru", rarity = "EPIC",
            original = "autumnal",
            transliteration = "[ɔˈtʌmnəl]",
            translation = "осенний (книжн./поэт.)",
            definition = "Of the season of falling leaves and shorter days — a literary word.",
            definitionNative = "О поре падающей листвы и коротких дней — возвышенное слово.",
            example = "Red and golden leaves, misty mornings and ripe apples give October its autumnal charm.",
            exampleNative = "Красные и золотые листья, туманы по утрам и спелые яблоки придают октябрю autumnal очарование.",
            pos = "adjective", semanticGroup = "weather_l5_seasons_archaic", fillInBlankExclusions = listOf(37908L),
            fillInBlankDistractors = listOf("vernal", "estival", "springlike", "summery", "midsummer", "blossoming", "snowbound", "tropical", "subtropical", "equatorial", "polar", "sun-baked", "treeless", "underwater", "wintry", "brumal", "hyemal")),

        // ── weather_l5_light_dusk (5) ─────────────────────────────────────

        WordEntity(id = 37911, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "crepuscular",
            transliteration = "[krɪˈpʌskjələr]",
            translation = "сумеречный (книжн.)",
            definition = "Of the dim light at dawn or just before night — and of animals active then.",
            definitionNative = "О тусклом свете на заре или перед ночью — и о зверях, активных в эти часы.",
            example = "Rabbits are crepuscular: they come out to feed at dawn and dusk, not at midday.",
            exampleNative = "Кролики — crepuscular животные: они выходят кормиться на рассвете и под вечер, а не в полдень.",
            pos = "adjective", semanticGroup = "weather_l5_light_dusk", fillInBlankExclusions = listOf(37908L, 37909L, 37910L, 37913L),
            fillInBlankDistractors = listOf("diurnal", "autumnal", "vernal", "brumal", "hyemal", "hyperborean", "lambent", "migratory", "marine", "aquatic", "amphibious", "carnivorous", "venomous", "cold-blooded", "extinct", "immortal"),
            quizConflicts = listOf(37912L, 37913L)),

        WordEntity(id = 37912, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gloaming",
            transliteration = "[ˈɡloʊmɪŋ]",
            translation = "сумерки (поэт.)",
            definition = "The soft hour after sunset when colours fade — a poetic word for early dusk.",
            definitionNative = "Тихий час после заката, когда краски тают, — старинное слово об этой поре.",
            example = "After sunset the children walked home in the gloaming, before full darkness fell.",
            exampleNative = "После заката дети шли домой в gloaming, ещё до наступления полной темноты.",
            pos = "noun", semanticGroup = "weather_l5_light_dusk", fillInBlankExclusions = listOf(37914L, 37915L),
            fillInBlankDistractors = listOf("sunrise", "daybreak", "dawn light", "early morning", "morning sun", "afternoon", "midday sun", "midday heat", "blazing sun", "sunshine", "sunbeams", "heatwave", "firmament", "empyrean", "gossamer", "maelstrom"),
            quizConflicts = listOf(37911L)),

        WordEntity(id = 37913, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "lambent",
            transliteration = "[ˈlæmbənt]",
            translation = "мерцающий, играющий (о пламени или свете)",
            definition = "Glowing with a soft flickering radiance — like firelight on a cold wall.",
            definitionNative = "Сияющий мягко и трепетно — как отблеск костра на холодной стене.",
            example = "Candles filled the chapel with a soft, lambent light that flickered on the walls.",
            exampleNative = "Свечи наполнили часовню мягким lambent светом, который дрожал на стенах.",
            pos = "adjective", semanticGroup = "weather_l5_light_dusk", fillInBlankExclusions = listOf(37906L, 37907L, 37909L, 37911L, 37918L, 37919L),
            fillInBlankDistractors = listOf("glaring", "blinding", "harsh", "piercing", "searing", "scorching", "fluorescent", "neon", "ultraviolet", "infrared", "pitch-black", "lightless", "invisible", "motionless", "opaque", "tempestuous", "thunderous"),
            quizConflicts = listOf(37911L)),

        WordEntity(id = 37914, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "empyrean",
            transliteration = "[ˌɛmpɪˈriːən]",
            translation = "эмпирей, горние небеса (поэт.)",
            definition = "The highest reaches of the sky — a literary word for the heavens above the clouds.",
            definitionNative = "Самая верхняя, светлая высь над облаками — обитель богов у старинных авторов.",
            example = "Old poets imagined the empyrean as the highest heaven, filled with light and pure fire.",
            exampleNative = "Старые поэты представляли empyrean высшим небом, полным света и чистого огня.",
            pos = "noun", semanticGroup = "weather_l5_light_dusk", fillInBlankExclusions = listOf(37912L, 37915L, 37922L, 37923L),
            quizConflicts = listOf(37915L),
            fillInBlankDistractors = listOf("underworld", "netherworld", "abyss", "gloaming", "maelstrom", "seabed", "ocean floor", "desert", "tundra", "permafrost", "swamp", "labyrinth", "cavern", "crypt", "graveyard", "dungeon")),

        WordEntity(id = 37915, setId = 379, languagePair = "en-ru", rarity = "EPIC",
            original = "firmament",
            transliteration = "[ˈfɜrməmənt]",
            translation = "небесный свод (поэт.)",
            definition = "The vault of the sky as it appears overhead — a grand literary word for it.",
            definitionNative = "Купол над головой, где днём светит солнце, а ночью звёзды, — торжественное слово.",
            example = "On the clear night, countless stars glittered across the dark firmament.",
            exampleNative = "Ясной ночью бесчисленные звёзды сверкали на тёмном firmament.",
            pos = "noun", semanticGroup = "weather_l5_light_dusk", fillInBlankExclusions = listOf(37912L, 37914L),
            fillInBlankDistractors = listOf("thunderhead", "maelstrom", "gossamer", "seabed", "underworld", "permafrost", "undergrowth", "tunnel", "cavern", "cellar", "basement", "coal mine", "mineshaft", "labyrinth", "dungeon", "crypt", "burrow"),
            quizConflicts = listOf(37914L)),

        // ── weather_l5_winter_archaic (5) ─────────────────────────────────

        WordEntity(id = 37916, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hoarfrost",
            transliteration = "[ˈhɔrˌfrɔst]",
            translation = "иней",
            definition = "A coating of tiny white needles that forms on cold surfaces during clear winter nights.",
            definitionNative = "Покров из крошечных белых иголочек на холодных поверхностях ясной зимней ночью.",
            example = "After a clear, freezing night, feathery white hoarfrost covered every blade of grass.",
            exampleNative = "После ясной морозной ночи пушистый белый hoarfrost покрыл каждую травинку.",
            pos = "noun", semanticGroup = "weather_l5_winter_archaic", fillInBlankExclusions = listOf(37917L, 37920L, 37922L),
            fillInBlankDistractors = listOf("drizzle", "rainwater", "lightning", "thunder", "smog", "sunshine", "moonlight", "pollen", "algae", "seaweed", "sand", "mud", "soot", "rust", "tar", "lava"),
            quizConflicts = listOf(37917L)),

        WordEntity(id = 37917, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "rime",
            transliteration = "[raɪm]",
            translation = "изморозь (густой белый налёт)",
            definition = "A thick white deposit left by freezing fog as it touches grass and twigs.",
            definitionNative = "Пушистая ледяная корка, которую холодный туман оставляет на ветках и проводах.",
            example = "Freezing fog left thick white rime on the branches, fences and telephone wires.",
            exampleNative = "Ледяной туман оставил густую белую rime на ветках, заборах и телефонных проводах.",
            pos = "noun", semanticGroup = "weather_l5_winter_archaic", fillInBlankExclusions = listOf(37916L, 37920L),
            fillInBlankDistractors = listOf("drizzle", "rainwater", "lightning", "thunder", "moonlight", "steam", "smoke", "soot", "moss", "lichen", "pollen", "mud", "sand", "rust", "paint", "tar", "lava"),
            quizConflicts = listOf(37916L)),

        WordEntity(id = 37918, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gelid",
            transliteration = "[ˈʤɛlɪd]",
            translation = "ледяной (книжн., пронизывающе холодный)",
            definition = "Bitterly cold — a literary word used to describe air, water, or a lifeless gaze.",
            definitionNative = "Такой студёный, что пробирает до костей, — о ветре, воде или безжизненном взгляде.",
            example = "Chunks of ice floated in the gelid water of the Arctic bay.",
            exampleNative = "Куски льда плавали в gelid воде арктического залива.",
            pos = "adjective", semanticGroup = "weather_l5_winter_archaic", fillInBlankExclusions = listOf(37906L, 37907L, 37919L, 37924L),
            quizConflicts = listOf(37906L, 37907L, 37919L),
            fillInBlankDistractors = listOf("lukewarm", "tepid", "balmy", "sultry", "torrid", "estival", "tropical", "sun-warmed", "heated", "steamy", "steaming", "simmering", "boiling", "scalding", "piping-hot")),

        WordEntity(id = 37919, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hyperborean",
            transliteration = "[ˌhaɪpərˈbɔriən]",
            translation = "крайне северный, гиперборейский",
            definition = "Of the lands far beyond the north wind — extremely cold and remote.",
            definitionNative = "О далёких землях у самого полюса — очень холодных и пустынных.",
            example = "The explorers crossed a hyperborean land of endless ice, far beyond the Arctic Circle.",
            exampleNative = "Исследователи пересекли hyperborean край бесконечных льдов далеко за Полярным кругом.",
            pos = "adjective", semanticGroup = "weather_l5_winter_archaic", fillInBlankExclusions = listOf(37906L, 37907L, 37911L, 37918L, 37924L),
            fillInBlankDistractors = listOf("tropical", "subtropical", "temperate", "Mediterranean", "Saharan", "balmy", "sultry", "torrid", "summery", "vernal", "sun-baked", "lush", "verdant", "leafy", "fertile", "populous"),
            quizConflicts = listOf(37906L, 37907L, 37918L)),

        WordEntity(id = 37920, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Fimbulwinter",
            transliteration = "[ˈfɪmbəlˌwɪntər]",
            translation = "фимбульвинтер (миф. великая зима)",
            definition = "The mythic three-year frost foretold in Norse legend before the end of the world.",
            definitionNative = "Лютый трёхлетний мороз из скандинавских сказаний — предвестник конца света.",
            example = "In Norse myth, the Fimbulwinter freezes the world for three years before Ragnarok.",
            exampleNative = "В скандинавских мифах Fimbulwinter на три года сковывает мир льдом перед Рагнарёком.",
            pos = "noun", semanticGroup = "weather_l5_winter_archaic", fillInBlankExclusions = listOf(37916L, 37917L),
            quizConflicts = listOf(37906L, 37907L),
            fillInBlankDistractors = listOf("Renaissance", "Enlightenment", "Reformation", "Space Age", "Jazz Age", "Silk Road", "Trojan Horse", "Sphinx", "Minotaur", "Gulf Stream", "Milky Way", "Holy Grail", "Tower of Babel", "Bronze Age", "Industrial Revolution", "Gold Rush")),

        // ── weather_l5_atmosphere_poetic (5) ──────────────────────────────

        WordEntity(id = 37921, setId = 379, languagePair = "en-ru", rarity = "EPIC",
            original = "susurrus",
            transliteration = "[suˈsʌrəs]",
            translation = "шелест, шёпот (ветра, листвы)",
            definition = "A soft murmuring sound — like leaves stirring or distant water on a still night.",
            definitionNative = "Тихий, едва слышный звук — так говорят кроны деревьев или далёкий ручей ночью.",
            example = "A soft susurrus of leaves could be heard whenever the breeze stirred the birches.",
            exampleNative = "Тихий susurrus листьев слышался всякий раз, когда ветерок шевелил берёзы.",
            pos = "noun", semanticGroup = "weather_l5_atmosphere_poetic", fillInBlankExclusions = listOf(37901L, 37904L, 37922L, 37923L, 37925L),
            fillInBlankDistractors = listOf("thunderclap", "boom", "crash", "bang", "clang", "splash", "jingle", "explosion", "scream", "shriek", "squeal", "growl", "snore", "hoot", "bark", "siren", "gunshot")),

        WordEntity(id = 37922, setId = 379, languagePair = "en-ru", rarity = "EPIC",
            original = "gossamer",
            transliteration = "[ˈɡɑsəmər]",
            translation = "паутинка / нечто тончайшее",
            definition = "Thin floating spider threads carried on autumn air, used for anything delicate and weightless.",
            definitionNative = "Лёгкие нити, что плывут в осеннем воздухе, — образ всего нежного и невесомого.",
            example = "On autumn mornings, threads of gossamer spun by tiny spiders drift across the meadow.",
            exampleNative = "Осенним утром нити gossamer, сотканные крошечными пауками, плывут над лугом.",
            pos = "noun", semanticGroup = "weather_l5_atmosphere_poetic", fillInBlankExclusions = listOf(37916L, 37917L, 37921L, 37923L, 37925L),
            fillInBlankDistractors = listOf("wool", "cotton", "linen", "mohair", "velvet", "nylon", "polyester", "hemp", "jute", "denim", "leather", "tinsel", "hoarfrost", "copper", "steel", "rubber", "plastic")),

        WordEntity(id = 37923, setId = 379, languagePair = "en-ru", rarity = "EPIC",
            original = "thunderhead",
            transliteration = "[ˈθʌndərˌhɛd]",
            translation = "грозовая туча (высокая, кучевая)",
            definition = "A tall rounded cloud rising like a tower before a violent summer storm.",
            definitionNative = "Тёмная громада, что поднимается башней в небе перед яростной летней бурей.",
            example = "A dark thunderhead towered over the fields, and soon lightning and heavy rain followed.",
            exampleNative = "Тёмная thunderhead высилась над полями, и вскоре засверкали молнии и хлынул ливень.",
            pos = "noun", semanticGroup = "weather_l5_atmosphere_poetic", fillInBlankExclusions = listOf(37902L, 37903L, 37904L, 37921L, 37922L, 37925L),
            quizConflicts = listOf(37924L),
            fillInBlankDistractors = listOf("rainbow", "contrail", "halo", "mirage", "breeze", "zephyr", "heatwave", "gloaming", "sunbeam", "moonbeam", "snowdrift", "snowflake", "hailstone", "puddle", "iceberg")),

        WordEntity(id = 37924, setId = 379, languagePair = "en-ru", rarity = "EPIC",
            original = "tempestuous",
            transliteration = "[tɛmˈpɛsʧuəs]",
            translation = "бурный, неистовый (о погоде или нраве)",
            definition = "Wildly stormy — full of howling wind, lashing rain and crashing waves.",
            definitionNative = "Дико ненастный — полный воющего ветра, хлещущего дождя и рушащихся волн.",
            example = "Huge waves and howling winds sank three ships on that tempestuous night.",
            exampleNative = "Огромные волны и воющий ветер потопили три корабля в ту tempestuous ночь.",
            pos = "adjective", semanticGroup = "weather_l5_atmosphere_poetic", fillInBlankExclusions = listOf(37906L, 37907L, 37910L, 37918L, 37919L),
            fillInBlankDistractors = listOf("calm", "windless", "tranquil", "serene", "balmy", "still", "mild", "cloudless", "placid", "halcyon", "gentle", "quiet", "peaceful", "sleepy", "restful", "uneventful"),
            quizConflicts = listOf(37923L, 37925L)),

        WordEntity(id = 37925, setId = 379, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "maelstrom",
            transliteration = "[ˈmeɪlstrəm]",
            translation = "мальстрём, гигантский водоворот",
            definition = "A huge, violent whirl of sea water that pulls ships in — or any wild chaos.",
            definitionNative = "Крутящаяся морская бездна, что затягивает корабли, — или просто дикий хаос.",
            example = "The ship was caught in a maelstrom and dragged round and round to the bottom.",
            exampleNative = "Корабль попал в maelstrom, и его, кружа, утянуло на дно.",
            pos = "noun", semanticGroup = "weather_l5_atmosphere_poetic", fillInBlankExclusions = listOf(37901L, 37904L, 37905L, 37921L, 37922L, 37923L),
            fillInBlankDistractors = listOf("fog bank", "sea breeze", "sea mist", "heat haze", "sandstorm", "heatwave", "drought", "thunderhead", "sandbank", "coral reef", "lagoon", "canal", "snowdrift", "glacier", "rainbow", "moonbeam"),
            quizConflicts = listOf(37924L)),
    )
}
