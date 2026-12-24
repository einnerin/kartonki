package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Природа и экология (level 4, профессиональный).
 *
 * Set 332: «Природа и экология» — профессиональная экологическая
 * и природоведческая терминология (L4 / RARE+EPIC, преобладает EPIC).
 *
 * Дополняет уже существующие сеты темы «Природа и экология»:
 *   - Set 281 (WordDataEnglishBatch12.kt)    — L1 COMMON/UNCOMMON (sky, sand, jungle…).
 *   - Set 232 (WordDataEnglishExpanded.kt)   — L2 (copse, fjord, tundra…).
 *   - Set 233 (WordDataEnglishExpanded.kt)   — L3 (canopy, symbiosis, ecotone…).
 *
 * Слова setId=332 не пересекаются ни с одним из перечисленных setId
 * (а также с set 49 environment_ecology в WordDataEnglish.kt — проверено grep).
 *
 * Распределение редкости: 8 RARE + 17 EPIC — два смежных уровня шкалы.
 *
 * SemanticGroups (5 × 5):
 *   nature_biomes       — biome, watershed, biosphere, hydrosphere, peatland
 *   nature_evolution    — speciation, refugia, phenology, biota, fauna
 *   nature_processes    — bioaccumulation, eutrophication, sequestration, acidification, salinization
 *   nature_conservation — stewardship, preservation, remediation, restoration, afforestation
 *   nature_diversity    — invasive, threatened, extirpated, fragmented, pristine
 *
 * Word IDs: 33201..33225 (setId × 100 + position).
 */
