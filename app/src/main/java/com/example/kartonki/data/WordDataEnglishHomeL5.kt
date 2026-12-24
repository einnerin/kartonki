package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Дом и быт (level 5, носитель языка).
 *
 * Set 318: «Дом и быт: носитель языка» — утончённый и литературный лексикон
 * бытовой жизни: атмосфера старого дома, антиквариат, домашние традиции,
 * прислуга и предметы дореволюционного интерьера (C1-C2+).
 *
 * Распределение редкости: 18 LEGENDARY + 7 EPIC — два смежных уровня шкалы.
 *
 * Дополняет уже существующие сеты темы «Дом и быт»:
 *   - Set 13, 16  (WordDataEnglish.kt)            — L1 COMMON.
 *   - Set 200, 201, 204, 208, 240, 241, 244, 246  (WordDataEnglishExpanded.kt)
 *     — L1-L4 COMMON/UNCOMMON/RARE/EPIC.
 *   - Set 270, 271 (WordDataEnglishBatch9/10.kt)  — L1 COMMON.
 *
 * Слова setId=318 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   home_furnishings    — settle, valance, antimacassar, ottoman, chiffonier
 *   home_rooms          — scullery, larder, parlour, withdrawing room, vestibule
 *   home_architecture   — panelling, sconce, mantelpiece, escutcheon, anteroom
 *   home_servants       — chatelaine, scullion, chambermaid, butler, footman
 *   home_atmosphere     — samovar, decanter, tureen, chinoiserie, hearthside
 *
 * Word IDs: 31801..31825 (setId × 100 + position).
 */
