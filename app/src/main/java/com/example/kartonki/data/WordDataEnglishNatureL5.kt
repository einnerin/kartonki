package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Природа и экология (level 5, носитель языка).
 *
 * Set 333: «Природа и экология» — литературная и архаичная природная
 * лексика: поэтические образы, редкие термины, романтические описания
 * (C2+ / EPIC + LEGENDARY, преобладает LEGENDARY).
 *
 * Дополняет уже существующие сеты темы «Природа и экология»:
 *   - Set 281 (WordDataEnglishBatch12.kt)    — L1 COMMON/UNCOMMON.
 *   - Set 232 (WordDataEnglishExpanded.kt)   — L2 (copse, fjord, tundra…).
 *   - Set 233 (WordDataEnglishExpanded.kt)   — L3 (canopy, symbiosis, ecotone…).
 *   - Set 332 (WordDataEnglishNatureL4.kt)   — L4 (biome, biota, fauna, stewardship…).
 *
 * Слова setId=333 не пересекаются ни с одним из перечисленных setId
 * (проверено grep по `original = "..."` и по теме).
 *
 * Распределение редкости: 5 EPIC + 20 LEGENDARY — два смежных уровня шкалы.
 *
 * SemanticGroups (5 × 5):
 *   nature_archaic_winds      — zephyr, mistral, foehn, harmattan, chinook
 *   nature_archaic_landscape  — glade, dell, glen, moor, heath
 *   nature_archaic_flora      — bramble, thicket, undergrowth, foliage, verdure
 *   nature_archaic_phenomena  — aurora, mirage, halo, alpenglow, petrichor
 *   nature_archaic_water      — tarn, firth, freshet, rill, slough
 *
 * Word IDs: 33301..33325 (setId × 100 + position).
 *
 * Регистрация в WordRegistry.kt — отложена (отдельный коммит вместе с bump
 * WordDataVersion); этот файл — только данные.
 */
