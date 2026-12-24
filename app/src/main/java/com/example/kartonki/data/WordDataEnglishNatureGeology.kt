package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 463.
 * Природа и экология: геология — горные породы, минералы и процессы Земли
 * (L3 / RARE + EPIC).
 *
 * Расширение темы «Природа и экология». Дополняет:
 *   - 1, 11, 21        (L1) — животные, страны, погода.
 *   - 29, 34, 226, 232 (L2) — экология, окружающий мир, погода, ландшафты.
 *   - 49, 213, 227, 233 (L3) — климат, природная среда, метеорология, экопроцессы.
 *   - 234              (L4) — биомы, охрана, инвазивные виды.
 *   - 235              (L5) — поэтическая и редкая природная лексика.
 *
 * Подтема — геология Земли: какие бывают горные породы, что такое минералы,
 * как двигается кора и какие процессы её формируют. Пять семантических групп:
 *   nature_geology_rocks      — granite, basalt, limestone, sandstone, slate, pumice, shale, schist
 *   nature_geology_minerals   — quartz, mica, amethyst, jade, pyrite, sulfur
 *   nature_geology_processes  — lava, weathering, stratum, mantle, crust
 *   nature_geology_landforms  — outcrop, bedrock, fissure
 *   nature_geology_mining     — fossil, ore, tremor
 *
 * Дубли magma/fault/geyser/tectonic заняты setId=234 (geography);
 * marble — setId 154, obsidian — setId 220 (history ancient),
 * conglomerate — setId 213+, sediment — setId 213, vein — setId 462 (анатомия),
 * volcano/crater — setId 121, erosion — setId 49, earthquake — setId 29,
 * mineral — setId 37. Всё это исключено.
 *
 * Word IDs: 46301..46325 (setId × 100 + position).
 */
object WordDataEnglishNatureGeology {

    val sets = listOf(
        WordSetEntity(
            id = 463,
            name = "Природа и экология",
            description = "Геология: горные породы, минералы, окаменелости",
            languagePair = "en-ru",
            orderIndex = 463,
            topic = "Природа и экология",
            level = 3,
        ),
    )

