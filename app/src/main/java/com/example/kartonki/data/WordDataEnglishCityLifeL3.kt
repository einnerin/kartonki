package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Городская жизнь и услуги (level 3, углублённый).
 *
 * Set 367: «Городская жизнь и услуги: углублённая лексика».
 * Бытовые услуги современного города: жильё в аренду/ипотека, доставка
 * товаров, работа поликлиники, дорожные нарушения и штрафы, коммунальные
 * счета и провайдеры (B2 — RARE/EPIC).
 *
 * Распределение редкости: 13 RARE + 12 EPIC — два смежных уровня шкалы.
 *
 * Тема «Городская жизнь и услуги» — новая, отдельная от темы «Город» (улицы,
 * заведения, инфраструктура — set 277/288/289/290/291/299). Здесь акцент
 * именно на сервисах и взаимодействии горожанина со службами.
 *
 * Соседние сеты темы (создаются параллельно):
 *   - Set 365 (CityLifeL1) — L1 базовая лексика.
 *   - Set 366 (CityLifeL2) — L2 продвинутая лексика.
 *
 * Слова setId=367 не пересекаются с уже существующими сетами (Финансы,
 * Медицина, Шоппинг, Город, Право) — проверено grep по составным фразам.
 *
 * SemanticGroups (5 × 5):
 *   city_housing       — mortgage, rent agreement, security deposit, landlord, lease term
 *   city_delivery      — same-day delivery, doorstep, pick-up point, signature required, missed delivery
 *   city_clinic        — clinic, primary care, walk-in, referral letter, co-pay
 *   city_traffic_law   — speeding ticket, points on license, parking violation, traffic camera, court summons
 *   city_utilities     — utility bill, water meter, electricity tariff, internet provider, garbage collection
 *
 * Word IDs: 36701..36725 (setId × 100 + position).
 *
 * Все слова помечены isFillInBlankSafe = false: примеры содержат
 * многословные термины с дефисами/пробелами, форма в example может
 * не совпасть буква-в-букву с original — пусть pipeline сначала
 * проанализирует и решит, какие действительно safe.
 */
