package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 467.
 * Транспорт: морской и водный транспорт (L3 / UNCOMMON + RARE).
 *
 * Расширение темы «Транспорт». Дополняет существующие сеты:
 *   - 19         (L1) — базовые виды транспорта (WordDataEnglish).
 *   - 228, 229   (L2-L4) — авиация, ж/д, морская терминология (WordDataEnglishTransport2).
 *   - 252        (L5) — устаревшие экипажи, парусники, ж/д (WordDataEnglishTransportL5).
 *
 * Подтема — морской и водный транспорт: суда, части корабля, порт и
 * инфраструктура, навигация и плавание. НЕ авиация, НЕ авто, НЕ ж/д.
 *
 * Четыре семантические группы:
 *   transport_maritime_vessels   — freighter, tanker, yacht, sailboat,
 *                                  tugboat, kayak, catamaran
 *   transport_maritime_parts     — hull, stern, mast, sail, propeller, porthole
 *   transport_maritime_port      — dock, wharf, lighthouse, marina, shipyard, buoy
 *   transport_maritime_navigation — navigation, knot, mooring, fleet,
 *                                   nautical, maritime
 *
 * Исключены из набора кандидатов (уже есть в других сетах):
 *   - schooner (252), barge, ferry, bow, rudder, keel, bridge, gangway,
 *     helm, harbor, pier, quay, anchor, voyage, tide, current, wake, berth,
 *     draft, buoyancy, deck, aboard, cargo, crew, captain, sailor,
 *     starboard, stem.
 *
 * Word IDs: 46701..46725 (setId × 100 + position).
 */
object WordDataEnglishTransportMaritime {

    val sets = listOf(
        WordSetEntity(
            id = 467,
            name = "Транспорт",
            description = "Морской транспорт: суда, части корабля, порт, навигация",
            languagePair = "en-ru",
            orderIndex = 467,
            topic = "Транспорт",
            level = 3,
        ),
    )

