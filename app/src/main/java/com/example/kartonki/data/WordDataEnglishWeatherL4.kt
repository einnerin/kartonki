package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Погода и климат (L4, RARE+EPIC).
 *
 * Set 378: «Погода и климат» — профессиональный.
 *          Атмосферная физика, слои атмосферы, мезомасштабные системы,
 *          научные параметры (vorticity, albedo, dewpoint), оптические
 *          явления (parhelion) — лексика уровня B2-C1, какой пользуются
 *          синоптики, физики атмосферы и продвинутые любители погоды.
 *
 * Тема «Погода и климат» — продолжение L1 (set 375), L2 (set 376), L3 (set 377).
 * Все 25 слов проверены на отсутствие в наборах 21, 226, 227, 248, 375, 376, 377
 * и других файлах WordData*.kt (grep по `original = "..."`). В частности обойдены
 * troposphere, isobar, isotherm, anemometer, hygrometer, derecho, virga, sublimation,
 * meteorology, anticyclone, microburst, vortex, thermocline, cyclogenesis — все они
 * уже есть в существующих наборах.
 *
 * Распределение редкости: 17 EPIC + 8 RARE — два смежных уровня (B2 + C1).
 *
 * SemanticGroups (5 × 5):
 *   weather_l4_atmosphere_layers — stratosphere, mesosphere, thermosphere, ionosphere, tropopause
 *   weather_l4_cloud_types       — cumulonimbus, mammatus, lenticular, stratus, cirrus
 *   weather_l4_severe_systems    — supercell, mesocyclone, occlusion, microclimate, downdraft
 *   weather_l4_meteo_metrics     — vorticity, isohyet, insolation, dewpoint, albedo
 *   weather_l4_processes_optics  — ablation, parhelion, advection, graupel, convection
 *
 * Word IDs: setId × 100 + position (37801..37825).
 *
 * fillInBlankExclusions / isFillInBlankSafe — не выставлены здесь (defaults в
 * WordEntity). FILL_IN_BLANK pipeline инжектит их централизованно после wave;
 * если поставить их заранее, pipeline пропустит запись (известный баг).
 */
