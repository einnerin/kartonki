package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Погода и климат (L2, UNCOMMON+RARE).
 *
 * Set 376: «Погода и климат» — продвинутый уровень.
 *          Туман, гроза, прогноз, описания неба и атмосферные явления
 *          уровня A2-B2 (UNCOMMON+RARE). Не пересекается с L1 (set 375)
 *          и старыми наборами по погоде (sets 21, 226, 227).
 *
 * Распределение редкости: 18 UNCOMMON + 7 RARE — два смежных уровня (A2-B1 + B2).
 *
 * SemanticGroups (5 × 5):
 *   weather_l2_sky_appearance — gloomy, hazy, misty, dismal, leaden
 *   weather_l2_precipitation  — downfall, cloudburst, raindrops, deluge, torrent
 *   weather_l2_temp_feel      — balmy, brisk, sweltering, nippy, sultry
 *   weather_l2_atmosphere     — warmth, dampness, moisture, whirlwind, whiteout
 *   weather_l2_meteo          — forecaster, outlook, tropical, temperate, wintry
 *
 * Word IDs: setId × 100 + position (37601..37625).
 *
 * fillInBlankExclusions / isFillInBlankSafe не задаются — заполнятся через
 * FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishWeatherL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 376,
            languagePair = "en-ru",
            orderIndex = 376,
            name = "Погода и климат",
            description = "Туман, гроза, прогноз и описание неба",
            topic = "Погода и климат",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 376 — Погода и климат: продвинутый (L2, UNCOMMON+RARE)       ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── weather_l2_sky_appearance (5) ─────────────────────────────────

        WordEntity(id = 37601, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "gloomy", transliteration = "[ˈɡluːmi]", translation = "мрачный, пасмурный",
            definition = "Dark and a bit sad — like a sky covered with thick grey clouds.",
            definitionNative = "Тёмный и немного унылый — как небо, затянутое плотными серыми тучами.",
            example = "On dark, gloomy days without any sun, we keep the lights on.",
            exampleNative = "В тёмные, gloomy дни совсем без солнца мы не выключаем свет.",
            pos = "adjective", semanticGroup = "weather_l2_sky_appearance", fillInBlankExclusions = listOf(37602L, 37603L, 37604L, 37605L),
            quizConflicts = listOf(37602L, 37603L, 37604L, 37605L, 37625L),
            fillInBlankDistractors = listOf("sunny", "bright", "cloudless", "clear", "sweltering", "scorching", "balmy", "tropical", "starry", "dazzling", "cheerful", "colourful", "sparkling", "lively", "radiant")),

        WordEntity(id = 37602, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hazy", transliteration = "[ˈheɪzi]", translation = "подёрнутый дымкой, мглистый",
            definition = "Not quite clear because of heat, dust or smoke in the air — distant hills look blurred.",
            definitionNative = "Слегка размытый из-за жары или пыли в воздухе — солнце кажется бледным, а даль нечёткой.",
            example = "Dust hung in the hot air, so the distant hills looked hazy.",
            exampleNative = "В горячем воздухе висела пыль, поэтому далёкие холмы казались hazy.",
            pos = "adjective", semanticGroup = "weather_l2_sky_appearance", fillInBlankExclusions = listOf(37601L, 37603L, 37604L, 37605L, 37623L),
            quizConflicts = listOf(37601L, 37603L, 37605L),
            fillInBlankDistractors = listOf("clear", "crisp", "sharp", "snowy", "icy", "frosty", "wintry", "rainy", "stormy", "damp", "flooded", "frozen", "soaked", "slippery", "spotless")),

        WordEntity(id = 37603, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "misty", transliteration = "[ˈmɪsti]", translation = "туманный",
            definition = "Covered in a thin white cloud close to the ground — like a field or a lake at dawn.",
            definitionNative = "Окутанный тонкой белой пеленой у самой земли — как поле или озеро на рассвете.",
            example = "The valley was so misty at dawn that we could hardly see the river.",
            exampleNative = "На рассвете долина была такой misty, что мы едва видели реку.",
            pos = "adjective", semanticGroup = "weather_l2_sky_appearance", fillInBlankExclusions = listOf(37601L, 37602L, 37604L, 37605L, 37612L, 37614L, 37625L),
            quizConflicts = listOf(37601L, 37602L, 37605L),
            fillInBlankDistractors = listOf("clear", "sweltering", "scorching", "breezy", "peaceful", "parched", "noisy", "arid", "starry", "dry", "hot", "quiet", "muddy", "fertile", "green", "warm")),

        WordEntity(id = 37604, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "dismal", transliteration = "[ˈdɪzməl]", translation = "беспросветный, унылый",
            definition = "Looking joyless and grey — when the sky promises rain for days.",
            definitionNative = "Безрадостный и серый на вид — когда небо обещает дожди на много дней.",
            example = "It rained every day, and the grey, dismal week made everyone sad.",
            exampleNative = "Дождь шёл каждый день, и эта серая, dismal неделя нагнала на всех тоску.",
            pos = "adjective", semanticGroup = "weather_l2_sky_appearance", fillInBlankExclusions = listOf(37601L, 37602L, 37603L, 37605L, 37625L),
            quizConflicts = listOf(37601L, 37605L, 37625L),
            fillInBlankDistractors = listOf("sunny", "dry", "balmy", "cloudless", "scorching", "bright", "rainless", "cheerful", "delightful", "pleasant", "festive", "parched", "joyful", "sunlit", "dazzling")),

        WordEntity(id = 37605, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "leaden", transliteration = "[ˈlɛdən]", translation = "свинцовый",
            definition = "Dull grey and heavy — like a sheet of metal stretched across the sky.",
            definitionNative = "Тусклый, серый и тяжёлый — будто лист металла растянут по небу.",
            example = "The sky was leaden: dark grey, low and heavy with rain.",
            exampleNative = "Небо было leaden: тёмно-серое, низкое, набухшее дождём.",
            pos = "adjective", semanticGroup = "weather_l2_sky_appearance", fillInBlankExclusions = listOf(37601L, 37602L, 37603L, 37604L, 37615L, 37623L, 37625L),
            fillInBlankDistractors = listOf("clear", "blue", "cloudless", "sunny", "starry", "bright", "moonlit", "balmy", "sweltering", "golden", "pink", "sparkling", "radiant", "azure", "crimson", "turquoise", "sunlit"),
            quizConflicts = listOf(37601L, 37602L, 37603L, 37604L, 37625L)),

        // ── weather_l2_precipitation (5) ──────────────────────────────────

        WordEntity(id = 37606, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hailstorm", transliteration = "[ˈheɪlstɔrm]", translation = "буря с градом",
            definition = "A violent shower of hard ice balls falling from the sky.",
            definitionNative = "Ненастье, при котором с неба сыплются твёрдые ледяные шарики.",
            example = "The hailstorm broke two windows and left balls of ice all over the lawn.",
            exampleNative = "Из-за hailstorm разбились два окна, а вся лужайка была усыпана ледяными шариками.",
            pos = "noun", semanticGroup = "weather_l2_precipitation", fillInBlankExclusions = listOf(37607L, 37608L, 37609L, 37610L),
            quizConflicts = listOf(37607L, 37608L, 37609L, 37610L, 37620L),
            fillInBlankDistractors = listOf("breeze", "drizzle", "heatwave", "drought", "rainbow", "sunset", "sunrise", "mist", "fog", "sandstorm", "earthquake", "sunbeam", "warmth", "haze", "dampness", "moonlight", "outlook")),

        WordEntity(id = 37607, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "cloudburst", transliteration = "[ˈklaʊdˌbərst]", translation = "внезапный ливень",
            definition = "A short violent rain that comes out of nowhere and soaks everything.",
            definitionNative = "Короткий яростный дождь, который налетает из ниоткуда и промачивает всё подряд.",
            example = "A sudden cloudburst soaked us to the skin in two minutes.",
            exampleNative = "Внезапный cloudburst за две минуты промочил нас до нитки.",
            pos = "noun", semanticGroup = "weather_l2_precipitation", fillInBlankExclusions = listOf(37606L, 37608L, 37609L, 37610L, 37619L, 37620L),
            fillInBlankDistractors = listOf("breeze", "whirlwind", "heatwave", "rainbow", "drought", "thunderclap", "frost", "gust", "thaw", "sunset", "sunbeam", "sunrise", "eclipse", "silence", "draught", "forecast", "earthquake"),
            quizConflicts = listOf(37609L, 37610L, 37606L)),

        WordEntity(id = 37608, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "raindrops", transliteration = "[ˈreɪnˌdrɑps]", translation = "капли дождя",
            definition = "Small round bits of falling water that hit the ground or roof.",
            definitionNative = "Маленькие шарики воды, которые летят с неба и стучат по крыше.",
            example = "Big wet raindrops ran down the window as the storm began.",
            exampleNative = "Когда началась гроза, по окну побежали крупные мокрые raindrops.",
            pos = "noun", semanticGroup = "weather_l2_precipitation", fillInBlankExclusions = listOf(37606L, 37607L, 37609L, 37610L),
            fillInBlankDistractors = listOf("sunbeams", "puddles", "rainbows", "icicles", "clouds", "breezes", "gusts", "heatwaves", "umbrellas", "raincoats", "moonbeams", "thermometers", "stars", "sandstorms", "forecasts", "droughts", "boots"),
            quizConflicts = listOf(37618L, 37606L)),

        WordEntity(id = 37609, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "deluge", transliteration = "[ˈdɛljuʤ]", translation = "потоп, ливень",
            definition = "A huge amount of water falling at once — strong enough to flood streets.",
            definitionNative = "Огромное количество воды, что обрушивается разом — хватает, чтобы улицы стали реками.",
            example = "After hours of heavy rain, the deluge turned our street into a river.",
            exampleNative = "После нескольких часов сильного дождя deluge превратил нашу улицу в реку.",
            pos = "noun", semanticGroup = "weather_l2_precipitation", fillInBlankExclusions = listOf(37606L, 37607L, 37608L, 37610L),
            fillInBlankDistractors = listOf("drought", "heatwave", "breeze", "frost", "haze", "mist", "fog", "whirlwind", "dampness", "sunshine", "rainbow", "sunset", "warmth", "moonlight", "thunderclap", "lightning", "eclipse", "sunrise"),
            quizConflicts = listOf(37610L, 37606L, 37607L)),

        WordEntity(id = 37610, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "torrent", transliteration = "[ˈtɔrənt]", translation = "стремительный поток",
            definition = "A fast strong rush of water — in a storm or down a hillside.",
            definitionNative = "Мощная масса воды, которая быстро несётся по склону горы или по улице в бурю.",
            example = "A muddy torrent raced down the mountainside and swept the footbridge away.",
            exampleNative = "Мутный torrent понёсся вниз по склону горы и снёс пешеходный мостик.",
            pos = "noun", semanticGroup = "weather_l2_precipitation", fillInBlankExclusions = listOf(37606L, 37607L, 37608L, 37609L),
            fillInBlankDistractors = listOf("puddle", "pond", "lake", "breeze", "raindrop", "drizzle", "marsh", "swamp", "rainbow", "well", "fountain", "sunbeam", "snowflake", "canal", "bathtub", "dewdrop", "ditch", "footprint"),
            quizConflicts = listOf(37609L, 37606L, 37607L)),

        // ── weather_l2_temp_feel (5) ──────────────────────────────────────

        WordEntity(id = 37611, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "balmy", transliteration = "[ˈbɑːmi]", translation = "мягкий и тёплый (о погоде)",
            definition = "Pleasantly warm and gentle — like a soft summer evening by the sea.",
            definitionNative = "Приятный и ласковый — как летний вечер у моря.",
            example = "The warm, balmy evening was perfect for dinner on the terrace.",
            exampleNative = "Тёплый, balmy вечер идеально подходил для ужина на террасе.",
            pos = "adjective", semanticGroup = "weather_l2_temp_feel", fillInBlankExclusions = listOf(37601L, 37602L, 37603L, 37604L, 37605L, 37612L, 37613L, 37614L, 37615L, 37623L, 37624L),
            fillInBlankDistractors = listOf("chilly", "freezing", "frosty", "nippy", "wintry", "icy", "snowy", "stormy", "foggy", "bitter", "gloomy", "dismal", "blustery", "harsh", "gusty", "wet", "polar", "drizzly"),
            quizConflicts = listOf(37624L)),

        WordEntity(id = 37612, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "brisk", transliteration = "[brɪsk]", translation = "бодрящий, свежий",
            definition = "Cool and fresh in a way that makes you walk faster and feel awake.",
            definitionNative = "Прохладный — такой, что хочется идти быстрее и чувствуешь себя живее.",
            example = "A cool, brisk wind woke us up and made us walk faster.",
            exampleNative = "Прохладный, brisk ветер разбудил нас и заставил идти быстрее.",
            pos = "adjective", semanticGroup = "weather_l2_temp_feel", fillInBlankExclusions = listOf(37604L, 37611L, 37613L, 37614L, 37615L, 37623L, 37625L),
            fillInBlankDistractors = listOf("sultry", "balmy", "sweltering", "tropical", "stifling", "warm", "scorching", "hot", "muggy", "faint", "weak", "stuffy", "steamy", "leaden", "sleepy", "boiling", "lukewarm"),
            quizConflicts = listOf(37625L, 37614L)),

        WordEntity(id = 37613, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sweltering", transliteration = "[ˈswɛltərɪŋ]", translation = "знойный, изнуряюще жаркий",
            definition = "Uncomfortably hot — when you sweat the moment you step outside.",
            definitionNative = "О погоде, в которую потеешь, едва выйдя на улицу, и мечтаешь о тени.",
            example = "It was forty degrees in the shade, a sweltering day even for July.",
            exampleNative = "В тени было сорок градусов — sweltering день даже для июля.",
            pos = "adjective", semanticGroup = "weather_l2_temp_feel", fillInBlankExclusions = listOf(37601L, 37602L, 37603L, 37611L, 37612L, 37614L, 37615L, 37623L),
            fillInBlankDistractors = listOf("chilly", "freezing", "frosty", "nippy", "wintry", "snowy", "cool", "mild", "brisk", "misty", "drizzly", "rainy", "crisp", "polar", "bitter", "foggy", "temperate"),
            quizConflicts = listOf(37623L, 37615L)),

        WordEntity(id = 37614, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "nippy", transliteration = "[ˈnɪpi]", translation = "холодноватый, зябкий",
            definition = "Cold enough to bite the cheeks — but not freezing yet.",
            definitionNative = "О погоде, когда щиплет щёки и пора надевать куртку, хотя льда ещё нет.",
            example = "It's a bit nippy out there, so wear your scarf and gloves.",
            exampleNative = "На улице немного nippy, так что надень шарф и перчатки.",
            pos = "adjective", semanticGroup = "weather_l2_temp_feel", fillInBlankExclusions = listOf(37611L, 37612L, 37613L, 37615L, 37625L),
            quizConflicts = listOf(37625L, 37612L),
            fillInBlankDistractors = listOf("warm", "hot", "balmy", "sweltering", "sunny", "humid", "mild", "muggy", "sultry", "stuffy", "tropical", "stifling", "steamy", "boiling", "bright", "noisy")),

        WordEntity(id = 37615, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "sultry", transliteration = "[ˈsʌltri]", translation = "знойный и душный",
            definition = "Hot, still and damp — when the air feels heavy on your skin.",
            definitionNative = "Жаркий, неподвижный и влажный — когда воздух тяжело давит на кожу.",
            example = "The sultry air stuck to our skin, and nobody could sleep in the heat.",
            exampleNative = "К нашей коже лип sultry воздух, и в такую жару никто не мог уснуть.",
            pos = "adjective", semanticGroup = "weather_l2_temp_feel", fillInBlankExclusions = listOf(37601L, 37602L, 37603L, 37604L, 37605L, 37611L, 37612L, 37613L, 37614L, 37623L, 37624L),
            fillInBlankDistractors = listOf("chilly", "frosty", "freezing", "brisk", "crisp", "icy", "wintry", "cool", "nippy", "bracing", "refreshing", "polar", "bitter", "snowy", "cold", "frozen", "breezy"),
            quizConflicts = listOf(37613L, 37623L)),

        // ── weather_l2_atmosphere (5) ─────────────────────────────────────

        WordEntity(id = 37616, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "warmth", transliteration = "[wɔrmθ]", translation = "тепло",
            definition = "The pleasant feeling of mild heat — from the sun, a fire or a hug.",
            definitionNative = "Приятное ощущение, когда тебя греет солнце, костёр или чьи-то объятия.",
            example = "We sat close to the fire to enjoy its warmth.",
            exampleNative = "Мы сели поближе к костру, чтобы насладиться его warmth.",
            pos = "noun", semanticGroup = "weather_l2_atmosphere", fillInBlankExclusions = listOf(37617L, 37618L, 37619L, 37620L),
            fillInBlankDistractors = listOf("dampness", "moisture", "frost", "chill", "coolness", "cold", "humidity", "breeze", "darkness", "ice", "fog", "snow", "rain", "shade", "thunder", "drizzle", "wind")),

        WordEntity(id = 37617, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "dampness", transliteration = "[ˈdæmpnəs]", translation = "сырость",
            definition = "A slightly wet feeling in the air, walls or clothes — never quite dry.",
            definitionNative = "Лёгкая влажность воздуха, стен или одежды — будто ничто не просыхает до конца.",
            example = "Black mould grew on the cellar walls because of the constant dampness.",
            exampleNative = "Из-за постоянной dampness на стенах подвала выросла чёрная плесень.",
            pos = "noun", semanticGroup = "weather_l2_atmosphere", fillInBlankExclusions = listOf(37616L, 37618L, 37619L, 37620L),
            fillInBlankDistractors = listOf("sunshine", "drought", "dryness", "sunlight", "wind", "frost", "breeze", "thunder", "noise", "brightness", "silence", "dust", "smoke", "light", "lightning", "ventilation", "traffic"),
            quizConflicts = listOf(37618L)),

        WordEntity(id = 37618, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "moisture", transliteration = "[ˈmɔɪsʧər]", translation = "влага",
            definition = "Tiny bits of water held in the air, soil or a piece of fabric.",
            definitionNative = "Крошечные частички воды в воздухе, почве или ткани.",
            example = "Cactuses store moisture in their thick stems to survive in the desert.",
            exampleNative = "Чтобы выжить в пустыне, кактусы запасают moisture в толстых стеблях.",
            pos = "noun", semanticGroup = "weather_l2_atmosphere", fillInBlankExclusions = listOf(37616L, 37617L, 37619L, 37620L),
            fillInBlankDistractors = listOf("wind", "snow", "frost", "fog", "ice", "thunder", "lightning", "sunshine", "sand", "dust", "smoke", "metal", "petrol", "coal", "gravel", "soot"),
            quizConflicts = listOf(37608L, 37617L)),

        WordEntity(id = 37619, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "whirlwind", transliteration = "[ˈwɜːrlˌwɪnd]", translation = "вихрь",
            definition = "A spinning column of air that sweeps up dust, leaves and small things.",
            definitionNative = "Вращающийся столб воздуха — поднимает пыль, листья и мелкие предметы.",
            example = "A small whirlwind spun round and round, lifting dry leaves off the ground.",
            exampleNative = "Маленький whirlwind кружился и кружился, поднимая с земли сухие листья.",
            pos = "noun", semanticGroup = "weather_l2_atmosphere", fillInBlankExclusions = listOf(37616L, 37617L, 37618L, 37620L),
            fillInBlankDistractors = listOf("raindrop", "cloudburst", "drizzle", "puddle", "snowdrift", "heatwave", "shower", "deluge", "rainbow", "sunbeam", "icicle", "sunset", "hailstone", "thunderclap", "drought", "frost", "moonbeam")),

        WordEntity(id = 37620, setId = 376, languagePair = "en-ru", rarity = "RARE",
            original = "whiteout", transliteration = "[ˈwaɪtˌaʊt]", translation = "белая мгла",
            definition = "A snowstorm so thick that ground and sky merge and you can see nothing.",
            definitionNative = "Такая густая метель, что земля сливается с небом и ничего не разглядеть.",
            example = "In the whiteout, the skiers could not see their own hands through the snow.",
            exampleNative = "В whiteout лыжники не видели сквозь снег собственных рук.",
            pos = "noun", semanticGroup = "weather_l2_atmosphere", fillInBlankExclusions = listOf(37606L, 37607L, 37609L, 37610L, 37616L, 37617L, 37618L, 37619L),
            fillInBlankDistractors = listOf("heatwave", "drizzle", "breeze", "drought", "thaw", "deluge", "cloudburst", "dampness", "sunshine", "rainbow", "sunrise", "sunset", "moonlight", "warmth", "forecast", "torrent", "thunderclap"),
            quizConflicts = listOf(37606L)),

        // ── weather_l2_meteo (5) ──────────────────────────────────────────

        WordEntity(id = 37621, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "forecaster", transliteration = "[ˈfɔrˌkæstər]", translation = "синоптик",
            definition = "The person on TV or radio who tells you what the weather will be.",
            definitionNative = "Человек на ТВ или радио, который рассказывает, какая ожидается погода.",
            example = "As a forecaster, she studies weather data and tells viewers if it will rain.",
            exampleNative = "Она работает forecaster: изучает данные о погоде и говорит зрителям, будет ли дождь.",
            pos = "noun", semanticGroup = "weather_l2_meteo", fillInBlankExclusions = listOf(37622L),
            fillInBlankDistractors = listOf("geologist", "biologist", "chemist", "chef", "gardener", "plumber", "dentist", "tailor", "goalkeeper", "librarian", "hairdresser", "referee", "butcher", "baker", "cashier", "waiter")),

        WordEntity(id = 37622, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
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
            pos = "adjective", semanticGroup = "weather_l2_meteo", fillInBlankExclusions = listOf(37601L, 37602L, 37603L, 37605L, 37613L, 37615L, 37624L, 37625L),
            quizConflicts = listOf(37613L, 37615L),
            fillInBlankDistractors = listOf("polar", "arctic", "wintry", "snowy", "icy", "frozen", "temperate", "chilly", "frosty", "nippy", "cool", "alpine", "glacial", "freezing", "brisk", "leaden")),

        WordEntity(id = 37624, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "temperate", transliteration = "[ˈtɛmpərɪt]", translation = "умеренный (о климате)",
            definition = "Mild — never very hot or very cold, with four clear seasons.",
            definitionNative = "Мягкий — без сильной жары и сильных морозов, с четырьмя ярко выраженными временами года.",
            example = "England has a temperate climate: summers are rarely very hot and winters are rarely very cold.",
            exampleNative = "В Англии temperate климат: летом редко бывает очень жарко, а зимой — очень холодно.",
            pos = "adjective", semanticGroup = "weather_l2_meteo", fillInBlankExclusions = listOf(37604L, 37613L, 37615L, 37623L, 37625L),
            quizConflicts = listOf(37611L),
            fillInBlankDistractors = listOf("tropical", "polar", "desert", "harsh", "sweltering", "freezing", "scorching", "snowy", "wintry", "torrid", "subtropical", "severe", "frozen", "boiling", "bitter", "hostile", "sultry")),

        WordEntity(id = 37625, setId = 376, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wintry", transliteration = "[ˈwɪntri]", translation = "зимний, морозный",
            definition = "Cold and grey, with frost on the ground and snow possible at any moment.",
            definitionNative = "Похожий на декабрь — холодный, серый и, может быть, со снегом в воздухе.",
            example = "Snow and ice covered the park on that wintry December morning.",
            exampleNative = "В то wintry декабрьское утро парк покрывали снег и лёд.",
            pos = "adjective", semanticGroup = "weather_l2_meteo", fillInBlankExclusions = listOf(37601L, 37602L, 37603L, 37604L, 37605L, 37612L, 37614L, 37623L, 37624L),
            quizConflicts = listOf(37601L, 37604L, 37605L, 37612L, 37614L),
            fillInBlankDistractors = listOf("balmy", "sweltering", "sultry", "tropical", "warm", "hot", "scorching", "humid", "muggy", "summery", "springlike", "stuffy", "boiling", "steamy", "torrid")),
    )
}
