package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — «Городская жизнь и услуги», level 2 (продвинутый базовый).
 *
 * Set 366: терминалы, посылки, рецепты, билеты, парковка — бытовые услуги
 * в городской среде. Дополняет L1 (set 365), даёт продвинутую лексику для
 * самостоятельного решения городских задач.
 *
 * Распределение редкости: 13 UNCOMMON + 12 RARE — два смежных уровня шкалы.
 *
 * SemanticGroups (5 × 5):
 *   city_money          — банкомат, снятие, пополнение, номер счёта, обменник
 *   city_post           — трекинг, окно доставки, наклейка возврата, ПВЗ, отправка
 *   city_pharmacy       — обезболивающее, без рецепта, капли, повтор, листок
 *   city_transport_pay  — проездной, разовый, месячный, штраф, сезонный
 *   city_parking        — паркомат, разрешение, штраф-талон, платная, эвакуатор
 *
 * Не пересекается с L1 (365), Финансы (343/251/214/61), Шоппинг (364/...),
 * Транспорт (228/229) — дубли проверены grep по `original`.
 *
 * isFillInBlankSafe = false для всех 25 слов: тематически близкие соседи
 * по подгруппе создают неоднозначные пропуски (paid parking ↔ parking permit,
 * tracking number ↔ delivery slot и т.д.).
 *
 * Word IDs: 36601..36625 (setId × 100 + position).
 */
