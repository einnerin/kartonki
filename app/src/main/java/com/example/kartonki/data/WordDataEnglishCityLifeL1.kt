package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Городская жизнь и услуги (level 1, базовый).
 *
 * Set 365: «Городская жизнь и услуги: основы» — самая простая бытовая лексика
 * для ориентации в городе и обращения за услугами (A1, COMMON-доминантный сет).
 *
 * Распределение редкости: 13 COMMON + 12 UNCOMMON — два смежных уровня шкалы.
 *
 * Тема «Городская жизнь и услуги» новая для en-ru — same-topic дублей быть не может.
 * Кросс-топиковые пересечения с темами «Транспорт» (set 19), «Финансы» (343)
 * и «Шоппинг» (348-350) проверены и устранены: заведомо «городские» термины
 * (clerk, complaint, opening hours, business card, appointment, enter) выбраны
 * вместо receipt/queue/cashier/return из шоппинга.
 *
 * SemanticGroups (5 × 5):
 *   city_basic_places   — bank, post office, pharmacy, supermarket, library
 *   city_basic_streets  — street, sidewalk, traffic light, bus stop, crosswalk
 *   city_basic_services — clerk, complaint, opening hours, business card, appointment
 *   city_basic_navigate — address, sign, map, direction, corner
 *   city_basic_actions  — pay, ask, wait, find, enter
 *
 * Word IDs: 36501..36525 (setId × 100 + position).
 *
 * isFillInBlankSafe = false для всех слов: набор полностью бытовой,
 * пропуск часто получается слишком общим («I went to the ___»);
 * квалифицировать через runtime-pipeline FILL_IN_BLANK exclusions
 * можно после фиксации содержимого набора.
 */
