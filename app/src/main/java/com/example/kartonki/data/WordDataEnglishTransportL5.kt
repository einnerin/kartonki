package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Транспорт, Level 5 (носитель/архаика).
 * Set 317 — старинные кареты, парусные суда XVIII–XIX вв.,
 * исторические железнодорожные термины и архаичные части корабля.
 *
 * Rarity strategy: pure LEGENDARY (C2+) — все 25 слов либо исторические,
 * либо узкоспециализированные термины, которые носитель встречает разве
 * что в Patrick O'Brian, у Конрада или в музеях.
 *
 * Не пересекается с уже существующими сетами Транспорт:
 *   set 19  (L1 базовые: bus, train, car, ferry…)
 *   set 228 (L2 базовая транспортная лексика)
 *   set 229 (L3 логистика: cargo, freight, manifest…)
 *   set 252 (L2 аэропорт: gate, runway, boarding pass…)
 *   set 309 (L4 профессиональный: fuselage, keel, pantograph,
 *           viaduct, embankment, abutment, turnout…)
 *
 * SemanticGroups (5 × 5 = optimum 3-8):
 *   transport_archaic_carriages    — brougham, barouche, landau, phaeton, cabriolet
 *   transport_horse_drawn_light    — hansom, surrey, gig, sulky, droshky
 *   transport_archaic_sail         — schooner, clipper, galleon, brigantine, barque
 *   transport_archaic_rail         — wagonway, footplate, funicular, handcar, trestle
 *   transport_ship_parts_archaic   — mizzenmast, bowsprit, forecastle, binnacle, capstan
 *
 * Word IDs: 31701..31725 (setId × 100 + position).
 * NOT ALL_EXCLUSIVE — слова можно встретить в разных колодах.
 */
