package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Путешествия (level 3, углублённый / B2).
 *
 * Set 335: «Путешествия: углублённый» — бронирование, особенности маршрутов,
 * опыт путешественника. Лексика B2 для свободного общения о поездках.
 *
 * Распределение редкости: 22 RARE + 3 UNCOMMON — два смежных уровня шкалы,
 * с преобладанием RARE.
 *
 * Дополняет уже существующие сеты темы «Путешествия»:
 *   - Set 20  (WordDataEnglish.kt)        — L1 COMMON/UNCOMMON, основы.
 *   - Set 40  (WordDataEnglish.kt)        — L2 UNCOMMON, планирование и бронирование.
 *   - Set 261 (WordDataEnglishBatch6.kt)  — L2 COMMON/UNCOMMON, активный отдых на природе.
 *
 * Словарные пересечения с set 20/40/261/252 проверены grep — ни одно слово не повторяется.
 * Самые редкие литературные слова (peregrination, sojourn, peripatetic) оставлены для L4/L5.
 *
 * SemanticGroups (5 × 5):
 *   travel_planning       — booking, round-trip, one-way, off-season, peak season
 *   travel_documents      — declaration, consulate, travel insurance, landing card, roaming
 *   travel_routes         — bypass, shortcut, expedition, voyage, getaway
 *   travel_accommodation  — lodging, guesthouse, upgrade, all-inclusive, self-catering
 *   travel_experience     — scenic, breathtaking, memorable, trekker, nomad
 *
 * Word IDs: 33501..33525 (setId × 100 + position).
 */