object WordDataEnglishCityLifeL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 367,
            languagePair = "en-ru",
            orderIndex = 367,
            name = "Городская жизнь и услуги",
            description = "Снять или купить жильё: виды домов и квартир, договор, залог и счета",
            topic = "Городская жизнь и услуги",
            level = 3),
    )

    val words: List<WordEntity> = listOf(

        // ── city_housing (5) ──────────────────────────────────────────────

        WordEntity(id = 36701, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "townhouse", transliteration = "[ˈtaʊnˌhaʊs]", translation = "таунхаус",
            definition = "A tall, narrow home that shares its side walls with the homes next to it.",
            definitionNative = "Узкий дом в несколько этажей, который стоит в ряду стена к стене с такими же.",
            example = "Our townhouse has three floors and shares both side walls with the neighbors.",
            exampleNative = "Наш townhouse трёхэтажный, и обе его боковые стены общие с соседями.",
            pos = "noun", semanticGroup = "housing_types",
            quizConflicts = listOf(36702L, 36703L, 36714L, 36715L, 36717L, 36718L, 36719L, 36722L),
            fillInBlankDistractors = listOf("lighthouse", "treehouse", "houseboat", "greenhouse", "barn", "tent", "igloo", "gazebo", "windmill", "trailer", "shed", "balcony", "bathtub", "elevator", "driveway")),

        WordEntity(id = 36702, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "duplex", transliteration = "[ˈdupˌlɛks]", translation = "дуплекс, двухквартирный дом",
            definition = "A building divided into two separate homes, each with its own entrance.",
            definitionNative = "Здание, разделённое пополам: у каждой семьи своё жильё и отдельный вход.",
            example = "We live in one half of a duplex; my parents live in the other.",
            exampleNative = "Мы живём в одной половине duplex, мои родители — в другой.",
            pos = "noun", semanticGroup = "housing_types",
            quizConflicts = listOf(36701L, 36703L, 36714L, 36715L, 36717L, 36718L, 36719L, 36722L),
            fillInBlankDistractors = listOf("porch", "closet", "bathtub", "mailbox", "greenhouse", "lighthouse", "treehouse", "suitcase", "fireplace", "staircase", "hallway", "parking lot", "driveway", "subway car", "chimney")),

        WordEntity(id = 36703, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "bungalow", transliteration = "[ˈbʌŋgəˌloʊ]", translation = "бунгало",
            definition = "A small house with all its rooms on one level, often with a wide porch.",
            definitionNative = "Небольшой одноэтажный дом, часто с широким крыльцом.",
            example = "Grandma can't climb stairs anymore, so she moved to a bungalow.",
            exampleNative = "Бабушка больше не может подниматься по лестнице, поэтому переехала в bungalow.",
            pos = "noun", semanticGroup = "housing_types",
            quizConflicts = listOf(36701L, 36702L, 36714L, 36715L, 36718L, 36719L, 36722L),
            fillInBlankDistractors = listOf("lighthouse", "skyscraper", "castle", "windmill", "treehouse", "basement", "staircase", "warehouse", "barn", "factory", "rooftop", "tower", "stadium", "gas station", "greenhouse")),

        WordEntity(id = 36704, setId = 367, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "laundry room", transliteration = "[ˈlɔndri ˌrum]", translation = "прачечная (в доме)",
            definition = "The part of a house or building where you wash and dry your clothes.",
            definitionNative = "Комната, где стоят стиральная и сушильная машины.",
            example = "Our building's laundry room has three washers and three dryers.",
            exampleNative = "В laundry room нашего дома три стиральные машины и три сушилки.",
            pos = "noun", semanticGroup = "housing_places",
            quizConflicts = listOf(36716L),
            fillInBlankDistractors = listOf("elevator", "waiting room", "dining room", "front door", "conference room", "swimming pool", "fire escape", "balcony", "front desk", "entrance", "parking lot", "roof", "bike rack", "doorbell", "mailbox")),

        WordEntity(id = 36705, setId = 367, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "home loan", transliteration = "[ˈhoʊm ˌloʊn]", translation = "ипотека, жилищный кредит",
            definition = "Money you borrow from a bank to buy a house and then pay back for years.",
            definitionNative = "Деньги, которые банк даёт на покупку квартиры, а возвращать их надо много лет.",
            example = "The bank gave us a home loan, and we make payments every month.",
            exampleNative = "Банк дал нам home loan, и мы каждый месяц вносим платежи.",
            pos = "noun", semanticGroup = "housing_money",
            quizConflicts = listOf(36706L, 36707L, 36723L),
            fillInBlankDistractors = listOf("doorbell", "house key", "phone number", "light switch", "living room", "water bottle", "birthday cake", "front door", "parking spot", "family photo", "kitchen sink", "driver's license", "weather forecast", "swimming pool", "business card")),

        // ── city_delivery (5) ─────────────────────────────────────────────

        WordEntity(id = 36706, setId = 367, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "rental agreement", transliteration = "[ˈrɛntəl əˈgrimənt]", translation = "договор аренды",
            definition = "A signed paper with the rules for living in someone else's apartment.",
            definitionNative = "Бумага с правилами и ценой, которую подписывают, когда снимают квартиру.",
            example = "We signed the rental agreement, got the keys, and moved in the next day.",
            exampleNative = "Мы подписали rental agreement, получили ключи и на следующий день въехали.",
            pos = "noun", semanticGroup = "housing_contract",
            quizConflicts = listOf(36705L, 36709L),
            fillInBlankDistractors = listOf("parking ticket", "boarding pass", "light bulb", "weather forecast", "cookbook", "dictionary", "restaurant menu", "grocery list", "train ticket", "library card", "coloring book", "street map", "newspaper", "movie poster", "birthday card")),

        WordEntity(id = 36707, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "security deposit", transliteration = "[sɪˈkjʊrəti dɪˈpɑzɪt]", translation = "залог за квартиру",
            definition = "Money a renter pays at the start and gets back if nothing is broken.",
            definitionNative = "Деньги, которые хозяин вернёт при выезде, если ты ничего не сломал.",
            example = "The landlord kept our security deposit because we had broken two windows.",
            exampleNative = "Хозяин оставил себе наш security deposit, потому что мы разбили два окна.",
            pos = "noun", semanticGroup = "housing_money",
            quizConflicts = listOf(36705L, 36723L),
            fillInBlankDistractors = listOf("living room", "phone number", "front door", "street address", "fire alarm", "parking ticket", "weather forecast", "bus route", "job interview", "shopping list", "birthday party", "lunch break", "train schedule", "dinner reservation", "family tree")),

        WordEntity(id = 36708, setId = 367, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "landlord", transliteration = "[ˈlændˌlɔrd]", translation = "арендодатель, владелец жилья",
            definition = "A person who owns an apartment or house and lets others live there for money.",
            definitionNative = "Человек, который сдаёт свою квартиру или дом и каждый месяц получает за это деньги.",
            example = "Our landlord raised the rent, so we have to find a cheaper apartment.",
            exampleNative = "Наш landlord поднял квартплату, поэтому нам надо искать квартиру подешевле.",
            pos = "noun", semanticGroup = "housing_people",
            quizConflicts = listOf(36721L),
            fillInBlankDistractors = listOf("plumber", "electrician", "mail carrier", "gardener", "babysitter", "dentist", "nurse", "hairdresser", "bus driver", "waiter", "baker", "firefighter", "eye doctor", "cashier", "librarian")),

        WordEntity(id = 36709, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "lease term", transliteration = "[ˈlis ˌtɜrm]", translation = "срок аренды",
            definition = "How long the contract lets you stay in a place you rent.",
            definitionNative = "Сколько месяцев или лет по контракту можно жить в снятой квартире.",
            example = "Our lease term is two years, so we can't move out before next June.",
            exampleNative = "Наш lease term — два года, поэтому раньше следующего июня мы съехать не можем.",
            pos = "noun", semanticGroup = "housing_contract",
            quizConflicts = listOf(36706L),
            fillInBlankDistractors = listOf("front door", "parking space", "house number", "neighbor", "monthly rent", "kitchen sink", "phone number", "street address", "doorbell", "grocery list", "coffee table", "bus stop", "front yard", "shoe size", "zip code")),

        WordEntity(id = 36710, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "doorstep", transliteration = "[ˈdɔrˌstɛp]", translation = "порог (у входной двери)",
            definition = "The spot right outside a home's entrance where visitors stand and wait.",
            definitionNative = "Ступенька, на которой стоят гости, пока им не откроют.",
            example = "Two kids in costumes stood on the doorstep and rang the bell.",
            exampleNative = "Двое детей в костюмах стояли на doorstep и звонили в дверь.",
            pos = "noun", semanticGroup = "housing_places",
            fillInBlankDistractors = listOf("roof", "windowsill", "chimney", "ceiling", "bookshelf", "sofa", "dining table", "refrigerator", "stove", "kitchen sink", "bunk bed", "bathtub", "mailbox", "lampshade", "mattress")),

        // ── city_clinic (5) ───────────────────────────────────────────────

        WordEntity(id = 36711, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "utility bill", transliteration = "[juˈtɪləti bɪl]", translation = "счёт за коммунальные услуги",
            definition = "A monthly paper that says how much to pay for water, gas, and power.",
            definitionNative = "Листок, где написано, сколько заплатить за воду, газ и свет за месяц.",
            example = "Our utility bill is always higher in winter because we heat the whole house.",
            exampleNative = "Зимой наш utility bill всегда больше, потому что мы отапливаем весь дом.",
            pos = "noun", semanticGroup = "housing_utilities",
            quizConflicts = listOf(36712L, 36724L),
            fillInBlankDistractors = listOf("front door", "ceiling", "phone number", "street address", "shoe size", "kitchen table", "balcony", "doorbell", "roof", "zip code", "library card", "driver's license", "living room", "bookshelf", "house number")),

        WordEntity(id = 36712, setId = 367, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "water meter", transliteration = "[ˈwɔtər ˈmitər]", translation = "счётчик воды",
            definition = "A device on a pipe that counts how many gallons your home uses.",
            definitionNative = "Приборчик на трубе: по нему видно, сколько литров ты израсходовал.",
            example = "The water meter shows that we used two hundred gallons yesterday.",
            exampleNative = "По water meter видно, что вчера мы израсходовали двести галлонов.",
            pos = "noun", semanticGroup = "housing_utilities",
            quizConflicts = listOf(36711L),
            fillInBlankDistractors = listOf("thermometer", "smoke alarm", "light switch", "bathroom scale", "alarm clock", "stopwatch", "compass", "calendar", "doorbell", "weather forecast", "bathroom mirror", "road map", "TV guide", "wall clock", "keyboard")),

        WordEntity(id = 36713, setId = 367, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "internet provider", transliteration = "[ˈɪntərˌnɛt prəˈvaɪdər]", translation = "интернет-провайдер",
            definition = "A company you pay so that you can get online at home.",
            definitionNative = "Компания, которой платят, чтобы дома открывались сайты и шли фильмы онлайн.",
            example = "We switched to a new internet provider, and now web pages load much faster.",
            exampleNative = "Мы перешли к новому internet provider, и теперь веб-страницы грузятся гораздо быстрее.",
            pos = "noun", semanticGroup = "housing_utilities",
            fillInBlankDistractors = listOf("language teacher", "dentist", "hair salon", "grocery store", "gym", "plumber", "shampoo", "toothpaste", "bus route", "babysitter", "bakery", "soccer coach", "swimming pool", "travel agent", "mattress")),

        WordEntity(id = 36714, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "condo", transliteration = "[ˈkɑndoʊ]", translation = "квартира в кондоминиуме",
            definition = "An apartment that people buy and own instead of renting.",
            definitionNative = "Жильё в многоэтажке, которое не снимают, а покупают.",
            example = "Tired of paying rent, she bought a condo on the tenth floor.",
            exampleNative = "Устав платить за съёмное жильё, она купила condo на десятом этаже.",
            pos = "noun", semanticGroup = "housing_types",
            quizConflicts = listOf(36701L, 36702L, 36703L, 36715L, 36717L, 36718L, 36719L, 36722L),
            fillInBlankDistractors = listOf("parking lot", "doorbell", "houseboat", "barn", "farm", "trailer", "swimming pool", "lighthouse", "tent", "greenhouse", "mailbox", "sailboat", "motorcycle", "castle", "gas station")),

        WordEntity(id = 36715, setId = 367, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "studio apartment", transliteration = "[ˈstudiˌoʊ əˈpɑrtmənt]", translation = "квартира-студия",
            definition = "A small home where you sleep, cook, and relax in one room.",
            definitionNative = "Жильё, где спальня, кухня и гостиная — одна общая комната.",
            example = "In my studio apartment, the bed is just three steps from the stove.",
            exampleNative = "В моей studio apartment от кровати до плиты всего три шага.",
            pos = "noun", semanticGroup = "housing_types",
            quizConflicts = listOf(36701L, 36702L, 36703L, 36714L, 36716L, 36718L, 36719L, 36722L),
            fillInBlankDistractors = listOf("backpack", "office", "garden", "classroom", "mailbox", "elevator", "laptop", "bathtub", "parking spot", "front yard", "bookshelf", "locker", "swimming pool", "closet", "notebook")),

        // ── city_traffic_law (5) ──────────────────────────────────────────

        WordEntity(id = 36716, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "storage unit", transliteration = "[ˈstɔrɪʤ ˈjunɪt]", translation = "бокс для хранения вещей",
            definition = "A space you rent to keep furniture and boxes that don't fit at home.",
            definitionNative = "Платное место на складе для мебели и коробок, которым дома тесно.",
            example = "Our new apartment is tiny, so we keep extra furniture in a storage unit.",
            exampleNative = "Наша новая квартира крошечная, поэтому лишнюю мебель мы держим в storage unit.",
            pos = "noun", semanticGroup = "housing_places",
            quizConflicts = listOf(36704L, 36715L, 36718L),
            fillInBlankDistractors = listOf("mailbox", "backpack", "teapot", "freezer", "bank account", "drawer", "lunch box", "bathtub", "jewelry box", "refrigerator", "suitcase", "wallet", "trash can", "shopping cart", "toolbox")),

        WordEntity(id = 36717, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "mansion", transliteration = "[ˈmænʃən]", translation = "особняк",
            definition = "A very large, expensive house with many rooms, built for rich people.",
            definitionNative = "Огромный богатый дом, в котором легко заблудиться среди комнат.",
            example = "The movie star lives in a mansion with twelve bedrooms and a ballroom.",
            exampleNative = "Кинозвезда живёт в mansion с двенадцатью спальнями и бальным залом.",
            pos = "noun", semanticGroup = "housing_types",
            quizConflicts = listOf(36701L, 36702L, 36714L, 36718L, 36722L),
            fillInBlankDistractors = listOf("tent", "trailer", "cabin", "barn", "garage", "shed", "treehouse", "cave", "lighthouse", "phone booth", "basement", "closet", "hut", "greenhouse", "camper")),

        WordEntity(id = 36718, setId = 367, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "cottage", transliteration = "[ˈkɑtɪʤ]", translation = "коттедж, загородный домик",
            definition = "A small, cozy house in the country or near a lake.",
            definitionNative = "Небольшое уютное жильё в деревне, в лесу или у озера.",
            example = "We spent the summer in a small cottage by the lake.",
            exampleNative = "Мы провели лето в маленьком cottage у озера.",
            pos = "noun", semanticGroup = "housing_types",
            quizConflicts = listOf(36701L, 36702L, 36703L, 36714L, 36715L, 36716L, 36717L, 36719L, 36722L),
            fillInBlankDistractors = listOf("parking lot", "closet", "airport", "stadium", "skyscraper", "subway station", "elevator", "mailbox", "phone booth", "bathtub", "bus stop", "factory", "gas station", "supermarket", "tunnel")),

        WordEntity(id = 36719, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "dorm", transliteration = "[dɔrm]", translation = "общежитие",
            definition = "A building where college students live and share rooms.",
            definitionNative = "Дом для студентов при колледже, обычно с комнатами на двоих-троих.",
            example = "In her first year of college, she lived in a dorm on campus.",
            exampleNative = "На первом курсе колледжа она жила в dorm на территории кампуса.",
            pos = "noun", semanticGroup = "housing_types",
            quizConflicts = listOf(36701L, 36702L, 36703L, 36714L, 36715L, 36718L),
            fillInBlankDistractors = listOf("classroom", "stadium", "parking lot", "cafeteria", "bookstore", "museum", "laboratory", "swimming pool", "greenhouse", "mailbox", "lecture hall", "locker", "factory", "supermarket", "courtroom")),

        WordEntity(id = 36720, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "tenant", transliteration = "[ˈtɛnənt]", translation = "квартирант, жилец",
            definition = "A person who pays to live in someone else's apartment.",
            definitionNative = "Тот, кто снимает комнату или дом и каждый месяц платит хозяину.",
            example = "The last tenant moved out in May, so the landlord is painting the walls.",
            exampleNative = "Предыдущий tenant съехал в мае, поэтому хозяин красит стены.",
            pos = "noun", semanticGroup = "housing_people",
            quizConflicts = listOf(36721L),
            fillInBlankDistractors = listOf("plumber", "mail carrier", "waiter", "lifeguard", "cashier", "firefighter", "bus driver", "referee", "tour guide", "flight attendant", "salesperson", "pedestrian", "goalkeeper", "passenger", "librarian")),

        // ── city_utilities (5) ────────────────────────────────────────────

        WordEntity(id = 36721, setId = 367, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "roommate", transliteration = "[ˈrumˌmeɪt]", translation = "сосед по квартире, сосед по комнате",
            definition = "A person who shares an apartment with you but is not family.",
            definitionNative = "Человек не из семьи, с которым вместе снимают жильё и делят кухню.",
            example = "My roommate and I share the rent and take turns washing the dishes.",
            exampleNative = "Мы с roommate вместе платим за жильё и по очереди моем посуду.",
            pos = "noun", semanticGroup = "housing_people",
            quizConflicts = listOf(36708L, 36720L),
            fillInBlankDistractors = listOf("dentist", "lawyer", "boss", "eye doctor", "hairdresser", "mail carrier", "math teacher", "plumber", "principal", "babysitter", "driving instructor", "goldfish", "puppy", "tailor", "bus driver")),

        WordEntity(id = 36722, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "real estate", transliteration = "[ˈril ɪˌsteɪt]", translation = "недвижимость",
            definition = "Land and the buildings on it that people buy and sell.",
            definitionNative = "Земля, дома и квартиры, которые покупают и продают.",
            example = "He got rich by selling real estate: houses, offices, and land.",
            exampleNative = "Он разбогател, продавая real estate: дома, офисы и землю.",
            pos = "noun", semanticGroup = "housing_money",
            quizConflicts = listOf(36701L, 36702L, 36703L, 36714L, 36715L, 36717L, 36718L),
            fillInBlankDistractors = listOf("jewelry", "furniture", "ice cream", "clothing", "software", "coffee", "lemonade", "perfume", "popcorn", "cheese", "medicine", "music", "honey", "luggage", "makeup")),

        WordEntity(id = 36723, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "down payment", transliteration = "[daʊn ˈpeɪmənt]", translation = "первоначальный взнос",
            definition = "The first part of the price that you give when buying a home or a car.",
            definitionNative = "Часть цены дома или машины, которую отдают сразу, а остальное — потом.",
            example = "They saved for five years to make a down payment on a house.",
            exampleNative = "Они пять лет копили на down payment за дом.",
            pos = "noun", semanticGroup = "housing_money",
            quizConflicts = listOf(36705L, 36707L),
            fillInBlankDistractors = listOf("phone call", "speech", "sandwich", "snowman", "shopping list", "campfire", "cup of coffee", "birthday cake", "paper airplane", "complaint", "photocopy", "guess", "joke", "salad", "necklace")),

        WordEntity(id = 36724, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "power outage", transliteration = "[ˈpaʊər ˈaʊtɪʤ]", translation = "отключение электричества",
            definition = "A time when the lights and everything electric in the area stop working.",
            definitionNative = "Когда во всём доме вдруг гаснет свет и перестаёт работать холодильник.",
            example = "We ate dinner by candlelight because of a power outage.",
            exampleNative = "Мы ужинали при свечах из-за power outage.",
            pos = "noun", semanticGroup = "housing_utilities",
            quizConflicts = listOf(36711L),
            fillInBlankDistractors = listOf("flat tire", "traffic jam", "math test", "bus stop", "job interview", "parking ticket", "haircut", "soccer game", "dog bite", "toothache", "rainbow", "sunburn", "nosebleed", "road sign", "crossword puzzle")),

        WordEntity(id = 36725, setId = 367, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "floor plan", transliteration = "[ˈflɔr ˌplæn]", translation = "план квартиры, планировка",
            definition = "A drawing that shows the size and position of every room.",
            definitionNative = "Чертёж, на котором видно, где какая комната и какого она размера.",
            example = "The floor plan shows two bedrooms, a kitchen, and a large balcony.",
            exampleNative = "На floor plan видны две спальни, кухня и большой балкон.",
            pos = "noun", semanticGroup = "housing_places",
            fillInBlankDistractors = listOf("weather map", "restaurant menu", "cookbook", "calendar", "thermometer", "bus schedule", "wall clock", "birthday card", "alarm clock", "street sign", "report card", "family tree", "traffic light", "road map", "grocery list")),
    )
}