object WordDataEnglishNatureL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 333, name = "Природа и экология",
            description = "Литературная и архаичная лексика природы: поэтические образы, редкие термины, романтические описания",
            languagePair = "en-ru",
            topic = "Природа и экология", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── nature_archaic_winds (5) ──────────────────────────────────────

        WordEntity(id = 33301, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "zephyr", transliteration = "[ˈzɛfər]", translation = "лёгкий западный ветерок (поэт.)",
            definition = "A soft warm breeze, especially from the west — a poetic word for gentle wind.",
            definitionNative = "Нежное тёплое дуновение с той стороны, где садится солнце, — слово из старых стихов.",
            example = "A gentle zephyr barely stirred the rose petals on that warm summer evening.",
            exampleNative = "Нежный zephyr едва шевелил лепестки роз тем тёплым летним вечером.",
            pos = "noun", semanticGroup = "nature_archaic_winds", fillInBlankExclusions = listOf(33302L, 33303L, 33304L, 33305L),
            fillInBlankDistractors = listOf("hurricane", "blizzard", "thunderstorm", "tornado", "avalanche", "downpour", "hailstorm", "sandstorm", "whirlwind", "squall", "heatwave", "drought", "flood", "earthquake", "gale", "typhoon", "torrent"),
            quizConflicts = listOf(33304L, 33305L, 33302L, 33303L)),

        WordEntity(id = 33302, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mistral", transliteration = "[ˈmɪstrəl]", translation = "мистраль (холодный ветер юга Франции)",
            definition = "A cold dry wind that sweeps down the Rhone valley to the southern coast of France.",
            definitionNative = "Студёный сухой поток воздуха, который мчится по долине Роны к Средиземному морю.",
            example = "In Provence, the cold mistral blows down the Rhone valley towards the Mediterranean.",
            exampleNative = "В Провансе холодный mistral дует вниз по долине Роны к Средиземному морю.",
            pos = "noun", semanticGroup = "nature_archaic_winds", fillInBlankExclusions = listOf(33301L, 33303L, 33304L, 33305L),
            fillInBlankDistractors = listOf("chinook", "harmattan", "monsoon", "foehn", "glacier", "iceberg", "waterfall", "tide", "avalanche", "rainbow", "eclipse", "geyser", "stream", "moonlight", "lagoon", "whirlpool", "dew"),
            quizConflicts = listOf(33304L, 33305L, 33301L, 33303L)),

        WordEntity(id = 33303, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "foehn", transliteration = "[fən]", translation = "фён (тёплый альпийский ветер)",
            definition = "A warm dry wind that pours down the lee side of a mountain range.",
            definitionNative = "Сухой нагретый воздух, который скатывается с гор и быстро растапливает снег.",
            example = "In the Alps, a warm foehn can melt the snow within hours.",
            exampleNative = "В Альпах тёплый foehn может растопить снег за несколько часов.",
            pos = "noun", semanticGroup = "nature_archaic_winds", fillInBlankExclusions = listOf(33301L, 33302L, 33304L, 33305L),
            fillInBlankDistractors = listOf("harmattan", "blizzard", "glacier", "frost", "snowstorm", "hailstorm", "avalanche", "waterfall", "rainbow", "snowfall", "snowdrift", "forest", "meadow", "valley", "cave", "tunnel", "shepherd"),
            quizConflicts = listOf(33304L, 33305L, 33301L, 33302L)),

        WordEntity(id = 33304, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "harmattan", transliteration = "[hɑrməˈtæn]", translation = "харматан (сухой ветер Сахары)",
            definition = "A dusty desert wind that blows from the Sahara across West Africa each winter.",
            definitionNative = "Пыльный поток воздуха из пустыни, каждую зиму накрывающий Западную Африку.",
            example = "In West Africa, the dusty harmattan blows from the Sahara every winter.",
            exampleNative = "В Западной Африке пыльный harmattan каждую зиму дует из Сахары.",
            pos = "noun", semanticGroup = "nature_archaic_winds", fillInBlankExclusions = listOf(33301L, 33302L, 33303L, 33305L),
            fillInBlankDistractors = listOf("mistral", "chinook", "foehn", "monsoon", "oasis", "dune", "caravan", "camel", "mirage", "savannah", "blizzard", "glacier", "river", "rainforest", "lagoon", "waterfall", "tide"),
            quizConflicts = listOf(33305L, 33301L, 33302L, 33303L)),

        WordEntity(id = 33305, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "chinook", transliteration = "[ʃɪˈnʊk]", translation = "чинук (тёплый ветер Скалистых гор)",
            definition = "A warm dry wind that sweeps down the eastern slopes of the Rocky Mountains.",
            definitionNative = "Сухой нагретый воздух, скатывающийся зимой на прерии Северной Америки.",
            example = "A warm chinook swept down from the Rocky Mountains and ended the cold spell.",
            exampleNative = "Тёплый chinook скатился со Скалистых гор и положил конец холодам.",
            pos = "noun", semanticGroup = "nature_archaic_winds", fillInBlankExclusions = listOf(33301L, 33302L, 33303L, 33304L),
            fillInBlankDistractors = listOf("blizzard", "glacier", "snowstorm", "avalanche", "harmattan", "mistral", "hailstorm", "frost", "snowfall", "waterfall", "rainbow", "wolf", "moose", "hiker", "boulder", "snowdrift", "landslide"),
            quizConflicts = listOf(33304L, 33301L, 33302L, 33303L)),

        // ── nature_archaic_landscape (5) ──────────────────────────────────

        WordEntity(id = 33306, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "glade", transliteration = "[ɡleɪd]", translation = "лесная поляна",
            definition = "A small open space inside a forest where sunlight reaches the ground.",
            definitionNative = "Небольшое открытое место среди деревьев, куда проникает солнечный свет.",
            example = "The dark forest suddenly opened into a sunny glade full of wild flowers.",
            exampleNative = "Тёмный лес вдруг расступился, открыв солнечную glade, полную полевых цветов.",
            pos = "noun", semanticGroup = "nature_archaic_landscape", fillInBlankExclusions = listOf(33307L, 33308L, 33309L, 33310L, 33312L),
            fillInBlankDistractors = listOf("cave", "thicket", "tunnel", "trench", "reef", "glacier", "cellar", "burrow", "desert", "harbour", "dungeon", "cliff", "crater", "corridor", "lagoon", "volcano", "waterfall"),
            quizConflicts = listOf(33307L)),

        WordEntity(id = 33307, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dell", transliteration = "[dɛl]", translation = "лощина (маленькая лесистая долина)",
            definition = "A small wooded hollow between low hills — an archaic, gentle word for a tiny valley.",
            definitionNative = "Впадинка между невысокими холмами, тихая и поросшая деревьями, — слово из старых сказок.",
            example = "The cottage lay hidden in a wooded dell between two low hills.",
            exampleNative = "Домик прятался в лесистой dell между двумя невысокими холмами.",
            pos = "noun", semanticGroup = "nature_archaic_landscape", fillInBlankExclusions = listOf(33306L, 33308L, 33309L, 33310L),
            fillInBlankDistractors = listOf("peak", "cliff", "summit", "beach", "reef", "desert", "plateau", "lighthouse", "tarn", "glacier", "ridge", "hilltop", "dune", "harbour", "river", "volcano", "peninsula"),
            quizConflicts = listOf(33306L, 33308L, 33325L)),

        WordEntity(id = 33308, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "glen", transliteration = "[ɡlɛn]", translation = "глен (узкая горная долина)",
            definition = "A long narrow valley running between steep hills, especially in Scotland or Ireland.",
            definitionNative = "Длинная низина с ручьём или рекой между крутыми холмами, типичная для Шотландии.",
            example = "A river winds through the deep Scottish glen between steep green mountains.",
            exampleNative = "По глубокому шотландскому glen между крутыми зелёными горами вьётся река.",
            pos = "noun", semanticGroup = "nature_archaic_landscape", fillInBlankExclusions = listOf(33306L, 33307L, 33309L, 33310L),
            fillInBlankDistractors = listOf("island", "castle", "lighthouse", "summit", "cliff", "peak", "harbour", "ridge", "beach", "dune", "plateau", "reef", "cathedral", "coastline", "headland", "iceberg", "hilltop"),
            quizConflicts = listOf(33307L)),

        WordEntity(id = 33309, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "moor", transliteration = "[mʊr]", translation = "вересковая пустошь",
            definition = "A wide rolling upland of poor soil covered with heather and rough grass.",
            definitionNative = "Широкое безлесное нагорье с бедной почвой, жёсткой травой и лиловыми кустиками.",
            example = "Nothing but heather and wet grass grew on the wild, windy moor.",
            exampleNative = "На дикой ветреной moor не росло ничего, кроме вереска и мокрой травы.",
            pos = "noun", semanticGroup = "nature_archaic_landscape", fillInBlankExclusions = listOf(33306L, 33307L, 33308L, 33310L),
            fillInBlankDistractors = listOf("beach", "orchard", "jungle", "vineyard", "glacier", "motorway", "greenhouse", "desert", "rainforest", "iceberg", "lagoon", "reef", "harbour", "volcano", "pier", "seabed"),
            quizConflicts = listOf(33325L, 33310L)),

        WordEntity(id = 33310, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "heath", transliteration = "[hiθ]", translation = "верещатник / вересковая равнина",
            definition = "A flat open stretch of land covered with low woody shrubs and tough grass.",
            definitionNative = "Плоская безлесная местность, где растут низкие жёсткие кустики и грубая трава.",
            example = "Only low shrubs and tough grass grow on this flat, treeless heath.",
            exampleNative = "На этой плоской безлесной heath растут лишь низкие кустарники и жёсткая трава.",
            pos = "noun", semanticGroup = "nature_archaic_landscape", fillInBlankExclusions = listOf(33306L, 33307L, 33308L, 33309L),
            fillInBlankDistractors = listOf("orchard", "jungle", "forest", "vineyard", "rainforest", "reef", "glacier", "thicket", "woodland", "greenhouse", "cliff", "lagoon", "seabed", "volcano", "waterfall", "grove", "iceberg"),
            quizConflicts = listOf(33309L)),

        // ── nature_archaic_flora (5) ──────────────────────────────────────

        WordEntity(id = 33311, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bramble", transliteration = "[ˈbræmbəl]", translation = "ежевичный куст / колючий кустарник",
            definition = "A prickly trailing shrub of the rose family, bearing dark berries and sharp thorns.",
            definitionNative = "Цепкое стелющееся растение семейства розовых, с чёрными ягодами и острыми шипами.",
            example = "She scratched her arms picking blackberries from a thorny bramble.",
            exampleNative = "Она исцарапала руки, собирая ежевику с колючего bramble.",
            pos = "noun", semanticGroup = "nature_archaic_flora", fillInBlankExclusions = listOf(33312L, 33313L, 33314L, 33315L),
            fillInBlankDistractors = listOf("fern", "pine", "willow", "mushroom", "daisy", "reed", "birch", "cactus", "tulip", "haystack", "thistle", "palm", "nettle", "maple", "sunflower", "lily", "dandelion"),
            quizConflicts = listOf(33312L, 33313L)),

        WordEntity(id = 33312, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "thicket", transliteration = "[ˈθɪkɪt]", translation = "густые заросли / чаща",
            definition = "A dense group of bushes or small trees growing tightly together.",
            definitionNative = "Кусты и мелкие деревья, которые стоят так тесно, что сквозь них трудно пройти.",
            example = "Thorns tore his coat as he crawled through the dense thicket after the ball.",
            exampleNative = "Шипы рвали ему пальто, когда он полз сквозь густую thicket за мячом.",
            pos = "noun", semanticGroup = "nature_archaic_flora", fillInBlankExclusions = listOf(33311L, 33313L, 33314L, 33315L),
            fillInBlankDistractors = listOf("meadow", "lawn", "pond", "desert", "beach", "glacier", "stream", "tunnel", "cave", "dune", "snowdrift", "corridor", "haystack", "glade", "riverbed", "tarn", "lagoon"),
            quizConflicts = listOf(33313L, 33311L)),

        WordEntity(id = 33313, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "undergrowth", transliteration = "[ˈʌndərɡroʊθ]", translation = "подлесок",
            definition = "Low plants and shrubs found beneath the taller trees of a forest.",
            definitionNative = "Низкие растения и кусты, которые растут под кронами высоких деревьев.",
            example = "Beneath the tall oaks, a hedgehog rustled through the thick undergrowth.",
            exampleNative = "Под высокими дубами ёжик шуршал в густом undergrowth.",
            pos = "noun", semanticGroup = "nature_archaic_flora", fillInBlankExclusions = listOf(33311L, 33312L, 33314L, 33315L),
            fillInBlankDistractors = listOf("canopy", "ice", "mud", "smoke", "treetops", "sand", "bark", "seaweed", "coral", "clay", "lava", "concrete", "ash", "slush", "foam"),
            quizConflicts = listOf(33312L, 33314L, 33315L, 33311L)),

        WordEntity(id = 33314, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "foliage", transliteration = "[ˈfoʊliɪʤ]", translation = "листва",
            definition = "The leaves of a plant or tree taken together as a single mass of green.",
            definitionNative = "Всё зелёное убранство дерева или куста, которое осенью желтеет и опадает.",
            example = "In autumn, the green foliage of the maples turns red and gold.",
            exampleNative = "Осенью зелёная foliage клёнов становится красной и золотой.",
            pos = "noun", semanticGroup = "nature_archaic_flora", fillInBlankExclusions = listOf(33311L, 33312L, 33313L, 33315L),
            fillInBlankDistractors = listOf("bark", "trunk", "sap", "wood", "moss", "timber", "shadow", "soil", "pollen", "resin", "stump", "nectar", "stem", "lichen", "root"),
            quizConflicts = listOf(33313L, 33315L)),

        WordEntity(id = 33315, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "verdure", transliteration = "[ˈvɜrʤər]", translation = "свежая зелень (поэт.)",
            definition = "Fresh green vegetation seen as a whole — a literary word for lush plant cover.",
            definitionNative = "Сочная молодая трава и листья, покрывающие луга и холмы, — слово из стихов.",
            example = "After the spring rains, the brown hills were covered in lush verdure.",
            exampleNative = "После весенних дождей бурые холмы покрылись пышной verdure.",
            pos = "noun", semanticGroup = "nature_archaic_flora", fillInBlankExclusions = listOf(33311L, 33312L, 33313L, 33314L),
            fillInBlankDistractors = listOf("snow", "sand", "ash", "frost", "ice", "dust", "mud", "lava", "gravel", "fog", "mist", "petrichor", "drought", "moonlight", "smoke", "clay", "rust"),
            quizConflicts = listOf(33313L, 33314L)),

        // ── nature_archaic_phenomena (5) ──────────────────────────────────

        WordEntity(id = 33316, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "aurora", transliteration = "[əˈrɔrə]", translation = "полярное сияние",
            definition = "A coloured glow in the night sky near the poles, caused by particles from the sun.",
            definitionNative = "Цветные переливы в ночном небе далеко на севере или юге, вызванные частицами от Солнца.",
            example = "In the Arctic winter, a green aurora danced across the night sky.",
            exampleNative = "Арктической зимой зелёное aurora танцевало по ночному небу.",
            pos = "noun", semanticGroup = "nature_archaic_phenomena", fillInBlankExclusions = listOf(33317L, 33318L, 33319L, 33320L),
            fillInBlankDistractors = listOf("sunrise", "thundercloud", "sunset", "mirage", "snowstorm", "glacier", "volcano", "sandstorm", "whale", "sunbeam", "hailstorm", "heatwave", "downpour", "tide", "waterfall", "snowflake", "blizzard"),
            quizConflicts = listOf(33318L, 33319L)),

        WordEntity(id = 33317, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "mirage", transliteration = "[məˈrɑʒ]", translation = "мираж",
            definition = "A trick of the eye in hot air, such as water that seems to lie ahead but is not there.",
            definitionNative = "Обман зрения в жарком воздухе: впереди будто блестит вода, которой там нет.",
            example = "The lake shimmering in the desert heat was a mirage that vanished as we approached.",
            exampleNative = "Озеро, мерцавшее в пустынном зное, было mirage, который исчез, когда мы приблизились.",
            pos = "noun", semanticGroup = "nature_archaic_phenomena", fillInBlankExclusions = listOf(33316L, 33318L, 33319L, 33320L),
            fillInBlankDistractors = listOf("dune", "cactus", "camel", "caravan", "palm", "scorpion", "boulder", "tent", "canyon", "volcano", "pyramid", "waterfall", "glacier", "thunderstorm", "heatwave", "lighthouse", "vulture")),

        WordEntity(id = 33318, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "halo", transliteration = "[ˈheɪloʊ]", translation = "гало (световое кольцо)",
            definition = "A bright ring of light around the sun or moon caused by ice crystals in the air.",
            definitionNative = "Яркий круг около солнца или луны, который рисуют в воздухе ледяные кристаллы.",
            example = "Ice crystals in the clouds formed a pale halo around the moon.",
            exampleNative = "Ледяные кристаллы в облаках образовали бледное halo вокруг луны.",
            pos = "noun", semanticGroup = "nature_archaic_phenomena", fillInBlankExclusions = listOf(33316L, 33317L, 33319L, 33320L),
            fillInBlankDistractors = listOf("crater", "comet", "puddle", "sunrise", "glacier", "planet", "lagoon", "mirage", "sunset", "snowflake", "breeze", "thunderbolt", "hailstone", "volcano", "snowdrift", "dawn", "tide"),
            quizConflicts = listOf(33316L, 33319L)),

        WordEntity(id = 33319, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "alpenglow", transliteration = "[ˈælpənˌɡloʊ]", translation = "альпийское зарево (на вершинах гор)",
            definition = "The reddish light on high mountain peaks just before sunrise or just after sunset.",
            definitionNative = "Красноватый свет на снежных пиках перед самым рассветом или в сумерках.",
            example = "At dusk, the alpenglow turned the snowy peaks pink.",
            exampleNative = "В сумерках alpenglow окрасило снежные вершины в розовый цвет.",
            pos = "noun", semanticGroup = "nature_archaic_phenomena", fillInBlankExclusions = listOf(33316L, 33317L, 33318L, 33320L),
            fillInBlankDistractors = listOf("avalanche", "blizzard", "glacier", "fog", "frost", "snowfall", "darkness", "breeze", "thunder", "waterfall", "shadow", "hail", "drizzle", "petrichor", "tarn", "altitude", "landslide"),
            quizConflicts = listOf(33316L, 33318L)),

        WordEntity(id = 33320, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "petrichor", transliteration = "[ˈpɛtrɪkɔr]", translation = "запах земли после дождя",
            definition = "The earthy smell that rises from dry soil when fresh rain finally falls.",
            definitionNative = "Свежий аромат, который поднимается от сухой почвы, когда на неё падают первые капли.",
            example = "Rain hit the dry soil, and we breathed in the earthy smell of petrichor.",
            exampleNative = "Дождь ударил по сухой почве, и мы вдохнули землистый запах petrichor.",
            pos = "noun", semanticGroup = "nature_archaic_phenomena", fillInBlankExclusions = listOf(33316L, 33317L, 33318L, 33319L),
            fillInBlankDistractors = listOf("smoke", "seaweed", "jasmine", "petrol", "gunpowder", "perfume", "bread", "leather", "vanilla", "lavender", "fish", "paint", "cinnamon", "sulphur", "bleach", "garlic", "honey")),

        // ── nature_archaic_water (5) ──────────────────────────────────────

        WordEntity(id = 33321, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tarn", transliteration = "[tɑrn]", translation = "каровое озеро (маленькое, в горах)",
            definition = "A small mountain lake that fills the rocky bowl left by an ancient glacier.",
            definitionNative = "Небольшой холодный водоём в каменной чаше, которую оставил древний ледник.",
            example = "We swam in the icy water of a tarn high in the mountains.",
            exampleNative = "Мы плавали в ледяной воде tarn высоко в горах.",
            pos = "noun", semanticGroup = "nature_archaic_water", fillInBlankExclusions = listOf(33322L, 33323L, 33324L, 33325L),
            fillInBlankDistractors = listOf("summit", "glade", "ridge", "meadow", "thicket", "moor", "heath", "cliff", "forest", "boulder", "chapel", "cabin", "desert", "peak", "harbour", "reef", "delta"),
            quizConflicts = listOf(33325L)),

        WordEntity(id = 33322, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "firth", transliteration = "[fɜrθ]", translation = "ферт (узкий морской залив)",
            definition = "A long narrow inlet of the sea, especially the mouth of a Scottish river.",
            definitionNative = "Длинный рукав солёной воды, глубоко вдающийся в сушу, — часто устье шотландской реки.",
            example = "Where the Scottish river meets the sea, seals swim in the long firth.",
            exampleNative = "Там, где шотландская река впадает в море, в длинном firth плавают тюлени.",
            pos = "noun", semanticGroup = "nature_archaic_water", fillInBlankExclusions = listOf(33321L, 33323L, 33324L, 33325L),
            fillInBlankDistractors = listOf("glen", "moor", "tarn", "castle", "summit", "desert", "forest", "meadow", "heath", "waterfall", "cliff", "village", "orchard", "glade", "motorway", "vineyard")),

        WordEntity(id = 33323, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "freshet", transliteration = "[ˈfrɛʃɪt]", translation = "паводок / половодье",
            definition = "A sudden rise of a river caused by melting snow or by heavy spring rain.",
            definitionNative = "Резкий подъём реки от тающего снега или сильных весенних дождей.",
            example = "Melting snow caused a freshet, and the river flooded the lower fields.",
            exampleNative = "Тающий снег вызвал freshet, и река затопила нижние поля.",
            pos = "noun", semanticGroup = "nature_archaic_water", fillInBlankExclusions = listOf(33321L, 33322L, 33324L, 33325L),
            fillInBlankDistractors = listOf("drought", "sandstorm", "heatwave", "mirage", "rainbow", "harvest", "blizzard", "wildfire", "frost", "hurricane", "volcano", "breeze", "snowfall", "halo", "sunset", "whirlwind", "tornado"),
            quizConflicts = listOf(33324L)),

        WordEntity(id = 33324, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "rill", transliteration = "[rɪl]", translation = "ручеёк (поэт., тонкая струйка)",
            definition = "A very small stream of water — a poetic word for a thin trickle in the grass.",
            definitionNative = "Совсем маленький поток воды, который можно перешагнуть и который тихо журчит в траве.",
            example = "A tiny rill trickled between the stones, so narrow that a child could step over it.",
            exampleNative = "Крошечный rill сочился между камнями — такой узкий, что его мог перешагнуть ребёнок.",
            pos = "noun", semanticGroup = "nature_archaic_water", fillInBlankExclusions = listOf(33321L, 33322L, 33323L, 33325L),
            fillInBlankDistractors = listOf("pond", "lagoon", "tarn", "glacier", "marsh", "pebble", "lizard", "breeze", "cloud", "beetle", "meadow", "boulder", "snail", "cave", "flame", "moth", "reef"),
            quizConflicts = listOf(33323L)),

        WordEntity(id = 33325, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "slough", transliteration = "[slu]", translation = "топь / болотистая низина",
            definition = "Deep, soft mud or swampy ground where carts and boots easily get stuck.",
            definitionNative = "Вязкое место с глубокой грязью, где легко застрять по колено.",
            example = "The cart sank up to its axles in the muddy slough and got stuck.",
            exampleNative = "Телега увязла по самые оси в грязной slough и застряла.",
            pos = "noun", semanticGroup = "nature_archaic_water", fillInBlankExclusions = listOf(33321L, 33322L, 33323L, 33324L),
            quizConflicts = listOf(33321L, 33307L, 33309L),
            fillInBlankDistractors = listOf("ridge", "cliff", "summit", "glacier", "pavement", "bridge", "haystack", "cave", "hilltop", "dune", "reef", "cellar", "staircase", "windmill", "desert")),
    )
}
