package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Праздники и традиции (L1, COMMON+UNCOMMON).
 *
 * Set 370: «Праздники и традиции» — основы.
 *          Дни рождения, подарки, поздравления, гости и совместные действия
 *          на праздниках.
 *
 * Не пересекается с темами «Семья» (set 8: family/friend/parent…),
 * «Еда и кулинария» (set 9: cake), «Развлечения и досуг» (set 351-353:
 * party, friend) — слова из этих сетов исключены по требованию.
 *
 * Не пересекается со смежными уровнями той же темы:
 *   - Set 371 L2 (decoration, garland, ceremony, invitation, feast…),
 *   - Set 372 L3 (Christmas, Halloween, wedding, toast, fireworks…),
 *   - Set 373 L4 (Diwali, ritual, harvest festival, public holiday…),
 *   - Set 374 L5 (liminality, communitas, Yom Kippur, Holi…).
 *
 * Cross-topic совпадения допустимы и встречаются:
 *   - candle, balloon, confetti, wrapping, ribbon → set 202 «Культура и
 *     искусство» (semanticGroup `celebrations`).
 *   - applause → set 321 «Культура и искусство».
 *   - bow («бант») → set 275 «Одежда».
 *   - sing, dance → set 267, 202 (разные темы).
 *   - invite, clap → set 277 «Лингвистика».
 *   - birthday → set 265 «Повседневная жизнь».
 *   - host, guest, gift, surprise → различные темы (Шоппинг, Игры).
 *
 * Распределение редкости: 13 COMMON + 12 UNCOMMON — два смежных уровня.
 *
 * SemanticGroups (5 × 5):
 *   holidays_basic_birthday   — birthday, candle, balloon, confetti, streamer
 *   holidays_basic_gifts      — gift, surprise, wrapping, ribbon, bow
 *   holidays_basic_greetings  — congratulations, wishes, cheers, hooray, applause
 *   holidays_basic_gathering  — guest, host, family meal, get-together, celebration
 *   holidays_basic_actions    — invite, decorate, sing, dance, clap
 *
 * Word IDs: setId × 100 + position (37001..37025).
 *
 * isFillInBlankSafe = false на всех словах (требование ТЗ).
 * fillInBlankExclusions пустые — заполнятся через FILL_IN_BLANK pipeline.
 */
