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
            description = "Углублённый: ипотека, доставка, поликлиника, штрафы, ЖКХ",
            topic = "Городская жизнь и услуги",
            level = 3),
    )

    val words: List<WordEntity> = listOf(

        // ── city_housing (5) ──────────────────────────────────────────────

        WordEntity(id = 36701, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "home loan", transliteration = "[hoʊm loʊn]", translation = "ипотека / жилищный кредит",
            definition = "Money borrowed from a bank to buy a house, paid back month by month.",
            definitionNative = "Деньги, которые банк даёт на покупку дома, а ты возвращаешь много лет.",
            example = "After twenty years, they paid off their home loan, and the flat was finally theirs.",
            exampleNative = "Через двадцать лет они выплатили home loan, и квартира наконец стала их собственной.",
            pos = "noun", semanticGroup = "city_housing",
            fillInBlankExclusions = listOf(36702L, 36703L, 36705L),
            fillInBlankDistractors = listOf("front door", "living room", "water meter", "house key", "letterbox", "doorbell", "doorstep", "garden fence", "phone number", "postcode", "tracking number", "kitchen sink", "light switch", "removal van", "waiting room", "family photo", "wallpaper", "house plant")),

        WordEntity(id = 36702, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "rental agreement", transliteration = "[rɛnt əˈɡriːmənt]", translation = "договор аренды",
            definition = "A signed paper with the rules between a flat's owner and the person living there.",
            definitionNative = "Подписанная бумага с правилами для хозяина квартиры и жильца.",
            example = "The rental agreement says we can't keep pets in the flat.",
            exampleNative = "В rental agreement сказано, что нам нельзя держать в квартире животных.",
            pos = "noun", semanticGroup = "city_housing",
            fillInBlankExclusions = listOf(36701L, 36703L, 36704L, 36705L),
            fillInBlankDistractors = listOf("utility bill", "water meter", "parking meter", "speeding ticket", "shopping receipt", "bus timetable", "train ticket", "boarding pass", "doorbell", "front door", "light bulb", "kitchen clock", "weather forecast", "cinema ticket", "birthday card", "restaurant menu", "recipe", "dictionary"),
            quizConflicts = listOf(36705L)),

        WordEntity(id = 36703, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "security deposit", transliteration = "[sɪˈkjʊrəti dɪˈpɑzɪt]", translation = "залог за квартиру",
            definition = "Money paid up front to cover damage if the renter breaks something.",
            definitionNative = "Сумма, которую хозяин вернёт при выезде, если жилец ничего не сломал.",
            example = "The landlord kept our security deposit because we had broken two windows.",
            exampleNative = "Хозяин квартиры оставил наш security deposit себе, потому что мы разбили два окна.",
            pos = "noun", semanticGroup = "city_housing",
            fillInBlankExclusions = listOf(36701L, 36702L, 36705L),
            quizConflicts = listOf(36715L),
            fillInBlankDistractors = listOf("lease term", "court summons", "referral letter", "water meter", "signature", "neighbour", "doorbell", "doorstep", "front door", "living room", "letterbox", "fire alarm", "phone number", "postcode", "home address", "internet provider", "bus route", "window cleaner")),

        WordEntity(id = 36704, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "landlord", transliteration = "[ˈlændˌlɔrd]", translation = "арендодатель / владелец жилья",
            definition = "The owner of a flat or house who lets other people live there for money.",
            definitionNative = "Человек, который сдаёт свою квартиру или дом и каждый месяц получает за это деньги.",
            example = "Our landlord wants the rent on the first day of every month.",
            exampleNative = "Наш landlord требует плату за квартиру первого числа каждого месяца.",
            pos = "noun", semanticGroup = "city_housing",
            fillInBlankExclusions = listOf(36702L),
            fillInBlankDistractors = listOf("neighbour", "plumber", "electrician", "cleaner", "courier", "postman", "gardener", "babysitter", "dentist", "chemist", "nurse", "optician", "hairdresser", "bus driver", "teacher", "waiter", "baker", "firefighter")),

        WordEntity(id = 36705, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "lease term", transliteration = "[liːs tɜrm]", translation = "срок аренды",
            definition = "The length of time agreed in the contract for renting a place.",
            definitionNative = "Время, на которое по договору сдаётся квартира.",
            example = "Our lease term is two years, so we can't move out before next June.",
            exampleNative = "Наш lease term — два года, поэтому мы не можем съехать раньше следующего июня.",
            pos = "noun", semanticGroup = "city_housing",
            fillInBlankExclusions = listOf(36701L, 36702L, 36703L),
            fillInBlankDistractors = listOf("monthly rent", "security deposit", "landlord", "utility bill", "home address", "water meter", "parking space", "floor plan", "living room", "front door", "house number", "phone number", "broadband speed", "doorbell", "letterbox", "garden fence", "heating"),
            quizConflicts = listOf(36702L)),

        // ── city_delivery (5) ─────────────────────────────────────────────

        WordEntity(id = 36706, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "same-day delivery", transliteration = "[seɪm deɪ dɪˈlɪvəri]", translation = "доставка в день заказа",
            definition = "A service where something ordered in the morning reaches you by evening.",
            definitionNative = "Услуга, при которой купленное утром привозят уже к вечеру.",
            example = "Order before noon for same-day delivery, and the flowers will arrive this evening.",
            exampleNative = "Закажите с same-day delivery до полудня, и цветы привезут сегодня вечером.",
            pos = "noun", semanticGroup = "city_delivery",
            fillInBlankExclusions = listOf(36707L, 36708L, 36710L),
            quizConflicts = listOf(36710L),
            fillInBlankDistractors = listOf("online banking", "currency exchange", "car rental", "public transport", "internet access", "lost property", "window cleaning", "paid parking", "self-service", "primary care", "water supply", "central heating", "pet insurance", "medical insurance", "driving lessons", "heavy traffic", "public holidays")),

        WordEntity(id = 36707, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "doorstep", transliteration = "[ˈdɔrˌstɛp]", translation = "порог (у входной двери)",
            definition = "The small flat stone where visitors stand and wait until you let them in.",
            definitionNative = "Каменная ступенька, на которой стоят гости, пока им не откроют.",
            example = "She stood on the doorstep, rang the bell and waited for someone to open the door.",
            exampleNative = "Она встала на doorstep, позвонила в звонок и ждала, пока кто-нибудь откроет дверь.",
            pos = "noun", semanticGroup = "city_delivery",
            fillInBlankExclusions = listOf(36708L),
            fillInBlankDistractors = listOf("roof", "windowsill", "chimney", "letterbox", "ceiling", "fireplace", "bookshelf", "radiator", "sofa", "dining table", "wardrobe", "fridge", "cooker", "washing machine", "kitchen sink", "bunk bed", "mantelpiece", "lampshade")),

        WordEntity(id = 36708, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "parcel locker", transliteration = "[ˈpɑrsəl ˈlɑkər]", translation = "постамат",
            definition = "A metal box in the street that opens with a code and holds your delivery.",
            definitionNative = "Уличный шкаф с ячейками: вводишь код и забираешь свою посылку.",
            example = "The parcel locker opened when I typed the code, and my order was inside.",
            exampleNative = "Я набрал код, parcel locker открылся, и мой заказ был внутри.",
            pos = "noun", semanticGroup = "city_delivery",
            fillInBlankExclusions = listOf(36706L, 36707L, 36710L),
            fillInBlankDistractors = listOf("parking meter", "traffic camera", "water meter", "doorbell", "traffic light", "bus shelter", "street lamp", "phone box", "postage stamp", "utility bill", "speeding ticket", "doorstep", "fire alarm", "parking space", "calculator", "computer screen", "umbrella", "internet provider")),

        WordEntity(id = 36709, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "signature required", transliteration = "[ˈsɪɡnəʧər rɪˈkwaɪrd]", translation = "требуется подпись (при получении)",
            definition = "A note on a parcel: the courier can't hand it over until you write your name.",
            definitionNative = "Пометка на посылке: курьер отдаст её только тому, кто оставит на бланке свой росчерк.",
            example = "The parcel was marked 'signature required', so the courier handed me a pen.",
            exampleNative = "На посылке стояла пометка «signature required», поэтому курьер протянул мне ручку.",
            pos = "phrase", semanticGroup = "city_delivery",
            fillInBlankExclusions = listOf(36710L),
            fillInBlankDistractors = listOf("no entry", "no parking", "way out", "staff only", "out of order", "to let", "mind the step", "mind the gap", "wet paint", "no smoking", "no swimming", "free entry", "closed for lunch", "keep off the grass", "beware of the dog", "under construction", "please queue here")),

        WordEntity(id = 36710, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "missed delivery", transliteration = "[mɪst dɪˈlɪvəri]", translation = "несостоявшаяся доставка",
            definition = "A courier's visit that fails because nobody is at home to take the parcel.",
            definitionNative = "Напрасный приезд курьера: дома никого не оказалось, и посылка уехала назад.",
            example = "Nobody was home to take the parcel, so the website shows a missed delivery.",
            exampleNative = "Дома некому было принять посылку, поэтому на сайте указана missed delivery.",
            pos = "noun", semanticGroup = "city_delivery",
            fillInBlankExclusions = listOf(36706L, 36708L, 36709L),
            fillInBlankDistractors = listOf("court summons", "speeding ticket", "parking violation", "referral letter", "flight delay", "traffic jam", "job offer", "phone bill", "lease term", "power cut", "water leak", "weather warning", "concert ticket", "bank holiday", "dental appointment", "driving test", "train strike", "house fire"),
            quizConflicts = listOf(36706L)),

        // ── city_clinic (5) ───────────────────────────────────────────────

        WordEntity(id = 36711, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "clinic", transliteration = "[ˈklɪnɪk]", translation = "поликлиника / медицинский центр",
            definition = "A small health centre where people see a doctor without staying overnight.",
            definitionNative = "Место, куда приходят к врачу и в тот же день уходят домой.",
            example = "The nurse at the clinic measured my blood pressure and sent me to the doctor.",
            exampleNative = "Медсестра в clinic измерила мне давление и отправила меня к врачу.",
            pos = "noun", semanticGroup = "city_clinic",
            fillInBlankExclusions = listOf(36712L),
            fillInBlankDistractors = listOf("post office", "bank", "library", "town hall", "bakery", "butcher's", "hairdresser's", "launderette", "petrol station", "car wash", "bus stop", "cinema", "theatre", "museum", "zoo", "garage", "stadium", "toy shop"),
            quizConflicts = listOf(36712L, 36713L)),

        WordEntity(id = 36712, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "primary care", transliteration = "[ˈpraɪˌmɛri kɛr]", translation = "первичная медицинская помощь",
            definition = "Treatment from your local doctor for colds, coughs and other everyday problems.",
            definitionNative = "Лечение у обычного районного врача, к которому идут с простудой или кашлем.",
            example = "A family doctor provides primary care, while surgeons work in large hospitals.",
            exampleNative = "Семейный врач оказывает primary care, а хирурги работают в больших больницах.",
            pos = "noun", semanticGroup = "city_clinic",
            fillInBlankExclusions = listOf(36711L, 36713L, 36714L, 36715L),
            fillInBlankDistractors = listOf("legal advice", "tax advice", "technical support", "roadside assistance", "home delivery", "internet access", "public transport", "fire protection", "pest control", "street cleaning", "car insurance", "currency exchange", "gas supply", "higher education", "military training", "food delivery", "hotel accommodation", "live entertainment"),
            quizConflicts = listOf(36713L, 36711L)),

        WordEntity(id = 36713, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "walk-in", transliteration = "[ˈwɔk ɪn]", translation = "без предварительной записи (о приёме)",
            definition = "Open to anyone who just turns up, with no appointment needed.",
            definitionNative = "Такой, куда можно прийти к врачу просто так, не договариваясь о времени.",
            example = "With the clinic's walk-in service, you can see a doctor without an appointment.",
            exampleNative = "Благодаря приёму walk-in в поликлинике можно попасть к врачу, не записываясь заранее.",
            pos = "adjective", semanticGroup = "city_clinic",
            fillInBlankExclusions = listOf(36712L, 36714L),
            fillInBlankDistractors = listOf("delivery", "courier", "postal", "banking", "parking", "laundry", "repair", "removal", "catering", "breakdown", "dry-cleaning", "car-hire", "babysitting", "pet-sitting", "window-cleaning", "gardening", "dating", "wedding"),
            quizConflicts = listOf(36712L, 36711L)),

        WordEntity(id = 36714, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "referral letter", transliteration = "[rɪˈfɜrəl ˈlɛtər]", translation = "направление к специалисту",
            definition = "A short note from one doctor that sends you to another, more specialised one.",
            definitionNative = "Бумага от терапевта, с которой идёшь к другому врачу, например к кардиологу.",
            example = "My doctor wrote a referral letter so that I could see a heart specialist.",
            exampleNative = "Мой врач написал referral letter, чтобы я мог попасть к кардиологу.",
            pos = "noun", semanticGroup = "city_clinic",
            fillInBlankExclusions = listOf(36712L, 36713L, 36715L),
            fillInBlankDistractors = listOf("love letter", "job advert", "parking ticket", "phone bill", "thank-you card", "birthday card", "resignation letter", "newspaper article", "shopping list", "restaurant review", "travel guide", "postcard", "poem", "song", "crime novel", "film script", "bedtime story", "blog post")),

        WordEntity(id = 36715, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "co-pay", transliteration = "[ˈkoʊ peɪ]", translation = "доплата пациента (по страховке)",
            definition = "A small fixed sum you give at each doctor's visit; your insurance covers the rest.",
            definitionNative = "Небольшая сумма, которую больной сам отдаёт за визит к врачу, остальное покрывает полис.",
            example = "My insurance covers most of each visit, but the clinic charges me a small co-pay.",
            exampleNative = "Моя страховка покрывает большую часть стоимости визита, но клиника берёт с меня небольшую co-pay.",
            pos = "noun", semanticGroup = "city_clinic",
            fillInBlankExclusions = listOf(36712L, 36714L),
            quizConflicts = listOf(36703L),
            fillInBlankDistractors = listOf("salary", "pension", "refund", "discount", "bonus", "prize", "scholarship", "loan", "receipt", "prescription", "signature", "vaccine", "bandage", "plaster", "thermometer", "leaflet", "referral")),

        // ── city_traffic_law (5) ──────────────────────────────────────────

        WordEntity(id = 36716, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "speeding ticket", transliteration = "[ˈspidɪŋ ˈtɪkɪt]", translation = "штраф за превышение скорости",
            definition = "An official fine given to a driver who drove faster than allowed.",
            definitionNative = "Бумага, по которой водитель платит за слишком быструю езду.",
            example = "He was driving at twice the limit, so the police gave him a speeding ticket.",
            exampleNative = "Он ехал вдвое быстрее разрешённого, поэтому полиция выписала ему speeding ticket.",
            pos = "noun", semanticGroup = "city_traffic_law",
            fillInBlankExclusions = listOf(36717L, 36718L, 36719L, 36720L),
            fillInBlankDistractors = listOf("bus ticket", "train ticket", "travel pass", "boarding pass", "refund", "discount", "gift voucher", "referral letter", "library card", "concert ticket", "raffle ticket", "gold medal", "pay rise", "loan", "parcel", "birthday card", "haircut", "free lunch"),
            quizConflicts = listOf(36717L, 36718L)),

        WordEntity(id = 36717, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "penalty points", transliteration = "[ˈpɛnəlti pɔɪnts]", translation = "штрафные баллы (на водительских правах)",
            definition = "Marks on a driving licence for breaking road rules; too many, and you can't drive.",
            definitionNative = "Отметки за нарушения на дороге: накопишь много — и за руль нельзя.",
            example = "Speeding past a school put three penalty points on his driving licence.",
            exampleNative = "За превышение скорости у школы ему записали три penalty points в водительские права.",
            pos = "noun", semanticGroup = "city_traffic_law",
            fillInBlankExclusions = listOf(36716L, 36718L),
            quizConflicts = listOf(36716L, 36718L),
            fillInBlankDistractors = listOf("gold medals", "house keys", "phone numbers", "birthday cards", "bus tickets", "bank notes", "shopping lists", "spare tyres", "seat belts", "road signs", "traffic lights", "parking meters", "train tickets", "petrol pumps", "job offers", "love letters", "film stars")),

        WordEntity(id = 36718, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "parking violation", transliteration = "[ˈpɑrkɪŋ ˌvaɪəˈleɪʃən]", translation = "нарушение правил парковки",
            definition = "Leaving a car where it's not allowed, for example in front of someone's gate.",
            definitionNative = "Поступок водителя, оставившего машину там, где нельзя, — например, у чужих ворот.",
            example = "He blocked the hospital gates with his car and was fined for a parking violation.",
            exampleNative = "Он перегородил машиной ворота больницы, и его оштрафовали за parking violation.",
            pos = "noun", semanticGroup = "city_traffic_law",
            fillInBlankExclusions = listOf(36716L, 36717L, 36719L, 36720L),
            quizConflicts = listOf(36716L, 36717L),
            fillInBlankDistractors = listOf("missed delivery", "lost parcel", "phone bill", "security deposit", "referral letter", "bank transfer", "driving lesson", "traffic light", "boarding pass", "hotel booking", "water leak", "power cut", "phone call", "job interview", "dental check-up", "haircut", "birthday party", "family dinner")),

        WordEntity(id = 36719, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "traffic camera", transliteration = "[ˈtræfɪk ˈkæmərə]", translation = "дорожная камера (фиксирующая нарушения)",
            definition = "A device on the road that takes photos of cars breaking driving rules.",
            definitionNative = "Прибор над трассой, который снимает машины, едущие слишком быстро или на красный.",
            example = "The traffic camera took a photo of his number plate as he sped past.",
            exampleNative = "Когда он промчался мимо, traffic camera сфотографировала его номерной знак.",
            pos = "noun", semanticGroup = "city_traffic_law",
            fillInBlankExclusions = listOf(36716L, 36718L, 36720L),
            fillInBlankDistractors = listOf("traffic light", "road sign", "parking meter", "petrol pump", "street lamp", "speed bump", "zebra crossing", "roundabout", "traffic cone", "bus stop", "motorway bridge", "parcel locker", "water meter", "postbox", "steering wheel", "seat belt", "car horn", "windscreen wiper")),

        WordEntity(id = 36720, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "court summons", transliteration = "[kɔrt ˈsʌmənz]", translation = "повестка в суд",
            definition = "An official paper ordering a person to appear before a judge on a set day.",
            definitionNative = "Официальная бумага: в назначенный день ты обязан прийти на слушание дела.",
            example = "Ignoring a court summons is a bad idea: the judge can fine you for not coming.",
            exampleNative = "Не стоит игнорировать court summons: за неявку судья может вас оштрафовать.",
            pos = "noun", semanticGroup = "city_traffic_law",
            fillInBlankExclusions = listOf(36716L, 36717L, 36718L),
            fillInBlankDistractors = listOf("phone bill", "referral letter", "wedding invitation", "job advert", "receipt", "library card", "train ticket", "bus timetable", "love letter", "birthday card", "postcard", "holiday brochure", "weather forecast", "shopping list", "crossword", "recipe", "menu")),

        // ── city_utilities (5) ────────────────────────────────────────────

        WordEntity(id = 36721, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "utility bill", transliteration = "[juˈtɪləti bɪl]", translation = "счёт за коммунальные услуги",
            definition = "A monthly paper showing how much you owe for water, gas or power.",
            definitionNative = "Ежемесячная бумага о том, сколько заплатить за воду, газ и свет.",
            example = "Our utility bill is always higher in winter because we use more gas and electricity.",
            exampleNative = "Наш utility bill зимой всегда больше, потому что мы тратим больше газа и электричества.",
            pos = "noun", semanticGroup = "city_utilities",
            fillInBlankExclusions = listOf(36722L, 36723L, 36725L),
            fillInBlankDistractors = listOf("security deposit", "lease term", "house number", "phone number", "postcode", "bank account", "front door", "doorstep", "landlord", "letterbox", "parking space", "garden fence", "roof", "ceiling", "kitchen table", "washing machine", "doorbell", "bookshelf"),
            quizConflicts = listOf(36723L)),

        WordEntity(id = 36722, setId = 367, languagePair = "en-ru", rarity = "RARE",
            original = "water meter", transliteration = "[ˈwɔtər ˈmitər]", translation = "счётчик воды",
            definition = "A small device that shows how many litres your home has used.",
            definitionNative = "Маленький прибор у трубы, который показывает, сколько литров ты израсходовал.",
            example = "The water meter shows that we used two hundred litres yesterday.",
            exampleNative = "На water meter видно, что вчера мы израсходовали двести литров.",
            pos = "noun", semanticGroup = "city_utilities",
            fillInBlankExclusions = listOf(36721L, 36723L, 36725L),
            fillInBlankDistractors = listOf("thermometer", "barometer", "parking meter", "smoke alarm", "light switch", "radiator", "speedometer", "alarm clock", "wall clock", "stopwatch", "compass", "calendar", "doorbell", "traffic camera", "weather forecast", "bathroom mirror", "road map", "television guide")),

        WordEntity(id = 36723, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "electricity tariff", transliteration = "[ɪˌlɛkˈtrɪsəti ˈtɛrəf]", translation = "тариф на электроэнергию",
            definition = "The price per unit of power that a company charges its customers.",
            definitionNative = "Цена, по которой компания продаёт каждый киловатт-час.",
            example = "On our electricity tariff, it's cheaper to run the washing machine at night.",
            exampleNative = "По нашему electricity tariff ночью включать стиральную машину дешевле.",
            pos = "noun", semanticGroup = "city_utilities",
            fillInBlankExclusions = listOf(36721L, 36722L, 36724L, 36725L),
            fillInBlankDistractors = listOf("water meter", "security deposit", "lease term", "home loan", "internet provider", "parking permit", "travel pass", "library card", "speeding ticket", "bus route", "school timetable", "doorstep", "front door", "kitchen floor", "garden path", "shopping list", "family calendar", "restaurant menu"),
            quizConflicts = listOf(36721L)),

        WordEntity(id = 36724, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "internet provider", transliteration = "[ˈɪntərˌnɛt prəˈvaɪdər]", translation = "интернет-провайдер",
            definition = "A company you pay every month so that you can get online at home.",
            definitionNative = "Компания, через которую твой компьютер и телефон дома выходят в сеть.",
            example = "Our internet provider promised us faster downloads, but online films still freeze.",
            exampleNative = "Наш internet provider обещал нам более быструю загрузку, но фильмы онлайн всё равно зависают.",
            pos = "noun", semanticGroup = "city_utilities",
            fillInBlankExclusions = listOf(36723L, 36725L),
            fillInBlankDistractors = listOf("electricity supplier", "water company", "removal company", "estate agent", "travel agent", "bank manager", "courier", "postman", "plumber", "window cleaner", "car mechanic", "taxi driver", "bus driver", "family doctor", "dentist", "hairdresser", "babysitter", "driving instructor")),

        WordEntity(id = 36725, setId = 367, languagePair = "en-ru", rarity = "EPIC",
            original = "garbage collection", transliteration = "[ˈɡɑrbəʤ kəˈlɛkʃən]", translation = "вывоз мусора",
            definition = "The city service that takes away rubbish from streets and yards each week.",
            definitionNative = "Городская служба: рано утром приезжает машина и опустошает контейнеры во дворе.",
            example = "The bins are overflowing because garbage collection was cancelled this week.",
            exampleNative = "Мусорные баки переполнены, потому что на этой неделе отменили garbage collection.",
            pos = "noun", semanticGroup = "city_utilities",
            fillInBlankExclusions = listOf(36721L, 36723L, 36724L),
            fillInBlankDistractors = listOf("window cleaning", "mail delivery", "home delivery", "same-day delivery", "primary care", "jury service", "internet banking", "car insurance", "football training", "swimming practice", "driving practice", "band practice", "choir rehearsal", "yoga class", "quiz night", "karaoke night", "parents' evening", "judo training")),
    )
}