object WordDataEnglishHomeL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 318, name = "Дом и быт",
            description = "Старинный особняк: покои, убранство, посуда и прислуга",
            languagePair = "en-ru",
            orderIndex = 138,
            topic = "Дом и быт", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── home_furnishings (5) ───────────────────────────────────────────

        WordEntity(id = 31801, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "upholstery", transliteration = "[əˈpoʊlstəri]", translation = "обивка (мебели)",
            definition = "Cloth and padding fixed onto the frame of a chair or sofa.",
            definitionNative = "Ткань вместе с мягкой прослойкой, которой обтянуты диваны и кресла.",
            example = "The cat scratched the velvet upholstery of our antique sofa to shreds.",
            exampleNative = "Кошка в клочья разодрала бархатную upholstery нашего старинного дивана.",
            pos = "noun", semanticGroup = "manor_furniture",
            quizConflicts = listOf(31802L, 31820L),
            fillInBlankDistractors = listOf("stucco", "mortar", "masonry", "scaffolding", "grout", "drywall", "siding", "earthenware", "kindling", "mulch", "caulk", "plaster", "insulation", "sealant", "putty")),

        WordEntity(id = 31802, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "valance", transliteration = "[ˈvæləns]", translation = "ламбрекен, подзор",
            definition = "A short strip of cloth that hides a curtain rod or the legs of a bed.",
            definitionNative = "Короткая полоса материи над окном, за которой не видно карниза; бывает и у кровати.",
            example = "The curtain rod was hidden behind a ruffled valance that matched the drapes.",
            exampleNative = "Карниз был спрятан за valance с оборками в тон шторам.",
            pos = "noun", semanticGroup = "manor_decor",
            quizConflicts = listOf(31801L),
            fillInBlankDistractors = listOf("lintel", "joist", "rafter", "sconce", "candelabra", "tureen", "finial", "balustrade", "gable", "parapet", "ladle", "trestle", "chiffonier", "mantelpiece", "latch")),

        WordEntity(id = 31803, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "ottoman", transliteration = "[ˈɑtəmən]", translation = "пуф",
            definition = "A low padded seat without a back or arms, often used as a footrest.",
            definitionNative = "Мягкая низкая подставка без спинки и подлокотников: на неё садятся или кладут ноги.",
            example = "She sank into her armchair and put her tired feet up on the ottoman.",
            exampleNative = "Она опустилась в кресло и закинула уставшие ноги на ottoman.",
            pos = "noun", semanticGroup = "manor_furniture",
            fillInBlankDistractors = listOf("chandelier", "thimble", "valance", "hinge", "gable", "cornice", "awning", "candelabra", "escutcheon", "decanter", "goblet", "dormer", "turret", "vestibule", "faucet")),

        WordEntity(id = 31804, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "chiffonier", transliteration = "[ˌʃɪfəˈnɪr]", translation = "высокий комод (узкий, с ящиками)",
            definition = "A tall, narrow chest of drawers, often with a mirror on top.",
            definitionNative = "Узкая мебель для спальни: много ящиков для белья, а сверху часто бывает зеркало.",
            example = "She kept her gloves and stockings in the top drawer of the chiffonier.",
            exampleNative = "Перчатки и чулки она хранила в верхнем ящике chiffonier.",
            pos = "noun", semanticGroup = "manor_furniture",
            quizConflicts = listOf(31815L),
            fillInBlankDistractors = listOf("ottoman", "candelabra", "sconce", "valance", "balustrade", "banister", "mantelpiece", "inglenook", "trestle", "tureen", "escutcheon", "samovar", "chandelier", "hammock", "tapestry")),

        WordEntity(id = 31805, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "scullery", transliteration = "[ˈskʌləri]", translation = "судомойня",
            definition = "A small back room by the kitchen where servants washed dishes.",
            definitionNative = "Тесная комнатка рядом с кухней старого дома, где прислуга драила котлы и сковороды.",
            example = "The youngest maid spent all day in the scullery, scrubbing greasy pots.",
            exampleNative = "Самая младшая служанка весь день отскребала в scullery жирные кастрюли.",
            pos = "noun", semanticGroup = "manor_rooms",
            quizConflicts = listOf(31806L),
            fillInBlankDistractors = listOf("nave", "apse", "transept", "topiary", "rotunda", "gazebo", "portico", "culvert", "necropolis", "colonnade", "turret", "armoire", "belfry", "dormer", "copse")),

        // ── home_rooms (5) ─────────────────────────────────────────────────

        WordEntity(id = 31806, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "larder", transliteration = "[ˈlɑrdər]", translation = "кладовая (для продуктов)",
            definition = "A cool room or large cupboard for storing food.",
            definitionNative = "Прохладная комнатка, где в доме без холодильника держали мясо, масло и другие припасы.",
            example = "Hams, cheeses and jars of jam were stored in the cool larder.",
            exampleNative = "Окорока, сыры и банки с вареньем хранились в прохладной larder.",
            pos = "noun", semanticGroup = "manor_rooms",
            quizConflicts = listOf(31805L),
            fillInBlankDistractors = listOf("gazebo", "pergola", "orchard", "moat", "apse", "nave", "kiln", "greenhouse", "glade", "inglenook", "colonnade", "ballroom", "courtyard", "concourse", "portico")),

        WordEntity(id = 31807, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "vestibule", transliteration = "[ˈvɛstɪˌbjul]", translation = "вестибюль, тамбур (у входа)",
            definition = "A small enclosed space between the outer door and the inside of a house.",
            definitionNative = "Небольшое помещение сразу за парадной дверью, ещё до остальных комнат.",
            example = "We shook the snow off our coats in the vestibule before entering the hall.",
            exampleNative = "Мы отряхнули снег с пальто в vestibule, прежде чем войти в холл.",
            pos = "noun", semanticGroup = "manor_rooms",
            quizConflicts = listOf(31811L, 31823L),
            fillInBlankDistractors = listOf("larder", "pantry", "dungeon", "greenhouse", "armoire", "inglenook", "loft", "cistern", "moat", "chiffonier", "wine cellar", "ballroom", "turret", "trough", "hammock")),

        WordEntity(id = 31808, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sconce", transliteration = "[skɑns]", translation = "бра (настенный светильник)",
            definition = "A bracket on a wall that holds a candle or lamp.",
            definitionNative = "Держатель для свечи или лампы, который вешают не на потолок, а сбоку, например у зеркала.",
            example = "A candle burned in the iron sconce fixed to the hallway wall.",
            exampleNative = "Свеча горела в железном sconce, закреплённом на стене коридора.",
            pos = "noun", semanticGroup = "manor_decor",
            quizConflicts = listOf(31824L),
            fillInBlankDistractors = listOf("banister", "hinge", "escutcheon", "latch", "rivet", "balustrade", "finial", "lintel", "joist", "rafter", "trowel", "crowbar", "padlock", "radiator", "spindle")),

        WordEntity(id = 31809, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "mantelpiece", transliteration = "[ˈmæntəlˌpis]", translation = "каминная полка",
            definition = "The shelf above a fireplace, where clocks and photos often stand.",
            definitionNative = "Выступ над очагом, где стоят часы и семейные фотографии.",
            example = "Christmas cards and a clock stood on the mantelpiece, just above the fireplace.",
            exampleNative = "Рождественские открытки и часы стояли на mantelpiece, прямо над камином.",
            pos = "noun", semanticGroup = "manor_architecture",
            quizConflicts = listOf(31819L),
            fillInBlankDistractors = listOf("ottoman", "armoire", "chiffonier", "banister", "threshold", "windowsill", "countertop", "hammock", "tapestry", "valance", "veranda", "upholstery", "terrace", "chandelier", "doorstep")),

        WordEntity(id = 31810, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "escutcheon", transliteration = "[ɪˈskʌʧən]", translation = "накладка (вокруг замочной скважины)",
            definition = "A decorative metal plate around a keyhole or door handle.",
            definitionNative = "Фигурная металлическая пластинка на двери с прорезью для ключа.",
            example = "A scratched brass escutcheon framed the keyhole of the old front door.",
            exampleNative = "Замочную скважину старой входной двери обрамляла поцарапанная латунная escutcheon.",
            pos = "noun", semanticGroup = "manor_decor",
            fillInBlankDistractors = listOf("rivet", "hinge", "finial", "tureen", "candelabra", "sconce", "thimble", "samovar", "goblet", "ladle", "trowel", "spindle", "anvil", "bobbin", "funnel")),

        // ── home_architecture (5) ──────────────────────────────────────────

        WordEntity(id = 31811, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "anteroom", transliteration = "[ˈæntiˌrum]", translation = "приёмная, передняя",
            definition = "A small waiting area that leads into a larger, more important hall.",
            definitionNative = "Комнатка рядом с парадным залом, где посетители ждут, когда их позовут.",
            example = "Visitors waited in the anteroom until the king received them in the throne room.",
            exampleNative = "Посетители ждали в anteroom, пока король не примет их в тронном зале.",
            pos = "noun", semanticGroup = "manor_rooms",
            quizConflicts = listOf(31807L, 31823L),
            fillInBlankDistractors = listOf("larder", "scullery", "moat", "cistern", "culvert", "aqueduct", "armoire", "chiffonier", "dormer", "necropolis", "trough", "quarry", "pigsty", "henhouse", "dungeon")),

        WordEntity(id = 31812, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "chatelaine", transliteration = "[ˈʃætəˌleɪn]", translation = "хозяйка поместья (или замка)",
            definition = "The lady in charge of a castle or great house and its servants.",
            definitionNative = "Знатная дама, которая распоряжалась слугами и держала при себе ключи от всех дверей.",
            example = "The chatelaine wore keys to every room on her belt and ruled forty servants.",
            exampleNative = "Chatelaine носила на поясе ключи от всех комнат и командовала сорока слугами.",
            pos = "noun", semanticGroup = "manor_people",
            fillInBlankDistractors = listOf("seamstress", "chambermaid", "peddler", "midwife", "scullion", "swain", "stevedore", "footman", "understudy", "vagabond", "bellhop", "amanuensis", "milkmaid", "shepherdess", "laundress")),

        WordEntity(id = 31813, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "chambermaid", transliteration = "[ˈʧeɪmbərˌmeɪd]", translation = "горничная",
            definition = "A woman who cleans bedrooms and makes beds in a hotel or large house.",
            definitionNative = "Женщина, которая убирает спальни и перестилает постели в отеле или богатом доме.",
            example = "The chambermaid changed our sheets and left clean towels on the bed.",
            exampleNative = "Chambermaid сменила нам простыни и оставила на кровати чистые полотенца.",
            pos = "noun", semanticGroup = "manor_people",
            quizConflicts = listOf(31814L),
            fillInBlankDistractors = listOf("sommelier", "locksmith", "undertaker", "notary", "chauffeur", "magistrate", "stevedore", "umpire", "coroner", "actuary", "astronomer", "peddler", "radiologist", "auctioneer", "scribe")),

        WordEntity(id = 31814, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "footman", transliteration = "[ˈfʊtmən]", translation = "лакей",
            definition = "A male servant in uniform who opens doors and serves at the table.",
            definitionNative = "Слуга в нарядной форме: открывал дверцу кареты, встречал гостей и подавал блюда.",
            example = "A footman in livery jumped down and opened the carriage door for the duchess.",
            exampleNative = "Footman в ливрее спрыгнул вниз и открыл герцогине дверцу кареты.",
            pos = "noun", semanticGroup = "manor_people",
            quizConflicts = listOf(31813L),
            fillInBlankDistractors = listOf("midwife", "seamstress", "magistrate", "dowager", "sommelier", "peddler", "notary", "coroner", "stevedore", "scribe", "locksmith", "courtesan", "governess", "milkmaid", "margrave")),

        WordEntity(id = 31815, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "armoire", transliteration = "[ɑrmˈwɑr]", translation = "шкаф (старинный, для одежды)",
            definition = "A tall, often antique piece of furniture with doors, used for hanging clothes.",
            definitionNative = "Громоздкая резная мебель с двумя дверцами, за которыми висят платья и пальто.",
            example = "She opened both doors of the oak armoire and hung up her ball gowns.",
            exampleNative = "Она открыла обе дверцы дубового armoire и повесила туда бальные платья.",
            pos = "noun", semanticGroup = "manor_furniture",
            quizConflicts = listOf(31804L),
            fillInBlankDistractors = listOf("balustrade", "banister", "mantelpiece", "trestle", "lintel", "rafter", "easel", "loom", "ottoman", "spindle", "joist", "lathe", "headboard", "stool", "cradle")),

        // ── home_servants (5) ──────────────────────────────────────────────

        WordEntity(id = 31816, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "trinket", transliteration = "[ˈtrɪŋkət]", translation = "безделушка",
            definition = "A small, pretty object or piece of jewelry of little value.",
            definitionNative = "Симпатичная мелочь, которая почти ничего не стоит: брелок, колечко, фигурка с рынка.",
            example = "The ring was a cheap trinket, so nobody was upset when it disappeared.",
            exampleNative = "Кольцо было дешёвой trinket, поэтому никто не расстроился, когда оно исчезло.",
            pos = "noun", semanticGroup = "manor_keepsakes",
            quizConflicts = listOf(31825L),
            fillInBlankDistractors = listOf("pendant", "brooch", "locket", "goblet", "decanter", "garter", "cravat", "thimble", "tassel", "corset", "bodice", "lantern", "buckle", "petticoat", "bracelet")),

        WordEntity(id = 31817, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tureen", transliteration = "[təˈrin]", translation = "супница",
            definition = "A deep dish with a lid, used for bringing soup to the table.",
            definitionNative = "Глубокая посудина с крышкой и половником, из которой разливают первое по тарелкам.",
            example = "She lifted the lid of the tureen and ladled hot soup into our bowls.",
            exampleNative = "Она сняла крышку с tureen и разлила горячий суп по нашим мискам.",
            pos = "noun", semanticGroup = "manor_tableware",
            fillInBlankDistractors = listOf("humidor", "hamper", "decanter", "ottoman", "cistern", "goblet", "chiffonier", "locket", "trough", "mortar", "lantern", "inkwell", "treasure chest", "toolbox", "jewelry box")),

        WordEntity(id = 31818, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "chinoiserie", transliteration = "[ʃinˈwɑzəri]", translation = "шинуазри (стиль)",
            definition = "A European decorating style with pagodas, dragons and other Asian motifs.",
            definitionNative = "Мода XVIII века украшать комнаты пагодами, драконами и веерами.",
            example = "Pagodas on the wallpaper, dragons on the vases: the room was pure chinoiserie.",
            exampleNative = "Пагоды на обоях, драконы на вазах — вся комната была выдержана в стиле chinoiserie.",
            pos = "noun", semanticGroup = "manor_decor",
            fillInBlankDistractors = listOf("brutalism", "constructivism", "expressionism", "sfumato", "serialism", "tenebrism", "minimalism", "futurism", "impressionism", "parametricism", "dieselpunk", "grisaille", "functionalism", "steampunk", "cubism")),

        WordEntity(id = 31819, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "inglenook", transliteration = "[ˈɪŋgəlˌnʊk]", translation = "ниша у камина",
            definition = "A cozy corner beside a large open fireplace, often with seats.",
            definitionNative = "Уютный закуток рядом с большим очагом: сидишь на скамеечке и греешься.",
            example = "Two small benches are built into the inglenook on either side of the fire.",
            exampleNative = "По обе стороны от огня в inglenook встроены две небольшие скамейки.",
            pos = "noun", semanticGroup = "manor_architecture",
            quizConflicts = listOf(31809L),
            fillInBlankDistractors = listOf("tureen", "finial", "hinge", "cornice", "parapet", "eaves", "rafter", "sconce", "valance", "candelabra", "lintel", "awning", "moat", "banister", "larder")),

        WordEntity(id = 31820, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "wainscoting", transliteration = "[ˈweɪnˌskoʊtɪŋ]", translation = "панельная обшивка",
            definition = "Wooden panels that line the lower part of a room's walls.",
            definitionNative = "Отделка, которая закрывает низ комнаты от пола примерно до пояса.",
            example = "Dark oak wainscoting covered the lower half of the dining room walls.",
            exampleNative = "Тёмная дубовая wainscoting закрывала нижнюю половину стен столовой.",
            pos = "noun", semanticGroup = "manor_architecture",
            quizConflicts = listOf(31801L),
            fillInBlankDistractors = listOf("masonry", "stucco", "millinery", "earthenware", "kindling", "mulch", "embroidery", "grout", "burlap", "loam", "bunting", "taffeta", "roofing", "bedding", "cutlery")),

        // ── home_atmosphere (5) ────────────────────────────────────────────

        WordEntity(id = 31821, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "vaulted", transliteration = "[ˈvɔltɪd]", translation = "сводчатый",
            definition = "Built in the shape of high curved arches, like the ceiling of an old cathedral.",
            definitionNative = "Выгнутый высокими арками, как потолок в средневековом соборе.",
            example = "The cathedral's vaulted ceiling rises in high stone arches above the visitors.",
            exampleNative = "Над посетителями высокими каменными арками поднимается vaulted потолок собора.",
            pos = "adjective", semanticGroup = "manor_architecture",
            fillInBlankDistractors = listOf("prefabricated", "squat", "stunted", "threadbare", "frayed", "landlocked", "knitted", "buoyant", "stooped", "mushy", "perishable", "thatched", "inflatable", "retractable", "portable")),

        WordEntity(id = 31822, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "banister", transliteration = "[ˈbænɪstər]", translation = "перила (лестницы)",
            definition = "The rail along a staircase that people hold on to.",
            definitionNative = "Поручень вдоль ступенек: взрослые за него держатся, а дети по нему съезжают.",
            example = "The boys slid down the banister instead of walking down the stairs.",
            exampleNative = "Мальчишки съехали по banister, вместо того чтобы спуститься по ступенькам.",
            pos = "noun", semanticGroup = "manor_architecture",
            fillInBlankDistractors = listOf("mantelpiece", "threshold", "windowsill", "lintel", "sconce", "valance", "larder", "chandelier", "vestibule", "parlor", "hinge", "radiator", "latch", "ottoman", "alcove")),

        WordEntity(id = 31823, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "parlor", transliteration = "[ˈpɑrlər]", translation = "гостиная (в старинном доме)",
            definition = "A formal sitting room where a family received visitors.",
            definitionNative = "Нарядная комната, где хозяева принимали визитёров, пили с ними чай и вели беседы.",
            example = "After dinner, we drank tea in the parlor while Emma played the piano.",
            exampleNative = "После ужина мы пили чай в parlor, а Эмма играла на пианино.",
            pos = "noun", semanticGroup = "manor_rooms",
            quizConflicts = listOf(31807L, 31811L),
            fillInBlankDistractors = listOf("larder", "chimney", "dormer", "dungeon", "moat", "cistern", "culvert", "trough", "armoire", "aqueduct", "quarry", "necropolis", "pigsty", "closet", "boiler room")),

        WordEntity(id = 31824, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "candelabra", transliteration = "[ˌkændəˈlɑbrə]", translation = "канделябр",
            definition = "A decorative stand with several branches, each holding its own light.",
            definitionNative = "Нарядная подставка с несколькими рожками, в каждом из которых горит своя свеча.",
            example = "She lit all five candles in the silver candelabra on the dining table.",
            exampleNative = "Она зажгла все пять свечей в серебряном candelabra на обеденном столе.",
            pos = "noun", semanticGroup = "manor_tableware",
            quizConflicts = listOf(31808L),
            fillInBlankDistractors = listOf("ladle", "thimble", "brooch", "locket", "pendant", "spatula", "bobbin", "escutcheon", "grater", "spindle", "rivet", "corkscrew", "buckle", "whisk", "chisel")),

        WordEntity(id = 31825, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "heirloom", transliteration = "[ˈɛrˌlum]", translation = "фамильная реликвия",
            definition = "A valued object passed from parents to children for generations.",
            definitionNative = "Ценная вещь, которая переходит от бабушек к внукам и хранит память о предках.",
            example = "This ring is a precious heirloom that once belonged to my great-grandmother.",
            exampleNative = "Это кольцо — драгоценная heirloom, когда-то принадлежавшая моей прабабушке.",
            pos = "noun", semanticGroup = "manor_keepsakes",
            quizConflicts = listOf(31816L),
            fillInBlankDistractors = listOf("pendant", "brooch", "locket", "tapestry", "goblet", "decanter", "samovar", "petticoat", "corset", "doily", "loom", "tureen", "chemise", "necklace", "chandelier")),
    )
}
