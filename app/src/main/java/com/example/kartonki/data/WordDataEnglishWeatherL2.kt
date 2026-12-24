package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Погода и климат, set 376 (level 3, UNCOMMON+RARE).
 * Содержание: пасмурная погода, осадки, влажность и климат.
 *
 * Тема целиком: 21 (L1) · 375 (L2) · 376, 377 (L3) · 378 (L4) · 379, 226 (L5).
 * Наборы 21 и 226 перенесены из «Природа и экология»; слова распределены по темам
 * после калибровки редкости 2026-12-24 (редкость = сложность самого слова).
 */
object WordDataEnglishWeatherL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 376,
            languagePair = "en-ru",
            orderIndex = 376,
            name = "Погода и климат",
            description = "Пасмурная погода, осадки, влажность и климат",
            topic = "Погода и климат",
            level = 3,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 376 — Погода и климат (L3, UNCOMMON+RARE)                    ║
        // ╚══════════════════════════════════════════════════════════════════╝

        WordEntity(id = 37601, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "gloomy", transliteration = "[ˈɡluːmi]", translation = "мрачный, пасмурный",
            definition = "Dark and a bit sad — like a sky covered with thick grey clouds.",
            definitionNative = "Тёмный и немного унылый — как небо, затянутое плотными серыми тучами.",
            example = "On dark, gloomy days without any sun, we keep the lights on.",
            exampleNative = "В тёмные, gloomy дни совсем без солнца мы не выключаем свет.",
            pos = "adjective", semanticGroup = "weather_l2_sky_appearance", fillInBlankExclusions = listOf(37602L, 37603L, 37604L),
            fillInBlankDistractors = listOf("sunny", "bright", "cloudless", "clear", "sweltering", "scorching", "balmy", "tropical", "starry", "dazzling", "cheerful", "colourful", "sparkling", "lively", "radiant"),
            quizConflicts = listOf(37602L, 37603L, 37604L, 37605L, 37625L)),

        WordEntity(id = 37602, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "hazy", transliteration = "[ˈheɪzi]", translation = "подёрнутый дымкой, мглистый",
            definition = "Not quite clear because of heat, dust or smoke in the air — distant hills look blurred.",
            definitionNative = "Слегка размытый из-за жары или пыли в воздухе — солнце кажется бледным, а даль нечёткой.",
            example = "Dust hung in the hot air, so the distant hills looked hazy.",
            exampleNative = "В горячем воздухе висела пыль, поэтому далёкие холмы казались hazy.",
            pos = "adjective", semanticGroup = "weather_l2_sky_appearance", fillInBlankExclusions = listOf(37601L, 37603L, 37604L, 37623L),
            fillInBlankDistractors = listOf("clear", "crisp", "sharp", "snowy", "icy", "frosty", "wintry", "rainy", "stormy", "damp", "flooded", "frozen", "soaked", "slippery", "spotless"),
            quizConflicts = listOf(37601L, 37603L, 37604L, 37605L)),

        WordEntity(id = 37603, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "misty", transliteration = "[ˈmɪsti]", translation = "туманный",
            definition = "Covered in a thin white cloud close to the ground — like a field or a lake at dawn.",
            definitionNative = "Окутанный тонкой белой пеленой у самой земли — как поле или озеро на рассвете.",
            example = "The valley was so misty at dawn that we could hardly see the river.",
            exampleNative = "На рассвете долина была такой misty, что мы едва видели реку.",
            pos = "adjective", semanticGroup = "weather_l2_sky_appearance", fillInBlankExclusions = listOf(37601L, 37602L, 37604L, 37612L, 37625L),
            fillInBlankDistractors = listOf("clear", "sweltering", "scorching", "breezy", "peaceful", "parched", "noisy", "arid", "starry", "dry", "hot", "quiet", "muddy", "fertile", "green", "warm"),
            quizConflicts = listOf(37601L, 37602L)),

        WordEntity(id = 37604, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "dismal", transliteration = "[ˈdɪzməl]", translation = "беспросветный, унылый",
            definition = "Looking joyless and grey — when the sky promises rain for days.",
            definitionNative = "Безрадостный и серый на вид — когда небо обещает дожди на много дней.",
            example = "It rained every day, and the grey, dismal week made everyone sad.",
            exampleNative = "Дождь шёл каждый день, и эта серая, dismal неделя нагнала на всех тоску.",
            pos = "adjective", semanticGroup = "weather_l2_sky_appearance", fillInBlankExclusions = listOf(37601L, 37602L, 37603L, 37625L),
            fillInBlankDistractors = listOf("sunny", "dry", "balmy", "cloudless", "scorching", "bright", "rainless", "cheerful", "delightful", "pleasant", "festive", "parched", "joyful", "sunlit", "dazzling"),
            quizConflicts = listOf(37601L, 37602L, 37605L, 37625L)),

        WordEntity(id = 37605, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "oppressive", transliteration = "[əˈprɛsɪv]", translation = "удушливый, гнетущий",
            definition = "So hot and heavy in the air that breathing feels difficult.",
            definitionNative = "О таком зное, что лёгким не хватает воздуха.",
            example = "The oppressive heat made it hard to breathe, so we stayed in the shade.",
            exampleNative = "Из-за oppressive жары было трудно дышать, поэтому мы оставались в тени.",
            pos = "adjective", semanticGroup = "weather_l2_sky_appearance",
            fillInBlankDistractors = listOf("mild", "gentle", "moderate", "freezing", "icy", "polar", "frosty", "clement", "bracing", "pleasant", "slight", "faint", "cosy", "soft", "comfortable", "weak", "soothing", "welcome"),
            quizConflicts = listOf(37601L, 37602L, 37604L, 37623L)),

        WordEntity(id = 37606, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "hailstorm", transliteration = "[ˈheɪlstɔrm]", translation = "буря с градом",
            definition = "A violent shower of hard ice balls falling from the sky.",
            definitionNative = "Ненастье, при котором с неба сыплются твёрдые ледяные шарики.",
            example = "The hailstorm broke two windows and left balls of ice all over the lawn.",
            exampleNative = "Из-за hailstorm разбились два окна, а вся лужайка была усыпана ледяными шариками.",
            pos = "noun", semanticGroup = "weather_l2_precipitation", fillInBlankExclusions = listOf(37608L),
            fillInBlankDistractors = listOf("breeze", "drizzle", "heatwave", "drought", "rainbow", "sunset", "sunrise", "mist", "fog", "sandstorm", "earthquake", "sunbeam", "warmth", "haze", "dampness", "moonlight", "outlook"),
            quizConflicts = listOf(37608L, 37609L, 37619L)),

        WordEntity(id = 37607, original = "drizzle", transliteration = "[ˈdrɪzəl]", translation = "моросящий дождь", rarity = "RARE", setId = 376, languagePair = "en-ru", pos = "noun", semanticGroup = "weather_l2_precipitation",
            definition = "Very fine, light drops of water falling gently from a grey sky.",
            example = "In the fine drizzle, my hair got only a little damp.",
            definitionNative = "Мелкие лёгкие капли, которые тихо и долго сыплются из серых туч.",
            exampleNative = "Под мелким drizzle мои волосы лишь чуть-чуть намокли.",
            fillInBlankDistractors = listOf("storm", "wind", "breeze", "thunder", "lightning", "flood", "heatwave", "frost", "rainbow", "sunset", "sunshine", "heat", "sand", "smoke", "dust"),
            quizConflicts = listOf(37608L, 37609L, 37610L, 37618L)),

        WordEntity(id = 37608, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "raindrops", transliteration = "[ˈreɪnˌdrɑps]", translation = "капли дождя",
            definition = "Small round bits of falling water that hit the ground or roof.",
            definitionNative = "Маленькие шарики воды, которые летят с неба и стучат по крыше.",
            example = "Big wet raindrops ran down the window as the storm began.",
            exampleNative = "Когда началась гроза, по окну побежали крупные мокрые raindrops.",
            pos = "noun", semanticGroup = "weather_l2_precipitation", fillInBlankExclusions = listOf(37606L),
            fillInBlankDistractors = listOf("sunbeams", "puddles", "rainbows", "icicles", "clouds", "breezes", "gusts", "heatwaves", "umbrellas", "raincoats", "moonbeams", "thermometers", "stars", "sandstorms", "forecasts", "droughts", "boots"),
            quizConflicts = listOf(37606L, 37607L, 37609L, 37610L, 37618L)),

        WordEntity(
            id = 37609, setId = 376, languagePair = "en-ru", rarity = "RARE",
            pos = "noun", semanticGroup = "weather_l2_precipitation",
            original = "downpour", transliteration = "[ˈdaʊnpɔr]", translation = "проливной дождь",
            definition = "A heavy fall of rain that comes on suddenly.",
            example = "We got soaked to the skin in a sudden downpour without an umbrella.",
            exampleNative = "Без зонта мы промокли до нитки под внезапным downpour.", definitionNative = "Когда небо внезапно обрушивает на землю потоки воды и все бегут в укрытие.",
            fillInBlankDistractors = listOf("frost", "breeze", "gust", "heatwave", "drought", "rainbow", "haze", "lull", "thunderclap", "chill", "sunset", "earthquake", "eclipse", "landslide", "calm", "sunrise", "snowflake"),
            quizConflicts = listOf(37606L, 37607L, 37608L)),

        WordEntity(id = 37610, original = "dew", transliteration = "[du]", translation = "роса", rarity = "RARE", setId = 376, languagePair = "en-ru", pos = "noun", semanticGroup = "weather_l2_precipitation",
            definition = "Tiny drops of water that form on surfaces overnight when the temperature falls.", example = "It hadn't rained, but the morning grass was wet with dew.",
            definitionNative = "Мельчайшие капли воды, оседающие на поверхностях за ночь.", exampleNative = "Дождя не было, но утренняя трава была мокрой от dew.",
            fillInBlankDistractors = listOf("wind", "thunder", "sunshine", "heat", "lightning", "haze", "smog", "drought", "dust", "sand", "smoke", "warmth", "shade", "moonlight", "ash", "pollen", "darkness", "gravel"),
            quizConflicts = listOf(37607L, 37608L, 37617L, 37618L)),

        WordEntity(id = 37611, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "chill", transliteration = "[ʧɪl]", translation = "холодок, прохлада",
            definition = "A light unpleasant cold in the air — enough for a jacket.",
            definitionNative = "Лёгкая неприятная свежесть в воздухе — без куртки уже зябко.",
            example = "She felt a sudden chill and put on a warm jumper.",
            exampleNative = "Она почувствовала внезапный chill и надела тёплый джемпер.",
            pos = "noun", semanticGroup = "weather_l2_temp_feel",
            isFillInBlankSafe = true,
            fillInBlankDistractors = listOf("heatwave", "rainbow", "sunset", "sunrise", "cloud", "puddle", "summer", "moon", "snowman", "holiday", "colour", "song", "story", "picture", "view", "joke", "question", "answer"),
            quizConflicts = listOf(37612L, 37617L, 37625L)),

        WordEntity(id = 37612, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "brisk", transliteration = "[brɪsk]", translation = "бодрящий, свежий",
            definition = "Cool and fresh in a way that makes you walk faster and feel awake.",
            definitionNative = "Прохладный — такой, что хочется идти быстрее и чувствуешь себя живее.",
            example = "A cool, brisk wind woke us up and made us walk faster.",
            exampleNative = "Прохладный, brisk ветер разбудил нас и заставил идти быстрее.",
            pos = "adjective", semanticGroup = "weather_l2_temp_feel", fillInBlankExclusions = listOf(37604L, 37623L, 37625L),
            fillInBlankDistractors = listOf("sultry", "balmy", "sweltering", "tropical", "stifling", "warm", "scorching", "hot", "muggy", "faint", "weak", "stuffy", "steamy", "leaden", "sleepy", "boiling", "lukewarm"),
            quizConflicts = listOf(37611L, 37625L)),

        WordEntity(id = 37613, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "icicle", transliteration = "[ˈaɪsɪkəl]", translation = "сосулька",
            definition = "A long pointed piece of frozen water hanging from a roof in winter.",
            definitionNative = "Длинный острый кусок льда, который зимой свисает с крыши.",
            example = "Be careful: a sharp icicle is hanging from the roof, and it's melting.",
            exampleNative = "Осторожно: с крыши свисает острая icicle, и она тает.",
            pos = "noun", semanticGroup = "weather_l2_atmosphere",
            isFillInBlankSafe = true,
            fillInBlankDistractors = listOf("snowflake", "raindrop", "snowball", "hailstone", "snowman", "snowdrift", "puddle", "cloud", "rainbow", "breeze", "flag", "lamp", "lantern", "curtain", "blanket", "bell", "ladder", "basket")),

        WordEntity(
            id = 37614, setId = 376, languagePair = "en-ru", rarity = "RARE",
            pos = "noun", semanticGroup = "weather_l2_atmosphere",
            original = "landslide", transliteration = "[ˈlænsˌlaɪd]", translation = "оползень",
            definition = "A mass of earth and rock that suddenly falls down a slope, often after heavy rain.",
            example = "After days of heavy rain, a landslide buried the mountain road.",
            exampleNative = "После многодневных сильных дождей landslide засыпал горную дорогу.", definitionNative = "Масса земли и камней, сходящая со склона после сильных дождей.",
            fillInBlankDistractors = listOf("rainbow", "breeze", "drought", "heatwave", "puddle", "snowflake", "shower", "gust", "cloud", "whirlpool", "tunnel", "bridge", "sunset", "waterfall", "forecast", "temperature", "thermometer")),

        WordEntity(id = 37615, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "Mediterranean", transliteration = "[ˌmɛdətəˈreɪniən]", translation = "средиземноморский",
            definition = "Typical of southern Europe — with hot dry summers, mild wet winters and olive trees.",
            definitionNative = "Типичный для юга Европы — с жарким сухим летом, мягкой дождливой зимой и оливами.",
            example = "Greece has a Mediterranean climate, with hot dry summers and mild wet winters.",
            exampleNative = "В Греции Mediterranean климат: жаркое сухое лето и мягкая дождливая зима.",
            pos = "adjective", semanticGroup = "weather_l2_meteo", fillInBlankExclusions = listOf(37620L),
            fillInBlankDistractors = listOf("Siberian", "Nordic", "Canadian", "Scottish", "Norwegian", "Swedish", "Himalayan", "Finnish", "Russian", "British", "Baltic", "Welsh", "Danish", "Polish", "Saharan", "Mongolian", "Tibetan", "Scandinavian"),
            quizConflicts = listOf(37623L)),

        WordEntity(id = 37616, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "warmth", transliteration = "[wɔrmθ]", translation = "тепло",
            definition = "The pleasant feeling of mild heat — from the sun, a fire or a hug.",
            definitionNative = "Приятное ощущение, когда тебя греет солнце, костёр или чьи-то объятия.",
            example = "We sat close to the fire to enjoy its warmth.",
            exampleNative = "Мы сели поближе к костру, чтобы насладиться его warmth.",
            pos = "noun", semanticGroup = "weather_l2_temp_feel", fillInBlankExclusions = listOf(37617L, 37618L, 37619L),
            fillInBlankDistractors = listOf("dampness", "moisture", "frost", "chill", "coolness", "cold", "humidity", "breeze", "darkness", "ice", "fog", "snow", "rain", "shade", "thunder", "drizzle", "wind")),

        WordEntity(id = 37617, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "dampness", transliteration = "[ˈdæmpnəs]", translation = "сырость",
            definition = "A slightly wet feeling in the air, walls or clothes — never quite dry.",
            definitionNative = "Лёгкая влажность воздуха, стен или одежды — будто ничто не просыхает до конца.",
            example = "Black mould grew on the cellar walls because of the constant dampness.",
            exampleNative = "Из-за постоянной dampness на стенах подвала выросла чёрная плесень.",
            pos = "noun", semanticGroup = "weather_l2_atmosphere", fillInBlankExclusions = listOf(37616L, 37618L, 37619L),
            fillInBlankDistractors = listOf("sunshine", "drought", "dryness", "sunlight", "wind", "frost", "breeze", "thunder", "noise", "brightness", "silence", "dust", "smoke", "light", "lightning", "ventilation", "traffic"),
            quizConflicts = listOf(37610L, 37611L, 37618L)),

        WordEntity(id = 37618, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "moisture", transliteration = "[ˈmɔɪsʧər]", translation = "влага",
            definition = "Tiny bits of water held in the air, soil or a piece of fabric.",
            definitionNative = "Крошечные частички воды в воздухе, почве или ткани.",
            example = "Cactuses store moisture in their thick stems to survive in the desert.",
            exampleNative = "Чтобы выжить в пустыне, кактусы запасают moisture в толстых стеблях.",
            pos = "noun", semanticGroup = "weather_l2_atmosphere", fillInBlankExclusions = listOf(37616L, 37617L, 37619L),
            fillInBlankDistractors = listOf("wind", "snow", "frost", "fog", "ice", "thunder", "lightning", "sunshine", "sand", "dust", "smoke", "metal", "petrol", "coal", "gravel", "soot"),
            quizConflicts = listOf(37607L, 37608L, 37610L, 37617L)),

        WordEntity(id = 37619, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "whirlwind", transliteration = "[ˈwɜːrlˌwɪnd]", translation = "вихрь",
            definition = "A spinning column of air that sweeps up dust, leaves and small things.",
            definitionNative = "Вращающийся столб воздуха — поднимает пыль, листья и мелкие предметы.",
            example = "A small whirlwind spun round and round, lifting dry leaves off the ground.",
            exampleNative = "Маленький whirlwind кружился и кружился, поднимая с земли сухие листья.",
            pos = "noun", semanticGroup = "weather_l2_atmosphere", fillInBlankExclusions = listOf(37616L, 37617L, 37618L),
            fillInBlankDistractors = listOf("raindrop", "cloudburst", "drizzle", "puddle", "snowdrift", "heatwave", "shower", "deluge", "rainbow", "sunbeam", "icicle", "sunset", "hailstone", "thunderclap", "drought", "frost", "moonbeam"),
            quizConflicts = listOf(37606L)),

        WordEntity(id = 37620, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "polar", transliteration = "[ˈpoʊlər]", translation = "полярный",
            definition = "Of the icy zones at the very top and bottom of the Earth.",
            definitionNative = "Относящийся к ледяным зонам в самом верху и в самом низу планеты.",
            example = "The polar bear has thick white fur and hunts seals on the sea ice.",
            exampleNative = "У polar медведя густой белый мех, и он охотится на тюленей на морском льду.",
            pos = "adjective", semanticGroup = "weather_l2_meteo", fillInBlankExclusions = listOf(37615L),
            fillInBlankDistractors = listOf("tropical", "equatorial", "subtropical", "desert", "brown", "black", "grizzly", "jungle", "forest", "mountain", "toy", "teddy", "savannah", "dancing", "tame", "circus"),
            quizConflicts = listOf(37625L)),

        WordEntity(id = 37621, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "forecaster", transliteration = "[ˈfɔrˌkæstər]", translation = "синоптик",
            definition = "The person on TV or radio who tells you what the weather will be.",
            definitionNative = "Человек на ТВ или радио, который рассказывает, какая ожидается погода.",
            example = "As a forecaster, she studies weather data and tells viewers if it will rain.",
            exampleNative = "Она работает forecaster: изучает данные о погоде и говорит зрителям, будет ли дождь.",
            pos = "noun", semanticGroup = "weather_l2_meteo", fillInBlankExclusions = listOf(37622L),
            fillInBlankDistractors = listOf("geologist", "biologist", "chemist", "chef", "gardener", "plumber", "dentist", "tailor", "goalkeeper", "librarian", "hairdresser", "referee", "butcher", "baker", "cashier", "waiter")),

        WordEntity(id = 37622, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "outlook", transliteration = "[ˈaʊtˌlʊk]", translation = "прогноз, перспектива",
            definition = "A short summary of what is likely to happen with the weather soon.",
            definitionNative = "Короткая сводка о том, какой, скорее всего, будет погода в ближайшие дни.",
            example = "The outlook for the weekend is good: dry, warm and mostly sunny.",
            exampleNative = "На выходные outlook хороший: сухо, тепло и в основном солнечно.",
            pos = "noun", semanticGroup = "weather_l2_meteo", fillInBlankExclusions = listOf(37621L),
            fillInBlankDistractors = listOf("thermometer", "barometer", "rainbow", "drought", "deluge", "whirlwind", "snowflake", "satellite", "umbrella", "raincoat", "sunset", "map", "ticket", "puddle", "jacket", "menu", "season")),

        WordEntity(id = 37623, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "tropical", transliteration = "[ˈtrɑpɪkəl]", translation = "тропический",
            definition = "Belonging to hot wet regions near the equator — palms, jungles, parrots.",
            definitionNative = "Относящийся к жарким влажным краям у экватора — пальмы, джунгли, попугаи.",
            example = "Parrots fly among the palm trees on this hot tropical island.",
            exampleNative = "На этом жарком tropical острове среди пальм летают попугаи.",
            pos = "adjective", semanticGroup = "weather_l2_meteo", fillInBlankExclusions = listOf(37601L, 37602L, 37603L, 37625L),
            fillInBlankDistractors = listOf("polar", "arctic", "wintry", "snowy", "icy", "frozen", "temperate", "chilly", "frosty", "nippy", "cool", "alpine", "glacial", "freezing", "brisk", "leaden"),
            quizConflicts = listOf(37605L, 37615L)),

        WordEntity(
            id = 37624, setId = 376, languagePair = "en-ru", rarity = "RARE",
            pos = "noun", semanticGroup = "weather_l2_meteo",
            original = "barometer", transliteration = "[bərˈɑmɪtər]", translation = "барометр",
            definition = "An instrument that measures atmospheric pressure and is used to forecast weather.",
            example = "My grandfather checks the air pressure on his old barometer every morning.",
            exampleNative = "Каждое утро дедушка проверяет давление воздуха по своему старому barometer.", definitionNative = "Прибор, измеряющий атмосферное давление для прогноза погоды.",
            fillInBlankDistractors = listOf("thermometer", "anemometer", "hygrometer", "compass", "telescope", "microscope", "speedometer", "stopwatch", "calculator", "ruler", "calendar", "camera", "torch", "kettle", "clock", "typewriter")),

        WordEntity(id = 37625, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "wintry", transliteration = "[ˈwɪntri]", translation = "зимний, морозный",
            definition = "Cold and grey, with frost on the ground and snow possible at any moment.",
            definitionNative = "Похожий на декабрь — холодный, серый и, может быть, со снегом в воздухе.",
            example = "Snow and ice covered the park on that wintry December morning.",
            exampleNative = "В то wintry декабрьское утро парк покрывали снег и лёд.",
            pos = "adjective", semanticGroup = "weather_l2_temp_feel", fillInBlankExclusions = listOf(37601L, 37602L, 37603L, 37604L, 37612L, 37623L),
            fillInBlankDistractors = listOf("balmy", "sweltering", "sultry", "tropical", "warm", "hot", "scorching", "humid", "muggy", "summery", "springlike", "stuffy", "boiling", "steamy", "torrid"),
            quizConflicts = listOf(37601L, 37604L, 37611L, 37612L, 37620L)),
    )
}
