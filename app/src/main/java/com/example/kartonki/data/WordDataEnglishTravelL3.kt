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
            description = "Углублённая лексика путешествий: бронирование, особенности маршрутов, опыт путешественника",
            languagePair = "en-ru",
            topic = "Путешествия", level = 3),
    )

    val words: List<WordEntity> = listOf(

        // ── travel_planning (5) ───────────────────────────────────────────

        WordEntity(id = 33501, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "booking", transliteration = "[ˈbʊkɪŋ]", translation = "бронь / запись на услугу",
            definition = "An arrangement made in advance for a hotel room, table or seat.",
            definitionNative = "Заранее оформленная договорённость на номер, столик или место.",
            example = "Good evening, I have a booking for a double room under the name Brown.",
            exampleNative = "Добрый вечер, у меня booking на двухместный номер на имя Браун.",
            pos = "noun", semanticGroup = "travel_planning", fillInBlankExclusions = listOf(33505L, 33515L),
            fillInBlankDistractors = listOf("passport", "visa", "suitcase", "backpack", "map", "timetable", "guidebook", "brochure", "flight", "souvenir", "postcard", "camera", "menu", "recipe", "diary", "uniform", "platform", "guide"),
            quizConflicts = listOf(33516L, 33508L, 33518L)),

        WordEntity(id = 33502, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "round-trip", transliteration = "[ˌraʊnd ˈtrɪp]", translation = "туда-обратно (билет / поездка)",
            definition = "Covering both parts of a journey — to a place and back home again.",
            definitionNative = "Такой, по которому доберёшься до нужного места и вернёшься домой.",
            example = "A round-trip ticket covers both the flight to Rome and the flight home.",
            exampleNative = "Билет round-trip включает и перелёт в Рим, и перелёт домой.",
            pos = "adjective", semanticGroup = "travel_planning",
            fillInBlankDistractors = listOf("one-way", "train", "bus", "tram", "metro", "parking", "cancelled", "fake", "torn", "lottery", "cinema", "theatre", "concert", "museum", "raffle", "football", "zoo"),
            quizConflicts = listOf(33514L, 33503L)),

        WordEntity(id = 33503, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "one-way", transliteration = "[ˌwʌn ˈweɪ]", translation = "в одну сторону (билет / маршрут)",
            definition = "Going only to a place, with no return part included in the ticket.",
            definitionNative = "Такой, по которому доедешь до нужного места, но не вернёшься домой.",
            example = "She moved to Canada for good, so she only needed a one-way ticket.",
            exampleNative = "Она переехала в Канаду навсегда, поэтому ей был нужен только билет one-way.",
            pos = "adjective", semanticGroup = "travel_planning", fillInBlankExclusions = listOf(33502L),
            fillInBlankDistractors = listOf("return", "round-trip", "two-way", "season", "monthly", "weekly", "weekend", "parking", "museum", "lottery", "cinema", "theatre", "concert", "raffle", "football", "zoo", "library", "circus"),
            quizConflicts = listOf(33502L)),

        WordEntity(id = 33504, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "off-season", transliteration = "[ˌɔf ˈsizən]", translation = "низкий сезон (мало туристов)",
            definition = "The quiet time of year when few tourists come — prices and crowds drop.",
            definitionNative = "Месяцы, когда на курорте почти нет гостей, а номера дешевле.",
            example = "Beach hotels are cheap and half empty during the off-season.",
            exampleNative = "Пляжные отели дёшевы и полупусты в off-season.",
            pos = "noun", semanticGroup = "travel_planning", fillInBlankExclusions = listOf(33501L, 33505L),
            quizConflicts = listOf(33505L),
            fillInBlankDistractors = listOf("peak season", "high season", "school holidays", "summer holidays", "festival", "carnival", "rush hour", "flight", "boarding", "journey", "sunrise", "sunset", "parade", "concert", "fireworks", "film festival", "lunch break")),

        WordEntity(id = 33505, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "peak season", transliteration = "[pik ˈsizən]", translation = "высокий сезон (наплыв туристов)",
            definition = "The busy time when crowds arrive and prices rise — usually summer or holidays.",
            definitionNative = "Самые шумные месяцы на курорте: везде толпы, а номера дороже обычного.",
            example = "Prices double during the peak season, when thousands of people come to the beach.",
            exampleNative = "Цены удваиваются в peak season, когда тысячи людей приезжают на пляж.",
            pos = "noun", semanticGroup = "travel_planning", fillInBlankExclusions = listOf(33501L, 33504L),
            fillInBlankDistractors = listOf("off-season", "low season", "rainy season", "storm", "snowstorm", "rush hour", "flight", "takeoff", "landing", "journey", "boarding", "night shift", "power cut", "safety briefing", "breakfast", "strike", "lunch break"),
            quizConflicts = listOf(33504L)),

        // ── travel_documents (5) ──────────────────────────────────────────

        WordEntity(id = 33506, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "declaration", transliteration = "[ˌdɛkləˈreɪʃən]", translation = "декларация (таможенная)",
            definition = "A written list of items you carry — shown to officers at the border.",
            definitionNative = "Письменный перечень провозимых вещей — показывают офицеру на границе.",
            example = "He signed a declaration for customs, listing the gold watch in his suitcase.",
            exampleNative = "Он подписал для таможни declaration, указав золотые часы в своём чемодане.",
            pos = "noun", semanticGroup = "travel_documents", fillInBlankExclusions = listOf(33507L, 33508L, 33509L, 33510L),
            fillInBlankDistractors = listOf("boarding pass", "visa", "ticket", "luggage tag", "map", "timetable", "guidebook", "brochure", "postcard", "permit", "contract", "cheque", "petition", "menu", "diary", "lease", "painting", "travel guide"),
            quizConflicts = listOf(33508L, 33509L)),

        WordEntity(id = 33507, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "consulate", transliteration = "[ˈkɑnsələt]", translation = "консульство",
            definition = "A foreign country's office abroad that helps its citizens with papers.",
            definitionNative = "Зарубежное представительство страны, помогающее своим гражданам с документами.",
            example = "The British consulate in Tokyo gave him a new passport after the theft.",
            exampleNative = "После кражи британское consulate в Токио выдало ему новый паспорт.",
            pos = "noun", semanticGroup = "travel_documents", fillInBlankExclusions = listOf(33506L, 33508L, 33509L, 33510L),
            fillInBlankDistractors = listOf("travel agency", "airline", "youth hostel", "hotel", "museum", "post office", "bank", "hospital", "library", "school", "restaurant", "theatre", "orchestra", "newspaper", "bakery", "cinema", "pharmacy", "pub")),

        WordEntity(id = 33508, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "travel insurance", transliteration = "[ˈtrævəl ɪnˈʃʊrəns]", translation = "страховка для путешествий",
            definition = "A paid plan that covers medical bills or lost bags during a trip abroad.",
            definitionNative = "Оплаченный полис, покрывающий медицину или утерю сумок в зарубежной поездке.",
            example = "The airline lost our bags, but our travel insurance covered the cost.",
            exampleNative = "Авиакомпания потеряла наши сумки, но travel insurance покрыла расходы.",
            pos = "noun", semanticGroup = "travel_documents", fillInBlankExclusions = listOf(33506L, 33507L, 33509L, 33510L),
            fillInBlankDistractors = listOf("boarding pass", "hotel booking", "flight ticket", "tour guide", "passport", "visa", "itinerary", "guidebook", "hand luggage", "suitcase", "train ticket", "city map", "travel diary", "sleeping bag", "backpack", "room key", "postcard", "phone charger"),
            quizConflicts = listOf(33509L, 33506L, 33501L)),

        WordEntity(id = 33509, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "landing card", transliteration = "[ˈlændɪŋ kɑrd]", translation = "миграционная карта (на прилёте)",
            definition = "A small form a foreign visitor fills in before passing through immigration.",
            definitionNative = "Небольшой бланк, который иностранный гость заполняет перед пограничным контролем.",
            example = "The flight attendant gave us a landing card to fill in for passport control.",
            exampleNative = "Бортпроводница дала нам landing card, чтобы заполнить её для паспортного контроля.",
            pos = "noun", semanticGroup = "travel_documents", fillInBlankExclusions = listOf(33506L, 33507L, 33508L, 33510L),
            fillInBlankDistractors = listOf("boarding pass", "visa", "ticket", "luggage tag", "guidebook", "city map", "timetable", "credit card", "library card", "birthday card", "postcard", "crossword", "menu", "travel magazine", "cheque", "room key", "receipt", "blanket"),
            quizConflicts = listOf(33506L, 33508L)),

        WordEntity(id = 33510, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "roaming", transliteration = "[ˈroʊmɪŋ]", translation = "роуминг (мобильная связь за границей)",
            definition = "Using your phone on a foreign network — extra charges often apply.",
            definitionNative = "Использование телефона в чужой сети — обычно с дополнительной платой.",
            example = "He got a huge phone bill in Egypt because he forgot to turn off roaming.",
            exampleNative = "Он получил в Египте огромный счёт за телефон, потому что забыл отключить roaming.",
            pos = "noun", semanticGroup = "travel_documents", fillInBlankExclusions = listOf(33506L, 33507L, 33508L, 33509L),
            fillInBlankDistractors = listOf("Bluetooth", "flight mode", "silent mode", "night mode", "dark mode", "vibration", "autocorrect", "predictive text", "spellcheck", "autosave", "subtitles", "music", "heating", "lighting", "electricity", "gas", "hot water", "air conditioning")),

        // ── travel_routes (5) ─────────────────────────────────────────────

        WordEntity(id = 33511, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "bypass", transliteration = "[ˈbaɪˌpæs]", translation = "объездная дорога / путь в обход города",
            definition = "A road that lets traffic go around a town instead of through it.",
            definitionNative = "Шоссе вокруг населённого пункта, чтобы машины не шли через центр.",
            example = "Since the new bypass opened, lorries no longer drive through the town centre.",
            exampleNative = "С тех пор как открылась новая bypass, грузовики больше не ездят через центр города.",
            pos = "noun", semanticGroup = "travel_routes", fillInBlankExclusions = listOf(33512L, 33513L, 33514L, 33515L),
            quizConflicts = listOf(33512L),
            fillInBlankDistractors = listOf("roundabout", "petrol station", "bus stop", "footpath", "cycle lane", "service station", "zebra crossing", "pavement", "airport", "youth hostel", "supermarket", "museum", "bakery", "hotel", "playground", "cinema")),

        WordEntity(id = 33512, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "shortcut", transliteration = "[ˈʃɔrtˌkʌt]", translation = "короткий путь",
            definition = "A quicker way that saves time — through a back street or hidden path.",
            definitionNative = "Тропа или переулок, по которым доберёшься быстрее обычного.",
            example = "There is a shortcut through the forest that saves half an hour.",
            exampleNative = "Через лес есть shortcut, который экономит полчаса.",
            pos = "noun", semanticGroup = "travel_routes", fillInBlankExclusions = listOf(33511L, 33514L, 33515L),
            fillInBlankDistractors = listOf("diversion", "long hike", "guided tour", "nature walk", "horse ride", "pilgrimage", "river", "stream", "fence", "marathon", "race", "treasure hunt", "parade", "procession", "queue", "picnic", "power line"),
            quizConflicts = listOf(33511L)),

        WordEntity(id = 33513, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "expedition", transliteration = "[ˌɛkspəˈdɪʃən]", translation = "экспедиция (организованный поход)",
            definition = "An organised trip to a far or wild place for research, climbing or exploring.",
            definitionNative = "Большая поездка группы в дальние края — ради науки, восхождения или открытий.",
            example = "The scientists spent two years preparing their expedition to the South Pole.",
            exampleNative = "Учёные два года готовили свою expedition к Южному полюсу.",
            pos = "noun", semanticGroup = "travel_routes", fillInBlankExclusions = listOf(33511L, 33512L, 33514L, 33515L),
            fillInBlankDistractors = listOf("day trip", "school trip", "package tour", "city break", "honeymoon", "shopping trip", "sightseeing tour", "road trip", "bike ride", "bus ride", "taxi ride", "picnic", "commute", "stroll", "weekend", "visa", "ticket", "postcard"),
            quizConflicts = listOf(33514L, 33515L, 33524L)),

        WordEntity(id = 33514, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "voyage", transliteration = "[ˈvɔɪɪʤ]", translation = "плавание / долгое морское путешествие",
            definition = "A long trip by ship or sea — across oceans or between distant ports.",
            definitionNative = "Рейс на корабле, который длится много дней, — например, через океан.",
            example = "The ship finally reached port after a three-month voyage across the ocean.",
            exampleNative = "Корабль наконец добрался до порта после трёхмесячного voyage через океан.",
            pos = "noun", semanticGroup = "travel_routes", fillInBlankExclusions = listOf(33511L, 33512L, 33513L, 33515L),
            quizConflicts = listOf(33513L, 33515L, 33502L),
            fillInBlankDistractors = listOf("flight", "hike", "drive", "walk", "train ride", "road trip", "bike ride", "bus tour", "camping trip", "ski trip", "safari", "commute", "stroll", "layover", "climb", "marathon", "picnic")),

        WordEntity(id = 33515, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "getaway", transliteration = "[ˈɡɛtəˌweɪ]", translation = "вылазка / короткий отдых",
            definition = "A short break from daily life — like a weekend by the sea or in the hills.",
            definitionNative = "Пара дней вдали от рутины — например, выходные у моря или в горах.",
            example = "They booked a romantic weekend getaway for two in a cottage by the sea.",
            exampleNative = "Они забронировали романтический getaway на выходные для двоих в домике у моря.",
            pos = "noun", semanticGroup = "travel_routes", fillInBlankExclusions = listOf(33511L, 33512L, 33513L, 33514L),
            quizConflicts = listOf(33513L, 33514L),
            fillInBlankDistractors = listOf("commute", "conference", "layover", "delay", "departure", "timetable", "guidebook", "visa", "job", "shift", "meeting", "exam", "seminar", "newspaper", "lecture", "delivery", "interview")),

        // ── travel_accommodation (5) ──────────────────────────────────────

        WordEntity(id = 33516, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "lodging", transliteration = "[ˈlɑʤɪŋ]", translation = "ночлег / временное жильё",
            definition = "A temporary place to sleep during a trip — could be a room or a cabin.",
            definitionNative = "Место, где спят в поездке — комната, избушка или койка в хостеле.",
            example = "The farmer gave the tired hikers supper and free lodging for the night.",
            exampleNative = "Фермер дал уставшим туристам ужин и бесплатный lodging на ночь.",
            pos = "noun", semanticGroup = "travel_accommodation", fillInBlankExclusions = listOf(33517L, 33518L),
            fillInBlankDistractors = listOf("luggage", "insurance", "sightseeing", "scenery", "roaming", "petrol", "fuel", "currency", "postage", "traffic", "jewellery", "furniture", "advertising", "homework", "fishing", "tuition", "laundry", "photography"),
            quizConflicts = listOf(33520L, 33517L, 33501L, 33518L)),

        WordEntity(id = 33517, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "guesthouse", transliteration = "[ˈɡɛstˌhaʊs]", translation = "пансион / небольшой семейный отель",
            definition = "A small private home where the owner rents out rooms to visitors.",
            definitionNative = "Маленький частный дом, где хозяин сдаёт комнаты приезжим.",
            example = "We booked a double room at a small guesthouse, and the owner cooked our breakfast.",
            exampleNative = "Мы забронировали двухместный номер в маленьком guesthouse, и хозяйка готовила нам завтрак.",
            pos = "noun", semanticGroup = "travel_accommodation", fillInBlankExclusions = listOf(33516L, 33518L),
            fillInBlankDistractors = listOf("campsite", "travel agency", "souvenir shop", "cruise ship", "car park", "petrol station", "taxi company", "airline", "museum", "cinema", "garage", "pharmacy", "library", "theatre", "bookshop", "gym", "laundrette", "bakery"),
            quizConflicts = listOf(33520L, 33516L)),

        WordEntity(id = 33518, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "upgrade", transliteration = "[ˈʌpˌɡreɪd]", translation = "повышение класса (номера, билета)",
            definition = "A move to a better room or seat than the one you paid for.",
            definitionNative = "Перевод в комнату или кресло получше, чем те, что оплачены.",
            example = "The standard rooms were full, so we got a free upgrade to a suite.",
            exampleNative = "Обычные номера закончились, и мы получили бесплатный upgrade до люкса.",
            pos = "noun", semanticGroup = "travel_accommodation", fillInBlankExclusions = listOf(33516L, 33517L),
            fillInBlankDistractors = listOf("breakfast", "refund", "discount", "map", "shuttle", "taxi", "tour", "flight", "visa", "boarding pass", "guidebook", "parking space", "souvenir", "towel", "drink", "meal", "delivery", "receipt"),
            quizConflicts = listOf(33516L, 33501L, 33519L)),

        WordEntity(id = 33519, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "all-inclusive", transliteration = "[ˌɔl ɪnˈklusɪv]", translation = "всё включено (тип отдыха)",
            definition = "With meals, drinks and activities already covered by the price of the holiday.",
            definitionNative = "Такой, где еда, напитки и развлечения уже входят в цену путёвки.",
            example = "Our holiday was all-inclusive, so we never paid for meals or drinks.",
            exampleNative = "Наш отдых был all-inclusive, поэтому мы ни разу не платили за еду и напитки.",
            pos = "adjective", semanticGroup = "travel_accommodation", fillInBlankExclusions = listOf(33520L, 33521L),
            fillInBlankDistractors = listOf("self-catering", "expensive", "scenic", "romantic", "educational", "unforgettable", "exhausting", "disappointing", "stressful", "boring", "short", "rainy", "terrible", "lonely", "cold", "noisy", "dangerous", "sunny"),
            quizConflicts = listOf(33520L, 33518L)),

        WordEntity(id = 33520, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "self-catering", transliteration = "[ˌsɛlf ˈkeɪtərɪŋ]", translation = "с самостоятельной готовкой (без питания от отеля)",
            definition = "With a kitchen where guests cook their own meals instead of being served.",
            definitionNative = "Такой, где есть кухня, а завтраков и ужинов от хозяев нет.",
            example = "The cottage is self-catering, so bring some food and cook in the kitchen.",
            exampleNative = "Коттедж self-catering, поэтому привезите продукты и готовьте на кухне.",
            pos = "adjective", semanticGroup = "travel_accommodation",
            quizConflicts = listOf(33516L, 33517L, 33519L),
            fillInBlankDistractors = listOf("all-inclusive", "luxurious", "romantic", "air-conditioned", "child-friendly", "cosy", "scenic", "noisy", "haunted", "old-fashioned", "draughty", "sunny", "crowded", "peaceful", "dusty", "well-lit")),

        // ── travel_experience (5) ─────────────────────────────────────────

        WordEntity(id = 33521, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "scenic", transliteration = "[ˈsinɪk]", translation = "живописный (вид, маршрут)",
            definition = "Showing wide, beautiful views — usually mountains, lakes or coastline.",
            definitionNative = "Такой, где открываются красивые просторы — горы, озёра или берег моря.",
            example = "The train ride is very scenic: you see lakes, waterfalls and snowy mountains.",
            exampleNative = "Поездка на поезде очень scenic: видишь озёра, водопады и снежные горы.",
            pos = "adjective", semanticGroup = "travel_experience", fillInBlankExclusions = listOf(33522L, 33523L),
            fillInBlankDistractors = listOf("dull", "boring", "ugly", "gloomy", "ordinary", "crowded", "bumpy", "cramped", "uncomfortable", "noisy", "cheap", "stuffy", "late", "dusty", "short", "modern", "punctual", "tiring", "dirty", "expensive"),
            quizConflicts = listOf(33522L, 33523L)),

        WordEntity(id = 33522, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "breathtaking", transliteration = "[ˈbrɛθˌteɪkɪŋ]", translation = "захватывающий дух (вид, пейзаж)",
            definition = "So beautiful or huge that you forget to draw air for a moment.",
            definitionNative = "Настолько красивый или огромный, что на миг замираешь от восторга.",
            example = "The view from the top was so breathtaking that nobody could say a word.",
            exampleNative = "Вид с вершины был таким breathtaking, что никто не мог вымолвить ни слова.",
            pos = "adjective", semanticGroup = "travel_experience", fillInBlankExclusions = listOf(33521L, 33523L),
            quizConflicts = listOf(33521L, 33523L),
            fillInBlankDistractors = listOf("ordinary", "dull", "boring", "average", "plain", "foggy", "familiar", "forgettable", "unremarkable", "typical", "common", "modest", "simple", "practical", "crowded", "noisy", "cheap")),

        WordEntity(id = 33523, setId = 335, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "memorable", transliteration = "[ˈmɛmərəbəl]", translation = "запоминающийся / незабываемый",
            definition = "Worth keeping in mind for years — leaves a strong feeling behind.",
            definitionNative = "Такой, о котором будешь рассказывать ещё много лет.",
            example = "It was our most memorable trip: we still talk about it twenty years later.",
            exampleNative = "Это была наша самая memorable поездка: мы и двадцать лет спустя говорим о ней.",
            pos = "adjective", semanticGroup = "travel_experience", fillInBlankExclusions = listOf(33521L, 33522L),
            quizConflicts = listOf(33521L, 33522L),
            fillInBlankDistractors = listOf("boring", "ordinary", "forgettable", "typical", "uneventful", "routine", "predictable", "unremarkable", "tedious", "monotonous", "modest", "recent", "regular", "normal", "basic", "practical", "usual")),

        WordEntity(id = 33524, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "trekker", transliteration = "[ˈtrɛkər]", translation = "участник дальнего пешего похода",
            definition = "A person on a long, hard journey on foot through wild country.",
            definitionNative = "Тот, кто неделями идёт с рюкзаком по горам и диким местам.",
            example = "An experienced trekker walks up to thirty kilometres a day with a heavy rucksack.",
            exampleNative = "Опытный trekker проходит до тридцати километров в день с тяжёлым рюкзаком.",
            pos = "noun", semanticGroup = "travel_experience", fillInBlankExclusions = listOf(33525L),
            fillInBlankDistractors = listOf("cyclist", "motorist", "biker", "skier", "pilot", "sailor", "surfer", "diver", "commuter", "cruise passenger", "flight attendant", "lorry driver", "coach driver", "bus driver", "chauffeur", "helicopter pilot", "jockey", "receptionist"),
            quizConflicts = listOf(33513L, 33525L)),

        WordEntity(id = 33525, setId = 335, languagePair = "en-ru", rarity = "RARE",
            original = "nomad", transliteration = "[ˈnoʊˌmæd]", translation = "кочевник / странник без постоянного дома",
            definition = "A person who lives moving from place to place — no fixed home anywhere.",
            definitionNative = "Тот, кто всё время переезжает и нигде не живёт подолгу.",
            example = "A nomad never stays anywhere for long: he moves on with his tent and animals.",
            exampleNative = "Подолгу nomad нигде не остаётся: он переезжает дальше со своим шатром и животными.",
            pos = "noun", semanticGroup = "travel_experience", fillInBlankExclusions = listOf(33524L),
            fillInBlankDistractors = listOf("villager", "farmer", "settler", "peasant", "hermit", "monk", "homeowner", "landlord", "citizen", "teacher", "gardener", "shopkeeper", "baker", "tailor", "miller", "blacksmith", "librarian", "receptionist"),
            quizConflicts = listOf(33524L)),
    )
}
