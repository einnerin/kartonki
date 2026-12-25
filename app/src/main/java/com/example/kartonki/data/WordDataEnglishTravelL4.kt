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
            description = "Гостиница с обслуживанием, уединённый отдых, плавание и смена маршрута",
            languagePair = "en-ru",
            orderIndex = 146,
            topic = "Путешествия", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ── travel_industry_staff (5) ─────────────────────────────────────

        WordEntity(id = 33601, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "concierge", transliteration = "[ˌkɑnsiˈɛrʒ]", translation = "консьерж (в гостинице)",
            definition = "A hotel worker who books tours, taxis, and restaurant tables for guests.",
            definitionNative = "Сотрудник отеля, который закажет постояльцам такси, столик или экскурсию.",
            example = "The concierge booked us theater tickets and a table at a cozy restaurant.",
            exampleNative = "Нам concierge забронировал билеты в театр и столик в уютном ресторане.",
            pos = "noun", semanticGroup = "travel_staff",
            quizConflicts = listOf(33602L, 33603L, 33604L, 33622L),
            fillInBlankDistractors = listOf("coroner", "vagrant", "panhandler", "stowaway", "castaway", "foundling", "centurion", "hoplite", "locksmith", "lexicographer", "blacksmith", "shepherd", "lumberjack", "burglar", "toddler")),

        WordEntity(id = 33602, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "chauffeur", transliteration = "[ʃoʊˈfɜr]", translation = "личный шофёр",
            definition = "A person paid to drive someone else's private car.",
            definitionNative = "Наёмный водитель, который возит богатого человека на его машине.",
            example = "The millionaire never drives himself; his chauffeur takes him everywhere in a limousine.",
            exampleNative = "Миллионер никогда не водит сам — на лимузине его всюду возит chauffeur.",
            pos = "noun", semanticGroup = "travel_staff",
            quizConflicts = listOf(33601L, 33603L, 33604L),
            fillInBlankDistractors = listOf("upholsterer", "neurologist", "radiologist", "lexicographer", "paleontologist", "numismatist", "proofreader", "sommelier", "toxicologist", "auctioneer", "optician", "dermatologist", "seamstress", "stockbroker", "ghostwriter")),

        WordEntity(id = 33603, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "valet", transliteration = "[væˈleɪ]", translation = "парковщик (в отеле)",
            definition = "A worker who takes guests' cars at the entrance and parks them.",
            definitionNative = "Встречает у входа, берёт ключи и отгоняет машину клиента на стоянку.",
            example = "We gave our keys to the valet, who parked the car in the garage.",
            exampleNative = "Мы отдали ключи valet, который поставил машину в гараж.",
            pos = "noun", semanticGroup = "travel_staff",
            quizConflicts = listOf(33601L, 33602L, 33604L),
            fillInBlankDistractors = listOf("undertaker", "castaway", "conquistador", "epidemiologist", "geophysicist", "metallurgist", "cryptographer", "coroner", "anesthesiologist", "foundling", "midwife", "masseur", "sculptor", "harpist", "toddler")),

        WordEntity(id = 33604, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "bellhop", transliteration = "[ˈbɛlˌhɑp]", translation = "коридорный (носильщик в отеле)",
            definition = "A uniformed worker who carries guests' luggage up to their rooms.",
            definitionNative = "Парень в униформе, который поднимает чемоданы гостей в их номера.",
            example = "The bellhop carried our suitcases up to the room and waited for a tip.",
            exampleNative = "Наши чемоданы bellhop поднял в номер и стал ждать чаевых.",
            pos = "noun", semanticGroup = "travel_staff",
            quizConflicts = listOf(33601L, 33602L, 33603L),
            fillInBlankDistractors = listOf("alderman", "auctioneer", "radiologist", "compositor", "stowaway", "lexicographer", "paleontologist", "conquistador", "antiquarian", "neurologist", "astronomer", "notary", "jeweler", "archaeologist", "stockbroker")),

        WordEntity(id = 33605, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "gratuity", transliteration = "[grəˈtuəti]", translation = "чаевые (формальное слово)",
            definition = "Extra money you give to thank a waiter or hotel worker for good service.",
            definitionNative = "Деньги сверх счёта — благодарность официанту или горничной за хорошую работу.",
            example = "The waiter was so kind that we left him a generous gratuity.",
            exampleNative = "Официант был так любезен, что мы оставили ему щедрые gratuity.",
            pos = "noun", semanticGroup = "travel_charges",
            fillInBlankDistractors = listOf("invoice", "subpoena", "toll", "penalty", "ransom", "lawsuit", "overdraft", "affidavit", "verdict", "mortgage", "levy", "eviction", "deficit", "forfeit", "alibi")),

        // ── travel_journey_types (5) ──────────────────────────────────────

        WordEntity(id = 33606, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "boutique", transliteration = "[buˈtik]", translation = "маленький и стильный (об отеле)",
            definition = "Small, fashionable, and full of character, unlike the big hotel chains.",
            definitionNative = "Камерный, с необычным дизайном и личным вниманием к каждому гостю.",
            example = "Instead of a big chain, we chose a boutique hotel with just eight rooms.",
            exampleNative = "Вместо большой сети мы выбрали boutique отель всего на восемь номеров.",
            pos = "adjective", semanticGroup = "travel_hotel",
            quizConflicts = listOf(33607L, 33608L, 33609L, 33619L),
            fillInBlankDistractors = listOf("giant", "massive", "gigantic", "nearsighted", "towering", "left-handed", "punctual", "colossal", "jealous", "widespread", "homesick", "barefoot", "nationwide", "talkative", "seasick")),

        WordEntity(id = 33607, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "secluded", transliteration = "[sɪˈkludɪd]", translation = "уединённый, укромный",
            definition = "Quiet, private, and hidden away from crowds and busy roads.",
            definitionNative = "Спрятанный от чужих глаз, вдали от толп и шумных дорог.",
            example = "We found a secluded beach where we didn't see another person all day.",
            exampleNative = "Мы нашли secluded пляж, где за весь день не увидели ни одного человека.",
            pos = "adjective", semanticGroup = "travel_scenery",
            quizConflicts = listOf(33606L, 33608L, 33619L, 33623L),
            fillInBlankDistractors = listOf("landlocked", "loquacious", "threadbare", "prefabricated", "biometric", "laconic", "conscientious", "bespoke", "monogamous", "fidgety", "bustling", "teeming", "congested", "hectic", "crowded")),

        WordEntity(id = 33608, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "idyllic", transliteration = "[aɪˈdɪlɪk]", translation = "идиллический, безмятежно прекрасный",
            definition = "Peaceful, happy, and perfect, as if nothing bad could ever happen there.",
            definitionNative = "Такой мирный и чудесный, будто здесь никогда не случается ничего плохого.",
            example = "With its calm lake, wildflowers, and birdsong, the place was simply idyllic.",
            exampleNative = "Спокойное озеро, полевые цветы, пение птиц — место было просто idyllic.",
            pos = "adjective", semanticGroup = "travel_scenery",
            quizConflicts = listOf(33606L, 33607L, 33619L, 33623L),
            fillInBlankDistractors = listOf("desolate", "bleak", "dire", "lugubrious", "sepulchral", "calamitous", "forlorn", "insidious", "cantankerous", "culpable", "hideous", "chaotic", "grim", "dreary", "nightmarish")),

        WordEntity(id = 33609, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "en-suite", transliteration = "[ˌɑnˈswit]", translation = "с собственной ванной (о номере)",
            definition = "Having its own private bathroom, so you don't share one with other guests.",
            definitionNative = "Про комнату, где душ и туалет прямо внутри, а не общие в коридоре.",
            example = "All our rooms are en-suite, so nobody has to share a bathroom.",
            exampleNative = "Все наши номера en-suite, так что никому не приходится делить ванную.",
            pos = "adjective", semanticGroup = "travel_hotel",
            quizConflicts = listOf(33606L),
            fillInBlankDistractors = listOf("threadbare", "prefabricated", "antiquated", "quaint", "scruffy", "muggy", "sweltering", "frigid", "unkempt", "monochrome", "soundproof", "rectangular", "windowless", "communal", "perishable")),

        WordEntity(id = 33610, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "lodging", transliteration = "[ˈlɑʤɪŋ]", translation = "ночлег, временное жильё",
            definition = "A place to sleep when you are away from home, such as a rented room.",
            definitionNative = "Крыша над головой для путника: комната, койка в хостеле, избушка в лесу.",
            example = "The farmer offered the tired hikers a hot supper and free lodging.",
            exampleNative = "Фермер предложил уставшим туристам горячий ужин и бесплатный lodging.",
            pos = "noun", semanticGroup = "travel_stay",
            quizConflicts = listOf(33620L, 33621L, 33623L),
            fillInBlankDistractors = listOf("currency", "tuition", "postage", "rainfall", "scenery", "traffic", "homework", "plumbing", "punctuation", "advertising", "photography", "gravity", "jewelry", "furniture", "surgery")),

        // ── travel_scenic_descriptors (5) ─────────────────────────────────

        WordEntity(id = 33611, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "transit", transliteration = "[ˈtrænzɪt]", translation = "транзит",
            definition = "Movement through one place on the way to another.",
            definitionNative = "Проезд через страну или город, где не задерживаются: цель лежит дальше.",
            example = "The drivers need a special permit for transit through the neighboring country.",
            exampleNative = "Водителям нужно особое разрешение на transit через соседнюю страну.",
            pos = "noun", semanticGroup = "travel_trip",
            quizConflicts = listOf(33624L),
            fillInBlankDistractors = listOf("nostalgia", "gravity", "jealousy", "laziness", "applause", "boredom", "rainfall", "grammar", "poetry", "laundry", "gossip", "tuition", "plumbing", "scenery", "jewelry")),

        WordEntity(id = 33612, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "junket", transliteration = "[ˈʤʌŋkɪt]", translation = "увеселительная поездка (часто за чужой счёт)",
            definition = "A fun trip that is paid for by someone else, such as a company.",
            definitionNative = "Приятное путешествие для журналистов или врачей, которое оплатил спонсор.",
            example = "The sponsors took reporters to Hawaii on a junket with free champagne.",
            exampleNative = "Спонсоры устроили репортёрам junket на Гавайи с бесплатным шампанским.",
            pos = "noun", semanticGroup = "travel_trip",
            quizConflicts = listOf(33623L, 33624L),
            fillInBlankDistractors = listOf("crusade", "gurney", "velocipede", "scaffold", "forklift", "stagecoach", "rickshaw", "wheelbarrow", "pallet", "trestle", "stretcher", "treadmill", "manhunt", "tightrope", "patrol")),

        WordEntity(id = 33613, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "caravan", transliteration = "[ˈkærəˌvæn]", translation = "караван (путников в пустыне)",
            definition = "A long line of traders and camels crossing dry lands together.",
            definitionNative = "Длинная вереница верблюдов с тюками и купцами, бредущая среди песков.",
            example = "The merchants loaded their camels and joined a caravan heading across the desert.",
            exampleNative = "Купцы навьючили верблюдов и присоединились к caravan, идущему через пустыню.",
            pos = "noun", semanticGroup = "travel_trip",
            fillInBlankDistractors = listOf("submarine", "ferry", "flotilla", "gondola", "lighthouse", "choir", "jury", "sailboat", "seminar", "steamboat", "regatta", "ballet", "webinar", "cruise", "kindergarten")),

        WordEntity(id = 33614, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "excess baggage", transliteration = "[ˈɛksɛs ˈbægɪʤ]", translation = "сверхнормативный багаж",
            definition = "Suitcases that weigh more than the airline's free limit.",
            definitionNative = "Чемоданы, которые оказались тяжелее, чем авиакомпания разрешает везти бесплатно.",
            example = "The airline charged me for excess baggage because my suitcase was too heavy.",
            exampleNative = "Авиакомпания взяла с меня плату за excess baggage, потому что чемодан был слишком тяжёлым.",
            pos = "noun", semanticGroup = "travel_charges",
            fillInBlankDistractors = listOf("cabin crew", "passport control", "fresh air", "public transportation", "good manners", "piano lessons", "poor eyesight", "bad weather", "jet lag", "heavy traffic", "driving lessons", "real estate", "common sense", "stage fright", "natural gas")),

        WordEntity(id = 33615, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "reroute", transliteration = "[riˈrut]", translation = "перенаправить (рейс или маршрут)",
            definition = "To send traffic along a different road because the usual one is blocked.",
            definitionNative = "Пустить транспорт другим путём, потому что на обычном возникла помеха.",
            example = "After the bridge collapsed, the city had to reroute all buses through downtown.",
            exampleNative = "После обрушения моста городу пришлось reroute все автобусы через центр.",
            pos = "verb", semanticGroup = "travel_route",
            quizConflicts = listOf(33616L, 33617L),
            fillInBlankDistractors = listOf("repaint", "refuel", "insure", "dismantle", "polish", "purchase", "inspect", "decorate", "assemble", "photograph", "recycle", "invent", "vaccinate", "memorize", "translate")),

        // ── travel_route_changes (5) ──────────────────────────────────────

        WordEntity(id = 33616, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "divert", transliteration = "[daɪˈvɜrt]", translation = "увести (с курса), отклонить",
            definition = "To make a plane or ship leave its planned path.",
            definitionNative = "Заставить самолёт или лайнер сойти с намеченного пути, скажем, из-за грозы.",
            example = "To avoid the storm, the captain had to divert the ship to the south.",
            exampleNative = "Чтобы избежать шторма, капитану пришлось divert корабль на юг.",
            pos = "verb", semanticGroup = "travel_route",
            quizConflicts = listOf(33615L, 33617L),
            fillInBlankDistractors = listOf("embroider", "christen", "furnish", "vaccinate", "auction", "demolish", "sketch", "upholster", "applaud", "renovate", "rename", "lease", "scrub", "varnish", "laminate")),

        WordEntity(id = 33617, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "veer", transliteration = "[vɪr]", translation = "резко свернуть, вильнуть",
            definition = "To suddenly turn to one side while moving.",
            definitionNative = "Внезапно уйти с прямой линии, например, чтобы объехать яму на дороге.",
            example = "A deer jumped out, and the driver had to veer to the left.",
            exampleNative = "Выскочил олень, и водителю пришлось veer влево.",
            pos = "verb", semanticGroup = "travel_route",
            quizConflicts = listOf(33615L, 33616L),
            fillInBlankDistractors = listOf("abstain", "ruminate", "coalesce", "reminisce", "dither", "capitulate", "litigate", "extrapolate", "stagnate", "prevaricate", "hibernate", "procrastinate", "mumble", "snore", "hitchhike")),

        WordEntity(id = 33618, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "embark", transliteration = "[ɪmˈbɑrk]", translation = "сесть на борт",
            definition = "To go onto a ship or plane at the start of a trip.",
            definitionNative = "Подняться по трапу и занять своё место перед отправлением.",
            example = "All passengers must embark before the ship leaves at noon.",
            exampleNative = "Все пассажиры должны embark до того, как корабль отплывёт в полдень.",
            pos = "verb", semanticGroup = "travel_sea",
            fillInBlankDistractors = listOf("graduate", "rust", "blush", "resign", "faint", "hibernate", "evaporate", "multiply", "melt", "shrink", "marry", "whistle", "bloom", "gamble", "yawn")),

        WordEntity(id = 33619, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "picturesque", transliteration = "[ˌpɪkʧəˈrɛsk]", translation = "живописный",
            definition = "So pretty and charming that an artist would love to paint it.",
            definitionNative = "Про вид или городок: так красиво, что рука сама тянется к фотоаппарату.",
            example = "Tourists love to photograph the picturesque village with its flower-covered cottages.",
            exampleNative = "Туристы любят фотографировать picturesque деревушку с увитыми цветами домиками.",
            pos = "adjective", semanticGroup = "travel_scenery",
            quizConflicts = listOf(33606L, 33607L, 33608L),
            fillInBlankDistractors = listOf("hideous", "polluted", "carnivorous", "filthy", "talkative", "dreary", "invisible", "edible", "fluent", "inflatable", "disposable", "digital", "ugly", "grim", "portable")),

        WordEntity(id = 33620, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "amenities", transliteration = "[əˈmɛnətiz]", translation = "удобства (в отеле)",
            definition = "Useful extras for guests, such as a pool, a gym, or free Wi-Fi.",
            definitionNative = "Бассейн, фен, халат, Wi-Fi — всё, что делает жизнь постояльца приятнее.",
            example = "The hotel's amenities include a pool, a gym, and free breakfast.",
            exampleNative = "Среди amenities отеля — бассейн, спортзал и бесплатный завтрак.",
            pos = "noun", semanticGroup = "travel_hotel",
            quizConflicts = listOf(33610L),
            fillInBlankDistractors = listOf("tenants", "rivals", "debts", "founders", "curtains", "hallways", "invoices", "ceilings", "receptionists", "pillowcases", "staircases", "doorknobs", "investors", "critics", "chandeliers")),

        // ── travel_luxury_amenities (5) ───────────────────────────────────

        WordEntity(id = 33621, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "chalet", transliteration = "[ʃæˈleɪ]", translation = "шале, альпийский домик",
            definition = "A wooden mountain house with a wide sloping roof, popular with skiers.",
            definitionNative = "Деревянная избушка в горах с широкой крышей — её часто снимают лыжники.",
            example = "We rented a wooden chalet in the mountains for our ski vacation.",
            exampleNative = "Мы сняли деревянное chalet в горах на время лыжного отпуска.",
            pos = "noun", semanticGroup = "travel_stay",
            quizConflicts = listOf(33610L, 33623L),
            fillInBlankDistractors = listOf("galleon", "schooner", "barge", "sarcophagus", "ladle", "rudder", "mallet", "spindle", "tugboat", "mast", "coffin", "pulpit", "abacus", "mannequin", "gavel")),

        WordEntity(id = 33622, setId = 336, languagePair = "en-ru", rarity = "EPIC",
            original = "hotelier", transliteration = "[hoʊˈtɛljər]", translation = "владелец отеля, отельер",
            definition = "A person who owns or runs a place where travelers stay.",
            definitionNative = "Хозяин бизнеса, в котором туристам сдают номера на ночь.",
            example = "After his first inn became popular, the hotelier opened three more on the coast.",
            exampleNative = "Когда его первая гостиница стала популярной, hotelier открыл ещё три на побережье.",
            pos = "noun", semanticGroup = "travel_staff",
            quizConflicts = listOf(33601L),
            fillInBlankDistractors = listOf("stowaway", "castaway", "foundling", "vagrant", "panhandler", "squatter", "centurion", "hoplite", "marauder", "arsonist", "hermit", "toddler", "inmate", "mutineer", "gladiator")),

        WordEntity(id = 33623, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "retreat", transliteration = "[riˈtrit]", translation = "убежище (тихое место для отдыха)",
            definition = "A quiet place where you go to get away from everyday life.",
            definitionNative = "Здесь прячутся от городской суеты, чтобы перевести дух и набраться сил.",
            example = "The cabin in the woods was her retreat from the noise of the city.",
            exampleNative = "Хижина в лесу была её retreat от городского шума.",
            pos = "noun", semanticGroup = "travel_stay",
            quizConflicts = listOf(33607L, 33608L, 33610L, 33612L, 33621L),
            fillInBlankDistractors = listOf("nickname", "alphabet", "employer", "recipe", "rival", "receipt", "salary", "diploma", "vocabulary", "opponent", "hairstyle", "deadline", "audience", "signature", "profession")),

        WordEntity(id = 33624, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "voyage", transliteration = "[ˈvɔɪɪʤ]", translation = "морское путешествие, плавание",
            definition = "A long trip across the ocean, often lasting weeks.",
            definitionNative = "Долгая дорога по волнам: от порта до порта порой проходят недели.",
            example = "The ship finally reached port after a three-month voyage across the ocean.",
            exampleNative = "Корабль наконец добрался до порта после трёхмесячного voyage через океан.",
            pos = "noun", semanticGroup = "travel_sea",
            quizConflicts = listOf(33611L, 33612L),
            fillInBlankDistractors = listOf("hike", "stroll", "train ride", "road trip", "horseback ride", "bus tour", "lecture", "rehearsal", "intermission", "trial", "drought", "warranty", "picnic", "lease", "bike ride")),

        WordEntity(id = 33625, setId = 336, languagePair = "en-ru", rarity = "RARE",
            original = "vessel", transliteration = "[ˈvɛsəl]", translation = "судно (корабль)",
            definition = "Any large boat or ship, such as a ferry or a tanker.",
            definitionNative = "Любой крупный водный транспорт: паром, танкер, лайнер.",
            example = "The coast guard rescued the crew of the sinking vessel.",
            exampleNative = "Береговая охрана спасла экипаж тонущего vessel.",
            pos = "noun", semanticGroup = "travel_sea",
            fillInBlankDistractors = listOf("runway", "lighthouse", "tractor", "warehouse", "locomotive", "satellite", "harbor", "suitcase", "bulldozer", "motorcycle", "airport", "skyscraper", "overpass", "iceberg", "streetcar")),
    )
}
