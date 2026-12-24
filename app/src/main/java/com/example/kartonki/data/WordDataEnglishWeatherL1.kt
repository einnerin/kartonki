package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Погода и климат (L1, COMMON+UNCOMMON).
 *
 * Set 375: «Погода и климат» — основы.
 *          Базовая бытовая лексика про погоду: солнце, снег, дождь, мороз,
 *          гроза, прогноз и связанные ощущения.
 *
 * Тема «Погода и климат» — отдельная от старой темы «Природа и экология»
 * (set 21 «Погодные явления», sets 226/227 weather subgroups). Все 25 слов
 * этого сета не пересекаются с уже существующими английскими словами в базе
 * (проверено grep'ом по `original = "..."`). Cross-topic совпадения по смыслу
 * (например, COMMON sunny/cloudy в set 21) допустимы по политике дублей.
 *
 * Распределение редкости: 18 COMMON + 7 UNCOMMON — два смежных уровня (A1 + A2).
 *
 * SemanticGroups (5 × 5):
 *   weather_l1_sun       — sunshine, sunlight, sunrise, sunset, clear
 *   weather_l1_winter    — snowflake, snowfall, snowman, icicle, icy
 *   weather_l1_temp_feel — crisp, muggy, scorching, frosty, chill
 *   weather_l1_actions   — shine, melt, freeze, windy, rainy
 *   weather_l1_storms    — thunderstorm, snowstorm, rainfall, hurricane, raincoat
 *
 * Word IDs: setId × 100 + position (37501..37525).
 *
 * isFillInBlankSafe = false на всех словах. fillInBlankExclusions пустые —
 * заполнятся через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishWeatherL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 375,
            languagePair = "en-ru",
            orderIndex = 375,
            name = "Погода и климат",
            description = "Солнце, дождь, снег и базовая погода",
            topic = "Погода и климат",
            level = 1,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 375 — Погода и климат: основы (L1, COMMON+UNCOMMON)          ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── weather_l1_sun (5) ────────────────────────────────────────────

        WordEntity(id = 37501, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "sunshine", transliteration = "[ˈsənˌʃaɪn]", translation = "солнце, солнечная погода",
            definition = "Bright warm light coming from the sky on a clear day.",
            definitionNative = "Тёплое яркое сияние с неба в ясный день — без облаков.",
            example = "The cat is sleeping in the warm sunshine by the window.",
            exampleNative = "Кот спит у окна в тёплом sunshine.",
            pos = "noun", semanticGroup = "weather_l1_sun",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37502L, 37503L, 37504L),
            fillInBlankDistractors = listOf("fog", "snow", "ice", "frost", "hail", "thunder", "lightning", "rain", "wind", "storm", "moonlight", "rainbow", "smoke", "mud", "puddle", "river", "sky", "ceiling"),
            quizConflicts = listOf(37505L, 37516L, 37502L, 37503L)),

        WordEntity(id = 37502, setId = 375, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sunlight", transliteration = "[ˈsənˌlaɪt]", translation = "солнечный свет",
            definition = "Rays from our nearest star that reach the ground or come into a room.",
            definitionNative = "Лучи ближайшей к нам звезды — днём они падают на землю и в окна.",
            example = "Open the curtains and let some sunlight into this dark room.",
            exampleNative = "Раздвинь шторы и впусти в эту тёмную комнату немного sunlight.",
            pos = "noun", semanticGroup = "weather_l1_sun",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37501L, 37503L, 37504L),
            quizConflicts = listOf(37516L, 37501L, 37503L),
            fillInBlankDistractors = listOf("thunder", "rain", "snow", "darkness", "fog", "frost", "hail", "ice", "smoke", "sand", "petrol", "noise", "mud", "dust", "lightning", "gravity", "shade")),

        WordEntity(id = 37503, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "sunrise", transliteration = "[ˈsənˌraɪz]", translation = "восход",
            definition = "The moment in the morning when the sky first lights up.",
            definitionNative = "Раннее утро: небо светлеет, и над горизонтом появляется яркий диск.",
            example = "The sky gets light at sunrise, and a new day begins.",
            exampleNative = "Небо светлеет на sunrise, и начинается новый день.",
            pos = "noun", semanticGroup = "weather_l1_sun",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37501L, 37502L, 37504L, 37521L, 37522L, 37524L),
            quizConflicts = listOf(37501L, 37502L),
            fillInBlankDistractors = listOf("sunset", "dusk", "midnight", "night", "noon", "midday", "lunchtime", "teatime", "dinnertime", "bedtime", "playtime", "supper", "school", "work", "home", "university")),

        WordEntity(id = 37504, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "sunset", transliteration = "[ˈsənˌsɛt]", translation = "закат",
            definition = "The evening moment when the sky turns orange and the day ends.",
            definitionNative = "Вечер, когда небо становится оранжевым и дневное светило прячется.",
            example = "The evening sky turned orange and pink at sunset.",
            exampleNative = "Вечернее небо на sunset стало оранжевым и розовым.",
            pos = "noun", semanticGroup = "weather_l1_sun",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37501L, 37502L, 37503L),
            fillInBlankDistractors = listOf("sunrise", "dawn", "daybreak", "noon", "midday", "midnight", "lunchtime", "lunch", "breakfast", "playtime", "school", "work", "home", "university", "weekends", "parties", "church")),

        WordEntity(id = 37505, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "clear", transliteration = "[klɪr]", translation = "ясный",
            definition = "Without clouds and easy to see through — like a calm summer sky.",
            definitionNative = "Без облаков, насквозь прозрачный — как небо в спокойный летний день.",
            example = "The sky is clear today — there are no clouds at all.",
            exampleNative = "Небо сегодня clear — нет ни одного облака.",
            pos = "adjective", semanticGroup = "weather_l1_sun",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37510L, 37511L, 37512L, 37514L, 37519L),
            fillInBlankDistractors = listOf("cloudy", "grey", "stormy", "rainy", "snowy", "foggy", "misty", "wet", "heavy", "low", "dirty", "thick", "busy", "noisy", "crowded", "narrow", "soft", "rough"),
            quizConflicts = listOf(37501L, 37511L)),

        // ── weather_l1_winter (5) ─────────────────────────────────────────

        WordEntity(id = 37506, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "snowflake", transliteration = "[ˈsnoʊˌfleɪk]", translation = "снежинка",
            definition = "One tiny soft white star of frozen water that floats down.",
            definitionNative = "Маленькая мягкая белая звёздочка из замёрзшей воды, плавно падает с неба.",
            example = "Look, a white snowflake is melting on my glove!",
            exampleNative = "Смотри, у меня на перчатке тает белая snowflake!",
            pos = "noun", semanticGroup = "weather_l1_winter",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37507L, 37508L, 37509L),
            quizConflicts = listOf(37522L, 37507L),
            fillInBlankDistractors = listOf("raindrop", "rainbow", "cloud", "puddle", "storm", "star", "moon", "feather", "leaf", "petal", "butterfly", "moth", "button", "ribbon", "pebble", "badge", "thread")),

        WordEntity(id = 37507, setId = 375, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "snowfall", transliteration = "[ˈsnoʊˌfɔl]", translation = "снегопад",
            definition = "A long quiet time when white flakes keep coming down from the sky.",
            definitionNative = "Долгое тихое время, когда белые хлопья без конца сыплются с неба.",
            example = "The heavy snowfall covered the village in white overnight.",
            exampleNative = "Сильный snowfall за ночь укрыл деревню белым покрывалом.",
            pos = "noun", semanticGroup = "weather_l1_winter",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37506L, 37508L, 37509L, 37522L),
            fillInBlankDistractors = listOf("rainfall", "downpour", "thunderstorm", "hurricane", "gale", "thunder", "lightning", "flood", "heatwave", "drought", "sunshine", "sunlight", "breeze", "rainbow", "earthquake", "heat", "tide", "traffic"),
            quizConflicts = listOf(37522L, 37523L, 37506L)),

        WordEntity(id = 37508, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "snowman", transliteration = "[ˈsnoʊˌmæn]", translation = "снеговик",
            definition = "A funny figure that kids build out of three big white balls in winter.",
            definitionNative = "Весёлая фигура, которую дети лепят зимой из трёх больших белых шаров.",
            example = "The kids built a snowman with a carrot for a nose.",
            exampleNative = "Дети слепили snowman с морковкой вместо носа.",
            pos = "noun", semanticGroup = "weather_l1_winter",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37506L, 37507L, 37509L),
            fillInBlankDistractors = listOf("sandcastle", "snowball", "snowdrift", "castle", "tower", "treehouse", "house", "hut", "tent", "boat", "raft", "bridge", "wall", "fence", "bonfire", "kite", "nest", "garage")),

        WordEntity(id = 37509, setId = 375, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "icicle", transliteration = "[ˈaɪsɪkəl]", translation = "сосулька",
            definition = "A long pointed piece of frozen water hanging from a roof in winter.",
            definitionNative = "Длинный острый кусок льда, который зимой свисает с крыши.",
            example = "Be careful: a sharp icicle is hanging from the roof, and it's melting.",
            exampleNative = "Осторожно: с крыши свисает острая icicle, и она тает.",
            pos = "noun", semanticGroup = "weather_l1_winter",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37506L, 37507L, 37508L),
            fillInBlankDistractors = listOf("snowflake", "raindrop", "snowball", "hailstone", "snowman", "snowdrift", "puddle", "cloud", "rainbow", "breeze", "flag", "lamp", "lantern", "curtain", "blanket", "bell", "ladder", "basket")),

        WordEntity(id = 37510, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "icy", transliteration = "[ˈaɪsi]", translation = "обледенелый, ледяной",
            definition = "Covered with a thin slippery layer of frozen water.",
            definitionNative = "Покрытый тонким скользким слоем замёрзшей воды.",
            example = "Don't slip — the steps are very icy this morning!",
            exampleNative = "Не поскользнись — ступеньки сегодня утром очень icy!",
            pos = "adjective", semanticGroup = "weather_l1_winter",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37514L),
            fillInBlankDistractors = listOf("dry", "warm", "hot", "sunny", "cloudy", "rainy", "stormy", "clean", "soft", "flat", "wide", "low", "quiet", "loud", "empty", "safe", "modern", "comfortable"),
            quizConflicts = listOf(37514L, 37515L, 37518L)),

        // ── weather_l1_temp_feel (5) ──────────────────────────────────────

        WordEntity(id = 37511, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "crisp", transliteration = "[krɪsp]", translation = "свежий, бодрящий (о воздухе)",
            definition = "About air: cool, fresh and pleasant — like a bright autumn morning.",
            definitionNative = "Прохладный, чистый и приятный — как ясным осенним утром.",
            example = "The autumn air was cool and crisp, and we walked quickly.",
            exampleNative = "Осенний воздух был прохладным и crisp, и мы шли быстро.",
            pos = "adjective", semanticGroup = "weather_l1_temp_feel",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37505L, 37510L, 37512L, 37513L, 37514L),
            fillInBlankDistractors = listOf("muggy", "scorching", "boiling", "hot", "sticky", "stuffy", "tropical", "sweaty", "sunny", "cloudy", "crowded", "loud", "narrow", "steep", "round", "sleepy", "tired"),
            quizConflicts = listOf(37505L, 37514L, 37515L)),

        WordEntity(id = 37512, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "muggy", transliteration = "[ˈməɡi]", translation = "душный и влажный",
            definition = "Warm and damp in a way that makes it hard to breathe.",
            definitionNative = "Тёплый и сырой — кожа становится липкой, и хочется открыть окно.",
            example = "The night was hot and muggy, and our clothes felt wet.",
            exampleNative = "Ночь была жаркой и muggy, и одежда казалась мокрой.",
            pos = "adjective", semanticGroup = "weather_l1_temp_feel",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37510L, 37511L, 37513L, 37514L, 37519L, 37520L),
            fillInBlankDistractors = listOf("crisp", "frosty", "icy", "snowy", "chilly", "freezing", "cold", "cool", "fresh", "frozen", "wintry", "bitter", "steep", "narrow", "shallow", "round", "square", "polite"),
            quizConflicts = listOf(37513L)),

        WordEntity(id = 37513, setId = 375, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "scorching", transliteration = "[ˈskɔrʧɪŋ]", translation = "палящий, обжигающе жаркий",
            definition = "Burning hot — so warm that the road feels like an oven.",
            definitionNative = "Раскалённый до боли — настолько, что асфальт кажется горящей плитой.",
            example = "At forty degrees, it was another scorching afternoon in the desert.",
            exampleNative = "При сорока градусах это был ещё один scorching день в пустыне.",
            pos = "adjective", semanticGroup = "weather_l1_temp_feel",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37511L, 37512L, 37514L),
            fillInBlankDistractors = listOf("frosty", "freezing", "chilly", "cool", "cold", "crisp", "snowy", "icy", "frozen", "wintry", "polar", "mild", "foggy", "misty", "rainy", "drizzly", "damp"),
            quizConflicts = listOf(37512L)),

        WordEntity(id = 37514, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "frosty", transliteration = "[ˈfrɔsti]", translation = "морозный",
            definition = "Very cold — when grass and roofs turn white before sunrise.",
            definitionNative = "Очень холодный — когда трава и крыши до рассвета покрываются белым налётом.",
            example = "On frosty mornings Dad scrapes ice off the car windows.",
            exampleNative = "В frosty утро папа соскребает лёд со стёкол машины.",
            pos = "adjective", semanticGroup = "weather_l1_temp_feel",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37505L, 37510L, 37511L, 37512L, 37513L, 37519L, 37520L),
            quizConflicts = listOf(37515L, 37518L, 37510L, 37511L),
            fillInBlankDistractors = listOf("warm", "hot", "mild", "muggy", "scorching", "boiling", "sweltering", "humid", "sticky", "stuffy", "tropical", "balmy", "sultry", "sizzling", "summery", "baking")),

        WordEntity(id = 37515, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "chill", transliteration = "[ʧɪl]", translation = "холодок, прохлада",
            definition = "A light unpleasant cold in the air — enough for a jacket.",
            definitionNative = "Лёгкая неприятная свежесть в воздухе — без куртки уже зябко.",
            example = "She felt a sudden chill and put on a warm jumper.",
            exampleNative = "Она почувствовала внезапный chill и надела тёплый джемпер.",
            pos = "noun", semanticGroup = "weather_l1_temp_feel",
            isFillInBlankSafe = true,
            fillInBlankDistractors = listOf("heatwave", "rainbow", "sunset", "sunrise", "cloud", "puddle", "summer", "moon", "snowman", "holiday", "colour", "song", "story", "picture", "view", "joke", "question", "answer"),
            quizConflicts = listOf(37514L, 37510L, 37511L)),

        // ── weather_l1_actions (5) ────────────────────────────────────────

        WordEntity(id = 37516, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "shine", transliteration = "[ʃaɪn]", translation = "светить, сиять",
            definition = "Give off bright light — like the sun, a star or a lamp.",
            definitionNative = "Испускать яркие лучи — как это делают звёзды или лампа.",
            example = "In summer the stars shine above our tent all night.",
            exampleNative = "Летом звёзды всю ночь shine над нашей палаткой.",
            pos = "verb", semanticGroup = "weather_l1_actions",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37517L, 37518L),
            fillInBlankDistractors = listOf("melt", "freeze", "rain", "snow", "blow", "drip", "ring", "sing", "run", "sleep", "drink", "jump", "cook", "swim", "shout", "walk", "laugh"),
            quizConflicts = listOf(37501L, 37502L)),

        WordEntity(id = 37517, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "melt", transliteration = "[mɛlt]", translation = "таять",
            definition = "Turn from solid to liquid because of warmth — like ice or butter.",
            definitionNative = "Превращаться из твёрдого в жидкое от тепла — как лёд или масло на сковородке.",
            example = "Ice cream will melt quickly in the hot sun.",
            exampleNative = "На жарком солнце мороженое будет быстро melt.",
            pos = "verb", semanticGroup = "weather_l1_actions",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37516L, 37518L),
            fillInBlankDistractors = listOf("freeze", "harden", "shine", "snow", "rain", "blow", "grow", "fly", "swim", "sing", "walk", "jump", "sleep", "laugh", "smile", "dance", "bark", "cough")),

        WordEntity(id = 37518, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "freeze", transliteration = "[friz]", translation = "замерзать",
            definition = "Turn into ice when the temperature drops below zero degrees.",
            definitionNative = "Превращаться в лёд, когда температура опускается ниже нуля градусов.",
            example = "In winter, lakes freeze and people skate on them.",
            exampleNative = "Зимой озёра freeze, и люди катаются по ним на коньках.",
            pos = "verb", semanticGroup = "weather_l1_actions",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37516L, 37517L),
            fillInBlankDistractors = listOf("melt", "boil", "shine", "rain", "snow", "blow", "burn", "fall", "fly", "swim", "run", "jump", "sing", "dance", "ring", "cook", "shout"),
            quizConflicts = listOf(37514L, 37510L)),

        WordEntity(id = 37519, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "windy", transliteration = "[ˈwɪndi]", translation = "ветреный",
            definition = "With lots of moving air — when leaves and hats fly around.",
            definitionNative = "С сильным потоком воздуха — когда листья и шапки разлетаются.",
            example = "It's so windy today that my hat flew away!",
            exampleNative = "Сегодня так windy, что у меня улетела шляпа!",
            pos = "adjective", semanticGroup = "weather_l1_actions",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37510L, 37512L, 37513L, 37514L, 37520L),
            fillInBlankDistractors = listOf("sunny", "cloudy", "foggy", "frosty", "snowy", "muggy", "clear", "calm", "mild", "warm", "hot", "dry", "quiet", "dark", "late", "early", "boring", "easy"),
            quizConflicts = listOf(37522L, 37524L)),

        WordEntity(id = 37520, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "rainy", transliteration = "[ˈreɪni]", translation = "дождливый",
            definition = "With water falling from the clouds for a long time.",
            definitionNative = "Такой, что из туч долго льётся вода и без зонта не выйти.",
            example = "Take your umbrella — it's going to be a rainy day.",
            exampleNative = "Возьми зонт — день будет rainy.",
            pos = "adjective", semanticGroup = "weather_l1_actions",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37510L, 37512L, 37514L, 37519L),
            fillInBlankDistractors = listOf("sunny", "dry", "clear", "warm", "frosty", "windy", "foggy", "crisp", "mild", "bright", "lovely", "lucky", "quiet", "busy", "lazy", "perfect", "boring", "special"),
            quizConflicts = listOf(37521L, 37523L)),

        // ── weather_l1_storms (5) ─────────────────────────────────────────

        WordEntity(id = 37521, setId = 375, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "thunderstorm", transliteration = "[ˈθəndərˌstɔrm]", translation = "гроза",
            definition = "Bad weather with loud rumbles, bright flashes and heavy water from the sky.",
            definitionNative = "Ненастье с громкими раскатами, яркими вспышками и сильным потоком воды с неба.",
            example = "The thunderstorm began with a bright flash of lightning and a loud boom.",
            exampleNative = "С яркой вспышки молнии и громкого раската грома началась thunderstorm.",
            pos = "noun", semanticGroup = "weather_l1_storms",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37522L, 37523L, 37524L, 37525L),
            fillInBlankDistractors = listOf("snowfall", "drizzle", "breeze", "fog", "mist", "frost", "drought", "heatwave", "flood", "thaw", "chill", "sunshine", "sunrise", "sunset", "rainbow", "lesson", "breakfast", "interview"),
            quizConflicts = listOf(37520L, 37522L, 37523L, 37524L)),

        WordEntity(id = 37522, setId = 375, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "snowstorm", transliteration = "[ˈsnoʊˌstɔrm]", translation = "метель, снежная буря",
            definition = "A wild winter wind that throws white flakes in every direction.",
            definitionNative = "Дикий зимний ветер, который швыряет белые хлопья во все стороны.",
            example = "Huge white drifts covered the cars after the snowstorm.",
            exampleNative = "После snowstorm машины накрыло огромными белыми сугробами.",
            pos = "noun", semanticGroup = "weather_l1_storms",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37507L, 37521L, 37523L, 37524L, 37525L),
            fillInBlankDistractors = listOf("thunderstorm", "rainstorm", "hurricane", "downpour", "drizzle", "shower", "flood", "heatwave", "drought", "rainbow", "sunset", "sunrise", "earthquake", "wedding", "picnic", "parade", "football match"),
            quizConflicts = listOf(37506L, 37507L, 37519L, 37521L, 37523L, 37524L)),

        WordEntity(id = 37523, setId = 375, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "rainfall", transliteration = "[ˈreɪnˌfɔl]", translation = "осадки (дождь)",
            definition = "The amount of water that drops from the sky over an area.",
            definitionNative = "Количество воды, что выпадает с неба на какой-то участок земли.",
            example = "The river flooded after a week of heavy rainfall.",
            exampleNative = "Река вышла из берегов после недели обильных rainfall.",
            pos = "noun", semanticGroup = "weather_l1_storms",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37507L, 37521L, 37522L, 37524L, 37525L),
            quizConflicts = listOf(37520L, 37521L, 37522L, 37507L),
            fillInBlankDistractors = listOf("sunshine", "sunlight", "heat", "frost", "fog", "mist", "drought", "wind", "lightning", "smoke", "dust", "darkness", "traffic", "training", "homework", "housework", "work")),

        WordEntity(id = 37524, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "hurricane", transliteration = "[ˈhərəˌkeɪn]", translation = "ураган",
            definition = "A huge dangerous wind that spins and tears off roofs and trees.",
            definitionNative = "Огромный опасный вихрь — крутится и срывает крыши и деревья на своём пути.",
            example = "The hurricane tore the roofs off houses along the coast.",
            exampleNative = "На побережье hurricane сорвал с домов крыши.",
            pos = "noun", semanticGroup = "weather_l1_storms",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37521L, 37522L, 37523L, 37525L),
            fillInBlankDistractors = listOf("breeze", "drizzle", "fog", "mist", "frost", "snowfall", "sunshine", "rainbow", "shower", "rain", "thunder", "cloud", "heat", "chill", "thaw", "sunrise", "sunset", "snowflake"),
            quizConflicts = listOf(37521L, 37522L, 37519L)),

        WordEntity(id = 37525, setId = 375, languagePair = "en-ru", rarity = "COMMON",
            original = "raincoat", transliteration = "[ˈreɪnˌkoʊt]", translation = "плащ-дождевик",
            definition = "A long jacket of waterproof cloth that keeps you dry outside.",
            definitionNative = "Длинная куртка из непромокаемой ткани — в ней не намокаешь под ливнем.",
            example = "It's pouring — put on your raincoat and rubber boots.",
            exampleNative = "Льёт как из ведра — надень raincoat и резиновые сапоги.",
            pos = "noun", semanticGroup = "weather_l1_storms",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(37521L, 37522L, 37523L, 37524L),
            fillInBlankDistractors = listOf("swimsuit", "bikini", "sunglasses", "pyjamas", "nightdress", "sandals", "slippers", "shorts", "T-shirt", "shirt", "dress", "apron", "tie", "belt", "watch", "necklace", "ring", "earrings")),
    )
}