object WordDataEnglishTransportL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 317,
            name = "Транспорт",
            description = "Старинный транспорт: кареты, парусники и пристань, паланкин, железная дорога прошлого",
            orderIndex = 137,
            languagePair = "en-ru",
            topic = "Транспорт",
            level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── Архаичные кареты (4-колёсные) ──────────────────────────────────
        WordEntity(id = 31701, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "landau", transliteration = "[ˈlændaʊ]", translation = "ландо (карета с двумя верхами)",
            definition = "An elegant horse carriage whose soft roof opens in two halves, front and back.",
            definitionNative = "Нарядная конная повозка: складная крыша раскрывается посередине — вперёд и назад.",
            example = "The sun came out, so the coachman folded back both tops of the landau.",
            exampleNative = "Выглянуло солнце, и кучер откинул оба верха landau.",
            pos = "noun", semanticGroup = "transport_carriages",
            quizConflicts = listOf(31702L, 31703L, 31707L, 31723L),
            fillInBlankDistractors = listOf("barge", "submarine", "tugboat", "boxcar", "flatbed", "freighter", "chariot", "bulkhead", "binnacle", "wheelbarrow", "velocipede", "caboose", "handcar", "funicular", "locomotive")),

        WordEntity(id = 31702, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "phaeton", transliteration = "[ˈfeɪətən]", translation = "фаэтон (открытая коляска)",
            definition = "A light, fast, open carriage with four wheels, often driven by its owner.",
            definitionNative = "Лёгкая четырёхколёсная повозка с откидным верхом, которой часто правил сам хозяин.",
            example = "The young lord took the reins himself and raced his phaeton through the park.",
            exampleNative = "Молодой лорд сам взял вожжи и погнал свой phaeton по парку.",
            pos = "noun", semanticGroup = "transport_carriages",
            quizConflicts = listOf(31701L, 31703L, 31707L, 31723L),
            fillInBlankDistractors = listOf("schooner", "galleon", "velocipede", "handcar", "funicular", "barge", "tugboat", "brigantine", "palanquin", "frigate", "freighter", "caboose", "locomotive", "kayak", "submarine")),

        WordEntity(id = 31703, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hansom", transliteration = "[ˈhænsəm]", translation = "хэнсом (двухколёсный кэб)",
            definition = "A horse-drawn taxi for two, with the driver seated high up at the back.",
            definitionNative = "Конное такси старого Лондона: кучер сидит сзади, на высоком сиденье над пассажирами.",
            example = "Holmes hailed a hansom and shouted the address up to the driver behind him.",
            exampleNative = "Холмс остановил hansom и крикнул адрес кучеру, сидевшему наверху позади него.",
            pos = "noun", semanticGroup = "transport_carriages",
            quizConflicts = listOf(31701L, 31702L, 31705L, 31707L, 31723L),
            fillInBlankDistractors = listOf("wheelbarrow", "freighter", "tugboat", "boxcar", "velocipede", "handcar", "caboose", "galleon", "barque", "schooner", "trestle", "toboggan", "tractor", "frigate", "submarine")),

        WordEntity(id = 31704, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "palanquin", transliteration = "[ˌpælənˈkin]", translation = "паланкин",
            definition = "A covered seat or bed on poles, carried on the shoulders of several men.",
            definitionNative = "Крытые носилки на шестах: знатного человека в них несли на плечах слуги.",
            example = "Four servants lifted the palanquin onto their shoulders and carried the princess home.",
            exampleNative = "Четверо слуг подняли palanquin на плечи и понесли принцессу домой.",
            pos = "noun", semanticGroup = "transport_human_powered",
            quizConflicts = listOf(31705L),
            fillInBlankDistractors = listOf("galleon", "locomotive", "barouche", "brougham", "stagecoach", "funicular", "trestle", "chariot", "wharf", "freighter", "gazebo", "carousel", "windmill", "tugboat", "droshky")),

        WordEntity(id = 31705, setId = 317, languagePair = "en-ru", rarity = "EPIC",
            original = "rickshaw", transliteration = "[ˈrɪkʃɔ]", translation = "рикша (повозка)",
            definition = "A light two-wheeled cart for passengers, pulled through the streets by a person on foot.",
            definitionNative = "Лёгкая тележка с сиденьем: пассажира везёт не лошадь, а бегущий впереди человек.",
            example = "A thin man ran barefoot through the crowd, pulling two tourists in his rickshaw.",
            exampleNative = "Худой мужчина бежал босиком сквозь толпу и вёз двух туристов в своей rickshaw.",
            pos = "noun", semanticGroup = "transport_human_powered",
            quizConflicts = listOf(31703L, 31704L),
            fillInBlankDistractors = listOf("locomotive", "freighter", "schooner", "galleon", "funicular", "tugboat", "barge", "submarine", "helicopter", "caboose", "clipper", "bulldozer", "hovercraft", "brigantine", "limousine")),

        // ── Лёгкие конные экипажи / наёмные ────────────────────────────────
        WordEntity(id = 31706, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "postilion", transliteration = "[poʊˈstɪljən]", translation = "форейтор",
            definition = "A man who rides one of a carriage's front horses to guide the team.",
            definitionNative = "Верховой, который ведёт карету, сидя на одной из передних лошадей.",
            example = "The postilion guided the royal coach from the back of its front left horse.",
            exampleNative = "Сидя верхом на передней левой лошади, postilion направлял королевскую карету.",
            pos = "noun", semanticGroup = "transport_carriages",
            fillInBlankDistractors = listOf("stevedore", "stowaway", "chauffeur", "gondolier", "helmsman", "boatswain", "locksmith", "chambermaid", "bellhop", "sommelier", "auctioneer", "seamstress", "upholsterer", "ferryman", "pilot")),

        WordEntity(id = 31707, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "equipage", transliteration = "[ˈɛkwəpɪʤ]", translation = "экипаж, выезд (карета с лошадьми и слугами)",
            definition = "A rich person's coach together with its horses and servants.",
            definitionNative = "Всё, с чем вельможа появлялся на улице: и упряжка, и кучер, и лакеи в ливреях.",
            example = "The duke's equipage filled the street: a golden coach, six horses and four footmen.",
            exampleNative = "Герцогский equipage занял всю улицу: золотая карета, шесть лошадей и четыре лакея.",
            pos = "noun", semanticGroup = "transport_carriages",
            quizConflicts = listOf(31701L, 31702L, 31703L, 31723L),
            fillInBlankDistractors = listOf("tapestry", "armoire", "samovar", "gazebo", "goblet", "epaulet", "tailcoat", "schooner", "heirloom", "chandelier", "greenhouse", "vineyard", "topiary", "scullery", "telescope")),

        WordEntity(id = 31708, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "schooner", transliteration = "[ˈskunər]", translation = "шхуна",
            definition = "A sailing ship with two or more masts and sails set along its length.",
            definitionNative = "Парусник, у которого две мачты или больше, а паруса в основном косые.",
            example = "With the wind filling its sails, the schooner slipped out of the harbor.",
            exampleNative = "Ветер наполнил паруса, и schooner выскользнула из гавани.",
            pos = "noun", semanticGroup = "transport_sailing_ships",
            quizConflicts = listOf(31709L, 31710L, 31711L),
            fillInBlankDistractors = listOf("stagecoach", "brougham", "hansom", "barouche", "handcar", "caboose", "velocipede", "funicular", "rickshaw", "wheelbarrow", "trestle", "boxcar", "locomotive", "bulldozer", "streetcar")),

        WordEntity(id = 31709, setId = 317, languagePair = "en-ru", rarity = "EPIC",
            original = "clipper", transliteration = "[ˈklɪpər]", translation = "клипер (быстроходный парусник)",
            definition = "A slim, very fast merchant sailing ship of the 1800s.",
            definitionNative = "Узкое торговое судно XIX века, самое скорое на море: возило чай из Китая в Европу.",
            example = "The clipper raced home from China under full sail, loaded with fresh tea.",
            exampleNative = "Нагруженный свежим чаем, clipper на всех парусах мчался домой из Китая.",
            pos = "noun", semanticGroup = "transport_sailing_ships",
            quizConflicts = listOf(31708L, 31710L, 31711L),
            fillInBlankDistractors = listOf("stagecoach", "locomotive", "carousel", "boxcar", "funicular", "helicopter", "rickshaw", "lighthouse", "phaeton", "palanquin", "caboose", "snowmobile", "chariot", "wheelbarrow", "motorcycle")),

        WordEntity(id = 31710, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "galleon", transliteration = "[ˈgæliən]", translation = "галеон",
            definition = "A huge Spanish sailing ship of the 1500s that carried gold and guns.",
            definitionNative = "Огромный старинный военный парусник: испанцы возили на нём золото из Америки.",
            example = "Divers found chests of Spanish gold in the wreck of the old galleon.",
            exampleNative = "Водолазы нашли сундуки с испанским золотом среди обломков старого galleon.",
            pos = "noun", semanticGroup = "transport_sailing_ships",
            quizConflicts = listOf(31708L, 31709L, 31711L),
            fillInBlankDistractors = listOf("handcar", "brougham", "velocipede", "caboose", "barouche", "hansom", "landau", "boxcar", "rickshaw", "wheelbarrow", "sulky", "funicular", "tractor", "snowmobile", "streetcar")),

        // ── Архаичные парусные суда ────────────────────────────────────────
        WordEntity(id = 31711, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "brigantine", transliteration = "[ˈbrɪgənˌtin]", translation = "бригантина",
            definition = "A two-masted ship with square sails only on the front mast.",
            definitionNative = "Двухмачтовое судно: на передней мачте паруса прямые, на задней в основном косые.",
            example = "The storm broke both masts of the brigantine and tore its square sails.",
            exampleNative = "Шторм сломал обе мачты brigantine и разорвал её прямые паруса.",
            pos = "noun", semanticGroup = "transport_sailing_ships",
            quizConflicts = listOf(31708L, 31709L, 31710L),
            fillInBlankDistractors = listOf("stagecoach", "caboose", "landau", "palanquin", "chariot", "velocipede", "pagoda", "phaeton", "trestle", "gazebo", "surrey", "boxcar", "carousel", "lighthouse", "locomotive")),

        WordEntity(id = 31712, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mizzenmast", transliteration = "[ˈmɪzənˌmæst]", translation = "бизань-мачта",
            definition = "On a large sailing ship, the tall pole for sails nearest the back.",
            definitionNative = "Самый задний из трёх высоких столбов для парусов на старинном корабле.",
            example = "To fix the torn sail near the stern, a sailor climbed the mizzenmast.",
            exampleNative = "Чтобы починить порванный парус у кормы, матрос залез на mizzenmast.",
            pos = "noun", semanticGroup = "transport_ship_parts",
            quizConflicts = listOf(31713L, 31715L),
            fillInBlankDistractors = listOf("capstan", "pergola", "trestle", "keel", "rudder", "caboose", "wharf", "portico", "parapet", "balustrade", "obelisk", "bulkhead", "hammock", "drawbridge", "porthole")),

        WordEntity(id = 31713, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bowsprit", transliteration = "[ˈbaʊˌsprɪt]", translation = "бушприт",
            definition = "A long pole that points forward from the front of a sailing ship.",
            definitionNative = "Длинный брус, который торчит вперёд с носа парусного корабля.",
            example = "The bowsprit stuck out over the waves ahead of the ship like a spear.",
            exampleNative = "Впереди корабля над волнами, словно копьё, торчал bowsprit.",
            pos = "noun", semanticGroup = "transport_ship_parts",
            quizConflicts = listOf(31712L, 31714L),
            fillInBlankDistractors = listOf("binnacle", "capstan", "keel", "rudder", "stern", "bulkhead", "caboose", "porthole", "mooring", "ballast", "scullery", "hammock", "propeller", "hatch", "bilge")),

        WordEntity(id = 31714, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "forecastle", transliteration = "[ˈfoʊksəl]", translation = "полубак (носовая надстройка корабля)",
            definition = "The front part of a ship, where the sailors used to live.",
            definitionNative = "Передняя часть старого судна под приподнятой палубой — там жили матросы.",
            example = "The crew slept in the forecastle, right at the front of the ship.",
            exampleNative = "Команда спала в forecastle, в самой передней части корабля.",
            pos = "noun", semanticGroup = "transport_ship_parts",
            quizConflicts = listOf(31713L, 31715L),
            fillInBlankDistractors = listOf("caboose", "gazebo", "capstan", "bulkhead", "stern", "keel", "rudder", "wharf", "boxcar", "trestle", "funicular", "stagecoach", "lighthouse", "boathouse", "hayloft")),

        WordEntity(id = 31715, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "binnacle", transliteration = "[ˈbɪnəkəl]", translation = "нактоуз (тумба для компаса)",
            definition = "A stand on a ship's deck that holds and protects the compass.",
            definitionNative = "Подставка на палубе перед рулевым, внутри — прибор со стрелкой на север.",
            example = "At night a small lamp in the binnacle lit up the ship's compass.",
            exampleNative = "Ночью маленькая лампа в binnacle освещала корабельный компас.",
            pos = "noun", semanticGroup = "transport_ship_parts",
            quizConflicts = listOf(31712L, 31714L, 31717L, 31725L),
            fillInBlankDistractors = listOf("capstan", "rudder", "keel", "ballast", "oar", "mooring", "bowsprit", "epaulet", "trestle", "bollard", "hawser", "propeller", "spindle", "buoy", "hammock")),

        // ── Старая железная дорога ─────────────────────────────────────────
        WordEntity(id = 31716, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "capstan", transliteration = "[ˈkæpstən]", translation = "шпиль (якорная лебёдка)",
            definition = "A big upright drum on deck that sailors push around to pull in heavy ropes.",
            definitionNative = "Вертикальный вал на палубе: матросы ходят вокруг и наматывают на него канат.",
            example = "Eight sailors pushed the bars of the capstan around until the anchor came up.",
            exampleNative = "Восемь матросов толкали по кругу рычаги capstan, пока не поднялся якорь.",
            pos = "noun", semanticGroup = "transport_ship_parts",
            quizConflicts = listOf(31725L),
            fillInBlankDistractors = listOf("binnacle", "rudder", "bulkhead", "keel", "mizzenmast", "bowsprit", "forecastle", "gangway", "caboose", "stern", "galley", "hammock", "porthole", "hatch", "cannon")),

        WordEntity(id = 31717, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bulkhead", transliteration = "[ˈbʌlkˌhɛd]", translation = "переборка (стена внутри корабля)",
            definition = "A strong wall inside a ship that keeps water from spreading.",
            definitionNative = "Прочная перегородка на судне: если один отсек затопит, в соседний вода не пройдёт.",
            example = "One section flooded, but a steel bulkhead kept the rest of the ship dry.",
            exampleNative = "Один отсек затопило, но благодаря стальной bulkhead остальная часть корабля осталась сухой.",
            pos = "noun", semanticGroup = "transport_ship_parts",
            quizConflicts = listOf(31715L, 31724L),
            fillInBlankDistractors = listOf("rudder", "bowsprit", "capstan", "spindle", "oar", "mizzenmast", "gangway", "bollard", "figurehead", "ladle", "trestle", "lathe", "propeller", "anchor", "cannon")),

        WordEntity(id = 31718, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "stevedore", transliteration = "[ˈstivəˌdɔr]", translation = "докер, портовый грузчик",
            definition = "A person whose job is loading and unloading ships.",
            definitionNative = "Рабочий у причала: выносит из трюмов ящики и мешки.",
            example = "My uncle is a stevedore: he spends all day loading and unloading ships.",
            exampleNative = "Мой дядя — stevedore: он целыми днями грузит и разгружает суда.",
            pos = "noun", semanticGroup = "transport_port",
            fillInBlankDistractors = listOf("locksmith", "postilion", "chauffeur", "sommelier", "coroner", "magistrate", "proofreader", "radiologist", "bellhop", "lexicographer", "gondolier", "paralegal", "metallurgist", "cryptographer", "barber")),

        WordEntity(id = 31719, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "caboose", transliteration = "[kəˈbus]", translation = "служебный вагон (в конце поезда)",
            definition = "The last car of a freight train, where the crew used to ride.",
            definitionNative = "Последний в товарном составе: в нём ехала и отдыхала бригада железнодорожников.",
            example = "The conductor rode in the caboose and watched the long freight train from behind.",
            exampleNative = "Кондуктор ехал в caboose и следил сзади за длинным товарным поездом.",
            pos = "noun", semanticGroup = "transport_old_railroad",
            quizConflicts = listOf(31720L, 31722L),
            fillInBlankDistractors = listOf("palanquin", "stagecoach", "schooner", "hansom", "barge", "galleon", "forecastle", "rickshaw", "landau", "wheelbarrow", "clipper", "phaeton", "lighthouse", "submarine", "ferry")),

        WordEntity(id = 31720, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "handcar", transliteration = "[ˈhændˌkɑr]", translation = "ручная дрезина",
            definition = "A small open rail vehicle that moves when people pump a lever up and down.",
            definitionNative = "Тележка на рельсах: едет, пока рабочие качают рычаг вверх-вниз.",
            example = "Two workers pumped the lever, and the handcar rolled slowly along the rails.",
            exampleNative = "Двое рабочих качали рычаг, и handcar медленно катилась по рельсам.",
            pos = "noun", semanticGroup = "transport_old_railroad",
            quizConflicts = listOf(31719L, 31722L),
            fillInBlankDistractors = listOf("schooner", "stagecoach", "galleon", "hansom", "rickshaw", "barge", "palanquin", "frigate", "wheelbarrow", "tugboat", "landau", "brigantine", "chariot", "submarine", "sailboat")),

        // ── Архаичные части парусника ──────────────────────────────────────
        WordEntity(id = 31721, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "trestle", transliteration = "[ˈtrɛsəl]", translation = "эстакада (деревянный мост)",
            definition = "A high bridge for trains, held up by many crossed wooden beams.",
            definitionNative = "Высокая конструкция из скреплённых брёвен: по ней поезд идёт над оврагом.",
            example = "The train crossed the deep valley on a tall wooden trestle.",
            exampleNative = "Поезд пересёк глубокую долину по высокой деревянной trestle.",
            pos = "noun", semanticGroup = "transport_old_railroad",
            fillInBlankDistractors = listOf("mizzenmast", "gazebo", "pergola", "obelisk", "armoire", "barge", "palanquin", "capstan", "wharf", "totem", "minaret", "velocipede", "easel", "banister", "windmill")),

        WordEntity(id = 31722, setId = 317, languagePair = "en-ru", rarity = "EPIC",
            original = "funicular", transliteration = "[fjuˈnɪkjələr]", translation = "фуникулёр",
            definition = "A mountain railway whose cars are pulled up a steep slope by a cable.",
            definitionNative = "Вагончики на тросе, которые поднимают людей по рельсам на крутой склон.",
            example = "Pulled by a strong cable, the funicular climbed slowly up the steep mountainside.",
            exampleNative = "Прочный трос тянул funicular, и тот медленно полз вверх по крутому склону горы.",
            pos = "noun", semanticGroup = "transport_old_railroad",
            quizConflicts = listOf(31719L, 31720L),
            fillInBlankDistractors = listOf("schooner", "freighter", "tugboat", "windmill", "galleon", "brigantine", "frigate", "clipper", "submarine", "helicopter", "hovercraft", "kayak", "sailboat", "pergola", "ferry")),

        WordEntity(id = 31723, setId = 317, languagePair = "en-ru", rarity = "EPIC",
            original = "stagecoach", transliteration = "[ˈsteɪʤˌkoʊʧ]", translation = "дилижанс",
            definition = "A large horse-drawn carriage that carried passengers and mail between towns.",
            definitionNative = "Большая карета, которая возила пассажиров и почту из города в город по расписанию.",
            example = "The stagecoach stopped at the inn to change horses and pick up the mail.",
            exampleNative = "Stagecoach остановился у постоялого двора, чтобы сменить лошадей и забрать почту.",
            pos = "noun", semanticGroup = "transport_carriages",
            quizConflicts = listOf(31701L, 31702L, 31703L, 31707L),
            fillInBlankDistractors = listOf("schooner", "freighter", "locomotive", "clipper", "tugboat", "helicopter", "submarine", "funicular", "hovercraft", "caboose", "palanquin", "bulldozer", "handcar", "galleon", "glider")),

        WordEntity(id = 31724, setId = 317, languagePair = "en-ru", rarity = "EPIC",
            original = "wharf", transliteration = "[wɔrf]", translation = "пристань",
            definition = "A long platform by the water where ships are loaded and unloaded.",
            definitionNative = "Площадка у берега, где суда стоят под погрузкой и разгрузкой.",
            example = "Workers unloaded heavy crates from the ship straight onto the wharf.",
            exampleNative = "Рабочие выгружали тяжёлые ящики с корабля прямо на wharf.",
            pos = "noun", semanticGroup = "transport_port",
            quizConflicts = listOf(31717L),
            fillInBlankDistractors = listOf("obelisk", "rudder", "keel", "taxiway", "bowsprit", "parapet", "mizzenmast", "oar", "banister", "tapestry", "chandelier", "hammock", "buoy", "balcony", "lighthouse")),

        WordEntity(id = 31725, setId = 317, languagePair = "en-ru", rarity = "EPIC",
            original = "helm", transliteration = "[hɛlm]", translation = "штурвал",
            definition = "The wheel or handle used to steer a ship.",
            definitionNative = "Колесо, которым рулевой поворачивает судно.",
            example = "The captain stood at the helm and turned the ship away from the rocks.",
            exampleNative = "Капитан, стоявший за helm, увёл корабль от скал.",
            pos = "noun", semanticGroup = "transport_ship_parts",
            quizConflicts = listOf(31715L, 31716L),
            fillInBlankDistractors = listOf("anvil", "lectern", "loom", "easel", "spindle", "samovar", "turnstile", "armoire", "keel", "griddle", "altar", "furnace", "pulpit", "trestle", "bollard")),
    )
}
