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
            description = "Как устроены экосистемы: биомы, связи видов, восстановление природы",
            languagePair = "en-ru",
            topic = "Природа и экология", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ── nature_biomes (5) ─────────────────────────────────────────────

        WordEntity(id = 33201, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "biome", transliteration = "[ˈbaɪˌoʊm]", translation = "биом (крупная природная зона)",
            definition = "A large region of the planet defined by its climate, plants and animals.",
            definitionNative = "Обширная часть планеты со своим климатом, растениями и животными, например тундра.",
            example = "The savanna is a biome with tall grass, few trees and a dry season.",
            exampleNative = "Саванна — это biome с высокой травой, редкими деревьями и сухим сезоном.",
            pos = "noun", semanticGroup = "eco_zones",
            quizConflicts = listOf(33203L),
            fillInBlankDistractors = listOf("glacier", "volcano", "lagoon", "reef", "waterfall", "canyon", "cave", "strait", "geyser", "fjord", "crater", "predator", "fossil", "harvest", "mineral")),

        WordEntity(id = 33202, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "watershed", transliteration = "[ˈwɔtərˌʃɛd]", translation = "водосборный бассейн",
            definition = "An area of land where all the rain drains into the same river, lake or sea.",
            definitionNative = "Территория, с которой дожди и талый снег стекают в одну реку, озеро или море.",
            example = "The lake collects rain and melted snow from a watershed with dozens of streams.",
            exampleNative = "Озеро собирает дождевую и талую воду с watershed, где текут десятки ручьёв.",
            pos = "noun", semanticGroup = "eco_zones",
            quizConflicts = listOf(33216L),
            fillInBlankDistractors = listOf("floe", "geyser", "fissure", "dune", "boulder", "burrow", "reef", "strait", "mirage", "cistern", "knoll", "jetty", "sandbank", "whirlpool", "seabed")),

        WordEntity(id = 33203, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "biosphere", transliteration = "[ˈbaɪoʊˌsfɪr]", translation = "биосфера (область жизни на Земле)",
            definition = "The thin shell of the planet where all living creatures exist together.",
            definitionNative = "Тонкая оболочка нашей планеты, в которой обитают все растения, животные и микробы.",
            example = "The biosphere includes every living thing, from bacteria to blue whales.",
            exampleNative = "В biosphere входят все живые существа — от бактерий до синих китов.",
            pos = "noun", semanticGroup = "eco_big_picture",
            quizConflicts = listOf(33201L, 33204L, 33211L),
            fillInBlankDistractors = listOf("stratosphere", "thermosphere", "ionosphere", "lithosphere", "asthenosphere", "magnetosphere", "mesosphere", "mantle", "permafrost", "tundra", "taiga", "undergrowth", "savanna", "estuary", "steppe")),

        WordEntity(id = 33204, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "hydrosphere", transliteration = "[ˈhaɪdrəˌsfɪr]", translation = "гидросфера (вся вода Земли)",
            definition = "All the water on Earth — oceans, rivers, lakes, ice and underground reserves together.",
            definitionNative = "Океаны, реки, озёра, ледники и подземные запасы нашей планеты, вместе взятые.",
            example = "Most of the Earth's hydrosphere is salt water in the oceans.",
            exampleNative = "Большая часть hydrosphere Земли — это солёная вода океанов.",
            pos = "noun", semanticGroup = "eco_big_picture",
            quizConflicts = listOf(33203L),
            fillInBlankDistractors = listOf("stratosphere", "troposphere", "ionosphere", "lithosphere", "asthenosphere", "magnetosphere", "mantle", "crust", "bedrock", "permafrost", "basalt", "granite", "methane", "sulfur", "vegetation")),

        WordEntity(id = 33205, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "speciation", transliteration = "[ˌspiʃiˈeɪʃən]", translation = "видообразование",
            definition = "The slow process by which one population becomes two that can no longer breed together.",
            definitionNative = "Медленное разделение одной популяции на две, которые уже не могут скрещиваться.",
            example = "On separate islands, speciation slowly turned one kind of finch into several.",
            exampleNative = "На отдельных островах speciation постепенно превратило один вид вьюрков в несколько.",
            pos = "noun", semanticGroup = "eco_processes",
            quizConflicts = listOf(33214L),
            fillInBlankDistractors = listOf("hibernation", "extinction", "pollination", "photosynthesis", "erosion", "farming", "deforestation", "pollution", "overfishing", "poaching", "irrigation", "camouflage", "tourism", "logging", "navigation")),

        // ── nature_evolution (5) ──────────────────────────────────────────

        WordEntity(id = 33206, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "stewardship", transliteration = "[ˈstuərdˌʃɪp]", translation = "ответственное управление (природой)",
            definition = "The responsible, long-term protection and management of land, forests and water.",
            definitionNative = "Бережная забота о земле, лесах и реках ради тех, кто будет жить после нас.",
            example = "Under her family's stewardship, the old forest stayed healthy for a hundred years.",
            exampleNative = "Под stewardship её семьи старый лес сто лет оставался здоровым.",
            pos = "noun", semanticGroup = "eco_care",
            quizConflicts = listOf(33207L),
            fillInBlankDistractors = listOf("pollution", "deforestation", "destruction", "erosion", "pollination", "evaporation", "vandalism", "demolition", "extinction", "hibernation", "migration", "poaching", "contamination", "trespassing", "overgrazing")),

        WordEntity(id = 33207, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "reforestation", transliteration = "[ˌrifɔrəsˈteɪʃən]", translation = "лесовосстановление",
            definition = "Planting young trees again on land where woods were cut down or burned.",
            definitionNative = "Когда на месте вырубок и пожарищ снова сажают молодые деревья.",
            example = "Thanks to reforestation, the burned hills are green with young trees again.",
            exampleNative = "Благодаря reforestation выгоревшие холмы снова зелёные от молодых деревьев.",
            pos = "noun", semanticGroup = "eco_care",
            quizConflicts = listOf(33206L, 33214L),
            fillInBlankDistractors = listOf("desertification", "salinization", "incineration", "overfishing", "erosion", "acidification", "deforestation", "contamination", "depletion", "combustion", "poaching", "overpopulation", "extinction", "drought", "bioluminescence")),

        WordEntity(id = 33208, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "pristine", transliteration = "[ˈprɪstin]", translation = "первозданный, нетронутый",
            definition = "Still in its original natural state, never spoiled by human activity.",
            definitionNative = "Оставшийся таким, как был до людей: без мусора, построек и следов техники.",
            example = "The island is uninhabited, and its pristine beaches have never seen litter or hotels.",
            exampleNative = "Остров необитаем, и его pristine пляжи никогда не видели ни мусора, ни отелей.",
            pos = "adjective", semanticGroup = "eco_care",
            fillInBlankDistractors = listOf("landlocked", "residential", "hectic", "groomed", "refurbished", "overpriced", "prefabricated", "threadbare", "all-inclusive", "self-catering", "corporate", "monetized", "overcrowded", "bustling", "urban")),

        WordEntity(id = 33209, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "canopy", transliteration = "[ˈkænəpi]", translation = "полог (верхний ярус леса)",
            definition = "The uppermost layer of tree branches in a forest.",
            definitionNative = "Сплошная крыша из крон и веток высоко над головой в густых джунглях.",
            example = "Little sunlight reaches the ground through the thick canopy of the rainforest.",
            exampleNative = "Сквозь густой canopy тропического леса до земли доходит мало солнечного света.",
            pos = "noun", semanticGroup = "eco_zones",
            quizConflicts = listOf(33211L),
            fillInBlankDistractors = listOf("bark", "sap", "bedrock", "loam", "silt", "sediment", "gravel", "limestone", "groundwater", "permafrost", "plumage", "rhizome", "trunk", "fauna", "runoff")),

        WordEntity(id = 33210, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "dormancy", transliteration = "[ˈdɔrmənsi]", translation = "состояние покоя (у растений)",
            definition = "A resting state in which a seed or bud is alive but does not grow.",
            definitionNative = "Время, когда семя или почка живы, но не растут и ждут тепла.",
            example = "The seeds stay in dormancy all winter and begin to grow when spring comes.",
            exampleNative = "Всю зиму семена остаются в dormancy, а с приходом весны начинают расти.",
            pos = "noun", semanticGroup = "eco_processes",
            fillInBlankDistractors = listOf("pollination", "photosynthesis", "combustion", "decomposition", "speciation", "foraging", "condensation", "evaporation", "transpiration", "migration", "irrigation", "eruption", "bioluminescence", "efflorescence", "courtship")),

        // ── nature_processes (5) ──────────────────────────────────────────

        WordEntity(id = 33211, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "biomass", transliteration = "[ˈbaɪəˌmæs]", translation = "биомасса",
            definition = "The total weight of all living things in a given area, from insects to trees.",
            definitionNative = "Сколько весят все растения, животные и микробы в лесу или пруду, если сложить их вместе.",
            example = "Trees make up most of the forest's biomass, far outweighing all its animals.",
            exampleNative = "Деревья составляют большую часть biomass леса и весят намного больше всех его животных.",
            pos = "noun", semanticGroup = "eco_big_picture",
            quizConflicts = listOf(33203L, 33209L),
            fillInBlankDistractors = listOf("fauna", "prey", "salinity", "runoff", "sediment", "groundwater", "bedrock", "plumage", "precipitation", "erosion", "hibernation", "silt", "permafrost", "speciation", "pollination")),

        WordEntity(id = 33212, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "symbiosis", transliteration = "[ˌsɪmbaɪˈoʊsəs]", translation = "симбиоз",
            definition = "A close, long-lasting partnership between two different species living side by side.",
            definitionNative = "Когда два разных вида подолгу живут вместе и тесно связаны друг с другом.",
            example = "Lichen is a fungus and an alga living together in close symbiosis.",
            exampleNative = "Лишайник — это гриб и водоросль, живущие вместе в тесном symbiosis.",
            pos = "noun", semanticGroup = "eco_relations",
            quizConflicts = listOf(33213L, 33218L),
            fillInBlankDistractors = listOf("predation", "camouflage", "hibernation", "photosynthesis", "pollination", "migration", "extinction", "erosion", "deforestation", "irrigation", "decomposition", "evaporation", "navigation", "pollution", "germination")),

        WordEntity(id = 33213, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "bioluminescence", transliteration = "[ˌbaɪoʊˌlumɪˈnɛsəns]", translation = "биолюминесценция",
            definition = "Light that a living creature makes in its own body.",
            definitionNative = "Холодный свет, который живые организмы вырабатывают в собственном теле.",
            example = "Fireflies and some deep-sea fish glow in the dark thanks to bioluminescence.",
            exampleNative = "Светлячки и некоторые глубоководные рыбы светятся в темноте благодаря bioluminescence.",
            pos = "noun", semanticGroup = "eco_processes",
            quizConflicts = listOf(33212L),
            fillInBlankDistractors = listOf("photosynthesis", "camouflage", "echolocation", "hibernation", "decomposition", "plumage", "pollination", "migration", "foraging", "predation", "erosion", "germination", "evaporation", "irrigation", "gravity")),

        WordEntity(id = 33214, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "succession", transliteration = "[səkˈsɛʃən]", translation = "сукцессия (смена экосистем)",
            definition = "The gradual replacement of one natural community by another in the same place over years.",
            definitionNative = "Когда на голом месте сначала растёт трава, потом кусты, а через годы — деревья.",
            example = "The abandoned farm is slowly turning back into forest through natural succession.",
            exampleNative = "Заброшенная ферма постепенно снова превращается в лес благодаря естественной succession.",
            pos = "noun", semanticGroup = "eco_processes",
            quizConflicts = listOf(33205L, 33207L),
            fillInBlankDistractors = listOf("desertification", "salinization", "camouflage", "bioluminescence", "combustion", "erosion", "extinction", "hibernation", "depletion", "eruption", "condensation", "acidification", "magnetism", "contamination", "evaporation")),

        WordEntity(id = 33215, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "apex predator", transliteration = "[ˈeɪˌpɛks ˈprɛdətər]", translation = "высший хищник",
            definition = "An animal at the top of the food chain that no other animal hunts.",
            definitionNative = "Тот, кто охотится на других, а на него самого не охотится ни один зверь.",
            example = "The orca is an apex predator that hunts seals and even large sharks.",
            exampleNative = "Косатка — это apex predator, который охотится на тюленей и даже на крупных акул.",
            pos = "noun", semanticGroup = "eco_relations",
            fillInBlankDistractors = listOf("amphibian", "arthropod", "arachnid", "invertebrate", "echidna", "ocelot", "ibex", "okapi", "aardvark", "opossum", "anchovy", "axolotl", "anglerfish", "octopus", "albatross")),

        // ── nature_conservation (5) ───────────────────────────────────────

        WordEntity(id = 33216, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "bog", transliteration = "[bɔg]", translation = "торфяное болото, трясина",
            definition = "Soft, wet, spongy ground with moss, too weak to walk on safely.",
            definitionNative = "Мокрое мягкое место со мхом, где нога проваливается и легко остаться без сапога.",
            example = "Walk only on the wooden path, or your boots will sink into the bog.",
            exampleNative = "Идите только по деревянной дорожке, иначе ваши ботинки увязнут в bog.",
            pos = "noun", semanticGroup = "eco_zones",
            quizConflicts = listOf(33202L),
            fillInBlankDistractors = listOf("bedrock", "granite", "basalt", "limestone", "boulder", "crag", "outcrop", "escarpment", "canopy", "slate", "sandstone", "quartz", "obsidian", "schist", "cliff")),

        WordEntity(id = 33217, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "salinization", transliteration = "[ˌsælənəˈzeɪʃən]", translation = "засоление (почвы)",
            definition = "A harmful build-up of salt in soil, so that crops can no longer grow.",
            definitionNative = "Беда орошаемых полей: земля покрывается белым налётом, и урожай гибнет.",
            example = "Salty irrigation water caused salinization, and nothing grew in the fields anymore.",
            exampleNative = "Солёная вода для полива вызвала salinization, и на полях больше ничего не росло.",
            pos = "noun", semanticGroup = "eco_damage",
            quizConflicts = listOf(33222L, 33224L),
            fillInBlankDistractors = listOf("germination", "pollination", "photosynthesis", "reforestation", "afforestation", "overfishing", "speciation", "hibernation", "combustion", "bioluminescence", "poaching", "overpopulation", "incineration", "foraging", "magnetism")),

        WordEntity(id = 33218, setId = 332, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mutualism", transliteration = "[ˈmjuʧuəˌlɪzəm]", translation = "мутуализм",
            definition = "A relationship between two species in which both sides gain something.",
            definitionNative = "Отношения двух видов, от которых выигрывают оба: никто никому не вредит.",
            example = "Bees and flowers are a perfect example of mutualism: both sides benefit.",
            exampleNative = "Пчёлы и цветы — идеальный пример mutualism: выгоду получают обе стороны.",
            pos = "noun", semanticGroup = "eco_relations",
            quizConflicts = listOf(33212L),
            fillInBlankDistractors = listOf("commensalism", "dormancy", "speciation", "bioluminescence", "biomimicry", "bioaccumulation", "monoculture", "eutrophication", "allelopathy", "atavism", "torpor", "diapause", "sequestration", "afforestation", "remediation")),

        WordEntity(id = 33219, setId = 332, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "trophic", transliteration = "[ˈtroʊfɪk]", translation = "трофический (пищевой)",
            definition = "Relating to who eats whom in nature and how energy passes along.",
            definitionNative = "Связанный с тем, кто кого ест в природе и откуда организмы берут энергию.",
            example = "Plants form the first trophic level, and animals that eat them form the second.",
            exampleNative = "Растения образуют первый trophic уровень, а животные, которые их едят, — второй.",
            pos = "adjective", semanticGroup = "eco_relations",
            fillInBlankDistractors = listOf("glacial", "seismic", "tectonic", "alluvial", "boreal", "crepuscular", "geothermal", "stellar", "subarctic", "oceanic", "equatorial", "deciduous", "barometric", "monsoonal", "periglacial")),

        WordEntity(id = 33220, setId = 332, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Anthropocene", transliteration = "[ˈænθrəpəˌsin]", translation = "антропоцен (эпоха человека)",
            definition = "Our present age, when people are strongly changing the Earth's climate and nature.",
            definitionNative = "Наше время, когда люди заметно меняют климат, природу и саму Землю.",
            example = "Some scientists call our time the Anthropocene because humans have changed the planet.",
            exampleNative = "Некоторые учёные называют наше время Anthropocene, потому что люди изменили планету.",
            pos = "noun", semanticGroup = "eco_big_picture",
            fillInBlankDistractors = listOf("Pleistocene", "Reformation", "Enlightenment", "Regency", "Interregnum", "Inquisition", "Hegira", "Jubilee", "Crusades", "Renaissance", "Jurassic", "Cretaceous", "Triassic", "Bronze Age", "Exodus")),

        // ── nature_diversity (5) ──────────────────────────────────────────

        WordEntity(id = 33221, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "terrestrial", transliteration = "[təˈrɛstriəl]", translation = "наземный, сухопутный",
            definition = "Living on land rather than in water or in the air.",
            definitionNative = "О животных, которые ходят и ползают по твёрдой почве, а не плавают и не летают.",
            example = "Tadpoles live in water, but many adult toads are terrestrial animals.",
            exampleNative = "Головастики живут в воде, а многие взрослые жабы — terrestrial животные.",
            pos = "adjective", semanticGroup = "eco_zones",
            fillInBlankDistractors = listOf("aquatic", "oceanic", "tidal", "maritime", "offshore", "nautical", "hirsute", "embryonic", "inorganic", "invertebrate", "extinct", "anaerobic", "microscopic", "winged", "feathered")),

        WordEntity(id = 33222, setId = 332, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "eutrophication", transliteration = "[juˌtroʊfəˈkeɪʃən]", translation = "эвтрофикация (избыток питания в водоёме)",
            definition = "The overloading of a lake with nutrients, so that algae bloom and fish suffocate.",
            definitionNative = "Когда озеро зарастает зелёной тиной из-за удобрений, а рыбе не хватает кислорода.",
            example = "Fertilizer washed into the lake caused eutrophication: algae spread and the fish died.",
            exampleNative = "Удобрения, смытые в озеро, вызвали eutrophication: водоросли разрослись, и рыба погибла.",
            pos = "noun", semanticGroup = "eco_damage",
            quizConflicts = listOf(33217L, 33224L),
            fillInBlankDistractors = listOf("reforestation", "afforestation", "speciation", "pollination", "weathering", "incineration", "combustion", "sublimation", "cyclogenesis", "orogeny", "sequestration", "rewilding", "desertification", "overfishing", "erosion")),

        WordEntity(id = 33223, setId = 332, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "extirpated", transliteration = "[ˈɛkstərˌpeɪtəd]", translation = "истреблённый (на данной территории)",
            definition = "Wiped out completely from one specific area, though still alive elsewhere.",
            definitionNative = "Полностью уничтоженный в одной местности, но ещё живущий в других краях.",
            example = "The wolf is an extirpated species here, but it still lives up north.",
            exampleNative = "Волк здесь — extirpated вид, но на севере он всё ещё живёт.",
            pos = "adjective", semanticGroup = "eco_damage",
            fillInBlankDistractors = listOf("oceanic", "inorganic", "alluvial", "embryonic", "anaerobic", "invertebrate", "ungulate", "arthropod", "amphibian", "arachnid", "extremophile", "aquatic", "evergreen", "edible", "ornamental")),

        WordEntity(id = 33224, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "degradation", transliteration = "[ˌdɛgrəˈdeɪʃən]", translation = "деградация, ухудшение (почвы, среды)",
            definition = "The process by which soil, water or nature slowly gets worse and loses its value.",
            definitionNative = "Когда земля, вода или лес год за годом теряют силу и здоровье.",
            example = "Too many sheep caused the degradation of the pasture; now it is bare.",
            exampleNative = "Избыток овец привёл к degradation пастбища: теперь оно голое.",
            pos = "noun", semanticGroup = "eco_damage",
            quizConflicts = listOf(33217L, 33222L, 33225L),
            fillInBlankDistractors = listOf("reforestation", "afforestation", "restoration", "irrigation", "germination", "rewilding", "pollination", "incineration", "conservation", "preservation", "revitalization", "evaporation", "eruption", "excavation", "hibernation")),

        WordEntity(id = 33225, setId = 332, languagePair = "en-ru", rarity = "EPIC",
            original = "monoculture", transliteration = "[ˈmɑnəˌkʌlʧər]", translation = "монокультура",
            definition = "Growing only one crop, such as wheat, over a very large area.",
            definitionNative = "Когда огромные поля засевают только одним растением, например пшеницей.",
            example = "Farmers here grow only wheat, but such monoculture makes the soil poor.",
            exampleNative = "Здешние фермеры выращивают только пшеницу, но такая monoculture истощает почву.",
            pos = "noun", semanticGroup = "eco_damage",
            quizConflicts = listOf(33224L),
            fillInBlankDistractors = listOf("biodiversity", "rewilding", "reforestation", "foraging", "composting", "overfishing", "poaching", "afforestation", "hydroponics", "camouflage", "symbiosis", "hibernation", "beekeeping", "forestry", "crop rotation")),
    )
}