    val words = listOf(

        // ── nature_geology_rocks (горные породы) ──────────────────────────────
        WordEntity(
            id = 46301, original = "granite", transliteration = "[ˈɡrænɪt]", translation = "гранит",
            definition = "A hard speckled rock formed from cooled magma, often used for kitchen counters.",
            definitionNative = "Твёрдая крупнозернистая порода из остывшей магмы: часто идёт на кухонные столешницы и памятники.",
            example = "Magma that cools slowly deep underground can turn into granite.",
            exampleNative = "Магма, которая медленно остывает глубоко под землёй, может превратиться в granite.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_rocks", fillInBlankExclusions = listOf(46302L, 46303L, 46304L, 46305L, 46306L, 46307L, 46308L),
            fillInBlankDistractors = listOf("limestone", "sandstone", "shale", "marble", "chalk", "coal", "clay", "amber", "coral", "gravel", "sand", "mud", "soil", "salt", "concrete", "brick"),
            quizConflicts = listOf(46304L, 46308L, 46309L, 46321L, 46302L, 46303L)),
        WordEntity(
            id = 46302, original = "basalt", transliteration = "[bəˈsɔːlt]", translation = "базальт",
            definition = "A dark, dense volcanic rock that forms when lava cools quickly on the surface.",
            definitionNative = "Тёмная плотная вулканическая порода: образуется, когда лава быстро застывает на поверхности.",
            example = "Fast-cooling lava hardens into a dark, heavy rock called basalt.",
            exampleNative = "Быстро остывающая лава застывает в тёмную тяжёлую породу под названием basalt.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_rocks", fillInBlankExclusions = listOf(46301L, 46303L, 46304L, 46305L, 46306L, 46307L, 46308L),
            fillInBlankDistractors = listOf("limestone", "sandstone", "marble", "shale", "schist", "slate", "chalk", "quartz", "mica", "pyrite", "jade", "amethyst", "coal", "amber", "coral", "clay", "gypsum"),
            quizConflicts = listOf(46305L, 46306L, 46315L, 46321L, 46301L)),
        WordEntity(
            id = 46303, original = "limestone", transliteration = "[ˈlaɪmstoʊn]", translation = "известняк",
            definition = "A pale rock made mostly of compressed shells and skeletons, easily carved and used for buildings.",
            definitionNative = "Светлая порода из спрессованных ракушек и скелетов: легко режется и идёт на строительство.",
            example = "Over millions of years, seashells piled up and turned into limestone.",
            exampleNative = "За миллионы лет морские ракушки скопились и превратились в limestone.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_rocks", fillInBlankExclusions = listOf(46301L, 46302L, 46304L, 46305L, 46306L, 46307L, 46308L),
            fillInBlankDistractors = listOf("granite", "basalt", "pumice", "slate", "quartz", "mica", "pyrite", "obsidian", "jade", "amethyst", "lava", "amber", "gold", "silver", "copper", "iron", "glass"),
            quizConflicts = listOf(46304L, 46307L, 46301L)),
        WordEntity(
            id = 46304, original = "sandstone", transliteration = "[ˈsændstoʊn]", translation = "песчаник",
            definition = "A red or yellow rock made of tiny grains from old deserts and beaches.",
            definitionNative = "Красная или жёлтая порода из мелких зёрен древних пустынь и пляжей.",
            example = "Ancient desert dunes were slowly pressed into red sandstone.",
            exampleNative = "Древние пустынные дюны медленно спрессовались в красный sandstone.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_rocks", fillInBlankExclusions = listOf(46301L, 46302L, 46303L, 46305L, 46306L, 46307L, 46308L),
            fillInBlankDistractors = listOf("granite", "basalt", "marble", "slate", "schist", "pumice", "chalk", "mica", "lava", "coal", "coral", "jade", "amber", "amethyst", "copper", "iron", "gold"),
            quizConflicts = listOf(46309L, 46307L, 46301L, 46303L)),
        WordEntity(
            id = 46305, original = "slate", transliteration = "[sleɪt]", translation = "кровельный сланец",
            definition = "A dark grey rock that splits into flat thin sheets, traditionally used for roof tiles and chalkboards.",
            definitionNative = "Тёмно-серая порода, колется на тонкие плоские плитки: шла на крыши и школьные доски.",
            example = "Old school blackboards were made of slate, a dark rock split into thin sheets.",
            exampleNative = "Старые школьные доски делали из slate — тёмной породы, расколотой на тонкие листы.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_rocks", fillInBlankExclusions = listOf(46301L, 46302L, 46303L, 46304L, 46306L, 46307L, 46308L),
            fillInBlankDistractors = listOf("marble", "granite", "limestone", "sandstone", "pumice", "quartz", "jade", "amethyst", "pyrite", "lava", "coal", "amber", "coral", "gravel", "clay", "salt", "gold"),
            quizConflicts = listOf(46307L, 46308L, 46302L, 46310L)),
        WordEntity(
            id = 46306, original = "pumice", transliteration = "[ˈpʌmɪs]", translation = "пемза",
            definition = "A very light, frothy volcanic rock full of tiny holes, light enough to float on water.",
            definitionNative = "Очень лёгкая пористая вулканическая порода с массой мелких пузырьков: даже плавает в воде.",
            example = "Unlike most rocks, pumice is so light that it floats on water.",
            exampleNative = "В отличие от большинства пород, pumice такая лёгкая, что плавает на воде.",
            rarity = "EPIC", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_rocks", fillInBlankExclusions = listOf(46301L, 46302L, 46303L, 46304L, 46305L, 46307L, 46308L),
            fillInBlankDistractors = listOf("granite", "basalt", "marble", "limestone", "sandstone", "slate", "shale", "schist", "quartz", "jade", "chalk", "flint", "gravel", "coal", "pyrite", "obsidian"),
            quizConflicts = listOf(46315L, 46302L)),
        WordEntity(
            id = 46307, original = "shale", transliteration = "[ʃeɪl]", translation = "глинистый сланец",
            definition = "A soft layered rock formed from packed mud, which often holds oil and gas in tiny pores.",
            definitionNative = "Мягкая слоистая порода из спрессованного ила: в её порах бывают нефть и газ.",
            example = "Thin layers of mud, squeezed for millions of years, harden into shale.",
            exampleNative = "Тонкие слои ила, которые сжимались миллионы лет, затвердевают, превращаясь в shale.",
            rarity = "EPIC", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_rocks", fillInBlankExclusions = listOf(46301L, 46302L, 46303L, 46304L, 46305L, 46306L, 46308L),
            quizConflicts = listOf(46304L, 46305L, 46308L, 46317L, 46303L),
            fillInBlankDistractors = listOf("granite", "basalt", "marble", "pumice", "quartz", "mica", "pyrite", "obsidian", "jade", "amethyst", "lava", "chalk", "coral", "amber", "gold")),
        WordEntity(
            id = 46308, original = "schist", transliteration = "[ʃɪst]", translation = "кристаллический сланец",
            definition = "A shiny rock with wavy bands of crystals, formed when other rocks are squeezed and heated deep underground.",
            definitionNative = "Блестящая волнистая порода: образуется глубоко в земле от сильного давления и жара.",
            example = "Heat and pressure deep underground slowly turned shale into shiny schist.",
            exampleNative = "Жар и давление глубоко под землёй медленно превратили глинистый сланец в блестящий schist.",
            rarity = "EPIC", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_rocks", fillInBlankExclusions = listOf(46301L, 46302L, 46303L, 46304L, 46305L, 46306L, 46307L),
            fillInBlankDistractors = listOf("sandstone", "limestone", "basalt", "pumice", "chalk", "coal", "lava", "clay", "gravel", "sand", "coral", "amber", "gold", "silver", "copper", "iron"),
            quizConflicts = listOf(46305L, 46307L, 46301L, 46310L)),

        // ── nature_geology_minerals (минералы и кристаллы) ────────────────────
        WordEntity(
            id = 46309, original = "quartz", transliteration = "[kwɔːrts]", translation = "кварц",
            definition = "A hard, glassy mineral made of silicon and oxygen, the main ingredient of most sand.",
            definitionNative = "Твёрдый стекловидный минерал из кремния и кислорода: из него в основном состоит песок.",
            example = "A tiny quartz crystal inside the watch helps it keep accurate time.",
            exampleNative = "Крошечный кристалл quartz внутри часов помогает им точно показывать время.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_minerals", fillInBlankExclusions = listOf(46310L, 46311L, 46312L, 46313L, 46314L),
            fillInBlankDistractors = listOf("pyrite", "mica", "jade", "granite", "marble", "basalt", "slate", "limestone", "sandstone", "pumice", "amber", "chalk", "coal", "salt", "sugar", "ice"),
            quizConflicts = listOf(46304L, 46301L, 46310L, 46311L)),
        WordEntity(
            id = 46310, original = "mica", transliteration = "[ˈmaɪkə]", translation = "слюда",
            definition = "A shiny mineral that splits into very thin transparent sheets and used to be set in stove doors.",
            definitionNative = "Блестящий минерал, расслаивающийся на очень тонкие прозрачные листочки: раньше им закрывали окошки печей.",
            example = "Thin, clear sheets of mica were once used as windows in stoves.",
            exampleNative = "Тонкие прозрачные листы mica когда-то использовали как окошки в печах.",
            rarity = "EPIC", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_minerals", fillInBlankExclusions = listOf(46309L, 46311L, 46312L, 46313L, 46314L),
            fillInBlankDistractors = listOf("granite", "basalt", "marble", "slate", "limestone", "sandstone", "pumice", "jade", "chalk", "coal", "amber", "clay", "copper", "iron", "lead", "gold", "coral"),
            quizConflicts = listOf(46305L, 46308L, 46309L, 46313L)),
        WordEntity(
            id = 46311, original = "amethyst", transliteration = "[ˈæməθɪst]", translation = "аметист",
            definition = "A purple gemstone variety of quartz, often used in rings and jewellery.",
            definitionNative = "Фиолетовая разновидность кварца — драгоценный камень, часто идёт в кольца и украшения.",
            example = "The purple quartz used in jewellery is called amethyst.",
            exampleNative = "Фиолетовый кварц, из которого делают украшения, называется amethyst.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_minerals", fillInBlankExclusions = listOf(46309L, 46310L, 46312L, 46313L, 46314L),
            fillInBlankDistractors = listOf("jade", "amber", "ruby", "emerald", "turquoise", "pearl", "coral", "topaz", "pyrite", "mica", "granite", "marble", "slate", "basalt", "gold", "silver"),
            quizConflicts = listOf(46312L, 46309L)),
        WordEntity(
            id = 46312, original = "jade", transliteration = "[dʒeɪd]", translation = "нефрит",
            definition = "A tough green stone that has been carved into pendants, figurines and tools for thousands of years in China.",
            definitionNative = "Прочный зелёный камень: в Китае тысячи лет режут из него подвески, фигурки и инструменты.",
            example = "Craftsmen in ancient China carved dragons and pendants from hard green jade.",
            exampleNative = "Мастера Древнего Китая вырезали драконов и подвески из твёрдого зелёного jade.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_minerals", fillInBlankExclusions = listOf(46309L, 46310L, 46311L, 46313L, 46314L),
            fillInBlankDistractors = listOf("amber", "amethyst", "ruby", "pyrite", "coral", "pearl", "ivory", "pumice", "chalk", "coal", "basalt", "sandstone", "limestone", "gold", "silver", "iron"),
            quizConflicts = listOf(46311L)),
        WordEntity(
            id = 46313, original = "pyrite", transliteration = "[ˈpaɪraɪt]", translation = "пирит",
            definition = "A shiny brass-yellow mineral of iron and sulphur, often mistaken for gold by beginners.",
            definitionNative = "Блестящий латунно-жёлтый минерал из железа и серы: новички часто принимают его за золото.",
            example = "Beginners often mistake shiny yellow pyrite for real gold.",
            exampleNative = "Новички часто принимают блестящий жёлтый pyrite за настоящее золото.",
            rarity = "EPIC", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_minerals", fillInBlankExclusions = listOf(46309L, 46310L, 46311L, 46312L, 46314L),
            fillInBlankDistractors = listOf("slate", "jade", "granite", "basalt", "amethyst", "marble", "pumice", "limestone", "sandstone", "shale", "schist", "coal", "chalk", "clay", "lava", "silver", "coral"),
            quizConflicts = listOf(46314L, 46324L, 46310L)),
        WordEntity(
            id = 46314, original = "sulphur", transliteration = "[ˈsʌlfər]", translation = "сера",
            definition = "A bright yellow element that gathers around volcanoes and is used in match heads.",
            definitionNative = "Ярко-жёлтый элемент: скапливается у вулканов и входит в состав спичечных головок.",
            example = "Bright yellow sulphur often collects around the craters of active volcanoes.",
            exampleNative = "Ярко-жёлтая sulphur часто скапливается вокруг кратеров действующих вулканов.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_minerals", fillInBlankExclusions = listOf(46309L, 46310L, 46311L, 46312L, 46313L),
            fillInBlankDistractors = listOf("granite", "marble", "quartz", "limestone", "slate", "mica", "jade", "amethyst", "coal", "chalk", "amber", "coral", "iron", "copper", "silver", "gold"),
            quizConflicts = listOf(46313L)),

        // ── nature_geology_processes (процессы и слои Земли) ──────────────────
        WordEntity(
            id = 46315, original = "lava", transliteration = "[ˈlɑːvə]", translation = "лава",
            definition = "The hot melted rock that flows out of a volcano and slowly cools into solid stone.",
            definitionNative = "Раскалённая расплавленная порода: вытекает из вулкана и медленно остывает, превращаясь в твёрдый камень.",
            example = "Red-hot lava flowed down the volcano and burned the trees in its way.",
            exampleNative = "Раскалённая докрасна lava стекала по вулкану и сжигала деревья на своём пути.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_processes", fillInBlankExclusions = listOf(46316L, 46317L, 46318L, 46319L),
            fillInBlankDistractors = listOf("granite", "marble", "limestone", "sandstone", "slate", "quartz", "gravel", "clay", "chalk", "amber", "jade", "coral", "soil", "water", "snow", "ice", "rain"),
            quizConflicts = listOf(46306L, 46318L, 46302L)),
        WordEntity(
            id = 46316, original = "weathering", transliteration = "[ˈweðərɪŋ]", translation = "выветривание",
            definition = "The slow breakdown of rocks at the surface caused by rain, frost, wind and temperature changes.",
            definitionNative = "Медленное разрушение пород на поверхности от дождя, мороза и перепадов температур.",
            example = "Rain and frost slowly break rocks down in a process called weathering.",
            exampleNative = "Дождь и мороз медленно разрушают горные породы — этот процесс называют weathering.",
            rarity = "EPIC", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_processes", fillInBlankExclusions = listOf(46315L, 46317L, 46318L, 46319L),
            fillInBlankDistractors = listOf("mining", "drilling", "melting", "flooding", "evaporation", "condensation", "pollution", "digging", "boiling", "burning", "farming", "recycling", "digestion", "fermentation", "photosynthesis", "migration")),
        WordEntity(
            id = 46317, original = "stratum", transliteration = "[ˈstreɪtəm]", translation = "пласт",
            definition = "A single horizontal layer of rock or earth, often seen as a coloured band in a cliff face.",
            definitionNative = "Один горизонтальный слой породы или почвы: часто виден цветной полосой на скальном обрыве.",
            example = "Each stratum in the cliff is a layer of rock from a different age.",
            exampleNative = "Каждый stratum в обрыве — это слой породы своей эпохи.",
            rarity = "EPIC", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_processes", fillInBlankExclusions = listOf(46315L, 46316L, 46318L, 46319L),
            fillInBlankDistractors = listOf("fossil", "fissure", "tremor", "crystal", "mineral", "boulder", "pebble", "cave", "crater", "volcano", "glacier", "canyon", "valley", "peak", "gem", "earthquake", "island"),
            quizConflicts = listOf(46307L, 46318L, 46319L, 46320L, 46321L)),
        WordEntity(
            id = 46318, original = "mantle", transliteration = "[ˈmæntəl]", translation = "мантия Земли",
            definition = "The thick hot layer inside the Earth between the thin outer shell and the deep iron core.",
            definitionNative = "Толстый горячий слой внутри планеты: между тонкой наружной оболочкой и железным ядром.",
            example = "Between the Earth's crust and its core lies the mantle.",
            exampleNative = "Между земной корой и ядром Земли лежит mantle.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_processes", fillInBlankExclusions = listOf(46315L, 46316L, 46317L, 46319L),
            fillInBlankDistractors = listOf("seabed", "atmosphere", "volcano", "glacier", "outcrop", "crater", "canyon", "ocean", "fossil", "horizon", "desert", "valley", "river", "coast", "island", "forest", "sky"),
            quizConflicts = listOf(46315L, 46317L, 46319L)),
        WordEntity(
            id = 46319, original = "crust", transliteration = "[krʌst]", translation = "земная кора",
            definition = "The thin outer shell of the Earth that we stand on, made of solid rock and broken into huge plates.",
            definitionNative = "Тонкая твёрдая оболочка планеты, на которой мы стоим: разбита на огромные плиты.",
            example = "We live on the Earth's crust, a thin cold shell above the hot mantle.",
            exampleNative = "Мы живём на crust Земли — тонкой холодной оболочке над горячей мантией.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_processes", fillInBlankExclusions = listOf(46315L, 46316L, 46317L, 46318L),
            quizConflicts = listOf(46321L, 46317L, 46318L),
            fillInBlankDistractors = listOf("core", "atmosphere", "ocean", "equator", "axis", "orbit", "gravity", "climate", "centre", "moon", "weather", "water", "air", "sky", "shadow")),

        // ── nature_geology_landforms (формы рельефа и трещины) ────────────────
        WordEntity(
            id = 46320, original = "outcrop", transliteration = "[ˈaʊtkrɒp]", translation = "обнажение породы",
            definition = "A patch of bedrock that pokes up through the soil and is visible on the surface.",
            definitionNative = "Участок скалы, торчащий сквозь почву и видный на поверхности.",
            example = "Bare rock pokes up through the grass here, forming a small outcrop.",
            exampleNative = "Голая скала торчит здесь сквозь траву, образуя небольшое outcrop.",
            rarity = "EPIC", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_landforms", fillInBlankExclusions = listOf(46321L, 46322L),
            fillInBlankDistractors = listOf("fissure", "crater", "cave", "canyon", "valley", "fossil", "tremor", "glacier", "pit", "tunnel", "lake", "river", "stream", "swamp", "meadow", "pond", "beach"),
            quizConflicts = listOf(46321L, 46317L)),
        WordEntity(
            id = 46321, original = "bedrock", transliteration = "[ˈbedrɒk]", translation = "коренная порода",
            definition = "The solid stone that lies underneath the soil and all the loose material.",
            definitionNative = "Сплошной твёрдый камень, который лежит под почвой и рыхлыми обломками.",
            example = "Everywhere on Earth, solid bedrock lies beneath the soil and loose stones.",
            exampleNative = "Повсюду на Земле под почвой и россыпью камней лежит твёрдая bedrock.",
            rarity = "EPIC", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_landforms", fillInBlankExclusions = listOf(46320L, 46322L),
            fillInBlankDistractors = listOf("marble", "quartz", "pumice", "slate", "chalk", "pyrite", "jade", "amethyst", "coal", "amber", "coral", "ice", "iron", "copper", "gold", "glass", "salt"),
            quizConflicts = listOf(46317L, 46319L, 46320L, 46301L, 46302L)),
        WordEntity(
            id = 46322, original = "fissure", transliteration = "[ˈfɪʃər]", translation = "трещина",
            definition = "A long narrow crack in rock or in the ground, often from pressure or an earthquake.",
            definitionNative = "Длинный узкий разлом в породе или в земле: часто от давления или землетрясения.",
            example = "The earthquake opened a long, narrow fissure in the ground.",
            exampleNative = "После землетрясения в земле образовалась длинная узкая fissure.",
            rarity = "EPIC", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_landforms", fillInBlankExclusions = listOf(46320L, 46321L),
            fillInBlankDistractors = listOf("fossil", "tremor", "crystal", "outcrop", "boulder", "pebble", "glacier", "island", "hill", "cliff", "mountain", "gem", "beach", "lake", "pond", "road", "bridge", "forest"),
            quizConflicts = listOf(46325L)),

        // ── nature_geology_mining (полевая лексика геолога) ───────────────────
        WordEntity(
            id = 46323, original = "fossil", transliteration = "[ˈfɒsəl]", translation = "окаменелость",
            definition = "The preserved shape or remains of a plant or animal that lived millions of years ago, turned to stone.",
            definitionNative = "Древние останки или отпечаток растения или животного, сохранившиеся в породе.",
            example = "Inside the stone was a fossil of a fish that lived millions of years ago.",
            exampleNative = "Внутри камня была fossil рыбы, жившей миллионы лет назад.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_mining", fillInBlankExclusions = listOf(46324L, 46325L),
            fillInBlankDistractors = listOf("crystal", "mineral", "gem", "diamond", "pebble", "boulder", "fissure", "stratum", "crater", "tremor", "volcano", "glacier", "cave", "meteorite", "quarry", "nugget")),
        WordEntity(
            id = 46324, original = "ore", transliteration = "[ɔːr]", translation = "руда",
            definition = "Rock or earth from which a useful metal like iron, copper or gold can be taken out.",
            definitionNative = "Порода или земля, из которой можно извлечь полезный металл: железо, медь или золото.",
            example = "Miners dig up ore, and factories get iron from it.",
            exampleNative = "Шахтёры добывают ore, и заводы получают из неё железо.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_mining", fillInBlankExclusions = listOf(46323L, 46325L),
            fillInBlankDistractors = listOf("marble", "granite", "limestone", "quartz", "slate", "jade", "amber", "amethyst", "pumice", "chalk", "clay", "gravel", "salt", "gold", "silver", "sandstone"),
            quizConflicts = listOf(46313L)),
        WordEntity(
            id = 46325, original = "tremor", transliteration = "[ˈtremər]", translation = "подземный толчок",
            definition = "A small shaking of the ground, weaker than a full earthquake but enough to feel.",
            definitionNative = "Слабое короткое сотрясение, от которого дребезжит посуда и качаются лампы.",
            example = "A small tremor shook the ground and rattled the dishes for a few seconds.",
            exampleNative = "Небольшой tremor качнул землю, и посуда несколько секунд дребезжала.",
            rarity = "RARE", setId = 463, languagePair = "en-ru", pos = "noun",
            semanticGroup = "nature_geology_mining", fillInBlankExclusions = listOf(46323L, 46324L),
            fillInBlankDistractors = listOf("fissure", "fossil", "crater", "stratum", "outcrop", "glacier", "crystal", "mineral", "pebble", "cave", "canyon", "valley", "gem", "island", "river", "lake", "desert"),
            quizConflicts = listOf(46322L)),
    )
}