object WordDataEnglishCityLifeL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 365, languagePair = "en-ru", orderIndex = 365,
            name = "Городская жизнь и услуги",
            description = "Базовая лексика: банк, почта, аптека, остановка, простые услуги",
            topic = "Городская жизнь и услуги", level = 1),
    )

    val words: List<WordEntity> = listOf(

        // ═══════════════════════════════════════════════════════════════════
        // Set 365 — L1, COMMON + UNCOMMON
        // ═══════════════════════════════════════════════════════════════════

        // ── city_basic_places (5) ─────────────────────────────────────────

        WordEntity(id = 36501, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "bank", transliteration = "[bæŋk]", translation = "банк",
            definition = "A building where people keep their money safely and take some out.",
            definitionNative = "Здание, куда люди приносят деньги, чтобы хранить, и где их потом снимают.",
            example = "I keep my money in a bank, not under my bed.",
            exampleNative = "Я храню деньги в bank, а не под кроватью.",
            pos = "noun", semanticGroup = "city_basic_places", fillInBlankExclusions = listOf(36502L, 36503L, 36504L, 36505L),
            fillInBlankDistractors = listOf("supermarket", "pharmacy", "library", "bakery", "school", "cinema", "café", "park", "museum", "hospital", "theatre", "gym", "church", "restaurant", "zoo", "stadium", "bookshop"),
            quizConflicts = listOf(36502L)),

        WordEntity(id = 36502, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "post office", transliteration = "[poʊst ˈɔfɪs]", translation = "почта",
            definition = "A place where you send letters and parcels to other towns.",
            definitionNative = "Место, откуда отправляют письма и посылки в другие города.",
            example = "She went to the post office to send a parcel and buy stamps.",
            exampleNative = "Она пошла в post office, чтобы отправить посылку и купить марки.",
            pos = "noun", semanticGroup = "city_basic_places", fillInBlankExclusions = listOf(36501L, 36503L, 36504L, 36505L),
            fillInBlankDistractors = listOf("library", "pharmacy", "bakery", "cinema", "museum", "hospital", "gym", "swimming pool", "zoo", "theatre", "restaurant", "beach", "playground", "butcher's", "hairdresser's", "church", "stadium", "park"),
            quizConflicts = listOf(36501L)),

        WordEntity(id = 36503, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "pharmacy", transliteration = "[ˈfɑrməsi]", translation = "аптека",
            definition = "A shop where you can get medicine and pills if you feel sick.",
            definitionNative = "Магазин, где продают лекарства и таблетки, если человек заболел.",
            example = "I took the doctor's prescription to the pharmacy and got my pills.",
            exampleNative = "Я отнёс рецепт врача в pharmacy и получил свои таблетки.",
            pos = "noun", semanticGroup = "city_basic_places", fillInBlankExclusions = listOf(36501L, 36502L, 36504L, 36505L),
            fillInBlankDistractors = listOf("library", "bakery", "bank", "post office", "bookshop", "butcher's", "hairdresser's", "cinema", "gym", "school", "restaurant", "museum", "bus stop", "hotel", "theatre", "toy shop", "car park", "stadium"),
            quizConflicts = listOf(36504L)),

        WordEntity(id = 36504, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "supermarket", transliteration = "[ˈsupərˌmɑrkɪt]", translation = "супермаркет",
            definition = "A big self-service shop with food, drinks and household goods.",
            definitionNative = "Большой магазин самообслуживания с едой, напитками и бытовыми товарами.",
            example = "I took a trolley at the supermarket and filled it with food.",
            exampleNative = "Я взял в supermarket тележку и наполнил её продуктами.",
            pos = "noun", semanticGroup = "city_basic_places", fillInBlankExclusions = listOf(36501L, 36502L, 36503L, 36505L),
            fillInBlankDistractors = listOf("library", "bank", "post office", "cinema", "museum", "hairdresser's", "bus stop", "school", "church", "theatre", "hospital", "gym", "swimming pool", "park", "zoo", "hotel", "stadium"),
            quizConflicts = listOf(36503L)),

        WordEntity(id = 36505, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "library", transliteration = "[ˈlaɪˌbrɛri]", translation = "библиотека",
            definition = "A quiet place where you borrow books for free and read at tables.",
            definitionNative = "Тихое место, где бесплатно берут книги и читают за столами.",
            example = "I borrowed three books from the library and must return them soon.",
            exampleNative = "Я взял в library три книги и должен скоро их вернуть.",
            pos = "noun", semanticGroup = "city_basic_places", fillInBlankExclusions = listOf(36501L, 36502L, 36503L, 36504L),
            fillInBlankDistractors = listOf("bakery", "pharmacy", "supermarket", "post office", "cinema", "museum", "theatre", "bank", "restaurant", "swimming pool", "stadium", "hospital", "hotel", "bus stop", "zoo", "hairdresser's", "butcher's", "airport")),

        // ── city_basic_streets (5) ────────────────────────────────────────

        WordEntity(id = 36506, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "street", transliteration = "[strit]", translation = "улица",
            definition = "A long path between buildings where cars drive and people walk.",
            definitionNative = "Длинная полоса между домами, где едут машины и идут люди.",
            example = "Our street has twenty houses and a bus stop at the end.",
            exampleNative = "На нашей street двадцать домов, а в конце — автобусная остановка.",
            pos = "noun", semanticGroup = "city_basic_streets", fillInBlankExclusions = listOf(36507L, 36508L, 36509L, 36510L, 36520L),
            fillInBlankDistractors = listOf("park", "bridge", "school", "library", "supermarket", "station", "shop", "garden", "kitchen", "flat", "garage", "car", "office", "hotel", "roof", "classroom", "museum", "theatre"),
            quizConflicts = listOf(36516L, 36518L, 36519L, 36520L, 36507L, 36509L, 36510L)),

        WordEntity(id = 36507, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "sidewalk", transliteration = "[ˈsaɪdˌwɔk]", translation = "тротуар",
            definition = "The narrow paved strip next to the road for people on foot.",
            definitionNative = "Узкая мощёная полоса вдоль дороги — для тех, кто идёт, а не едет.",
            example = "Walk on the sidewalk, not on the road!",
            exampleNative = "Иди по sidewalk, а не по дороге!",
            pos = "noun", semanticGroup = "city_basic_streets", fillInBlankExclusions = listOf(36506L, 36508L, 36509L, 36510L, 36520L),
            fillInBlankDistractors = listOf("motorway", "railway", "runway", "roundabout", "bus lane", "train tracks", "traffic light", "roof", "ceiling", "wall", "river", "table", "lake", "sofa", "fence", "bed", "stove", "flower bed"),
            quizConflicts = listOf(36506L, 36510L)),

        WordEntity(id = 36508, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "traffic light", transliteration = "[ˈtræfɪk laɪt]", translation = "светофор",
            definition = "A box with red, yellow and green lamps that tells cars when to go.",
            definitionNative = "Коробка с красной, жёлтой и зелёной лампами — она говорит машинам, когда ехать.",
            example = "Drivers waited for the traffic light to turn green.",
            exampleNative = "Водители ждали, когда на traffic light загорится зелёный.",
            pos = "noun", semanticGroup = "city_basic_streets", fillInBlankExclusions = listOf(36506L, 36507L, 36509L, 36510L, 36517L, 36520L),
            quizConflicts = listOf(36517L, 36510L),
            fillInBlankDistractors = listOf("road sign", "street lamp", "bus stop", "sidewalk", "roundabout", "motorway", "bridge", "tunnel", "car park", "petrol station", "garage", "policeman", "bus", "taxi", "post office", "steering wheel", "number plate", "horn")),

        WordEntity(id = 36509, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "bus stop", transliteration = "[bəs stɑp]", translation = "автобусная остановка",
            definition = "A small place by the road where passengers get on and off.",
            definitionNative = "Место у дороги со скамейкой и расписанием, где пассажиры ждут свой транспорт.",
            example = "Our bus stop has a bench, a roof and a timetable.",
            exampleNative = "На нашей bus stop есть скамейка, крыша и расписание.",
            pos = "noun", semanticGroup = "city_basic_streets", fillInBlankExclusions = listOf(36501L, 36502L, 36503L, 36505L, 36506L, 36507L, 36508L, 36510L, 36520L),
            fillInBlankDistractors = listOf("street", "sidewalk", "crosswalk", "traffic light", "post office", "supermarket", "pharmacy", "bakery", "kitchen", "garden", "car", "bedroom", "bathroom", "taxi", "lift", "tent", "playground", "fridge", "balcony"),
            quizConflicts = listOf(36506L)),

        WordEntity(id = 36510, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "crosswalk", transliteration = "[ˈkrɔsˌwɔk]", translation = "пешеходный переход",
            definition = "A place with white stripes where people on foot can get over the road safely.",
            definitionNative = "Белые полосы на дороге, по которым безопасно идут с одной стороны на другую.",
            example = "She stepped onto the white stripes of the crosswalk, and the cars stopped.",
            exampleNative = "Она ступила на белые полосы crosswalk, и машины остановились.",
            pos = "noun", semanticGroup = "city_basic_streets", fillInBlankExclusions = listOf(36506L, 36507L, 36508L, 36509L, 36520L),
            fillInBlankDistractors = listOf("runway", "football pitch", "tennis court", "bus stop", "playground", "escalator", "flag", "shirt", "curtain", "tent", "umbrella", "tablecloth", "sofa", "wallpaper", "scarf", "blanket", "mattress", "towel"),
            quizConflicts = listOf(36506L, 36507L, 36508L)),

        // ── city_basic_services (5) ───────────────────────────────────────

        WordEntity(id = 36511, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "clerk", transliteration = "[klɜrk]", translation = "служащий, клерк",
            definition = "A person sitting behind a counter who helps you with documents.",
            definitionNative = "Работник, который за стойкой помогает с документами и отвечает на вопросы.",
            example = "The clerk behind the counter stamped my form and gave it back.",
            exampleNative = "Сидевший за стойкой clerk поставил печать на мой бланк и вернул его.",
            pos = "noun", semanticGroup = "city_basic_services", fillInBlankExclusions = listOf(36512L, 36513L, 36514L, 36515L),
            fillInBlankDistractors = listOf("waiter", "butcher", "baker", "cook", "hairdresser", "cleaner", "customer", "tourist", "driver", "thief", "plumber", "gardener", "firefighter", "footballer", "dentist", "farmer", "singer", "pilot")),

        WordEntity(id = 36512, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "complaint", transliteration = "[kəmˈpleɪnt]", translation = "жалоба",
            definition = "A message that something was bad and you want it fixed.",
            definitionNative = "Слова о том, что вас плохо обслужили, с просьбой это исправить.",
            example = "He wrote a letter of complaint because the hotel room was dirty.",
            exampleNative = "Он написал письмо с complaint, потому что номер в гостинице был грязным.",
            pos = "noun", semanticGroup = "city_basic_services", fillInBlankExclusions = listOf(36511L, 36513L, 36514L, 36515L),
            fillInBlankDistractors = listOf("thanks", "gratitude", "praise", "congratulations", "recommendation", "appreciation", "admiration", "invitation", "introduction", "condolence", "credit", "acceptance", "reference", "farewell", "permission", "welcome", "application")),

        WordEntity(id = 36513, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "opening hours", transliteration = "[ˈoʊpənɪŋ ˈaʊrz]", translation = "часы работы",
            definition = "The times during the day when a place lets visitors come in.",
            definitionNative = "Время в течение дня, когда заведение пускает посетителей.",
            example = "The museum's opening hours are from ten to six, except Mondays.",
            exampleNative = "У музея opening hours с десяти до шести, кроме понедельников.",
            pos = "noun", semanticGroup = "city_basic_services", fillInBlankExclusions = listOf(36511L, 36512L, 36514L, 36515L, 36516L, 36517L, 36518L, 36519L),
            fillInBlankDistractors = listOf("house rules", "phone numbers", "business cards", "street signs", "guidebooks", "old maps", "postcards", "famous portraits", "marble statues", "glass cases", "wooden floors", "ancient coins", "front steps", "monthly bills", "paintings", "book reviews"),
            quizConflicts = listOf(36515L)),

        WordEntity(id = 36514, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "business card", transliteration = "[ˈbɪznəs kɑrd]", translation = "визитная карточка, визитка",
            definition = "A small paper rectangle with someone's name and phone number on it.",
            definitionNative = "Небольшой бумажный прямоугольник с именем и телефоном человека.",
            example = "Here is my business card with my name and phone number.",
            exampleNative = "Вот моя business card с моим именем и номером телефона.",
            pos = "noun", semanticGroup = "city_basic_services", fillInBlankExclusions = listOf(36511L, 36512L, 36518L),
            quizConflicts = listOf(36516L),
            fillInBlankDistractors = listOf("credit card", "train ticket", "boarding pass", "parking ticket", "shopping list", "bus timetable", "birthday present", "house key", "coffee cup", "photo album", "recipe book", "office chair", "wedding ring", "alarm clock", "tennis racket")),

        WordEntity(id = 36515, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "appointment", transliteration = "[əˈpɔɪntmənt]", translation = "приём (по записи)",
            definition = "A fixed time when a doctor or office agrees to meet with you.",
            definitionNative = "Назначенное время, когда тебя ждёт врач, мастер или чиновник.",
            example = "I phoned the dentist and booked my next appointment for Monday.",
            exampleNative = "Я позвонил стоматологу и записался на следующий appointment на понедельник.",
            pos = "noun", semanticGroup = "city_basic_services", fillInBlankExclusions = listOf(36513L),
            fillInBlankDistractors = listOf("haircut", "driving lesson", "piano lesson", "dance class", "business trip", "taxi ride", "flight", "holiday", "hotel room", "train ticket", "cruise", "concert", "tennis match", "camping trip", "party", "city tour", "cinema ticket", "restaurant table"),
            quizConflicts = listOf(36513L)),

        // ── city_basic_navigate (5) ───────────────────────────────────────

        WordEntity(id = 36516, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "address", transliteration = "[ˈæˌdrɛs]", translation = "адрес",
            definition = "The name of the street and house number where someone lives.",
            definitionNative = "Название улицы и номер дома, где кто-то живёт.",
            example = "Write your address here: street, house number and town.",
            exampleNative = "Напиши здесь свой address: улицу, номер дома и город.",
            pos = "noun", semanticGroup = "city_basic_navigate", fillInBlankExclusions = listOf(36517L, 36518L, 36519L, 36520L),
            fillInBlankDistractors = listOf("name", "surname", "age", "birthday", "date of birth", "nationality", "signature", "job", "password", "answer", "weight", "height", "hobby", "opinion", "shopping list", "favourite colour", "school subject"),
            quizConflicts = listOf(36514L, 36506L, 36517L, 36518L)),

        WordEntity(id = 36517, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "sign", transliteration = "[saɪn]", translation = "вывеска, табличка, знак",
            definition = "A board with words or pictures that gives you information or a warning.",
            definitionNative = "Надпись или картинка у входа или у дороги, которая что-то сообщает.",
            example = "The sign on the door says the shop is closed.",
            exampleNative = "Висящая на двери sign сообщает, что магазин закрыт.",
            pos = "noun", semanticGroup = "city_basic_navigate", fillInBlankExclusions = listOf(36516L, 36518L, 36519L, 36520L),
            fillInBlankDistractors = listOf("handle", "lock", "bell", "key", "lamp", "clock", "mirror", "paint", "curtain", "coat", "hook", "glass", "spider", "towel", "shelf", "hat"),
            quizConflicts = listOf(36516L, 36508L, 36518L)),

        WordEntity(id = 36518, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "map", transliteration = "[mæp]", translation = "карта (города)",
            definition = "A flat drawing of streets that helps you find the way somewhere.",
            definitionNative = "Большой рисунок с улицами и домами, по которому понимаешь, куда идти.",
            example = "Dad opened the paper map to find the nearest station.",
            exampleNative = "Папа развернул бумажную map, чтобы найти ближайшую станцию.",
            pos = "noun", semanticGroup = "city_basic_navigate", fillInBlankExclusions = listOf(36516L, 36517L, 36519L, 36520L),
            fillInBlankDistractors = listOf("ticket", "camera", "passport", "luggage", "umbrella", "watch", "key", "lunch", "coat", "spoon", "milk", "soap", "pillow", "sandwich", "hat", "homework", "towel"),
            quizConflicts = listOf(36506L, 36516L, 36517L, 36519L)),

        WordEntity(id = 36519, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "direction", transliteration = "[dəˈrɛkʃən]", translation = "направление",
            definition = "The way something moves or points — left, right, up or down.",
            definitionNative = "Сторона, в которую кто-то движется или показывает: вверх, вниз, на север, на юг.",
            example = "The bus went in the wrong direction, away from the city centre.",
            exampleNative = "Автобус поехал в неправильном direction — прочь от центра города.",
            pos = "noun", semanticGroup = "city_basic_navigate", fillInBlankExclusions = listOf(36509L, 36516L, 36517L, 36518L, 36520L),
            fillInBlankDistractors = listOf("order", "season", "weather", "timetable", "currency", "language", "size", "colour", "costume", "mood", "style", "tone", "pocket", "bottle", "envelope", "temperature", "coat", "kitchen"),
            quizConflicts = listOf(36520L, 36506L, 36518L)),

        WordEntity(id = 36520, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "corner", transliteration = "[ˈkɔrnər]", translation = "угол",
            definition = "The point where two streets meet and you can turn either way.",
            definitionNative = "Точка, где встречаются две улицы и можно повернуть в одну из сторон.",
            example = "The bakery is on the corner where two streets meet.",
            exampleNative = "Пекарня находится на corner, где сходятся две улицы.",
            pos = "noun", semanticGroup = "city_basic_navigate", fillInBlankExclusions = listOf(36516L, 36517L, 36518L, 36519L),
            quizConflicts = listOf(36506L, 36519L),
            fillInBlankDistractors = listOf("motorway", "platform", "roof", "second floor", "balcony", "beach", "river", "farm", "coast", "mountain", "train", "boat", "lake", "wall", "ship", "staircase", "cliff")),

        // ── city_basic_actions (5) ────────────────────────────────────────

        WordEntity(id = 36521, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "pay", transliteration = "[peɪ]", translation = "платить",
            definition = "To give money in exchange for a thing or a service.",
            definitionNative = "Отдать деньги в обмен на вещь или услугу.",
            example = "Can I pay by card or do you only take cash?",
            exampleNative = "Можно pay картой или вы берёте только наличные?",
            pos = "verb", semanticGroup = "city_basic_actions", fillInBlankExclusions = listOf(36522L, 36523L, 36524L, 36525L),
            fillInBlankDistractors = listOf("ask", "call", "wait", "leave", "stay", "eat", "answer", "play", "sit", "swim", "sleep", "cook", "dance", "learn", "sing", "drive", "read", "smoke")),

        WordEntity(id = 36522, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "ask", transliteration = "[æsk]", translation = "спрашивать, просить",
            definition = "To say words to someone because you want an answer or some help.",
            definitionNative = "Обратиться к кому-то, чтобы получить ответ или помощь.",
            example = "If you don't know the way, ask a policeman for help.",
            exampleNative = "Если не знаешь дороги, ask помощи у полицейского.",
            pos = "verb", semanticGroup = "city_basic_actions", fillInBlankExclusions = listOf(36521L, 36523L, 36524L, 36525L),
            fillInBlankDistractors = listOf("forget", "ignore", "avoid", "teach", "arrest", "fight", "kick", "wash", "draw", "paint", "sell", "marry", "bite", "dress", "push", "hide", "copy")),

        WordEntity(id = 36523, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "wait", transliteration = "[weɪt]", translation = "ждать",
            definition = "To stay in one place until something happens or someone comes.",
            definitionNative = "Оставаться на одном месте, пока что-то не случится или кто-то не придёт.",
            example = "We had to wait an hour for the next bus.",
            exampleNative = "Нам пришлось час wait следующего автобуса.",
            pos = "verb", semanticGroup = "city_basic_actions", fillInBlankExclusions = listOf(36521L, 36522L, 36524L, 36525L),
            fillInBlankDistractors = listOf("ask", "enter", "finish", "read", "sleep", "eat", "cook", "swim", "dance", "sing", "clean", "jump", "sell", "wash", "win", "build")),

        WordEntity(id = 36524, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "find", transliteration = "[faɪnd]", translation = "найти",
            definition = "To see or get something you were looking for.",
            definitionNative = "Увидеть или получить то, что искал.",
            example = "I can't find my keys; I have looked everywhere.",
            exampleNative = "Не могу find свои ключи: я искал везде.",
            pos = "verb", semanticGroup = "city_basic_actions", fillInBlankExclusions = listOf(36521L, 36522L, 36523L, 36525L),
            fillInBlankDistractors = listOf("open", "close", "change", "buy", "sell", "break", "throw", "copy", "eat", "wash", "cook", "read", "paint", "wear", "drink", "build", "draw", "write")),

        WordEntity(id = 36525, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "enter", transliteration = "[ˈɛntər]", translation = "входить",
            definition = "To walk inside a building, room or other closed place.",
            definitionNative = "Пройти внутрь здания, комнаты или другого закрытого места.",
            example = "Visitors enter the castle through the main gate.",
            exampleNative = "Посетители enter в замок через главные ворота.",
            pos = "verb", semanticGroup = "city_basic_actions", fillInBlankExclusions = listOf(36521L, 36522L, 36523L, 36524L),
            fillInBlankDistractors = listOf("guard", "clean", "rent", "buy", "repair", "own", "build", "paint", "sell", "burn", "draw", "describe", "forget", "heat", "copy", "measure", "fear", "decorate")),
    )
}