object WordDataEnglishNatureL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 332, name = "Природа и экология",
            description = "Профессиональная экологическая и природоведческая терминология: биомы, эволюция, охрана природы",
            languagePair = "en-ru",
            topic = "Природа и экология", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ── nature_biomes (5) ─────────────────────────────────────────────

        WordEntity(id = 33201, setId = 332, languagePair = "en-ru", rarity = "RARE",
            original = "biome", transliteration = "[ˈbaɪoʊm]", translation = "биом (крупная природная зона)",
            definition = "A large region of the planet defined by its climate, plants and animals.",
            definitionNative = "Обширная часть планеты со своим климатом, растениями и животными — как тундра.",
            example = "The savannah is a biome with tall grass, few trees and a long dry season.",
            exampleNative = "Саванна — это biome с высокой травой, редкими деревьями и долгим сухим сезоном.",
            pos = "noun", semanticGroup = "nature_biomes",
            fillInBlankExclusions = listOf(33202L, 33203L, 33204L, 33205L),
            fillInBlankDistractors = listOf("glacier", "volcano", "lagoon", "reef", "waterfall", "canyon", "cave", "strait", "geyser", "fjord", "delta", "crater", "predator", "fossil", "harvest", "species", "mineral"),
            quizConflicts = listOf(33209L, 33203L, 33205L)),

        WordEntity(id = 33202, setId = 332, languagePair = "en-ru", rarity = "RARE",
            original = "watershed", transliteration = "[ˈwɔtərˌʃɛd]", translation = "водосборный бассейн",
            definition = "An area of land where every stream and river drains into the same lake or sea.",
            definitionNative = "Территория, с которой все ручьи и реки стекают в одно озеро или море.",
            example = "The lake collects rain and melted snow from a watershed with dozens of streams.",
            exampleNative = "Озеро собирает дождь и талый снег с watershed, где текут десятки ручьёв.",
            pos = "noun", semanticGroup = "nature_biomes",
            fillInBlankExclusions = listOf(33201L, 33203L, 33204L, 33205L),
            fillInBlankDistractors = listOf("seabed", "lagoon", "reef", "harbour", "tide", "current", "coastline", "whirlpool", "geyser", "sandbank", "dune", "desert", "waterfall", "beach", "strait", "drought", "tornado")),

        WordEntity(id = 33203, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "biosphere", transliteration = "[ˈbaɪəˌsfɪr]", translation = "биосфера (область жизни на Земле)",
            definition = "The thin shell of the planet where all living creatures exist together.",
            definitionNative = "Тонкая оболочка нашей планеты, в которой обитают все растения, животные и микробы.",
            example = "The biosphere includes every living thing, from bacteria to blue whales.",
            exampleNative = "В biosphere входят все живые существа — от бактерий до синих китов.",
            pos = "noun", semanticGroup = "nature_biomes",
            fillInBlankExclusions = listOf(33201L, 33202L, 33204L, 33205L),
            fillInBlankDistractors = listOf("hydrosphere", "atmosphere", "stratosphere", "rainforest", "tundra", "savannah", "desert", "seabed", "glacier", "climate", "weather", "ozone layer", "landscape", "harvest", "soil", "coastline", "volcano"),
            quizConflicts = listOf(33201L, 33210L, 33209L, 33204L)),

        WordEntity(id = 33204, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "hydrosphere", transliteration = "[ˈhaɪdrəˌsfɪr]", translation = "гидросфера (вся вода Земли)",
            definition = "All the water on Earth — oceans, rivers, lakes, ice and underground reserves together.",
            definitionNative = "Океаны, реки, озёра, ледники и подземные источники нашей планеты, вместе взятые.",
            example = "Oceans, rivers, lakes and glaciers are all part of the Earth's hydrosphere.",
            exampleNative = "Океаны, реки, озёра и ледники — всё это часть hydrosphere Земли.",
            pos = "noun", semanticGroup = "nature_biomes",
            fillInBlankExclusions = listOf(33201L, 33202L, 33203L, 33205L),
            fillInBlankDistractors = listOf("atmosphere", "stratosphere", "lithosphere", "troposphere", "core", "mantle", "orbit", "ozone layer", "gravity", "vegetation", "wildlife", "fauna", "flora", "magnetic field", "axis", "population", "soil"),
            quizConflicts = listOf(33203L)),

        WordEntity(id = 33205, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "peatland", transliteration = "[ˈpitlænd]", translation = "торфяник / торфяное болото",
            definition = "A wet, spongy area where dead plants pile up and slowly turn into dark, soft fuel.",
            definitionNative = "Влажная мшистая местность, где мёртвые растения слой за слоем превращаются в тёмное мягкое топливо.",
            example = "Walking on the peatland feels like stepping on a wet, mossy sponge.",
            exampleNative = "Идти по peatland — всё равно что ступать по мокрой мшистой губке.",
            pos = "noun", semanticGroup = "nature_biomes",
            fillInBlankExclusions = listOf(33201L, 33202L, 33203L, 33204L),
            fillInBlankDistractors = listOf("glacier", "desert", "dune", "cliff", "volcano", "savannah", "iceberg", "gravel", "pavement", "reef", "quarry", "plateau", "lava", "vineyard", "motorway", "summit", "boulder"),
            quizConflicts = listOf(33201L)),

        // ── nature_evolution (5) ──────────────────────────────────────────

        WordEntity(id = 33206, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "speciation", transliteration = "[ˌspiʃiˈeɪʃən]", translation = "видообразование",
            definition = "The slow process by which one population splits into two that can no longer breed together.",
            definitionNative = "Медленный процесс, когда одна популяция делится на две, и они уже не могут скрещиваться.",
            example = "On separate islands, speciation slowly turned one kind of finch into several.",
            exampleNative = "На отдельных островах speciation постепенно превратило один вид вьюрков в несколько.",
            pos = "noun", semanticGroup = "nature_evolution",
            fillInBlankExclusions = listOf(33207L, 33208L, 33209L, 33210L),
            fillInBlankDistractors = listOf("migration", "hibernation", "extinction", "pollination", "predation", "camouflage", "photosynthesis", "erosion", "hunting", "nesting", "deforestation", "navigation", "conservation", "pollution", "overfishing", "poaching", "irrigation")),

        WordEntity(id = 33207, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "refugia", transliteration = "[rɪˈfjuʤiə]", translation = "рефугиумы (природные убежища)",
            definition = "Small surviving habitats where rare species hold out during ice ages or droughts.",
            definitionNative = "Небольшие сохранившиеся участки, где редкие виды пережидают оледенение или засуху.",
            example = "During the last ice age, many forest trees survived only in warm, sheltered refugia.",
            exampleNative = "Во время последнего ледникового периода многие лесные деревья уцелели лишь в тёплых укромных refugia.",
            pos = "noun", semanticGroup = "nature_evolution",
            fillInBlankExclusions = listOf(33206L, 33208L, 33209L, 33210L),
            fillInBlankDistractors = listOf("glaciers", "icebergs", "blizzards", "snowdrifts", "trenches", "seabeds", "summits", "lagoons", "geysers", "reefs", "avalanches", "burrows", "nests", "dens", "caves", "stables", "moraines")),

        WordEntity(id = 33208, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "phenology", transliteration = "[fɪˈnɑləʤi]", translation = "фенология (наука о сезонных явлениях)",
            definition = "The study of how plants and animals time their seasonal events year after year.",
            definitionNative = "Изучение того, когда из года в год цветут растения, прилетают птицы и просыпаются звери.",
            example = "In phenology, scientists record when flowers open and birds return each spring.",
            exampleNative = "В phenology учёные отмечают, когда каждую весну раскрываются цветы и возвращаются птицы.",
            pos = "noun", semanticGroup = "nature_evolution",
            fillInBlankExclusions = listOf(33206L, 33207L, 33209L, 33210L),
            fillInBlankDistractors = listOf("geology", "astronomy", "chemistry", "archaeology", "genetics", "anatomy", "virology", "mineralogy", "oceanography", "seismology", "palaeontology", "physics", "linguistics", "metallurgy", "cartography", "volcanology", "pharmacology")),

        WordEntity(id = 33209, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "biota", transliteration = "[baɪˈoʊtə]", translation = "биота (флора и фауна региона)",
            definition = "The full collection of plants, animals and microbes living in one specific area.",
            definitionNative = "Полная совокупность растений, животных и микробов, обитающих в одной конкретной местности.",
            example = "The lake's biota includes tiny algae, bacteria, frogs and large pike.",
            exampleNative = "В biota озера входят крошечные водоросли, бактерии, лягушки и крупные щуки.",
            pos = "noun", semanticGroup = "nature_evolution",
            fillInBlankExclusions = listOf(33206L, 33207L, 33208L, 33210L),
            fillInBlankDistractors = listOf("temperature", "depth", "surface", "current", "climate", "weather", "geology", "erosion", "salinity", "hydrology", "tide", "reflection", "location", "acidity", "evaporation", "drainage", "geography"),
            quizConflicts = listOf(33201L, 33210L, 33203L)),

        WordEntity(id = 33210, setId = 332, languagePair = "en-ru", rarity = "RARE",
            original = "fauna", transliteration = "[ˈfɔnə]", translation = "фауна (животный мир региона)",
            definition = "All the animal life of a particular region, period or environment.",
            definitionNative = "Все звери, птицы, рыбы и насекомые, обитающие в определённой местности.",
            example = "Kangaroos, koalas and emus are part of Australia's unique fauna.",
            exampleNative = "Кенгуру, коалы и эму — часть уникальной fauna Австралии.",
            pos = "noun", semanticGroup = "nature_evolution",
            fillInBlankExclusions = listOf(33206L, 33207L, 33208L, 33209L),
            fillInBlankDistractors = listOf("flora", "vegetation", "climate", "coastline", "architecture", "geology", "weather", "soil", "agriculture", "literature", "seabed", "atmosphere", "terrain", "economy", "music", "shoreline", "hydrosphere"),
            quizConflicts = listOf(33209L, 33203L)),

        // ── nature_processes (5) ──────────────────────────────────────────

        WordEntity(id = 33211, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "bioaccumulation", transliteration = "[ˌbaɪoʊəˌkjumjəˈleɪʃən]", translation = "биоаккумуляция (накопление токсинов в организме)",
            definition = "The slow build-up of toxic chemicals inside an animal as it eats contaminated prey.",
            definitionNative = "Постепенный рост количества яда в теле животного, которое ест заражённую добычу.",
            example = "Through bioaccumulation, mercury slowly builds up in the bodies of large tuna.",
            exampleNative = "В результате bioaccumulation ртуть постепенно накапливается в организме крупных тунцов.",
            pos = "noun", semanticGroup = "nature_processes",
            fillInBlankExclusions = listOf(33212L, 33213L, 33214L, 33215L),
            fillInBlankDistractors = listOf("photosynthesis", "pollination", "hibernation", "evaporation", "erosion", "migration", "reproduction", "camouflage", "germination", "fermentation", "condensation", "deforestation", "irrigation", "recycling", "reforestation", "desertification", "domestication"),
            quizConflicts = listOf(33212L, 33213L, 33215L)),

        WordEntity(id = 33212, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "eutrophication", transliteration = "[juːˌtroʊfɪˈkeɪʃən]", translation = "эвтрофикация (чрезмерное цветение водоёма)",
            definition = "The overloading of a lake with nutrients, so that algae bloom and fish suffocate.",
            definitionNative = "Переизбыток удобрений в озере, из-за которого оно зарастает зелёной тиной, а рыба задыхается.",
            example = "Fertiliser washed into the lake caused eutrophication: algae spread and the fish died.",
            exampleNative = "Удобрения, смытые в озеро, вызвали eutrophication: водоросли разрослись, и рыба погибла.",
            pos = "noun", semanticGroup = "nature_processes",
            fillInBlankExclusions = listOf(33211L, 33213L, 33214L, 33215L),
            fillInBlankDistractors = listOf("evaporation", "erosion", "drought", "overfishing", "freezing", "condensation", "hibernation", "migration", "pollination", "deforestation", "desertification", "irrigation", "global warming", "landslides", "afforestation", "urbanisation", "speciation"),
            quizConflicts = listOf(33211L, 33214L, 33215L)),

        WordEntity(id = 33213, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "sequestration", transliteration = "[ˌsiːkwɪˈstreɪʃən]", translation = "связывание / поглощение (углерода)",
            definition = "The capture and long-term storage of carbon dioxide in trees, soil or rocks.",
            definitionNative = "Захват CO2 из воздуха и его долгое хранение в деревьях, почве или горных породах.",
            example = "Forests are vital for carbon sequestration because trees lock it away in their wood.",
            exampleNative = "Леса жизненно важны для sequestration углерода, потому что деревья запирают его в своей древесине.",
            pos = "noun", semanticGroup = "nature_processes",
            fillInBlankExclusions = listOf(33211L, 33212L, 33214L, 33215L),
            fillInBlankDistractors = listOf("mining", "combustion", "poisoning", "leakage", "taxation", "depletion", "copying", "manufacturing", "welding", "smuggling", "printing", "refining", "pollution", "corrosion", "evaporation", "erosion"),
            quizConflicts = listOf(33211L)),

        WordEntity(id = 33214, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "acidification", transliteration = "[əˌsɪdɪfɪˈkeɪʃən]", translation = "закисление (океана, почвы)",
            definition = "The drop in water or soil pH that harms shells, coral and many tiny creatures.",
            definitionNative = "Снижение pH в море или в земле, которое вредит ракушкам, кораллам и мелким организмам.",
            example = "Rising CO2 levels cause ocean acidification, which eats away at coral and shells.",
            exampleNative = "Рост уровня CO2 вызывает acidification океана, которое разъедает кораллы и раковины.",
            pos = "noun", semanticGroup = "nature_processes",
            fillInBlankExclusions = listOf(33211L, 33212L, 33213L, 33215L),
            fillInBlankDistractors = listOf("conservation", "exploration", "navigation", "evaporation", "cooling", "circulation", "transport", "tourism", "sailing", "preservation", "restoration", "stewardship", "biodiversity", "mapping", "research", "wildlife", "photography"),
            quizConflicts = listOf(33212L, 33215L)),

        WordEntity(id = 33215, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "salinization", transliteration = "[ˌsælɪnɪˈzeɪʃən]", translation = "засоление (почвы или воды)",
            definition = "The harmful build-up of salt in soil that ruins fields for future crops.",
            definitionNative = "Порча земли от плохого полива: на ней выступает белый налёт, и поля перестают давать урожай.",
            example = "Years of irrigation with salty water led to salinization, and nothing grew in the fields.",
            exampleNative = "Годы полива солёной водой привели к salinization, и на полях ничего не росло.",
            pos = "noun", semanticGroup = "nature_processes",
            fillInBlankExclusions = listOf(33211L, 33212L, 33213L, 33214L),
            quizConflicts = listOf(33211L, 33212L, 33214L),
            fillInBlankDistractors = listOf("hibernation", "migration", "pollination", "condensation", "photosynthesis", "overfishing", "afforestation", "germination", "fermentation", "reforestation", "hunting", "speciation", "predation", "avalanches", "earthquakes", "glaciation")),

        // ── nature_conservation (5) ───────────────────────────────────────

        WordEntity(id = 33216, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "stewardship", transliteration = "[ˈstuərdʃɪp]", translation = "ответственное управление (природой)",
            definition = "The careful, responsible looking-after of land and natural resources for the future.",
            definitionNative = "Бережная забота о земле, лесах и реках ради тех, кто будет жить после нас.",
            example = "Under the farmer's careful stewardship, the land stayed healthy for his grandchildren.",
            exampleNative = "Под заботливым stewardship фермера земля осталась здоровой для его внуков.",
            pos = "noun", semanticGroup = "nature_conservation",
            fillInBlankExclusions = listOf(33217L, 33218L, 33219L, 33220L),
            quizConflicts = listOf(33217L, 33218L, 33219L),
            fillInBlankDistractors = listOf("pollution", "deforestation", "overgrazing", "destruction", "erosion", "contamination", "invasion", "neglect", "abandonment", "vandalism", "trespassing", "eviction", "demolition", "extinction", "hibernation", "migration")),

        WordEntity(id = 33217, setId = 332, languagePair = "en-ru", rarity = "RARE",
            original = "preservation", transliteration = "[ˌprɛzərˈveɪʃən]", translation = "сохранение (в нетронутом виде)",
            definition = "Keeping a place exactly as it is, without letting people use or change it.",
            definitionNative = "Охрана леса или озера, при которой там нельзя ничего строить, добывать или менять.",
            example = "The preservation of this ancient forest means no roads, no logging and no building.",
            exampleNative = "Для этого древнего леса preservation означает: ни дорог, ни вырубки, ни строительства.",
            pos = "noun", semanticGroup = "nature_conservation",
            fillInBlankExclusions = listOf(33216L, 33218L, 33219L, 33220L),
            quizConflicts = listOf(33216L, 33225L, 33218L, 33219L),
            fillInBlankDistractors = listOf("destruction", "clearance", "pollution", "harvesting", "fragmentation", "exploitation", "colonisation", "invasion", "urbanisation", "settlement", "development", "evaporation", "migration", "hibernation", "deforestation")),

        WordEntity(id = 33218, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "remediation", transliteration = "[rɪˌmiːdiˈeɪʃən]", translation = "очистка / устранение загрязнения",
            definition = "The process of cleaning up polluted soil, water or air to make it safe again.",
            definitionNative = "Работы, после которых отравленная почва, вода или воздух снова становятся безопасными.",
            example = "After the oil spill, the beach needed months of remediation before swimmers could return.",
            exampleNative = "После разлива нефти пляжу понадобились месяцы remediation, прежде чем купальщики смогли вернуться.",
            pos = "noun", semanticGroup = "nature_conservation",
            fillInBlankExclusions = listOf(33216L, 33217L, 33219L, 33220L),
            fillInBlankDistractors = listOf("irrigation", "pollination", "fermentation", "navigation", "afforestation", "cultivation", "hibernation", "contamination", "harvesting", "migration", "predation", "germination", "speciation", "fishing", "erosion", "drought", "overfishing"),
            quizConflicts = listOf(33216L, 33217L, 33219L)),

        WordEntity(id = 33219, setId = 332, languagePair = "en-ru", rarity = "RARE",
            original = "restoration", transliteration = "[ˌrɛstəˈreɪʃən]", translation = "восстановление (экосистемы)",
            definition = "Bringing a damaged ecosystem back to its earlier healthy condition.",
            definitionNative = "Возвращение пострадавшего болота, леса или реки к прежнему здоровому состоянию.",
            example = "Thanks to careful restoration, the dead river is full of fish again.",
            exampleNative = "Благодаря тщательной restoration мёртвая река снова полна рыбы.",
            pos = "noun", semanticGroup = "nature_conservation",
            fillInBlankExclusions = listOf(33216L, 33217L, 33218L, 33220L),
            fillInBlankDistractors = listOf("pollution", "contamination", "overfishing", "drought", "poaching", "neglect", "erosion", "hunting", "evaporation", "deforestation", "acidification", "salinization", "eutrophication", "urbanisation", "fragmentation", "dumping", "mining"),
            quizConflicts = listOf(33216L, 33217L, 33218L, 33220L)),

        WordEntity(id = 33220, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "afforestation", transliteration = "[əˌfɔrəˈsteɪʃən]", translation = "облесение / лесоразведение",
            definition = "Planting thousands of trees on land that has had none for a long time.",
            definitionNative = "Посадка множества деревьев там, где их давно не было.",
            example = "The afforestation project covered the bare hills with young pines.",
            exampleNative = "Проект по afforestation покрыл голые холмы молодыми соснами.",
            pos = "noun", semanticGroup = "nature_conservation",
            fillInBlankExclusions = listOf(33216L, 33217L, 33218L, 33219L),
            fillInBlankDistractors = listOf("irrigation", "mining", "housing", "bridge", "drainage", "railway", "fishing", "demolition", "dam", "recycling", "excavation", "tunnel", "motorway", "canal", "beekeeping", "deforestation", "logging"),
            quizConflicts = listOf(33219L)),

        // ── nature_diversity (5) ──────────────────────────────────────────

        WordEntity(id = 33221, setId = 332, languagePair = "en-ru", rarity = "RARE",
            original = "invasive", transliteration = "[ɪnˈveɪsɪv]", translation = "инвазивный (агрессивно расселяющийся)",
            definition = "Brought from far away and spreading aggressively, pushing out the local species.",
            definitionNative = "Чужой для этих мест и быстро захватывающий землю у местных растений и животных.",
            example = "This plant from overseas is so invasive that it has choked all the native flowers.",
            exampleNative = "Это заморское растение настолько invasive, что заглушило все местные цветы.",
            pos = "adjective", semanticGroup = "nature_diversity",
            fillInBlankExclusions = listOf(33222L, 33223L, 33224L, 33225L),
            fillInBlankDistractors = listOf("rare", "delicate", "harmless", "fragile", "edible", "tasty", "fragrant", "endangered", "slow", "scarce", "vulnerable", "dormant", "withered", "beneficial", "tiny", "pale", "threatened")),

        WordEntity(id = 33222, setId = 332, languagePair = "en-ru", rarity = "RARE",
            original = "threatened", transliteration = "[ˈθrɛtənd]", translation = "находящийся под угрозой (вид)",
            definition = "Likely to become endangered soon if the present harm to the species continues.",
            definitionNative = "Рискующий исчезнуть в ближайшем будущем, если вред для него не прекратится.",
            example = "Few of these birds are left, so the species is officially threatened.",
            exampleNative = "Этих птиц осталось мало, поэтому вид официально признан threatened.",
            pos = "adjective", semanticGroup = "nature_diversity",
            fillInBlankExclusions = listOf(33221L, 33223L, 33224L, 33225L),
            fillInBlankDistractors = listOf("widespread", "abundant", "invasive", "harmless", "nocturnal", "migratory", "common", "thriving", "domesticated", "poisonous", "numerous", "aggressive", "tame", "colourful", "plentiful", "dominant", "noisy"),
            quizConflicts = listOf(33224L, 33223L)),

        WordEntity(id = 33223, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "extirpated", transliteration = "[ˈɛkstərˌpeɪtɪd]", translation = "истреблённый (на конкретной территории)",
            definition = "Wiped out completely from one specific area, though still alive elsewhere.",
            definitionNative = "Полностью уничтоженный в одной местности, но ещё живущий в других краях.",
            example = "Hunters killed every wolf, so the species was extirpated from the island.",
            exampleNative = "Охотники перебили всех волков, поэтому вид был extirpated на острове.",
            pos = "adjective", semanticGroup = "nature_diversity",
            fillInBlankExclusions = listOf(33221L, 33222L, 33224L, 33225L),
            fillInBlankDistractors = listOf("imported", "exported", "rescued", "released", "descended", "protected", "evacuated", "transported", "sheltered", "borrowed", "gathered", "hidden", "harvested", "inherited", "bred", "purchased", "launched"),
            quizConflicts = listOf(33222L)),

        WordEntity(id = 33224, setId = 332, languagePair = "en-ru", rarity = "RARE",
            original = "fragmented", transliteration = "[ˈfræɡməntɪd]", translation = "раздробленный (о среде обитания)",
            definition = "Broken into small isolated patches by roads, fields or human settlements.",
            definitionNative = "Разбитый дорогами, полями или поселениями человека на мелкие изолированные участки.",
            example = "New motorways left the forest fragmented, so bears cannot reach each other.",
            exampleNative = "Из-за новых автомагистралей лес стал fragmented, и медведи не могут добраться друг до друга.",
            pos = "adjective", semanticGroup = "nature_diversity",
            fillInBlankExclusions = listOf(33221L, 33222L, 33223L, 33225L),
            fillInBlankDistractors = listOf("untouched", "intact", "pristine", "connected", "dense", "evergreen", "fertile", "protected", "united", "lush", "unspoiled", "thriving", "shady", "fragrant", "enlarged", "spacious", "blooming"),
            quizConflicts = listOf(33222L)),

        WordEntity(id = 33225, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "pristine", transliteration = "[prɪsˈtin]", translation = "первозданный / нетронутый",
            definition = "Still in its original natural state, never spoiled by human activity.",
            definitionNative = "Сохранившийся в исходном природном виде, не испорченный человеком.",
            example = "The island is uninhabited, and its pristine beaches have never seen litter or hotels.",
            exampleNative = "Остров необитаем, и его pristine пляжи никогда не видели ни мусора, ни отелей.",
            pos = "adjective", semanticGroup = "nature_diversity",
            fillInBlankExclusions = listOf(33221L, 33222L, 33223L, 33224L),
            fillInBlankDistractors = listOf("crowded", "polluted", "noisy", "overcrowded", "littered", "commercial", "artificial", "urban", "contaminated", "popular", "fashionable", "concrete", "industrial", "congested", "filthy", "damaged", "bustling"),
            quizConflicts = listOf(33217L)),
    )
}
