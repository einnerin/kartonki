package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Финансы (level 1, базовый/детский).
 *
 * Set 343: «Финансы: основы» — самая простая денежная лексика
 * для бытовых ситуаций (A1, COMMON-доминантный сет).
 *
 * Распределение редкости: 13 COMMON + 12 UNCOMMON — два смежных уровня шкалы.
 *
 * Дополняет уже существующие сеты темы «Финансы»:
 *   - Set 251 (WordDataEnglishBatch3.kt)    — L2 банковская повседневная лексика.
 *   - Set 214 (WordDataEnglishExpanded.kt)  — L3 бизнес и экономика.
 *   - Set 61  (WordDataEnglish.kt)          — L4 деловая лексика.
 *
 * Слова setId=343 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   finance_money_types  — coin, banknote, dollar, ruble, cent
 *   finance_actions      — save, lend, owe, donate, inherit
 *   finance_concepts     — credit, payment, wealth, rich, poor
 *   finance_people       — banker, teller, cashier, buyer, seller
 *   finance_everyday     — credit card, piggy bank, gift card, exchange rate, purchase
 *
 * Word IDs: 34301..34325 (setId × 100 + position).
 */
object WordDataEnglishFinanceL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 343, name = "Финансы",
            description = "Базовая лексика про деньги, покупки и счета для повседневных разговоров",
            languagePair = "en-ru",
            topic = "Финансы", level = 1),
    )

    val words: List<WordEntity> = listOf(

        // ── finance_money_types (5) ───────────────────────────────────────

        WordEntity(id = 34301, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "coin", transliteration = "[kɔɪn]", translation = "монета",
            definition = "A small round piece of metal used as money in shops.",
            definitionNative = "Маленький круглый кусочек металла, который используют как деньги в магазинах.",
            example = "The pirate found an old gold coin in the sand.",
            exampleNative = "Пират нашёл в песке старую золотую coin.",
            pos = "noun", semanticGroup = "finance_money_types",
            fillInBlankExclusions = listOf(34302L, 34303L, 34304L, 34305L),
            fillInBlankDistractors = listOf("banknote", "cheque", "receipt", "bill", "price", "bank", "ticket", "letter", "map", "newspaper", "towel", "carpet", "shirt", "sandwich", "magazine", "photo", "umbrella", "pillow"),
            quizConflicts = listOf(34304L, 34305L, 34302L, 34303L)),

        WordEntity(id = 34302, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "banknote", transliteration = "[ˈbæŋkˌnoʊt]", translation = "банкнота, купюра",
            definition = "A piece of paper money you keep in your wallet.",
            definitionNative = "Бумажные деньги, которые лежат в кошельке.",
            example = "I paid with a fifty-euro banknote and got a lot of change.",
            exampleNative = "Я заплатил banknote в пятьдесят евро и получил много сдачи.",
            pos = "noun", semanticGroup = "finance_money_types",
            fillInBlankExclusions = listOf(34301L, 34303L, 34304L, 34305L),
            fillInBlankDistractors = listOf("receipt", "price", "discount", "salary", "debt", "wallet", "purse", "bank", "basket", "jacket", "menu", "meal", "shop", "phone", "sale", "shelf", "hat"),
            quizConflicts = listOf(34304L, 34301L, 34303L)),

        WordEntity(id = 34303, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "dollar", transliteration = "[ˈdɑlər]", translation = "доллар",
            definition = "The main money used in the United States and some other countries.",
            definitionNative = "Главные деньги США и некоторых других стран.",
            example = "The money of the USA is called the dollar.",
            exampleNative = "Деньги США называются dollar.",
            pos = "noun", semanticGroup = "finance_money_types",
            fillInBlankExclusions = listOf(34301L, 34302L, 34304L, 34305L),
            fillInBlankDistractors = listOf("euro", "pound", "ruble", "franc", "yen", "peso", "yuan", "rupee", "crown", "shilling", "lira", "dinar", "krona", "bank", "price", "wallet"),
            quizConflicts = listOf(34304L, 34305L, 34301L, 34302L)),

        WordEntity(id = 34304, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "ruble", transliteration = "[ˈrubəl]", translation = "рубль",
            definition = "The main money used in Russia — it has one hundred kopecks.",
            definitionNative = "Денежная единица России, равная ста копейкам.",
            example = "One hundred kopecks make one ruble.",
            exampleNative = "Сто копеек составляют один ruble.",
            pos = "noun", semanticGroup = "finance_money_types",
            fillInBlankExclusions = listOf(34301L, 34302L, 34303L, 34305L),
            fillInBlankDistractors = listOf("euro", "dollar", "pound", "cent", "yen", "franc", "peso", "yuan", "lira", "rupee", "crown", "shilling", "dinar", "metre", "kilo", "hour", "week"),
            quizConflicts = listOf(34305L, 34301L, 34302L, 34303L)),

        WordEntity(id = 34305, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "cent", transliteration = "[sɛnt]", translation = "цент",
            definition = "A small unit of money — one hundred make a dollar or a euro.",
            definitionNative = "Мелкая денежная единица: сто таких составляют один доллар или евро.",
            example = "Take one cent away from a dollar and you have ninety-nine left.",
            exampleNative = "Отними от доллара один cent, и у тебя останется девяносто девять.",
            pos = "noun", semanticGroup = "finance_money_types",
            fillInBlankExclusions = listOf(34301L, 34302L, 34303L, 34304L),
            fillInBlankDistractors = listOf("euro", "pound", "ruble", "yen", "franc", "peso", "yuan", "rupee", "lira", "crown", "banknote", "metre", "kilo", "hour", "minute", "litre", "week"),
            quizConflicts = listOf(34304L, 34301L, 34303L)),

        // ── finance_actions (5) ───────────────────────────────────────────

        WordEntity(id = 34306, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "save", transliteration = "[seɪv]", translation = "копить, откладывать (деньги)",
            definition = "To put money aside instead of spending it now.",
            definitionNative = "Не тратить всё сразу, а собирать понемногу на что-то нужное.",
            example = "I save a little money every month for a new bike.",
            exampleNative = "Я каждый месяц save немного денег на новый велосипед.",
            pos = "verb", semanticGroup = "finance_actions",
            fillInBlankExclusions = listOf(34307L, 34308L, 34309L, 34310L),
            fillInBlankDistractors = listOf("lose", "waste", "sell", "inherit", "drop", "refuse", "forget", "burn", "hate", "eat", "break", "throw", "wash", "paint", "cook", "clean", "cut", "wear", "read")),

        WordEntity(id = 34307, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "lend", transliteration = "[lɛnd]", translation = "одалживать (давать в долг)",
            definition = "To give something to someone for a while, expecting them to give it back.",
            definitionNative = "Позволить кому-то взять вещь или деньги на время, с возвратом.",
            example = "Libraries lend books to people and get them back a few weeks later.",
            exampleNative = "Библиотеки lend людям книги и через несколько недель получают их обратно.",
            pos = "verb", semanticGroup = "finance_actions",
            fillInBlankExclusions = listOf(34306L, 34308L, 34309L, 34310L),
            quizConflicts = listOf(34308L, 34309L, 34311L),
            fillInBlankDistractors = listOf("borrow", "owe", "sell", "inherit", "buy", "write", "throw", "explain", "describe", "refuse", "steal", "print", "hide", "advertise", "copy", "save")),

        WordEntity(id = 34308, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "owe", transliteration = "[oʊ]", translation = "быть должным (деньги)",
            definition = "To need to pay someone because you took money or bought something.",
            definitionNative = "Взять у кого-то некоторую сумму и пока не вернуть её.",
            example = "How much do I owe you for the coffee?",
            exampleNative = "Сколько я вам owe за кофе?",
            pos = "verb", semanticGroup = "finance_actions",
            fillInBlankExclusions = listOf(34306L, 34307L, 34309L, 34310L),
            quizConflicts = listOf(34307L, 34311L),
            fillInBlankDistractors = listOf("sell", "buy", "save", "inherit", "trust", "need", "help", "know", "like", "miss", "hate", "teach", "hear", "visit", "forget", "want")),

        WordEntity(id = 34309, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "donate", transliteration = "[ˈdoʊneɪt]", translation = "жертвовать, дарить (на благое дело)",
            definition = "To give money or things to help people in need.",
            definitionNative = "Отдать деньги или вещи, чтобы помочь нуждающимся.",
            example = "Many people donate food and clothes to help the homeless.",
            exampleNative = "Многие люди donate еду и одежду, чтобы помочь бездомным.",
            pos = "verb", semanticGroup = "finance_actions",
            fillInBlankExclusions = listOf(34306L, 34307L, 34308L, 34310L),
            fillInBlankDistractors = listOf("steal", "waste", "owe", "inherit", "lose", "refuse", "hide", "burn", "hate", "destroy", "lock", "forget", "spoil", "admire", "break", "ignore", "avoid", "criticise"),
            quizConflicts = listOf(34307L)),

        WordEntity(id = 34310, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "inherit", transliteration = "[ɪnˈhɛrɪt]", translation = "получать в наследство",
            definition = "To get money or things from someone after they die.",
            definitionNative = "Стать хозяином денег или вещей родного человека после его смерти.",
            example = "When the old king dies, his eldest son will inherit the crown.",
            exampleNative = "Когда старый король умрёт, его старший сын inherit корону.",
            pos = "verb", semanticGroup = "finance_actions",
            fillInBlankExclusions = listOf(34306L, 34307L, 34308L, 34309L),
            fillInBlankDistractors = listOf("borrow", "lend", "rent", "owe", "spend", "forget", "invent", "paint", "repair", "cook", "order", "weigh", "deliver", "hire", "print", "decorate", "photograph", "count")),

        // ── finance_concepts (5) ──────────────────────────────────────────

        WordEntity(id = 34311, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "credit", transliteration = "[ˈkrɛdɪt]", translation = "кредит",
            definition = "Money a bank lets you use now and pay back later.",
            definitionNative = "Деньги, которые банк даёт сейчас, а вернуть нужно позже.",
            example = "The bank gave them credit, and they must pay it back within five years.",
            exampleNative = "Банк дал им credit, и они должны вернуть его в течение пяти лет.",
            pos = "noun", semanticGroup = "finance_concepts",
            fillInBlankExclusions = listOf(34312L, 34313L, 34314L, 34315L),
            fillInBlankDistractors = listOf("advice", "insurance", "wealth", "permission", "information", "help", "coffee", "furniture", "paper", "work", "news", "food", "respect", "tea", "music", "homework", "luck", "training", "health"),
            quizConflicts = listOf(34312L, 34321L, 34307L, 34308L)),

        WordEntity(id = 34312, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "payment", transliteration = "[ˈpeɪmənt]", translation = "платёж, оплата",
            definition = "An amount of money you give for something you bought.",
            definitionNative = "Сумма денег, которую отдают за купленную вещь или услугу.",
            example = "The online shop sends the parcel only after it receives your payment.",
            exampleNative = "Интернет-магазин отправляет посылку только после того, как получит ваш payment.",
            pos = "noun", semanticGroup = "finance_concepts",
            fillInBlankExclusions = listOf(34311L, 34313L, 34314L, 34315L),
            quizConflicts = listOf(34321L, 34325L, 34311L),
            fillInBlankDistractors = listOf("refund", "salary", "debt", "price", "discount", "wealth", "apology", "birthday", "mistake", "hobby", "opinion", "illness", "smile", "childhood", "kindness", "holiday", "neighbour", "invitation")),

        WordEntity(id = 34313, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wealth", transliteration = "[wɛlθ]", translation = "богатство, благосостояние",
            definition = "A large amount of money and valuable things that someone has.",
            definitionNative = "Большое количество денег и ценных вещей у человека.",
            example = "The king showed his wealth: ten rooms full of gold and jewels.",
            exampleNative = "Король показал своё wealth: десять комнат, полных золота и драгоценностей.",
            pos = "noun", semanticGroup = "finance_concepts",
            fillInBlankExclusions = listOf(34311L, 34312L, 34314L, 34315L),
            fillInBlankDistractors = listOf("poverty", "debt", "salary", "credit", "payment", "health", "hunger", "illness", "sadness", "wisdom", "anger", "fear", "kindness", "loneliness", "laziness", "weakness", "patience", "boredom", "honesty", "silence"),
            quizConflicts = listOf(34314L)),

        WordEntity(id = 34314, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "rich", transliteration = "[rɪʧ]", translation = "богатый",
            definition = "Having a lot of money and nice things.",
            definitionNative = "Такой, у кого много денег и хороших вещей.",
            example = "He is very rich: he has three big houses and a plane.",
            exampleNative = "Он очень rich: у него три больших дома и самолёт.",
            pos = "adjective", semanticGroup = "finance_concepts",
            fillInBlankExclusions = listOf(34311L, 34312L, 34313L, 34315L),
            fillInBlankDistractors = listOf("poor", "hungry", "weak", "homeless", "lazy", "shy", "tired", "ill", "angry", "thin", "cold", "short", "dirty", "thirsty", "sleepy", "quiet"),
            quizConflicts = listOf(34313L)),

        WordEntity(id = 34315, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "poor", transliteration = "[pʊr]", translation = "бедный",
            definition = "Having very little money and few things.",
            definitionNative = "Такой, у кого очень мало денег и совсем немного вещей.",
            example = "The family was so poor that they had no money for food.",
            exampleNative = "Семья была такой poor, что у них не было денег на еду.",
            pos = "adjective", semanticGroup = "finance_concepts",
            fillInBlankExclusions = listOf(34311L, 34312L, 34313L, 34314L),
            fillInBlankDistractors = listOf("rich", "lucky", "famous", "happy", "strong", "healthy", "noisy", "tired", "busy", "funny", "polite", "clever", "tall", "angry", "quiet", "friendly", "beautiful", "proud")),

        // ── finance_people (5) ────────────────────────────────────────────

        WordEntity(id = 34316, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "banker", transliteration = "[ˈbæŋkər]", translation = "банкир",
            definition = "Someone with a top job in a business that keeps and lends money.",
            definitionNative = "Владелец или руководитель организации, которая хранит чужие деньги и выдаёт займы.",
            example = "He is a banker: he lends millions to companies and earns interest on the loans.",
            exampleNative = "Он banker: выдаёт компаниям миллионные займы и получает с них проценты.",
            pos = "noun", semanticGroup = "finance_people",
            fillInBlankExclusions = listOf(34317L, 34318L, 34319L, 34320L),
            fillInBlankDistractors = listOf("cashier", "teller", "buyer", "waiter", "beggar", "cook", "nurse", "pupil", "postman", "driver", "dentist", "tailor", "cleaner", "gardener", "thief", "lifeguard", "plumber"),
            quizConflicts = listOf(34317L, 34318L)),

        WordEntity(id = 34317, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "teller", transliteration = "[ˈtɛlər]", translation = "кассир в банке, банковский служащий",
            definition = "The bank worker behind the counter who takes and gives out cash.",
            definitionNative = "Тот, кто за стойкой принимает у вкладчиков и выдаёт им наличные.",
            example = "Behind the glass in the bank, a teller was counting cash for a customer.",
            exampleNative = "За стеклом в банке teller отсчитывал наличные для клиента.",
            pos = "noun", semanticGroup = "finance_people",
            fillInBlankExclusions = listOf(34316L, 34318L, 34319L, 34320L),
            fillInBlankDistractors = listOf("buyer", "seller", "shopkeeper", "waiter", "beggar", "thief", "dentist", "pilot", "nurse", "farmer", "cook", "teacher", "tailor", "gardener", "postman", "butcher", "barber", "lifeguard", "plumber"),
            quizConflicts = listOf(34320L, 34316L, 34318L)),

        WordEntity(id = 34318, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "cashier", transliteration = "[kæˈʃɪr]", translation = "кассир (в магазине)",
            definition = "The person at the till in a shop who takes your money.",
            definitionNative = "Тот, кому ты платишь за продукты, а он даёт тебе сдачу и чек.",
            example = "At the supermarket, the cashier took my money and gave me change.",
            exampleNative = "В супермаркете cashier взял мои деньги и дал мне сдачу.",
            pos = "noun", semanticGroup = "finance_people",
            fillInBlankExclusions = listOf(34316L, 34317L, 34319L, 34320L),
            fillInBlankDistractors = listOf("customer", "buyer", "banker", "thief", "cook", "guard", "driver", "doctor", "pilot", "dentist", "farmer", "nurse", "policeman", "pupil", "singer", "postman", "gardener", "cleaner"),
            quizConflicts = listOf(34320L, 34316L, 34317L)),

        WordEntity(id = 34319, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "buyer", transliteration = "[ˈbaɪər]", translation = "покупатель",
            definition = "A person who pays to get something from a seller.",
            definitionNative = "Человек, который платит за вещь и забирает её себе.",
            example = "We want to sell our house and need a buyer.",
            exampleNative = "Мы хотим продать наш дом, и нам нужен buyer.",
            pos = "noun", semanticGroup = "finance_people",
            fillInBlankExclusions = listOf(34316L, 34317L, 34318L, 34320L),
            fillInBlankDistractors = listOf("seller", "cashier", "teller", "guest", "neighbour", "thief", "teacher", "cook", "driver", "waiter", "nurse", "dentist", "farmer", "pilot", "doctor", "singer", "tailor", "baker")),

        WordEntity(id = 34320, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "seller", transliteration = "[ˈsɛlər]", translation = "продавец",
            definition = "A person who offers something for money.",
            definitionNative = "Человек, который предлагает что-то за деньги.",
            example = "I asked the seller to lower the price of the old lamp.",
            exampleNative = "Я попросил seller снизить цену на старую лампу.",
            pos = "noun", semanticGroup = "finance_people",
            fillInBlankExclusions = listOf(34316L, 34317L, 34318L, 34319L),
            quizConflicts = listOf(34317L, 34318L),
            fillInBlankDistractors = listOf("buyer", "customer", "thief", "guest", "waiter", "doctor", "dentist", "pilot", "pupil", "nurse", "postman", "cook", "singer", "actor", "driver", "gardener", "baby", "lifeguard", "barber")),

        // ── finance_everyday (5) ──────────────────────────────────────────

        WordEntity(id = 34321, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "credit card", transliteration = "[ˈkrɛdɪt kɑrd]", translation = "кредитная карта",
            definition = "A piece of plastic for paying now while the bank waits for its money.",
            definitionNative = "Кусочек пластика, которым платишь сейчас, а деньги банку вернёшь потом.",
            example = "I have no cash. Can I pay with my credit card?",
            exampleNative = "У меня нет наличных. Можно заплатить моей credit card?",
            pos = "noun", semanticGroup = "finance_everyday",
            fillInBlankExclusions = listOf(34322L, 34323L, 34324L, 34325L),
            fillInBlankDistractors = listOf("piggy bank", "library card", "birthday card", "playing card", "shopping list", "bus ticket", "passport", "door key", "shopping bag", "school bag", "phone number", "lunch box", "toothbrush", "sun hat", "alarm clock", "driving licence"),
            quizConflicts = listOf(34312L, 34323L, 34311L)),

        WordEntity(id = 34322, setId = 343, languagePair = "en-ru", rarity = "COMMON",
            original = "piggy bank", transliteration = "[ˈpɪɡi bæŋk]", translation = "копилка (детская)",
            definition = "A small box at home where children keep their coins.",
            definitionNative = "Фигурка с прорезью, куда бросают монетки, чтобы собрать нужную сумму.",
            example = "Every day Tom puts a coin in his piggy bank.",
            exampleNative = "Каждый день Том кладёт монету в свою piggy bank.",
            pos = "noun", semanticGroup = "finance_everyday",
            fillInBlankExclusions = listOf(34321L, 34323L, 34324L, 34325L),
            fillInBlankDistractors = listOf("credit card", "gift card", "bus ticket", "phone bill", "shopping list", "library book", "swimming pool", "washing machine", "school bus", "alarm clock", "frying pan", "sleeping bag", "birthday cake", "fish tank", "hair dryer", "football boot")),

        WordEntity(id = 34323, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "gift card", transliteration = "[ɡɪft kɑrd]", translation = "подарочная карта",
            definition = "A birthday present with money on it to spend in a certain shop.",
            definitionNative = "Кусочек пластика с деньгами для покупок — удобный сюрприз на день рождения.",
            example = "My friends gave me a gift card for thirty pounds to spend in a bookshop.",
            exampleNative = "Мои друзья подарили мне gift card на тридцать фунтов в книжный магазин.",
            pos = "noun", semanticGroup = "finance_everyday",
            fillInBlankExclusions = listOf(34321L, 34322L, 34324L, 34325L),
            fillInBlankDistractors = listOf("library card", "phone bill", "piggy bank", "bus ticket", "parking ticket", "shopping list", "birthday cake", "driving licence", "school bag", "train ticket", "door key", "sleeping bag", "coffee cup", "washing machine", "football shirt", "birthday party"),
            quizConflicts = listOf(34321L)),

        WordEntity(id = 34324, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "exchange rate", transliteration = "[ɪksˈʧeɪnʤ reɪt]", translation = "курс валют, обменный курс",
            definition = "The amount of one country's money you get for another country's money.",
            definitionNative = "Цена денег одной страны в деньгах другой.",
            example = "Check the exchange rate before you change your pounds into euros.",
            exampleNative = "Проверьте exchange rate, прежде чем менять свои фунты на евро.",
            pos = "noun", semanticGroup = "finance_everyday",
            fillInBlankExclusions = listOf(34321L, 34322L, 34323L, 34325L),
            fillInBlankDistractors = listOf("piggy bank", "gift card", "price tag", "water bill", "phone bill", "shopping list", "train timetable", "postcode", "room number", "light switch", "front door", "bus stop", "phone number", "birthday cake", "football score", "washing machine", "seat belt", "school uniform")),

        WordEntity(id = 34325, setId = 343, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "purchase", transliteration = "[ˈpɜrʧəs]", translation = "покупка (приобретённый товар)",
            definition = "A thing that someone has paid money to get.",
            definitionNative = "То, что человек выбрал в магазине и за что отдал деньги.",
            example = "She paid in cash and carried her purchase home in a paper bag.",
            exampleNative = "Она заплатила наличными и понесла свою purchase домой в бумажном пакете.",
            pos = "noun", semanticGroup = "finance_everyday",
            fillInBlankExclusions = listOf(34321L, 34322L, 34323L, 34324L),
            quizConflicts = listOf(34312L),
            fillInBlankDistractors = listOf("debt", "discount", "price", "credit", "wealth", "smile", "cashier", "shop", "opinion", "birthday", "hobby", "neighbour", "job", "holiday", "mistake", "childhood", "buyer", "bank")),
    )
}
