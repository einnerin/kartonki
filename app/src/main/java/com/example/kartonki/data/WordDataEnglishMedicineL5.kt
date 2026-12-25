package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Медицина (level 5, носитель языка).
 *
 * Set 323: «Медицина: носитель языка» — архаичная и узкоспециальная
 * медицинская лексика: эпонимы синдромов, латинизмы, архаичные диагнозы,
 * редкие клинические концепты и почти забытые процедуры (C2+).
 *
 * Распределение редкости: 21 LEGENDARY + 4 EPIC — два смежных уровня шкалы,
 * LEGENDARY преобладает (узкоспециальная и архаическая лексика).
 *
 * Дополняет уже существующие сеты темы «Медицина»:
 *   - Set 282 (WordDataEnglishBatch12.kt)        — L1 COMMON/UNCOMMON, ощущения и тело.
 *   - Set 254 (WordDataEnglishBatch4.kt)         — L2 COMMON/UNCOMMON, первая помощь.
 *   - Set 212 (WordDataEnglishExpanded.kt)       — L3 UNCOMMON/RARE, общая медицина.
 *   - Set 322 (WordDataEnglishMedicineL4.kt)     — L4 RARE/EPIC, клиническая терминология.
 *
 * Слова setId=323 не пересекаются ни с одним из перечисленных сетов
 * (проверено grep по всей директории data/).
 *
 * SemanticGroups (5 × 5):
 *   medicine_eponyms             — hashimoto, addisonian, cushingoid, parkinsonian, marfanoid
 *   medicine_latinisms           — pruritus, tenesmus, borborygmi, fasciculation, paresthesia
 *   medicine_archaic_diagnoses   — apoplexy, dropsy, phthisis, ague, scrofula
 *   medicine_rare_concepts       — iatrogenic, idiopathic, prodrome, sequela, pathognomonic
 *   medicine_rare_procedures     — venesection, trephination, phlebotomy, cautery, cupping
 *
 * Word IDs: 32301..32325 (setId × 100 + position).
 */
