package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Погода и климат (L3, RARE+EPIC).
 *
 * Set 377: «Погода и климат» — углублённый.
 *          Метеорология базовая, фронты и циклоны, климатические зоны,
 *          погодные процессы и описания ненастий уровня B2.
 *
 * Тема «Погода и климат» — продолжение L1 (set 375). L2 (set 376) и старые
 * sets 226/227 покрывают соседние темы; все 25 слов этого сета не
 * пересекаются с уже существующими английскими словами в базе (проверено
 * grep'ом по `original = "..."`). В частности обойдены: atmosphere, barometer,
 * condensation, evaporation, precipitation, cyclone, tornado, monsoon, arid,
 * tropical?, drizzle (verb), gust — все эти слова уже есть в наборах 21/55/
 * 226/227.
 *
 * Распределение редкости: 18 RARE + 7 EPIC — два смежных уровня (B2 + C1).
 *
 * SemanticGroups (5 × 5):
 *   weather_l3_meteorology — meteorologist, synoptic, altimeter, airmass, advisory
 *   weather_l3_systems     — front, jet stream, wind shear, downburst, squall line
 *   weather_l3_climate     — mediterranean, arctic, polar, equatorial, subtropical
 *   weather_l3_processes   — pour, dissipate, subside, loom, engulf
 *   weather_l3_severity    — torrential, clement, bracing, oppressive, inclement
 *
 * Word IDs: setId × 100 + position (37701..37725).
 *
 * fillInBlankExclusions / isFillInBlankSafe — не выставлены здесь (defaults в
 * WordEntity). FILL_IN_BLANK pipeline инжектит их централизованно после wave;
 * если поставить их заранее, pipeline пропустит запись (известный баг).
 */
object WordDataEnglishWeatherL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 377,
            languagePair = "en-ru",
            orderIndex = 377,
            name = "Погода и климат",
            description = "Метеорология, циклоны и климатические зоны",
            topic = "Погода и климат",
            level = 3,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 377 — Погода и климат: углублённый (L3, RARE+EPIC)           ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── weather_l3_meteorology (5) ────────────────────────────────────

        WordEntity(id = 37701, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "meteorologist", transliteration = "[ˌmitiərˈɑləʤɪst]", translation = "метеоролог",
            definition = "A scientist who studies the air and predicts what the sky will do.",
            definitionNative = "Учёный, который изучает воздух и предсказывает, что произойдёт на небе.",
            example = "The meteorologist studied storm clouds and wind data to predict the weather.",
            exampleNative = "Чтобы предсказать погоду, meteorologist изучил грозовые тучи и данные о ветре.",
            pos = "noun", semanticGroup = "weather_l3_meteorology", fillInBlankExclusions = listOf(37703L, 37704L, 37705L),
            fillInBlankDistractors = listOf("geologist", "astronomer", "biologist", "chemist", "botanist", "zoologist", "archaeologist", "dentist", "historian", "surgeon", "lawyer", "architect", "economist", "linguist", "psychologist", "pharmacist", "accountant")),

        WordEntity(id = 37702, setId = 377, languagePair = "en-ru", rarity = "EPIC",
            original = "synoptic", transliteration = "[sɪˈnɑptɪk]", translation = "синоптический",
            definition = "Showing the weather over a very wide area at one and the same moment.",
            definitionNative = "Показывающий погоду сразу над огромной территорией в один и тот же момент.",
            example = "The synoptic chart shows the weather over all of Europe at a single moment.",
            exampleNative = "На synoptic карте показана погода над всей Европой в один и тот же момент.",
            pos = "adjective", semanticGroup = "weather_l3_meteorology",
            fillInBlankDistractors = listOf("astronomical", "geological", "nautical", "seismic", "tidal", "solar", "lunar", "musical", "genetic", "medical", "economic", "botanical", "financial", "phonetic", "anatomical", "dental")),

        WordEntity(id = 37703, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "altimeter", transliteration = "[ˌæltɪˈmitər]", translation = "высотомер",
            definition = "A device that tells a pilot or hiker how far above sea level they are.",
            definitionNative = "Прибор, показывающий пилоту или туристу, насколько он поднялся над уровнем моря.",
            example = "The altimeter showed that the plane was three thousand metres above the sea.",
            exampleNative = "Судя по altimeter, самолёт летел на высоте трёх тысяч метров над уровнем моря.",
            pos = "noun", semanticGroup = "weather_l3_meteorology", fillInBlankExclusions = listOf(37701L, 37704L, 37705L),
            fillInBlankDistractors = listOf("thermometer", "compass", "speedometer", "hygrometer", "anemometer", "seismograph", "odometer", "clock", "stopwatch", "microscope", "calendar", "voltmeter", "ruler", "telescope", "metronome", "calculator")),

        WordEntity(id = 37704, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "air mass", transliteration = "[ˈɛrˌmæs]", translation = "воздушная масса",
            definition = "A huge part of the atmosphere with nearly the same temperature and humidity all through.",
            definitionNative = "Огромная часть атмосферы с почти одинаковой температурой и влажностью по всей толще.",
            example = "A cold air mass from the Arctic brought frost to the whole country.",
            exampleNative = "Холодная air mass из Арктики принесла морозы во все уголки страны.",
            pos = "noun", semanticGroup = "weather_l3_meteorology", fillInBlankExclusions = listOf(37701L, 37703L, 37705L, 37706L),
            fillInBlankDistractors = listOf("raindrop", "hailstone", "heatwave", "drought", "monsoon", "rainbow", "forecast", "sunbeam", "thermometer", "altimeter", "puddle", "tide", "sunset", "river", "satellite", "waterfall"),
            quizConflicts = listOf(37706L, 37707L)),

        WordEntity(id = 37705, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "advisory", transliteration = "[ədˈvaɪzəri]", translation = "предупреждение о непогоде",
            definition = "An official warning about rough weather coming to an area.",
            definitionNative = "Официальное сообщение о том, что на местность надвигается опасная стихия.",
            example = "The weather service issued a storm advisory and told boats to stay in port.",
            exampleNative = "Метеослужба выпустила advisory о шторме и велела судам оставаться в порту.",
            pos = "noun", semanticGroup = "weather_l3_meteorology", fillInBlankExclusions = listOf(37701L, 37703L, 37704L),
            fillInBlankDistractors = listOf("certificate", "licence", "permit", "ticket", "invoice", "voucher", "receipt", "passport", "visa", "stamp", "coin", "medal", "prescription", "banknote", "diploma", "refund", "cheque")),

        // ── weather_l3_systems (5) ────────────────────────────────────────

        WordEntity(id = 37706, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "front", transliteration = "[frənt]", translation = "атмосферный фронт",
            definition = "The line where warm air meets cold air and the sky often changes.",
            definitionNative = "Граница, где тёплый воздух встречается с холодным и небо часто меняется.",
            example = "The weather map shows a cold front moving in from the west with heavy rain.",
            exampleNative = "На карте погоды видно, что с запада идёт холодный front с сильным дождём.",
            pos = "noun", semanticGroup = "weather_l3_systems", fillInBlankExclusions = listOf(37704L, 37707L, 37708L, 37709L, 37710L),
            fillInBlankDistractors = listOf("rainbow", "forecast", "temperature", "drought", "icicle", "degree", "puddle", "thermometer", "altimeter", "horizon", "sunset", "satellite", "sunbeam", "barometer", "glacier", "lake", "island"),
            quizConflicts = listOf(37704L, 37710L)),

        WordEntity(id = 37707, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "jet stream", transliteration = "[ʤɛt strim]", translation = "струйное течение",
            definition = "A narrow river of fast wind very high up that planes often ride.",
            definitionNative = "Узкая река быстрого ветра высоко в небе, по которой часто летят самолёты.",
            example = "High above the Atlantic, the plane rode the jet stream and landed early.",
            exampleNative = "Высоко над Атлантикой самолёт поймал jet stream и приземлился раньше времени.",
            pos = "noun", semanticGroup = "weather_l3_systems", fillInBlankExclusions = listOf(37706L, 37708L, 37709L, 37710L),
            quizConflicts = listOf(37704L, 37708L, 37709L, 37710L),
            fillInBlankDistractors = listOf("heatwave", "flash flood", "ground frost", "sea fog", "high tide", "rip current", "coral reef", "sand dune", "ice sheet", "full moon", "traffic jam", "storm drain", "weather map", "rain gauge", "weather balloon", "mountain range")),

        WordEntity(id = 37708, setId = 377, languagePair = "en-ru", rarity = "EPIC",
            original = "wind shear", transliteration = "[wɪnd ʃɪr]", translation = "сдвиг ветра",
            definition = "A sudden change in the speed or direction of moving air over a short distance.",
            definitionNative = "Резкое изменение скорости или направления потока воздуха на коротком отрезке.",
            example = "Sudden wind shear just above the runway threw the landing plane off balance.",
            exampleNative = "Внезапный wind shear прямо над полосой вывел заходящий на посадку самолёт из равновесия.",
            pos = "noun", semanticGroup = "weather_l3_systems", fillInBlankExclusions = listOf(37706L, 37707L, 37709L, 37710L),
            fillInBlankDistractors = listOf("drizzle", "humidity", "fog", "warmth", "frost", "haze", "mist", "sunshine", "moonlight", "silence", "laughter", "applause", "daylight", "music", "dampness", "dew", "starlight"),
            quizConflicts = listOf(37707L, 37709L)),

        WordEntity(id = 37709, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "downburst", transliteration = "[ˈdaʊnˌbərst]", translation = "нисходящий порыв (шквал)",
            definition = "A strong rush of air falling out of a storm cloud and hitting the ground.",
            definitionNative = "Сильный поток воздуха, рушащийся из грозовой тучи и бьющий о землю.",
            example = "Air rushed straight down from the storm cloud, and the downburst flattened the trees.",
            exampleNative = "Воздух ринулся из грозовой тучи прямо вниз, и downburst повалил деревья.",
            pos = "noun", semanticGroup = "weather_l3_systems", fillInBlankExclusions = listOf(37706L, 37707L, 37708L, 37710L),
            fillInBlankDistractors = listOf("drizzle", "heatwave", "drought", "frost", "fog", "mist", "breeze", "haze", "rainbow", "sunbeam", "forecast", "sunset", "raindrop", "dew", "thaw", "advisory", "snowflake", "altimeter"),
            quizConflicts = listOf(37707L, 37708L, 37710L)),

        WordEntity(id = 37710, setId = 377, languagePair = "en-ru", rarity = "EPIC",
            original = "squall line", transliteration = "[skwɔl laɪn]", translation = "линия шквалов",
            definition = "A long row of fierce thunderstorms that moves together across an area.",
            definitionNative = "Длинная цепочка яростных гроз, которая движется вместе над территорией.",
            example = "A long squall line of violent thunderstorms swept across the country from west to east.",
            exampleNative = "Длинная squall line из яростных гроз пронеслась через страну с запада на восток.",
            pos = "noun", semanticGroup = "weather_l3_systems", fillInBlankExclusions = listOf(37706L, 37707L, 37708L, 37709L),
            quizConflicts = listOf(37706L, 37707L, 37709L),
            fillInBlankDistractors = listOf("jet stream", "rainbow", "high tide", "coral reef", "power line", "ski slope", "railway line", "sand dune", "full moon", "ice sheet", "flight path", "finish line", "clothes line", "phone line", "heat haze", "shopping queue")),

        // ── weather_l3_climate (5) ────────────────────────────────────────

        WordEntity(id = 37711, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "Mediterranean", transliteration = "[ˌmɛdətəˈreɪniən]", translation = "средиземноморский",
            definition = "Typical of southern Europe — with hot dry summers, mild wet winters and olive trees.",
            definitionNative = "Типичный для юга Европы — с жарким сухим летом, мягкой дождливой зимой и оливами.",
            example = "Greece has a Mediterranean climate, with hot dry summers and mild wet winters.",
            exampleNative = "В Греции Mediterranean климат: жаркое сухое лето и мягкая дождливая зима.",
            pos = "adjective", semanticGroup = "weather_l3_climate", fillInBlankExclusions = listOf(37712L, 37713L, 37714L, 37715L),
            quizConflicts = listOf(37714L, 37715L, 37722L),
            fillInBlankDistractors = listOf("Siberian", "Nordic", "Canadian", "Scottish", "Norwegian", "Swedish", "Himalayan", "Finnish", "Russian", "British", "Baltic", "Welsh", "Danish", "Polish", "Saharan", "Mongolian", "Tibetan", "Scandinavian")),

        WordEntity(id = 37712, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "arctic", transliteration = "[ˈɑrktɪk]", translation = "арктический",
            definition = "Of the very cold zone near the top of the world, full of ice.",
            definitionNative = "Относящийся к самому северному краю планеты, где круглый год лежат льды.",
            example = "Seals and walruses rest on the arctic ice in freezing seas.",
            exampleNative = "В студёных морях тюлени и моржи отдыхают на arctic льду.",
            pos = "adjective", semanticGroup = "weather_l3_climate", fillInBlankExclusions = listOf(37711L, 37713L, 37714L, 37715L),
            quizConflicts = listOf(37713L),
            fillInBlankDistractors = listOf("tropical", "equatorial", "subtropical", "temperate", "desert", "balmy", "jungle", "sandy", "sweltering", "scorching", "torrid", "summery", "sultry", "muggy", "humid", "steamy")),

        WordEntity(id = 37713, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "polar", transliteration = "[ˈpoʊlər]", translation = "полярный",
            definition = "Of the icy zones at the very top and bottom of the Earth.",
            definitionNative = "Относящийся к ледяным зонам в самом верху и в самом низу планеты.",
            example = "The polar bear has thick white fur and hunts seals on the sea ice.",
            exampleNative = "У polar медведя густой белый мех, и он охотится на тюленей на морском льду.",
            pos = "adjective", semanticGroup = "weather_l3_climate", fillInBlankExclusions = listOf(37711L, 37712L, 37714L, 37715L),
            quizConflicts = listOf(37712L),
            fillInBlankDistractors = listOf("tropical", "equatorial", "subtropical", "desert", "brown", "black", "grizzly", "jungle", "forest", "mountain", "toy", "teddy", "savannah", "dancing", "tame", "circus")),

        WordEntity(id = 37714, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "equatorial", transliteration = "[ˌɛkwəˈtɔriəl]", translation = "экваториальный",
            definition = "Of the hot wet belt around the middle line that splits the Earth.",
            definitionNative = "Относящийся к жаркому влажному поясу вдоль срединной линии планеты.",
            example = "Hot, wet equatorial forests grow along the middle line of the Earth.",
            exampleNative = "Жаркие и влажные equatorial леса растут вдоль срединной линии Земли.",
            pos = "adjective", semanticGroup = "weather_l3_climate", fillInBlankExclusions = listOf(37711L, 37712L, 37713L, 37715L),
            quizConflicts = listOf(37715L, 37724L, 37711L),
            fillInBlankDistractors = listOf("polar", "arctic", "temperate", "alpine", "boreal", "glacial", "snowy", "frozen", "northern", "wintry", "icy", "dry", "frosty", "arid", "chilly")),

        WordEntity(id = 37715, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "subtropical", transliteration = "[ˌsəbˈtrɑpɪkəl]", translation = "субтропический",
            definition = "Of the warm zone just outside the hottest belt — like Florida or southern Japan.",
            definitionNative = "О тёплом поясе сразу за самым жарким — как Флорида или юг Японии.",
            example = "Palm trees grow outdoors in Sochi thanks to its warm subtropical climate.",
            exampleNative = "Благодаря тёплому subtropical климату пальмы в Сочи растут под открытым небом.",
            pos = "adjective", semanticGroup = "weather_l3_climate", fillInBlankExclusions = listOf(37711L, 37713L),
            fillInBlankDistractors = listOf("polar", "arctic", "subpolar", "glacial", "boreal", "wintry", "northern", "freezing", "snowy", "harsh", "frosty", "icy", "frozen", "chilly", "cold", "bitter"),
            quizConflicts = listOf(37714L, 37711L)),

        // ── weather_l3_processes (5) ──────────────────────────────────────

        WordEntity(id = 37716, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "pour", transliteration = "[pɔr]", translation = "лить как из ведра",
            definition = "To rain so hard that the streets quickly fill with water.",
            definitionNative = "О дожде: идти так сильно, что улицы быстро наполняются водой.",
            example = "It started to pour, and within a minute we were soaked to the skin.",
            exampleNative = "Начало pour, и через минуту мы промокли до нитки.",
            pos = "verb", semanticGroup = "weather_l3_processes", fillInBlankExclusions = listOf(37717L, 37718L, 37719L, 37720L),
            quizConflicts = listOf(37721L),
            fillInBlankDistractors = listOf("freeze", "thaw", "shine", "blow", "dissipate", "subside", "loom", "fade", "dry", "glow", "burn", "sparkle", "shrink", "whistle", "evaporate")),

        WordEntity(id = 37717, setId = 377, languagePair = "en-ru", rarity = "EPIC",
            original = "dissipate", transliteration = "[ˈdɪsəˌpeɪt]", translation = "рассеиваться",
            definition = "Slowly fade and break apart — like fog when the sun warms the ground.",
            definitionNative = "Медленно угасать и распадаться — как туман, когда солнце прогревает землю.",
            example = "As the sun warmed the valley, the fog began to dissipate and the hills reappeared.",
            exampleNative = "Когда солнце прогрело долину, туман начал dissipate и холмы показались снова.",
            pos = "verb", semanticGroup = "weather_l3_processes", fillInBlankExclusions = listOf(37716L, 37718L, 37719L, 37720L),
            fillInBlankDistractors = listOf("thicken", "loom", "spread", "gather", "pour", "freeze", "intensify", "grow", "deepen", "boil", "bloom", "multiply", "harden", "roar", "strengthen", "accumulate", "howl"),
            quizConflicts = listOf(37718L)),

        WordEntity(id = 37718, setId = 377, languagePair = "en-ru", rarity = "EPIC",
            original = "subside", transliteration = "[səbˈsaɪd]", translation = "стихать",
            definition = "Become quieter and weaker after being strong — about wind, rain or noise.",
            definitionNative = "Слабеть и успокаиваться после разгула — о ветре, дожде или шуме.",
            example = "By morning the storm began to subside, and at last we could go outside.",
            exampleNative = "К утру буря начала subside, и мы наконец смогли выйти на улицу.",
            pos = "verb", semanticGroup = "weather_l3_processes", fillInBlankExclusions = listOf(37716L, 37717L, 37719L, 37720L),
            fillInBlankDistractors = listOf("intensify", "strengthen", "worsen", "rage", "howl", "loom", "gather", "grow", "roar", "thicken", "approach", "pour", "escalate", "accelerate", "freeze", "spread", "deepen"),
            quizConflicts = listOf(37717L)),

        WordEntity(id = 37719, setId = 377, languagePair = "en-ru", rarity = "EPIC",
            original = "loom", transliteration = "[lum]", translation = "угрожающе нависать",
            definition = "Appear large and dark in a worrying way — like a black cloud nearby.",
            definitionNative = "Тревожно проступать большим и тёмным — как чёрная туча неподалёку.",
            example = "As we sailed closer, the dark cliffs began to loom above our small boat.",
            exampleNative = "Когда мы подплыли ближе, тёмные скалы начали loom над нашей маленькой лодкой.",
            pos = "verb", semanticGroup = "weather_l3_processes", fillInBlankExclusions = listOf(37716L, 37717L, 37718L, 37720L),
            fillInBlankDistractors = listOf("dissipate", "subside", "evaporate", "pour", "melt", "thaw", "drizzle", "sink", "whisper", "shrink", "bloom", "vanish", "fade", "sing", "boil", "swim", "shiver"),
            quizConflicts = listOf(37720L)),

        WordEntity(id = 37720, setId = 377, languagePair = "en-ru", rarity = "EPIC",
            original = "engulf", transliteration = "[ɛnˈgəlf]", translation = "поглощать",
            definition = "Cover something completely and suddenly — like fog swallowing a town.",
            definitionNative = "Полностью и внезапно скрывать под собой — как туман, накрывший город.",
            example = "The flames spread fast and began to engulf the whole building.",
            exampleNative = "Пламя быстро распространялось и начало engulf всё здание.",
            pos = "verb", semanticGroup = "weather_l3_processes", fillInBlankExclusions = listOf(37716L, 37717L, 37718L, 37719L),
            fillInBlankDistractors = listOf("flood", "freeze", "soak", "drench", "chill", "cool", "moisten", "decorate", "polish", "repair", "rent", "measure", "rebuild", "admire", "clean", "protect", "visit"),
            quizConflicts = listOf(37719L)),

        // ── weather_l3_severity (5) ───────────────────────────────────────

        WordEntity(id = 37721, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "torrential", transliteration = "[tɔˈrɛnʃəl]", translation = "проливной",
            definition = "Falling in huge amounts very quickly — said of rain that floods streets.",
            definitionNative = "Обрушивающийся с неба в огромном количестве — о дожде, что превращает улицы в реки.",
            example = "Hours of torrential rain flooded the streets and the underground.",
            exampleNative = "Несколько часов torrential дождя затопили улицы и метро.",
            pos = "adjective", semanticGroup = "weather_l3_severity", fillInBlankExclusions = listOf(37722L, 37723L, 37724L, 37725L),
            fillInBlankDistractors = listOf("light", "gentle", "fine", "faint", "misty", "clement", "balmy", "mild", "soft", "slight", "weak", "sparse", "thin", "delicate", "brief", "occasional", "sunny", "dry"),
            quizConflicts = listOf(37716L, 37725L)),

        WordEntity(id = 37722, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "clement", transliteration = "[ˈklɛmənt]", translation = "погожий, благоприятный",
            definition = "Pleasantly mild outside — without harsh wind, rain or cold.",
            definitionNative = "Приятно мягкий за окном — без резкого ветра, дождя или мороза.",
            example = "Thanks to the calm, clement weather, the whole wedding was held outdoors.",
            exampleNative = "Благодаря тихой, clement погоде вся свадьба прошла под открытым небом.",
            pos = "adjective", semanticGroup = "weather_l3_severity", fillInBlankExclusions = listOf(37721L, 37723L, 37724L, 37725L),
            fillInBlankDistractors = listOf("inclement", "stormy", "harsh", "freezing", "wet", "torrential", "oppressive", "icy", "wintry", "dismal", "awful", "terrible", "foul", "severe", "bitter", "brutal", "gloomy", "dreadful"),
            quizConflicts = listOf(37723L, 37711L)),

        WordEntity(id = 37723, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "bracing", transliteration = "[ˈbreɪsɪŋ]", translation = "бодрящий и свежий",
            definition = "Cool and fresh in a way that wakes you up — like sea air in spring.",
            definitionNative = "Прохладный, но приятный — сразу прогоняет сон, как морской ветер весной.",
            example = "After hours in a stuffy office, the bracing sea air woke me up at once.",
            exampleNative = "После долгих часов в душном офисе bracing морской воздух сразу меня взбодрил.",
            pos = "adjective", semanticGroup = "weather_l3_severity", fillInBlankExclusions = listOf(37721L, 37722L),
            quizConflicts = listOf(37722L),
            fillInBlankDistractors = listOf("sultry", "oppressive", "stifling", "muggy", "sweltering", "torrid", "stale", "dusty", "smoky", "stagnant", "suffocating", "polluted", "drowsy", "steamy", "leaden")),

        WordEntity(id = 37724, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "oppressive", transliteration = "[əˈprɛsɪv]", translation = "удушливый, гнетущий",
            definition = "So hot and heavy in the air that breathing feels difficult.",
            definitionNative = "О таком зное, что лёгким не хватает воздуха.",
            example = "The oppressive heat made it hard to breathe, so we stayed in the shade.",
            exampleNative = "Из-за oppressive жары было трудно дышать, поэтому мы оставались в тени.",
            pos = "adjective", semanticGroup = "weather_l3_severity", fillInBlankExclusions = listOf(37714L, 37715L, 37721L, 37722L, 37723L, 37725L),
            fillInBlankDistractors = listOf("mild", "gentle", "moderate", "freezing", "icy", "polar", "frosty", "clement", "bracing", "pleasant", "slight", "faint", "cosy", "soft", "comfortable", "weak", "soothing", "welcome"),
            quizConflicts = listOf(37714L)),

        WordEntity(id = 37725, setId = 377, languagePair = "en-ru", rarity = "RARE",
            original = "inclement", transliteration = "[ɪnˈklɛmənt]", translation = "ненастный",
            definition = "Rough and unpleasant outside — with cold wind, rain or snow at once.",
            definitionNative = "Суровый и неприятный за окном — с холодным ветром, дождём или снегом разом.",
            example = "With strong wind and heavy rain, the match was cancelled due to inclement weather.",
            exampleNative = "При сильном ветре и ливне матч отменили из-за inclement погоды.",
            pos = "adjective", semanticGroup = "weather_l3_severity", fillInBlankExclusions = listOf(37712L, 37721L, 37722L, 37723L, 37724L),
            fillInBlankDistractors = listOf("clement", "sunny", "mild", "balmy", "calm", "warm", "cloudless", "pleasant", "perfect", "lovely", "fine", "gentle", "glorious", "ideal", "beautiful", "delightful", "superb"),
            quizConflicts = listOf(37721L)),
    )
}
