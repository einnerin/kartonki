package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Праздники и традиции (L2, UNCOMMON+RARE).
 *
 * Set 371: «Праздники и традиции» — продвинутый базовый.
 *          Украшения, поздравительные открытки, ритуалы и церемонии,
 *          подготовка мероприятия, праздничная еда.
 *
 * Слова не пересекаются с темами «Развлечения и досуг» (en-ru: 351, 352, 353)
 * и «Еда и кулинария» (en-ru: 10, 11, 12). Параллельно создаётся L1 (set 370,
 * topic = "Праздники и традиции"); из этого набора слова сюда не дублируются.
 *
 * Cross-topic совпадения с «Культура и искусство» (set 202: invitation,
 * anniversary, banner, centrepiece; set 242: garland, ceremony, ritual)
 * допустимы — это разные темы и semanticGroup-префиксы (`celebrations`
 * vs. `holidays_*`).
 *
 * Распределение редкости: 13 UNCOMMON + 12 RARE.
 *
 * SemanticGroups (5 × 5):
 *   holidays_decoration   — decoration, garland, banner, fairy lights, centerpiece
 *   holidays_cards        — greeting card, postcard, e-card, signature, message
 *   holidays_ceremony     — ceremony, ritual, vow, anniversary, milestone
 *   holidays_preparation  — guest list, invitation, RSVP, venue, catering
 *   holidays_festive_food — feast, holiday meal, dessert, leftovers, potluck
 *
 * Word IDs: setId × 100 + position (37101..37125).
 *
 * isFillInBlankSafe = false на всех словах (требование ТЗ).
 * fillInBlankExclusions пустые — заполнятся через FILL_IN_BLANK pipeline.
 */