object WordDataEnglishCityLifeL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 366,
            languagePair = "en-ru",
            orderIndex = 366,
            name = "Городская жизнь и услуги",
            description = "Продвинутый базовый: терминалы, посылки, рецепты, билеты, парковка",
            topic = "Городская жизнь и услуги",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── city_money (5) ────────────────────────────────────────────────

        WordEntity(id = 36601, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "cashpoint", transliteration = "[ˈkæʃˌpɔɪnt]", translation = "банкомат",
            definition = "A machine in a wall that gives you money when you put in your card.",
            definitionNative = "Машина в стене на улице, которая по карте выдаёт наличные с твоего счёта.",
            example = "I forgot my PIN, so the cashpoint wouldn't give me any money.",
            exampleNative = "Я забыл ПИН-код, поэтому cashpoint не выдал мне денег.",
            pos = "noun", semanticGroup = "city_money", fillInBlankExclusions = listOf(36602L, 36603L, 36604L, 36605L),
            fillInBlankDistractors = listOf("postbox", "cheque", "receipt", "turnstile", "letterbox", "ticket barrier", "invoice", "wallet", "doorbell", "lift", "printer", "timetable", "chequebook", "envelope", "street lamp", "coin", "bus stop")),

        WordEntity(id = 36602, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "withdrawal", transliteration = "[wɪðˈdrɔːəl]", translation = "снятие наличных",
            definition = "Taking your own cash out of a bank account.",
            definitionNative = "Получение собственных денег со счёта в банке.",
            example = "I needed cash for the holiday, so I made a withdrawal from my savings account.",
            exampleNative = "Мне нужны были наличные на отпуск, поэтому я сделал withdrawal со своего сберегательного счёта.",
            pos = "noun", semanticGroup = "city_money", fillInBlankExclusions = listOf(36601L, 36603L, 36604L, 36605L, 36614L),
            fillInBlankDistractors = listOf("delivery", "booking", "reservation", "complaint", "signature", "receipt", "phone call", "bank statement", "recommendation", "prediction", "recording", "mistake", "speech", "sandwich", "promise", "journey", "discovery", "sculpture")),

        WordEntity(id = 36603, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "top-up", transliteration = "[ˈtɒp ʌp]", translation = "пополнение (карты, счёта)",
            definition = "Adding more money or credit to a card or phone.",
            definitionNative = "Добавление денег на телефон, когда они почти закончились.",
            example = "My phone needs a top-up because I only have twenty pence left on it.",
            exampleNative = "Моему телефону нужно top-up, потому что на нём осталось всего двадцать пенсов.",
            pos = "noun", semanticGroup = "city_money", fillInBlankExclusions = listOf(36601L, 36602L, 36604L, 36605L, 36614L),
            fillInBlankDistractors = listOf("stamp", "receipt", "signature", "ticket", "parcel", "boarding pass", "prescription", "passport", "leaflet", "haircut", "vaccine", "bandage", "plumber", "landlord", "timetable", "mortgage", "postcard", "windscreen"),
            quizConflicts = listOf(36614L)),

        WordEntity(id = 36604, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "account number", transliteration = "[əˈkaʊnt ˈnʌmbər]", translation = "номер счёта",
            definition = "A row of digits that tells the bank which customer's money it is.",
            definitionNative = "Длинный ряд цифр, по которому банк находит твои деньги.",
            example = "Give me your account number, and I'll transfer the money to your bank today.",
            exampleNative = "Дай мне свой account number, и я сегодня переведу деньги в твой банк.",
            pos = "noun", semanticGroup = "city_money", fillInBlankExclusions = listOf(36601L, 36602L, 36603L, 36605L, 36606L),
            fillInBlankDistractors = listOf("tracking number", "travel pass", "parking permit", "season ticket", "boarding pass", "library card", "flight number", "seat number", "room number", "parking ticket", "lottery ticket", "return label", "shoe size", "shopping list", "house key", "blood type", "lunch box", "umbrella"),
            quizConflicts = listOf(36606L)),

        WordEntity(id = 36605, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "bureau de change", transliteration = "[ˌbjʊˈroʊ də ˈʃɑnʒ]", translation = "обменный пункт",
            definition = "A small shop where travellers swap one country's money for another's.",
            definitionNative = "Место, где путешественник отдаёт рубли, а получает доллары или евро.",
            example = "We swapped our pounds for euros at a bureau de change near the airport.",
            exampleNative = "Мы обменяли фунты на евро в bureau de change рядом с аэропортом.",
            pos = "noun", semanticGroup = "city_money", fillInBlankExclusions = listOf(36601L, 36602L, 36603L, 36604L),
            fillInBlankDistractors = listOf("pickup point", "car park", "taxi rank", "bus stop", "parking meter", "petrol station", "car wash", "launderette", "library", "bakery", "cinema", "museum", "dry cleaner's", "hairdresser's", "playground", "swimming pool", "police station"),
            quizConflicts = listOf(36609L)),

        // ── city_post (5) ─────────────────────────────────────────────────

        WordEntity(id = 36606, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "tracking number", transliteration = "[ˈtrækɪŋ ˈnʌmbər]", translation = "номер для отслеживания / трек-номер",
            definition = "A code that lets you watch a package travel from sender to door.",
            definitionNative = "Код, по которому видно путь посылки от отправителя до двери.",
            example = "Type the tracking number into the courier's website to see where your parcel is.",
            exampleNative = "Введи tracking number на сайте курьерской службы, чтобы увидеть, где твоя посылка.",
            pos = "noun", semanticGroup = "city_post", fillInBlankExclusions = listOf(36604L, 36607L, 36608L, 36609L, 36610L),
            fillInBlankDistractors = listOf("exchange rate", "flight number", "seat number", "bus number", "parking ticket", "interest rate", "bank balance", "opening hours", "page number", "lottery number", "speed limit", "shoe size", "dress size", "blood type", "weather forecast", "shopping list", "recipe", "room temperature"),
            quizConflicts = listOf(36604L)),

        WordEntity(id = 36607, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "delivery slot", transliteration = "[dɪˈlɪvəri slɒt]", translation = "интервал доставки",
            definition = "The part of the day you choose for the courier to bring your order.",
            definitionNative = "Промежуток времени, который ты выбираешь, чтобы курьер привёз заказ.",
            example = "With an evening delivery slot, my shopping arrives when I'm back from work.",
            exampleNative = "С вечерним delivery slot мои покупки привозят, когда я уже вернулся с работы.",
            pos = "noun", semanticGroup = "city_post", fillInBlankExclusions = listOf(36606L, 36608L, 36609L, 36610L),
            fillInBlankDistractors = listOf("train ticket", "restaurant table", "doctor's appointment", "bus ride", "flight", "city tour", "cinema ticket", "parking permit", "guitar lesson", "cooking class", "tennis lesson", "dance class", "yoga class", "massage", "haircut", "concert", "boat trip", "language course")),

        WordEntity(id = 36608, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "return label", transliteration = "[rɪˈtɜːrn ˈleɪbəl]", translation = "наклейка для возврата",
            definition = "A printed sticker you put on a parcel to send it back to the seller.",
            definitionNative = "Листок с адресом магазина на коробке, чтобы отправить покупку обратно.",
            example = "Print the return label, stick it on the box and send the shoes back to us.",
            exampleNative = "Распечатайте return label, наклейте её на коробку и отправьте туфли обратно нам.",
            pos = "noun", semanticGroup = "city_post", fillInBlankExclusions = listOf(36606L, 36607L, 36609L, 36610L),
            fillInBlankDistractors = listOf("boarding pass", "parking ticket", "train ticket", "concert ticket", "bus timetable", "city map", "shopping list", "bank statement", "recipe", "menu", "crossword", "family photo", "wedding invitation", "weather forecast", "school report", "seating plan", "job advert", "exam paper")),

        WordEntity(id = 36609, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "pickup point", transliteration = "[ˈpɪkʌp pɔɪnt]", translation = "пункт выдачи",
            definition = "A nearby shop where parcels wait until you collect them.",
            definitionNative = "Ближайший магазин, где посылки ждут, пока ты их не заберёшь.",
            example = "This corner shop is also a pickup point, so parcels wait here for their owners.",
            exampleNative = "Этот магазинчик на углу — ещё и pickup point, поэтому посылки ждут здесь своих хозяев.",
            pos = "noun", semanticGroup = "city_post", fillInBlankExclusions = listOf(36601L, 36605L, 36606L, 36607L, 36608L, 36610L),
            fillInBlankDistractors = listOf("bus stop", "taxi rank", "car wash", "car park", "parking meter", "town hall", "fire station", "hairdresser's", "cinema", "theatre", "museum", "playground", "swimming pool", "football pitch", "roundabout", "crossroads", "zoo", "beach"),
            quizConflicts = listOf(36605L)),

        WordEntity(id = 36610, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "postage", transliteration = "[ˈpoʊstɪdʒ]", translation = "стоимость пересылки",
            definition = "The money charged for sending a letter or package by mail.",
            definitionNative = "Деньги, которые платят за отправку письма или коробки по почте.",
            example = "The gift cost five pounds, but the postage to Australia was twenty.",
            exampleNative = "Подарок стоил пять фунтов, а postage в Австралию — двадцать.",
            pos = "noun", semanticGroup = "city_post", fillInBlankExclusions = listOf(36606L, 36607L, 36608L, 36609L),
            fillInBlankDistractors = listOf("wrapping", "stationery", "parking", "rent", "electricity", "heating", "medicine", "laundry", "furniture", "jewellery", "breakfast", "dinner", "haircut", "shampoo", "toothpaste", "homework", "housework")),

        // ── city_pharmacy (5) ─────────────────────────────────────────────

        WordEntity(id = 36611, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "painkiller", transliteration = "[ˈpeɪnˌkɪlər]", translation = "обезболивающее",
            definition = "A pill or syrup that takes away aches in your head, back or teeth.",
            definitionNative = "Таблетка или сироп, после которых голова, спина или зубы перестают ныть.",
            example = "This painkiller stopped my headache in twenty minutes.",
            exampleNative = "Это painkiller сняло мою головную боль за двадцать минут.",
            pos = "noun", semanticGroup = "city_pharmacy", fillInBlankExclusions = listOf(36614L, 36615L),
            fillInBlankDistractors = listOf("bandage", "plaster", "thermometer", "syringe", "leaflet", "toothbrush", "stethoscope", "wheelchair", "hearing aid", "cotton bud", "toothpick", "tissue", "eye test", "sling", "crutch", "hairbrush", "X-ray")),

        WordEntity(id = 36612, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "over-the-counter", transliteration = "[ˌoʊvər ðə ˈkaʊntər]", translation = "безрецептурный / без рецепта (о лекарстве)",
            definition = "Sold freely at a chemist's, with no doctor's note needed.",
            definitionNative = "Такой, что можно купить в аптеке самому, не показывая бумагу от врача.",
            example = "This cough syrup is over-the-counter, so you don't need a prescription.",
            exampleNative = "Этот сироп от кашля — over-the-counter, поэтому рецепт тебе не нужен.",
            pos = "adjective", semanticGroup = "city_pharmacy",
            fillInBlankDistractors = listOf("second-hand", "part-time", "self-employed", "overdrawn", "handwritten", "wheelchair-accessible", "air-conditioned", "long-distance", "high-speed", "fully furnished", "two-bedroom", "double-glazed", "underground", "residential", "detached", "overcrowded", "punctual", "unemployed")),

        WordEntity(id = 36613, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "eye drops", transliteration = "[aɪ drɒps]", translation = "глазные капли",
            definition = "Liquid medicine for someone who can't stop blinking because of dryness or itching.",
            definitionNative = "Жидкое лекарство во флаконе: помогает, когда веки покраснели, чешутся или устали.",
            example = "She tilted her head back and put eye drops in both eyes.",
            exampleNative = "Она запрокинула голову и закапала eye drops в оба глаза.",
            pos = "noun", semanticGroup = "city_pharmacy", fillInBlankExclusions = listOf(36611L, 36614L, 36615L),
            fillInBlankDistractors = listOf("cough syrup", "throat sweets", "painkillers", "plasters", "bandages", "vitamin tablets", "mouthwash", "cotton buds", "toothpaste", "lip balm", "hand cream", "nail polish", "shower gel", "hair dye", "shampoo", "earplugs", "foot powder", "shoe polish")),

        WordEntity(id = 36614, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "refill", transliteration = "[ˈriːfɪl]", translation = "повторное получение лекарства по рецепту",
            definition = "Picking up the same medicine again when your bottle runs out.",
            definitionNative = "Покупка тех же таблеток ещё раз, когда старая упаковка закончилась.",
            example = "My heart pills are running out, so I called the chemist for a refill.",
            exampleNative = "Мои таблетки для сердца заканчиваются, поэтому я позвонил в аптеку насчёт refill.",
            pos = "noun", semanticGroup = "city_pharmacy", fillInBlankExclusions = listOf(36603L, 36611L, 36615L),
            fillInBlankDistractors = listOf("bandage", "plaster", "thermometer", "syringe", "wheelchair", "stretcher", "nurse", "waiting room", "toothbrush", "signature", "haircut", "mortgage", "stamp", "lift", "passport", "towel", "ticket", "landlord"),
            quizConflicts = listOf(36603L)),

        WordEntity(id = 36615, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "leaflet", transliteration = "[ˈliːflət]", translation = "листок-вкладыш (в упаковке лекарства)",
            definition = "A small folded paper inside a medicine box explaining how to take it.",
            definitionNative = "Сложенная бумажка в коробке с таблетками: сколько принимать и кому нельзя.",
            example = "The leaflet in the box says you should take the tablets after meals.",
            exampleNative = "В leaflet из коробки сказано, что таблетки нужно принимать после еды.",
            pos = "noun", semanticGroup = "city_pharmacy", fillInBlankExclusions = listOf(36611L, 36613L, 36614L),
            fillInBlankDistractors = listOf("thermometer", "syringe", "bandage", "plaster", "spoon", "toothbrush", "cotton wool", "tissue", "mirror", "sponge", "candle", "battery", "cable", "coin", "key", "ribbon", "button", "glove")),

        // ── city_transport_pay (5) ────────────────────────────────────────

        WordEntity(id = 36616, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "travel pass", transliteration = "[ˈtrævəl pæs]", translation = "проездной",
            definition = "A card that lets you ride buses or trains many times for one price.",
            definitionNative = "Карта, с которой садишься в автобус или метро, не платя каждый раз.",
            example = "My travel pass is valid on all buses and trains until the end of June.",
            exampleNative = "Мой travel pass действует во всех автобусах и поездах до конца июня.",
            pos = "noun", semanticGroup = "city_transport_pay", fillInBlankExclusions = listOf(36617L, 36618L, 36619L, 36620L),
            fillInBlankDistractors = listOf("library card", "boarding pass", "parking permit", "driving licence", "passport", "visa", "cinema ticket", "museum ticket", "gym membership", "gift voucher", "prescription", "doctor's note", "birth certificate", "insurance policy", "phone contract", "hotel key", "fishing licence", "cheque"),
            quizConflicts = listOf(36617L, 36618L, 36620L)),

        WordEntity(id = 36617, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "single ticket", transliteration = "[ˈsɪŋɡəl ˈtɪkɪt]", translation = "билет в один конец / разовый билет",
            definition = "A small paper for one trip from A to B, with no way back included.",
            definitionNative = "Бумажка на поездку из пункта А в пункт Б, но не обратно.",
            example = "I'm not coming back, so a single ticket to London is enough.",
            exampleNative = "Я не вернусь, поэтому single ticket до Лондона вполне достаточно.",
            pos = "noun", semanticGroup = "city_transport_pay", fillInBlankExclusions = listOf(36616L, 36618L, 36619L, 36620L),
            fillInBlankDistractors = listOf("parking permit", "concert ticket", "cinema ticket", "lottery ticket", "library card", "parking meter", "bus stop", "tow truck", "credit card", "bank account", "hotel room", "driving lesson", "waiting room", "cheque book", "front door", "raincoat", "kitchen table", "landlord"),
            quizConflicts = listOf(36616L, 36620L)),

        WordEntity(id = 36618, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "monthly pass", transliteration = "[ˈmʌnθli kɑːrd]", translation = "месячный проездной",
            definition = "A card for riding buses and trains as often as you like for about thirty days.",
            definitionNative = "Карта, по которой тридцать дней садишься в автобус или метро без доплаты.",
            example = "With a monthly pass, you can ride any tram you like for thirty days.",
            exampleNative = "С monthly pass можно тридцать дней ездить на каком угодно трамвае.",
            pos = "noun", semanticGroup = "city_transport_pay", fillInBlankExclusions = listOf(36616L, 36617L, 36619L, 36620L, 36622L),
            fillInBlankDistractors = listOf("library card", "gift card", "SIM card", "birthday card", "parking permit", "parking ticket", "cinema ticket", "lottery ticket", "gym membership", "bank statement", "cheque book", "fishing licence", "passport photo", "postage stamp", "front-door key", "restaurant voucher", "medical certificate", "phone charger"),
            quizConflicts = listOf(36616L, 36620L)),

        WordEntity(id = 36619, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fine", transliteration = "[faɪn]", translation = "штраф",
            definition = "Money you must pay as punishment for breaking a rule or law.",
            definitionNative = "Деньги, которые приходится отдать в наказание за нарушение правил.",
            example = "He got a fine for riding the bus without a ticket.",
            exampleNative = "Он получил fine за то, что ехал в автобусе без билета.",
            pos = "noun", semanticGroup = "city_transport_pay", fillInBlankExclusions = listOf(36616L, 36617L, 36618L, 36620L, 36623L),
            fillInBlankDistractors = listOf("refund", "discount", "receipt", "prize", "medal", "bonus", "salary", "loan", "tip", "pay rise", "pension", "scholarship", "coupon", "certificate", "mortgage", "stamp", "parcel", "trophy"),
            quizConflicts = listOf(36623L)),

        WordEntity(id = 36620, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "season ticket", transliteration = "[ˈsiːzən ˈtɪkɪt]", translation = "абонемент / долгосрочный проездной",
            definition = "A document that lets you take the same train every day for months.",
            definitionNative = "Карточка, купленная сразу на много месяцев, чтобы каждый день садиться в поезд.",
            example = "Her season ticket covers the daily train journey to work for a whole year.",
            exampleNative = "По её season ticket можно целый год каждый день ездить на поезде на работу.",
            pos = "noun", semanticGroup = "city_transport_pay", fillInBlankExclusions = listOf(36616L, 36617L, 36618L, 36619L, 36622L),
            fillInBlankDistractors = listOf("parking permit", "boarding pass", "library card", "cinema ticket", "parking ticket", "driving licence", "gym membership", "cheque book", "doctor's note", "birth certificate", "phone number", "passport photo", "shopping list", "restaurant bill", "front-door key", "lunch box", "alarm clock", "raincoat"),
            quizConflicts = listOf(36616L, 36617L, 36618L)),

        // ── city_parking (5) ──────────────────────────────────────────────

        WordEntity(id = 36621, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "parking meter", transliteration = "[ˈpɑːrkɪŋ ˈmiːtər]", translation = "паркомат",
            definition = "A small post by the kerb where drivers pay coins to leave the car.",
            definitionNative = "Столбик у тротуара, куда водители бросают монеты, чтобы оставить машину.",
            example = "The parking meter shows that you can leave your car here for ten more minutes.",
            exampleNative = "На parking meter видно, что машину можно оставить здесь ещё на десять минут.",
            pos = "noun", semanticGroup = "city_parking", fillInBlankExclusions = listOf(36622L, 36623L, 36624L, 36625L),
            fillInBlankDistractors = listOf("speedometer", "petrol gauge", "rear-view mirror", "water meter", "traffic cone", "tow truck", "bus timetable", "compass", "thermometer", "barometer", "weather forecast", "calendar", "bathroom mirror", "cinema poster", "postbox", "football score", "calculator"),
            quizConflicts = listOf(36624L)),

        WordEntity(id = 36622, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "parking permit", transliteration = "[ˈpɑːrkɪŋ ˈpɜːrmɪt]", translation = "разрешение на парковку",
            definition = "A document that lets you leave your car where other drivers can't.",
            definitionNative = "Документ, с которым можно оставлять машину там, где чужим нельзя.",
            example = "You need a parking permit to leave your car on this street overnight.",
            exampleNative = "Чтобы оставлять машину на этой улице на ночь, нужно parking permit.",
            pos = "noun", semanticGroup = "city_parking", fillInBlankExclusions = listOf(36621L, 36623L, 36624L, 36625L),
            fillInBlankDistractors = listOf("travel pass", "boarding pass", "library card", "single ticket", "cinema ticket", "tracking number", "work visa", "gift voucher", "gym membership", "doctor's note", "prescription", "passport photo", "hotel key", "swimming certificate", "hard hat", "fishing rod", "lifejacket"),
            quizConflicts = listOf(36624L)),

        WordEntity(id = 36623, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "parking ticket", transliteration = "[ˈpɑːrkɪŋ ˈtɪkɪt]", translation = "штраф за неправильную парковку",
            definition = "A paper an officer leaves on your windscreen, telling you to pay.",
            definitionNative = "Бумажка, которую инспектор оставляет на лобовом стекле: теперь надо платить.",
            example = "The traffic warden gave him a parking ticket for leaving his car on the pavement.",
            exampleNative = "Инспектор выписал ему parking ticket за то, что он оставил машину на тротуаре.",
            pos = "noun", semanticGroup = "city_parking", fillInBlankExclusions = listOf(36619L, 36621L, 36622L, 36624L, 36625L),
            fillInBlankDistractors = listOf("bus ticket", "travel pass", "refund", "discount", "receipt", "boarding pass", "gift voucher", "library card", "lottery ticket", "concert ticket", "pay rise", "medal", "certificate", "birthday card", "thank-you card", "driving lesson", "tip", "cheque"),
            quizConflicts = listOf(36619L)),

        WordEntity(id = 36624, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "paid parking", transliteration = "[peɪd ˈpɑːrkɪŋ]", translation = "платная парковка / платная стоянка",
            definition = "An area where leaving a car costs money for every hour you stay.",
            definitionNative = "Место, где можно оставить машину, но за каждый час берут деньги.",
            example = "We left the car in paid parking near the station for three pounds an hour.",
            exampleNative = "Мы оставили машину на paid parking у вокзала за три фунта в час.",
            pos = "noun", semanticGroup = "city_parking", fillInBlankExclusions = listOf(36621L, 36622L, 36623L, 36625L),
            fillInBlankDistractors = listOf("heavy traffic", "public transport", "lost property", "rush hour", "first class", "hand luggage", "home delivery", "online banking", "street lighting", "paid leave", "business class", "central heating", "running water", "fresh air", "fast food", "bubble wrap", "full-time work"),
            quizConflicts = listOf(36621L, 36622L)),

        WordEntity(id = 36625, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "tow truck", transliteration = "[toʊ trʌk]", translation = "эвакуатор",
            definition = "A heavy lorry that pulls broken or wrongly parked cars away.",
            definitionNative = "Тяжёлый грузовик, увозящий сломанные или неправильно оставленные машины.",
            example = "Our car broke down on the motorway, and a tow truck took it to the garage.",
            exampleNative = "Наша машина сломалась на шоссе, и tow truck отвёз её в автосервис.",
            pos = "noun", semanticGroup = "city_parking", fillInBlankExclusions = listOf(36621L, 36622L, 36623L, 36624L),
            fillInBlankDistractors = listOf("taxi", "minibus", "motorbike", "school bus", "delivery van", "sports car", "bin lorry", "cement mixer", "double-decker bus", "tram", "bicycle", "forklift", "steamroller", "caravan", "helicopter", "hearse", "cruise ship", "scooter")),
    )
}