object WordDataEnglishTravelL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 335, name = "Путешествия",
            description = "Каким бывает отдых: живописный, дальний, всё включено; сезон, жильё и сервис",
            languagePair = "en-ru",
            topic = "Путешествия", level = 3),
    )

    val words: List<WordEntity> = listOf(

        // ── travel_planning (5) ───────────────────────────────────────────

        WordEntity(id = 33501, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "round-trip", transliteration = "[ˈraʊndˈtrɪp]", translation = "туда-обратно (билет)",
            definition = "Taking you to a place and then back home again.",
            definitionNative = "Оплачена вся дорога: и до нужного города, и до дома.",
            example = "A round-trip ticket covers both the flight to Rome and the flight home.",
            exampleNative = "Билет round-trip включает и рейс в Рим, и рейс домой.",
            pos = "adjective", semanticGroup = "travel_routes",
            quizConflicts = listOf(33503L),
            fillInBlankDistractors = listOf("one-way", "fake", "torn", "blank", "wooden", "scenic", "lonely", "homemade", "stormy", "nervous", "frozen", "spicy", "barefoot", "muddy", "bilingual")),

        WordEntity(id = 33502, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "one-way", transliteration = "[ˈwʌnˈweɪ]", translation = "в одну сторону (билет)",
            definition = "Taking you to a place but not back again.",
            definitionNative = "Дорога до места оплачена, а как возвращаться — решай сам.",
            example = "She was moving to Canada for good, so she bought a one-way ticket.",
            exampleNative = "Она переезжала в Канаду навсегда, поэтому купила билет one-way.",
            pos = "adjective", semanticGroup = "travel_routes",
            fillInBlankDistractors = listOf("round-trip", "weekly", "fake", "daily", "local", "torn", "sleepy", "wooden", "tropical", "crowded", "polite", "hungry", "foggy", "handmade", "wrinkled")),

        WordEntity(id = 33503, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "all-inclusive", transliteration = "[ˌɔlɪnˈklusɪv]", translation = "всё включено (тип отдыха)",
            definition = "With meals, drinks and activities already covered by the price of the vacation.",
            definitionNative = "Заплатил за отель один раз — и ни за еду, ни за напитки доплачивать не нужно.",
            example = "Our hotel was all-inclusive, so we never paid extra for meals or drinks.",
            exampleNative = "Отель у нас был all-inclusive, поэтому мы ни разу не доплачивали за еду и напитки.",
            pos = "adjective", semanticGroup = "travel_service",
            quizConflicts = listOf(33501L),
            fillInBlankDistractors = listOf("haunted", "overcrowded", "remote", "noisy", "understaffed", "gloomy", "outdated", "secluded", "drafty", "unfinished", "deserted", "soundproof", "overpriced", "scenic", "shabby")),

        WordEntity(id = 33504, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "scenic", transliteration = "[ˈsinɪk]", translation = "живописный",
            definition = "Offering beautiful views of nature along the way.",
            definitionNative = "О дороге или месте, где на каждом шагу хочется фотографировать природу.",
            example = "The mountain road is longer but more scenic, with views of lakes and waterfalls.",
            exampleNative = "Горная дорога длиннее, зато более scenic: с неё видны озёра и водопады.",
            pos = "adjective", semanticGroup = "travel_views",
            quizConflicts = listOf(33505L, 33506L, 33509L, 33510L),
            fillInBlankDistractors = listOf("dull", "ugly", "gloomy", "monotonous", "polluted", "tedious", "dreary", "suburban", "industrial", "drab", "ordinary", "punctual", "urban", "unsightly", "hygienic")),

        WordEntity(id = 33505, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "breathtaking", transliteration = "[ˈbrɛθˌteɪkɪŋ]", translation = "потрясающий, захватывающий дух",
            definition = "So beautiful that for a moment you can hardly speak.",
            definitionNative = "До того прекрасный, что на миг замираешь и не находишь слов.",
            example = "The view from the top was so breathtaking that nobody said a word.",
            exampleNative = "Вид с вершины был таким breathtaking, что никто не проронил ни слова.",
            pos = "adjective", semanticGroup = "travel_views",
            quizConflicts = listOf(33504L, 33506L, 33509L, 33510L),
            fillInBlankDistractors = listOf("punctual", "hygienic", "affordable", "edible", "polite", "outdated", "portable", "talkative", "legible", "courteous", "frugal", "fluent", "stubborn", "bilingual", "nutritious")),

        // ── travel_documents (5) ──────────────────────────────────────────

        WordEntity(id = 33506, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "memorable", transliteration = "[ˈmɛmərəbəl]", translation = "запоминающийся, незабываемый",
            definition = "So special that you will think about it for many years.",
            definitionNative = "Такой, о котором будешь рассказывать даже внукам.",
            example = "It was our most memorable trip: we still talk about it twenty years later.",
            exampleNative = "Это была наша самая memorable поездка: мы говорим о ней и двадцать лет спустя.",
            pos = "adjective", semanticGroup = "travel_views",
            quizConflicts = listOf(33504L, 33505L, 33509L, 33510L),
            fillInBlankDistractors = listOf("commonplace", "ordinary", "typical", "average", "regular", "familiar", "frequent", "punctual", "hungry", "polite", "portable", "fluent", "edible", "forgettable", "talkative")),

        WordEntity(id = 33507, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "local", transliteration = "[ˈloʊkəl]", translation = "местный",
            definition = "Belonging to the city or area you are in.",
            definitionNative = "Здешний: свой для этого города, деревни или района.",
            example = "We land in Tokyo at six in the evening, local time.",
            exampleNative = "Мы приземляемся в Токио в шесть вечера по local времени.",
            pos = "adjective", semanticGroup = "travel_views",
            quizConflicts = listOf(33510L),
            fillInBlankDistractors = listOf("foreign", "scenic", "tropical", "crowded", "sunny", "noisy", "hungry", "cheap", "polite", "ancient", "empty", "edible", "narrow", "wooden", "one-way")),

        WordEntity(id = 33508, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "overnight", transliteration = "[ˈoʊvərˈnaɪt]", translation = "ночной, с ночёвкой",
            definition = "Lasting from evening until the next morning.",
            definitionNative = "Начинается вечером, а заканчивается только на следующее утро.",
            example = "Take your pajamas and a toothbrush for the overnight train.",
            exampleNative = "Возьми в overnight поезд пижаму и зубную щётку.",
            pos = "adjective", semanticGroup = "travel_routes",
            fillInBlankDistractors = listOf("brief", "hourly", "instant", "fictional", "imaginary", "edible", "polite", "hungry", "careless", "foldable", "barefoot", "cheerful", "jealous", "talkative", "wrinkled")),

        WordEntity(id = 33509, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "panoramic", transliteration = "[ˌpænəˈræmɪk]", translation = "панорамный",
            definition = "Letting you see a very wide area all around.",
            definitionNative = "Открывающийся сразу во все стороны, до самого горизонта.",
            example = "From the tower there is a panoramic view of the whole city.",
            exampleNative = "С башни открывается panoramic вид на весь город.",
            pos = "adjective", semanticGroup = "travel_views",
            quizConflicts = listOf(33504L, 33505L, 33506L, 33510L),
            fillInBlankDistractors = listOf("narrow", "cramped", "punctual", "portable", "bilingual", "secluded", "handmade", "fragile", "jealous", "nutritious", "prepaid", "foldable", "drowsy", "clumsy", "soundproof")),

        WordEntity(id = 33510, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "exotic", transliteration = "[ɪgˈzɑtɪk]", translation = "экзотический",
            definition = "Unusual and exciting because it comes from a faraway country.",
            definitionNative = "Необычный и манящий, потому что из дальних краёв: например, папайя или попугай.",
            example = "At the market in Thailand we tried exotic fruits we had never seen before.",
            exampleNative = "На рынке в Таиланде мы попробовали exotic фрукты, которых раньше никогда не видели.",
            pos = "adjective", semanticGroup = "travel_views",
            quizConflicts = listOf(33504L, 33505L, 33506L, 33507L, 33509L),
            fillInBlankDistractors = listOf("familiar", "stubborn", "fluent", "bilingual", "portable", "punctual", "hospitable", "talkative", "barefoot", "seasick", "handwritten", "spacious", "sleepless", "inflatable", "courteous")),

        // ── travel_routes (5) ─────────────────────────────────────────────

        WordEntity(id = 33511, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "off-season", transliteration = "[ˈɔfˌsizən]", translation = "низкий сезон (мало туристов)",
            definition = "The quiet part of the year when few tourists come and prices drop.",
            definitionNative = "Месяцы, когда на курорте тихо, пляжи пустые, а комнаты дешевле.",
            example = "Beach hotels are cheap and half empty during the off-season.",
            exampleNative = "В off-season пляжные отели дёшевы и наполовину пусты.",
            pos = "noun", semanticGroup = "travel_seasons",
            fillInBlankDistractors = listOf("high season", "summer vacation", "carnival", "festival", "parade", "takeoff", "sunset", "ceremony", "lunch break", "rush hour", "flight", "voyage", "championship", "regatta", "anniversary")),

        WordEntity(id = 33512, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "peak season", transliteration = "[ˈpik ˌsizən]", translation = "высокий сезон (наплыв туристов)",
            definition = "The busiest time of year, when hotels are full and prices rise.",
            definitionNative = "Самые людные месяцы на курорте: везде очереди, а цены кусаются.",
            example = "Hotel prices double during peak season, when thousands of people fill the beaches.",
            exampleNative = "В peak season, когда пляжи заполняют тысячи людей, цены на отели удваиваются.",
            pos = "noun", semanticGroup = "travel_seasons",
            fillInBlankDistractors = listOf("off-season", "low season", "breakfast", "takeoff", "landing", "boarding", "lunch", "rush hour", "check-in", "midnight", "homework", "surgery", "dinner", "practice", "sleep")),

        WordEntity(id = 33513, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "consulate", transliteration = "[ˈkɑnsələt]", translation = "консульство",
            definition = "A country's office in a foreign city that helps its citizens and gives visas.",
            definitionNative = "Сюда за границей идут, если украли паспорт, а ещё здесь оформляют визы.",
            example = "After the theft, the American consulate in Osaka gave him a new passport.",
            exampleNative = "После кражи американское consulate в Осаке выдало ему новый паспорт.",
            pos = "noun", semanticGroup = "travel_abroad",
            fillInBlankDistractors = listOf("airline", "orchestra", "pharmacy", "newspaper", "university", "hospital", "restaurant", "travel agency", "choir", "warehouse", "boutique", "orphanage", "laundromat", "conservatory", "brewery")),

        WordEntity(id = 33514, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "roaming", transliteration = "[ˈroʊmɪŋ]", translation = "роуминг (связь за границей)",
            definition = "Using your cell phone on another network when you are abroad.",
            definitionNative = "Телефон в поездке ловит чужую сеть, а счёт потом неприятно удивляет.",
            example = "He forgot to turn off roaming in Egypt and got a huge phone bill.",
            exampleNative = "Он забыл отключить roaming в Египте и получил огромный счёт за телефон.",
            pos = "noun", semanticGroup = "travel_abroad",
            fillInBlankDistractors = listOf("heating", "lighting", "electricity", "vibration", "autocorrect", "spellcheck", "air conditioning", "irrigation", "ventilation", "Bluetooth", "predictive text", "night mode", "dark mode", "subtitles", "refrigeration")),

        WordEntity(id = 33515, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "getaway", transliteration = "[ˈgɛtəˌweɪ]", translation = "короткий отдых, вылазка",
            definition = "A short vacation, often just a weekend by the sea or in the hills.",
            definitionNative = "Пара дней вдали от рутины: например, выходные у моря или в горах.",
            example = "They booked a romantic weekend getaway in a cottage by the sea.",
            exampleNative = "Они забронировали романтический getaway на выходные в домике у моря.",
            pos = "noun", semanticGroup = "travel_trips",
            quizConflicts = listOf(33519L, 33520L, 33523L),
            fillInBlankDistractors = listOf("commute", "conference", "deadline", "lecture", "exam", "timetable", "seminar", "audit", "interview", "delivery", "renovation", "rehearsal", "guidebook", "departure", "detour")),

        // ── travel_accommodation (5) ──────────────────────────────────────

        WordEntity(id = 33516, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "guesthouse", transliteration = "[ˈgɛstˌhaʊs]", translation = "гостевой дом, пансион",
            definition = "A small family hotel where the owners often live too.",
            definitionNative = "Хозяева живут тут же, сдают несколько комнат и сами варят постояльцам кофе.",
            example = "The guesthouse had only five rooms, and the owner cooked us breakfast herself.",
            exampleNative = "В guesthouse было всего пять комнат, и хозяйка сама готовила нам завтрак.",
            pos = "noun", semanticGroup = "travel_lodging",
            quizConflicts = listOf(33521L, 33525L),
            fillInBlankDistractors = listOf("bridge", "tent", "taxi", "airplane", "gas station", "parking lot", "stadium", "pharmacy", "library", "playground", "swimming pool", "souvenir", "elevator", "suitcase", "bus stop")),

        WordEntity(id = 33517, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "upgrade", transliteration = "[ˈʌpˌgreɪd]", translation = "повышение класса (номера, билета)",
            definition = "A move to a better room or seat than the one you paid for.",
            definitionNative = "Платил за место попроще, а посадили или поселили получше.",
            example = "The standard rooms were full, so we got a free upgrade to a suite.",
            exampleNative = "Обычные номера закончились, поэтому нам дали бесплатное upgrade до люкса.",
            pos = "noun", semanticGroup = "travel_service",
            fillInBlankDistractors = listOf("breakfast", "refund", "discount", "magazine", "towel", "souvenir", "receipt", "drink", "snack", "guidebook", "haircut", "sandwich", "postcard", "newspaper", "pillow")),

        WordEntity(id = 33518, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "nomad", transliteration = "[ˈnoʊˌmæd]", translation = "кочевник",
            definition = "A person with no fixed home who moves from place to place.",
            definitionNative = "Сегодня его шатёр стоит здесь, а через месяц — уже на новом пастбище.",
            example = "The nomad packed his tent and led his animals to fresh grass.",
            exampleNative = "Nomad сложил шатёр и погнал свой скот на свежую траву.",
            pos = "noun", semanticGroup = "travel_trips",
            fillInBlankDistractors = listOf("librarian", "landlord", "receptionist", "accountant", "blacksmith", "tailor", "dentist", "plumber", "bartender", "cashier", "pharmacist", "diplomat", "surgeon", "lifeguard", "janitor")),

        WordEntity(id = 33519, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "expedition", transliteration = "[ˌɛkspəˈdɪʃən]", translation = "экспедиция",
            definition = "An organized trip to a distant or wild place for research or exploring.",
            definitionNative = "Долгий путь учёных или альпинистов в дикие края: к полюсу, в джунгли, на вершину.",
            example = "The scientists spent two years preparing for their expedition to the South Pole.",
            exampleNative = "Учёные два года готовились к своей expedition на Южный полюс.",
            pos = "noun", semanticGroup = "travel_trips",
            quizConflicts = listOf(33515L),
            fillInBlankDistractors = listOf("commute", "stroll", "sleepover", "shopping trip", "bus ride", "errand", "crosswalk", "taxi ride", "picnic", "detour", "souvenir", "staircase", "driveway", "escalator", "carpool")),

        WordEntity(id = 33520, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "stopover", transliteration = "[ˈstɑpˌoʊvər]", translation = "промежуточная остановка",
            definition = "A short stay in a city between two parts of a long journey.",
            definitionNative = "Пауза между рейсами: день-другой гуляешь по городу, а потом летишь дальше.",
            example = "On the way to Bali, we made a two-day stopover in Singapore.",
            exampleNative = "По пути на Бали мы сделали двухдневную stopover в Сингапуре.",
            pos = "noun", semanticGroup = "travel_trips",
            quizConflicts = listOf(33515L, 33523L),
            fillInBlankDistractors = listOf("mistake", "speech", "passport", "suitcase", "souvenir", "backpack", "landmark", "commute", "runway", "elevator", "guidebook", "postcard", "airline", "currency", "terminal")),

        // ── travel_experience (5) ─────────────────────────────────────────

        WordEntity(id = 33521, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "suite", transliteration = "[swit]", translation = "люкс (номер из нескольких комнат)",
            definition = "A large, expensive hotel space with its own living room and bedroom.",
            definitionNative = "Самое просторное жильё в отеле: отдельно гостиная, отдельно спальня.",
            example = "Our hotel suite had two bedrooms, a living room and a huge balcony.",
            exampleNative = "В нашем suite в отеле были две спальни, гостиная и огромный балкон.",
            pos = "noun", semanticGroup = "travel_lodging",
            quizConflicts = listOf(33516L),
            fillInBlankDistractors = listOf("lobby", "sauna", "elevator", "buffet", "breakfast", "minibar", "corridor", "staircase", "laundry room", "escalator", "gym", "bill", "parking garage", "swimming pool", "shuttle")),

        WordEntity(id = 33522, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "hospitality", transliteration = "[ˌhɑspəˈtæləti]", translation = "индустрия гостеприимства, гостиничное дело",
            definition = "The business of running hotels, restaurants and resorts.",
            definitionNative = "Отрасль, где работают отели, рестораны и все, кто заботится о приезжих.",
            example = "She has worked in hospitality for years, first at hotels, then at resorts.",
            exampleNative = "Она много лет работает в hospitality: сначала в отелях, потом на курортах.",
            pos = "noun", semanticGroup = "travel_service",
            quizConflicts = listOf(33524L),
            fillInBlankDistractors = listOf("aviation", "shipbuilding", "insurance", "banking", "broadcasting", "journalism", "agriculture", "publishing", "forestry", "mining", "farming", "fishing", "metallurgy", "architecture", "astronomy")),

        WordEntity(id = 33523, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "stay", transliteration = "[steɪ]", translation = "пребывание",
            definition = "The time you spend as a guest in one place.",
            definitionNative = "Дни от заселения до отъезда, которые гость проводит в одном месте.",
            example = "They cleaned our room every morning during our stay at the hotel.",
            exampleNative = "Во время нашего stay в отеле номер убирали каждое утро.",
            pos = "noun", semanticGroup = "travel_lodging",
            quizConflicts = listOf(33515L, 33520L),
            fillInBlankDistractors = listOf("flight", "voyage", "passport", "commute", "suitcase", "souvenir", "boarding", "homework", "takeoff", "luggage", "elevator", "towel", "map", "departure", "sunset")),

        WordEntity(id = 33524, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "room service", transliteration = "[ˈrum ˌsɜrvəs]", translation = "обслуживание в номере",
            definition = "Food and drinks that hotel workers bring right to your door.",
            definitionNative = "Позвонил на кухню отеля — и ужин привезли на тележке прямо к твоей кровати.",
            example = "Our hotel has room service: call the kitchen, and dinner comes to your door.",
            exampleNative = "В нашем отеле есть room service: звонишь на кухню, и ужин приносят прямо к двери.",
            pos = "noun", semanticGroup = "travel_service",
            quizConflicts = listOf(33522L),
            fillInBlankDistractors = listOf("housekeeping", "air conditioning", "valet parking", "currency exchange", "laundry", "security", "tech support", "pest control", "central heating", "public transportation", "luggage storage", "bike rental", "furniture", "electricity", "hot water")),

        WordEntity(id = 33525, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "campsite", transliteration = "[ˈkæmpˌsaɪt]", translation = "кемпинг, место для палаток",
            definition = "An outdoor place where people put up tents and sleep.",
            definitionNative = "Площадка на природе, где туристы ночуют и жгут костёр.",
            example = "We put up our tent at the campsite and made dinner over a fire.",
            exampleNative = "Мы поставили палатку в campsite и приготовили ужин на костре.",
            pos = "noun", semanticGroup = "travel_lodging",
            quizConflicts = listOf(33516L),
            fillInBlankDistractors = listOf("airport", "bank", "library", "supermarket", "hospital", "museum", "gas station", "post office", "theater", "bakery", "office", "factory", "university", "subway station", "courthouse")),
    )
}
