package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Путешествия (level 4, профессиональный).
 *
 * Set 336: «Путешествия» — профессиональная лексика туриндустрии:
 * персонал высокого сервиса, типы маршрутов, описания мест,
 * процессы изменения курса и нюансы гостиничного сервиса (C1).
 *
 * Распределение редкости: 16 EPIC + 9 RARE — два смежных уровня
 * шкалы, преобладает EPIC.
 *
 * Дополняет уже существующие сеты темы «Путешествия»:
 *   - Set 20  (WordDataEnglish.kt)        — L1 COMMON (hotel, passport, tour…).
 *   - Set 40  (WordDataEnglish.kt)        — L2 UNCOMMON (itinerary, layover, baggage…).
 *   - Set 261 (WordDataEnglishBatch6.kt)  — L2 COMMON/UNCOMMON (camping, hiking…).
 *   - Set 335 (L3) и Set 337 (L5) — параллельные уровни той же темы.
 *
 * Слова setId=336 не пересекаются ни с одним из перечисленных setId
 * (проверено grep по всем файлам data/).
 *
 * SemanticGroups (5 × 5):
 *   travel_industry_staff      — concierge, chauffeur, valet, bellhop, hospitality
 *   travel_journey_types       — safari, caravan, passage, peregrination, escapade
 *   travel_scenic_descriptors  — secluded, panoramic, quaint, idyllic, bucolic
 *   travel_route_changes       — reroute, divert, veer, decamp, abscond
 *   travel_luxury_amenities    — gratuity, suite, en-suite, boutique, pampering
 *
 * Word IDs: 33601..33625 (setId × 100 + position).
 */