object WordDataEnglishHolidaysL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 370,
            languagePair = "en-ru",
            orderIndex = 370,
            name = "Праздники и традиции",
            description = "Базовая лексика: дни рождения, подарки, поздравления, праздничный стол",
            topic = "Праздники и традиции",
            level = 1,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 370 — Праздники и традиции: основы (L1, COMMON+UNCOMMON)     ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── holidays_basic_birthday (5) ───────────────────────────────────

        WordEntity(id = 37001, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "birthday", transliteration = "[ˈbərθˌdeɪ]", translation = "день рождения",
            definition = "The yearly date when people mark another year of someone's life.",
            definitionNative = "Праздник в честь того, что человек прожил ещё один год.",
            example = "Grandpa was born on 1 January, so New Year's Day is also his birthday.",
            exampleNative = "Дедушка родился 1 января, поэтому Новый год — это ещё и его birthday.",
            pos = "noun", semanticGroup = "holidays_basic_birthday", fillInBlankExclusions = listOf(37002L, 37003L, 37004L, 37005L, 37006L, 37007L, 37018L, 37019L, 37020L),
            fillInBlankDistractors = listOf("gift", "balloon", "cake", "candle", "card", "guest", "song", "lesson", "job", "hobby", "school", "address", "uncle", "toy", "neighbour", "ticket", "country"),
            quizConflicts = listOf(37019L, 37020L)),

        WordEntity(id = 37002, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "candle", transliteration = "[ˈkændəl]", translation = "свеча",
            definition = "A small wax stick with a string inside that gives a tiny flame.",
            definitionNative = "Маленькая восковая палочка с фитилём внутри, дающая огонёк.",
            example = "It was dark, so she lit a candle with a match.",
            exampleNative = "Было темно, поэтому она зажгла candle спичкой.",
            pos = "noun", semanticGroup = "holidays_basic_birthday", fillInBlankExclusions = listOf(37001L, 37003L, 37004L, 37005L),
            fillInBlankDistractors = listOf("balloon", "ribbon", "gift", "flower", "bell", "plate", "cup", "mirror", "curtain", "window", "spoon", "chair", "picture", "clock", "bottle", "key", "door", "table")),

        WordEntity(id = 37003, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "balloon", transliteration = "[bəˈlun]", translation = "воздушный шарик",
            definition = "A thin rubber bag filled with gas — usually round and bright.",
            definitionNative = "Тонкий резиновый мешочек, надутый газом или дыханием — круглый и яркий.",
            example = "The red balloon went pop when the cat touched it.",
            exampleNative = "Красный balloon громко лопнул, когда кошка его тронула.",
            pos = "noun", semanticGroup = "holidays_basic_birthday", fillInBlankExclusions = listOf(37001L, 37002L, 37004L, 37005L, 37009L, 37010L),
            fillInBlankDistractors = listOf("candle", "card", "ribbon", "cake", "flower", "hat", "plate", "scarf", "chair", "spoon", "blanket", "sock", "book", "coat", "carpet", "pillow", "jumper", "apple")),

        WordEntity(id = 37004, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "confetti", transliteration = "[kənˈfɛti]", translation = "конфетти",
            definition = "Tiny pieces of coloured paper that people throw up in the air.",
            definitionNative = "Маленькие кусочки цветной бумаги, которые подбрасывают в воздух.",
            example = "Make your own confetti by cutting coloured paper into tiny pieces.",
            exampleNative = "Сделайте своё confetti: нарежьте цветную бумагу на крошечные кусочки.",
            pos = "noun", semanticGroup = "holidays_basic_birthday", fillInBlankExclusions = listOf(37001L, 37002L, 37003L, 37005L),
            fillInBlankDistractors = listOf("applause", "music", "ice cream", "lemonade", "chocolate", "cake", "perfume", "bread", "soap", "cheese", "juice", "butter", "jam", "honey", "soup", "toast", "tea", "glue"),
            quizConflicts = listOf(37005L)),

        WordEntity(id = 37005, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "streamer", transliteration = "[ˈstrimər]", translation = "серпантин",
            definition = "A long thin strip of coloured paper hung up or thrown for fun.",
            definitionNative = "Длинная тонкая полоска цветной бумаги — её вешают или бросают для веселья.",
            example = "Throw a paper streamer and it unrolls in the air like a snake.",
            exampleNative = "Брось бумажный streamer — и он развернётся в воздухе, как змейка.",
            pos = "noun", semanticGroup = "holidays_basic_birthday", fillInBlankExclusions = listOf(37001L, 37002L, 37003L, 37004L, 37009L, 37010L),
            quizConflicts = listOf(37009L, 37010L, 37004L),
            fillInBlankDistractors = listOf("lantern", "hat", "crown", "card", "balloon", "mask", "plate", "cup", "box", "bag", "envelope", "napkin", "lampshade", "bowl", "candle", "cake", "butterfly")),

        // ── holidays_basic_gifts (5) ──────────────────────────────────────

        WordEntity(id = 37006, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "gift", transliteration = "[ɡɪft]", translation = "подарок",
            definition = "Something nice you get from another person for free, often on a special day.",
            definitionNative = "Вещь, которую тебе вручают на праздник или просто так, не прося денег.",
            example = "She opened her birthday gift and found a new doll inside.",
            exampleNative = "Она открыла свой gift на день рождения и нашла внутри новую куклу.",
            pos = "noun", semanticGroup = "holidays_basic_gifts", fillInBlankExclusions = listOf(37002L, 37003L, 37007L, 37008L, 37009L, 37010L),
            quizConflicts = listOf(37007L),
            fillInBlankDistractors = listOf("candle", "balloon", "song", "party", "guest", "wish", "dance", "dinner", "dress", "letter", "hat", "breakfast", "table", "chair", "picture", "shoe", "lesson")),

        WordEntity(id = 37007, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "surprise", transliteration = "[sərˈpraɪz]", translation = "сюрприз",
            definition = "Something unexpected that makes a person feel happy or amazed.",
            definitionNative = "Что-то неожиданное, отчего человек чувствует радость или изумление.",
            example = "Don't tell Mum about the party — it's a surprise!",
            exampleNative = "Не говори маме о вечеринке — это surprise!",
            pos = "noun", semanticGroup = "holidays_basic_gifts", fillInBlankExclusions = listOf(37006L, 37008L, 37009L, 37010L, 37011L, 37013L, 37014L),
            fillInBlankDistractors = listOf("guest", "balloon", "candle", "cake", "song", "ribbon", "bow", "ticket", "toy", "clock", "letter", "job", "city", "bus", "school", "hat", "chair", "lesson", "flower"),
            quizConflicts = listOf(37020L, 37006L)),

        WordEntity(id = 37008, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wrapping", transliteration = "[ˈræpɪŋ]", translation = "обёртка / упаковка",
            definition = "A pretty cover around a present that hides what is inside.",
            definitionNative = "Красивый слой вокруг подарка — он скрывает то, что внутри.",
            example = "We tore off the wrapping and found a new toy train inside.",
            exampleNative = "Мы сорвали wrapping и нашли внутри новый игрушечный поезд.",
            pos = "noun", semanticGroup = "holidays_basic_gifts", fillInBlankExclusions = listOf(37006L, 37007L, 37009L, 37010L),
            fillInBlankDistractors = listOf("candle", "plate", "cup", "necklace", "glass", "bottle", "mirror", "coin", "spoon", "key", "knife", "shoe", "lamp", "bicycle", "helmet", "fork", "window", "kettle"),
            quizConflicts = listOf(37009L, 37010L)),

        WordEntity(id = 37009, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "ribbon", transliteration = "[ˈrɪbən]", translation = "лента",
            definition = "A long thin piece of cloth used to tie or decorate gifts.",
            definitionNative = "Длинная тонкая полоска ткани — ею завязывают и украшают подарки.",
            example = "A red ribbon is tied in a bow around the gift box.",
            exampleNative = "Красная ribbon завязана бантом вокруг подарочной коробки.",
            pos = "noun", semanticGroup = "holidays_basic_gifts", fillInBlankExclusions = listOf(37005L, 37006L, 37007L, 37008L, 37010L),
            quizConflicts = listOf(37008L, 37010L, 37005L),
            fillInBlankDistractors = listOf("balloon", "dress", "card", "cushion", "blouse", "skirt", "shirt", "blanket", "curtain", "pillow", "jacket", "glove", "robe", "carpet", "lampshade", "umbrella", "sheet")),

        WordEntity(id = 37010, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "bow", transliteration = "[boʊ]", translation = "бант",
            definition = "A pretty knot with two loops, often on top of a present.",
            definitionNative = "Красивый узел с двумя петлями — часто его делают сверху подарка.",
            example = "Tie the ribbon in a pretty bow on top of the box.",
            exampleNative = "Завяжи ленту красивым bow сверху на коробке.",
            pos = "noun", semanticGroup = "holidays_basic_gifts", fillInBlankExclusions = listOf(37006L, 37007L, 37008L, 37009L),
            fillInBlankDistractors = listOf("card", "cake", "candle", "balloon", "hat", "dress", "bag", "cup", "plate", "song", "picture", "garden", "room", "doll", "shoe", "bottle", "mirror", "lamp", "toy"),
            quizConflicts = listOf(37008L, 37009L, 37005L)),

        // ── holidays_basic_greetings (5) ──────────────────────────────────

        WordEntity(id = 37011, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "congratulations", transliteration = "[kənˌɡræʧəˈleɪʃənz]", translation = "поздравляю!",
            definition = "Warm words you say when someone has good news or a success.",
            definitionNative = "Тёплые слова человеку, у которого хорошая новость или успех.",
            example = "You passed your driving test at last — congratulations!",
            exampleNative = "Ты наконец сдал экзамен по вождению — congratulations!",
            pos = "interjection", semanticGroup = "holidays_basic_greetings", fillInBlankExclusions = listOf(37012L, 37013L, 37014L),
            quizConflicts = listOf(37012L, 37013L, 37014L, 37015L),
            fillInBlankDistractors = listOf("goodbye", "sorry", "please", "good night", "get well soon", "welcome", "excuse me", "good morning", "hello", "hurry up", "bless you", "ouch", "help", "sweet dreams", "never mind", "good evening")),

        WordEntity(id = 37012, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wishes", transliteration = "[ˈwɪʃɪz]", translation = "пожелания",
            definition = "Kind words about good things you hope will come to someone.",
            definitionNative = "Добрые слова в открытке: здоровья, счастья, удачи и всего хорошего.",
            example = "The card said: With best wishes for a long and happy life together.",
            exampleNative = "В открытке было написано: «С наилучшими wishes долгой и счастливой жизни вместе».",
            pos = "noun", semanticGroup = "holidays_basic_greetings", fillInBlankExclusions = listOf(37011L, 37015L),
            quizConflicts = listOf(37011L, 37013L, 37014L),
            fillInBlankDistractors = listOf("candles", "balloons", "guests", "invitations", "cakes", "songs", "dances", "prices", "jokes", "tickets", "plates", "seats", "tables", "shoes", "clothes", "lessons", "rooms")),

        WordEntity(id = 37013, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "cheers", transliteration = "[ʧɪrz]", translation = "будем здоровы! (за столом)",
            definition = "What people say while clinking glasses before drinking together.",
            definitionNative = "То, что говорят, чокаясь бокалами, прежде чем выпить вместе.",
            example = "When you clink glasses before a drink, you say \"cheers\".",
            exampleNative = "Когда чокаются бокалами перед тем, как выпить, говорят «cheers».",
            pos = "interjection", semanticGroup = "holidays_basic_greetings", fillInBlankExclusions = listOf(37007L, 37011L, 37014L),
            fillInBlankDistractors = listOf("goodbye", "sorry", "please", "hello", "good night", "well done", "good morning", "excuse me", "ouch", "bless you", "sweet dreams", "hurry up", "never mind", "help", "no", "watch out"),
            quizConflicts = listOf(37011L, 37012L, 37014L)),

        WordEntity(id = 37014, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hooray", transliteration = "[hʊˈreɪ]", translation = "ура!",
            definition = "A loud happy shout when something great or fun has happened.",
            definitionNative = "Громкий радостный возглас, когда случилось что-то отличное или весёлое.",
            example = "When our team won the final, all the fans shouted \"hooray\".",
            exampleNative = "Когда наша команда выиграла финал, все болельщики закричали «hooray».",
            pos = "interjection", semanticGroup = "holidays_basic_greetings", fillInBlankExclusions = listOf(37007L, 37011L, 37013L),
            fillInBlankDistractors = listOf("sorry", "goodbye", "please", "good night", "oh no", "what a shame", "ouch", "be quiet", "excuse me", "help", "hello", "go away", "yuck", "never mind", "bless you", "hurry up", "watch out", "good morning"),
            quizConflicts = listOf(37011L, 37012L, 37013L, 37015L)),

        WordEntity(id = 37015, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "applause", transliteration = "[əˈplɔz]", translation = "аплодисменты",
            definition = "The loud sound of many hands hitting together to show you liked it.",
            definitionNative = "Громкий звук, когда много рук бьют друг о друга в знак одобрения.",
            example = "The singer left the stage to loud applause from the audience.",
            exampleNative = "Певица ушла со сцены под громкие applause зрителей.",
            pos = "noun", semanticGroup = "holidays_basic_greetings", fillInBlankExclusions = listOf(37011L, 37012L, 37013L),
            fillInBlankDistractors = listOf("confetti", "jewellery", "clothing", "lighting", "perfume", "wrapping", "food", "furniture", "homework", "luggage", "money", "weather", "housework", "sunshine", "sleep", "patience", "fashion", "make-up"),
            quizConflicts = listOf(37025L, 37011L, 37014L)),

        // ── holidays_basic_gathering (5) ──────────────────────────────────

        WordEntity(id = 37016, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "guest", transliteration = "[ɡɛst]", translation = "гость",
            definition = "A person who comes to visit your home for a meal or event.",
            definitionNative = "Человек, который пришёл к тебе домой на ужин или праздник.",
            example = "Every wedding guest brought a present for the bride and groom.",
            exampleNative = "Каждый guest на свадьбе принёс подарок жениху и невесте.",
            pos = "noun", semanticGroup = "holidays_basic_gathering", fillInBlankExclusions = listOf(37017L, 37018L, 37019L, 37020L),
            quizConflicts = listOf(37017L),
            fillInBlankDistractors = listOf("cake", "dress", "ring", "card", "song", "dance", "invitation", "photo", "car", "hall", "menu", "plan", "candle", "flower", "meal", "list", "speech")),

        WordEntity(id = 37017, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "host", transliteration = "[hoʊst]", translation = "хозяин (принимающий гостей)",
            definition = "The person who invites others home and looks after them there.",
            definitionNative = "Человек, который зовёт других к себе домой и заботится о них.",
            example = "As a good host, he offered tea to everyone who came to his house.",
            exampleNative = "Как хороший host, он предложил чай всем, кто пришёл к нему в дом.",
            pos = "noun", semanticGroup = "holidays_basic_gathering", fillInBlankExclusions = listOf(37016L, 37018L, 37019L, 37020L),
            quizConflicts = listOf(37016L),
            fillInBlankDistractors = listOf("guest", "visitor", "dancer", "singer", "customer", "tourist", "driver", "student", "passenger", "pupil", "swimmer", "patient", "player", "lawyer", "baker", "footballer", "thief")),

        WordEntity(id = 37018, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "family meal", transliteration = "[ˈfæməli mil]", translation = "семейный обед или ужин",
            definition = "Lunch or dinner that everyone at home eats together at one table.",
            definitionNative = "Еда, ради которой все домашние собираются вместе за одним столом.",
            example = "Grandma cooks a big family meal for all of us every Sunday.",
            exampleNative = "Бабушка каждое воскресенье готовит для всех нас большой family meal.",
            pos = "noun", semanticGroup = "holidays_basic_gathering", fillInBlankExclusions = listOf(37016L, 37017L, 37019L, 37020L),
            fillInBlankDistractors = listOf("family holiday", "family photo", "family tree", "family album", "birthday card", "dinner table", "picnic basket", "family car", "shopping bag", "tennis match", "wedding dress", "school trip", "swimming pool", "board game", "living room", "football match", "bus ticket"),
            quizConflicts = listOf(37019L, 37020L)),

        WordEntity(id = 37019, setId = 370, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "get-together", transliteration = "[ˈɡɛtəˌɡɛðər]", translation = "посиделки",
            definition = "A small friendly meeting at someone's home with food and chat.",
            definitionNative = "Небольшая дружеская встреча у кого-то дома с едой и разговорами.",
            example = "Let's have a cosy get-together with a few friends at my place.",
            exampleNative = "Давай устроим у меня уютные get-together с несколькими друзьями.",
            pos = "noun", semanticGroup = "holidays_basic_gathering", fillInBlankExclusions = listOf(37016L, 37017L, 37018L, 37020L),
            quizConflicts = listOf(37001L, 37018L, 37020L),
            fillInBlankDistractors = listOf("parade", "funeral", "graduation", "lecture", "match", "sports day", "exam", "election", "audition", "job interview", "check-up", "break-in", "strike", "race", "trial", "press conference")),

        WordEntity(id = 37020, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "celebration", transliteration = "[ˌsɛləˈbreɪʃən]", translation = "празднование / торжество",
            definition = "A happy event held to mark something special, like a birthday.",
            definitionNative = "Радостное событие в честь чего-то особенного — например, дня рождения.",
            example = "My grandparents had a big celebration for their fiftieth wedding anniversary.",
            exampleNative = "Мои бабушка и дедушка устроили большое celebration на пятидесятую годовщину свадьбы.",
            pos = "noun", semanticGroup = "holidays_basic_gathering", fillInBlankExclusions = listOf(37016L, 37017L, 37018L, 37019L),
            fillInBlankDistractors = listOf("lesson", "exam", "race", "match", "test", "queue", "accident", "headache", "fridge", "farm", "kitchen", "shop", "nose", "problem", "storm", "window", "hospital"),
            quizConflicts = listOf(37001L, 37018L, 37019L, 37007L)),

        // ── holidays_basic_actions (5) ────────────────────────────────────

        WordEntity(id = 37021, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "invite", transliteration = "[ɪnˈvaɪt]", translation = "приглашать",
            definition = "Ask someone in a friendly way to come to a meal or event.",
            definitionNative = "Дружелюбно звать человека на ужин, праздник или другое событие.",
            example = "Let's invite our neighbours to dinner on Saturday.",
            exampleNative = "Давай invite наших соседей на ужин в субботу.",
            pos = "verb", semanticGroup = "holidays_basic_actions", fillInBlankExclusions = listOf(37022L, 37023L, 37024L, 37025L),
            fillInBlankDistractors = listOf("thank", "decorate", "kiss", "cook", "watch", "teach", "wash", "draw", "count", "sell", "hear", "paint", "forget", "copy", "clean", "buy", "study", "answer")),

        WordEntity(id = 37022, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "decorate", transliteration = "[ˈdɛkəˌreɪt]", translation = "украшать",
            definition = "Add pretty things to a room so it looks more festive and bright.",
            definitionNative = "Развешивать в комнате шары, цветы и огоньки, чтобы стало нарядно и ярко.",
            example = "We decorate the Christmas tree with lights and glass balls.",
            exampleNative = "Мы decorate рождественскую ёлку огоньками и стеклянными шарами.",
            pos = "verb", semanticGroup = "holidays_basic_actions", fillInBlankExclusions = listOf(37021L, 37023L, 37024L, 37025L),
            fillInBlankDistractors = listOf("invite", "sing", "cook", "eat", "thank", "feed", "read", "teach", "wear", "answer", "drink", "kiss", "call", "forget", "open", "ride", "study", "push", "hear")),

        WordEntity(id = 37023, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "sing", transliteration = "[sɪŋ]", translation = "петь",
            definition = "Make music with your voice — alone, in a choir or with friends.",
            definitionNative = "Исполнять мелодию голосом — одному, в хоре или вместе с друзьями.",
            example = "Let's sing \"Happy Birthday\" before she cuts the cake.",
            exampleNative = "Давайте sing «С днём рождения», прежде чем она разрежет торт.",
            pos = "verb", semanticGroup = "holidays_basic_actions", fillInBlankExclusions = listOf(37021L, 37022L, 37024L, 37025L),
            fillInBlankDistractors = listOf("eat", "drink", "invite", "decorate", "cook", "open", "wear", "buy", "wash", "clean", "drive", "sell", "catch", "break", "climb", "visit", "carry", "ride", "fill")),

        WordEntity(id = 37024, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "dance", transliteration = "[dæns]", translation = "танцевать",
            definition = "Move your body to music in a fun or graceful way.",
            definitionNative = "Двигать телом под музыку — весело или изящно.",
            example = "My grandparents can dance the tango really well.",
            exampleNative = "Мои бабушка и дедушка умеют очень хорошо dance танго.",
            pos = "verb", semanticGroup = "holidays_basic_actions", fillInBlankExclusions = listOf(37021L, 37022L, 37023L, 37025L),
            fillInBlankDistractors = listOf("decorate", "invite", "swim", "paint", "cook", "ride", "drive", "drink", "wear", "climb", "clean", "eat", "catch", "fix", "grow", "wash", "cut", "build", "speak")),

        WordEntity(id = 37025, setId = 370, languagePair = "en-ru", rarity = "COMMON",
            original = "clap", transliteration = "[klæp]", translation = "хлопать (в ладоши)",
            definition = "Hit your hands together over and over to show you liked something.",
            definitionNative = "Бить рукой об руку много раз — в знак того, что очень понравилось.",
            example = "We clap our hands when we like a song.",
            exampleNative = "Мы clap в ладоши, когда нам нравится песня.",
            pos = "verb", semanticGroup = "holidays_basic_actions", fillInBlankExclusions = listOf(37021L, 37022L, 37023L, 37024L),
            fillInBlankDistractors = listOf("sing", "invite", "paint", "draw", "count", "kick", "bite", "burn", "cut", "break", "sell", "eat", "forget", "feed", "lick", "cook", "lose", "buy", "read"),
            quizConflicts = listOf(37015L)),
    )
}
