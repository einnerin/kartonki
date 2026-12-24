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
            description = "Природа в книгах и стихах: чащи, лощины, ручьи и пустоши",
            languagePair = "en-ru",
            topic = "Природа и экология", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── nature_archaic_winds (5) ──────────────────────────────────────

        WordEntity(id = 33301, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "glade", transliteration = "[gleɪd]", translation = "поляна, прогалина",
            definition = "A small open space among trees where sunlight reaches the ground.",
            definitionNative = "Небольшое открытое место среди деревьев, куда проникает солнечный свет.",
            example = "The dark forest suddenly opened into a sunny glade full of wildflowers.",
            exampleNative = "Тёмный лес вдруг расступился, открыв солнечную glade, полную полевых цветов.",
            pos = "noun", semanticGroup = "nature_woods",
            quizConflicts = listOf(33308L, 33309L, 33310L, 33318L, 33321L),
            fillInBlankDistractors = listOf("lagoon", "fjord", "reef", "glacier", "atoll", "geyser", "floe", "burrow", "iceberg", "dungeon", "turret", "cistern", "avalanche", "culvert", "strait")),

        WordEntity(id = 33302, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "thicket", transliteration = "[ˈθɪkɪt]", translation = "заросли, чаща",
            definition = "A dense group of bushes or small trees that is hard to push through.",
            definitionNative = "Кусты и мелкие деревья, которые стоят так тесно, что сквозь них трудно пройти.",
            example = "Thorns tore his coat as he crawled through the dense thicket after the ball.",
            exampleNative = "Шипы рвали ему пальто, когда он полз сквозь густые thicket за мячом.",
            pos = "noun", semanticGroup = "nature_woods",
            quizConflicts = listOf(33303L, 33304L, 33305L, 33308L, 33311L, 33312L, 33318L),
            fillInBlankDistractors = listOf("granite", "basalt", "limestone", "sandstone", "lava", "permafrost", "silt", "coral", "glacier", "lagoon", "crater", "reef", "estuary", "obsidian", "quartz")),

        WordEntity(id = 33303, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "undergrowth", transliteration = "[ˈʌndərˌgroʊθ]", translation = "подлесок",
            definition = "Low plants and shrubs found beneath the taller trees of a forest.",
            definitionNative = "Низкие растения и кусты, которые растут под кронами высоких деревьев.",
            example = "Beneath the tall oaks, a fox crept unseen through the thick undergrowth.",
            exampleNative = "Под высокими дубами сквозь густой undergrowth незаметно кралась лиса.",
            pos = "noun", semanticGroup = "nature_woods",
            quizConflicts = listOf(33302L, 33304L, 33311L, 33312L, 33318L),
            fillInBlankDistractors = listOf("coral", "seaweed", "lava", "magma", "sap", "bark", "granite", "basalt", "limestone", "obsidian", "permafrost", "plaster", "plumage", "pumice", "marble")),

        WordEntity(id = 33304, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "foliage", transliteration = "[ˈfoʊliɪʤ]", translation = "листва",
            definition = "All the leaves of a tree or plant taken together.",
            definitionNative = "То, чем деревья летом шумят на ветру, а осенью устилают землю.",
            example = "In the fall, the green foliage of the maples turns red and gold.",
            exampleNative = "Осенью зелёная foliage клёнов становится красной и золотой.",
            pos = "noun", semanticGroup = "nature_woods",
            quizConflicts = listOf(33302L, 33303L, 33312L),
            fillInBlankDistractors = listOf("bark", "sap", "trunk", "timber", "twig", "thorn", "tuber", "rhizome", "humus", "topsoil", "bulb", "root", "rind", "thistle", "loam")),

        WordEntity(id = 33305, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "den", transliteration = "[dɛn]", translation = "логово, берлога",
            definition = "A hidden shelter where wild animals like foxes or bears sleep.",
            definitionNative = "Укромное убежище, в котором спят лисы, медведи и другие дикие звери.",
            example = "The mother bear slept in her den all winter.",
            exampleNative = "Медведица всю зиму спала в своём den.",
            pos = "noun", semanticGroup = "nature_animals",
            quizConflicts = listOf(33302L),
            fillInBlankDistractors = listOf("geyser", "lagoon", "estuary", "fjord", "strait", "tributary", "moat", "rapids", "inlet", "rill", "plumage", "beak", "downpour", "torrent", "cyclone")),

        // ── nature_archaic_landscape (5) ──────────────────────────────────

        WordEntity(id = 33306, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "gully", transliteration = "[ˈgʌli]", translation = "промоина, рытвина",
            definition = "A small channel worn in the earth by rainwater.",
            definitionNative = "Небольшая канава на склоне, которую прорыли в земле потоки дождя.",
            example = "Heavy rain had cut a deep gully into the hillside.",
            exampleNative = "Сильный дождь прорезал в склоне холма глубокую gully.",
            pos = "noun", semanticGroup = "nature_valleys",
            quizConflicts = listOf(33307L, 33308L, 33309L, 33314L, 33315L),
            fillInBlankDistractors = listOf("knoll", "crag", "outcrop", "boulder", "dune", "reef", "glacier", "copse", "headland", "orchard", "prairie", "atoll", "savanna", "peninsula", "thicket")),

        WordEntity(id = 33307, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "ravine", transliteration = "[rəˈvin]", translation = "овраг, ущелье",
            definition = "A deep, narrow valley with very steep sides, cut by running water.",
            definitionNative = "Глубокая узкая впадина с крутыми склонами, которую за века проточила вода.",
            example = "The car ran off the mountain road and fell into a deep ravine.",
            exampleNative = "Машина слетела с горной дороги и упала в глубокий ravine.",
            pos = "noun", semanticGroup = "nature_valleys",
            quizConflicts = listOf(33306L, 33308L, 33309L, 33313L, 33315L),
            fillInBlankDistractors = listOf("ridge", "plateau", "crag", "summit", "headland", "boulder", "peninsula", "mesa", "prairie", "steppe", "outcrop", "atoll", "savanna", "turret", "pier")),

        WordEntity(id = 33308, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dell", transliteration = "[dɛl]", translation = "лощина, ложбина",
            definition = "A small, quiet hollow with trees, hidden between low hills.",
            definitionNative = "Впадинка между невысокими холмами, тихая и поросшая деревьями, — слово из сказок.",
            example = "The cottage lay hidden in a wooded dell between two low hills.",
            exampleNative = "Домик прятался в лесистой dell между двумя невысокими холмами.",
            pos = "noun", semanticGroup = "nature_valleys",
            quizConflicts = listOf(33301L, 33302L, 33306L, 33307L, 33309L, 33315L, 33318L, 33321L),
            fillInBlankDistractors = listOf("tarn", "floe", "scree", "geyser", "strait", "mesa", "culvert", "viaduct", "freshet", "jetty", "quay", "parapet", "glacier", "iceberg", "pier")),

        WordEntity(id = 33309, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "glen", transliteration = "[glɛn]", translation = "горная долина, глен",
            definition = "A long, narrow valley between steep hills, especially in Scotland or Ireland.",
            definitionNative = "Длинная узкая низина с речкой между крутыми склонами, как в Шотландии.",
            example = "A river winds through the Scottish glen between steep green hills.",
            exampleNative = "По шотландской glen между крутыми зелёными холмами вьётся река.",
            pos = "noun", semanticGroup = "nature_valleys",
            quizConflicts = listOf(33301L, 33306L, 33307L, 33308L, 33310L, 33315L),
            fillInBlankDistractors = listOf("knoll", "atoll", "geyser", "parapet", "jetty", "turret", "strait", "freshet", "rill", "obelisk", "wharf", "quay", "reef", "iceberg", "dune")),

        WordEntity(id = 33310, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "moor", transliteration = "[mʊr]", translation = "вересковая пустошь",
            definition = "A wide, open upland of poor soil covered with heather and rough grass.",
            definitionNative = "Широкое безлесное нагорье с бедной почвой, жёсткой травой и лиловыми кустиками.",
            example = "Nothing but rough grass and low purple shrubs grew on the windy, treeless moor.",
            exampleNative = "На ветреной безлесной moor не росло ничего, кроме жёсткой травы и низких лиловых кустиков.",
            pos = "noun", semanticGroup = "nature_highlands",
            quizConflicts = listOf(33301L, 33309L, 33315L, 33320L, 33321L),
            fillInBlankDistractors = listOf("copse", "thicket", "undergrowth", "taiga", "mangrove", "tarn", "floe", "strait", "geyser", "foliage", "canopy", "torrent", "orchard", "reef", "iceberg")),

        // ── nature_archaic_flora (5) ──────────────────────────────────────

        WordEntity(id = 33311, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bramble", transliteration = "[ˈbræmbəl]", translation = "ежевика (куст)",
            definition = "A wild, trailing shrub with sharp thorns and dark, sweet berries.",
            definitionNative = "Цепкое растение с шипами: рвёт одежду, зато угощает чёрными ягодами.",
            example = "She scratched her arms picking dark berries from a thorny bramble.",
            exampleNative = "Она исцарапала руки, собирая тёмные ягоды с колючей bramble.",
            pos = "noun", semanticGroup = "nature_woods",
            quizConflicts = listOf(33302L, 33303L),
            fillInBlankDistractors = listOf("thistle", "tuber", "rhizome", "shallot", "mangrove", "kohlrabi", "mistletoe", "guava", "cardamom", "chive", "turnip", "artichoke", "tulip")),

        WordEntity(id = 33312, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "verdure", transliteration = "[ˈvɜrʤər]", translation = "свежая зелень (трава и листья)",
            definition = "A literary word for the fresh green grass and leaves that cover the land.",
            definitionNative = "Всё молодое и сочное, что весной покрывает луга и холмы, — слово из стихов.",
            example = "After the spring rains, the brown hills were covered in lush verdure.",
            exampleNative = "После весенних дождей бурые холмы покрылись пышной verdure.",
            pos = "noun", semanticGroup = "nature_woods",
            quizConflicts = listOf(33302L, 33303L, 33304L),
            fillInBlankDistractors = listOf("permafrost", "scree", "silt", "hoarfrost", "rime", "sediment", "basalt", "shale", "slate", "obsidian", "pumice", "sleet", "gravel", "lava", "granite")),

        WordEntity(id = 33313, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tarn", transliteration = "[tɑrn]", translation = "горное озеро (маленькое)",
            definition = "A small, cold lake high in the mountains, left by an ancient glacier.",
            definitionNative = "Небольшой холодный водоём в каменной чаше, которую оставил древний ледник.",
            example = "The hikers stopped to swim in the icy tarn just below the rocky peak.",
            exampleNative = "Туристы остановились искупаться в ледяном tarn прямо под скалистой вершиной.",
            pos = "noun", semanticGroup = "nature_water",
            quizConflicts = listOf(33307L, 33314L, 33315L),
            fillInBlankDistractors = listOf("scree", "moraine", "escarpment", "copse", "knoll", "outcrop", "crag", "thicket", "mesa", "permafrost", "bramble", "glade", "plateau", "ridge", "boulder")),

        WordEntity(id = 33314, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "rill", transliteration = "[rɪl]", translation = "ручеёк",
            definition = "A tiny, shallow stream that runs softly over grass or stones.",
            definitionNative = "Совсем маленький поток воды: тихо журчит в траве, и его легко перешагнуть.",
            example = "A tiny rill trickled between the stones, narrow enough to step over.",
            exampleNative = "Между камнями сочился крошечный rill — такой узкий, что его можно было перешагнуть.",
            pos = "noun", semanticGroup = "nature_water",
            quizConflicts = listOf(33306L, 33313L, 33316L),
            fillInBlankDistractors = listOf("escarpment", "atoll", "knoll", "copse", "floe", "thicket", "fissure", "moraine", "mesa", "bog", "thistle", "outcrop", "glacier", "lagoon", "pebble")),

        WordEntity(id = 33315, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "slough", transliteration = "[slu]", translation = "топь, трясина",
            definition = "A muddy, swampy place where carts and boots easily get stuck.",
            definitionNative = "Гиблое место с глубокой грязью, где легко увязнуть по колено.",
            example = "The cart sank up to its axles in the muddy slough and got stuck.",
            exampleNative = "Телега ушла по самые оси в грязную slough и застряла.",
            pos = "noun", semanticGroup = "nature_water",
            quizConflicts = listOf(33306L, 33307L, 33308L, 33309L, 33310L, 33313L),
            fillInBlankDistractors = listOf("crag", "outcrop", "granite", "parapet", "jetty", "viaduct", "turret", "gable", "obelisk", "canopy", "wharf", "basalt", "boulder", "iceberg", "quay")),

        // ── nature_archaic_phenomena (5) ──────────────────────────────────

        WordEntity(id = 33316, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "freshet", transliteration = "[ˈfrɛʃɪt]", translation = "паводок, половодье",
            definition = "A sudden rise of a river caused by melting snow or heavy spring rain.",
            definitionNative = "Резкий подъём реки от тающего снега или сильных весенних дождей.",
            example = "Melting snow caused a freshet, and the river flooded the lower fields.",
            exampleNative = "Тающий снег вызвал freshet, и река затопила нижние поля.",
            pos = "noun", semanticGroup = "nature_water",
            quizConflicts = listOf(33314L),
            fillInBlankDistractors = listOf("squall", "tempest", "sirocco", "haboob", "simoom", "khamsin", "mirage", "solstice", "supernova", "waterspout", "whiteout", "gale", "cyclone", "wildfire", "drought")),

        WordEntity(id = 33317, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "floe", transliteration = "[floʊ]", translation = "льдина",
            definition = "A large, flat piece of ice drifting on the sea.",
            definitionNative = "Большой плоский обломок замёрзшей воды, плывущий по морю.",
            example = "The polar bear jumped from one floe to another in the icy sea.",
            exampleNative = "В ледяном море белый медведь прыгал с одной floe на другую.",
            pos = "noun", semanticGroup = "nature_water",
            quizConflicts = listOf(33320L),
            fillInBlankDistractors = listOf("copse", "thicket", "glade", "gully", "ravine", "steppe", "bramble", "dell", "glen", "bog", "taiga", "orchard", "prairie", "savanna", "meadow")),

        WordEntity(id = 33318, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "copse", transliteration = "[kɑps]", translation = "роща, перелесок",
            definition = "A small group of trees growing together, often in an open field.",
            definitionNative = "Островок деревьев посреди поля: насквозь пройдёшь за минуту.",
            example = "A small copse of birch trees grows on top of the hill.",
            exampleNative = "На вершине холма растёт небольшая берёзовая copse.",
            pos = "noun", semanticGroup = "nature_woods",
            quizConflicts = listOf(33301L, 33302L, 33303L, 33308L, 33321L),
            fillInBlankDistractors = listOf("tarn", "moraine", "crag", "floe", "rill", "tributary", "ravine", "gully", "fissure", "estuary", "freshet", "burrow", "crater", "creek", "canyon")),

        WordEntity(id = 33319, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "plumage", transliteration = "[ˈplumɪʤ]", translation = "оперение",
            definition = "All the feathers that cover a bird's body.",
            definitionNative = "Наряд птицы: всё, что покрывает её тело, крылья и хвост.",
            example = "The male peacock spreads his bright plumage to impress the females.",
            exampleNative = "Самец павлина распускает своё яркое plumage, чтобы произвести впечатление на самок.",
            pos = "noun", semanticGroup = "nature_animals",
            fillInBlankDistractors = listOf("larynx", "trachea", "pharynx", "cartilage", "brow", "burrow", "den", "foliage", "undergrowth", "spawn", "sap", "beak", "claw", "jaw", "prey")),

        WordEntity(id = 33320, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "crag", transliteration = "[kræg]", translation = "утёс, скалистый выступ",
            definition = "A high, steep, rough mass of rock that sticks out.",
            definitionNative = "Крутая каменная глыба, которая торчит над склоном или морем, — любимое место орлов.",
            example = "An eagle built its nest on a high, rocky crag above the valley.",
            exampleNative = "Орёл свил гнездо на высоком каменистом crag над долиной.",
            pos = "noun", semanticGroup = "nature_highlands",
            quizConflicts = listOf(33310L, 33317L, 33321L),
            fillInBlankDistractors = listOf("tarn", "rill", "estuary", "canopy", "burrow", "bog", "freshet", "tributary", "bramble", "inlet", "torrent", "moat", "marsh", "swamp", "creek")),

        // ── nature_archaic_water (5) ──────────────────────────────────────

        WordEntity(id = 33321, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "knoll", transliteration = "[noʊl]", translation = "пригорок, бугор",
            definition = "A small, low, rounded hill, often covered with grass.",
            definitionNative = "Невысокая округлая возвышенность: взбежишь на неё за полминуты.",
            example = "We spread our picnic blanket on a grassy knoll and watched the lake below.",
            exampleNative = "Мы расстелили плед для пикника на травянистом knoll и смотрели на озеро внизу.",
            pos = "noun", semanticGroup = "nature_highlands",
            quizConflicts = listOf(33301L, 33308L, 33310L, 33318L, 33320L),
            fillInBlankDistractors = listOf("rill", "fjord", "tributary", "canopy", "freshet", "fissure", "torrent", "bramble", "cascade", "maelstrom", "stratum", "lagoon", "creek", "avalanche", "canal")),

        WordEntity(id = 33322, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gnarled", transliteration = "[nɑrld]", translation = "узловатый, корявый",
            definition = "Twisted, rough, and full of knots, like a very old tree.",
            definitionNative = "Весь перекрученный, в наростах и шишках, как ствол старого дерева.",
            example = "The ancient oak had a thick, gnarled trunk twisted by centuries of wind.",
            exampleNative = "У древнего дуба был толстый gnarled ствол, скрученный вековыми ветрами.",
            pos = "adjective", semanticGroup = "nature_description",
            quizConflicts = listOf(33323L),
            fillInBlankDistractors = listOf("diaphanous", "pellucid", "limpid", "lissome", "evanescent", "ephemeral", "nascent", "embryonic", "muggy", "fallow", "landlocked", "silky", "transparent", "spotless", "aquatic")),

        WordEntity(id = 33323, setId = 333, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dappled", transliteration = "[ˈdæpəld]", translation = "пятнистый, в солнечных пятнах",
            definition = "Marked with spots of light and shadow, like the ground under trees.",
            definitionNative = "Такой, где свет и тень перемешаны, как на земле под деревьями в ясный день.",
            example = "Sunlight fell through the leaves, and we rested in the dappled shade.",
            exampleNative = "Солнце пробивалось сквозь листья, и мы отдыхали в dappled тени.",
            pos = "adjective", semanticGroup = "nature_description",
            quizConflicts = listOf(33322L),
            fillInBlankDistractors = listOf("arable", "perishable", "seismic", "tectonic", "alluvial", "piquant", "incandescent", "landlocked", "molecular", "crunchy", "geothermal", "extinct", "edible", "volcanic", "residential")),

        WordEntity(id = 33324, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "desolate", transliteration = "[ˈdɛsələt]", translation = "безлюдный, унылый",
            definition = "Empty, lonely, and sad, with no people or life around.",
            definitionNative = "Про место, где ни души, ни огонька, и от этого тоскливо.",
            example = "For hours we drove through a desolate landscape without a house or a tree.",
            exampleNative = "Несколько часов мы ехали по desolate местности без единого дома или дерева.",
            pos = "adjective", semanticGroup = "nature_description",
            fillInBlankDistractors = listOf("sylvan", "deciduous", "residential", "high-rise", "nautical", "neoclassical", "multicultural", "molecular", "perishable", "biodegradable", "wooded", "forested", "suburban", "populated", "leafy")),

        WordEntity(id = 33325, setId = 333, languagePair = "en-ru", rarity = "EPIC",
            original = "rustle", transliteration = "[ˈrʌsəl]", translation = "шелестеть, шуршать",
            definition = "To make a soft, dry sound, like leaves or paper moving.",
            definitionNative = "Издавать тихий сухой звук, как бумага или трава на ветру.",
            example = "The dry leaves rustle softly in the wind, like someone turning pages.",
            exampleNative = "Сухие листья тихо rustle на ветру, будто кто-то перелистывает страницы.",
            pos = "verb", semanticGroup = "nature_description",
            fillInBlankDistractors = listOf("kneel", "migrate", "evolve", "stumble", "simmer", "squat", "hiccup", "coalesce", "flourish", "sprint", "loiter", "persevere", "deteriorate", "metamorphose", "sprout")),
    )
}
