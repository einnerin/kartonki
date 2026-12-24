package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Погода и климат, set 378 (level 4, EPIC).
 * Содержание: зной, ливни, мокрый снег и слои атмосферы.
 *
 * Тема целиком: 21 (L1) · 375 (L2) · 376, 377 (L3) · 378 (L4) · 379, 226 (L5).
 * Наборы 21 и 226 перенесены из «Природа и экология»; слова распределены по темам
 * после калибровки редкости 2026-12-24 (редкость = сложность самого слова).
 */
object WordDataEnglishWeatherL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 378,
            languagePair = "en-ru",
            orderIndex = 378,
            name = "Погода и климат",
            description = "Зной, ливни, мокрый снег и слои атмосферы",
            topic = "Погода и климат",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 378 — Погода и климат (L4, EPIC)                             ║
        // ╚══════════════════════════════════════════════════════════════════╝

        WordEntity(id = 37801, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "stratosphere", transliteration = "[ˈstrætəˌsfɪr]", translation = "стратосфера",
            definition = "The second layer of air above the ground — calm, dry and home to the ozone shield.",
            definitionNative = "Второй от земли слой воздуха — спокойный и сухой, в нём держится озоновый щит.",
            example = "The ozone layer, which shields us from ultraviolet light, lies mostly in the stratosphere.",
            exampleNative = "Озоновый слой, который защищает нас от ультрафиолета, находится в основном в stratosphere.",
            pos = "noun", semanticGroup = "weather_l4_atmosphere_layers", fillInBlankExclusions = listOf(37802L, 37803L, 37804L),
            fillInBlankDistractors = listOf("troposphere", "mesosphere", "thermosphere", "exosphere", "ionosphere", "magnetosphere", "tropopause", "mesopause", "lithosphere", "hydrosphere", "asthenosphere", "cryosphere", "mantle", "crust", "seabed", "permafrost", "soil"),
            quizConflicts = listOf(37802L, 37803L, 37804L)),

        WordEntity(id = 37802, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "mesosphere", transliteration = "[ˈmɛzəˌsfɪr]", translation = "мезосфера",
            definition = "A cold layer of air high above the ozone, where most meteors burn up as bright streaks.",
            definitionNative = "Холодный слой воздуха высоко над озоновым щитом, где сгорает большинство метеоров.",
            example = "Most meteors burn up in the mesosphere, the layer just above the stratosphere.",
            exampleNative = "Большинство метеоров сгорает в mesosphere — слое прямо над стратосферой.",
            pos = "noun", semanticGroup = "weather_l4_atmosphere_layers", fillInBlankExclusions = listOf(37801L, 37803L, 37804L),
            fillInBlankDistractors = listOf("troposphere", "thermosphere", "exosphere", "magnetosphere", "tropopause", "ozone layer", "jet stream", "biosphere", "lithosphere", "hydrosphere", "asthenosphere", "cryosphere", "mantle", "crust", "seabed", "thermocline"),
            quizConflicts = listOf(37801L, 37803L, 37804L)),

        WordEntity(id = 37803, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "thermosphere", transliteration = "[ˈθɜːrməˌsfɪr]", translation = "термосфера",
            definition = "A very hot upper layer where the sun heats thin gas to over a thousand degrees.",
            definitionNative = "Очень горячий верхний слой, где солнце нагревает разреженный газ более чем до тысячи градусов.",
            example = "The International Space Station orbits far above the stratosphere, in the hot, thin thermosphere.",
            exampleNative = "Международная космическая станция летает намного выше стратосферы, в горячей разреженной thermosphere.",
            pos = "noun", semanticGroup = "weather_l4_atmosphere_layers", fillInBlankExclusions = listOf(37801L, 37802L, 37804L),
            fillInBlankDistractors = listOf("troposphere", "mesosphere", "tropopause", "mesopause", "ozone layer", "jet stream", "biosphere", "lithosphere", "hydrosphere", "asthenosphere", "cryosphere", "mantle", "crust", "seabed", "thermocline", "permafrost"),
            quizConflicts = listOf(37801L, 37802L, 37804L)),

        WordEntity(id = 37804, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "ionosphere", transliteration = "[aɪˈɑnəˌsfɪr]", translation = "ионосфера",
            definition = "An electrified high zone of air that reflects radio signals back to Earth.",
            definitionNative = "Наэлектризованная высокая область воздуха, что отражает радиосигналы обратно к Земле.",
            example = "Shortwave radio signals travel around the globe by bouncing off the ionosphere.",
            exampleNative = "Коротковолновые радиосигналы огибают земной шар, отражаясь от ionosphere.",
            pos = "noun", semanticGroup = "weather_l4_atmosphere_layers", fillInBlankExclusions = listOf(37801L, 37802L, 37803L),
            fillInBlankDistractors = listOf("troposphere", "stratosphere", "mesosphere", "exosphere", "tropopause", "ozone layer", "jet stream", "trade winds", "lithosphere", "biosphere", "asthenosphere", "cryosphere", "equator", "mantle", "permafrost", "seabed", "horizon"),
            quizConflicts = listOf(37801L, 37802L, 37803L)),

        WordEntity(
            id = 37805, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            pos = "noun", semanticGroup = "weather_l4_severe_systems",
            original = "waterspout", transliteration = "[ˈwɔtərˌspaʊt]", translation = "водяной смерч",
            definition = "A spinning column of air and spray that forms over the sea or a lake.",
            example = "The sailors saw a waterspout spinning between the sea and the clouds.",
            exampleNative = "Моряки увидели waterspout, который кружился между морем и облаками.", definitionNative = "Вращающийся столб воздуха и брызг, который возникает над морем или озером.", fillInBlankExclusions = listOf(37822L),
            fillInBlankDistractors = listOf("rainbow", "downpour", "drizzle", "wave", "tide", "puddle", "waterfall", "landslide", "glacier", "lighthouse", "volcano", "sunset", "shipwreck", "harbor", "sunrise", "coral reef", "beach", "lagoon"),
            quizConflicts = listOf(37811L, 37815L, 37822L)),

        WordEntity(id = 37806, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "crisp", transliteration = "[krɪsp]", translation = "свежий, бодрящий (о воздухе)",
            definition = "About air: cool, fresh and pleasant — like a bright autumn morning.",
            definitionNative = "Прохладный, чистый и приятный — как ясным осенним утром.",
            example = "The autumn air was cool and crisp, and we walked quickly.",
            exampleNative = "Осенний воздух был прохладным и crisp, и мы шли быстро.",
            pos = "adjective", semanticGroup = "weather_l4_temp_feel",
            isFillInBlankSafe = true,
            fillInBlankDistractors = listOf("muggy", "scorching", "boiling", "hot", "sticky", "stuffy", "tropical", "sweaty", "sunny", "cloudy", "crowded", "loud", "narrow", "steep", "round", "sleepy", "tired"),
            quizConflicts = listOf(37807L, 37809L)),

        WordEntity(id = 37807, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "balmy", transliteration = "[ˈbɑːmi]", translation = "мягкий и тёплый (о погоде)",
            definition = "Pleasantly warm and gentle — like a soft summer evening by the sea.",
            definitionNative = "Приятный и ласковый — как летний вечер у моря.",
            example = "The warm, balmy evening was perfect for dinner on the terrace.",
            exampleNative = "Тёплый, balmy вечер идеально подходил для ужина на террасе.",
            pos = "adjective", semanticGroup = "weather_l4_temp_feel", fillInBlankExclusions = listOf(37823L, 37808L, 37809L, 37810L),
            fillInBlankDistractors = listOf("chilly", "freezing", "frosty", "nippy", "wintry", "icy", "snowy", "stormy", "foggy", "bitter", "gloomy", "dismal", "blustery", "harsh", "gusty", "wet", "polar", "drizzly"),
            quizConflicts = listOf(37806L, 37808L, 37810L)),

        WordEntity(id = 37808, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "sweltering", transliteration = "[ˈswɛltərɪŋ]", translation = "знойный, изнуряюще жаркий",
            definition = "Uncomfortably hot — when you sweat the moment you step outside.",
            definitionNative = "О погоде, в которую потеешь, едва выйдя на улицу, и мечтаешь о тени.",
            example = "It was forty degrees in the shade, a sweltering day even for July.",
            exampleNative = "В тени было сорок градусов — sweltering день даже для июля.",
            pos = "adjective", semanticGroup = "weather_l4_temp_feel", fillInBlankExclusions = listOf(37807L, 37809L, 37810L),
            fillInBlankDistractors = listOf("chilly", "freezing", "frosty", "nippy", "wintry", "snowy", "cool", "mild", "brisk", "misty", "drizzly", "rainy", "crisp", "polar", "bitter", "foggy", "temperate"),
            quizConflicts = listOf(37807L, 37810L)),

        WordEntity(id = 37809, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "nippy", transliteration = "[ˈnɪpi]", translation = "холодноватый, зябкий",
            definition = "Cold enough to bite the cheeks — but not freezing yet.",
            definitionNative = "О погоде, когда щиплет щёки и пора надевать куртку, хотя льда ещё нет.",
            example = "It's a bit nippy out there, so wear your scarf and gloves.",
            exampleNative = "На улице немного nippy, так что надень шарф и перчатки.",
            pos = "adjective", semanticGroup = "weather_l4_temp_feel", fillInBlankExclusions = listOf(37807L, 37808L, 37810L),
            fillInBlankDistractors = listOf("warm", "hot", "balmy", "sweltering", "sunny", "humid", "mild", "muggy", "sultry", "stuffy", "tropical", "stifling", "steamy", "boiling", "bright", "noisy"),
            quizConflicts = listOf(37806L)),

        WordEntity(id = 37810, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "sultry", transliteration = "[ˈsʌltri]", translation = "знойный и душный",
            definition = "Hot, still and damp — when the air feels heavy on your skin.",
            definitionNative = "Жаркий, неподвижный и влажный — когда воздух тяжело давит на кожу.",
            example = "The sultry air stuck to our skin, and nobody could sleep in the heat.",
            exampleNative = "К нашей коже лип sultry воздух, и в такую жару никто не мог уснуть.",
            pos = "adjective", semanticGroup = "weather_l4_temp_feel", fillInBlankExclusions = listOf(37823L, 37807L, 37808L, 37809L),
            fillInBlankDistractors = listOf("chilly", "frosty", "freezing", "brisk", "crisp", "icy", "wintry", "cool", "nippy", "bracing", "refreshing", "polar", "bitter", "snowy", "cold", "frozen", "breezy"),
            quizConflicts = listOf(37807L, 37808L)),

        WordEntity(id = 37811, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "supercell", transliteration = "[ˈsuːpərˌsɛl]", translation = "суперъячейка",
            definition = "A long-lived rotating thunderstorm that can spin off the worst tornadoes.",
            definitionNative = "Долгоживущая вращающаяся гроза — порождает самые страшные торнадо.",
            example = "The supercell rotated for hours and produced three destructive tornadoes.",
            exampleNative = "Эта supercell вращалась несколько часов и породила три разрушительных торнадо.",
            pos = "noun", semanticGroup = "weather_l4_severe_systems", fillInBlankExclusions = listOf(37814L, 37815L),
            fillInBlankDistractors = listOf("snow flurry", "sea breeze", "heatwave", "cold snap", "fog bank", "jet stream", "monsoon", "trade wind", "microclimate", "ground frost", "rainbow", "contrail", "snowdrift", "sea mist", "drizzle", "glacier", "weather balloon"),
            quizConflicts = listOf(37805L, 37812L, 37822L)),

        WordEntity(id = 37812, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "cloudburst", transliteration = "[ˈklaʊdˌbərst]", translation = "внезапный ливень",
            definition = "A short violent rain that comes out of nowhere and soaks everything.",
            definitionNative = "Короткий яростный дождь, который налетает из ниоткуда и промачивает всё подряд.",
            example = "A sudden cloudburst soaked us to the skin in two minutes.",
            exampleNative = "Внезапный cloudburst за две минуты промочил нас до нитки.",
            pos = "noun", semanticGroup = "weather_l4_precipitation", fillInBlankExclusions = listOf(37813L, 37816L, 37824L),
            fillInBlankDistractors = listOf("breeze", "whirlwind", "heatwave", "rainbow", "drought", "thunderclap", "frost", "gust", "thaw", "sunset", "sunbeam", "sunrise", "eclipse", "silence", "draft", "forecast", "earthquake"),
            quizConflicts = listOf(37811L, 37813L, 37815L, 37816L, 37822L)),

        WordEntity(id = 37813, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "deluge", transliteration = "[ˈdɛljuʤ]", translation = "потоп, ливень",
            definition = "A huge amount of water falling at once — strong enough to flood streets.",
            definitionNative = "Огромное количество воды, что обрушивается разом — хватает, чтобы улицы стали реками.",
            example = "After hours of heavy rain, the deluge turned our street into a river.",
            exampleNative = "После нескольких часов сильного дождя deluge превратил нашу улицу в реку.",
            pos = "noun", semanticGroup = "weather_l4_precipitation", fillInBlankExclusions = listOf(37812L, 37816L),
            fillInBlankDistractors = listOf("drought", "heatwave", "breeze", "frost", "haze", "mist", "fog", "whirlwind", "dampness", "sunshine", "rainbow", "sunset", "warmth", "moonlight", "thunderclap", "lightning", "eclipse", "sunrise"),
            quizConflicts = listOf(37812L, 37816L, 37822L)),

        WordEntity(id = 37814, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "microclimate", transliteration = "[ˈmaɪkroʊˌklaɪmət]", translation = "микроклимат",
            definition = "The unique weather of a small spot — like a sheltered courtyard or hillside.",
            definitionNative = "Своя особая погода на маленьком пятачке — во внутреннем дворике или на склоне холма.",
            example = "Sheltered by high walls, the garden has its own warm microclimate where lemons ripen.",
            exampleNative = "Под защитой высоких стен в саду свой тёплый microclimate, где зреют лимоны.",
            pos = "noun", semanticGroup = "weather_l4_severe_systems", fillInBlankExclusions = listOf(37811L, 37815L),
            fillInBlankDistractors = listOf("stratosphere", "ionosphere", "tropopause", "monsoon", "jet stream", "trade wind", "cyclone", "cold front", "hurricane", "blizzard", "hailstorm", "sandstorm", "rainbow", "permafrost", "snowdrift", "glacier", "iceberg")),

        WordEntity(id = 37815, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "downdraft", transliteration = "[ˈdaʊnˌdræft]", translation = "нисходящий поток",
            definition = "A column of cool air sinking fast out of a cloud during a storm.",
            definitionNative = "Столб прохладного воздуха, что быстро падает вниз из облака во время грозы.",
            example = "The plane lost height suddenly when it flew into a strong downdraft below the storm cloud.",
            exampleNative = "Самолёт внезапно потерял высоту, когда влетел в сильный downdraft под грозовым облаком.",
            pos = "noun", semanticGroup = "weather_l4_severe_systems", fillInBlankExclusions = listOf(37811L, 37814L),
            fillInBlankDistractors = listOf("heatwave", "cold snap", "sunbeam", "rainbow", "isobar", "snowdrift", "sea current", "riptide", "undertow", "whirlpool", "tidal wave", "high tide", "aftershock", "earthquake", "echo", "radio signal"),
            quizConflicts = listOf(37805L, 37812L, 37816L, 37820L, 37825L)),

        WordEntity(id = 37816, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "torrent", transliteration = "[ˈtɔrənt]", translation = "стремительный поток",
            definition = "A fast strong rush of water — in a storm or down a hillside.",
            definitionNative = "Мощная масса воды, которая быстро несётся по склону горы или по улице в бурю.",
            example = "A muddy torrent raced down the mountainside and swept the footbridge away.",
            exampleNative = "Мутный torrent понёсся вниз по склону горы и снёс пешеходный мостик.",
            pos = "noun", semanticGroup = "weather_l4_precipitation", fillInBlankExclusions = listOf(37812L, 37813L),
            fillInBlankDistractors = listOf("puddle", "pond", "lake", "breeze", "raindrop", "drizzle", "marsh", "swamp", "rainbow", "well", "fountain", "sunbeam", "snowflake", "canal", "bathtub", "dewdrop", "ditch", "footprint"),
            quizConflicts = listOf(37812L, 37813L, 37815L, 37822L)),

        WordEntity(id = 37817, original = "sleet", transliteration = "[slit]", translation = "мокрый снег / снег с дождём", rarity = "EPIC", setId = 378, languagePair = "en-ru", pos = "noun", semanticGroup = "weather_l4_precipitation",
            definition = "A mixture of rain and snow, or partly melted snow.", example = "Icy sleet, half rain and half snow, stung our faces on the way home.",
            definitionNative = "Когда с неба одновременно летят капли воды и подтаявшие белые хлопья.", exampleNative = "Ледяной sleet, наполовину дождь, наполовину снег, жалил нам лица по дороге домой.", fillInBlankExclusions = listOf(37818L),
            fillInBlankDistractors = listOf("fog", "frost", "thunder", "lightning", "sunshine", "humidity", "haze", "dew", "heat", "smog", "smoke", "dust", "sand", "moonlight", "mud", "warmth", "lava", "drought"),
            quizConflicts = listOf(37818L, 37819L, 37824L)),

        WordEntity(
            id = 37818, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            pos = "noun", semanticGroup = "weather_l4_precipitation",
            original = "slush", transliteration = "[sləʃ]", translation = "слякоть",
            definition = "Partially melted snow or ice, often mixed with mud or water.",
            example = "The snow melted, and our boots got wet in the dirty gray slush.",
            exampleNative = "Снег растаял, и наши ботинки промокли в грязной серой slush.", definitionNative = "Частично подтаявший снег или лёд, обычно смешанный с грязью.",
            fillInBlankDistractors = listOf("frost", "thunder", "lightning", "sunshine", "breeze", "humidity", "wind", "haze", "heat", "gust", "smoke", "dust", "sky", "cloud", "moonlight", "darkness", "warmth"),
            quizConflicts = listOf(37817L, 37819L)),

        WordEntity(
            id = 37819, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            pos = "noun", semanticGroup = "weather_l4_precipitation",
            original = "flurry", transliteration = "[ˈfləri]", translation = "лёгкий снегопад / снежный вихрь",
            definition = "A short, light fall of snow blown about by the wind.",
            example = "A brief flurry of snow whitened the rooftops, then the sky cleared.",
            exampleNative = "Недолгий flurry выбелил крыши, а потом небо прояснилось.", definitionNative = "Недолгая круговерть белых хлопьев, которая быстро заканчивается.", fillInBlankExclusions = listOf(37820L),
            fillInBlankDistractors = listOf("flash", "bolt", "clap", "ray", "puddle", "breeze", "rumble", "drought", "beam", "spark", "gleam", "sip", "echo", "scent", "thunderclap", "heatwave", "knock", "yawn"),
            quizConflicts = listOf(37817L, 37818L, 37820L, 37822L, 37824L)),

        WordEntity(
            id = 37820, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            pos = "noun", semanticGroup = "weather_l4_wind_light",
            original = "gust", transliteration = "[gəst]", translation = "порыв ветра",
            definition = "A sudden strong rush of wind that lasts only a short time.",
            example = "A strong gust of wind blew his hat into the river.",
            exampleNative = "Сильный gust ветра сдул его шляпу в реку.", definitionNative = "Внезапный резкий напор воздуха, который стихает через несколько секунд.",
            fillInBlankDistractors = listOf("drop", "flash", "bolt", "ray", "clap", "flake", "puddle", "shower", "cloud", "beam", "slice", "bowl", "pile", "sheet", "layer", "bucket", "block", "splash"),
            quizConflicts = listOf(37815L, 37819L, 37822L)),

        WordEntity(
            id = 37821, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            pos = "noun", semanticGroup = "weather_l4_wind_light",
            original = "lull", transliteration = "[ləl]", translation = "затишье",
            definition = "A temporary pause in wind, rain, or activity.",
            example = "There was a lull in the storm, and for a few minutes everything went quiet.",
            exampleNative = "Во время бури наступило lull, и на несколько минут всё стихло.", definitionNative = "Короткая передышка, когда ветер, дождь или суета ненадолго стихают.",
            fillInBlankDistractors = listOf("thunderclap", "gust", "downpour", "hurricane", "blizzard", "hailstorm", "heatwave", "tornado", "breeze", "drought", "flood", "roar", "surge", "snowdrift", "crash", "leak", "landslide")),

        WordEntity(
            id = 37822, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            pos = "noun", semanticGroup = "weather_l4_wind_light",
            original = "tempest", transliteration = "[ˈtɛmpəst]", translation = "шторм / буря",
            definition = "A violent, windy storm with heavy rain or snow.",
            example = "A violent tempest wrecked three ships on the rocks that night.",
            exampleNative = "Той ночью яростный tempest разбил о скалы три корабля.", definitionNative = "Яростная непогода с ураганным ветром и ливнем, опасная для кораблей.",
            fillInBlankDistractors = listOf("breeze", "drizzle", "rainbow", "lull", "haze", "frost", "drought", "heatwave", "calm", "snowflake", "sunset", "puddle", "sunrise", "forecast", "temperature", "raindrop", "icicle"),
            quizConflicts = listOf(37805L, 37811L, 37812L, 37813L, 37816L, 37819L, 37820L, 37824L)),

        WordEntity(id = 37823, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "leaden", transliteration = "[ˈlɛdən]", translation = "свинцовый",
            definition = "Dull gray and heavy — like a sheet of metal stretched across the sky.",
            definitionNative = "Тусклый, серый и тяжёлый — будто лист металла растянут по небу.",
            example = "The sky was leaden: dark gray, low and heavy with rain.",
            exampleNative = "Небо было leaden: тёмно-серое, низкое, набухшее дождём.",
            pos = "adjective", semanticGroup = "weather_l4_wind_light", fillInBlankExclusions = listOf(37810L),
            fillInBlankDistractors = listOf("clear", "blue", "cloudless", "sunny", "starry", "bright", "moonlit", "balmy", "sweltering", "golden", "pink", "sparkling", "radiant", "azure", "crimson", "turquoise", "sunlit")),

        WordEntity(id = 37824, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "whiteout", transliteration = "[ˈwaɪtˌaʊt]", translation = "белая мгла",
            definition = "A snowstorm so thick that ground and sky merge and you can see nothing.",
            definitionNative = "Такая густая метель, что земля сливается с небом и ничего не разглядеть.",
            example = "In the whiteout, the skiers could not see their own hands through the snow.",
            exampleNative = "В whiteout лыжники не видели сквозь снег собственных рук.",
            pos = "noun", semanticGroup = "weather_l4_wind_light", fillInBlankExclusions = listOf(37812L, 37813L, 37816L),
            fillInBlankDistractors = listOf("heatwave", "drizzle", "breeze", "drought", "thaw", "deluge", "cloudburst", "dampness", "sunshine", "rainbow", "sunrise", "sunset", "moonlight", "warmth", "forecast", "torrent", "thunderclap"),
            quizConflicts = listOf(37817L, 37819L, 37822L)),

        WordEntity(id = 37825, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "convection", transliteration = "[kənˈvɛkʃən]", translation = "конвекция",
            definition = "The rising of warm air — the engine behind summer thunderstorms.",
            definitionNative = "Подъём тёплого воздуха вверх — двигатель летних гроз.",
            example = "On hot afternoons, convection carries warm air upward and builds thunderclouds.",
            exampleNative = "В жаркие послеполуденные часы convection поднимает тёплый воздух вверх и порождает грозовые облака.",
            pos = "noun", semanticGroup = "weather_l4_severe_systems",
            fillInBlankDistractors = listOf("ablation", "occlusion", "refraction", "precipitation", "glaciation", "frost", "albedo", "erosion", "sedimentation", "photosynthesis", "gravity", "friction", "magnetism", "irrigation", "pollination", "deforestation", "corrosion"),
            quizConflicts = listOf(37815L)),
    )
}
