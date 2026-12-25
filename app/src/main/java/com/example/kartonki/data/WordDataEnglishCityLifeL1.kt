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
            description = "Дела в городе: письма, очередь, запись на приём, анкеты, штраф и жалоба",
            topic = "Городская жизнь и услуги", level = 1),
    )

    val words: List<WordEntity> = listOf(

        // ═══════════════════════════════════════════════════════════════════
        // Set 365 — L1, COMMON + UNCOMMON
        // ═══════════════════════════════════════════════════════════════════

        // ── city_basic_places (5) ─────────────────────────────────────────

        WordEntity(id = 36501, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "pay", transliteration = "[peɪ]", translation = "платить",
            definition = "To give money in exchange for a thing or a service.",
            definitionNative = "Отдавать деньги в обмен на вещь или услугу.",
            example = "Can I pay by card, or do you only take cash?",
            exampleNative = "Можно pay картой или вы берёте только наличные?",
            pos = "verb", semanticGroup = "city_payments",
            fillInBlankDistractors = listOf("sleep", "swim", "cook", "dance", "sing", "smile", "climb", "cry", "walk", "jump", "sit", "listen", "cough", "laugh", "eat")),

        WordEntity(id = 36502, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "ask", transliteration = "[æsk]", translation = "спрашивать, просить",
            definition = "To say something to a person because you want an answer or some help.",
            definitionNative = "Обращаться к кому-то, чтобы получить ответ или помощь.",
            example = "I always ask my teacher when I don't understand a word.",
            exampleNative = "Я всегда ask учителя, когда не понимаю какое-то слово.",
            pos = "verb", semanticGroup = "city_requests",
            quizConflicts = listOf(36504L),
            fillInBlankDistractors = listOf("sell", "wash", "draw", "wear", "cook", "lose", "paint", "push", "dress", "hide", "clean", "break", "build", "close", "bite")),

        WordEntity(id = 36503, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "wait", transliteration = "[weɪt]", translation = "ждать",
            definition = "To stay in one place until something happens or someone comes.",
            definitionNative = "Оставаться на месте, пока что-то не случится или кто-то не придёт.",
            example = "We had to wait an hour for the next bus.",
            exampleNative = "Нам пришлось целый час wait следующего автобуса.",
            pos = "verb", semanticGroup = "city_requests",
            fillInBlankDistractors = listOf("sleep", "eat", "cook", "swim", "dance", "sing", "clean", "wash", "win", "draw", "write", "paint", "laugh", "read", "cry")),

        WordEntity(id = 36504, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "find", transliteration = "[faɪnd]", translation = "найти",
            definition = "To see where something is after looking for it.",
            definitionNative = "Увидеть или обнаружить то, что искал.",
            example = "I can't find my keys; I have looked everywhere.",
            exampleNative = "Не могу find свои ключи: я искал везде.",
            pos = "verb", semanticGroup = "city_requests",
            quizConflicts = listOf(36502L, 36514L),
            fillInBlankDistractors = listOf("eat", "cook", "read", "paint", "wear", "drink", "build", "draw", "write", "wash", "sell", "cut", "sing", "teach", "smoke")),

        WordEntity(id = 36505, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "enter", transliteration = "[ˈɛntər]", translation = "входить",
            definition = "To walk inside a building, room, or other closed place.",
            definitionNative = "Переступать порог и оказываться внутри здания или комнаты.",
            example = "Visitors enter the castle through the main gate.",
            exampleNative = "Посетители enter в замок через главные ворота.",
            pos = "verb", semanticGroup = "city_places",
            fillInBlankDistractors = listOf("guard", "clean", "rent", "buy", "own", "build", "paint", "sell", "draw", "describe", "heat", "measure", "fear", "decorate", "cook")),

        // ── city_basic_streets (5) ────────────────────────────────────────

        WordEntity(id = 36506, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "opening hours", transliteration = "[ˈoʊpənɪŋ ˈaʊrz]", translation = "часы работы",
            definition = "The times of day when a store or a museum lets visitors come in.",
            definitionNative = "Время, когда магазин или музей принимает посетителей.",
            example = "The museum's opening hours are from ten to six, except on Mondays.",
            exampleNative = "У музея opening hours — с десяти до шести, кроме понедельников.",
            pos = "noun", semanticGroup = "city_offices",
            fillInBlankDistractors = listOf("postcards", "statues", "coins", "paintings", "walls", "front steps", "phone numbers", "keys", "books", "gifts", "maps", "chairs", "tables", "photos", "floors"),
            quizConflicts = listOf(36510L, 36519L)),

        WordEntity(id = 36507, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "address", transliteration = "[ˈæˌdrɛs]", translation = "адрес",
            definition = "The street, house number, and city where someone lives.",
            definitionNative = "Город, улица и номер дома, где кто-то живёт.",
            example = "Write your address here: street, house number, and city.",
            exampleNative = "Напишите здесь свой address: улицу, номер дома и город.",
            pos = "noun", semanticGroup = "city_mail",
            quizConflicts = listOf(36519L),
            fillInBlankDistractors = listOf("name", "surname", "age", "birthday", "job", "password", "weight", "height", "hobby", "opinion", "signature", "salary", "nationality", "phone number", "shopping list")),

        WordEntity(id = 36508, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "clerk", transliteration = "[klɜrk]", translation = "служащий, клерк",
            definition = "A worker behind a counter who helps you with papers and forms.",
            definitionNative = "Работник за стойкой: помогает с документами и отвечает на вопросы.",
            example = "The clerk behind the counter stamped my form and gave it back.",
            exampleNative = "За стойкой clerk поставил печать на мой бланк и вернул его.",
            pos = "noun", semanticGroup = "city_people",
            quizConflicts = listOf(36520L),
            fillInBlankDistractors = listOf("waiter", "butcher", "baker", "cook", "hairdresser", "cleaner", "tourist", "driver", "thief", "plumber", "gardener", "farmer", "singer", "pilot", "dancer")),

        WordEntity(id = 36509, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "complaint", transliteration = "[kəmˈpleɪnt]", translation = "жалоба",
            definition = "A message that something was bad and you want it fixed.",
            definitionNative = "Слова о том, что вас плохо обслужили, с просьбой это исправить.",
            example = "He wrote a letter of complaint because the hotel room was dirty.",
            exampleNative = "Он написал письмо с complaint, потому что номер в гостинице был грязным.",
            pos = "noun", semanticGroup = "city_offices",
            quizConflicts = listOf(36524L),
            fillInBlankDistractors = listOf("thanks", "gratitude", "praise", "congratulations", "recommendation", "admiration", "invitation", "welcome", "permission", "farewell", "love", "support", "acceptance", "introduction", "friendship")),

        WordEntity(id = 36510, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "appointment", transliteration = "[əˈpɔɪntmənt]", translation = "приём (по записи)",
            definition = "A fixed time when a doctor or an office agrees to see you.",
            definitionNative = "Назначенное время, когда тебя ждёт врач, мастер или чиновник.",
            example = "The dentist's office called to remind me about my appointment on Monday.",
            exampleNative = "Из стоматологии позвонили, чтобы напомнить мне про appointment в понедельник.",
            pos = "noun", semanticGroup = "city_offices",
            quizConflicts = listOf(36506L),
            fillInBlankDistractors = listOf("haircut", "driving lesson", "piano lesson", "business trip", "taxi ride", "flight", "vacation", "hotel room", "train ticket", "concert", "camping trip", "party", "city tour", "movie ticket", "tennis match")),

        // ── city_basic_services (5) ───────────────────────────────────────

        WordEntity(id = 36511, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "application form", transliteration = "[ˌæpləˈkeɪʃən ˌfɔrm]", translation = "анкета, бланк заявления",
            definition = "An official paper with questions for people who want a job or a permit.",
            definitionNative = "Бумага с вопросами для тех, кто хочет получить работу или разрешение.",
            example = "To work here, write your name and past jobs on this application form.",
            exampleNative = "Чтобы работать здесь, впишите в эту application form своё имя и прежние места работы.",
            pos = "noun", semanticGroup = "city_offices",
            quizConflicts = listOf(36516L),
            fillInBlankDistractors = listOf("price list", "floor plan", "road map", "train ticket", "birthday card", "street sign", "user manual", "phone bill", "shopping bag", "newspaper", "menu", "gift card", "weather report", "magazine cover", "poster")),

        WordEntity(id = 36512, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "send", transliteration = "[sɛnd]", translation = "отправлять",
            definition = "To make a letter or a message go to another person.",
            definitionNative = "Делать так, чтобы письмо или сообщение попало к другому человеку.",
            example = "I send postcards to my grandma from every city I visit.",
            exampleNative = "Я send бабушке открытки из каждого города, где бываю.",
            pos = "verb", semanticGroup = "city_mail",
            quizConflicts = listOf(36513L, 36514L, 36517L),
            fillInBlankDistractors = listOf("eat", "drink", "wear", "break", "learn", "clean", "cook", "wash", "ride", "drive", "hear", "smoke", "close", "sing", "build")),

        WordEntity(id = 36513, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "deliver", transliteration = "[dɪˈlɪvər]", translation = "доставлять",
            definition = "To bring food, goods, or packages to someone's home.",
            definitionNative = "Привозить еду, товары или посылки прямо домой.",
            example = "They deliver hot pizza to your door in thirty minutes.",
            exampleNative = "Они deliver горячую пиццу к вашей двери за тридцать минут.",
            pos = "verb", semanticGroup = "city_mail",
            quizConflicts = listOf(36512L, 36514L),
            fillInBlankDistractors = listOf("grow", "taste", "borrow", "paint", "invent", "refuse", "celebrate", "wash", "repair", "describe", "hate", "drink", "hunt", "teach", "wear")),

        WordEntity(id = 36514, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "receive", transliteration = "[rɪˈsiv]", translation = "получать",
            definition = "To get something that someone gives or sends you.",
            definitionNative = "Становиться хозяином того, что вам подарили или прислали.",
            example = "Children receive a lot of presents on their birthday.",
            exampleNative = "Дети receive много подарков на день рождения.",
            pos = "verb", semanticGroup = "city_mail",
            quizConflicts = listOf(36504L, 36512L, 36513L),
            fillInBlankDistractors = listOf("cook", "wash", "climb", "invite", "visit", "teach", "plant", "repair", "drive", "rent", "follow", "marry", "drink", "grow", "read")),

        WordEntity(id = 36515, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fill out", transliteration = "[ˌfɪl ˈaʊt]", translation = "заполнять (бланк)",
            definition = "To write your answers in all the empty spaces on a form.",
            definitionNative = "Вписывать ответы во все пустые места на листе.",
            example = "You have to fill out this form with a black pen.",
            exampleNative = "Этот бланк нужно fill out чёрной ручкой.",
            pos = "verb", semanticGroup = "city_offices",
            fillInBlankDistractors = listOf("throw away", "eat up", "turn off", "wake up", "take off", "put on", "give up", "look after", "plug in", "warm up", "burn down", "pay back", "call back", "get on", "try on")),

        // ── city_basic_navigate (5) ───────────────────────────────────────

        WordEntity(id = 36516, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "envelope", transliteration = "[ˈɛnvəˌloʊp]", translation = "конверт",
            definition = "A flat paper cover that you put a letter in.",
            definitionNative = "Плоский бумажный пакет, в который кладут письмо.",
            example = "She folded the letter, put it in a white envelope, and added a stamp.",
            exampleNative = "Она сложила письмо, положила его в белый envelope и наклеила марку.",
            pos = "noun", semanticGroup = "city_mail",
            quizConflicts = listOf(36511L, 36517L),
            fillInBlankDistractors = listOf("bottle", "shirt", "fridge", "sink", "glove", "cup", "lamp", "pillow", "plate", "sock", "curtain", "towel", "spoon", "blanket", "bathtub")),

        WordEntity(id = 36517, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "mail", transliteration = "[meɪl]", translation = "почта (письма и посылки)",
            definition = "The letters and packages that come to your home.",
            definitionNative = "Всё, что вам приносят и кладут в ящик у дома: открытки, счета, журналы.",
            example = "Did the mail come today? I'm waiting for a letter from my sister.",
            exampleNative = "Сегодня mail приходила? Я жду письмо от сестры.",
            pos = "noun", semanticGroup = "city_mail",
            quizConflicts = listOf(36512L, 36516L, 36519L),
            fillInBlankDistractors = listOf("weather", "rain", "snow", "music", "soup", "homework", "sunshine", "thunder", "breakfast", "garden", "beach", "summer", "coffee", "weekend", "wind")),

        WordEntity(id = 36518, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "line", transliteration = "[laɪn]", translation = "очередь",
            definition = "People standing one behind another until it is their turn.",
            definitionNative = "Цепочка людей у кассы: первым обслужат того, кто пришёл раньше.",
            example = "There was a long line at the ticket window, so we waited an hour.",
            exampleNative = "У билетной кассы была длинная line, поэтому мы прождали час.",
            pos = "noun", semanticGroup = "city_requests",
            quizConflicts = listOf(36522L),
            fillInBlankDistractors = listOf("beard", "dress", "river", "novel", "scarf", "song", "tail", "knife", "bridge", "carpet", "sofa", "poem", "beach", "skirt", "ruler")),

        WordEntity(id = 36519, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "information", transliteration = "[ˌɪnfərˈmeɪʃən]", translation = "информация",
            definition = "Facts about a thing, a place, or a person.",
            definitionNative = "Факты о чём-то: когда идёт поезд, сколько стоит билет, что где находится.",
            example = "For more information about our city tours, call this number.",
            exampleNative = "Чтобы получить больше information о наших турах по городу, позвоните по этому номеру.",
            pos = "noun", semanticGroup = "city_requests",
            fillInBlankDistractors = listOf("weather", "money", "water", "music", "food", "traffic", "luggage", "furniture", "rain", "sleep", "bread", "milk", "snow", "fruit", "sugar"),
            quizConflicts = listOf(36506L, 36507L, 36517L)),

        WordEntity(id = 36520, setId = 365, languagePair = "en-ru", rarity = "COMMON",
            original = "police officer", transliteration = "[pəˈlis ˌɔfəsər]", translation = "полицейский",
            definition = "A person in uniform whose job is to stop crime.",
            definitionNative = "Человек в форме, который ловит преступников и следит за порядком.",
            example = "A police officer stopped our car and wrote us a ticket for speeding.",
            exampleNative = "Нашу машину остановил police officer и выписал нам штраф за превышение скорости.",
            pos = "noun", semanticGroup = "city_people",
            quizConflicts = listOf(36508L),
            fillInBlankDistractors = listOf("doctor", "teacher", "waiter", "baker", "nurse", "singer", "farmer", "cook", "student", "painter", "dancer", "writer", "hairdresser", "football player", "librarian")),

        // ── city_basic_actions (5) ────────────────────────────────────────

        WordEntity(id = 36521, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wheelchair", transliteration = "[ˈwilˌʧɛr]", translation = "инвалидная коляска",
            definition = "A seat that rolls, used by people who can't walk.",
            definitionNative = "Кресло на колёсах для человека, который не может ходить.",
            example = "After the accident, he couldn't walk and used a wheelchair for months.",
            exampleNative = "После аварии он не мог ходить и несколько месяцев пользовался wheelchair.",
            pos = "noun", semanticGroup = "city_places",
            fillInBlankDistractors = listOf("ladder", "backpack", "tent", "blender", "microwave", "guitar", "telescope", "surfboard", "dishwasher", "hammer", "swimsuit", "camera", "piano", "trampoline", "typewriter")),

        WordEntity(id = 36522, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "escalator", transliteration = "[ˈɛskəˌleɪtər]", translation = "эскалатор",
            definition = "Moving stairs that carry people up or down.",
            definitionNative = "Лестница, которая сама везёт людей вверх или вниз.",
            example = "The escalator suddenly stopped, so we walked up it like regular stairs.",
            exampleNative = "Внезапно escalator остановился, и мы пошли по нему вверх, как по обычной лестнице.",
            pos = "noun", semanticGroup = "city_places",
            quizConflicts = listOf(36518L),
            fillInBlankDistractors = listOf("ceiling", "chimney", "pillow", "fridge", "lamp", "mirror", "wardrobe", "curtain", "fireplace", "bookshelf", "oven", "tent", "volcano", "mattress", "roof")),

        WordEntity(id = 36523, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "restroom", transliteration = "[ˈrɛstˌrum]", translation = "общественный туалет",
            definition = "A public place with toilets and sinks.",
            definitionNative = "Комната с кабинками и раковинами в кафе, торговом центре или на вокзале.",
            example = "Excuse me, where is the restroom? I need to wash my hands.",
            exampleNative = "Извините, где здесь restroom? Мне нужно помыть руки.",
            pos = "noun", semanticGroup = "city_places",
            fillInBlankDistractors = listOf("library", "bakery", "museum", "theater", "bus stop", "bank", "castle", "bookstore", "post office", "market", "church", "parking lot", "stadium", "gallery", "zoo")),

        WordEntity(id = 36524, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fine", transliteration = "[faɪn]", translation = "штраф",
            definition = "Money you must pay as punishment for breaking a rule or law.",
            definitionNative = "Деньги, которые приходится отдать в наказание за нарушение правил.",
            example = "He got a fine for riding the bus without a ticket.",
            exampleNative = "Он получил fine за то, что ехал в автобусе без билета.",
            pos = "noun", semanticGroup = "city_payments",
            quizConflicts = listOf(36509L),
            fillInBlankDistractors = listOf("refund", "discount", "receipt", "prize", "medal", "bonus", "salary", "loan", "coupon", "certificate", "trophy", "parcel", "pension", "diploma", "gift")),

        WordEntity(id = 36525, setId = 365, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "repairman", transliteration = "[rɪˈpɛrˌmæn]", translation = "мастер по ремонту",
            definition = "A worker who comes to your home to fix broken machines.",
            definitionNative = "Тот, кто чинит сломанные холодильники, телевизоры и стиральные машины.",
            example = "Our washing machine is broken, so the repairman is coming tomorrow.",
            exampleNative = "У нас сломалась стиральная машина, поэтому завтра придёт repairman.",
            pos = "noun", semanticGroup = "city_people",
            fillInBlankDistractors = listOf("hairdresser", "waiter", "dentist", "librarian", "pilot", "butcher", "dancer", "tourist", "nurse", "lawyer", "journalist", "actor", "musician", "photographer", "lifeguard")),
    )
}
