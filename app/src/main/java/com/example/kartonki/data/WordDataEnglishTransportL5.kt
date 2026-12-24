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
            description = "Архаичный транспорт и специализированные термины",
            orderIndex = 137,
            languagePair = "en-ru",
            topic = "Транспорт",
            level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── Архаичные кареты (4-колёсные) ──────────────────────────────────
        WordEntity(id = 31701, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "brougham", transliteration = "[ˈbruːəm]", translation = "брум (закрытая карета)",
            definition = "A small closed four-wheeled coach for one horse, common in Victorian London.",
            definitionNative = "Небольшой экипаж с крышей и дверцами, на одну лошадь, из викторианского Лондона.",
            example = "A single horse pulled the doctor's closed black brougham through foggy Victorian London.",
            exampleNative = "Одна лошадь везла закрытый чёрный brougham доктора по туманному викторианскому Лондону.",
            pos = "noun", semanticGroup = "transport_archaic_carriages",
            fillInBlankExclusions = listOf(31702L, 31703L, 31704L, 31705L),
            fillInBlankDistractors = listOf("locomotive", "steamship", "ferry", "funicular", "bicycle", "motorcycle", "gondola", "schooner", "galleon", "clipper", "brigantine", "canoe", "submarine", "lifeboat", "helicopter", "kayak", "hovercraft", "scooter"),
            quizConflicts = listOf(31702L, 31703L, 31705L, 31706L, 31708L)),

        WordEntity(id = 31702, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "barouche", transliteration = "[bəˈruːʃ]", translation = "баруш (лёгкая открытая коляска)",
            definition = "An elegant open four-wheeled carriage with a folding hood at the back.",
            definitionNative = "Изящный четырёхколёсный экипаж для летних прогулок, с откидным верхом сзади.",
            example = "On sunny days, two horses drew the duchess through the park in her open barouche.",
            exampleNative = "В солнечные дни пара лошадей возила герцогиню по парку в открытом barouche.",
            pos = "noun", semanticGroup = "transport_archaic_carriages",
            fillInBlankExclusions = listOf(31701L, 31703L, 31704L, 31705L),
            fillInBlankDistractors = listOf("gondola", "tractor", "dinghy", "motorboat", "steamboat", "yacht", "speedboat", "canoe", "raft", "lifeboat", "kayak", "sailboat", "ferry", "schooner", "glider", "hovercraft", "clipper", "galleon"),
            quizConflicts = listOf(31701L, 31703L, 31704L, 31705L, 31707L, 31710L)),

        WordEntity(id = 31703, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "landau", transliteration = "[ˈlændɔː]", translation = "ландо (карета с двумя верхами)",
            definition = "A grand four-wheeled carriage with two folding tops that meet in the middle.",
            definitionNative = "Парадный экипаж, крыша которого раскрывается на обе стороны — вперёд и назад.",
            example = "Four white horses pulled the royal landau, its two folding tops lowered for the crowds.",
            exampleNative = "Четыре белые лошади везли королевское landau, оба складных верха которого опустили ради толпы.",
            pos = "noun", semanticGroup = "transport_archaic_carriages",
            fillInBlankExclusions = listOf(31701L, 31702L, 31704L, 31705L),
            fillInBlankDistractors = listOf("yacht", "locomotive", "steamship", "gondola", "ferry", "motorcycle", "funicular", "galleon", "submarine", "helicopter", "lifeboat", "bicycle", "schooner", "airship", "hovercraft", "canoe", "brigantine", "glider"),
            quizConflicts = listOf(31701L, 31702L, 31704L, 31705L, 31707L)),

        WordEntity(id = 31704, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "phaeton", transliteration = "[ˈfeɪtən]", translation = "фаэтон (открытая коляска)",
            definition = "A light open four-wheeled carriage favoured by sporting young men of fashion.",
            definitionNative = "Быстрый лёгкий экипаж без крыши, на четырёх колёсах — мечта молодых щёголей.",
            example = "The young lord cracked his whip and raced his open phaeton past the other carriages.",
            exampleNative = "Молодой лорд щёлкнул кнутом и промчался на открытом phaeton мимо других экипажей.",
            pos = "noun", semanticGroup = "transport_archaic_carriages",
            fillInBlankExclusions = listOf(31701L, 31702L, 31703L, 31705L),
            fillInBlankDistractors = listOf("motorboat", "steamboat", "locomotive", "gondola", "yacht", "speedboat", "dinghy", "canoe", "kayak", "hovercraft", "glider", "submarine", "schooner", "galleon", "lifeboat", "sailboat", "clipper", "raft", "tugboat"),
            quizConflicts = listOf(31702L, 31703L, 31705L, 31707L, 31708L, 31710L)),

        WordEntity(id = 31705, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cabriolet", transliteration = "[ˌkæbrɪəˈleɪ]", translation = "кабриолет (двухколёсная коляска)",
            definition = "A light two-wheeled hooded carriage drawn by a single horse, popular before motor cars.",
            definitionNative = "Лёгкий городской экипаж с откидным верхом и одной лошадью, из времён до автомобилей.",
            example = "The cabriolet had just two wheels, a folding hood and one patient old horse.",
            exampleNative = "У cabriolet было всего два колеса, складной верх и одна терпеливая старая лошадь.",
            pos = "noun", semanticGroup = "transport_archaic_carriages",
            fillInBlankExclusions = listOf(31701L, 31702L, 31703L, 31704L),
            fillInBlankDistractors = listOf("bicycle", "locomotive", "motorcycle", "tractor", "scooter", "funicular", "gondola", "yacht", "canoe", "helicopter", "steamship", "submarine", "ferry", "lifeboat", "schooner", "kayak", "glider", "hovercraft", "galleon"),
            quizConflicts = listOf(31701L, 31702L, 31703L, 31704L, 31706L, 31708L, 31709L)),

        // ── Лёгкие конные экипажи / наёмные ────────────────────────────────
        WordEntity(id = 31706, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hansom", transliteration = "[ˈhænsəm]", translation = "хэнсом (двухколёсный кэб)",
            definition = "A two-wheeled cab where the driver sits up high behind the passengers.",
            definitionNative = "Лондонский экипаж по найму: кучер сидит высоко сзади, за спиной у пассажиров.",
            example = "Holmes jumped into a hansom, and the driver behind him whipped up the horse.",
            exampleNative = "Холмс прыгнул в hansom, и кучер позади него подхлестнул лошадь.",
            pos = "noun", semanticGroup = "transport_horse_drawn_light",
            fillInBlankExclusions = listOf(31707L, 31708L, 31709L, 31710L),
            fillInBlankDistractors = listOf("bicycle", "locomotive", "ferry", "gondola", "funicular", "motorcycle", "steamship", "galleon", "schooner", "submarine", "helicopter", "lifeboat", "clipper", "canoe", "yacht", "barque", "brigantine", "kayak"),
            quizConflicts = listOf(31709L, 31705L, 31708L, 31701L)),

        WordEntity(id = 31707, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "surrey", transliteration = "[ˈsʌri]", translation = "сюрри (коляска с балдахином)",
            definition = "A four-wheeled American carriage with two seats and a fringed canopy on top.",
            definitionNative = "Американский семейный экипаж: четыре колеса, два ряда сидений и навес с бахромой.",
            example = "The farmer's pony pulled the family to church in a surrey with a fringed canopy.",
            exampleNative = "Пони фермера везла семью в церковь в surrey под навесом с бахромой.",
            pos = "noun", semanticGroup = "transport_horse_drawn_light",
            fillInBlankExclusions = listOf(31706L, 31708L, 31709L, 31710L),
            fillInBlankDistractors = listOf("tractor", "locomotive", "gondola", "steamboat", "motorboat", "ferry", "dinghy", "canoe", "galleon", "submarine", "helicopter", "lifeboat", "yacht", "kayak", "schooner", "glider", "hovercraft", "speedboat"),
            quizConflicts = listOf(31704L, 31710L, 31702L, 31703L)),

        WordEntity(id = 31708, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gig", transliteration = "[ɡɪɡ]", translation = "гиг (лёгкая двуколка)",
            definition = "A simple two-wheeled vehicle pulled by one horse, seating just one or two people.",
            definitionNative = "Простая повозка на одну лошадь, где хватает места лишь одному-двум седокам.",
            example = "The country doctor drove his little gig from farm to farm behind a tired horse.",
            exampleNative = "Сельский врач объезжал ферму за фермой на своём маленьком gig, запряжённом усталой лошадью.",
            pos = "noun", semanticGroup = "transport_horse_drawn_light",
            fillInBlankExclusions = listOf(31706L, 31707L, 31709L, 31710L),
            fillInBlankDistractors = listOf("motorcycle", "locomotive", "motorboat", "steamboat", "gondola", "tugboat", "ferry", "canoe", "yacht", "submarine", "galleon", "kayak", "schooner", "hovercraft", "speedboat", "dinghy", "glider", "clipper"),
            quizConflicts = listOf(31701L, 31704L, 31705L, 31706L, 31709L, 31710L)),

        WordEntity(id = 31709, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sulky", transliteration = "[ˈsʌlki]", translation = "сулки (беговая двуколка)",
            definition = "A very light two-wheeled racing cart for one driver in harness racing.",
            definitionNative = "Невесомая повозка на ипподроме: лошадь идёт рысью, а наездник сидит прямо за ней.",
            example = "The racehorse trotted round the track, pulling the driver in a light sulky.",
            exampleNative = "Рысак бежал по дорожке и вёз наездника в лёгком sulky.",
            pos = "noun", semanticGroup = "transport_horse_drawn_light",
            fillInBlankExclusions = listOf(31706L, 31707L, 31708L, 31710L),
            fillInBlankDistractors = listOf("scooter", "locomotive", "dinghy", "motorboat", "gondola", "speedboat", "rowing boat", "canoe", "kayak", "glider", "yacht", "submarine", "helicopter", "lifeboat", "schooner", "sailboat", "hovercraft", "tugboat", "ferry"),
            quizConflicts = listOf(31705L, 31706L, 31708L)),

        WordEntity(id = 31710, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "droshky", transliteration = "[ˈdrɒʃki]", translation = "дрожки (лёгкий русский экипаж)",
            definition = "A low Russian open carriage on which riders sit astride a long bench.",
            definitionNative = "Низкая открытая коляска старой Москвы: пассажиры сидели на узкой длинной скамье.",
            example = "The coachman harnessed his horse to the droshky and drove us across old Moscow.",
            exampleNative = "Кучер запряг лошадь в droshky и повёз нас через старую Москву.",
            pos = "noun", semanticGroup = "transport_horse_drawn_light",
            fillInBlankExclusions = listOf(31706L, 31707L, 31708L, 31709L),
            fillInBlankDistractors = listOf("bicycle", "locomotive", "tractor", "steamboat", "gondola", "ferry", "motorboat", "canoe", "submarine", "yacht", "helicopter", "schooner", "lifeboat", "kayak", "galleon", "glider", "dinghy", "hovercraft"),
            quizConflicts = listOf(31704L, 31707L, 31708L, 31702L)),

        // ── Архаичные парусные суда ────────────────────────────────────────
        WordEntity(id = 31711, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "schooner", transliteration = "[ˈskuːnər]", translation = "шхуна",
            definition = "A sailing vessel with two or more masts and fore-and-aft rigged sails.",
            definitionNative = "Парусное судно с двумя или более мачтами и косыми парусами.",
            example = "The schooner raised its sails and left the harbour before sunrise.",
            exampleNative = "До рассвета schooner подняла паруса и вышла из гавани.",
            pos = "noun", semanticGroup = "transport_archaic_sail",
            fillInBlankExclusions = listOf(31712L, 31713L, 31714L, 31715L),
            fillInBlankDistractors = listOf("locomotive", "helicopter", "tram", "lorry", "stagecoach", "motorcycle", "funicular", "brougham", "hansom", "barouche", "handcar", "tractor", "bicycle", "scooter", "trolleybus", "sledge", "ambulance", "rickshaw"),
            quizConflicts = listOf(31712L, 31713L, 31714L, 31715L)),

        WordEntity(id = 31712, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "clipper", transliteration = "[ˈklɪpər]", translation = "клипер (быстроходный парусник)",
            definition = "A tall, very fast sailing ship of the nineteenth century, used for tea and wool runs.",
            definitionNative = "Стройное торговое судно XIX века, самое скорое в море, — возило чай из Китая в Европу.",
            example = "The clipper raced home from China with its sails full and its hold packed with tea.",
            exampleNative = "Из Китая clipper мчался домой с полными парусами и трюмом, набитым чаем.",
            pos = "noun", semanticGroup = "transport_archaic_sail",
            fillInBlankExclusions = listOf(31711L, 31713L, 31714L, 31715L),
            fillInBlankDistractors = listOf("locomotive", "stagecoach", "lorry", "helicopter", "tram", "motorcycle", "funicular", "brougham", "landau", "phaeton", "handcar", "tractor", "bicycle", "scooter", "trolleybus", "sledge", "ambulance", "rickshaw"),
            quizConflicts = listOf(31713L, 31714L, 31715L, 31711L)),

        WordEntity(id = 31713, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "galleon", transliteration = "[ˈɡæliən]", translation = "галеон",
            definition = "A heavy three-masted Spanish sailing warship used to carry treasure from the New World.",
            definitionNative = "Тяжёлый трёхмачтовый испанский военный парусник — возил серебро из Нового Света.",
            example = "Pirates boarded the Spanish galleon in the open sea and seized its gold.",
            exampleNative = "Пираты взяли на абордаж испанский galleon в открытом море и захватили его золото.",
            pos = "noun", semanticGroup = "transport_archaic_sail",
            fillInBlankExclusions = listOf(31711L, 31712L, 31714L, 31715L),
            fillInBlankDistractors = listOf("stagecoach", "locomotive", "tram", "lorry", "helicopter", "funicular", "motorcycle", "cabriolet", "landau", "surrey", "handcar", "tractor", "bicycle", "scooter", "trolleybus", "sledge", "ambulance", "rickshaw"),
            quizConflicts = listOf(31712L, 31714L, 31715L, 31711L)),

        WordEntity(id = 31714, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "brigantine", transliteration = "[ˈbrɪɡəntiːn]", translation = "бригантина",
            definition = "A two-masted vessel with one mast carrying square sails and the other fore-and-aft rigged.",
            definitionNative = "Двухмачтовое судно — на одной мачте прямые паруса, на другой косые.",
            example = "A storm at sea snapped both masts of the old brigantine.",
            exampleNative = "Шторм на море сломал обе мачты старой brigantine.",
            pos = "noun", semanticGroup = "transport_archaic_sail",
            fillInBlankExclusions = listOf(31711L, 31712L, 31713L, 31715L),
            fillInBlankDistractors = listOf("locomotive", "tram", "stagecoach", "helicopter", "lorry", "funicular", "motorcycle", "barouche", "hansom", "gig", "handcar", "tractor", "bicycle", "scooter", "trolleybus", "sledge", "ambulance", "rickshaw"),
            quizConflicts = listOf(31712L, 31713L, 31715L, 31711L)),

        WordEntity(id = 31715, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "barque", transliteration = "[bɑːk]", translation = "барк (старинное морское судно)",
            definition = "A three-masted ship whose rear mast carries only fore-and-aft sails.",
            definitionNative = "Парусник с тремя мачтами: на двух передних паруса прямые, на задней — косые.",
            example = "The barque crossed the ocean under full sail, all three masts creaking in the wind.",
            exampleNative = "Под всеми парусами barque пересёк океан, и все три его мачты скрипели на ветру.",
            pos = "noun", semanticGroup = "transport_archaic_sail",
            fillInBlankExclusions = listOf(31711L, 31712L, 31713L, 31714L),
            fillInBlankDistractors = listOf("locomotive", "helicopter", "stagecoach", "tram", "lorry", "funicular", "motorcycle", "brougham", "droshky", "phaeton", "handcar", "tractor", "bicycle", "scooter", "trolleybus", "sledge", "ambulance", "rickshaw"),
            quizConflicts = listOf(31712L, 31713L, 31714L, 31711L)),

        // ── Старая железная дорога ─────────────────────────────────────────
        WordEntity(id = 31716, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "wagonway", transliteration = "[ˈwæɡənweɪ]", translation = "вагонетная дорога (предтеча ж/д)",
            definition = "An early track of wooden or iron rails for horse-drawn coal carts in the mines.",
            definitionNative = "Ранний путь из деревянных или железных рельсов — лошади тянули по нему тележки с углём.",
            example = "Horses pulled coal carts along the rails of the wagonway long before steam trains.",
            exampleNative = "Лошади тянули тележки с углём по рельсам wagonway задолго до паровозов.",
            pos = "noun", semanticGroup = "transport_archaic_rail",
            fillInBlankExclusions = listOf(31717L, 31718L, 31719L, 31720L),
            fillInBlankDistractors = listOf("motorway", "canal", "runway", "footpath", "driveway", "car park", "ski lift", "aqueduct", "airport", "escalator", "river", "pavement", "lighthouse", "vineyard", "racecourse", "lagoon"),
            quizConflicts = listOf(31720L, 31718L, 31719L)),

        WordEntity(id = 31717, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "footplate", transliteration = "[ˈfʊtpleɪt]", translation = "площадка машиниста (паровоза)",
            definition = "The small open platform at the rear of a steam engine where driver and fireman stand.",
            definitionNative = "Место у топки локомотива, где бригада управляет ходом и подбрасывает уголь.",
            example = "The fireman stood on the footplate, shovelling coal into the steam engine's fire.",
            exampleNative = "Кочегар стоял на footplate и бросал уголь лопатой в топку паровоза.",
            pos = "noun", semanticGroup = "transport_archaic_rail",
            fillInBlankExclusions = listOf(31716L, 31718L, 31719L, 31720L),
            fillInBlankDistractors = listOf("signal box", "chimney", "buffer", "gearbox", "windscreen", "gangplank", "drawbridge", "runway", "escalator", "mast", "bowsprit", "springboard", "pier", "jetty", "treadmill", "lighthouse", "balcony", "doorstep", "windowsill")),

        WordEntity(id = 31718, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "funicular", transliteration = "[fjuːˈnɪkjələr]", translation = "фуникулёр (канатная ж/д)",
            definition = "A steep mountain railway where two cars on a cable balance each other on the slope.",
            definitionNative = "Крутая горная дорога: два вагончика на тросе уравновешивают друг друга на склоне.",
            example = "We took the funicular up the mountainside because the path was too steep to walk.",
            exampleNative = "Мы поднялись по склону горы на funicular, потому что тропа была слишком крутой для ходьбы.",
            pos = "noun", semanticGroup = "transport_archaic_rail",
            fillInBlankExclusions = listOf(31716L, 31717L, 31719L, 31720L),
            fillInBlankDistractors = listOf("ferry", "steamship", "motorboat", "hovercraft", "speedboat", "barge", "tugboat", "canoe", "submarine", "yacht", "sailboat", "kayak", "schooner", "clipper", "raft", "lifeboat", "galleon", "dinghy"),
            quizConflicts = listOf(31716L)),

        WordEntity(id = 31719, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "handcar", transliteration = "[ˈhændkɑːr]", translation = "ручная дрезина",
            definition = "A small flat rail vehicle that workers move by pumping a long lever up and down.",
            definitionNative = "Маленькая плоская тележка на рельсах: едет, пока двое качают рычаг вверх-вниз.",
            example = "Two workers pumped the lever, and the handcar rolled slowly along the rails.",
            exampleNative = "Двое рабочих качали рычаг, и handcar медленно катилась по рельсам.",
            pos = "noun", semanticGroup = "transport_archaic_rail",
            fillInBlankExclusions = listOf(31716L, 31717L, 31718L, 31720L),
            fillInBlankDistractors = listOf("lorry", "tractor", "stagecoach", "motorcycle", "bicycle", "scooter", "rickshaw", "rowing boat", "submarine", "kayak", "helicopter", "ferry", "hansom", "lifeboat", "schooner", "brougham", "sledge", "ambulance", "hovercraft"),
            quizConflicts = listOf(31716L)),

        WordEntity(id = 31720, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "trestle", transliteration = "[ˈtresəl]", translation = "эстакада (деревянный ж/д мост)",
            definition = "A skeleton bridge of wooden frames that carries a railway over a gully or stream.",
            definitionNative = "Решётчатая конструкция из балок, по которой поезд проезжает над оврагом или ручьём.",
            example = "The train crept across the deep valley on a tall wooden trestle.",
            exampleNative = "Поезд медленно полз через глубокую долину по высокому деревянному trestle.",
            pos = "noun", semanticGroup = "transport_archaic_rail",
            fillInBlankExclusions = listOf(31716L, 31717L, 31718L, 31719L),
            fillInBlankDistractors = listOf("signal box", "water tower", "crane", "tower", "ladder", "staircase", "mast", "fence", "lighthouse", "windmill", "gate", "barn", "wardrobe", "flagpole", "cabin", "capstan", "treehouse"),
            quizConflicts = listOf(31716L)),

        // ── Архаичные части парусника ──────────────────────────────────────
        WordEntity(id = 31721, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mizzenmast", transliteration = "[ˈmɪzənmɑːst]", translation = "бизань-мачта",
            definition = "The third and shortest of the tall poles holding sails, nearest the stern of a ship.",
            definitionNative = "Третий и самый низкий столб для парусов, ближе всего к корме.",
            example = "The sailor climbed the mizzenmast at the stern to unfurl the rear sails.",
            exampleNative = "Матрос залез на mizzenmast у кормы, чтобы распустить задние паруса.",
            pos = "noun", semanticGroup = "transport_ship_parts_archaic",
            fillInBlankExclusions = listOf(31722L, 31723L, 31724L, 31725L),
            fillInBlankDistractors = listOf("capstan", "binnacle", "bowsprit", "rudder", "keel", "helm", "anchor", "propeller", "deck", "cannon", "galley", "porthole", "lifeboat", "compass", "gangplank", "lifebelt", "hammock"),
            quizConflicts = listOf(31722L)),

        WordEntity(id = 31722, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bowsprit", transliteration = "[ˈbaʊsprɪt]", translation = "бушприт",
            definition = "A long pole sticking out from the front of a sailing ship to hold extra sails.",
            definitionNative = "Длинный шест, торчащий вперёд из носа парусника — на нём держат носовые паруса.",
            example = "The bowsprit pointed out over the waves in front of the ship like a spear.",
            exampleNative = "Впереди корабля bowsprit торчал над волнами, как копьё.",
            pos = "noun", semanticGroup = "transport_ship_parts_archaic",
            fillInBlankExclusions = listOf(31721L, 31723L, 31724L, 31725L),
            fillInBlankDistractors = listOf("rudder", "stern", "capstan", "binnacle", "keel", "mizzenmast", "propeller", "helm", "cabin", "hold", "porthole", "hammock", "galley", "engine room", "ballast", "lifebelt", "hatch", "compass"),
            quizConflicts = listOf(31721L, 31723L)),

        WordEntity(id = 31723, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "forecastle", transliteration = "[ˈfoʊksəl]", translation = "полубак (нос корабля)",
            definition = "The raised deck at the front of a sailing ship where ordinary sailors slept and ate.",
            definitionNative = "Приподнятая передняя часть судна, где раньше спали и ели простые матросы.",
            example = "The sailors slept in cramped bunks in the forecastle, at the very front of the ship.",
            exampleNative = "Матросы спали на тесных койках в forecastle, в самой передней части корабля.",
            pos = "noun", semanticGroup = "transport_ship_parts_archaic",
            fillInBlankExclusions = listOf(31721L, 31722L, 31724L, 31725L),
            fillInBlankDistractors = listOf("engine room", "crow's nest", "binnacle", "capstan", "bowsprit", "mizzenmast", "helm", "funnel", "lighthouse", "harbour", "rudder", "boathouse", "dockyard", "propeller", "signal box", "keel", "porthole"),
            quizConflicts = listOf(31722L)),

        WordEntity(id = 31724, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "binnacle", transliteration = "[ˈbɪnəkəl]", translation = "нактоуз (компасный шкаф)",
            definition = "A wooden case near the helm of a ship that holds the magnetic compass.",
            definitionNative = "Тумба у штурвала, где спрятан прибор, который показывает рулевому север.",
            example = "The helmsman checked the compass in the binnacle and turned the wheel slightly.",
            exampleNative = "Рулевой сверился с компасом в binnacle и слегка повернул штурвал.",
            pos = "noun", semanticGroup = "transport_ship_parts_archaic",
            fillInBlankExclusions = listOf(31721L, 31722L, 31723L, 31725L),
            fillInBlankDistractors = listOf("capstan", "bowsprit", "mizzenmast", "rudder", "propeller", "anchor", "funnel", "keel", "hammock", "sail", "cannon", "lifebelt", "lighthouse", "oar", "porthole", "flag", "gangplank", "net")),

        WordEntity(id = 31725, setId = 317, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "capstan", transliteration = "[ˈkæpstən]", translation = "шпиль (барабан для подъёма якоря)",
            definition = "A vertical drum on deck that sailors push around to haul up the heavy anchor.",
            definitionNative = "Толстый вертикальный вал на палубе: матросы ходят по кругу и выбирают цепь из воды.",
            example = "Eight sailors pushed the capstan round and round to raise the heavy anchor.",
            exampleNative = "Восемь матросов вращали capstan по кругу, чтобы поднять тяжёлый якорь.",
            pos = "noun", semanticGroup = "transport_ship_parts_archaic",
            fillInBlankExclusions = listOf(31721L, 31722L, 31723L, 31724L),
            fillInBlankDistractors = listOf("rudder", "compass", "bowsprit", "mizzenmast", "binnacle", "mast", "keel", "gangplank", "hammock", "porthole", "lifeboat", "cannon", "sail", "funnel", "deck", "hatch", "oar", "lifebelt", "hull")),
    )
}