object WordDataEnglishTravelL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 336, name = "Путешествия",
            description = "Профессиональная лексика туризма: типы туров, гостиничный сервис, специальные маршруты",
            languagePair = "en-ru",
            orderIndex = 146,
            topic = "Путешествия", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ── travel_industry_staff (5) ─────────────────────────────────────

        WordEntity(id = 33601, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "concierge", transliteration = "[ˌkɑnsiˈɛrʒ]", translation = "консьерж (в гостинице)",
            definition = "A hotel worker who books tours, taxis and tables for the guests.",
            definitionNative = "Сотрудник отеля, который бронирует туры, такси и столики для постояльцев.",
            example = "If you need theatre tickets or a taxi, just ask the concierge in the hotel lobby.",
            exampleNative = "Если вам нужны билеты в театр или такси, просто обратитесь к concierge в вестибюле отеля.",
            pos = "noun", semanticGroup = "travel_industry_staff",
            fillInBlankExclusions = listOf(33602L, 33603L, 33604L, 33605L),
            fillInBlankDistractors = listOf("chambermaid", "lifeguard", "dishwasher", "pastry chef", "laundress", "masseur", "gardener", "plumber", "electrician", "carpenter", "decorator", "swimming instructor", "hairdresser", "window cleaner", "beekeeper", "locksmith", "butcher"),
            quizConflicts = listOf(33603L, 33604L)),

        WordEntity(id = 33602, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "chauffeur", transliteration = "[ʃoʊˈfɜr]", translation = "личный шофёр",
            definition = "A person hired to drive a wealthy traveller's private car.",
            definitionNative = "Нанятый водитель, который возит богатого человека на его машине.",
            example = "The millionaire never drives himself; his chauffeur takes him everywhere in a limousine.",
            exampleNative = "Миллионер никогда не водит сам: его chauffeur возит его повсюду на лимузине.",
            pos = "noun", semanticGroup = "travel_industry_staff",
            fillInBlankExclusions = listOf(33601L, 33603L, 33604L, 33605L),
            fillInBlankDistractors = listOf("porter", "conductor", "pilot", "navigator", "sailor", "housekeeper", "gardener", "cook", "tailor", "barber", "accountant", "lawyer", "dentist", "chef", "architect", "librarian", "optician"),
            quizConflicts = listOf(33603L, 33604L)),

        WordEntity(id = 33603, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "valet", transliteration = "[væˈleɪ]", translation = "гостиничный парковщик",
            definition = "A staff member who parks the guests' cars at a hotel entrance.",
            definitionNative = "Сотрудник отеля, который отгоняет машины постояльцев на стоянку.",
            example = "The hotel valet took our keys and parked the car in the garage.",
            exampleNative = "Гостиничный valet взял наши ключи и поставил машину в гараж.",
            pos = "noun", semanticGroup = "travel_industry_staff",
            fillInBlankExclusions = listOf(33601L, 33602L, 33604L, 33605L),
            fillInBlankDistractors = listOf("chambermaid", "lifeguard", "bartender", "masseur", "waiter", "housekeeper", "chef", "gardener", "pianist", "barber", "plumber", "dishwasher", "florist", "hairdresser", "decorator", "laundress"),
            quizConflicts = listOf(33601L, 33602L, 33604L)),

        WordEntity(id = 33604, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "bellhop", transliteration = "[ˈbɛlˌhɑp]", translation = "коридорный (носильщик в отеле)",
            definition = "A young porter in a uniform who carries luggage to hotel rooms.",
            definitionNative = "Молодой работник в униформе, который доставляет багаж гостей до номера.",
            example = "The bellhop carried our suitcases up to the room and waited for a tip.",
            exampleNative = "Наши чемоданы bellhop отнёс в номер и стал ждать чаевых.",
            pos = "noun", semanticGroup = "travel_industry_staff",
            fillInBlankExclusions = listOf(33601L, 33602L, 33603L, 33605L),
            fillInBlankDistractors = listOf("lifeguard", "bartender", "chef", "masseur", "pianist", "cook", "gardener", "barber", "plumber", "baker", "cashier", "dentist", "florist", "electrician", "hairdresser", "tailor", "optician"),
            quizConflicts = listOf(33601L, 33602L, 33603L)),

        WordEntity(id = 33605, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "hospitality", transliteration = "[ˌhɑspɪˈtælɪti]", translation = "индустрия гостеприимства, гостиничное дело",
            definition = "The whole industry of hotels, resorts and welcoming paying guests.",
            definitionNative = "Целая отрасль — отели, курорты и забота о тех, кто там отдыхает.",
            example = "She works in hospitality, managing hotels and seaside resorts.",
            exampleNative = "Она работает в сфере hospitality: управляет отелями и приморскими курортами.",
            pos = "noun", semanticGroup = "travel_industry_staff",
            fillInBlankExclusions = listOf(33601L, 33602L, 33603L, 33604L),
            fillInBlankDistractors = listOf("aviation", "shipbuilding", "insurance", "banking", "broadcasting", "advertising", "fashion", "journalism", "agriculture", "publishing", "engineering", "architecture", "forestry", "mining", "nursing", "farming", "medicine"),
            quizConflicts = listOf(33625L)),

        // ── travel_journey_types (5) ──────────────────────────────────────

        WordEntity(id = 33606, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "safari", transliteration = "[səˈfɑri]", translation = "сафари (поездка к диким животным)",
            definition = "An organised trip to watch wild animals, usually in the African plains.",
            definitionNative = "Путешествие с гидом, чтобы увидеть львов, слонов и жирафов на воле.",
            example = "The safari guide stopped the jeep so we could photograph the lions.",
            exampleNative = "Гид на safari остановил джип, чтобы мы могли сфотографировать львов.",
            pos = "noun", semanticGroup = "travel_journey_types",
            fillInBlankExclusions = listOf(33607L, 33608L, 33609L, 33610L),
            fillInBlankDistractors = listOf("museum", "castle", "palace", "cruise", "cathedral", "vineyard", "cave", "sailing", "gallery", "brewery", "abbey", "lighthouse", "theatre", "shipyard", "monastery", "diving", "library"),
            quizConflicts = listOf(33609L, 33610L, 33607L)),

        WordEntity(id = 33607, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "caravan", transliteration = "[ˈkærəvæn]", translation = "караван (путников в пустыне)",
            definition = "A long line of travellers, camels or carts crossing wild ground together.",
            definitionNative = "Длинная вереница верблюдов и повозок с купцами среди песков.",
            example = "The merchants loaded their camels and joined a caravan heading across the desert.",
            exampleNative = "Купцы навьючили верблюдов и присоединились к caravan, идущему через пустыню.",
            pos = "noun", semanticGroup = "travel_journey_types",
            fillInBlankExclusions = listOf(33606L, 33608L, 33609L, 33610L),
            fillInBlankDistractors = listOf("cruise", "regatta", "flotilla", "ferry", "submarine", "yacht", "steamboat", "gondola", "tram", "choir", "ballet", "picnic", "seminar", "lifeboat", "sleigh", "jury", "book club"),
            quizConflicts = listOf(33608L, 33609L, 33606L)),

        WordEntity(id = 33608, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "passage", transliteration = "[ˈpæsɪʤ]", translation = "морской переход (длительный рейс)",
            definition = "A long journey by sea from one port to another distant one.",
            definitionNative = "Долгое плавание из одного порта в другой, очень далёкий.",
            example = "The ship's passage from Liverpool to New York took nine stormy days.",
            exampleNative = "Девять штормовых дней занял passage корабля из Ливерпуля в Нью-Йорк.",
            pos = "noun", semanticGroup = "travel_journey_types",
            fillInBlankExclusions = listOf(33606L, 33607L, 33609L, 33610L),
            fillInBlankDistractors = listOf("flight", "drive", "hike", "ride", "stopover", "landing", "launch", "commute", "stroll", "ascent", "descent", "safari", "climb", "marathon", "picnic", "march", "takeoff"),
            quizConflicts = listOf(33609L, 33607L)),

        WordEntity(id = 33609, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "peregrination", transliteration = "[ˌpɛrəɡrəˈneɪʃən]", translation = "долгое странствие (книжное)",
            definition = "A long, wandering journey through many places — a literary, formal word.",
            definitionNative = "Путешествие, которое тянется месяцами и ведёт через множество разных мест.",
            example = "After a year-long peregrination through twelve countries, the poet finally came home.",
            exampleNative = "После годичного peregrination по двенадцати странам поэт наконец вернулся домой.",
            pos = "noun", semanticGroup = "travel_journey_types",
            fillInBlankExclusions = listOf(33606L, 33607L, 33608L, 33610L),
            fillInBlankDistractors = listOf("commute", "stopover", "layover", "descent", "boarding", "landing", "picnic", "nap", "siesta", "lease", "rehearsal", "diet", "lawsuit", "renovation", "hibernation", "subscription"),
            quizConflicts = listOf(33608L, 33610L, 33606L, 33607L)),

        WordEntity(id = 33610, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "escapade", transliteration = "[ˈɛskəˌpeɪd]", translation = "авантюра, рискованная выходка",
            definition = "A wild, risky little adventure done for excitement, often half-secret.",
            definitionNative = "Маленькое безумное приключение ради азарта, о котором лучше помалкивать.",
            example = "Swimming in the palace fountain at midnight was the wildest escapade of their holiday.",
            exampleNative = "Купание в дворцовом фонтане в полночь стало самой безумной escapade их отпуска.",
            pos = "noun", semanticGroup = "travel_journey_types",
            fillInBlankExclusions = listOf(33606L, 33607L, 33608L, 33609L),
            fillInBlankDistractors = listOf("itinerary", "souvenir", "landmark", "stopover", "resort", "destination", "booking", "brochure", "postcard", "timetable", "suitcase", "receipt", "villa", "beach", "hotel", "cathedral"),
            quizConflicts = listOf(33609L, 33606L)),

        // ── travel_scenic_descriptors (5) ─────────────────────────────────

        WordEntity(id = 33611, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "secluded", transliteration = "[sɪˈkludɪd]", translation = "уединённый, укромный",
            definition = "Quiet and hidden away — far from crowds, traffic and bright lights.",
            definitionNative = "Тихий и спрятанный — вдали от толп, шумных дорог и яркого света.",
            example = "We found a secluded beach where we didn't see another person all day.",
            exampleNative = "Мы нашли secluded пляж, где за весь день не увидели ни одного человека.",
            pos = "adjective", semanticGroup = "travel_scenic_descriptors",
            fillInBlankExclusions = listOf(33612L, 33613L, 33614L, 33615L),
            fillInBlankDistractors = listOf("crowded", "bustling", "packed", "touristy", "busy", "noisy", "lively", "congested", "hectic", "landlocked", "portable", "punctual", "talkative", "handwritten", "furnished", "motorised"),
            quizConflicts = listOf(33614L, 33615L)),

        WordEntity(id = 33612, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "panoramic", transliteration = "[ˌpænəˈræmɪk]", translation = "панорамный",
            definition = "Stretching wide on every side — a long, open view far into the distance.",
            definitionNative = "Открывающийся сразу во все стороны, далеко до самого горизонта.",
            example = "From the top of the tower there is a panoramic view of the whole city.",
            exampleNative = "С вершины башни открывается panoramic вид на весь город.",
            pos = "adjective", semanticGroup = "travel_scenic_descriptors",
            fillInBlankExclusions = listOf(33611L, 33613L, 33614L, 33615L),
            quizConflicts = listOf(33614L),
            fillInBlankDistractors = listOf("narrow", "restricted", "blocked", "secluded", "cramped", "windowless", "microscopic", "soundproof", "punctual", "bumpy", "weekly", "portable", "seasick", "handmade", "foldable", "duty-free", "roadworthy")),

        WordEntity(id = 33613, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "quaint", transliteration = "[kweɪnt]", translation = "очаровательно старомодный",
            definition = "Pleasing in an old-fashioned, slightly unusual way — like a fairy-tale street.",
            definitionNative = "Милый и чуть необычный, будто из прошлого, — как сказочная улочка.",
            example = "The village looks quaint, with its cobbled lanes and tiny old tea shops.",
            exampleNative = "Деревня выглядит quaint: мощёные улочки и крошечные старые чайные.",
            pos = "adjective", semanticGroup = "travel_scenic_descriptors",
            fillInBlankExclusions = listOf(33611L, 33612L, 33614L, 33615L),
            fillInBlankDistractors = listOf("modern", "futuristic", "industrial", "urban", "high-tech", "ultramodern", "soulless", "sterile", "grim", "barren", "menacing", "bleak", "polluted", "punctual", "aerodynamic", "digital", "tropical", "panoramic"),
            quizConflicts = listOf(33624L, 33614L, 33615L)),

        WordEntity(id = 33614, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "idyllic", transliteration = "[aɪˈdɪlɪk]", translation = "идиллический, безмятежно прекрасный",
            definition = "Peaceful and perfectly lovely — like a calm scene in an old painting.",
            definitionNative = "Спокойный и совершенно прелестный — словно тихая сцена со старой картины.",
            example = "With its calm lake, wild flowers and birdsong, the place was simply idyllic.",
            exampleNative = "Со спокойным озером, полевыми цветами и пением птиц это место было просто idyllic.",
            pos = "adjective", semanticGroup = "travel_scenic_descriptors",
            fillInBlankExclusions = listOf(33611L, 33612L, 33613L, 33615L),
            fillInBlankDistractors = listOf("overcrowded", "hectic", "polluted", "desolate", "industrial", "congested", "gloomy", "bleak", "stressful", "chaotic", "frantic", "nightmarish", "dreadful", "sinister", "grim", "hideous"),
            quizConflicts = listOf(33611L, 33612L, 33613L, 33615L)),

        WordEntity(id = 33615, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "bucolic", transliteration = "[bjuˈkɑlɪk]", translation = "пасторальный, сельский (буколический)",
            definition = "Belonging to peaceful country life — fields, sheep, slow rivers, old farms.",
            definitionNative = "Связанный с тихой деревенской жизнью — поля, овцы, медленные реки, старые фермы.",
            example = "Cows graze in green meadows beside the old mill — a truly bucolic scene.",
            exampleNative = "Коровы пасутся на зелёных лугах возле старой мельницы — поистине bucolic сцена.",
            pos = "adjective", semanticGroup = "travel_scenic_descriptors",
            fillInBlankExclusions = listOf(33611L, 33612L, 33613L, 33614L),
            fillInBlankDistractors = listOf("urban", "industrial", "suburban", "metropolitan", "tropical", "nautical", "polar", "volcanic", "futuristic", "chaotic", "apocalyptic", "wintry", "gruesome", "violent", "festive", "hectic", "mechanical"),
            quizConflicts = listOf(33611L, 33613L, 33614L)),

        // ── travel_route_changes (5) ──────────────────────────────────────

        WordEntity(id = 33616, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "reroute", transliteration = "[riˈrut]", translation = "перенаправлять (рейс или маршрут)",
            definition = "To change a planned path so that travellers go a different way.",
            definitionNative = "Изменить запланированный путь, чтобы путешественники поехали другой дорогой.",
            example = "Because of the flood, the company had to reroute all its buses through the next town.",
            exampleNative = "Из-за наводнения компании пришлось reroute все свои автобусы через соседний город.",
            pos = "verb", semanticGroup = "travel_route_changes",
            fillInBlankExclusions = listOf(33617L, 33618L, 33619L, 33620L),
            fillInBlankDistractors = listOf("refuel", "park", "board", "unload", "overtake", "launch", "repaint", "insure", "rent", "abandon", "repair", "dismantle", "polish", "purchase", "decorate"),
            quizConflicts = listOf(33617L, 33618L)),

        WordEntity(id = 33617, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "divert", transliteration = "[daɪˈvərt]", translation = "отклонять с курса (рейс/судно)",
            definition = "To make a flight or ship leave its planned line and go elsewhere.",
            definitionNative = "Увести самолёт или корабль с намеченного пути в другое место.",
            example = "To avoid the storm, the captain had to divert the ship from its course.",
            exampleNative = "Чтобы избежать шторма, капитану пришлось divert корабль с курса.",
            pos = "verb", semanticGroup = "travel_route_changes",
            fillInBlankExclusions = listOf(33616L, 33618L, 33619L, 33620L),
            fillInBlankDistractors = listOf("refuel", "park", "board", "unload", "cancel", "postpone", "launch", "book", "paint", "repair", "inspect", "abandon", "dismantle", "polish", "catch", "miss", "upgrade"),
            quizConflicts = listOf(33616L, 33618L)),

        WordEntity(id = 33618, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "veer", transliteration = "[vɪr]", translation = "резко свернуть в сторону",
            definition = "To turn sharply away from a straight line, often without warning.",
            definitionNative = "Внезапно уйти с прямой линии — например, чтобы объехать яму.",
            example = "A deer jumped out, and the driver had to veer sharply to the left.",
            exampleNative = "Выскочил олень, и водителю пришлось резко veer влево.",
            pos = "verb", semanticGroup = "travel_route_changes",
            fillInBlankExclusions = listOf(33616L, 33617L, 33619L, 33620L),
            quizConflicts = listOf(33616L, 33617L),
            fillInBlankDistractors = listOf("park", "refuel", "commute", "hitchhike", "depart", "arrive", "disembark", "stall", "unpack", "whistle", "kneel", "camp", "linger", "rest", "pause", "honk")),

        WordEntity(id = 33619, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "decamp", transliteration = "[diˈkæmp]", translation = "сниматься с места, спешно уезжать",
            definition = "To leave a place quickly — usually picking up gear and slipping away.",
            definitionNative = "Быстро собрать вещи и уйти — часто тихо и без предупреждения.",
            example = "The river was rising, so the hikers had to pack up and decamp at once.",
            exampleNative = "Река поднималась, поэтому туристам пришлось собрать вещи и немедленно decamp.",
            pos = "verb", semanticGroup = "travel_route_changes",
            fillInBlankExclusions = listOf(33616L, 33617L, 33618L, 33620L),
            fillInBlankDistractors = listOf("linger", "settle", "arrive", "dawdle", "loiter", "sunbathe", "picnic", "relax", "snooze", "celebrate", "unwind", "hibernate", "meditate", "fish", "dine", "rehearse", "stargaze", "lounge"),
            quizConflicts = listOf(33620L)),

        WordEntity(id = 33620, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "abscond", transliteration = "[æbˈskɑnd]", translation = "тайно скрыться, сбежать (обычно с деньгами)",
            definition = "To run away in secret, often after taking money or breaking a rule.",
            definitionNative = "Незаметно исчезнуть, чтобы не отвечать за кражу или нарушение.",
            example = "The cashier planned to abscond with the money before anyone noticed it was gone.",
            exampleNative = "Кассир собирался abscond с деньгами, прежде чем кто-нибудь заметит пропажу.",
            pos = "verb", semanticGroup = "travel_route_changes",
            fillInBlankExclusions = listOf(33616L, 33617L, 33618L, 33619L),
            quizConflicts = listOf(33619L),
            fillInBlankDistractors = listOf("commute", "linger", "queue", "loiter", "unpack", "dawdle", "argue", "chat", "compete", "cooperate", "quarrel", "wrestle", "sympathise", "collaborate", "mingle", "dine", "flirt")),

        // ── travel_luxury_amenities (5) ───────────────────────────────────

        WordEntity(id = 33621, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "gratuity", transliteration = "[ɡrəˈtuəti]", translation = "чаевые (формальное)",
            definition = "A formal extra payment for good service, often added to a hotel bill.",
            definitionNative = "Деньги сверх счёта, которые оставляют официанту или горничной за хорошую работу.",
            example = "The waiter was so kind that we left him a generous gratuity.",
            exampleNative = "Официант был так любезен, что мы оставили ему щедрые gratuity.",
            pos = "noun", semanticGroup = "travel_luxury_amenities",
            fillInBlankExclusions = listOf(33622L, 33623L, 33624L, 33625L),
            fillInBlankDistractors = listOf("invoice", "receipt", "surcharge", "fine", "reservation", "toll", "tax", "menu", "complaint", "itinerary", "visa", "penalty", "mortgage", "debt", "apron", "buffet", "suite")),

        WordEntity(id = 33622, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "suite", transliteration = "[swit]", translation = "номер-люкс из нескольких комнат",
            definition = "A set of joined hotel rooms — usually a sitting room plus bedrooms.",
            definitionNative = "Просторное жильё в отеле: отдельно гостиная, отдельно спальни.",
            example = "The family booked a suite at the hotel with two bedrooms and a sitting room.",
            exampleNative = "Семья забронировала в отеле suite с двумя спальнями и гостиной.",
            pos = "noun", semanticGroup = "travel_luxury_amenities",
            fillInBlankExclusions = listOf(33621L, 33623L, 33624L, 33625L),
            fillInBlankDistractors = listOf("sauna", "minibar", "sunbed", "balcony", "massage", "buffet", "lift", "table", "taxi", "locker", "parking space", "hammock", "conference", "tour", "flight", "babysitter", "dinner"),
            quizConflicts = listOf(33624L, 33623L)),

        WordEntity(id = 33623, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "en-suite", transliteration = "[ɑn ˈswit]", translation = "с собственной ванной (о номере)",
            definition = "Said of a hotel room that has its own bathroom inside, not shared.",
            definitionNative = "Такой (о комнате), где душ и туалет прямо внутри, а не в коридоре.",
            example = "All our rooms are en-suite, so nobody has to share a bathroom.",
            exampleNative = "Все наши номера en-suite, так что никому не приходится делить ванную.",
            pos = "adjective", semanticGroup = "travel_luxury_amenities",
            fillInBlankExclusions = listOf(33621L, 33622L, 33624L, 33625L),
            fillInBlankDistractors = listOf("soundproof", "non-smoking", "carpeted", "air-conditioned", "heated", "furnished", "spacious", "panoramic", "sunny", "rectangular", "draughty", "repainted", "quiet", "cosy", "affordable", "windowless", "wallpapered", "damp"),
            quizConflicts = listOf(33624L, 33622L)),

        WordEntity(id = 33624, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "boutique", transliteration = "[buˈtik]", translation = "маленький и стильный (об отеле)",
            definition = "Small, stylish and personal, with an unusual design — said of a hotel.",
            definitionNative = "Камерный, с душевным обслуживанием и необычным дизайном — о гостинице.",
            example = "Instead of a big chain, we chose a boutique hotel with just eight rooms.",
            exampleNative = "Вместо большой сети мы выбрали boutique отель всего на восемь номеров.",
            pos = "adjective", semanticGroup = "travel_luxury_amenities",
            fillInBlankExclusions = listOf(33621L, 33622L, 33623L, 33625L),
            quizConflicts = listOf(33613L, 33622L, 33623L),
            fillInBlankDistractors = listOf("giant", "huge", "sprawling", "high-rise", "corporate", "conference", "faceless", "massive", "vast", "gigantic", "colossal", "towering", "mammoth", "mass-market", "cavernous", "standardised", "skyscraper")),

        WordEntity(id = 33625, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "pampering", transliteration = "[ˈpæmpərɪŋ]", translation = "ублажение, приятный уход (в спа, отеле)",
            definition = "Treating a guest with extra care and tiny luxuries — massages, sweets, robes.",
            definitionNative = "Особое внимание к гостю: массаж, мягкий халат, сладости к чаю.",
            example = "Massages, facials and hot baths: the spa weekend was pure pampering.",
            exampleNative = "Массаж, процедуры для лица и горячие ванны: спа-выходные были сплошным pampering.",
            pos = "noun", semanticGroup = "travel_luxury_amenities",
            fillInBlankExclusions = listOf(33621L, 33622L, 33623L, 33624L),
            quizConflicts = listOf(33605L),
            fillInBlankDistractors = listOf("exercise", "sightseeing", "discipline", "housework", "homesickness", "stress", "punishment", "chaos", "drudgery", "misery", "danger", "hardship", "agony", "competition", "starvation", "bureaucracy")),
    )
}
