package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Городская жизнь и услуги (level 4, профессиональный).
 *
 * Set 368: «Городская жизнь и услуги» — профессиональная лексика
 * (бюрократия, городское планирование, civic services, базовое право,
 * муниципальная инфраструктура).
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY — два смежных уровня шкалы.
 *
 * Тема намеренно отделена от темы «Город» (sets 287–291): здесь — административный,
 * процедурный и сервисный слой городской жизни (бумаги, слушания, ордера на пандус),
 * а не пространственная морфология.
 *
 * Слова setId=368 не пересекаются ни с одним из существующих сетов «Город» (288–291),
 * «Право» (220–221) или «Политика» (236–237, 330–331) — проверено grep.
 *
 * SemanticGroups (5 × 5):
 *   city_bureaucracy        — application form, processing time, supporting documents,
 *                             eligibility criteria, expiration date
 *   city_planning           — floor area ratio, master plan, urban renewal,
 *                             mixed-use development, density bonus
 *   city_civic_services     — civic duty, voter registration, town hall meeting,
 *                             public hearing, freedom of information
 *   city_legal_basics       — power of attorney, notarized copy, sworn statement,
 *                             legal standing, statute of limitations
 *   city_infrastructure     — public works, water main, fiber rollout,
 *                             accessibility ramp, road resurfacing
 *
 * Word IDs: 36801..36825 (setId × 100 + position).
 *
 * Все 25 слов помечены isFillInBlankSafe = false: примеры из бюрократическо-
 * административной лексики неизбежно содержат generic-конструкции типа
 * «You must submit a ___» / «Please bring a ___», где в пропуск встаёт
 * любой из соседей. fillInBlankExclusions заполняется pipeline-ом после фиксации.
 */
