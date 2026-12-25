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
            description = "Парковка и нарушения, посылки, банковский счёт и лекарства",
            topic = "Городская жизнь и услуги",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── city_money (5) ────────────────────────────────────────────────

        WordEntity(id = 36601, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "zip code", transliteration = "[ˈzɪp ˌkoʊd]", translation = "почтовый индекс",
            definition = "The five digits at the end of an American mailing address.",
            definitionNative = "Пять цифр в конце американского адреса, чтобы письмо не заблудилось.",
            example = "Write the street, city, state, and zip code on the envelope.",
            exampleNative = "Напишите на конверте улицу, город, штат и zip code.",
            pos = "noun", semanticGroup = "services_mail",
            quizConflicts = listOf(36609L, 36623L),
            fillInBlankDistractors = listOf("blood type", "shoe size", "eye color", "weather forecast", "grocery list", "heart rate", "parking space", "exchange rate", "bus fare", "room temperature", "speed limit", "lunch menu", "exam grade", "bedtime", "ringtone")),

        WordEntity(id = 36602, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "parking meter", transliteration = "[ˈpɑrkɪŋ ˈmitər]", translation = "паркомат",
            definition = "A machine by the sidewalk that takes money for leaving your car there.",
            definitionNative = "Столбик у тротуара: бросаешь монеты или платишь картой — и можно оставить машину.",
            example = "I put coins in the parking meter, so we have an hour to shop.",
            exampleNative = "Я бросил монеты в parking meter, так что у нас есть час на магазины.",
            pos = "noun", semanticGroup = "services_driving",
            fillInBlankDistractors = listOf("traffic light", "stop sign", "streetlight", "fire hydrant", "mailbox", "doorbell", "speed bump", "traffic camera", "billboard", "trash can", "steering wheel", "elevator", "thermometer", "road map", "flower bed"),
            quizConflicts = listOf(36603L)),

        WordEntity(id = 36603, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "parking permit", transliteration = "[ˈpɑrkɪŋ ˈpɜrmɪt]", translation = "разрешение на парковку",
            definition = "A document that lets you leave your car where other drivers can't.",
            definitionNative = "Документ, с которым можно оставлять машину там, где чужим нельзя.",
            example = "You need a parking permit to leave your car on this street overnight.",
            exampleNative = "Чтобы оставлять машину на этой улице на ночь, нужно parking permit.",
            pos = "noun", semanticGroup = "services_passes",
            fillInBlankDistractors = listOf("library card", "fishing license", "hunting license", "gift card", "work visa", "hotel key", "gym membership", "birth certificate", "passport photo", "doctor's note", "sewing kit", "boarding pass", "concert ticket", "return label", "tracking number"),
            quizConflicts = listOf(36602L, 36604L, 36608L)),

        WordEntity(id = 36604, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "parking ticket", transliteration = "[ˈpɑrkɪŋ ˈtɪkɪt]", translation = "штраф за неправильную парковку",
            definition = "A fine you get for leaving your car in the wrong place.",
            definitionNative = "Бумажка под дворником: машина стояла не там, и теперь придётся платить.",
            example = "She left her car by a fire hydrant and got a parking ticket.",
            exampleNative = "Она оставила машину у пожарного гидранта и получила parking ticket.",
            pos = "noun", semanticGroup = "services_driving",
            fillInBlankDistractors = listOf("pay raise", "tax refund", "gold medal", "boarding pass", "high score", "report card", "diploma", "driving lesson", "job offer", "promotion", "middle name", "discount", "love letter", "scholarship", "wedding invitation"),
            quizConflicts = listOf(36603L, 36605L, 36606L)),

        WordEntity(id = 36605, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "speeding ticket", transliteration = "[ˈspidɪŋ ˈtɪkɪt]", translation = "штраф за превышение скорости",
            definition = "An official fine for driving faster than the law allows.",
            definitionNative = "Бумага от полиции, по которой водитель платит за слишком быструю езду.",
            example = "An officer stopped her for driving too fast and gave her a speeding ticket.",
            exampleNative = "Полицейский остановил её за слишком быструю езду и выписал ей speeding ticket.",
            pos = "noun", semanticGroup = "services_driving",
            quizConflicts = listOf(36604L),
            fillInBlankDistractors = listOf("concert ticket", "gift card", "library card", "haircut", "massage", "refund", "loan", "bouquet", "manicure", "bus pass", "monthly pass", "compliment", "souvenir", "certificate", "cookbook")),

        // ── city_post (5) ─────────────────────────────────────────────────

        WordEntity(id = 36606, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "tow truck", transliteration = "[ˈtoʊ ˌtrʌk]", translation = "эвакуатор",
            definition = "A vehicle that hauls away broken or badly parked cars.",
            definitionNative = "Грузовик, который увозит сломанные или брошенные где попало машины.",
            example = "A tow truck took our broken car from the highway to a garage.",
            exampleNative = "Tow truck отвёз нашу сломанную машину с шоссе в автосервис.",
            pos = "noun", semanticGroup = "services_driving",
            quizConflicts = listOf(36604L),
            fillInBlankDistractors = listOf("taxi", "motorcycle", "school bus", "sports car", "fire truck", "garbage truck", "cement mixer", "bicycle", "shopping cart", "cruise ship", "scooter", "wheelchair", "rowboat", "police car", "subway train")),

        WordEntity(id = 36607, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "traffic camera", transliteration = "[ˈtræfɪk ˈkæmərə]", translation = "дорожная камера (фиксирующая нарушения)",
            definition = "A device above the road that takes photos of cars breaking the rules.",
            definitionNative = "Прибор над трассой, который снимает машины, едущие слишком быстро или на красный.",
            example = "The traffic camera took a photo of his license plate as he sped past.",
            exampleNative = "Traffic camera сфотографировала его номерной знак, когда он промчался мимо.",
            pos = "noun", semanticGroup = "services_driving",
            fillInBlankDistractors = listOf("traffic light", "road sign", "parking meter", "gas pump", "streetlight", "speed bump", "crosswalk", "traffic cone", "bus stop", "mailbox", "steering wheel", "seat belt", "car horn", "windshield", "sidewalk")),

        WordEntity(id = 36608, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "monthly pass", transliteration = "[ˈmʌnθli ˈpæs]", translation = "месячный проездной",
            definition = "A card for riding buses and trains as often as you like for thirty days.",
            definitionNative = "Карта, по которой тридцать дней садишься в автобус или метро без доплаты.",
            example = "I ride the bus every day, so a monthly pass saves me money.",
            exampleNative = "Я каждый день езжу на автобусе, поэтому monthly pass экономит мне деньги.",
            pos = "noun", semanticGroup = "services_passes",
            quizConflicts = listOf(36603L),
            fillInBlankDistractors = listOf("library card", "gym membership", "birthday card", "fishing license", "lottery ticket", "movie ticket", "speeding ticket", "phone charger", "passport photo", "raincoat", "hotel room", "tennis racket", "sleeping bag", "car wash", "cooking class")),

        WordEntity(id = 36609, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "tracking number", transliteration = "[ˈtrækɪŋ ˈnʌmbər]", translation = "номер для отслеживания, трек-номер",
            definition = "A code that lets you follow a package from the sender to your door.",
            definitionNative = "Код, по которому видно путь посылки от отправителя до двери.",
            example = "Enter the tracking number on the website to see where your package is.",
            exampleNative = "Введи tracking number на сайте, чтобы увидеть, где твоя посылка.",
            pos = "noun", semanticGroup = "services_mail",
            quizConflicts = listOf(36601L, 36610L, 36623L),
            fillInBlankDistractors = listOf("blood type", "shoe size", "exchange rate", "bank balance", "speed limit", "page number", "room temperature", "interest rate", "seat number", "eye color", "recipe", "heart rate", "screen size", "weather forecast", "dress size")),

        WordEntity(id = 36610, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "return label", transliteration = "[rɪˈtɜrn ˈleɪbəl]", translation = "наклейка для возврата",
            definition = "A printed sticker for sending a purchase back to the store.",
            definitionNative = "Стикер с адресом магазина, чтобы отправить покупку обратно.",
            example = "These shoes don't fit, so stick the return label on the box.",
            exampleNative = "Эти туфли не подошли, так что прикрепи к коробке return label.",
            pos = "noun", semanticGroup = "services_mail",
            quizConflicts = listOf(36609L, 36612L),
            fillInBlankDistractors = listOf("boarding pass", "train ticket", "shopping list", "bank statement", "movie ticket", "doorbell", "restaurant menu", "family photo", "report card", "phone bill", "road map", "wedding invitation", "parking ticket", "crossword puzzle", "bus schedule")),

        // ── city_pharmacy (5) ─────────────────────────────────────────────

        WordEntity(id = 36611, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "pickup point", transliteration = "[ˈpɪkˌʌp ˌpɔɪnt]", translation = "пункт выдачи",
            definition = "A store or office where you collect your online orders.",
            definitionNative = "Небольшой офис или магазин, где забирают заказы из интернета.",
            example = "I got an email that my package is waiting at the pickup point.",
            exampleNative = "Мне пришло письмо, что моя посылка ждёт в pickup point.",
            pos = "noun", semanticGroup = "services_mail",
            quizConflicts = listOf(36613L),
            fillInBlankDistractors = listOf("swimming pool", "bike lane", "finish line", "fire hydrant", "playground", "tennis court", "crosswalk", "dance floor", "flower bed", "parking meter", "speed bump", "soccer field", "boxing ring", "ice rink", "traffic light")),

        WordEntity(id = 36612, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "postage", transliteration = "[ˈpoʊstɪʤ]", translation = "стоимость пересылки",
            definition = "The money you pay to send a letter or package by mail.",
            definitionNative = "Деньги, которые берут за отправку письма или коробки по почте.",
            example = "The gift cost five dollars, but the postage to Australia was twenty.",
            exampleNative = "Подарок стоил пять долларов, а postage в Австралию — двадцать.",
            pos = "noun", semanticGroup = "services_mail",
            quizConflicts = listOf(36610L, 36614L),
            fillInBlankDistractors = listOf("rent", "parking", "laundry", "electricity", "heating", "furniture", "homework", "housework", "breakfast", "toothpaste", "medicine", "jewelry", "shampoo", "plumbing", "gardening")),

        WordEntity(id = 36613, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "parcel locker", transliteration = "[ˈpɑrsəl ˈlɑkər]", translation = "постамат",
            definition = "A metal box that opens with a code so you can pick up your package.",
            definitionNative = "Шкаф с ячейками на улице или в магазине: вводишь код и забираешь посылку.",
            example = "I typed in the code, and the parcel locker opened with my order inside.",
            exampleNative = "Я набрал код, и parcel locker открылся, а внутри был мой заказ.",
            pos = "noun", semanticGroup = "services_mail",
            quizConflicts = listOf(36611L),
            fillInBlankDistractors = listOf("parking meter", "traffic light", "doorbell", "bus shelter", "streetlight", "speed bump", "fire alarm", "calculator", "umbrella", "steering wheel", "tow truck", "laptop screen", "flagpole", "fire hydrant", "billboard")),

        WordEntity(id = 36614, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "same-day delivery", transliteration = "[ˈseɪm ˈdeɪ dɪˈlɪvəri]", translation = "доставка в день заказа",
            definition = "A service that brings your order just hours after you buy it.",
            definitionNative = "Услуга, при которой купленное утром привозят уже к вечеру.",
            example = "The flowers I bought at noon came by evening, thanks to same-day delivery.",
            exampleNative = "Цветы, которые я купил в полдень, привезли к вечеру благодаря same-day delivery.",
            pos = "noun", semanticGroup = "services_mail",
            quizConflicts = listOf(36612L),
            fillInBlankDistractors = listOf("online banking", "currency exchange", "free parking", "window cleaning", "paid vacation", "central heating", "pet insurance", "health insurance", "public housing", "dental care", "air conditioning", "higher education", "night school", "garbage collection", "job training")),

        WordEntity(id = 36615, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "painkiller", transliteration = "[ˈpeɪnˌkɪlər]", translation = "обезболивающее",
            definition = "A pill that stops a headache or a toothache.",
            definitionNative = "Таблетка, после которой голова, спина или зубы перестают ныть.",
            example = "This painkiller stopped my headache in twenty minutes.",
            exampleNative = "Это painkiller сняло мою головную боль за двадцать минут.",
            pos = "noun", semanticGroup = "services_health",
            quizConflicts = listOf(36617L),
            fillInBlankDistractors = listOf("bandage", "toothbrush", "thermometer", "wheelchair", "hairbrush", "hearing aid", "toothpick", "stethoscope", "cotton ball", "waiting room", "crutch", "seat belt", "eye test", "X-ray", "stretcher")),

        // ── city_transport_pay (5) ────────────────────────────────────────

        WordEntity(id = 36616, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "eye drops", transliteration = "[ˈaɪ ˌdrɑps]", translation = "глазные капли",
            definition = "Liquid medicine that you put in and blink, to stop redness and itching.",
            definitionNative = "Жидкое лекарство во флаконе: помогает, когда веки покраснели и чешутся.",
            example = "She tilted her head back and put eye drops in both eyes.",
            exampleNative = "Она запрокинула голову и закапала eye drops в оба глаза.",
            pos = "noun", semanticGroup = "services_health",
            fillInBlankDistractors = listOf("cough drops", "painkillers", "bandages", "vitamins", "cotton balls", "earplugs", "earrings", "hair clips", "gloves", "shoelaces", "toothpicks", "socks", "breath mints", "nail clippers", "paper towels")),

        WordEntity(id = 36617, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "refill", transliteration = "[ˈriˌfɪl]", translation = "повторная выдача лекарства по рецепту",
            definition = "A new supply of the same medicine when your bottle runs out.",
            definitionNative = "Таблетки закончились, и в аптеке тебе дают ещё одну такую же упаковку.",
            example = "My heart pills are running out, so I called the pharmacy for a refill.",
            exampleNative = "Мои таблетки для сердца заканчиваются, поэтому я позвонил в аптеку насчёт refill.",
            pos = "noun", semanticGroup = "services_health",
            quizConflicts = listOf(36615L, 36621L),
            fillInBlankDistractors = listOf("haircut", "mortgage", "landlord", "towel", "babysitter", "passport", "job interview", "room key", "taxi", "plumber", "ladder", "tutor", "tour guide", "diploma", "backpack")),

        WordEntity(id = 36618, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "leaflet", transliteration = "[ˈliflət]", translation = "листовка",
            definition = "A sheet of paper with ads or useful information, given out for free.",
            definitionNative = "Бумажка с рекламой или полезными советами: такие бесплатно раздают прохожим.",
            example = "A man was standing outside the clinic and handing everyone a free leaflet.",
            exampleNative = "У входа в клинику стоял мужчина и вручал каждому бесплатную leaflet.",
            pos = "noun", semanticGroup = "services_health",
            fillInBlankDistractors = listOf("mirror", "battery", "needle", "zipper", "headache", "stomach", "sunset", "rainbow", "garage", "staircase", "hallway", "rash", "puddle")),

        WordEntity(id = 36619, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "expiration date", transliteration = "[ˌɛkspəˈreɪʃən ˌdeɪt]", translation = "дата окончания срока действия",
            definition = "The last day when you can use a card, a coupon, or a pass.",
            definitionNative = "Последний день, когда карта, пропуск или купон ещё работает.",
            example = "The expiration date on this card has passed, so it no longer works.",
            exampleNative = "Expiration date этой карты уже прошла, поэтому она больше не работает.",
            pos = "noun", semanticGroup = "services_bank",
            fillInBlankDistractors = listOf("account number", "first name", "barcode", "photo", "signature", "phone number", "home address", "credit limit", "interest rate", "bank logo", "last name", "job title", "password", "price tag", "zip code")),

        WordEntity(id = 36620, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "primary care", transliteration = "[ˈpraɪˌmɛri ˈkɛr]", translation = "первичная медицинская помощь",
            definition = "Basic treatment from a family doctor before you see any specialist.",
            definitionNative = "Лечение у обычного врача, к которому идут с простудой или кашлем.",
            example = "Family doctors provide primary care, while surgeons operate in hospitals.",
            exampleNative = "Семейные врачи оказывают primary care, а хирурги оперируют в больницах.",
            pos = "noun", semanticGroup = "services_health",
            quizConflicts = listOf(36621L),
            fillInBlankDistractors = listOf("legal advice", "tech support", "roadside assistance", "customer support", "internet access", "public transportation", "pest control", "fire protection", "car insurance", "currency exchange", "higher education", "military training", "live entertainment", "street cleaning", "child support")),

        // ── city_parking (5) ──────────────────────────────────────────────

        WordEntity(id = 36621, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "flu shot", transliteration = "[ˈflu ˌʃɑt]", translation = "прививка от гриппа",
            definition = "An injection that protects you from a common winter illness.",
            definitionNative = "Укол осенью, чтобы зимой не слечь с температурой.",
            example = "I get a flu shot every fall so I don't get sick in winter.",
            exampleNative = "Каждую осень я делаю flu shot, чтобы не болеть зимой.",
            pos = "noun", semanticGroup = "services_health",
            quizConflicts = listOf(36617L, 36620L),
            fillInBlankDistractors = listOf("haircut", "parking ticket", "tax refund", "birthday card", "pay raise", "library book", "phone bill", "tattoo", "car wash", "manicure", "passport photo", "pumpkin", "report card", "driving test", "zip code")),

        WordEntity(id = 36622, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "withdrawal", transliteration = "[wɪðˈdrɔəl]", translation = "снятие наличных",
            definition = "The act of taking your own money out of the bank.",
            definitionNative = "Когда берёшь свои деньги со счёта, например через банкомат.",
            example = "The ATM charged me three dollars for the withdrawal.",
            exampleNative = "Банкомат взял с меня три доллара за withdrawal.",
            pos = "noun", semanticGroup = "services_bank",
            fillInBlankDistractors = listOf("haircut", "sandwich", "massage", "reservation", "journey", "speech", "complaint", "concert", "laundry", "recipe", "autograph", "translation", "vaccination", "sculpture", "rehearsal")),

        WordEntity(id = 36623, setId = 366, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "account number", transliteration = "[əˈkaʊnt ˈnʌmbər]", translation = "номер счёта",
            definition = "A row of digits a bank uses to find your money.",
            definitionNative = "Длинный ряд цифр, по которому банк находит твои деньги.",
            example = "Give me your account number, and I'll transfer the money to your bank today.",
            exampleNative = "Дай мне свой account number, и я сегодня переведу деньги в твой банк.",
            pos = "noun", semanticGroup = "services_bank",
            quizConflicts = listOf(36601L, 36609L),
            fillInBlankDistractors = listOf("blood type", "shoe size", "shopping list", "flight number", "library card", "umbrella", "lunch box", "seat number", "boarding pass", "parking permit", "hair color", "class schedule", "dress size", "room number", "alarm clock")),

        WordEntity(id = 36624, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "bank teller", transliteration = "[ˈbæŋk ˌtɛlər]", translation = "кассир в банке",
            definition = "A worker behind the counter who takes deposits and gives out cash.",
            definitionNative = "Сотрудник за стойкой: принимает вклады и отсчитывает купюры.",
            example = "The bank teller checked my ID and counted out the cash from my account.",
            exampleNative = "Bank teller проверил моё удостоверение и отсчитал наличные с моего счёта.",
            pos = "noun", semanticGroup = "services_bank",
            fillInBlankDistractors = listOf("lifeguard", "firefighter", "surgeon", "gardener", "plumber", "figure skater", "news anchor", "truck driver", "babysitter", "beekeeper", "lumberjack", "fashion model", "flight attendant", "mail carrier", "tour guide")),

        WordEntity(id = 36625, setId = 366, languagePair = "en-ru", rarity = "RARE",
            original = "speed bump", transliteration = "[ˈspid ˌbʌmp]", translation = "лежачий полицейский",
            definition = "A raised strip across the road that makes drivers slow down.",
            definitionNative = "Невысокий бугор поперёк улицы, перед которым водители тормозят.",
            example = "Our car bounced as it went over the speed bump near the school.",
            exampleNative = "Наша машина подпрыгнула, когда проезжала speed bump возле школы.",
            pos = "noun", semanticGroup = "services_driving",
            fillInBlankDistractors = listOf("traffic light", "bus stop", "stop sign", "streetlight", "traffic camera", "school bus", "toll booth", "billboard", "parking meter", "fire station", "traffic jam", "mailbox", "gas station", "subway station", "parking garage")),
    )
}
