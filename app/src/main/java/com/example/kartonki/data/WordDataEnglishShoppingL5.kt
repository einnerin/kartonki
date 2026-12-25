package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Шоппинг и покупки (level 5, носитель языка).
 *
 * Set 357: «Шоппинг и покупки» — экспертная лексика на стыке маркетинга,
 * потребительского права и международной торговли: brand equity, consumer
 * protection, behavioral economics, business strategy, global trade.
 * (L5 / EPIC + LEGENDARY).
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY — два смежных уровня шкалы,
 * EPIC преобладает (узкоспециальная терминология бизнес-стратегии и права).
 *
 * Дополняет уже существующие сеты темы «Шоппинг и покупки»:
 *   - Set 348 (WordDataEnglishShoppingL1L2L3.kt) — L1, COMMON+UNCOMMON, базовая
 *                                                 лексика магазинов и оплаты.
 *   - Set 349 (WordDataEnglishShoppingL1L2L3.kt) — L2, UNCOMMON+RARE, бренды,
 *                                                 скидки, гарантии, онлайн-заказы.
 *   - Set 350 (WordDataEnglishShoppingL1L2L3.kt) — L3, RARE+EPIC, маркетинг,
 *                                                 лояльность, поведенческая экономика.
 *   - Set 356 (WordDataEnglishShoppingL4.kt)     — L4, RARE+EPIC, идёт параллельно.
 *
 * Слова setId=357 не пересекаются с setId=348/349/350. Кросс-топиковые
 * пересечения (consumer/equity/bias/cognitive/tariff/embargo с "Бизнес/
 * Политика/Право/Наука") допустимы по политике 2026-04-20.
 *
 * Все original — многословные термины (кроме `tariff`, `embargo`, `salience`,
 * `disintermediation`), что естественно для C2-уровня деловой лексики.
 *
 * isFillInBlankSafe = false — многословные термины часто дают form mismatch
 * или generic example; пометка снимает их с рассмотрения в FILL_IN_BLANK
 * до отдельного pipeline-прохода.
 *
 * SemanticGroups (5 × 5):
 *   shopping_brand_equity     — brand equity, share of voice, halo effect, top-of-mind, salience
 *   shopping_consumer_law     — consumer protection act, liability waiver, statutory right, recall notice, class action
 *   shopping_marketing_psych  — cognitive bias, loss aversion, social proof, reciprocity rule, choice paralysis
 *   shopping_strategy         — competitive positioning, blue ocean strategy, vertical integration, disintermediation, dynamic pricing
 *   shopping_global_trade     — tariff, customs duty, harmonized code, free trade agreement, embargo
 *
 * Word IDs: 35701..35725 (setId × 100 + position).
 */
object WordDataEnglishShoppingL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 357, name = "Шоппинг и покупки",
            description = "Роскошь и скупость, лавки и торговцы: сорить деньгами, экономить на всём, обирать покупателя",
            languagePair = "en-ru",
            topic = "Шоппинг и покупки", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── shopping_brand_equity (5) ─────────────────────────────────────

        WordEntity(id = 35701, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "lavish", transliteration = "[ˈlævɪʃ]", translation = "пышный, щедрый",
            definition = "Given or done in very generous, almost excessive amounts.",
            definitionNative = "Когда не жалеют ничего: стол ломится, гостей сотни, подарков гора.",
            example = "They threw a lavish wedding with ten courses, live swans, and endless champagne.",
            exampleNative = "Они закатили lavish свадьбу: десять перемен блюд, живые лебеди и нескончаемое шампанское.",
            pos = "adjective", semanticGroup = "shopping_luxury",
            quizConflicts = listOf(35702L, 35703L, 35704L, 35705L, 35707L, 35708L, 35720L),
            fillInBlankDistractors = listOf("frugal", "meager", "squalid", "spartan", "penniless", "perishable", "sedentary", "deciduous", "gullible", "malleable", "posthumous", "negligible", "dormant", "stagnant", "threadbare")),

        WordEntity(id = 35702, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "swanky", transliteration = "[ˈswæŋki]", translation = "шикарный, модный",
            definition = "Stylish and expensive in a way meant to impress; used in casual speech.",
            definitionNative = "О дорогом баре или отеле, куда ходят себя показать: лоск, швейцар, цены кусаются.",
            example = "We put on our best clothes for cocktails at a swanky rooftop bar.",
            exampleNative = "Мы надели всё лучшее, чтобы выпить коктейлей в swanky баре на крыше.",
            pos = "adjective", semanticGroup = "shopping_luxury",
            fillInBlankDistractors = listOf("contagious", "perishable", "sedentary", "remorseful", "biodegradable", "respiratory", "deciduous", "maternal", "verbose", "negligible", "hypothetical", "congenital", "comatose", "muscular", "judicious"),
            quizConflicts = listOf(35701L, 35703L, 35704L, 35705L, 35707L, 35708L)),

        WordEntity(id = 35703, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "exorbitant", transliteration = "[ɪgˈzɔrbɪtənt]", translation = "непомерный (о цене)",
            definition = "Far higher than is fair or reasonable, usually said of prices.",
            definitionNative = "О сумме, от которой глаза на лоб лезут: просят куда больше, чем вещь стоит.",
            example = "The airport hotel charges exorbitant prices for a tiny room with no window.",
            exampleNative = "Отель в аэропорту берёт exorbitant цену за крохотный номер без окна.",
            pos = "adjective", semanticGroup = "shopping_cheating",
            fillInBlankDistractors = listOf("contagious", "nocturnal", "claustrophobic", "aquatic", "barefoot", "eloquent", "sedentary", "remorseful", "deciduous", "muscular", "respiratory", "carnivorous", "melodious", "fidgety", "landlocked"),
            quizConflicts = listOf(35701L, 35702L, 35724L)),

        WordEntity(id = 35704, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "opulent", transliteration = "[ˈɑpjələnt]", translation = "роскошный, богатый",
            definition = "Richly decorated with costly materials such as gold, marble, and silk.",
            definitionNative = "Так выглядят дворцовые залы: мрамор, позолота, шёлк — всё дорогое и в изобилии.",
            example = "The opulent palace had marble stairs, gold ceilings, and silk on every wall.",
            exampleNative = "В opulent дворце были мраморные лестницы, золотые потолки и шёлк на каждой стене.",
            pos = "adjective", semanticGroup = "shopping_luxury",
            quizConflicts = listOf(35701L, 35702L, 35705L, 35707L),
            fillInBlankDistractors = listOf("austere", "portable", "microscopic", "rudimentary", "threadbare", "spartan", "contagious", "perishable", "nomadic", "inflatable", "biodegradable", "makeshift", "sedentary", "negligible", "paperless")),

        WordEntity(id = 35705, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "ostentatious", transliteration = "[ˌɑstənˈteɪʃəs]", translation = "показной, кричаще богатый",
            definition = "Done mainly to impress others with your wealth or importance.",
            definitionNative = "Всё на публику: пусть люди видят, какой я состоятельный и важный.",
            example = "Her ostentatious generosity ended the moment the cameras were turned off.",
            exampleNative = "Её ostentatious щедрость закончилась, как только выключили камеры.",
            pos = "adjective", semanticGroup = "shopping_showy",
            quizConflicts = listOf(35701L, 35702L, 35704L, 35707L, 35708L),
            fillInBlankDistractors = listOf("nocturnal", "sedentary", "deciduous", "perishable", "posthumous", "aquatic", "stagnant", "biodegradable", "respiratory", "arid", "barefoot", "landlocked", "inflatable", "rectangular", "carnivorous")),

        // ── shopping_consumer_law (5) ─────────────────────────────────────

        WordEntity(id = 35706, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "miserly", transliteration = "[ˈmaɪzərli]", translation = "скупой, скаредный",
            definition = "Hating to spend money, even on basic needs.",
            definitionNative = "У такого зимой снега не выпросишь, а свет он гасит даже при гостях.",
            example = "The miserly old landlord wore a coat indoors rather than pay for heating.",
            exampleNative = "Старый miserly домовладелец ходил дома в пальто, лишь бы не платить за отопление.",
            pos = "adjective", semanticGroup = "shopping_stinginess",
            fillInBlankDistractors = listOf("extravagant", "philanthropic", "magnanimous", "altruistic", "posthumous", "adolescent", "extinct", "embryonic", "munificent", "hypothetical", "perishable", "prodigal", "deciduous", "molecular", "biodegradable"),
            quizConflicts = listOf(35715L, 35719L, 35725L)),

        WordEntity(id = 35707, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "gaudy", transliteration = "[ˈgɔdi]", translation = "аляповатый, безвкусно яркий",
            definition = "Too bright and colorful, with far too much decoration.",
            definitionNative = "Всё сразу: розовый, золотой, стразы и перья — глазам больно, а чувства меры ноль.",
            example = "He wore a gaudy orange suit covered in purple sequins and plastic flowers.",
            exampleNative = "На нём был gaudy оранжевый костюм, весь в фиолетовых блёстках и пластиковых цветах.",
            pos = "adjective", semanticGroup = "shopping_showy",
            quizConflicts = listOf(35701L, 35702L, 35704L, 35705L, 35708L),
            fillInBlankDistractors = listOf("somber", "monochrome", "restrained", "modest", "nondescript", "demure", "perishable", "nocturnal", "laconic", "sedentary", "contagious", "reclusive", "subdued", "discreet", "remorseful")),

        WordEntity(id = 35708, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tawdry", transliteration = "[ˈtɔdri]", translation = "дешёвый и безвкусный, мишурный",
            definition = "Looking flashy but badly made and of very low quality.",
            definitionNative = "Издали блестит, а подойдёшь ближе — пластик, фольга и торчащие нитки.",
            example = "The motel lobby was full of tawdry plastic chandeliers and fake gold.",
            exampleNative = "В холле мотеля было полно tawdry пластиковых люстр и поддельного золота.",
            pos = "adjective", semanticGroup = "shopping_showy",
            quizConflicts = listOf(35701L, 35702L, 35705L, 35707L),
            fillInBlankDistractors = listOf("sumptuous", "erudite", "taciturn", "loquacious", "magnanimous", "perishable", "laconic", "itinerant", "belligerent", "deciduous", "remorseful", "sagacious", "clairvoyant", "altruistic", "sedentary")),

        WordEntity(id = 35709, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "emporium", transliteration = "[ɛmˈpɔriəm]", translation = "торговый дом, большой магазин",
            definition = "A grand old word for a large store with a huge choice of goods.",
            definitionNative = "Так торжественно называют место, где под одной крышей продаётся всё на свете.",
            example = "The three-story emporium sold everything from silk scarves to grand pianos.",
            exampleNative = "В трёхэтажном emporium продавалось всё: от шёлковых платков до роялей.",
            pos = "noun", semanticGroup = "shopping_sellers",
            quizConflicts = listOf(35710L, 35712L),
            fillInBlankDistractors = listOf("sanatorium", "conservatory", "infirmary", "asylum", "necropolis", "cloister", "aqueduct", "citadel", "minaret", "tenement", "viaduct", "mausoleum", "crematorium", "observatory", "seminary")),

        WordEntity(id = 35710, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "purveyor", transliteration = "[pərˈveɪər]", translation = "поставщик (продуктов, товаров)",
            definition = "A person or company that supplies food or other goods as a business.",
            definitionNative = "Кто снабжает рестораны и лавки: сыр, мясо, вино — всё приходит от него.",
            example = "The village's oldest purveyor of fine cheeses supplies every restaurant in the valley.",
            exampleNative = "Старейший в деревне purveyor изысканных сыров снабжает все рестораны долины.",
            pos = "noun", semanticGroup = "shopping_sellers",
            quizConflicts = listOf(35709L, 35711L, 35712L),
            fillInBlankDistractors = listOf("stowaway", "undertaker", "castaway", "lexicographer", "coroner", "vagabond", "neurologist", "midwife", "recluse", "misanthrope", "paleontologist", "metallurgist", "centurion", "heretic", "parishioner")),

        // ── shopping_marketing_psych (5) ──────────────────────────────────

        WordEntity(id = 35711, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "hawker", transliteration = "[ˈhɔkər]", translation = "уличный торговец, лоточник",
            definition = "A person who shouts to sell cheap things to people passing by.",
            definitionNative = "Он зазывает прохожих и продаёт всякую мелочь с рук или с раскладного столика.",
            example = "On the beach, a hawker shouted, \"Cold drinks! Ice cream!\" and sold them from a basket.",
            exampleNative = "На пляже hawker кричал: «Холодные напитки! Мороженое!» — и продавал их из корзины.",
            pos = "noun", semanticGroup = "shopping_sellers",
            quizConflicts = listOf(35710L, 35721L),
            fillInBlankDistractors = listOf("magistrate", "taxidermist", "choreographer", "notary", "ventriloquist", "stowaway", "curator", "cellist", "philanthropist", "geologist", "sculptor", "playwright", "paleontologist", "pallbearer", "monarch")),

        WordEntity(id = 35712, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "haberdashery", transliteration = "[ˈhæbərˌdæʃəri]", translation = "магазин мужской одежды",
            definition = "A shop selling suits, hats, ties, and other clothing for men.",
            definitionNative = "Сюда джентльмен шёл за шляпой, галстуком, запонками и хорошей сорочкой.",
            example = "Grandpa bought his felt hats and silk ties at a small haberdashery downtown.",
            exampleNative = "Дедушка покупал фетровые шляпы и шёлковые галстуки в маленьком haberdashery в центре города.",
            pos = "noun", semanticGroup = "shopping_sellers",
            quizConflicts = listOf(35709L, 35710L),
            fillInBlankDistractors = listOf("apothecary", "delicatessen", "dispensary", "infirmary", "aquarium", "conservatory", "sanatorium", "quarry", "cistern", "cloister", "patisserie", "brasserie", "mortuary", "foundry", "seminary")),

        WordEntity(id = 35713, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "wares", transliteration = "[wɛrz]", translation = "товары (торговца, ремесленника)",
            definition = "Things that a merchant or craftsman offers for sale.",
            definitionNative = "То, что мастер или купец выкладывает на прилавок и расхваливает покупателям.",
            example = "Potters spread their wares on blankets and waited for the first buyers.",
            exampleNative = "Гончары разложили свои wares на покрывалах и стали ждать первых покупателей.",
            pos = "noun", semanticGroup = "shopping_goods",
            quizConflicts = listOf(35716L, 35717L, 35718L),
            fillInBlankDistractors = listOf("grievances", "dialects", "mortgages", "tonsils", "alibis", "qualms", "predecessors", "eardrums", "liabilities", "nostrils", "hiccups", "premonitions", "misgivings", "loopholes", "ancestors")),

        WordEntity(id = 35714, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "spendthrift", transliteration = "[ˈspɛndˌθrɪft]", translation = "транжира, мот",
            definition = "Someone who wastes money carelessly and never saves any.",
            definitionNative = "Деньги у него не держатся: утром получил, а вечером в кармане уже пусто.",
            example = "My brother is a spendthrift whose paycheck is gone by the second day.",
            exampleNative = "Мой брат — spendthrift: уже на второй день от его зарплаты ничего не остаётся.",
            pos = "noun", semanticGroup = "shopping_waste",
            quizConflicts = listOf(35715L, 35720L),
            fillInBlankDistractors = listOf("penny-pincher", "skinflint", "miser", "misanthrope", "polymath", "virtuoso", "sycophant", "proofreader", "southpaw", "luminary", "hermit", "demagogue", "valedictorian", "recluse", "ventriloquist")),

        WordEntity(id = 35715, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "cheapskate", transliteration = "[ˈʧipˌskeɪt]", translation = "скряга, жмот",
            definition = "A person who avoids paying for anything whenever possible.",
            definitionNative = "Удавится за копейку: в кафе вечно ждёт, что заплатят другие.",
            example = "He's such a cheapskate that he reuses tea bags and never leaves a tip.",
            exampleNative = "Он такой cheapskate, что заваривает один пакетик чая по нескольку раз и никогда не оставляет чаевых.",
            pos = "noun", semanticGroup = "shopping_stinginess",
            fillInBlankDistractors = listOf("philanthropist", "spendthrift", "virtuoso", "workaholic", "prodigy", "connoisseur", "pessimist", "polymath", "bibliophile", "cinephile", "gourmand", "gadabout", "luminary", "chatterbox", "bookworm"),
            quizConflicts = listOf(35706L, 35714L, 35719L, 35725L)),

        // ── shopping_strategy (5) ─────────────────────────────────────────

        WordEntity(id = 35716, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "knickknack", transliteration = "[ˈnɪkˌnæk]", translation = "безделушка",
            definition = "A small decorative object that has little value.",
            definitionNative = "Стеклянная рыбка или гипсовый ангелочек на полке: пользы никакой, зато мило.",
            example = "Grandma brought home a china cat, one more knickknack for her crowded shelf.",
            exampleNative = "Бабушка принесла домой фарфорового кота — ещё одну knickknack для своей забитой полки.",
            pos = "noun", semanticGroup = "shopping_goods",
            quizConflicts = listOf(35713L, 35717L, 35718L),
            fillInBlankDistractors = listOf("soliloquy", "conundrum", "subpoena", "eulogy", "armistice", "cloudburst", "affidavit", "estuary", "ravine", "epiphany", "moratorium", "verdict", "referendum", "alibi", "premonition")),

        WordEntity(id = 35717, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "paraphernalia", transliteration = "[ˌpɛrəfəˈneɪljə]", translation = "принадлежности, всякая всячина",
            definition = "All the different items needed for a certain activity or hobby.",
            definitionNative = "Весь набор для увлечения: у фотографа — штатив и объективы, у туриста — палатка.",
            example = "The garage is packed with fishing paraphernalia: rods, nets, hooks, and boots.",
            exampleNative = "Гараж забит рыболовными paraphernalia: удочками, сетями, крючками и сапогами.",
            pos = "noun", semanticGroup = "shopping_goods",
            quizConflicts = listOf(35713L, 35716L, 35718L),
            fillInBlankDistractors = listOf("jurisprudence", "claustrophobia", "vernacular", "sovereignty", "euphoria", "hypocrisy", "austerity", "insolvency", "nepotism", "lethargy", "matrimony", "sarcasm", "etiquette", "litigation", "camaraderie")),

        WordEntity(id = 35718, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "memorabilia", transliteration = "[ˌmɛmərəˈbiljə]", translation = "памятные вещи, сувениры для коллекции",
            definition = "Items collected because they are linked to a famous person or past event.",
            definitionNative = "Гитара рок-звезды, афиша легендарного концерта: их берегут ради связи с прошлым.",
            example = "His den is full of baseball memorabilia: signed balls, old tickets, team caps.",
            exampleNative = "Его кабинет забит memorabilia, связанными с бейсболом: мячами с автографами, старыми билетами, командными кепками.",
            pos = "noun", semanticGroup = "shopping_goods",
            quizConflicts = listOf(35713L, 35716L, 35717L),
            fillInBlankDistractors = listOf("cutlery", "livestock", "foliage", "upholstery", "poultry", "masonry", "vegetation", "sewage", "diplomacy", "turbulence", "inflation", "anesthesia", "dehydration", "seafood", "pottery")),

        WordEntity(id = 35719, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "avarice", transliteration = "[ˈævərəs]", translation = "алчность, жадность",
            definition = "An extreme desire to get and keep as much money as possible.",
            definitionNative = "Ненасытное желание богатства: сундуки давно полны, а всё мало.",
            example = "Rich beyond measure, he still robbed his own sister out of pure avarice.",
            exampleNative = "Несметно богатый, он всё равно обокрал родную сестру из чистой avarice.",
            pos = "noun", semanticGroup = "shopping_stinginess",
            fillInBlankDistractors = listOf("altruism", "benevolence", "generosity", "compassion", "gratitude", "hospitality", "chivalry", "punctuality", "humility", "frostbite", "dehydration", "insomnia", "arithmetic", "photosynthesis", "solidarity"),
            quizConflicts = listOf(35706L, 35715L, 35722L)),

        WordEntity(id = 35720, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "squander", transliteration = "[ˈskwɑndər]", translation = "растрачивать, проматывать",
            definition = "To waste money, time, or a chance on useless things.",
            definitionNative = "Бездумно спускать деньги или время на ерунду — так, что потом жалеешь.",
            example = "Don't squander your whole inheritance on slot machines and fancy cars.",
            exampleNative = "Не надо squander всё своё наследство на игровые автоматы и шикарные машины.",
            pos = "verb", semanticGroup = "shopping_waste",
            quizConflicts = listOf(35701L, 35714L),
            fillInBlankDistractors = listOf("salvage", "marinate", "accumulate", "safeguard", "proofread", "interrogate", "impersonate", "pollinate", "caramelize", "appease", "illustrate", "replenish", "embroider", "amputate", "vaccinate")),

        // ── shopping_global_trade (5) ─────────────────────────────────────

        WordEntity(id = 35721, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "peddle", transliteration = "[ˈpɛdəl]", translation = "торговать вразнос",
            definition = "To go from place to place selling small things.",
            definitionNative = "Ходить от двери к двери и уговаривать хозяев купить какую-нибудь мелочь.",
            example = "Every summer the boys peddle homemade cookies door to door in our neighborhood.",
            exampleNative = "Каждое лето мальчишки peddle домашним печеньем, обходя наш район дом за домом.",
            pos = "verb", semanticGroup = "shopping_sellers",
            quizConflicts = listOf(35711L, 35722L, 35725L),
            fillInBlankDistractors = listOf("dissect", "interrogate", "ventilate", "impeach", "ferment", "prosecute", "navigate", "pollinate", "litigate", "extradite", "antagonize", "illuminate", "hypnotize", "evict", "fumigate")),

        WordEntity(id = 35722, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "hoard", transliteration = "[hɔrd]", translation = "запасать впрок",
            definition = "To collect and hide away much more of something than you need.",
            definitionNative = "Набивать кладовку сверх всякой меры: вдруг завтра полки в магазинах опустеют.",
            example = "Some people hoard canned food in the basement in case of a big storm.",
            exampleNative = "Некоторые люди hoard консервы в подвале на случай сильной бури.",
            pos = "verb", semanticGroup = "shopping_stinginess",
            fillInBlankDistractors = listOf("refute", "console", "pollinate", "extradite", "reconcile", "bankrupt", "tranquilize", "acquit", "impeach", "antagonize", "interrogate", "emancipate", "deport", "serenade", "enlist"),
            quizConflicts = listOf(35719L, 35721L, 35725L)),

        WordEntity(id = 35723, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "swindle", transliteration = "[ˈswɪndəl]", translation = "обманывать, выманивать деньги",
            definition = "To take someone's money by lying to them.",
            definitionNative = "Плести человеку небылицы, чтобы он сам отдал свои сбережения.",
            example = "Fake charities swindle kind people by collecting money for children who don't exist.",
            exampleNative = "Фальшивые благотворительные фонды swindle добрых людей, собирая деньги на детей, которых не существует.",
            pos = "verb", semanticGroup = "shopping_cheating",
            quizConflicts = listOf(35724L, 35725L),
            fillInBlankDistractors = listOf("compensate", "nourish", "hospitalize", "subsidize", "evacuate", "acquit", "extradite", "nurture", "pollinate", "marinate", "ferment", "reimburse", "rejuvenate", "liberate", "vaccinate")),

        WordEntity(id = 35724, setId = 357, languagePair = "en-ru", rarity = "EPIC",
            original = "fleece", transliteration = "[flis]", translation = "обирать, обдирать как липку",
            definition = "To shamelessly overcharge someone, taking as much as you can get.",
            definitionNative = "Заламывать такую плату, что доверчивый клиент уходит с пустым кошельком.",
            example = "Some taxi drivers fleece tourists who don't know the usual fare.",
            exampleNative = "Некоторые таксисты fleece туристов, которые не знают обычной стоимости поездки.",
            pos = "verb", semanticGroup = "shopping_cheating",
            fillInBlankDistractors = listOf("sedate", "emulate", "dissect", "marinate", "subpoena", "acquit", "impeach", "pollinate", "extradite", "refute", "nullify", "baptize", "incubate", "exhume", "immunize"),
            quizConflicts = listOf(35703L, 35723L)),

        WordEntity(id = 35725, setId = 357, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "scrimp", transliteration = "[skrɪmp]", translation = "экономить на всём, урезать расходы",
            definition = "To live on as little as possible, giving up even small pleasures.",
            definitionNative = "Отказывать себе даже в кофе и новых носках, чтобы свести концы с концами.",
            example = "They had to scrimp for years just to afford a used car.",
            exampleNative = "Им пришлось годами scrimp, чтобы купить хотя бы подержанную машину.",
            pos = "verb", semanticGroup = "shopping_stinginess",
            fillInBlankDistractors = listOf("hibernate", "meander", "frolic", "ruminate", "gallivant", "coalesce", "daydream", "saunter", "reminisce", "canoodle", "stagnate", "slumber", "splurge", "levitate", "sleepwalk"),
            quizConflicts = listOf(35706L, 35715L, 35721L, 35722L, 35723L)),
    )
}