    val words = listOf(

        // ── transport_maritime_vessels (типы судов и плавсредств) ─────────────
        WordEntity(
            id = 46701, original = "freighter", transliteration = "[ˈfreɪtər]", translation = "грузовое судно",
            definition = "A large ship built to carry boxes, containers and bulk goods across seas, not passengers.",
            definitionNative = "Большой корабль, который возит через моря контейнеры, зерно и уголь, а не пассажиров.",
            example = "The freighter carried two hundred containers of furniture across the ocean.",
            exampleNative = "Двести контейнеров с мебелью freighter перевезло через океан.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_vessels", fillInBlankExclusions = listOf(46702L, 46703L, 46704L, 46705L, 46706L, 46707L),
            fillInBlankDistractors = listOf("tanker", "yacht", "sailboat", "tugboat", "kayak", "catamaran", "canoe", "submarine", "lifeboat", "rowing boat", "speedboat", "gondola", "helicopter", "lighthouse", "motorcycle", "tram", "jet ski", "hovercraft"),
            quizConflicts = listOf(46705L, 46723L, 46702L)),
        WordEntity(
            id = 46702, original = "tanker", transliteration = "[ˈtæŋkər]", translation = "танкер",
            definition = "A ship with huge sealed compartments that carry oil, gas or chemicals across oceans.",
            definitionNative = "Судно с большими герметичными отсеками, перевозящее нефть, газ или химикаты через океан.",
            example = "The tanker delivered thousands of tonnes of crude oil to the port.",
            exampleNative = "В порт tanker доставил тысячи тонн сырой нефти.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_vessels", fillInBlankExclusions = listOf(46701L, 46703L, 46704L, 46705L, 46706L, 46707L),
            fillInBlankDistractors = listOf("yacht", "sailboat", "tugboat", "kayak", "catamaran", "canoe", "submarine", "lifeboat", "cruise ship", "speedboat", "trawler", "gondola", "rowing boat", "hovercraft", "helicopter", "motorcycle", "jet ski", "tram"),
            quizConflicts = listOf(46701L)),
        WordEntity(
            id = 46703, original = "yacht", transliteration = "[jɑːt]", translation = "яхта",
            definition = "A slim, smartly built boat used for racing or for leisure trips along the coast.",
            definitionNative = "Изящное комфортабельное судно для гонок или прогулок вдоль побережья.",
            example = "The millionaire sunbathed on the deck of his luxury private yacht.",
            exampleNative = "На палубе своей роскошной частной yacht загорал миллионер.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_vessels", fillInBlankExclusions = listOf(46701L, 46702L, 46704L, 46705L, 46706L, 46707L),
            fillInBlankDistractors = listOf("freighter", "tanker", "tugboat", "kayak", "trawler", "submarine", "lifeboat", "canoe", "ferry", "raft", "icebreaker", "rowing boat", "warship", "buoy", "lighthouse", "hovercraft", "gondola", "wharf"),
            quizConflicts = listOf(46704L, 46706L, 46707L)),
        WordEntity(
            id = 46704, original = "sailboat", transliteration = "[ˈseɪlboʊt]", translation = "парусная лодка",
            definition = "A small craft driven across the water by wind caught in cloth stretched on a tall pole.",
            definitionNative = "Небольшое судно, идущее по воде за счёт ветра, пойманного полотном на высокой мачте.",
            example = "Our sailboat has no engine or oars, so we need a good wind.",
            exampleNative = "У нашей sailboat нет ни мотора, ни вёсел, поэтому нам нужен хороший ветер.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_vessels", fillInBlankExclusions = listOf(46701L, 46702L, 46703L, 46705L, 46706L, 46707L),
            fillInBlankDistractors = listOf("kayak", "tugboat", "freighter", "tanker", "canoe", "motorboat", "speedboat", "ferry", "submarine", "steamboat", "rowing boat", "gondola", "trawler", "cruise ship", "jet ski", "hovercraft", "lifeboat"),
            quizConflicts = listOf(46711L, 46706L, 46707L, 46703L)),
        WordEntity(
            id = 46705, original = "tugboat", transliteration = "[ˈtʌɡboʊt]", translation = "буксир",
            definition = "A small, very powerful vessel that pushes or pulls large ships through tight harbours.",
            definitionNative = "Маленькое, но очень мощное судно, толкающее или тянущее крупные корабли в тесной гавани.",
            example = "The little tugboat pulled the huge cruise ship slowly out of the harbour.",
            exampleNative = "Маленький tugboat медленно вытянул из гавани огромный круизный лайнер.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_vessels", fillInBlankExclusions = listOf(46701L, 46702L, 46703L, 46704L, 46706L, 46707L),
            fillInBlankDistractors = listOf("kayak", "yacht", "sailboat", "catamaran", "canoe", "rowing boat", "gondola", "raft", "dinghy", "submarine", "jet ski", "buoy", "lighthouse", "surfboard", "hovercraft", "pedalo", "mast", "porthole"),
            quizConflicts = listOf(46701L)),
        WordEntity(
            id = 46706, original = "kayak", transliteration = "[ˈkaɪæk]", translation = "каяк",
            definition = "A narrow one-person boat with a closed top that you push along using a double paddle.",
            definitionNative = "Узкая одноместная лодка с закрытым верхом, которую двигают двухлопастным веслом.",
            example = "She sat alone in her narrow kayak and pushed it along with a double paddle.",
            exampleNative = "Она сидела одна в своём узком kayak и двигала его двухлопастным веслом.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_vessels", fillInBlankExclusions = listOf(46701L, 46702L, 46703L, 46704L, 46705L, 46707L),
            fillInBlankDistractors = listOf("yacht", "sailboat", "tugboat", "freighter", "tanker", "catamaran", "submarine", "ferry", "speedboat", "motorboat", "trawler", "lifeboat", "hovercraft", "steamboat", "cruise ship", "jet ski", "lighthouse", "helicopter"),
            quizConflicts = listOf(46704L, 46707L, 46703L)),
        WordEntity(
            id = 46707, original = "catamaran", transliteration = "[ˌkætəməˈræn]", translation = "катамаран",
            definition = "A boat resting on two slim parallel bodies joined by a deck — fast, stable, hard to flip.",
            definitionNative = "Судно на двух узких параллельных корпусах, соединённых палубой — быстрое, устойчивое, почти не переворачивается.",
            example = "Unlike an ordinary boat, our catamaran has two hulls joined by a wide deck.",
            exampleNative = "В отличие от обычной лодки, наш catamaran имеет два корпуса, соединённых широкой палубой.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_vessels", fillInBlankExclusions = listOf(46701L, 46702L, 46703L, 46704L, 46705L, 46706L),
            fillInBlankDistractors = listOf("kayak", "tugboat", "canoe", "submarine", "freighter", "gondola", "rowing boat", "lifeboat", "trawler", "icebreaker", "barge", "steamboat", "warship", "lighthouse", "jet ski", "hovercraft", "dinghy", "speedboat"),
            quizConflicts = listOf(46704L, 46706L, 46703L)),

        // ── transport_maritime_parts (части корабля) ──────────────────────────
        WordEntity(
            id = 46708, original = "hull", transliteration = "[hʌl]", translation = "корпус судна",
            definition = "The main body of a ship — the curved shell that sits in the water and holds everything else.",
            definitionNative = "Главная часть лодки или корабля — изогнутая оболочка, сидящая в воде и держащая всё остальное.",
            example = "Water poured in through a hole in the ship's hull below the waterline.",
            exampleNative = "Вода хлынула через пробоину в hull корабля ниже ватерлинии.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_parts", fillInBlankExclusions = listOf(46709L, 46710L, 46711L, 46712L, 46713L),
            fillInBlankDistractors = listOf("mast", "sail", "propeller", "anchor", "rudder", "funnel", "lifeboat", "crane", "flag", "ladder", "compass", "radar", "bell", "antenna", "whistle", "telescope", "crew", "captain"),
            quizConflicts = listOf(46709L)),
        WordEntity(
            id = 46709, original = "stern", transliteration = "[stɜːrn]", translation = "корма",
            definition = "The back part of a ship, opposite the pointed front, where the rudder and engines usually sit.",
            definitionNative = "Задняя часть судна, противоположная острому носу; там обычно установлены руль и двигатели.",
            example = "The bow is the front of a ship, and the stern is the back.",
            exampleNative = "Нос — это передняя часть корабля, а stern — задняя.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_parts", fillInBlankExclusions = listOf(46708L, 46710L, 46711L, 46712L, 46713L),
            fillInBlankDistractors = listOf("mast", "hull", "porthole", "sail", "anchor", "funnel", "lifeboat", "bridge", "cabin", "wharf", "dock", "crane", "kitchen", "dining room", "lighthouse", "ladder", "buoy", "swimming pool"),
            quizConflicts = listOf(46708L)),
        WordEntity(
            id = 46710, original = "mast", transliteration = "[mæst]", translation = "мачта",
            definition = "A tall vertical pole rising from a ship's deck to carry sails, antennas or flags.",
            definitionNative = "Высокий вертикальный столб, поднимающийся с палубы судна и несущий паруса, антенны или флаги.",
            example = "The sails hang from a tall wooden mast in the middle of the deck.",
            exampleNative = "Паруса висят на высокой деревянной mast посреди палубы.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_parts", fillInBlankExclusions = listOf(46708L, 46709L, 46711L, 46712L, 46713L),
            fillInBlankDistractors = listOf("propeller", "hull", "anchor", "porthole", "stern", "rudder", "lifeboat", "buoy", "wharf", "lighthouse", "cabin", "barrel", "table", "chimney", "bench", "wheel", "cupboard", "staircase"),
            quizConflicts = listOf(46711L)),
        WordEntity(
            id = 46711, original = "sail", transliteration = "[seɪl]", translation = "парус",
            definition = "A large sheet of strong cloth, tied to a tall pole, that catches the wind to push a boat.",
            definitionNative = "Большое полотно из прочной ткани на высоком столбе: ловит ветер и движет лодку.",
            example = "Wind filled the big white sail and pushed the boat across the bay.",
            exampleNative = "Ветер наполнил большой белый sail и погнал лодку через залив.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_parts", fillInBlankExclusions = listOf(46708L, 46709L, 46710L, 46712L, 46713L),
            fillInBlankDistractors = listOf("hull", "mast", "stern", "propeller", "porthole", "anchor", "rudder", "buoy", "wharf", "lighthouse", "engine", "cabin", "oar", "rope", "ladder", "lifeboat", "deck", "bucket"),
            quizConflicts = listOf(46704L, 46710L)),
        WordEntity(
            id = 46712, original = "propeller", transliteration = "[prəˈpelər]", translation = "гребной винт",
            definition = "A set of angled blades that spin underwater to push a boat or submarine forward.",
            definitionNative = "Набор наклонных лопастей, вращающихся под водой и толкающих судно или подлодку вперёд.",
            example = "The engine turns the propeller, which spins under the water and pushes the ship.",
            exampleNative = "Двигатель крутит propeller, который вращается под водой и толкает корабль.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_parts", fillInBlankExclusions = listOf(46708L, 46709L, 46710L, 46711L, 46713L),
            fillInBlankDistractors = listOf("mast", "sail", "hull", "stern", "anchor", "porthole", "funnel", "lifeboat", "buoy", "lighthouse", "compass", "flag", "ladder", "deck", "radar", "cabin", "bell", "wharf")),
        WordEntity(
            id = 46713, original = "porthole", transliteration = "[ˈpɔːrthoʊl]", translation = "иллюминатор",
            definition = "A small round window in the side of a ship that lets in light but keeps out heavy waves.",
            definitionNative = "Маленькое круглое окно в борту судна — пропускает свет, но не пускает внутрь сильные волны.",
            example = "She looked at the waves through the small round porthole in her cabin.",
            exampleNative = "Она смотрела на волны через маленький круглый porthole в своей каюте.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_parts", fillInBlankExclusions = listOf(46708L, 46709L, 46710L, 46711L, 46712L),
            fillInBlankDistractors = listOf("mast", "hull", "propeller", "anchor", "sail", "stern", "rudder", "buoy", "lighthouse", "compass", "table", "lamp", "pillow", "clock", "ladder", "bell", "plate", "barrel")),

        // ── transport_maritime_port (порт и инфраструктура) ──────────────────
        WordEntity(
            id = 46714, original = "dock", transliteration = "[dɑːk]", translation = "причал",
            definition = "A built-up edge of water where ships pull alongside so people and cargo can move on or off.",
            definitionNative = "Оборудованный край воды, к которому подходят суда для посадки людей и перегрузки товаров.",
            example = "Passengers waited on the dock while the crew tied up the ferry.",
            exampleNative = "Пассажиры ждали на dock, пока команда привязывала паром.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_port", fillInBlankExclusions = listOf(46715L, 46716L, 46717L, 46718L, 46719L),
            quizConflicts = listOf(46722L, 46715L, 46717L, 46718L),
            fillInBlankDistractors = listOf("mast", "buoy", "hull", "lighthouse", "anchor", "sail", "propeller", "lifeboat", "rudder", "runway", "roof", "motorway", "escalator", "stage", "ladder")),
        WordEntity(
            id = 46715, original = "wharf", transliteration = "[wɔːrf]", translation = "пристань",
            definition = "A long flat platform along the shore where ships tie up to load and unload goods.",
            definitionNative = "Длинная плоская площадка у берега, где суда швартуются для погрузки и разгрузки товаров.",
            example = "Workers unloaded crates from the ship straight onto the wharf.",
            exampleNative = "Рабочие выгружали ящики с корабля прямо на wharf.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_port", fillInBlankExclusions = listOf(46714L, 46716L, 46717L, 46718L, 46719L),
            fillInBlankDistractors = listOf("lighthouse", "mast", "hull", "propeller", "sail", "buoy", "stern", "anchor", "porthole", "rudder", "runway", "balcony", "roof", "staircase", "motorway", "stage", "escalator", "tennis court"),
            quizConflicts = listOf(46714L, 46717L, 46718L, 46722L)),
        WordEntity(
            id = 46716, original = "lighthouse", transliteration = "[ˈlaɪthaʊs]", translation = "маяк",
            definition = "A tall tower on the coast with a strong revolving lamp that warns ships of rocks at night.",
            definitionNative = "Высокая башня у берега с сильной вращающейся лампой, предупреждающей суда о скалах ночью.",
            example = "At night, the bright lamp at the top of the lighthouse warns ships of rocks.",
            exampleNative = "Ночью яркая лампа на вершине lighthouse предупреждает корабли о скалах.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_port", fillInBlankExclusions = listOf(46714L, 46715L, 46717L, 46718L, 46719L),
            fillInBlankDistractors = listOf("hull", "propeller", "dock", "wharf", "marina", "shipyard", "stern", "porthole", "tugboat", "kayak", "windmill", "castle", "church", "museum", "library", "cinema", "hotel", "statue"),
            quizConflicts = listOf(46719L)),
        WordEntity(
            id = 46717, original = "marina", transliteration = "[məˈriːnə]", translation = "яхтенная гавань",
            definition = "A small, sheltered harbour built mostly for yachts and other private leisure boats.",
            definitionNative = "Защищённое от волн место у берега, где владельцы держат частные прогулочные лодки.",
            example = "He pays every month to keep his little yacht at the marina.",
            exampleNative = "Каждый месяц он платит за то, чтобы держать свою маленькую яхту в marina.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_port", fillInBlankExclusions = listOf(46714L, 46715L, 46716L, 46718L, 46719L),
            quizConflicts = listOf(46714L, 46715L, 46718L, 46722L),
            fillInBlankDistractors = listOf("lighthouse", "oil rig", "fish market", "aquarium", "ferry terminal", "swimming pool", "airport", "bus station", "train station", "stadium", "museum", "supermarket", "playground", "petrol station", "castle", "hospital", "post office")),
        WordEntity(
            id = 46718, original = "shipyard", transliteration = "[ˈʃɪpjɑːrd]", translation = "верфь",
            definition = "A big industrial site by deep water where new vessels are built and old ones repaired.",
            definitionNative = "Крупная промышленная площадка у глубокой воды, где строят новые суда и ремонтируют старые.",
            example = "Hundreds of people at the shipyard are building a new cruise liner.",
            exampleNative = "Сотни людей на shipyard строят новый круизный лайнер.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_port", fillInBlankExclusions = listOf(46714L, 46715L, 46716L, 46717L, 46719L),
            fillInBlankDistractors = listOf("marina", "lighthouse", "fish market", "ferry terminal", "oil rig", "aquarium", "beach", "airport", "train station", "museum", "hospital", "stadium", "farm", "bakery", "brewery", "sawmill", "power station", "library"),
            quizConflicts = listOf(46714L, 46715L, 46717L)),
        WordEntity(
            id = 46719, original = "buoy", transliteration = "[ˈbuːi]", translation = "буй",
            definition = "A floating marker fixed in place to warn boats of shallow water or mark a safe channel.",
            definitionNative = "Плавучий маркер, закреплённый на месте; предупреждает лодки о мелководье или отмечает безопасный проход.",
            example = "A red buoy floated near the rocks and showed boats where not to go.",
            exampleNative = "Красный buoy плавал у скал и показывал лодкам, куда нельзя заходить.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_port", fillInBlankExclusions = listOf(46714L, 46715L, 46716L, 46717L, 46718L),
            fillInBlankDistractors = listOf("lighthouse", "mast", "propeller", "hull", "sail", "wharf", "dock", "marina", "porthole", "shipyard", "anchor", "submarine", "towel", "crab", "compass", "lorry", "rudder", "starfish"),
            quizConflicts = listOf(46716L)),

        // ── transport_maritime_navigation (навигация и плавание) ──────────────
        WordEntity(
            id = 46720, original = "navigation", transliteration = "[ˌnævɪˈɡeɪʃən]", translation = "навигация",
            definition = "The skill of plotting a safe route at sea using charts, instruments, stars or satellites.",
            definitionNative = "Умение прокладывать безопасный путь в море по картам, приборам, звёздам или спутникам.",
            example = "Before satellites, sailors used the stars for navigation at night.",
            exampleNative = "До появления спутников моряки ночью использовали звёзды для navigation.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_navigation", fillInBlankExclusions = listOf(46721L, 46722L, 46723L),
            fillInBlankDistractors = listOf("fishing", "trade", "rowing", "transport", "diving", "loading", "swimming", "storage", "cooking", "communication", "exercise", "heating", "medicine", "ventilation", "shelter", "repair", "discipline", "cleaning"),
            quizConflicts = listOf(46724L, 46725L)),
        WordEntity(
            id = 46721, original = "knot", transliteration = "[nɑːt]", translation = "узел",
            definition = "A sea unit of speed equal to one nautical mile per hour, used by ships and aircraft.",
            definitionNative = "Морская единица скорости, равная одной морской миле в час; используется судами и самолётами.",
            example = "A speed of one knot means one nautical mile every hour.",
            exampleNative = "Скорость в один knot означает одну морскую милю в час.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_navigation", fillInBlankExclusions = listOf(46720L, 46722L, 46723L),
            fillInBlankDistractors = listOf("fathom", "metre", "foot", "yard", "inch", "degree", "ton", "litre", "kilo", "volt", "watt", "minute", "gallon", "gram", "acre", "second", "pound", "calorie"),
            quizConflicts = listOf(46724L)),
        WordEntity(
            id = 46722, original = "mooring", transliteration = "[ˈmʊrɪŋ]", translation = "место швартовки",
            definition = "A fixed spot in a harbour where a boat is tied to a ring, post or heavy underwater weight.",
            definitionNative = "Точка в гавани, где лодку привязывают к кольцу, столбу или тяжёлому грузу на дне.",
            example = "Storm winds pulled the boat off its mooring, and it drifted out to sea.",
            exampleNative = "Штормовой ветер сорвал лодку с mooring, и её унесло в море.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_navigation", fillInBlankExclusions = listOf(46714L, 46717L, 46720L, 46721L, 46723L),
            fillInBlankDistractors = listOf("mast", "hull", "propeller", "sail", "porthole", "rudder", "stern", "deck", "funnel", "cabin", "engine", "roof", "ladder", "flag", "compass", "wheel", "crew", "radar"),
            quizConflicts = listOf(46714L, 46715L, 46717L)),
        WordEntity(
            id = 46723, original = "fleet", transliteration = "[fliːt]", translation = "флот",
            definition = "A group of ships that travel and operate together — for trade, fishing or naval power.",
            definitionNative = "Группа судов, действующих и идущих вместе — для торговли, рыболовства или военных задач.",
            example = "The company's fleet has grown from three ships to twenty.",
            exampleNative = "С трёх кораблей до двадцати вырос fleet этой компании.",
            rarity = "UNCOMMON", setId = 467, languagePair = "en-ru", pos = "noun",
            semanticGroup = "transport_maritime_navigation", fillInBlankExclusions = listOf(46720L, 46721L, 46722L),
            fillInBlankDistractors = listOf("freighter", "tanker", "yacht", "propeller", "hull", "mast", "lighthouse", "stern", "wharf", "lifeboat", "anchor", "crew", "captain", "logo", "office", "budget", "website", "uniform"),
            quizConflicts = listOf(46701L, 46725L)),
        WordEntity(
            id = 46724, original = "nautical", transliteration = "[ˈnɔːtɪkəl]", translation = "морской, мореходный",
            definition = "Tied to ships, sailing and life at sea — used for distance, charts, terms and traditions.",
            definitionNative = "Связанный с кораблями и их вождением: так говорят о картах, милях и терминах.",
            example = "Port and starboard are nautical terms for left and right on a ship.",
            exampleNative = "Слова port и starboard — это nautical термины, которые означают левую и правую сторону корабля.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "adjective",
            semanticGroup = "transport_maritime_navigation", fillInBlankExclusions = listOf(46725L),
            quizConflicts = listOf(46720L, 46721L, 46725L),
            fillInBlankDistractors = listOf("coastal", "tropical", "meteorological", "astronomical", "geological", "mechanical", "medical", "musical", "culinary", "mathematical", "chemical", "financial", "botanical", "grammatical", "romantic", "agricultural", "religious")),
        WordEntity(
            id = 46725, original = "maritime", transliteration = "[ˈmærɪtaɪm]", translation = "морской",
            definition = "Tied to the sea as a place of work and law — shipping, ports, coastlines and the navy.",
            definitionNative = "Связанный с судоходством, портами и торговлей по воде.",
            example = "Ports, shipping and fishing are all part of the country's maritime industry.",
            exampleNative = "Порты, судоходство и рыболовство — всё это часть maritime отрасли страны.",
            rarity = "RARE", setId = 467, languagePair = "en-ru", pos = "adjective",
            semanticGroup = "transport_maritime_navigation", fillInBlankExclusions = listOf(46724L),
            fillInBlankDistractors = listOf("aeronautical", "automotive", "agricultural", "nuclear", "electronic", "chemical", "medical", "musical", "pharmaceutical", "digital", "cosmetic", "dental", "veterinary", "cinematic", "financial", "educational", "mechanical"),
            quizConflicts = listOf(46720L, 46723L, 46724L)),
    )
}