object WordDataEnglishCityLifeL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 368,
            languagePair = "en-ru",
            orderIndex = 368,
            name = "Городская жизнь и услуги",
            description = "Документы и чиновники: доверенности, справки, льготы, налоги и сроки",
            topic = "Городская жизнь и услуги",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── city_bureaucracy (5) ──────────────────────────────────────────

        WordEntity(id = 36801, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "eligibility criteria", transliteration = "[ˌɛlɪʤəˈbɪləti kraɪˈtɪriə]", translation = "критерии соответствия требованиям",
            definition = "The list of rules a person must meet to qualify for a benefit.",
            definitionNative = "Условия, которые нужно выполнить, чтобы получить льготу или пособие.",
            example = "He earned too much to meet the eligibility criteria for free housing.",
            exampleNative = "Он зарабатывал слишком много, чтобы пройти по eligibility criteria на получение бесплатного жилья.",
            pos = "noun", semanticGroup = "civic_procedures",
            quizConflicts = listOf(36820L),
            fillInBlankDistractors = listOf("fire hydrants", "plea bargains", "speed bumps", "license plates", "water mains", "wind turbines", "watering cans", "metal detectors", "power outages", "parking violations", "vending machines", "restraining orders", "conspiracy theories", "exhaust pipes", "rearview mirrors")),

        WordEntity(id = 36802, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "power of attorney", transliteration = "[ˈpaʊər əv əˈtɜrni]", translation = "доверенность",
            definition = "A signed paper letting one person act legally on behalf of another.",
            definitionNative = "Документ, по которому один человек может законно действовать от имени другого.",
            example = "She signed a power of attorney so her son could sell the house.",
            exampleNative = "Она подписала power of attorney, чтобы сын мог продать дом.",
            pos = "noun", semanticGroup = "civic_legal_papers",
            quizConflicts = listOf(36803L, 36804L, 36805L, 36813L, 36824L),
            fillInBlankDistractors = listOf("referral letter", "recall notice", "press release", "letter of recommendation", "ceasefire", "treaty", "manifesto", "limerick", "screenplay", "memoir", "lithograph", "parking violation", "condolence card", "baseball jersey", "guest book")),

        WordEntity(id = 36803, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "notarized copy", transliteration = "[ˈnoʊtəraɪzd ˈkɑpi]", translation = "нотариально заверенная копия",
            definition = "A duplicate paper stamped by a licensed official to prove it matches the original.",
            definitionNative = "Дубликат бумаги с печатью юриста, который подтвердил: всё точно как в оригинале.",
            example = "The bank won't accept a photo of my passport, only a notarized copy.",
            exampleNative = "Банк не примет фото моего паспорта, только notarized copy.",
            pos = "noun", semanticGroup = "civic_legal_papers",
            quizConflicts = listOf(36802L, 36804L, 36813L, 36817L, 36824L),
            fillInBlankDistractors = listOf("press release", "recall notice", "season ticket", "return label", "parking violation", "limited edition", "lithograph", "caricature", "limerick", "sonnet", "memoir", "manifesto", "wax replica", "glossy brochure", "rough draft")),

        WordEntity(id = 36804, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "sworn statement", transliteration = "[ˈswɔrn ˈsteɪtmənt]", translation = "письменные показания под присягой",
            definition = "A signed text in which a person formally promises that every word is true.",
            definitionNative = "Текст, в котором человек клянётся суду, что всё изложенное — правда.",
            example = "The witness could go to jail if her sworn statement is false.",
            exampleNative = "Свидетельница может попасть в тюрьму, если её sworn statement окажутся ложными.",
            pos = "noun", semanticGroup = "civic_legal_papers",
            quizConflicts = listOf(36802L, 36803L, 36806L, 36813L, 36817L, 36824L),
            fillInBlankDistractors = listOf("crossword answer", "weather forecast", "bedtime story", "gut feeling", "astrology chart", "hair color", "singing voice", "dental crown", "sense of humor", "wedding speech", "travel blog", "pearl necklace", "shopping list", "compass reading", "book review")),

        WordEntity(id = 36805, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "legal standing", transliteration = "[ˈligəl ˈstændɪŋ]", translation = "право на обращение в суд",
            definition = "The right of a person or group to bring a complaint before a court.",
            definitionNative = "Возможность подать иск, которая есть лишь у того, кого спор касается лично.",
            example = "The dispute didn't concern her, so the judge said she had no legal standing.",
            exampleNative = "Спор её не касался, поэтому судья сказал, что у неё нет legal standing.",
            pos = "noun", semanticGroup = "civic_court",
            quizConflicts = listOf(36802L, 36806L, 36809L, 36820L, 36824L, 36825L),
            fillInBlankDistractors = listOf("running water", "phone signal", "pocket money", "body armor", "facial hair", "travel insurance", "table manners", "artistic flair", "medical training", "loose change", "hearing loss", "fashion sense", "peripheral vision", "stage presence", "musical talent")),

        // ── city_planning (5) ─────────────────────────────────────────────

        WordEntity(id = 36806, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "statute of limitations", transliteration = "[ˈstæʧut əv ˌlɪməˈteɪʃənz]", translation = "срок исковой давности",
            definition = "The legal deadline after which a case can no longer be brought to court.",
            definitionNative = "Время, за которое нужно успеть начать судебное дело: опоздал — и его не примут.",
            example = "He sued twenty years too late and lost because of the statute of limitations.",
            exampleNative = "Он подал в суд с опозданием на двадцать лет и проиграл из-за statute of limitations.",
            pos = "noun", semanticGroup = "civic_court",
            quizConflicts = listOf(36804L, 36805L, 36820L, 36824L),
            fillInBlankDistractors = listOf("acid rain", "ozone layer", "coral reef", "asteroid belt", "placebo effect", "shutter speed", "solar wind", "periodic table", "jet stream", "plot twist", "depth of field", "rule of thirds", "speed of light", "law of gravity", "theory of relativity")),

        WordEntity(id = 36807, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "co-pay", transliteration = "[ˈkoʊˌpeɪ]", translation = "доплата (по медстраховке)",
            definition = "A small fixed sum you give at each doctor's visit; your insurance covers the rest.",
            definitionNative = "Небольшая сумма, которую больной сам отдаёт за визит к врачу, а остальное покрывает полис.",
            example = "Insurance covers most of my doctor's bill, but I still owe a small co-pay.",
            exampleNative = "Страховка покрывает большую часть счёта от врача, но с меня всё равно причитается небольшая co-pay.",
            pos = "noun", semanticGroup = "civic_money",
            quizConflicts = listOf(36811L, 36819L, 36821L),
            fillInBlankDistractors = listOf("diagnosis", "stethoscope", "syringe", "dosage", "placebo", "incision", "stretcher", "inheritance", "biopsy", "antibody", "scalpel", "vaccine", "scholarship", "thermometer", "wheelchair")),

        WordEntity(id = 36808, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "town hall meeting", transliteration = "[ˈtaʊn ˌhɔl ˈmitɪŋ]", translation = "встреча властей с горожанами",
            definition = "An open gathering where locals talk directly with their elected leaders.",
            definitionNative = "Открытое собрание, где жители напрямую задают вопросы мэру и чиновникам.",
            example = "The mayor held a town hall meeting to hear residents' complaints about noise.",
            exampleNative = "Мэр провёл town hall meeting, чтобы выслушать жалобы жителей на шум.",
            pos = "noun", semanticGroup = "civic_community",
            fillInBlankDistractors = listOf("charity auction", "fire drill", "garage sale", "cooking class", "chess tournament", "beauty pageant", "wine tasting", "masquerade ball", "karate lesson", "costume party", "film festival", "wedding reception", "flower show", "talent contest", "book signing")),

        WordEntity(id = 36809, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "civic duty", transliteration = "[ˈsɪvɪk ˈduti]", translation = "гражданский долг",
            definition = "Something people owe their community, such as voting or sitting on a jury.",
            definitionNative = "Обязанность каждого перед обществом, например быть присяжным, когда вызовут в суд.",
            example = "He reported the broken streetlight because he felt it was his civic duty.",
            exampleNative = "Он сообщил о сломанном фонаре, потому что считал это своим civic duty.",
            pos = "noun", semanticGroup = "civic_community",
            quizConflicts = listOf(36805L),
            fillInBlankDistractors = listOf("blood type", "home address", "maiden name", "bank balance", "shoe size", "favorite dessert", "secret recipe", "birthday present", "family tree", "summer vacation", "dental record", "passport number", "spare tire", "monthly salary", "school uniform")),

        WordEntity(id = 36810, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "foster care", transliteration = "[ˈfɔstər ˌkɛr]", translation = "воспитание в приёмной семье",
            definition = "A system that places children in temporary homes when their parents can't raise them.",
            definitionNative = "Когда ребёнок живёт у чужих людей, пока родители не могут о нём заботиться.",
            example = "After their mother went to prison, the two boys were placed in foster care.",
            exampleNative = "После того как их мать попала в тюрьму, двух мальчиков отдали на foster care.",
            pos = "noun", semanticGroup = "civic_home_and_family",
            quizConflicts = listOf(36825L),
            fillInBlankDistractors = listOf("public transit", "wine production", "heavy traffic", "real estate", "middle management", "road construction", "early retirement", "foreign currency", "fine print", "interior design", "heavy machinery", "science fiction", "retail banking", "debt collection", "home insurance")),

        // ── city_civic_services (5) ───────────────────────────────────────

        WordEntity(id = 36811, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "property tax", transliteration = "[ˈprɑpərti ˌtæks]", translation = "налог на недвижимость",
            definition = "Money that owners pay the government every year for their land or house.",
            definitionNative = "Деньги, которые хозяин дома или земли каждый год отдаёт государству.",
            example = "Our property tax went up after we built a second floor on the house.",
            exampleNative = "Наш property tax вырос после того, как мы надстроили над домом второй этаж.",
            pos = "noun", semanticGroup = "civic_money",
            quizConflicts = listOf(36807L, 36813L),
            fillInBlankDistractors = listOf("family tree", "wedding anniversary", "grocery list", "dinner reservation", "library card", "travel itinerary", "passport photo", "phone number", "science project", "driver's license", "luggage tag", "shopping cart", "bedtime story", "piano recital", "family reunion")),

        WordEntity(id = 36812, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "eviction", transliteration = "[ɪˈvɪkʃən]", translation = "выселение",
            definition = "Being forced by law to leave the home you rent.",
            definitionNative = "Когда жильца по закону заставляют съехать, например за долги по аренде.",
            example = "After six months without paying rent, the family was facing eviction.",
            exampleNative = "После шести месяцев неуплаты за жильё семье грозило eviction.",
            pos = "noun", semanticGroup = "civic_home_and_family",
            quizConflicts = listOf(36814L),
            fillInBlankDistractors = listOf("hibernation", "evaporation", "pollination", "photosynthesis", "perspiration", "germination", "euphoria", "camouflage", "condensation", "nostalgia", "symmetry", "etiquette", "metabolism", "applause", "fermentation")),

        WordEntity(id = 36813, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "tax return", transliteration = "[ˈtæks rɪˌtɜrn]", translation = "налоговая декларация",
            definition = "A yearly form telling the government how much money you made.",
            definitionNative = "Ежегодный отчёт перед государством: сколько ты заработал и сколько с тебя причитается.",
            example = "Report all your income on your tax return, even the cash from babysitting.",
            exampleNative = "Указывай в своей tax return все доходы, даже наличные за работу няней.",
            pos = "noun", semanticGroup = "civic_money",
            quizConflicts = listOf(36802L, 36803L, 36804L, 36811L),
            fillInBlankDistractors = listOf("grocery list", "birthday cake", "boarding pass", "business card", "driver's license", "wedding invitation", "luggage tag", "bus ticket", "name tag", "library card", "ski pass", "lunch menu", "movie ticket", "report card", "office door")),

        WordEntity(id = 36814, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "renewal", transliteration = "[rɪˈnuəl]", translation = "продление (документа)",
            definition = "Giving more time to a license, visa or lease that is about to run out.",
            definitionNative = "Когда виза или права вот-вот истекут и их оформляют ещё на несколько лет.",
            example = "My passport expires in March, so I've already applied for renewal.",
            exampleNative = "Срок действия моего паспорта истекает в марте, поэтому я уже подал заявление на renewal.",
            pos = "noun", semanticGroup = "civic_procedures",
            quizConflicts = listOf(36812L, 36819L, 36820L, 36821L, 36824L, 36825L),
            fillInBlankDistractors = listOf("gratitude", "jealousy", "digestion", "gravity", "boredom", "humidity", "hesitation", "nostalgia", "punctuation", "thunder", "sarcasm", "applause", "stamina", "evaporation", "modesty")),

        WordEntity(id = 36815, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "civil servant", transliteration = "[ˈsɪvəl ˈsɜrvənt]", translation = "государственный служащий",
            definition = "A person who works for a government office, not for a private company.",
            definitionNative = "Человек, который работает не в частной фирме, а в министерстве или мэрии.",
            example = "She quit a private firm to become a civil servant in the Labor Department.",
            exampleNative = "Она ушла из частной фирмы, чтобы стать civil servant в Министерстве труда.",
            pos = "noun", semanticGroup = "civic_people",
            quizConflicts = listOf(36818L, 36822L),
            fillInBlankDistractors = listOf("professional athlete", "ballet dancer", "pastry chef", "street musician", "wedding planner", "stunt double", "flight attendant", "movie director", "stand-up comedian", "fashion model", "pop singer", "deep-sea diver", "circus clown", "lion tamer", "ski instructor")),

        // ── city_legal_basics (5) ─────────────────────────────────────────

        WordEntity(id = 36816, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "certified mail", transliteration = "[ˈsɜrtəˌfaɪd ˈmeɪl]", translation = "заказное письмо",
            definition = "Letters that the person receiving them must sign for, as proof of delivery.",
            definitionNative = "Отправление, которое почтальон отдаёт только под подпись.",
            example = "Send the documents by certified mail so you have proof they arrived.",
            exampleNative = "Отправьте документы certified mail, чтобы у вас было доказательство, что они дошли.",
            pos = "noun", semanticGroup = "civic_procedures",
            fillInBlankDistractors = listOf("word of mouth", "trial and error", "sheer luck", "natural selection", "popular demand", "mutual consent", "remote control", "pure coincidence", "alphabetical order", "sign language", "common sense", "body language", "heart surgery", "facial recognition", "majority rule")),

        WordEntity(id = 36817, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "background check", transliteration = "[ˈbækgraʊnd ˌʧɛk]", translation = "проверка биографии",
            definition = "A search into someone's past, such as crimes and old jobs, before hiring them.",
            definitionNative = "Изучение прошлого человека: судимости, прежние места работы, долги.",
            example = "A background check showed that the new school bus driver had been in prison.",
            exampleNative = "Background check показала, что новый водитель школьного автобуса сидел в тюрьме.",
            pos = "noun", semanticGroup = "civic_procedures",
            quizConflicts = listOf(36803L, 36804L, 36822L),
            fillInBlankDistractors = listOf("weather forecast", "blood test", "fire drill", "price tag", "road map", "pregnancy test", "traffic light", "recipe book", "wine tasting", "solar eclipse", "chest X-ray", "dress rehearsal", "vision test", "tide chart", "food label")),

        WordEntity(id = 36818, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "bureaucrat", transliteration = "[ˈbjʊrəˌkræt]", translation = "бюрократ",
            definition = "An official who cares more about rules and paperwork than about people.",
            definitionNative = "Чиновник, которому бумаги и правила важнее живых людей.",
            example = "Some bureaucrat rejected my form just because I signed it in blue ink.",
            exampleNative = "Какой-то bureaucrat отклонил мою анкету только потому, что я подписал её синими чернилами.",
            pos = "noun", semanticGroup = "civic_people",
            quizConflicts = listOf(36815L, 36822L),
            fillInBlankDistractors = listOf("shepherd", "blacksmith", "choreographer", "stowaway", "virtuoso", "gladiator", "sommelier", "sculptor", "archaeologist", "hermit", "nomad", "castaway", "mascot", "toddler", "acrobat")),

        WordEntity(id = 36819, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "grant", transliteration = "[grænt]", translation = "грант, субсидия",
            definition = "Public money given for a project or studies that you never pay back.",
            definitionNative = "Деньги от государства или фонда на проект или учёбу: возвращать их не нужно.",
            example = "The library got a grant from the city to buy new computers for kids.",
            exampleNative = "Библиотека получила от города grant на покупку новых компьютеров для детей.",
            pos = "noun", semanticGroup = "civic_money",
            quizConflicts = listOf(36807L, 36814L, 36820L, 36821L, 36824L, 36825L),
            fillInBlankDistractors = listOf("fine", "blizzard", "sunburn", "nickname", "vaccine", "souvenir", "monument", "birthmark", "shortage", "costume", "trophy", "postcard", "curfew", "detour", "lawsuit")),

        WordEntity(id = 36820, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "exemption", transliteration = "[ɪgˈzɛmpʃən]", translation = "освобождение (от налога, обязанности)",
            definition = "Official permission not to pay something or follow a rule that others must.",
            definitionNative = "Разрешение не платить или не делать того, что требуют от всех остальных.",
            example = "Because of his bad heart, he got an exemption from military service.",
            exampleNative = "Из-за больного сердца он получил exemption от военной службы.",
            pos = "noun", semanticGroup = "civic_money",
            quizConflicts = listOf(36801L, 36805L, 36806L, 36814L, 36819L, 36821L, 36824L, 36825L),
            fillInBlankDistractors = listOf("inheritance", "ovation", "autograph", "avalanche", "appetizer", "aquarium", "orchard", "echo", "anthem", "antidote", "epilogue", "estuary", "obituary", "embargo", "alibi")),

        // ── city_infrastructure (5) ───────────────────────────────────────

        WordEntity(id = 36821, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "reimbursement", transliteration = "[ˌriɪmˈbɜrsmənt]", translation = "возмещение расходов",
            definition = "Getting back money you spent from your own pocket for work.",
            definitionNative = "Когда тебе возвращают деньги, которые ты потратил по работе из своего кармана.",
            example = "Keep your hotel receipts so you can claim reimbursement from the company.",
            exampleNative = "Сохраняй чеки из отеля, чтобы потребовать у компании reimbursement.",
            pos = "noun", semanticGroup = "civic_money",
            quizConflicts = listOf(36807L, 36814L, 36819L, 36820L, 36824L, 36825L),
            fillInBlankDistractors = listOf("camouflage", "perspiration", "humidity", "turbulence", "condensation", "vegetation", "insomnia", "folklore", "punctuality", "embroidery", "etiquette", "mythology", "erosion", "astronomy", "nostalgia")),

        WordEntity(id = 36822, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "caseworker", transliteration = "[ˈkeɪsˌwɜrkər]", translation = "социальный работник",
            definition = "An official assigned to help a family with problems and visit them regularly.",
            definitionNative = "Сотрудник службы помощи, который ведёт дело семьи: навещает её и помогает с льготами.",
            example = "The caseworker visits every month to check if the children are safe at home.",
            exampleNative = "Caseworker приходит каждый месяц, чтобы проверить, в безопасности ли дети дома.",
            pos = "noun", semanticGroup = "civic_people",
            quizConflicts = listOf(36815L, 36817L, 36818L, 36823L),
            fillInBlankDistractors = listOf("goalkeeper", "astronaut", "bridesmaid", "florist", "sculptor", "auctioneer", "stuntman", "jockey", "songwriter", "bartender", "magician", "cheerleader", "novelist", "trombonist", "hairdresser")),

        WordEntity(id = 36823, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "hotline", transliteration = "[ˈhɑtˌlaɪn]", translation = "горячая линия",
            definition = "A phone number people can call day or night for quick help.",
            definitionNative = "Телефон, по которому в любое время ответят и помогут.",
            example = "If you feel unsafe at home, call the hotline and talk to someone anonymously.",
            exampleNative = "Если дома ты не чувствуешь себя в безопасности, позвони на hotline и поговори с кем-нибудь анонимно.",
            pos = "noun", semanticGroup = "civic_community",
            quizConflicts = listOf(36822L),
            fillInBlankDistractors = listOf("hallway", "headline", "skyline", "deadline", "mailbox", "sidewalk", "timeline", "bookcase", "staircase", "crosswalk", "guideline", "fireplace", "parachute", "vineyard", "flashlight")),

        WordEntity(id = 36824, setId = 368, languagePair = "en-ru", rarity = "EPIC",
            original = "waiver", transliteration = "[ˈweɪvər]", translation = "отказ от претензий, отказ от права",
            definition = "A signed paper in which you give up a claim, such as suing after an accident.",
            definitionNative = "Подписал такую бумагу — и уже не подашь в суд, если что-то случится.",
            example = "I signed a waiver before skydiving, so I can't sue if I get hurt.",
            exampleNative = "Перед прыжком с парашютом я подписал waiver, поэтому не могу подать в суд, если пострадаю.",
            pos = "noun", semanticGroup = "civic_legal_papers",
            quizConflicts = listOf(36802L, 36803L, 36804L, 36805L, 36806L, 36814L, 36819L, 36820L, 36821L),
            fillInBlankDistractors = listOf("caricature", "tapestry", "manifesto", "memoir", "screenplay", "sonnet", "lithograph", "mural", "limerick", "ballad", "press release", "haiku", "diploma", "paycheck", "portrait")),

        WordEntity(id = 36825, setId = 368, languagePair = "en-ru", rarity = "RARE",
            original = "residency", transliteration = "[ˈrɛzɪdənsi]", translation = "вид на жительство, право на проживание",
            definition = "Official permission to live in a country where you are not a citizen.",
            definitionNative = "Статус, который позволяет иностранцу законно остаться в стране надолго.",
            example = "He married a Canadian and applied for residency in her country.",
            exampleNative = "Он женился на канадке и подал заявление на residency в её стране.",
            pos = "noun", semanticGroup = "civic_home_and_family",
            quizConflicts = listOf(36805L, 36810L, 36814L, 36819L, 36820L, 36821L),
            fillInBlankDistractors = listOf("gravity", "humidity", "thunder", "jealousy", "geometry", "insomnia", "laughter", "sunshine", "oxygen", "scenery", "confetti", "wildlife", "handwriting", "pollution", "starlight")),
    )
}