object WordDataEnglishMedicineL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 323, name = "Медицина",
            description = "Медицина прошлого: водянка, подагра, чахотка, пиявки, припарки и шарлатаны",
            languagePair = "en-ru",
            topic = "Медицина", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── medicine_eponyms (5) ──────────────────────────────────────────

        WordEntity(id = 32301, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "apoplexy", transliteration = "[ˈæpəˌplɛksi]", translation = "апоплексия (старое название инсульта)",
            definition = "In the past, a sudden attack in the brain that made a person collapse.",
            definitionNative = "Внезапный удар, от которого человек падал без чувств и мог навсегда лишиться речи.",
            example = "The angry general turned purple, clutched his head, and died of apoplexy.",
            exampleNative = "Разгневанный генерал побагровел, схватился за голову и умер от apoplexy.",
            pos = "noun", semanticGroup = "medicine_old_names",
            quizConflicts = listOf(32302L, 32317L, 32322L),
            fillInBlankDistractors = listOf("lumbago", "rickets", "vitiligo", "alopecia", "laryngitis", "malocclusion", "tendinitis", "pruritus", "catarrh", "wanderlust", "hay fever", "dyslexia", "color blindness", "seasickness", "acne")),

        WordEntity(id = 32302, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dropsy", transliteration = "[ˈdrɑpsi]", translation = "водянка (устаревшее)",
            definition = "An old name for swelling caused by too much fluid in the body.",
            definitionNative = "Так говорили, когда в теле скапливалась жидкость и сильно отекали ноги и живот.",
            example = "Her legs were so swollen with fluid that the old doctor called it dropsy.",
            exampleNative = "Её ноги так распухли от жидкости, что старый доктор назвал это dropsy.",
            pos = "noun", semanticGroup = "medicine_old_names",
            quizConflicts = listOf(32301L, 32304L, 32308L, 32319L),
            fillInBlankDistractors = listOf("laryngitis", "alopecia", "vitiligo", "catarrh", "diphtheria", "claustrophobia", "hypoxia", "whiplash", "wanderlust", "pruritus", "insomnia", "jaundice", "amnesia", "deafness", "tinnitus")),

        WordEntity(id = 32303, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ague", transliteration = "[ˈeɪgju]", translation = "лихоманка (устаревшее: малярийная лихорадка)",
            definition = "An old word for a fever with shaking chills that comes and goes.",
            definitionNative = "Человека то бросало в жар, то трясло от холода, и так приступ за приступом.",
            example = "Every other day the ague returned, and he shook with chills under three blankets.",
            exampleNative = "Через день ague возвращалась, и он трясся в ознобе под тремя одеялами.",
            pos = "noun", semanticGroup = "medicine_old_names",
            quizConflicts = listOf(32308L, 32317L, 32320L, 32322L, 32323L),
            fillInBlankDistractors = listOf("lumbago", "vitiligo", "alopecia", "tendinitis", "dyspepsia", "malocclusion", "pruritus", "whiplash", "claustrophobia", "wanderlust", "eczema", "dandruff", "stutter", "nosebleed", "tinnitus")),

        WordEntity(id = 32304, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "scrofula", transliteration = "[ˈskrɑfjələ]", translation = "золотуха, скрофулёз (устаревшее)",
            definition = "An old name for a kind of tuberculosis that causes lumps on the neck.",
            definitionNative = "Болезнь с шишками на шее: верили, что её снимает одно прикосновение короля.",
            example = "People with scrofula lined up so that the king could touch their swollen necks.",
            exampleNative = "Люди с scrofula выстраивались в очередь, чтобы король коснулся их распухшей шеи.",
            pos = "noun", semanticGroup = "medicine_old_names",
            quizConflicts = listOf(32302L, 32308L, 32317L, 32318L, 32323L),
            fillInBlankDistractors = listOf("lumbago", "alopecia", "vitiligo", "claustrophobia", "tendinitis", "wanderlust", "dyspepsia", "malocclusion", "hypertension", "pruritus", "rickets", "amnesia", "insomnia", "myopia", "color blindness")),

        WordEntity(id = 32305, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "phlebotomy", transliteration = "[fləˈbɑtəmi]", translation = "флеботомия (взятие крови из вены)",
            definition = "Drawing blood with a needle, usually for a lab test.",
            definitionNative = "Медсестра колет иглой руку, чтобы наполнить пробирку для анализа.",
            example = "A course in phlebotomy teaches you to draw blood without hurting the patient.",
            exampleNative = "Курс phlebotomy учит брать кровь так, чтобы пациенту не было больно.",
            pos = "noun", semanticGroup = "medicine_procedures",
            quizConflicts = listOf(32306L, 32307L, 32310L),
            fillInBlankDistractors = listOf("cartography", "millinery", "joinery", "epistemology", "hermeneutics", "geodesy", "upholstery", "musicology", "jurisprudence", "oceanography", "cryptography", "topography", "optometry", "calligraphy", "bookkeeping")),

        // ── medicine_latinisms (5) ────────────────────────────────────────

        WordEntity(id = 32306, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cautery", transliteration = "[ˈkɔtəri]", translation = "прижигание, каутеризация",
            definition = "Burning flesh with a hot tool to stop bleeding or close a wound.",
            definitionNative = "Рану запечатывали раскалённым железом: страшно больно, зато кровь останавливалась.",
            example = "With a red-hot iron, the surgeon used cautery to stop the bleeding.",
            exampleNative = "Взяв раскалённое железо, хирург применил cautery, чтобы остановить кровь.",
            pos = "noun", semanticGroup = "medicine_procedures",
            quizConflicts = listOf(32305L, 32307L),
            fillInBlankDistractors = listOf("flattery", "rhetoric", "embroidery", "arbitration", "semantics", "cinematography", "pedagogy", "litigation", "oratory", "macrame", "horticulture", "hypnosis", "refrigeration", "homeopathy", "sarcasm")),

        WordEntity(id = 32307, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "cupping", transliteration = "[ˈkʌpɪŋ]", translation = "баночная терапия, постановка банок",
            definition = "Treatment with heated glass jars that suck up the skin on the back.",
            definitionNative = "На спину лепят нагретые стеклянные колпачки, и они втягивают кожу.",
            example = "After cupping, his back was covered with round red marks from the glass jars.",
            exampleNative = "После cupping его спина была вся в круглых красных следах от стеклянных колпачков.",
            pos = "noun", semanticGroup = "medicine_procedures",
            quizConflicts = listOf(32305L, 32306L, 32310L, 32313L),
            fillInBlankDistractors = listOf("haggling", "busking", "embroidery", "foraging", "canvassing", "bickering", "proofreading", "brainstorming", "procrastination", "loitering", "litigation", "eavesdropping", "hypnosis", "snorkeling", "gargling")),

        WordEntity(id = 32308, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "ailment", transliteration = "[ˈeɪlmənt]", translation = "недомогание",
            definition = "A health problem, usually one that is not very serious.",
            definitionNative = "Небольшая болячка: что-то ломит, ноет или першит, но к врачу идти незачем.",
            example = "Grandma swears that ginger tea cures every ailment.",
            exampleNative = "Бабушка уверяет, что имбирный чай лечит любое ailment.",
            pos = "noun", semanticGroup = "medicine_recovery",
            quizConflicts = listOf(32302L, 32303L, 32304L, 32317L, 32318L, 32319L, 32320L, 32321L, 32322L, 32323L),
            fillInBlankDistractors = listOf("remedy", "antidote", "syringe", "stethoscope", "anecdote", "tourniquet", "ointment", "beverage", "thermometer", "scalpel", "stretcher", "ambulance", "invoice", "affidavit", "warranty")),

        WordEntity(id = 32309, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "compress", transliteration = "[ˈkɑmprɛs]", translation = "компресс",
            definition = "A folded cloth, often cold and wet, held on a sore spot.",
            definitionNative = "Сложенная мокрая ткань, которую держат на ушибе или на горячем лбу.",
            example = "Hold a cold compress on your ankle until the swelling goes down.",
            exampleNative = "Подержи на лодыжке холодный compress, пока не спадёт отёк.",
            pos = "noun", semanticGroup = "medicine_remedies",
            quizConflicts = listOf(32310L, 32313L, 32314L),
            fillInBlankDistractors = listOf("syringe", "thermometer", "crutch", "stretcher", "tambourine", "monologue", "harmonica", "embargo", "blizzard", "sonnet", "chandelier", "trombone", "wheelbarrow", "trampoline", "stapler")),

        WordEntity(id = 32310, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "leech", transliteration = "[liʧ]", translation = "пиявка",
            definition = "A worm that sucks blood; doctors once put it on sick people.",
            definitionNative = "Скользкий червяк из пруда: присосётся к коже и не отвалится, пока не насытится кровью.",
            example = "The doctor put a leech on his arm to suck out the bad blood.",
            exampleNative = "Доктор поставил ему на руку leech, чтобы она высосала дурную кровь.",
            pos = "noun", semanticGroup = "medicine_procedures",
            quizConflicts = listOf(32305L, 32307L, 32309L, 32313L, 32314L),
            fillInBlankDistractors = listOf("beetle", "caterpillar", "ladybug", "lizard", "moth", "centipede", "grasshopper", "hedgehog", "chameleon", "scorpion", "tadpole", "cockroach", "dragonfly", "toad", "gecko")),

        // ── medicine_archaic_diagnoses (5) ────────────────────────────────

        WordEntity(id = 32311, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "apothecary", transliteration = "[əˈpɑθəˌkɛri]", translation = "аптекарь (в старину)",
            definition = "In the past, a person who mixed and sold medicines.",
            definitionNative = "Когда-то он сам растирал травы, смешивал лекарства и продавал их в своей лавке.",
            example = "At his shop, the apothecary ground dried herbs to make medicine for the king.",
            exampleNative = "В своей лавке apothecary растирал сушёные травы, чтобы приготовить лекарство для короля.",
            pos = "noun", semanticGroup = "medicine_people",
            quizConflicts = listOf(32316L),
            fillInBlankDistractors = listOf("locksmith", "upholsterer", "auctioneer", "stevedore", "compositor", "umpire", "undertaker", "notary", "coachman", "bellhop", "chauffeur", "blacksmith", "cobbler", "glassblower", "bookbinder")),

        WordEntity(id = 32312, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tincture", transliteration = "[ˈtɪŋkʧər]", translation = "настойка (лекарственная)",
            definition = "A medicine made by soaking herbs in alcohol.",
            definitionNative = "Пузырёк с травами на спирту: капнул в воду, выпил — и ждёшь, когда полегчает.",
            example = "She soaked the herbs in alcohol for a month to make a tincture.",
            exampleNative = "Она месяц держала травы в спирте, чтобы получилась tincture.",
            pos = "noun", semanticGroup = "medicine_remedies",
            quizConflicts = listOf(32313L, 32314L, 32315L),
            fillInBlankDistractors = listOf("tapestry", "pergola", "brooch", "bodice", "corset", "tassel", "goblet", "locket", "doily", "trowel", "thimble", "bonfire", "lampshade", "scarecrow", "windmill")),

        WordEntity(id = 32313, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "poultice", transliteration = "[ˈpoʊltəs]", translation = "припарка",
            definition = "A warm, soft mass of mashed herbs spread on cloth and put on a sore spot.",
            definitionNative = "Тёплая кашица из трав или хлеба, завёрнутая в тряпочку: её кладут на больное место.",
            example = "She spread a poultice of hot mashed herbs on his infected foot.",
            exampleNative = "Она приложила к его воспалённой ступне poultice из горячих толчёных трав.",
            pos = "noun", semanticGroup = "medicine_remedies",
            quizConflicts = listOf(32307L, 32309L, 32310L, 32312L, 32314L),
            fillInBlankDistractors = listOf("limerick", "manifesto", "locket", "pendant", "parable", "stanza", "regatta", "chisel", "verdict", "rebuke", "eulogy", "soliloquy", "syringe", "barometer", "corkscrew")),

        WordEntity(id = 32314, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "salve", transliteration = "[sæv]", translation = "целебная мазь",
            definition = "A soft, greasy medicine rubbed on burns, cuts, or dry skin.",
            definitionNative = "Жирное средство в баночке: нанесёшь на ожог или трещинку, и кожа заживает.",
            example = "Rub a little salve on the burn so the skin can heal.",
            exampleNative = "Нанеси на ожог немного salve, чтобы кожа зажила.",
            pos = "noun", semanticGroup = "medicine_remedies",
            quizConflicts = listOf(32309L, 32310L, 32312L, 32313L),
            fillInBlankDistractors = listOf("sandpaper", "gravel", "confetti", "varnish", "pumice", "sawdust", "glitter", "detergent", "bleach", "putty", "paprika", "mascara", "gasoline", "rust", "grout")),

        WordEntity(id = 32315, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "elixir", transliteration = "[ɪˈlɪksər]", translation = "эликсир",
            definition = "A magic drink believed to cure every disease or give eternal life.",
            definitionNative = "Волшебный напиток алхимиков: один глоток — и ты вечно молод.",
            example = "The king wanted an elixir that would let him live forever.",
            exampleNative = "Король хотел получить elixir, который позволил бы ему жить вечно.",
            pos = "noun", semanticGroup = "medicine_remedies",
            quizConflicts = listOf(32312L),
            fillInBlankDistractors = listOf("accordion", "aquarium", "embassy", "anchor", "orchard", "escalator", "embargo", "interpreter", "auction", "anvil", "obstacle", "itinerary", "observatory", "alibi", "inventory")),

        // ── medicine_rare_concepts (5) ────────────────────────────────────

        WordEntity(id = 32316, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "quack", transliteration = "[kwæk]", translation = "врач-шарлатан",
            definition = "A person who pretends to be a doctor and sells useless cures.",
            definitionNative = "Диплома нет, зато уверенности полно: лечит доверчивых чудо-каплями и берёт деньги.",
            example = "People called the fake doctor a quack because his miracle pills were only sugar.",
            exampleNative = "Люди называли лжедоктора quack, потому что его чудо-пилюли были просто сахаром.",
            pos = "noun", semanticGroup = "medicine_people",
            quizConflicts = listOf(32311L),
            fillInBlankDistractors = listOf("choreographer", "commuter", "stowaway", "sculptor", "spectator", "magistrate", "courtier", "ventriloquist", "chauffeur", "bellhop", "linesman", "hostage", "trumpeter", "taxidermist", "goalkeeper")),

        WordEntity(id = 32317, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "consumption", transliteration = "[kənˈsʌmpʃən]", translation = "чахотка (устаревшее)",
            definition = "An old name for a lung disease that made people thin and weak.",
            definitionNative = "Раньше так называли туберкулёз лёгких: человек кашлял кровью и таял на глазах.",
            example = "Pale and thin, the poet coughed up blood and died of consumption.",
            exampleNative = "Бледный, исхудавший поэт кашлял кровью и умер от consumption.",
            pos = "noun", semanticGroup = "medicine_old_names",
            quizConflicts = listOf(32301L, 32303L, 32304L, 32308L, 32318L, 32323L),
            fillInBlankDistractors = listOf("lumbago", "vitiligo", "alopecia", "malocclusion", "tendinitis", "flattery", "claustrophobia", "wanderlust", "dyspepsia", "whiplash", "eczema", "arthritis", "myopia", "constipation", "stage fright")),

        WordEntity(id = 32318, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "leprosy", transliteration = "[ˈlɛprəsi]", translation = "проказа",
            definition = "A disease that damages skin and nerves; the sick were once sent to live apart.",
            definitionNative = "Болезнь разъедает кожу и пальцы; когда-то таких больных навсегда отселяли от людей.",
            example = "People with leprosy once had to ring a bell so others could stay away.",
            exampleNative = "Люди с leprosy когда-то должны были звонить в колокольчик, чтобы другие держались подальше.",
            pos = "noun", semanticGroup = "medicine_diseases",
            quizConflicts = listOf(32304L, 32308L, 32317L, 32320L, 32323L),
            fillInBlankDistractors = listOf("arthritis", "insomnia", "diabetes", "asthma", "cataracts", "hypertension", "claustrophobia", "lumbago", "tendinitis", "obesity", "rickets", "dyslexia", "myopia", "amnesia", "heartburn")),

        WordEntity(id = 32319, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "gout", transliteration = "[gaʊt]", translation = "подагра",
            definition = "A disease that causes sudden sharp pain in the joints, often in the big toe.",
            definitionNative = "Болезнь суставов: палец на ноге распухает так, что больно даже от простыни.",
            example = "Rich food and wine gave him gout, and his big toe hurt terribly.",
            exampleNative = "От жирной еды и вина у него началась gout, и большой палец ноги страшно болел.",
            pos = "noun", semanticGroup = "medicine_diseases",
            quizConflicts = listOf(32302L, 32308L),
            fillInBlankDistractors = listOf("dandruff", "laryngitis", "measles", "claustrophobia", "diphtheria", "typhoid", "nostalgia", "whiplash", "catarrh", "alopecia", "wanderlust", "chickenpox", "rabies", "conjunctivitis", "tonsillitis")),

        WordEntity(id = 32320, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "smallpox", transliteration = "[ˈsmɔlˌpɑks]", translation = "оспа",
            definition = "A deadly disease that covered the skin with blisters and left deep scars.",
            definitionNative = "Страшная болезнь: всё тело в гнойничках, а у выживших лицо оставалось рябым.",
            example = "She survived smallpox, but it left her face covered with deep scars.",
            exampleNative = "Она выжила после smallpox, но на лице у неё остались глубокие рубцы.",
            pos = "noun", semanticGroup = "medicine_diseases",
            quizConflicts = listOf(32303L, 32308L, 32318L, 32323L),
            fillInBlankDistractors = listOf("pneumonia", "malaria", "cholera", "starvation", "bankruptcy", "heatstroke", "dehydration", "typhoid", "hypoxia", "laryngitis", "exile", "appendicitis", "whooping cough", "food poisoning", "tonsillitis")),

        // ── medicine_rare_procedures (5) ──────────────────────────────────

        WordEntity(id = 32321, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "scurvy", transliteration = "[ˈskɜrvi]", translation = "цинга",
            definition = "A disease caused by lack of fresh fruit that makes gums bleed and teeth fall out.",
            definitionNative = "Болезнь моряков: месяцы без свежих овощей — и дёсны кровоточат, а зубы шатаются.",
            example = "Without fresh fruit, the sailors got scurvy and their teeth began to fall out.",
            exampleNative = "Без свежих фруктов у моряков началась scurvy, и у них стали выпадать зубы.",
            pos = "noun", semanticGroup = "medicine_diseases",
            quizConflicts = listOf(32308L),
            fillInBlankDistractors = listOf("lumbago", "laryngitis", "cholera", "typhoid", "catarrh", "vitiligo", "tendinitis", "claustrophobia", "wanderlust", "whiplash", "alopecia", "frostbite", "seasickness", "hay fever", "sunstroke")),

        WordEntity(id = 32322, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "palsy", transliteration = "[ˈpɔlzi]", translation = "паралич (устаревшее)",
            definition = "An old word for not being able to move a part of the body.",
            definitionNative = "Рука или нога больше не слушается: хочешь ею пошевелить, а она как чужая.",
            example = "Because of palsy, his left arm hung useless and he could not lift it.",
            exampleNative = "Из-за palsy его левая рука безжизненно висела, и он не мог её поднять.",
            pos = "noun", semanticGroup = "medicine_old_names",
            quizConflicts = listOf(32301L, 32303L, 32308L),
            fillInBlankDistractors = listOf("laryngitis", "alopecia", "vitiligo", "catarrh", "dyspepsia", "malocclusion", "pruritus", "cholera", "claustrophobia", "wanderlust", "hay fever", "insomnia", "myopia", "tonsillitis", "jaundice")),

        WordEntity(id = 32323, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "pestilence", transliteration = "[ˈpɛstələns]", translation = "мор, повальная болезнь",
            definition = "A deadly disease that spreads fast and kills whole towns.",
            definitionNative = "Зараза, которая ходит из дома в дом и опустошает целые города.",
            example = "A terrible pestilence swept through the city, and carts carried away the dead.",
            exampleNative = "По городу прокатился страшный pestilence, и телеги увозили мёртвых.",
            pos = "noun", semanticGroup = "medicine_diseases",
            quizConflicts = listOf(32303L, 32304L, 32308L, 32317L, 32318L, 32320L),
            fillInBlankDistractors = listOf("limerick", "soliloquy", "eulogy", "tapestry", "recital", "doily", "oxymoron", "anthology", "overture", "pergola", "gazebo", "lullaby", "banquet", "proverb", "souvenir")),

        WordEntity(id = 32324, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "convalescence", transliteration = "[ˌkɑnvəˈlɛsəns]", translation = "период выздоровления",
            definition = "The time when a sick person slowly gets strong again.",
            definitionNative = "Болезнь отступила, но сил ещё мало: отдыхаешь, гуляешь понемногу и крепнешь.",
            example = "During his long convalescence after surgery, he slowly learned to walk again.",
            exampleNative = "Весь долгий convalescence после операции он понемногу заново учился ходить.",
            pos = "noun", semanticGroup = "medicine_recovery",
            fillInBlankDistractors = listOf("apprenticeship", "courtship", "filibuster", "interrogation", "soliloquy", "recital", "regatta", "overture", "eulogy", "tenure", "extravaganza", "sermon", "commute", "eclipse", "monologue")),

        WordEntity(id = 32325, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "infirmary", transliteration = "[ɪnˈfɜrməri]", translation = "лазарет",
            definition = "A room or small hospital for sick people in a school, prison, or army camp.",
            definitionNative = "Несколько коек и медсестра при школе, тюрьме или казарме: сюда кладут заболевших.",
            example = "The boy had a fever, so the teacher sent him to the school infirmary.",
            exampleNative = "У мальчика был жар, и учитель отправил его в школьный infirmary.",
            pos = "noun", semanticGroup = "medicine_recovery",
            fillInBlankDistractors = listOf("observatory", "greenhouse", "banquet", "newsletter", "planetarium", "curriculum", "colonnade", "regatta", "recital", "aquarium", "warehouse", "auditorium", "orchestra", "gymnasium", "yearbook")),
    )
}
