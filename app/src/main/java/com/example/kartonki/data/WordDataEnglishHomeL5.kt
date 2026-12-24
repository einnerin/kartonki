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
            description = "Утончённый и литературный лексикон бытовой жизни: атмосфера, антиквариат, домашние традиции",
            languagePair = "en-ru",
            orderIndex = 138,
            topic = "Дом и быт", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── home_furnishings (5) ───────────────────────────────────────────

        WordEntity(id = 31801, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "settle", transliteration = "[ˈsɛtəl]", translation = "старинная скамья со спинкой и подлокотниками",
            definition = "A long wooden bench with a high back and arms — a fixture of old country kitchens.",
            definitionNative = "Длинная деревянная лавка с боковинами, на которой грелись у очага в деревенских домах.",
            example = "Three farmhands sat side by side on the high-backed settle by the fire.",
            exampleNative = "Трое батраков сидели бок о бок на settle с высокой спинкой у огня.",
            pos = "noun", semanticGroup = "home_furnishings", fillInBlankExclusions = listOf(31802L, 31803L, 31804L, 31805L),
            fillInBlankDistractors = listOf("mantelpiece", "sconce", "tureen", "decanter", "chandelier", "wardrobe", "lampshade", "bookcase", "candlestick", "curtain", "doorknob", "teapot", "cupboard", "tapestry", "saucepan", "ladder", "fireplace", "mirror"),
            quizConflicts = listOf(31825L, 31804L)),

        WordEntity(id = 31802, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "valance", transliteration = "[ˈvæləns]", translation = "тканевый подзор для кровати или окна",
            definition = "A short fabric drape that hides the frame of a bed or the rod of a curtain.",
            definitionNative = "Короткая сборчатая полоса материи: прячет раму и ножки спального места или карниз.",
            example = "A frilly valance hid the legs of the bed and the dust underneath.",
            exampleNative = "Ножки кровати и пыль под ней скрывал valance с оборками.",
            pos = "noun", semanticGroup = "home_furnishings", fillInBlankExclusions = listOf(31801L, 31803L, 31804L, 31805L),
            fillInBlankDistractors = listOf("pillowcase", "cushion", "lampshade", "mattress", "headboard", "bolster", "napkin", "apron", "tea cosy", "nightgown", "doormat", "bonnet", "footstool", "collar", "teapot", "hammock", "parasol", "handkerchief"),
            quizConflicts = listOf(31803L)),

        WordEntity(id = 31803, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "antimacassar", transliteration = "[ˌæntiməˈkæsər]", translation = "антимакассар (накидка на спинку кресла)",
            definition = "A small cloth pinned to a chair back to keep hair oil from staining the fabric.",
            definitionNative = "Небольшая вышитая салфетка, которая бережёт обивку от жирных причёсок гостей.",
            example = "Every armchair had a lace antimacassar where greasy heads usually rested.",
            exampleNative = "На каждом кресле, там, куда обычно прислонялись сальными головами, лежал кружевной antimacassar.",
            pos = "noun", semanticGroup = "home_furnishings", fillInBlankExclusions = listOf(31801L, 31802L, 31804L, 31805L),
            fillInBlankDistractors = listOf("lampshade", "tablecloth", "doormat", "curtain", "footstool", "tea cosy", "bonnet", "glove", "garter", "candlestick", "doorknob", "parasol", "corset", "petticoat", "veil", "collar", "nightgown", "fan"),
            quizConflicts = listOf(31802L)),

        WordEntity(id = 31804, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "ottoman", transliteration = "[ˈɑtəmən]", translation = "пуф (низкое мягкое сиденье)",
            definition = "A low padded seat without back or arms — used as a footrest or extra perch.",
            definitionNative = "Обитая тканью подставка без спинки и подлокотников — на неё закидывают ноги.",
            example = "She sat back in her armchair and put her tired feet up on the ottoman.",
            exampleNative = "Она откинулась в кресле и закинула уставшие ноги на ottoman.",
            pos = "noun", semanticGroup = "home_furnishings", fillInBlankExclusions = listOf(31801L, 31802L, 31803L, 31805L),
            fillInBlankDistractors = listOf("chandelier", "sconce", "bookcase", "wardrobe", "lampshade", "tureen", "decanter", "doorknob", "ceiling", "curtain rail", "teapot", "candlestick", "vase", "mirror", "keyhole", "chimney", "doorbell", "sugar bowl"),
            quizConflicts = listOf(31801L)),

        WordEntity(id = 31805, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "chiffonier", transliteration = "[ˌʃɪfəˈnɪr]", translation = "высокий узкий комод с ящиками",
            definition = "A tall narrow chest of drawers — fashionable for a lady's bedroom in older times.",
            definitionNative = "Мебель из дамской спальни былых времён, вытянутая вверх, — в ней держали бельё и перчатки.",
            example = "She kept her gloves and stockings in the top drawer of the chiffonier.",
            exampleNative = "Перчатки и чулки она хранила в верхнем ящике chiffonier.",
            pos = "noun", semanticGroup = "home_furnishings", fillInBlankExclusions = listOf(31801L, 31802L, 31803L, 31804L),
            fillInBlankDistractors = listOf("sconce", "footstool", "chandelier", "mantelpiece", "armchair", "sofa", "rocking chair", "bookshelf", "mirror", "grandfather clock", "decanter", "tureen", "fireplace", "staircase", "bathtub", "chimney", "candlestick", "doormat")),

        // ── home_rooms (5) ─────────────────────────────────────────────────

        WordEntity(id = 31806, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "scullery", transliteration = "[ˈskʌləri]", translation = "судомойня (чулан при кухне)",
            definition = "A small back room beside the kitchen for washing dishes and rough chores.",
            definitionNative = "Тесная задняя комната старого дома, где драили кастрюли и чистили овощи.",
            example = "Dirty pots from the banquet were piled high beside the sink in the scullery.",
            exampleNative = "Грязные кастрюли после банкета громоздились у раковины в scullery.",
            pos = "noun", semanticGroup = "home_rooms", fillInBlankExclusions = listOf(31807L, 31808L, 31809L, 31810L, 31815L),
            fillInBlankDistractors = listOf("parlour", "drawing room", "anteroom", "vestibule", "ballroom", "library", "nursery", "attic", "bedroom", "hallway", "study", "chapel", "wine cellar", "conservatory", "armoury", "gallery", "throne room", "stables"),
            quizConflicts = listOf(31815L, 31807L)),

        WordEntity(id = 31807, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "larder", transliteration = "[ˈlɑrdər]", translation = "кладовая для провизии",
            definition = "A cool cupboard or small room where meat, butter and supplies are kept.",
            definitionNative = "Прохладный шкаф или комнатка, где хранят мясо, масло и припасы.",
            example = "Hams, cheeses and jars of jam were stored in the cool larder off the kitchen.",
            exampleNative = "Окорока, сыры и банки с вареньем хранились в прохладной larder рядом с кухней.",
            pos = "noun", semanticGroup = "home_rooms", fillInBlankExclusions = listOf(31806L, 31808L, 31809L, 31810L, 31815L),
            fillInBlankDistractors = listOf("parlour", "nursery", "ballroom", "library", "bathroom", "study", "drawing room", "bedroom", "dressing room", "conservatory", "chapel", "greenhouse", "stable", "hallway", "gallery", "staircase", "chimney"),
            quizConflicts = listOf(31806L)),

        WordEntity(id = 31808, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "parlour", transliteration = "[ˈpɑrlər]", translation = "малая гостиная (для приёма гостей)",
            definition = "The best front room of an old house — kept tidy for guests and Sunday tea.",
            definitionNative = "Парадная комната старого дома, где по воскресеньям пили чай с визитёрами.",
            example = "On Sundays the family served tea to guests in the parlour, their best room.",
            exampleNative = "По воскресеньям семья угощала гостей чаем в parlour, своей лучшей комнате.",
            pos = "noun", semanticGroup = "home_rooms", fillInBlankExclusions = listOf(31806L, 31807L, 31809L, 31810L, 31815L),
            fillInBlankDistractors = listOf("scullery", "larder", "attic", "cellar", "pantry", "laundry", "bathroom", "corridor", "stable", "coal shed", "garage", "chimney", "kennel", "woodshed", "henhouse", "dungeon", "barn", "boiler room"),
            quizConflicts = listOf(31809L, 31810L, 31815L)),

        WordEntity(id = 31809, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "withdrawing room", transliteration = "[wɪðˈdrɔɪŋ rum]", translation = "дамская гостиная (куда уходят дамы после ужина)",
            definition = "The place in a grand house the ladies retired to after dinner, leaving the men to their port.",
            definitionNative = "Комната, где хозяйка с подругами пила кофе, пока мужчины сидели за портвейном.",
            example = "The ladies left the men to their port and had coffee in the withdrawing room.",
            exampleNative = "Дамы оставили мужчин наедине с портвейном и пили кофе в withdrawing room.",
            pos = "noun", semanticGroup = "home_rooms", fillInBlankExclusions = listOf(31806L, 31807L, 31808L, 31810L, 31815L, 31825L),
            fillInBlankDistractors = listOf("scullery", "larder", "pantry", "wine cellar", "coal cellar", "laundry room", "gun room", "boiler room", "engine room", "locker room", "stables", "henhouse", "attic", "operating theatre", "dungeon", "changing room", "coal shed"),
            quizConflicts = listOf(31808L, 31815L)),

        WordEntity(id = 31810, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "vestibule", transliteration = "[ˈvɛstəˌbjul]", translation = "вестибюль (тамбур при входе)",
            definition = "A small enclosed entrance space between the front door and the rest of the house.",
            definitionNative = "Небольшое закрытое пространство сразу за парадной дверью, перед остальными комнатами.",
            example = "We shook the snow off our coats in the vestibule between the two front doors.",
            exampleNative = "Мы отряхнули снег с пальто в vestibule между двумя входными дверями.",
            pos = "noun", semanticGroup = "home_rooms", fillInBlankExclusions = listOf(31806L, 31807L, 31808L, 31809L, 31815L),
            fillInBlankDistractors = listOf("attic", "cellar", "larder", "nursery", "ballroom", "library", "pantry", "bedroom", "scullery", "loft", "study", "kitchen", "bathroom", "balcony", "conservatory", "dining room", "wine cellar", "chimney"),
            quizConflicts = listOf(31808L, 31815L)),

        // ── home_architecture (5) ──────────────────────────────────────────

        WordEntity(id = 31811, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "panelling", transliteration = "[ˈpænəlɪŋ]", translation = "деревянная обшивка стен",
            definition = "Wooden boards fitted to a wall as decoration — often dark oak in old halls.",
            definitionNative = "Резные доски от пола до потолка как украшение — часто тёмный дуб в старых залах.",
            example = "The study walls were covered from floor to ceiling in dark oak panelling.",
            exampleNative = "Стены кабинета были от пола до потолка покрыты panelling из тёмного дуба.",
            pos = "noun", semanticGroup = "home_architecture", fillInBlankExclusions = listOf(31812L, 31813L, 31814L, 31815L),
            quizConflicts = listOf(31824L),
            fillInBlankDistractors = listOf("upholstery", "marble", "velvet", "carpeting", "embroidery", "bedding", "linen", "lace", "firewood", "crockery", "silverware", "cutlery", "candlelight", "porcelain", "wool", "glassware")),

        WordEntity(id = 31812, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sconce", transliteration = "[skɑns]", translation = "настенный подсвечник, бра",
            definition = "A bracket fixed to a wall holding a candle or a lamp — common before electric lights.",
            definitionNative = "Кронштейн с огоньком или лампой — такие вешали вдоль коридоров и у зеркал.",
            example = "A candle burned in the iron sconce fixed to the corridor wall.",
            exampleNative = "Свеча горела в железном sconce, закреплённом на стене коридора.",
            pos = "noun", semanticGroup = "home_architecture", fillInBlankExclusions = listOf(31811L, 31813L, 31814L, 31815L),
            fillInBlankDistractors = listOf("mantelpiece", "door knocker", "coat hook", "picture frame", "handrail", "doorknob", "radiator", "keyhole", "letterbox", "doorbell", "tureen", "decanter", "teapot", "armchair", "footstool", "bathtub", "drainpipe", "hinge", "padlock")),

        WordEntity(id = 31813, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "mantelpiece", transliteration = "[ˈmæntəlˌpis]", translation = "каминная полка",
            definition = "The shelf above a fireplace — where the clock and family photographs stand.",
            definitionNative = "Выступ над очагом, где стоят часы и семейные фотографии.",
            example = "Christmas cards and a clock stood on the mantelpiece, just above the fireplace.",
            exampleNative = "Рождественские открытки и часы стояли на mantelpiece, прямо над камином.",
            pos = "noun", semanticGroup = "home_architecture", fillInBlankExclusions = listOf(31811L, 31812L, 31814L, 31815L),
            fillInBlankDistractors = listOf("hearthrug", "sconce", "chandelier", "sofa", "footstool", "armchair", "bedside table", "dressing table", "staircase", "doorstep", "floor", "ceiling", "doormat", "roof", "balcony", "carpet", "bathtub", "mattress"),
            quizConflicts = listOf(31825L)),

        WordEntity(id = 31814, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "escutcheon", transliteration = "[ɪˈskʌtʃən]", translation = "декоративная накладка вокруг замочной скважины",
            definition = "A small ornamental plate fixed around a keyhole or door handle for protection.",
            definitionNative = "Фигурная металлическая пластинка на двери, через отверстие в которой вставляют ключ.",
            example = "A worn brass escutcheon surrounded the keyhole, scratched by years of careless keys.",
            exampleNative = "Замочную скважину окружал потёртый латунный escutcheon, исцарапанный за годы неосторожными ключами.",
            pos = "noun", semanticGroup = "home_architecture", fillInBlankExclusions = listOf(31811L, 31812L, 31813L, 31815L),
            fillInBlankDistractors = listOf("doorknob", "hinge", "door knocker", "coat hook", "letterbox", "doorbell", "padlock", "bolt", "sconce", "candlestick", "curtain rod", "handrail", "teapot", "bell", "tureen", "kettle", "button", "thimble")),

        WordEntity(id = 31815, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "anteroom", transliteration = "[ˈæntiˌrum]", translation = "приёмная (комнатка перед главной)",
            definition = "A small waiting space that leads into a larger, grander hall.",
            definitionNative = "Небольшое помещение у входа в парадный зал, где посетители ждали своей очереди.",
            example = "The small anteroom outside the duke's study was full of visitors waiting to be received.",
            exampleNative = "Маленькая anteroom перед кабинетом герцога была полна посетителей, ожидающих приёма.",
            pos = "noun", semanticGroup = "home_architecture", fillInBlankExclusions = listOf(31808L, 31809L, 31810L, 31811L, 31812L, 31813L, 31814L),
            fillInBlankDistractors = listOf("larder", "scullery", "pantry", "attic", "cellar", "nursery", "laundry", "bathroom", "loft", "wine cellar", "coal shed", "boiler room", "henhouse", "dungeon", "wardrobe", "chimney", "fireplace", "cupboard"),
            quizConflicts = listOf(31808L, 31809L, 31810L, 31806L)),

        // ── home_servants (5) ──────────────────────────────────────────────

        WordEntity(id = 31816, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "chatelaine", transliteration = "[ˈʃætəˌleɪn]", translation = "хозяйка большого дома (с ключами на поясе)",
            definition = "The mistress of a great house, who carried the household keys at her belt.",
            definitionNative = "Госпожа замка или усадьбы, которая распоряжалась слугами и всеми запасами.",
            example = "The castle's proud chatelaine wore all its keys on her belt and ruled the servants.",
            exampleNative = "Гордая chatelaine замка носила на поясе все ключи и распоряжалась слугами.",
            pos = "noun", semanticGroup = "home_servants", fillInBlankExclusions = listOf(31817L, 31818L, 31819L, 31820L),
            fillInBlankDistractors = listOf("chambermaid", "scullion", "milkmaid", "dairymaid", "kitchen maid", "laundress", "seamstress", "washerwoman", "shepherdess", "ballerina", "nun", "bridesmaid", "schoolgirl", "goddaughter", "fortune teller", "actress", "toddler"),
            quizConflicts = listOf(31818L, 31819L)),

        WordEntity(id = 31817, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "scullion", transliteration = "[ˈskʌljən]", translation = "кухонный мальчик (мывший посуду)",
            definition = "The lowest kitchen helper in an old household — washed pots and ran errands.",
            definitionNative = "Самый младший слуга при поваре — скрёб котлы и бегал по поручениям.",
            example = "The cook shouted at the young scullion to scrub the greasy pots faster.",
            exampleNative = "Повар кричал юному scullion, чтобы тот быстрее отскребал жирные кастрюли.",
            pos = "noun", semanticGroup = "home_servants", fillInBlankExclusions = listOf(31816L, 31818L, 31819L, 31820L),
            fillInBlankDistractors = listOf("countess", "duchess", "governess", "tutor", "gamekeeper", "jester", "squire", "nobleman", "heiress", "bishop", "knight", "judge", "priest", "ambassador", "violinist", "poet", "bride", "admiral"),
            quizConflicts = listOf(31818L, 31819L, 31820L)),

        WordEntity(id = 31818, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "chambermaid", transliteration = "[ˈtʃeɪmbərˌmeɪd]", translation = "горничная (убирающая спальни)",
            definition = "A female servant who tidied the bedrooms and lit the morning fires.",
            definitionNative = "Служанка, которая застилала постели и разжигала утром огонь в каминах.",
            example = "The hotel chambermaid changed our sheets and left clean towels on the bed.",
            exampleNative = "Гостиничная chambermaid сменила нам простыни и оставила на кровати чистые полотенца.",
            pos = "noun", semanticGroup = "home_servants", fillInBlankExclusions = listOf(31816L, 31817L, 31819L, 31820L),
            quizConflicts = listOf(31816L, 31817L),
            fillInBlankDistractors = listOf("receptionist", "waiter", "doorman", "chef", "bartender", "lift operator", "sommelier", "gardener", "plumber", "accountant", "lifeguard", "pianist", "security guard", "barber", "electrician", "night watchman", "masseur")),

        WordEntity(id = 31819, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "butler", transliteration = "[ˈbʌtlər]", translation = "дворецкий",
            definition = "The chief male servant of a wealthy house, in charge of the wine and dining.",
            definitionNative = "Старший слуга в богатом доме, ведавший вином и столом.",
            example = "The butler, head of all the servants, opened the front door and took our coats.",
            exampleNative = "Парадную дверь открыл butler, главный над всеми слугами, и взял наши пальто.",
            pos = "noun", semanticGroup = "home_servants", fillInBlankExclusions = listOf(31816L, 31817L, 31818L, 31820L),
            fillInBlankDistractors = listOf("chambermaid", "scullion", "gardener", "governess", "cook", "gamekeeper", "coachman", "stable boy", "tutor", "milkmaid", "nanny", "laundress", "duke", "heiress", "shepherd", "jester", "blacksmith", "chimney sweep"),
            quizConflicts = listOf(31816L, 31817L, 31820L)),

        WordEntity(id = 31820, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "footman", transliteration = "[ˈfʊtmən]", translation = "лакей в ливрее",
            definition = "A liveried male servant who waited at table and stood by the carriage door.",
            definitionNative = "Слуга в нарядной форме, который подавал блюда и открывал дверцу кареты.",
            example = "A footman in livery jumped down from the coach and opened its door for the duchess.",
            exampleNative = "С кареты спрыгнул footman в ливрее и открыл дверцу герцогине.",
            pos = "noun", semanticGroup = "home_servants", fillInBlankExclusions = listOf(31816L, 31817L, 31818L, 31819L),
            fillInBlankDistractors = listOf("chambermaid", "governess", "milkmaid", "cook", "gardener", "seamstress", "laundress", "bishop", "priest", "judge", "shepherd", "nun", "blacksmith", "gravedigger", "monk", "toddler", "poet", "surgeon", "fisherman"),
            quizConflicts = listOf(31817L, 31819L)),

        // ── home_atmosphere (5) ────────────────────────────────────────────

        WordEntity(id = 31821, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "samovar", transliteration = "[ˈsæməˌvɑr]", translation = "самовар (русский латунный сосуд для чая)",
            definition = "A metal urn with a tap, used in Russian homes to boil water for tea.",
            definitionNative = "Металлический бак с краном и трубой, в котором кипятят воду за семейным столом.",
            example = "Grandfather lit the samovar with pine cones and we drank tea in the garden.",
            exampleNative = "Дедушка растопил samovar сосновыми шишками, и мы пили чай в саду.",
            pos = "noun", semanticGroup = "home_atmosphere", fillInBlankExclusions = listOf(31822L, 31823L, 31824L, 31825L),
            fillInBlankDistractors = listOf("decanter", "tureen", "sugar bowl", "saucer", "teaspoon", "thermos", "jug", "mug", "tray", "butter dish", "wine glass", "corkscrew", "tablecloth", "ladle", "napkin", "armchair", "footstool", "fridge", "hammock"),
            quizConflicts = listOf(31822L, 31823L)),

        WordEntity(id = 31822, setId = 318, languagePair = "en-ru", rarity = "EPIC",
            original = "decanter", transliteration = "[dɪˈkæntər]", translation = "графин для вина",
            definition = "A glass vessel into which wine is poured from the bottle to breathe before serving.",
            definitionNative = "Стеклянный сосуд, куда напиток переливают из бутылки, чтобы он подышал.",
            example = "He poured the old wine from its dusty bottle into a crystal decanter.",
            exampleNative = "Он перелил старое вино из пыльной бутылки в хрустальный decanter.",
            pos = "noun", semanticGroup = "home_atmosphere", fillInBlankExclusions = listOf(31821L, 31823L, 31824L, 31825L),
            fillInBlankDistractors = listOf("candlestick", "chandelier", "saucer", "ashtray", "butter dish", "salt cellar", "tray", "plate", "corkscrew", "teaspoon", "lampshade", "doorknob", "mirror", "paperweight", "sconce", "necklace", "picture frame", "figurine"),
            quizConflicts = listOf(31821L, 31823L)),

        WordEntity(id = 31823, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tureen", transliteration = "[təˈrin]", translation = "супница (с крышкой, для сервировки)",
            definition = "A deep covered dish from which soup or stew is served at the dinner table.",
            definitionNative = "Глубокая фарфоровая посудина с половником, из которой разливают первое по тарелкам.",
            example = "The maid lifted the lid of the tureen and ladled hot soup into our bowls.",
            exampleNative = "Служанка сняла крышку с tureen и разлила горячий суп по нашим мискам.",
            pos = "noun", semanticGroup = "home_atmosphere", fillInBlankExclusions = listOf(31821L, 31822L, 31824L, 31825L),
            fillInBlankDistractors = listOf("decanter", "teapot", "sugar bowl", "butter dish", "samovar", "coffee pot", "milk jug", "biscuit tin", "jam jar", "jewellery box", "dustbin", "piano", "suitcase", "wine bottle", "laundry basket", "inkwell", "treasure chest"),
            quizConflicts = listOf(31821L, 31822L)),

        WordEntity(id = 31824, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "chinoiserie", transliteration = "[ʃɪnˈwɑzəri]", translation = "шинуазри (европейский декор в восточном стиле)",
            definition = "A European decorative style with Far Eastern motifs — pagodas, dragons and willows.",
            definitionNative = "Западная мода на китайские мотивы в отделке — пагоды, драконы, ивы.",
            example = "The room was pure chinoiserie: pagodas on the wallpaper and dragons on the lacquered cabinets.",
            exampleNative = "Комната была образцом чистого chinoiserie: пагоды на обоях и драконы на лакированных шкафчиках.",
            pos = "noun", semanticGroup = "home_atmosphere", fillInBlankExclusions = listOf(31821L, 31822L, 31823L, 31825L),
            fillInBlankDistractors = listOf("minimalism", "modernism", "cubism", "impressionism", "realism", "surrealism", "pop art", "futurism", "brutalism", "classicism", "graffiti", "panelling", "upholstery", "embroidery", "calligraphy", "abstraction"),
            quizConflicts = listOf(31811L)),

        WordEntity(id = 31825, setId = 318, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hearthside", transliteration = "[ˈhɑrθˌsaɪd]", translation = "место у домашнего очага",
            definition = "The cosy spot beside the fireplace — where families gathered on cold evenings.",
            definitionNative = "Тёплый уголок у камина, где семья собиралась холодными вечерами.",
            example = "The old dog warmed himself at the hearthside, watching the logs burn.",
            exampleNative = "Старый пёс грелся у hearthside, глядя, как горят поленья.",
            pos = "noun", semanticGroup = "home_atmosphere", fillInBlankExclusions = listOf(31821L, 31822L, 31823L, 31824L),
            fillInBlankDistractors = listOf("bedside", "doorstep", "windowsill", "staircase", "dinner table", "front door", "washbasin", "balcony", "roadside", "riverside", "seaside", "lakeside", "poolside", "hillside", "graveside", "gate", "bus stop"),
            quizConflicts = listOf(31801L, 31813L)),
    )
}