object WordDataEnglishHolidaysL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 371,
            languagePair = "en-ru",
            orderIndex = 371,
            name = "Праздники и традиции",
            description = "Продвинутый базовый: украшения, открытки, церемонии, подготовка",
            topic = "Праздники и традиции",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 371 — Праздники и традиции: продвинутый (L2, UNCOMMON+RARE)  ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── holidays_decoration (5) ───────────────────────────────────────

        WordEntity(id = 37101, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "decoration", transliteration = "[ˌdɛkəˈreɪʃən]", translation = "украшение (для праздника)",
            definition = "A pretty thing you put up to make a place look festive.",
            definitionNative = "Нарядная вещь, например шар или бумажная звезда, которую вешают в комнате к особому дню.",
            example = "The little glass angel on our Christmas tree is my favourite decoration.",
            exampleNative = "Маленький стеклянный ангел на нашей рождественской ёлке — моё любимое decoration.",
            pos = "noun", semanticGroup = "holidays_decoration", fillInBlankExclusions = listOf(37102L, 37103L, 37104L, 37105L),
            fillInBlankDistractors = listOf("garland", "banner", "postcard", "ceremony", "meal", "cake", "holiday", "song", "recipe", "restaurant", "dress", "colour", "film", "hobby", "subject", "season", "sport", "cartoon", "poem"),
            quizConflicts = listOf(37104L, 37105L, 37102L, 37103L)),

        WordEntity(id = 37102, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "garland", transliteration = "[ˈgɑrlənd]", translation = "гирлянда (из листьев или цветов)",
            definition = "A long string of leaves, flowers or paper hung as an ornament.",
            definitionNative = "Длинная нить с зеленью, розами или бумажными фигурками, которую вешают на стену или дверь.",
            example = "She wove fresh leaves and roses into a garland and hung it over the door.",
            exampleNative = "Она сплела из свежих листьев и роз garland и повесила её над дверью.",
            pos = "noun", semanticGroup = "holidays_decoration", fillInBlankExclusions = listOf(37101L, 37103L, 37104L, 37105L),
            fillInBlankDistractors = listOf("banner", "candle", "card", "balloon", "lantern", "bell", "postcard", "cake", "mirror", "clock", "lamp", "shelf", "sign", "photograph", "calendar", "painting", "coat", "chandelier", "portrait"),
            quizConflicts = listOf(37104L, 37105L, 37101L, 37103L)),

        WordEntity(id = 37103, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "banner", transliteration = "[ˈbænər]", translation = "транспарант / праздничная растяжка",
            definition = "A long piece of cloth or paper with words, hung above guests.",
            definitionNative = "Длинный кусок ткани или бумаги с надписью, который вешают над гостями.",
            example = "Two men on ladders hung a banner with the words \"Happy New Year\".",
            exampleNative = "Двое мужчин на стремянках повесили banner со словами «С Новым годом».",
            pos = "noun", semanticGroup = "holidays_decoration", fillInBlankExclusions = listOf(37101L, 37102L, 37104L, 37105L, 37106L, 37110L),
            quizConflicts = listOf(37104L, 37101L, 37102L),
            fillInBlankDistractors = listOf("candle", "chandelier", "vase", "lamp", "mirror", "roof", "bulb", "spotlight", "microphone", "ceiling", "rope", "branch", "cable", "balcony", "doorbell", "hammock")),

        WordEntity(id = 37104, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "fairy lights", transliteration = "[ˈfɛri laɪts]", translation = "электрическая гирлянда (огоньки)",
            definition = "Tiny bulbs on a thin wire, used to add a warm glow indoors.",
            definitionNative = "Крошечные лампочки на тонком проводе, дающие тёплый свет в комнате.",
            example = "We plugged in the fairy lights, and the whole tree began to twinkle.",
            exampleNative = "Мы включили в розетку fairy lights, и вся ёлка замерцала.",
            pos = "noun", semanticGroup = "holidays_decoration", fillInBlankExclusions = listOf(37101L, 37102L, 37103L, 37105L),
            fillInBlankDistractors = listOf("birthday candles", "paper chains", "glass balls", "greeting cards", "party hats", "red ribbons", "paper crowns", "paper napkins", "pine cones", "wooden stars", "chocolate coins", "ice skates", "wine glasses", "place cards", "table mats", "flower pots", "snow boots"),
            quizConflicts = listOf(37101L, 37102L, 37103L)),

        WordEntity(id = 37105, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "centrepiece", transliteration = "[ˈsɛntərˌpis]", translation = "центральное украшение стола",
            definition = "The main decorative item placed in the middle of a dinner table.",
            definitionNative = "Главная нарядная вещь посреди скатерти — например, ваза с цветами или свечи.",
            example = "The centrepiece of white roses and candles stood in the middle of the table.",
            exampleNative = "Centrepiece из белых роз и свечей стояло посреди стола.",
            pos = "noun", semanticGroup = "holidays_decoration", fillInBlankExclusions = listOf(37101L, 37102L, 37103L, 37104L),
            quizConflicts = listOf(37101L, 37102L),
            fillInBlankDistractors = listOf("banner", "postcard", "tablecloth", "napkin", "dessert", "breakfast", "bride", "guest", "melody", "costume", "host", "dress", "sandwich", "soup", "recipe", "journey")),

        // ── holidays_cards (5) ────────────────────────────────────────────

        WordEntity(id = 37106, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "greeting card", transliteration = "[ˈgritɪŋ kɑrd]", translation = "поздравительная открытка",
            definition = "A folded paper with kind words sent to mark a special day.",
            definitionNative = "Сложенная бумажка с тёплыми словами, которую дарят на особый день.",
            example = "I signed the greeting card and put it in the envelope for Grandma.",
            exampleNative = "Я подписал greeting card и положил её в конверт для бабушки.",
            pos = "noun", semanticGroup = "holidays_cards", fillInBlankExclusions = listOf(37107L, 37108L, 37109L, 37110L),
            fillInBlankDistractors = listOf("party hat", "wedding cake", "gift box", "birthday cake", "photo album", "picture frame", "flower vase", "teddy bear", "paper plate", "table lamp", "wine glass", "alarm clock", "dinner plate", "tennis racket", "coffee mug", "Christmas tree", "bus stop"),
            quizConflicts = listOf(37107L, 37108L, 37117L, 37110L)),

        WordEntity(id = 37107, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "postcard", transliteration = "[ˈpoʊstˌkɑrd]", translation = "почтовая открытка",
            definition = "A small picture on stiff paper that travellers send home without an envelope.",
            definitionNative = "Небольшая плотная карточка с картинкой, которую путешественники шлют домой без конверта.",
            example = "On holiday she sent us a postcard with a stamp and a picture of the beach.",
            exampleNative = "В отпуске она отправила нам postcard с маркой и изображением пляжа.",
            pos = "noun", semanticGroup = "holidays_cards", fillInBlankExclusions = listOf(37106L, 37109L, 37110L),
            fillInBlankDistractors = listOf("garland", "banner", "balloon", "candle", "signature", "cake", "suitcase", "towel", "ticket", "sandwich", "hotel", "taxi", "guest", "sunhat", "lamp", "passport", "bus", "coin", "bottle"),
            quizConflicts = listOf(37106L, 37108L, 37110L)),

        WordEntity(id = 37108, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "e-card", transliteration = "[ˈi kɑrd]", translation = "электронная открытка",
            definition = "A digital greeting sent over the internet, often with music or moving pictures.",
            definitionNative = "Цифровое поздравление, которое приходит через интернет, часто с музыкой или анимацией.",
            example = "My aunt emailed me this funny e-card with a singing cat.",
            exampleNative = "Тётя прислала мне по электронной почте эту смешную e-card с поющим котом.",
            pos = "noun", semanticGroup = "holidays_cards", fillInBlankExclusions = listOf(37117L),
            fillInBlankDistractors = listOf("balloon", "banner", "candle", "cake", "garland", "parcel", "costume", "hat", "mug", "toy", "badge", "cap", "puppet", "teddy bear", "doll", "cushion", "clock", "dress", "T-shirt"),
            quizConflicts = listOf(37106L, 37107L, 37110L)),

        WordEntity(id = 37109, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "signature", transliteration = "[ˈsɪgnəʧər]", translation = "подпись (от руки)",
            definition = "Your name written by hand at the end of a note or document.",
            definitionNative = "Фамилия с росчерком, которую человек сам ставит внизу документа или договора.",
            example = "The bank won't accept this form without your signature at the bottom.",
            exampleNative = "Банк не примет этот бланк без вашей signature внизу.",
            pos = "noun", semanticGroup = "holidays_cards", fillInBlankExclusions = listOf(37106L, 37107L, 37108L, 37110L),
            fillInBlankDistractors = listOf("garland", "banner", "postcard", "ceremony", "anniversary", "feast", "ribbon", "balloon", "jacket", "kitchen", "breakfast", "holiday", "recipe", "luggage", "neighbour", "hobby", "journey", "cousin"),
            quizConflicts = listOf(37110L)),

        WordEntity(id = 37110, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "message", transliteration = "[ˈmɛsɪʤ]", translation = "сообщение / послание",
            definition = "A few words you send or leave for someone who is not there.",
            definitionNative = "Несколько слов, которые отправляют или оставляют тому, кого нет рядом.",
            example = "Dad wrote a warm message inside my birthday card.",
            exampleNative = "Папа написал тёплое message внутри моей открытки на день рождения.",
            pos = "noun", semanticGroup = "holidays_cards", fillInBlankExclusions = listOf(37106L, 37107L, 37108L, 37109L),
            fillInBlankDistractors = listOf("postcard", "banner", "menu", "diary", "guidebook", "magazine", "novel", "essay", "contract", "dictionary", "newspaper", "textbook", "timetable", "biography", "report", "bill", "catalogue", "lecture"),
            quizConflicts = listOf(37106L, 37107L, 37108L, 37109L, 37117L, 37118L)),

        // ── holidays_ceremony (5) ─────────────────────────────────────────

        WordEntity(id = 37111, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "ceremony", transliteration = "[ˈsɛrəˌmoʊni]", translation = "церемония",
            definition = "A formal event with set steps that marks something important.",
            definitionNative = "Официальное событие с заданным порядком, отмечающее важный момент.",
            example = "The athletes received their medals at a short ceremony after the race.",
            exampleNative = "Спортсмены получили свои медали на короткой ceremony после забега.",
            pos = "noun", semanticGroup = "holidays_ceremony", fillInBlankExclusions = listOf(37112L, 37113L, 37114L, 37115L),
            fillInBlankDistractors = listOf("anniversary", "invitation", "vow", "milestone", "venue", "garland", "message", "birthday", "signature", "greeting", "exam", "nap", "lesson", "recipe", "menu", "postcard", "banner", "queue"),
            quizConflicts = listOf(37112L, 37113L, 37114L, 37115L)),

        WordEntity(id = 37112, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "ritual", transliteration = "[ˈrɪʧuəl]", translation = "обряд / ритуал",
            definition = "A set of actions always done in the same way and in the same order.",
            definitionNative = "Набор действий, которые всегда выполняют одинаково и в одном и том же порядке.",
            example = "Her bedtime ritual never changes: a bath, a story and a glass of milk.",
            exampleNative = "Её ritual перед сном никогда не меняется: ванна, сказка и стакан молока.",
            pos = "noun", semanticGroup = "holidays_ceremony", fillInBlankExclusions = listOf(37111L, 37113L, 37114L, 37115L),
            fillInBlankDistractors = listOf("feast", "venue", "guest", "banner", "candle", "vow", "postcard", "book", "lamp", "dress", "music", "song", "pillow", "toy", "blanket", "hairbrush", "lullaby", "nightmare", "visitor"),
            quizConflicts = listOf(37113L, 37111L)),

        WordEntity(id = 37113, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "vow", transliteration = "[vaʊ]", translation = "клятва (на церемонии)",
            definition = "A serious promise spoken aloud, often during a wedding.",
            definitionNative = "Серьёзное обещание, произносимое вслух, часто на свадьбе.",
            example = "The bride and groom each made a vow to love each other forever.",
            exampleNative = "И жених, и невеста дали vow любить друг друга вечно.",
            pos = "noun", semanticGroup = "holidays_ceremony", fillInBlankExclusions = listOf(37110L, 37111L, 37112L, 37114L, 37115L),
            fillInBlankDistractors = listOf("cake", "garland", "card", "feast", "banner", "list", "necklace", "mistake", "phone call", "noise", "sandwich", "joke", "fortune", "mess", "bed", "film", "fire", "complaint"),
            quizConflicts = listOf(37112L, 37111L)),

        WordEntity(id = 37114, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "anniversary", transliteration = "[ˌænəˈvərsəri]", translation = "годовщина",
            definition = "The same date each year that marks a past event in your life.",
            definitionNative = "День, в который снова и снова вспоминают важное событие — например, свадьбу родителей.",
            example = "On their tenth wedding anniversary, my parents went back to the place where they met.",
            exampleNative = "На десятую anniversary своей свадьбы родители вернулись туда, где познакомились.",
            pos = "noun", semanticGroup = "holidays_ceremony", fillInBlankExclusions = listOf(37111L, 37112L, 37113L, 37115L),
            fillInBlankDistractors = listOf("cake", "dress", "ring", "invitation", "guest", "venue", "vow", "garland", "card", "photo", "present", "list", "speech", "song", "menu", "car", "dance", "banner", "message"),
            quizConflicts = listOf(37115L, 37111L)),

        WordEntity(id = 37115, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "milestone", transliteration = "[ˈmaɪlˌstoʊn]", translation = "важная веха в жизни",
            definition = "A big point in life worth celebrating — like turning eighteen or fifty.",
            definitionNative = "Большое событие, после которого начинается новый этап — например, совершеннолетие.",
            example = "A baby's first step is an important milestone that parents never forget.",
            exampleNative = "Первый шаг ребёнка — важная milestone, которую родители никогда не забывают.",
            pos = "noun", semanticGroup = "holidays_ceremony", fillInBlankExclusions = listOf(37111L, 37112L, 37113L, 37114L),
            fillInBlankDistractors = listOf("venue", "invitation", "signature", "guest", "message", "vow", "speech", "document", "meeting", "letter", "ingredient", "politician", "phone call", "contract", "password", "building", "interview", "customer", "address"),
            quizConflicts = listOf(37114L, 37111L)),

        // ── holidays_preparation (5) ──────────────────────────────────────

        WordEntity(id = 37116, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "guest list", transliteration = "[gɛst lɪst]", translation = "список приглашённых",
            definition = "The names of all the people you plan to invite to your event.",
            definitionNative = "Имена всех, кого ты планируешь позвать на мероприятие.",
            example = "There are eighty names on the guest list for our wedding.",
            exampleNative = "В guest list на нашу свадьбу восемьдесят имён.",
            pos = "noun", semanticGroup = "holidays_preparation", fillInBlankExclusions = listOf(37117L, 37118L, 37119L, 37120L),
            fillInBlankDistractors = listOf("dance floor", "flower arch", "gift box", "dinner menu", "dress code", "first dance", "engagement ring", "cake stand", "silver ring", "weather forecast", "bank account", "shopping bag", "recipe book", "wine glass", "champagne bottle", "car park", "price tag", "paper napkin"),
            quizConflicts = listOf(37117L, 37118L)),

        WordEntity(id = 37117, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "invitation", transliteration = "[ˌɪnvɪˈteɪʃən]", translation = "приглашение (на мероприятие)",
            definition = "A polite written or spoken request asking someone to come.",
            definitionNative = "Вежливая письменная или устная просьба прийти на событие.",
            example = "She accepted my invitation to dinner with a smile.",
            exampleNative = "Она с улыбкой приняла моё invitation на ужин.",
            pos = "noun", semanticGroup = "holidays_preparation", fillInBlankExclusions = listOf(37108L),
            fillInBlankDistractors = listOf("garland", "signature", "banner", "venue", "menu", "anniversary", "ceremony", "decoration", "jacket", "journey", "recipe", "hunger", "cousin", "candle", "kitchen", "table", "spoon", "receipt"),
            quizConflicts = listOf(37106L, 37110L, 37116L, 37118L)),

        WordEntity(id = 37118, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "RSVP", transliteration = "[ˌɑr ɛs vi ˈpi]", translation = "ответ на приглашение",
            definition = "Your answer to say whether you will come to a wedding or party.",
            definitionNative = "Короткое сообщение хозяевам праздника: придёшь ты или нет.",
            example = "We need your RSVP before we can tell the restaurant how many guests are coming.",
            exampleNative = "Нам нужен ваш RSVP, прежде чем мы сможем сообщить ресторану, сколько гостей придёт.",
            pos = "noun", semanticGroup = "holidays_preparation", fillInBlankExclusions = listOf(37108L, 37110L, 37116L, 37117L, 37119L, 37120L),
            fillInBlankDistractors = listOf("signature", "garland", "banner", "recipe", "necklace", "postcard", "PIN", "CV", "DVD", "GPS", "MP3", "ID", "passport", "visa", "umbrella", "bicycle", "luggage", "raincoat", "dictionary"),
            quizConflicts = listOf(37116L, 37117L, 37110L)),

        WordEntity(id = 37119, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "venue", transliteration = "[ˈvɛnju]", translation = "место проведения",
            definition = "The hall, garden or building where an event takes place.",
            definitionNative = "Зал, сад или здание, где проходит мероприятие.",
            example = "The old castle is a popular venue for concerts and weddings.",
            exampleNative = "Старый замок — популярное venue для концертов и свадеб.",
            pos = "noun", semanticGroup = "holidays_preparation", fillInBlankExclusions = listOf(37116L, 37117L, 37118L, 37120L),
            fillInBlankDistractors = listOf("singer", "dance", "dress", "garland", "guest", "feast", "band", "ceremony", "holiday", "dish", "sport", "game", "hobby", "meal", "speech", "recipe", "month", "flower", "author", "drink")),

        WordEntity(id = 37120, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "catering", transliteration = "[ˈkeɪtərɪŋ]", translation = "кейтеринг (выездное обслуживание)",
            definition = "A service that brings cooked food and waiters to your event.",
            definitionNative = "Работа фирмы, которая привозит на торжество готовые блюда и официантов.",
            example = "A local restaurant did the catering for our wedding, so nobody had to cook.",
            exampleNative = "Местный ресторан взял на себя catering на нашей свадьбе, так что никому не пришлось готовить.",
            pos = "noun", semanticGroup = "holidays_preparation", fillInBlankExclusions = listOf(37111L, 37116L, 37117L, 37118L, 37119L, 37121L, 37122L),
            fillInBlankDistractors = listOf("photography", "make-up", "hairdressing", "printing", "sewing", "babysitting", "ironing", "laundry", "gardening", "driving", "painting", "accounting", "homework", "translation", "research", "knitting", "plumbing", "tailoring"),
            quizConflicts = listOf(37121L, 37122L, 37125L)),

        // ── holidays_festive_food (5) ─────────────────────────────────────

        WordEntity(id = 37121, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "feast", transliteration = "[fist]", translation = "пир / обильное застолье",
            definition = "A big special meal with lots of food shared by many people.",
            definitionNative = "Богатое угощение со множеством блюд для большой компании.",
            example = "The king held a great feast with roast meat, wine and music.",
            exampleNative = "Король устроил большой feast с жареным мясом, вином и музыкой.",
            pos = "noun", semanticGroup = "holidays_festive_food", fillInBlankExclusions = listOf(37122L, 37123L, 37124L, 37125L),
            fillInBlankDistractors = listOf("banner", "garland", "lantern", "invitation", "vow", "milestone", "signature", "lecture", "election", "trial", "race", "exam", "sword", "interview", "debate", "auction", "class", "vote"),
            quizConflicts = listOf(37120L, 37122L, 37125L)),

        WordEntity(id = 37122, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "holiday meal", transliteration = "[ˈhɑləˌdeɪ mil]", translation = "праздничный обед / ужин",
            definition = "Special food people eat together on a big festive day, like Christmas or New Year.",
            definitionNative = "Особые блюда, которые всей семьёй едят на Рождество или Новый год.",
            example = "Roast turkey with potatoes is our traditional holiday meal at Christmas.",
            exampleNative = "Жареная индейка с картошкой — наш традиционный holiday meal на Рождество.",
            pos = "noun", semanticGroup = "holidays_festive_food", fillInBlankExclusions = listOf(37121L, 37123L, 37124L, 37125L),
            fillInBlankDistractors = listOf("party game", "greeting card", "folk song", "folk dance", "guest list", "tree decoration", "party dress", "board game", "family car", "swimming pool", "winter sport", "front door", "living room", "fairy tale", "wedding dress", "ski trip", "bus stop", "evening walk"),
            quizConflicts = listOf(37120L, 37121L, 37124L, 37125L)),

        WordEntity(id = 37123, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "confection", transliteration = "[kənˈfɛkʃən]", translation = "кондитерское изделие",
            definition = "A small sweet treat, such as a chocolate, a toffee or a fancy pastry.",
            definitionNative = "Маленькое сладкое лакомство — например, шоколадка, конфета или пирожное.",
            example = "Each tiny confection in the sweet shop was made of chocolate, nuts and sugar.",
            exampleNative = "Каждое крошечное confection в магазине сладостей было сделано из шоколада, орехов и сахара.",
            pos = "noun", semanticGroup = "holidays_festive_food", fillInBlankExclusions = listOf(37105L, 37121L, 37122L, 37124L, 37125L),
            fillInBlankDistractors = listOf("sausage", "sandwich", "pickle", "olive", "meatball", "garland", "napkin", "customer", "shelf", "window", "spoon", "bottle", "teacup", "postcard", "saucer", "apron", "receipt", "banner", "doorbell")),

        WordEntity(id = 37124, setId = 371, languagePair = "en-ru", rarity = "RARE",
            original = "leftovers", transliteration = "[ˈlɛftˌoʊvərz]", translation = "остатки еды (с праздника)",
            definition = "Food that stays on the table after everyone has finished eating.",
            definitionNative = "Блюда, с которыми гости не справились, — их убирают в холодильник на завтра.",
            example = "There was so much turkey that we ate the leftovers for three days.",
            exampleNative = "Индейки было так много, что мы ели leftovers три дня.",
            pos = "noun", semanticGroup = "holidays_festive_food", fillInBlankExclusions = listOf(37121L, 37122L, 37123L, 37125L),
            fillInBlankDistractors = listOf("candles", "napkins", "decorations", "plates", "recipes", "menus", "invitations", "guests", "chopsticks", "forks", "feathers", "ovens", "ribbons", "tablecloths", "postcards", "cooks", "spoons", "glasses"),
            quizConflicts = listOf(37122L)),

        WordEntity(id = 37125, setId = 371, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "potluck", transliteration = "[ˈpɑtˌlək]", translation = "застолье в складчину",
            definition = "A meal where every guest brings one dish to share with the others.",
            definitionNative = "Общий обед, где готовит не хозяин, а сами гости: каждый приходит со своим блюдом.",
            example = "It's a potluck, so every guest must bring a homemade dish to share.",
            exampleNative = "Это potluck, поэтому каждый гость должен принести домашнее блюдо на всех.",
            pos = "noun", semanticGroup = "holidays_festive_food", fillInBlankExclusions = listOf(37111L, 37121L, 37122L, 37123L, 37124L),
            fillInBlankDistractors = listOf("restaurant", "canteen", "café", "bakery", "takeaway", "ceremony", "concert", "hotel", "lecture", "match", "race", "film", "museum", "hospital", "library", "court", "gym", "supermarket"),
            quizConflicts = listOf(37120L, 37121L, 37122L)),
    )
}