object WordDataEnglishWeatherL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 378,
            languagePair = "en-ru",
            orderIndex = 378,
            name = "Погода и климат",
            description = "Атмосферная физика и научная метеорология",
            topic = "Погода и климат",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 378 — Погода и климат: профессиональный (L4, RARE+EPIC)      ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── weather_l4_atmosphere_layers (5) ──────────────────────────────

        WordEntity(id = 37801, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "stratosphere", transliteration = "[ˈstrætəˌsfɪr]", translation = "стратосфера",
            definition = "The second layer of air above the ground — calm, dry and home to the ozone shield.",
            definitionNative = "Второй от земли слой воздуха — спокойный и сухой, в нём держится озоновый щит.",
            example = "The ozone layer, which shields us from ultraviolet light, lies mostly in the stratosphere.",
            exampleNative = "Озоновый слой, который защищает нас от ультрафиолета, находится в основном в stratosphere.",
            pos = "noun", semanticGroup = "weather_l4_atmosphere_layers", fillInBlankExclusions = listOf(37802L, 37803L, 37804L, 37805L),
            fillInBlankDistractors = listOf("troposphere", "mesosphere", "thermosphere", "exosphere", "ionosphere", "magnetosphere", "tropopause", "mesopause", "lithosphere", "hydrosphere", "asthenosphere", "cryosphere", "mantle", "crust", "seabed", "permafrost", "soil"),
            quizConflicts = listOf(37805L)),

        WordEntity(id = 37802, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "mesosphere", transliteration = "[ˈmɛzəˌsfɪr]", translation = "мезосфера",
            definition = "A cold layer of air high above the ozone, where most meteors burn up as bright streaks.",
            definitionNative = "Холодный слой воздуха высоко над озоновым щитом, где сгорает большинство метеоров.",
            example = "Most meteors burn up in the mesosphere, the layer just above the stratosphere.",
            exampleNative = "Большинство метеоров сгорает в mesosphere — слое прямо над стратосферой.",
            pos = "noun", semanticGroup = "weather_l4_atmosphere_layers", fillInBlankExclusions = listOf(37801L, 37803L, 37804L, 37805L),
            fillInBlankDistractors = listOf("troposphere", "thermosphere", "exosphere", "magnetosphere", "tropopause", "ozone layer", "jet stream", "biosphere", "lithosphere", "hydrosphere", "asthenosphere", "cryosphere", "mantle", "crust", "seabed", "thermocline"),
            quizConflicts = listOf(37804L)),

        WordEntity(id = 37803, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "thermosphere", transliteration = "[ˈθɜːrməˌsfɪr]", translation = "термосфера",
            definition = "A very hot upper layer where the sun heats thin gas to over a thousand degrees.",
            definitionNative = "Очень горячий верхний слой, где солнце нагревает разреженный газ более чем до тысячи градусов.",
            example = "The International Space Station orbits far above the stratosphere, in the hot, thin thermosphere.",
            exampleNative = "Международная космическая станция летает намного выше стратосферы, в горячей разреженной thermosphere.",
            pos = "noun", semanticGroup = "weather_l4_atmosphere_layers", fillInBlankExclusions = listOf(37801L, 37802L, 37804L, 37805L),
            fillInBlankDistractors = listOf("troposphere", "mesosphere", "tropopause", "mesopause", "ozone layer", "jet stream", "biosphere", "lithosphere", "hydrosphere", "asthenosphere", "cryosphere", "mantle", "crust", "seabed", "thermocline", "permafrost"),
            quizConflicts = listOf(37804L)),

        WordEntity(id = 37804, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "ionosphere", transliteration = "[aɪˈɑnəˌsfɪr]", translation = "ионосфера",
            definition = "An electrified high zone of air that reflects radio signals back to Earth.",
            definitionNative = "Наэлектризованная высокая область воздуха, что отражает радиосигналы обратно к Земле.",
            example = "Short-wave radio signals travel round the globe by bouncing off the ionosphere.",
            exampleNative = "Коротковолновые радиосигналы огибают земной шар, отражаясь от ionosphere.",
            pos = "noun", semanticGroup = "weather_l4_atmosphere_layers", fillInBlankExclusions = listOf(37801L, 37802L, 37803L, 37805L),
            fillInBlankDistractors = listOf("troposphere", "stratosphere", "mesosphere", "exosphere", "tropopause", "ozone layer", "jet stream", "trade winds", "lithosphere", "biosphere", "asthenosphere", "cryosphere", "equator", "mantle", "permafrost", "seabed", "horizon"),
            quizConflicts = listOf(37802L, 37803L)),

        WordEntity(id = 37805, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "tropopause", transliteration = "[ˈtroʊpəˌpɔːz]", translation = "тропопауза",
            definition = "The thin border that separates the weather layer from the calm one above.",
            definitionNative = "Тонкая граница, что отделяет слой погоды от спокойного слоя над ним.",
            example = "The top of a thundercloud spreads out like an anvil when it hits the tropopause.",
            exampleNative = "Вершина грозового облака расплывается, как наковальня, когда упирается в tropopause.",
            pos = "noun", semanticGroup = "weather_l4_atmosphere_layers", fillInBlankExclusions = listOf(37801L, 37802L, 37803L, 37804L),
            fillInBlankDistractors = listOf("ionosphere", "mesosphere", "thermosphere", "exosphere", "magnetosphere", "mesopause", "thermocline", "lithosphere", "hydrosphere", "biosphere", "cryosphere", "asthenosphere", "mantle", "crust", "permafrost", "seabed", "water table"),
            quizConflicts = listOf(37801L)),

        // ── weather_l4_cloud_types (5) ────────────────────────────────────

        WordEntity(id = 37806, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "cumulonimbus", transliteration = "[ˌkjuːmjələˈnɪmbəs]", translation = "кучево-дождевое облако",
            definition = "A towering thunder cloud with an anvil-shaped top that brings hail and lightning.",
            definitionNative = "Огромная, как башня, грозовая туча с вершиной-наковальней — приносит град и молнии.",
            example = "Lightning flashed and hail fell from the huge cumulonimbus with its flat, anvil-shaped top.",
            exampleNative = "В огромном cumulonimbus с плоской вершиной в форме наковальни сверкали молнии, и из него сыпался град.",
            pos = "noun", semanticGroup = "weather_l4_cloud_types", fillInBlankExclusions = listOf(37807L, 37809L, 37810L, 37811L, 37812L),
            fillInBlankDistractors = listOf("cirrus", "stratus", "altostratus", "cirrostratus", "cirrocumulus", "altocumulus", "stratocumulus", "nimbostratus", "fog bank", "sea mist", "contrail", "rainbow", "heat haze", "snowdrift", "glacier", "iceberg"),
            quizConflicts = listOf(37811L, 37807L)),

        WordEntity(id = 37807, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "mammatus", transliteration = "[məˈmeɪtəs]", translation = "вымеобразные облака",
            definition = "Strange round pouches that hang under the bottom of a thunder cloud.",
            definitionNative = "Странные круглые мешочки, что свисают из-под брюха грозовой тучи.",
            example = "After the storm, strange mammatus hung like round pouches from the underside of the cloud.",
            exampleNative = "После грозы странные mammatus свисали, как круглые мешочки, с нижней стороны тучи.",
            pos = "noun", semanticGroup = "weather_l4_cloud_types", fillInBlankExclusions = listOf(37806L, 37808L, 37809L, 37810L),
            fillInBlankDistractors = listOf("cirrus", "stratus", "cirrostratus", "nimbostratus", "altostratus", "contrails", "lightning", "thunder", "fog", "mist", "drizzle", "hail", "sleet", "smog", "sunshine", "snowflakes"),
            quizConflicts = listOf(37806L)),

        WordEntity(id = 37808, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "lenticular", transliteration = "[lɛnˈtɪkjələr]", translation = "линзовидный, чечевицеобразный",
            definition = "Shaped like a smooth flying saucer — said of strange clouds over mountains.",
            definitionNative = "В форме гладкой летающей тарелки — о странных облаках над горами.",
            example = "The lenticular cloud over the peak was shaped like a smooth flying saucer.",
            exampleNative = "По форме lenticular облако над вершиной напоминало гладкую летающую тарелку.",
            pos = "adjective", semanticGroup = "weather_l4_cloud_types", fillInBlankExclusions = listOf(37806L, 37807L, 37809L, 37810L),
            fillInBlankDistractors = listOf("funnel-shaped", "anvil-shaped", "mushroom-shaped", "column-shaped", "ragged", "tattered", "scattered", "shapeless", "jagged", "spiky", "lumpy", "angular", "zigzag", "cube-shaped", "crescent-shaped", "heart-shaped")),

        WordEntity(id = 37809, setId = 378, languagePair = "en-ru", rarity = "RARE",
            original = "stratus", transliteration = "[ˈstreɪtəs]", translation = "слоистые облака",
            definition = "A flat grey blanket of cloud that hangs low and brings drizzle.",
            definitionNative = "Плоское серое одеяло низко над землёй — закрывает всё небо и сеет морось.",
            example = "Low grey stratus lay over the city like a flat blanket, and it drizzled all day.",
            exampleNative = "Низкие серые stratus лежали над городом, как плоское одеяло, и весь день моросило.",
            pos = "noun", semanticGroup = "weather_l4_cloud_types", fillInBlankExclusions = listOf(37806L, 37807L, 37810L),
            fillInBlankDistractors = listOf("cirrus", "cirrostratus", "cirrocumulus", "cumulonimbus", "mammatus", "contrails", "lightning", "thunder", "sunshine", "rainbows", "sandstorms", "sunbeams", "moonlight", "starlight", "icicles", "lava")),

        WordEntity(id = 37810, setId = 378, languagePair = "en-ru", rarity = "RARE",
            original = "cirrus", transliteration = "[ˈsɪrəs]", translation = "перистые облака",
            definition = "Thin wispy strands of ice crystals very high in a clear blue sky.",
            definitionNative = "Тонкие пряди из ледяных кристаллов очень высоко в ясном голубом небе.",
            example = "High above us, thin cirrus made of ice crystals streaked the blue sky like feathers.",
            exampleNative = "Высоко над нами тонкие cirrus из ледяных кристаллов, словно перья, расчертили голубое небо.",
            pos = "noun", semanticGroup = "weather_l4_cloud_types", fillInBlankExclusions = listOf(37806L, 37807L, 37808L, 37809L),
            fillInBlankDistractors = listOf("stratus", "nimbostratus", "stratocumulus", "cumulonimbus", "mammatus", "fog", "mist", "smog", "drizzle", "thunder", "rainbows", "dew", "puddles", "dust", "soot", "mud", "lava")),

        // ── weather_l4_severe_systems (5) ─────────────────────────────────

        WordEntity(id = 37811, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "supercell", transliteration = "[ˈsuːpərˌsɛl]", translation = "суперъячейка",
            definition = "A long-lived rotating thunderstorm that can spin off the worst tornadoes.",
            definitionNative = "Долгоживущая вращающаяся гроза — порождает самые страшные торнадо.",
            example = "The supercell rotated for hours and produced three destructive tornadoes.",
            exampleNative = "Эта supercell вращалась несколько часов и породила три разрушительных торнадо.",
            pos = "noun", semanticGroup = "weather_l4_severe_systems", fillInBlankExclusions = listOf(37806L, 37812L, 37813L, 37814L, 37815L),
            fillInBlankDistractors = listOf("snow flurry", "sea breeze", "heatwave", "cold snap", "fog bank", "jet stream", "monsoon", "trade wind", "microclimate", "ground frost", "rainbow", "contrail", "snowdrift", "sea mist", "drizzle", "glacier", "weather balloon"),
            quizConflicts = listOf(37812L, 37806L)),

        WordEntity(id = 37812, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "mesocyclone", transliteration = "[ˌmɛzoʊˈsaɪˌkloʊn]", translation = "мезоциклон",
            definition = "A rotating column of rising air inside a severe storm — tornadoes are often born from it.",
            definitionNative = "Вращающийся столб поднимающегося воздуха внутри сильной грозы — из него часто рождаются торнадо.",
            example = "Inside the supercell, radar showed a rotating mesocyclone, a sign that a tornado might form.",
            exampleNative = "Внутри суперъячейки радар показал вращающийся mesocyclone — признак того, что может возникнуть торнадо.",
            pos = "noun", semanticGroup = "weather_l4_severe_systems", fillInBlankExclusions = listOf(37806L, 37811L, 37814L, 37815L),
            fillInBlankDistractors = listOf("cold front", "warm front", "jet stream", "sea breeze", "trade wind", "monsoon", "heatwave", "fog bank", "microclimate", "isobar", "rainbow", "contrail", "snowdrift", "rain shadow", "thermocline", "glacier", "sunspot", "ice age"),
            quizConflicts = listOf(37816L, 37825L, 37811L)),

        WordEntity(id = 37813, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "occlusion", transliteration = "[əˈkluːʒən]", translation = "окклюзия",
            definition = "The merging of fronts when a fast cold one overtakes a warm one and lifts it.",
            definitionNative = "Слияние фронтов: быстрый холодный догоняет тёплый и вытесняет тёплый воздух вверх.",
            example = "When the cold front caught up with the warm front, occlusion began and the cyclone weakened.",
            exampleNative = "Когда холодный фронт догнал тёплый, началась occlusion и циклон ослабел.",
            pos = "noun", semanticGroup = "weather_l4_severe_systems", fillInBlankExclusions = listOf(37811L, 37812L, 37814L, 37815L),
            fillInBlankDistractors = listOf("ablation", "glaciation", "erosion", "ionisation", "refraction", "sedimentation", "desertification", "crystallisation", "photosynthesis", "deforestation", "hibernation", "irrigation", "pollination", "germination", "fermentation", "corrosion", "combustion", "filtration")),

        WordEntity(id = 37814, setId = 378, languagePair = "en-ru", rarity = "RARE",
            original = "microclimate", transliteration = "[ˈmaɪkroʊˌklaɪmət]", translation = "микроклимат",
            definition = "The unique weather of a small spot — like a sheltered courtyard or hillside.",
            definitionNative = "Своя особая погода на маленьком пятачке — во внутреннем дворике или на склоне холма.",
            example = "Sheltered by high walls, the garden has its own warm microclimate where lemons ripen.",
            exampleNative = "Под защитой высоких стен в саду свой тёплый microclimate, где зреют лимоны.",
            pos = "noun", semanticGroup = "weather_l4_severe_systems", fillInBlankExclusions = listOf(37811L, 37812L, 37813L, 37815L),
            fillInBlankDistractors = listOf("stratosphere", "ionosphere", "tropopause", "monsoon", "jet stream", "trade wind", "cyclone", "cold front", "hurricane", "blizzard", "hailstorm", "sandstorm", "rainbow", "permafrost", "snowdrift", "glacier", "iceberg")),

        WordEntity(id = 37815, setId = 378, languagePair = "en-ru", rarity = "RARE",
            original = "downdraught", transliteration = "[ˈdaʊnˌdræft]", translation = "нисходящий поток",
            definition = "A column of cool air sinking fast out of a cloud during a storm.",
            definitionNative = "Столб прохладного воздуха, что быстро падает вниз из облака во время грозы.",
            example = "The plane lost height suddenly when it flew into a strong downdraught below the storm cloud.",
            exampleNative = "Самолёт внезапно потерял высоту, когда влетел в сильный downdraught под грозовым облаком.",
            pos = "noun", semanticGroup = "weather_l4_severe_systems", fillInBlankExclusions = listOf(37811L, 37812L, 37813L, 37814L),
            fillInBlankDistractors = listOf("heatwave", "cold snap", "sunbeam", "rainbow", "isobar", "snowdrift", "sea current", "riptide", "undertow", "whirlpool", "tidal wave", "high tide", "aftershock", "earthquake", "echo", "radio signal")),

        // ── weather_l4_meteo_metrics (5) ──────────────────────────────────

        WordEntity(id = 37816, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "vorticity", transliteration = "[vɔrˈtɪsəti]", translation = "завихрённость",
            definition = "A measure of how strongly air spins around a vertical axis at one spot.",
            definitionNative = "Мера того, как сильно воздух крутится вокруг вертикальной оси в одной точке.",
            example = "The faster air spins around a point, the greater its vorticity.",
            exampleNative = "Чем быстрее воздух вращается вокруг точки, тем больше его vorticity.",
            pos = "noun", semanticGroup = "weather_l4_meteo_metrics", fillInBlankExclusions = listOf(37817L, 37818L, 37819L, 37820L, 37823L, 37825L),
            fillInBlankDistractors = listOf("humidity", "albedo", "density", "altitude", "visibility", "buoyancy", "insolation", "salinity", "transparency", "acidity", "latitude", "longitude", "viscosity", "conductivity", "radioactivity", "elasticity"),
            quizConflicts = listOf(37812L)),

        WordEntity(id = 37817, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "isohyet", transliteration = "[ˌaɪsoʊˈhaɪət]", translation = "изогиета",
            definition = "A line on a map joining places that get the same amount of rain.",
            definitionNative = "Линия на карте, соединяющая места, где выпадает одинаковое количество осадков.",
            example = "Each isohyet on the map joins places with the same amount of rainfall.",
            exampleNative = "Каждая isohyet на карте соединяет места с одинаковым количеством осадков.",
            pos = "noun", semanticGroup = "weather_l4_meteo_metrics", fillInBlankExclusions = listOf(37816L, 37818L, 37819L, 37820L),
            fillInBlankDistractors = listOf("isobar", "isotherm", "isobath", "isotach", "weather front", "meridian", "parallel", "grid line", "time zone", "coastline", "border", "motorway", "railway", "footpath", "trade route")),

        WordEntity(id = 37818, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "insolation", transliteration = "[ˌɪnsəˈleɪʃən]", translation = "инсоляция",
            definition = "The amount of the sun's energy that reaches a piece of ground in a given time.",
            definitionNative = "Количество солнечной энергии, что попадает на участок земли за отрезок времени.",
            example = "Solar panels produce a lot of power in deserts, where insolation is high nearly all year.",
            exampleNative = "Солнечные панели дают много энергии в пустынях, где insolation высока почти круглый год.",
            pos = "noun", semanticGroup = "weather_l4_meteo_metrics", fillInBlankExclusions = listOf(37816L, 37817L, 37819L, 37820L),
            fillInBlankDistractors = listOf("rainfall", "humidity", "precipitation", "snowfall", "cloud cover", "vorticity", "soil moisture", "sea level", "biodiversity", "population density", "crop yield", "forest cover", "snow cover", "soil fertility", "plant growth", "runoff")),

        WordEntity(id = 37819, setId = 378, languagePair = "en-ru", rarity = "RARE",
            original = "dew point", transliteration = "[ˈduːˌpɔɪnt]", translation = "точка росы",
            definition = "The temperature to which damp air must cool for water drops to form.",
            definitionNative = "Температура, до которой нужно остудить влажный воздух, чтобы выпали капли воды.",
            example = "The damp air cooled to its dew point, and tiny drops appeared on the grass.",
            exampleNative = "Влажный воздух остыл до своей dew point, и на траве появились крошечные капли.",
            pos = "noun", semanticGroup = "weather_l4_meteo_metrics", fillInBlankExclusions = listOf(37816L, 37817L, 37818L, 37820L),
            fillInBlankDistractors = listOf("boiling point", "melting point", "flash point", "ignition point", "albedo", "vorticity", "insolation", "microclimate", "tropopause", "altitude", "latitude", "breaking point", "focal point", "tipping point", "turning point", "vanishing point", "selling point")),

        WordEntity(id = 37820, setId = 378, languagePair = "en-ru", rarity = "RARE",
            original = "albedo", transliteration = "[ælˈbiːdoʊ]", translation = "альбедо",
            definition = "The share of the sun's light that a surface bounces back instead of soaking up.",
            definitionNative = "Доля солнечного света, которую поверхность отбрасывает обратно, а не впитывает.",
            example = "Fresh snow has a high albedo, so it reflects most of the sunlight.",
            exampleNative = "У свежего снега высокое albedo, поэтому он отражает большую часть солнечного света.",
            pos = "noun", semanticGroup = "weather_l4_meteo_metrics", fillInBlankExclusions = listOf(37816L, 37817L, 37818L, 37819L),
            fillInBlankDistractors = listOf("temperature", "humidity", "dew point", "vorticity", "density", "melting point", "boiling point", "water content", "salinity", "acidity", "viscosity", "altitude", "conductivity", "voltage", "frequency", "elasticity")),

        // ── weather_l4_processes_optics (5) ───────────────────────────────

        WordEntity(id = 37821, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "ablation", transliteration = "[əˈbleɪʃən]", translation = "абляция",
            definition = "The loss of ice from a glacier as it melts, evaporates or breaks off in chunks.",
            definitionNative = "Потеря льда ледником: он тает, испаряется или откалывается кусками.",
            example = "In summer the glacier shrinks, because ablation removes more ice than new snowfall adds.",
            exampleNative = "Летом ледник уменьшается, потому что ablation уносит больше льда, чем добавляет новый снегопад.",
            pos = "noun", semanticGroup = "weather_l4_processes_optics", fillInBlankExclusions = listOf(37822L, 37823L, 37824L, 37825L),
            fillInBlankDistractors = listOf("precipitation", "condensation", "accumulation", "glaciation", "freezing", "occlusion", "crystallisation", "sedimentation", "ionisation", "refraction", "photosynthesis", "pollination", "irrigation", "fertilisation", "fossilisation", "hibernation", "germination")),

        WordEntity(id = 37822, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "parhelion", transliteration = "[pɑrˈhiːliən]", translation = "ложное солнце, паргелий",
            definition = "A bright spot of light next to the sun, made by ice crystals high in the sky.",
            definitionNative = "Яркое световое пятно сбоку от дневного светила — его рисуют ледяные кристаллы в небе.",
            example = "Ice crystals in the air made a parhelion, a second sun beside the real one.",
            exampleNative = "Ледяные кристаллы в воздухе создали parhelion — второе солнце рядом с настоящим.",
            pos = "noun", semanticGroup = "weather_l4_processes_optics", fillInBlankExclusions = listOf(37821L, 37823L, 37824L, 37825L),
            fillInBlankDistractors = listOf("rainbow", "contrail", "sunspot", "moonbeam", "solar eclipse", "lunar eclipse", "lightning bolt", "fog bank", "blizzard", "snowdrift", "snowflake", "hailstone", "meteor", "comet", "glacier", "sandstorm", "heatwave")),

        WordEntity(id = 37823, setId = 378, languagePair = "en-ru", rarity = "EPIC",
            original = "advection", transliteration = "[ædˈvɛkʃən]", translation = "адвекция",
            definition = "The sideways movement of warmth or moisture by a steady horizontal flow of air.",
            definitionNative = "Боковой перенос тепла или влаги ровным горизонтальным потоком воздуха.",
            example = "When wind carries mild sea air over cold land, this horizontal advection can bring fog.",
            exampleNative = "Когда ветер несёт мягкий морской воздух на холодную сушу, такая горизонтальная advection может принести туман.",
            pos = "noun", semanticGroup = "weather_l4_processes_optics", fillInBlankExclusions = listOf(37821L, 37822L, 37824L, 37825L),
            fillInBlankDistractors = listOf("ablation", "occlusion", "insolation", "vorticity", "refraction", "ionisation", "glaciation", "buoyancy", "erosion", "sedimentation", "crystallisation", "photosynthesis", "irrigation", "pollination", "combustion", "deforestation", "corrosion"),
            quizConflicts = listOf(37825L)),

        WordEntity(id = 37824, setId = 378, languagePair = "en-ru", rarity = "RARE",
            original = "graupel", transliteration = "[ˈɡraʊpəl]", translation = "снежная крупа",
            definition = "Soft white pellets of frozen water that fall like tiny polystyrene beads.",
            definitionNative = "Мягкие белые шарики замёрзшей воды — падают как крошечные пенопластовые бусины.",
            example = "Soft white graupel fell from the cloud and bounced off the car like tiny polystyrene beads.",
            exampleNative = "Мягкая белая graupel сыпалась из тучи и отскакивала от машины, как крошечные пенопластовые шарики.",
            pos = "noun", semanticGroup = "weather_l4_processes_optics", fillInBlankExclusions = listOf(37821L, 37822L, 37823L, 37825L),
            fillInBlankDistractors = listOf("drizzle", "rain", "mist", "fog", "dew", "slush", "hoarfrost", "lightning", "thunder", "cirrus", "smog", "sunshine", "moonlight", "steam", "smoke", "soot")),

        WordEntity(id = 37825, setId = 378, languagePair = "en-ru", rarity = "RARE",
            original = "convection", transliteration = "[kənˈvɛkʃən]", translation = "конвекция",
            definition = "The rising of warm air — the engine behind summer thunderstorms.",
            definitionNative = "Подъём тёплого воздуха вверх — двигатель летних гроз.",
            example = "On hot afternoons, convection carries warm air upwards and builds thunderclouds.",
            exampleNative = "В жаркие послеполуденные часы convection поднимает тёплый воздух вверх и порождает грозовые облака.",
            pos = "noun", semanticGroup = "weather_l4_processes_optics", fillInBlankExclusions = listOf(37821L, 37822L, 37823L, 37824L),
            fillInBlankDistractors = listOf("ablation", "occlusion", "refraction", "precipitation", "glaciation", "frost", "albedo", "erosion", "sedimentation", "photosynthesis", "gravity", "friction", "magnetism", "irrigation", "pollination", "deforestation", "corrosion"),
            quizConflicts = listOf(37812L, 37823L)),
    )
}
