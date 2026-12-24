package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — «Здоровье и фитнес» (level 4, профессиональный).
 *
 * Set 354: «Здоровье и фитнес» — углублённая лексика спортивной медицины,
 * нутрициологии, ментального здоровья, биомеханики и продвинутых
 * тренировочных методик (L4 / EPIC+LEGENDARY).
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY — два смежных уровня шкалы.
 *
 * Дополняет уже существующие сеты темы «Здоровье и фитнес»:
 *   - Set 345 (L1, COMMON+UNCOMMON) — основы: run, walk, gym, sleep, vitamin, diet…
 *   - Set 346 (L2, UNCOMMON+RARE)   — упражнения и снаряды: squat, treadmill, protein…
 *   - Set 347 (L3, RARE+EPIC)       — методики и наука: hypertrophy, periodization,
 *                                     proprioception, kinesiology, biomechanics…
 *
 * Слова setId=354 не пересекаются ни с одним из перечисленных сетов
 * (проверено grep по всей директории data/) и ни с Medicine L4/L5 (322/323).
 *
 * SemanticGroups (5 × 5):
 *   health_pro_sportsmed   — tendinitis, meniscus, concussion, whiplash, rotator-cuff
 *   health_pro_nutrition   — micronutrient, ketogenic, glycemic, polyphenol, antioxidant
 *   health_pro_mental      — burnout, wellbeing, ruminate, dissociation, neuroplasticity
 *   health_pro_biomech     — kinematics, pronation, supination, fascia, cartilage
 *   health_pro_training    — taper, supercompensation, eccentric, isokinetic, mesocycle
 *
 * Word IDs: 35401..35425 (setId × 100 + position).
 *
 * isFillInBlankSafe=false на всех 25 словах: в L4 преобладают узкоспециальные
 * термины с пересекающимися полями (tendinitis/meniscus/cartilage внутри
 * sportsmed; eccentric/isokinetic/taper внутри training), и контекст example
 * часто допускает соседнюю терминологию. Pipeline FILL_IN_BLANK exclusions
 * заполнит точечно после фиксации набора (Phase A → Phase B).
 *
 * fillInBlankExclusions проставит pipeline (см. fill-in-blank-pipeline.md).
 * Регистрация в WordRegistry / bump WordDataVersion — централизованно.
 */
object WordDataEnglishHealthFitnessL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 354, languagePair = "en-ru", orderIndex = 354,
            name = "Здоровье и фитнес",
            description = "Углублённый: спортивная медицина, нутрициология, ментальное здоровье, биомеханика",
            topic = "Здоровье и фитнес", level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── health_pro_sportsmed (5) ──────────────────────────────────────────

        WordEntity(id = 35401, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "tendinitis", transliteration = "[ˌtɛndəˈnaɪtɪs]", translation = "тендинит (воспаление сухожилия)",
            definition = "Sore swelling of a cord that joins muscle to bone, from overuse.",
            definitionNative = "Боль и отёк плотного тяжа между мышцей и костью — обычно от перегрузки.",
            example = "The doctor said the pain in my Achilles was tendinitis, caused by too much running.",
            exampleNative = "Врач сказал, что боль в ахилловом сухожилии — это tendinitis из-за слишком частого бега.",
            pos = "noun", semanticGroup = "health_pro_sportsmed", fillInBlankExclusions = listOf(35402L, 35403L, 35404L, 35405L),
            fillInBlankDistractors = listOf("bronchitis", "appendicitis", "tonsillitis", "hepatitis", "gastritis", "conjunctivitis", "meningitis", "whiplash", "pneumonia", "asthma", "anaemia", "diabetes", "osteoporosis", "scoliosis", "laryngitis", "sinusitis", "insomnia"),
            quizConflicts = listOf(35405L)),

        WordEntity(id = 35402, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "meniscus", transliteration = "[məˈnɪskəs]", translation = "мениск (хрящ в колене)",
            definition = "A C-shaped pad of soft tissue that cushions the bones inside the knee.",
            definitionNative = "Упругая прокладка в форме полумесяца между бедром и голенью.",
            example = "The surgeon repaired the torn meniscus, a C-shaped cushion inside his knee.",
            exampleNative = "Хирург восстановил порванный meniscus — С-образную подушечку в его колене.",
            pos = "noun", semanticGroup = "health_pro_sportsmed", fillInBlankExclusions = listOf(35401L, 35403L, 35404L, 35405L, 35420L),
            fillInBlankDistractors = listOf("retina", "cornea", "eardrum", "hamstring", "diaphragm", "vertebra", "calf", "aorta", "eyelid", "earlobe", "spleen", "nostril", "femur", "bladder", "intestine", "tonsil", "scalp"),
            quizConflicts = listOf(35419L, 35420L)),

        WordEntity(id = 35403, setId = 354, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "concussion", transliteration = "[kənˈkʌʃən]", translation = "сотрясение мозга",
            definition = "A brain injury from a hard knock to the head that scrambles thinking.",
            definitionNative = "Последствие сильного удара по голове: тошнит, всё кружится, путаются мысли.",
            example = "After a blow to the head, she felt dizzy and sick; the doctor suspected a concussion.",
            exampleNative = "После удара по голове у неё кружилась голова и её тошнило; врач заподозрил concussion.",
            pos = "noun", semanticGroup = "health_pro_sportsmed", fillInBlankExclusions = listOf(35401L, 35402L, 35404L, 35405L),
            fillInBlankDistractors = listOf("sprain", "slipped disc", "torn ligament", "pulled muscle", "broken rib", "cramp", "blister", "cavity", "hernia", "rash", "wart", "cataract", "kidney stone", "stomach ulcer", "bunion", "splinter", "food allergy", "tapeworm"),
            quizConflicts = listOf(35404L)),

        WordEntity(id = 35404, setId = 354, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "whiplash", transliteration = "[ˈwɪpˌlæʃ]", translation = "хлыстовая травма (шеи)",
            definition = "A neck injury caused by the head snapping forward and back, often in a crash.",
            definitionNative = "Повреждение от резкого рывка головы вперёд и назад — часто при ДТП.",
            example = "A car hit us from behind, my head jerked back, and I got whiplash.",
            exampleNative = "Сзади в нас врезалась машина, голова у меня резко дёрнулась назад, и я получил whiplash.",
            pos = "noun", semanticGroup = "health_pro_sportsmed", fillInBlankExclusions = listOf(35401L, 35402L, 35403L, 35405L),
            fillInBlankDistractors = listOf("frostbite", "heatstroke", "sunburn", "hypothermia", "athlete's foot", "toothache", "food poisoning", "bronchitis", "pneumonia", "hay fever", "chickenpox", "malaria", "measles", "eczema", "insomnia", "tonsillitis", "acne", "asthma"),
            quizConflicts = listOf(35403L)),

        WordEntity(id = 35405, setId = 354, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "rotator cuff", transliteration = "[ˈroʊteɪtər kʌf]", translation = "вращательная манжета (плеча)",
            definition = "A group of muscles and tendons that holds the upper arm in its socket.",
            definitionNative = "Группа мышц и сухожилий, которая удерживает верх руки в суставе.",
            example = "The shoulder scan showed a torn rotator cuff, which explained why lifting his arm hurt.",
            exampleNative = "Снимок плеча показал порванную rotator cuff — вот почему ему было больно поднимать руку.",
            pos = "noun", semanticGroup = "health_pro_sportsmed", fillInBlankExclusions = listOf(35401L, 35402L, 35403L, 35404L, 35419L, 35420L),
            fillInBlankDistractors = listOf("hamstring", "meniscus", "calf muscle", "knee ligament", "ankle ligament", "groin muscle", "Achilles tendon", "eardrum", "retina", "cornea", "earlobe", "eyelid", "toenail", "spleen", "nostril", "tongue", "aorta"),
            quizConflicts = listOf(35401L, 35419L)),

        // ── health_pro_nutrition (5) ──────────────────────────────────────────

        WordEntity(id = 35406, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "micronutrient", transliteration = "[ˌmaɪkroʊˈnuːtriənt]", translation = "микронутриент (витамин или минерал)",
            definition = "A food substance like a vitamin or mineral, needed only in small amounts.",
            definitionNative = "Вещество из пищи, нужное организму в совсем малых дозах, — например, железо или йод.",
            example = "Unlike protein or fat, zinc is a micronutrient, so the body needs only tiny amounts.",
            exampleNative = "В отличие от белка или жира, цинк — это micronutrient, поэтому организму его нужно совсем немного.",
            pos = "noun", semanticGroup = "health_pro_nutrition", fillInBlankExclusions = listOf(35409L, 35410L),
            fillInBlankDistractors = listOf("macronutrient", "carbohydrate", "calorie", "hormone", "starch", "sweetener", "preservative", "stimulant", "sedative", "painkiller", "laxative", "toxin", "vegetable", "dairy product", "beverage", "vaccine", "parasite", "virus"),
            quizConflicts = listOf(35409L, 35410L)),

        WordEntity(id = 35407, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "ketogenic", transliteration = "[ˌkiːtoʊˈʤɛnɪk]", translation = "кетогенный (о диете)",
            definition = "Very low in sugar and starch but high in fat — said of a diet.",
            definitionNative = "Почти без углеводов, зато с большой долей жира — о способе питания.",
            example = "On a ketogenic diet, he eats eggs, butter and fatty meat but hardly any bread.",
            exampleNative = "На ketogenic диете он ест яйца, масло и жирное мясо, но почти не ест хлеба.",
            pos = "adjective", semanticGroup = "health_pro_nutrition", fillInBlankExclusions = listOf(35408L),
            fillInBlankDistractors = listOf("vegan", "vegetarian", "plant-based", "meat-free", "dairy-free", "high-carb", "low-fat", "fat-free", "liquid", "low-protein", "starchy", "sugary", "fruit-only", "carb-heavy", "bread-based", "grain-based", "high-sugar"),
            quizConflicts = listOf(35408L)),

        WordEntity(id = 35408, setId = 354, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "glycaemic", transliteration = "[ɡlaɪˈsiːmɪk]", translation = "гликемический (индекс)",
            definition = "Tied to how quickly a food raises the level of sugar in your blood.",
            definitionNative = "Связанный с тем, как быстро еда поднимает уровень сахара в крови.",
            example = "White bread has a high glycaemic index, so it raises blood sugar quickly.",
            exampleNative = "У белого хлеба высокий glycaemic индекс, поэтому он быстро повышает сахар в крови.",
            pos = "adjective", semanticGroup = "health_pro_nutrition", fillInBlankExclusions = listOf(35407L),
            fillInBlankDistractors = listOf("cardiac", "respiratory", "muscular", "dental", "skeletal", "neurological", "genetic", "alphabetical", "refractive", "financial", "economic", "academic", "seismic", "magnetic", "acoustic", "optical", "literary", "athletic"),
            quizConflicts = listOf(35407L)),

        WordEntity(id = 35409, setId = 354, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "polyphenol", transliteration = "[ˌpɒliˈfiːnɒl]", translation = "полифенол (растительное соединение)",
            definition = "A natural chemical made by plants, found in tea, berries, cocoa and red wine.",
            definitionNative = "Природное вещество из чая, ягод, какао и красного вина — часто придаёт им терпкость.",
            example = "Red wine gets its dry, bitter taste from a polyphenol found in grape skins.",
            exampleNative = "Сухой горьковатый вкус красному вину даёт polyphenol, который содержится в кожице винограда.",
            pos = "noun", semanticGroup = "health_pro_nutrition", fillInBlankExclusions = listOf(35406L, 35410L),
            fillInBlankDistractors = listOf("hormone", "sweetener", "steroid", "stimulant", "syrup", "blood cell", "vaccine", "virus", "sedative", "painkiller", "parasite", "metal", "laxative", "lubricant", "plastic", "detergent", "tranquilliser"),
            quizConflicts = listOf(35410L, 35406L)),

        WordEntity(id = 35410, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "antioxidant", transliteration = "[ˌæntiˈɒksɪdənt]", translation = "антиоксидант",
            definition = "A food substance that fights tiny harmful particles inside the body.",
            definitionNative = "Вещество в еде, борющееся с крошечными вредными частицами в организме.",
            example = "Vitamin C is an antioxidant that helps protect cells from damage.",
            exampleNative = "Витамин C — это antioxidant, который помогает защищать клетки от повреждений.",
            pos = "noun", semanticGroup = "health_pro_nutrition", fillInBlankExclusions = listOf(35406L, 35409L),
            fillInBlankDistractors = listOf("antibiotic", "antibody", "allergen", "antihistamine", "emulsifier", "antiseptic", "anaesthetic", "antidepressant", "opioid", "insecticide", "alloy", "infection", "illness", "organ", "artery", "ulcer"),
            quizConflicts = listOf(35409L, 35406L)),

        // ── health_pro_mental (5) ─────────────────────────────────────────────

        WordEntity(id = 35411, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "burnout", transliteration = "[ˈbɜːrnaʊt]", translation = "выгорание (эмоциональное, профессиональное)",
            definition = "A worn-out state from long stress at work, with no joy and low energy.",
            definitionNative = "Истощённое состояние от долгого стресса на работе — без радости и сил.",
            example = "Years of overwork without a holiday left the doctor exhausted and suffering from burnout.",
            exampleNative = "Годы переработок без отпуска измотали врача, и он страдал от burnout.",
            pos = "noun", semanticGroup = "health_pro_mental", fillInBlankExclusions = listOf(35412L, 35414L, 35415L),
            fillInBlankDistractors = listOf("jet lag", "seasickness", "amnesia", "obesity", "travel sickness", "whiplash", "hypothermia", "deafness", "baldness", "sunburn", "frostbite", "hay fever", "food poisoning", "asthma", "colour blindness", "measles", "malaria")),

        WordEntity(id = 35412, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "wellbeing", transliteration = "[ˌwɛlˈbiːɪŋ]", translation = "благополучие (общее самочувствие)",
            definition = "A steady state of health, comfort and happiness in daily life.",
            definitionNative = "Состояние, когда человек здоров, спокоен и доволен жизнью.",
            example = "Regular exercise and time with friends improve our mental and emotional wellbeing.",
            exampleNative = "Регулярные тренировки и время с друзьями улучшают наше душевное и эмоциональное wellbeing.",
            pos = "noun", semanticGroup = "health_pro_mental", fillInBlankExclusions = listOf(35411L, 35414L, 35415L),
            fillInBlankDistractors = listOf("burnout", "trauma", "exhaustion", "strain", "illness", "abuse", "anguish", "suffering", "turmoil", "instability", "confusion", "weakness", "neglect", "paralysis", "collapse")),

        WordEntity(id = 35413, setId = 354, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ruminate", transliteration = "[ˈruːmɪneɪt]", translation = "зацикливаться (на мыслях)",
            definition = "To turn the same dark thought over and over without reaching peace.",
            definitionNative = "Снова и снова прокручивать в голове одно и то же неприятное, не находя покоя.",
            example = "At night she would lie awake and ruminate on the same old mistakes for hours.",
            exampleNative = "По ночам она лежала без сна и часами могла ruminate на одних и тех же старых ошибках.",
            pos = "verb", semanticGroup = "health_pro_mental",
            fillInBlankDistractors = listOf("sleep", "rely", "depend", "experiment", "collaborate", "vote", "step", "sit", "lean", "spy", "knock", "eavesdrop", "embark", "trample", "stand", "economise", "jump", "tread")),

        WordEntity(id = 35414, setId = 354, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dissociation", transliteration = "[dɪsˌsoʊsiˈeɪʃən]", translation = "диссоциация (психол.)",
            definition = "A feeling of being detached from your body, thoughts or surroundings.",
            definitionNative = "Ощущение оторванности от собственного тела, мыслей или окружающей обстановки.",
            example = "Feeling cut off from your own body and surroundings is a common sign of dissociation.",
            exampleNative = "Ощущение оторванности от своего тела и окружающего мира — частый признак dissociation.",
            pos = "noun", semanticGroup = "health_pro_mental", fillInBlankExclusions = listOf(35403L, 35404L, 35411L, 35412L, 35415L),
            fillInBlankDistractors = listOf("concentration", "curiosity", "whiplash", "hay fever", "asthma", "anaemia", "indigestion", "bronchitis", "arthritis", "obesity", "food poisoning", "tendinitis", "appendicitis", "tonsillitis", "osteoporosis", "heartburn", "constipation", "tooth decay", "eczema", "chickenpox")),

        WordEntity(id = 35415, setId = 354, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "executive function", transliteration = "[ɪɡˈzekjətɪv ˈfʌŋkʃən]", translation = "исполнительная функция мозга",
            definition = "The mental skill of planning, switching tasks and holding focus on a goal.",
            definitionNative = "Умственный навык планировать, переключаться между задачами и удерживать фокус на цели.",
            example = "Children with weak executive function find it hard to plan, stay focused and switch tasks.",
            exampleNative = "Детям со слабой executive function трудно планировать, удерживать внимание и переключаться между задачами.",
            pos = "noun", semanticGroup = "health_pro_mental", fillInBlankExclusions = listOf(35411L, 35412L, 35414L),
            fillInBlankDistractors = listOf("kidney function", "liver function", "heart function", "digestive function", "lung capacity", "muscle tone", "immune response", "bone density", "tooth enamel", "colour vision", "night vision", "grip strength", "skin tone", "blood circulation", "ankle support", "joint mobility", "vocal range", "knee cartilage")),

        // ── health_pro_biomech (5) ────────────────────────────────────────────

        WordEntity(id = 35416, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "kinematics", transliteration = "[ˌkɪnəˈmætɪks]", translation = "кинематика (движения)",
            definition = "The study of how a body moves in space without looking at the forces.",
            definitionNative = "Раздел механики о том, как тела перемещаются, — без учёта действующих сил.",
            example = "In physics, kinematics describes speed and acceleration without asking what forces cause them.",
            exampleNative = "В физике kinematics описывает скорость и ускорение, не спрашивая, какие силы их вызывают.",
            pos = "noun", semanticGroup = "health_pro_biomech", fillInBlankExclusions = listOf(35417L, 35418L, 35419L, 35420L),
            fillInBlankDistractors = listOf("optics", "acoustics", "thermodynamics", "electromagnetism", "electrostatics", "photonics", "magnetism", "electricity", "radioactivity", "inertia", "friction", "buoyancy", "spectroscopy", "crystallography", "refraction", "superconductivity", "astrophysics")),

        WordEntity(id = 35417, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "pronation", transliteration = "[proʊˈneɪʃən]", translation = "пронация (поворот стопы внутрь)",
            definition = "The natural inward roll of the foot when it touches the ground while running.",
            definitionNative = "Естественный перекат ноги в сторону большого пальца при касании земли во время бега.",
            example = "With excessive pronation, the foot rolls too far inwards at every step.",
            exampleNative = "При чрезмерной pronation стопа на каждом шаге слишком сильно заваливается внутрь.",
            pos = "noun", semanticGroup = "health_pro_biomech", fillInBlankExclusions = listOf(35416L, 35418L, 35419L, 35420L),
            quizConflicts = listOf(35418L),
            fillInBlankDistractors = listOf("supination", "sweating", "bleeding", "dehydration", "coughing", "thirst", "snoring", "noise", "humidity", "confidence", "politeness", "hunger", "breathing", "blinking", "sleepiness")),

        WordEntity(id = 35418, setId = 354, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "supination", transliteration = "[ˌsuːpɪˈneɪʃən]", translation = "супинация (поворот стопы наружу)",
            definition = "The outward roll of the foot, with weight resting on the outside edge.",
            definitionNative = "Перекат ноги при беге, когда вес тела ложится на край у мизинца.",
            example = "Because of supination, his running shoes always wear out along the outer edge first.",
            exampleNative = "Из-за supination его беговые кроссовки всегда сначала стираются по внешнему краю.",
            pos = "noun", semanticGroup = "health_pro_biomech", fillInBlankExclusions = listOf(35416L, 35417L, 35419L, 35420L),
            fillInBlankDistractors = listOf("pronation", "dehydration", "tennis elbow", "low blood pressure", "asthma", "anaemia", "insomnia", "hay fever", "bronchitis", "colour blindness", "jet lag", "heartburn", "high cholesterol", "toothache", "deafness", "jealousy", "baldness"),
            quizConflicts = listOf(35417L)),

        WordEntity(id = 35419, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "fascia", transliteration = "[ˈfæʃə]", translation = "фасция (соединительнотканная оболочка)",
            definition = "A thin sheet of body tissue that wraps around every muscle and organ.",
            definitionNative = "Тонкая прочная плёнка, которой обёрнуты мышцы и органы.",
            example = "Each muscle is wrapped in fascia, a thin sheet of connective tissue.",
            exampleNative = "Каждая мышца обёрнута в fascia — тонкий слой соединительной ткани.",
            pos = "noun", semanticGroup = "health_pro_biomech", fillInBlankExclusions = listOf(35416L, 35417L, 35418L, 35420L),
            fillInBlankDistractors = listOf("bone marrow", "plasma", "lymph", "keratin", "enamel", "blood", "mucus", "saliva", "bile", "haemoglobin", "insulin", "cholesterol", "gauze", "foil", "spinal fluid", "sweat", "dandruff", "cellophane"),
            quizConflicts = listOf(35402L, 35420L, 35405L)),

        WordEntity(id = 35420, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "cartilage", transliteration = "[ˈkɑːrtɪlɪʤ]", translation = "хрящ",
            definition = "A firm but flexible body tissue at the ends of bones inside the joints.",
            definitionNative = "Плотный, но гибкий материал: покрывает концы костей и держит форму ушей и носа.",
            example = "Your nose bends easily because its tip is made of cartilage, not bone.",
            exampleNative = "Нос легко гнётся, потому что его кончик состоит из cartilage, а не из кости.",
            pos = "noun", semanticGroup = "health_pro_biomech", fillInBlankExclusions = listOf(35402L, 35416L, 35417L, 35418L, 35419L),
            fillInBlankDistractors = listOf("enamel", "marrow", "plasma", "saliva", "mucus", "lymph", "bile", "ivory", "steel", "glass", "granite", "wax", "concrete", "porcelain", "hair", "oak", "clay", "copper"),
            quizConflicts = listOf(35402L, 35419L)),

        // ── health_pro_training (5) ───────────────────────────────────────────

        WordEntity(id = 35421, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "taper", transliteration = "[ˈteɪpər]", translation = "снижение нагрузки (перед стартом)",
            definition = "A planned drop in training load shortly before a big race or contest.",
            definitionNative = "Последние недели подготовки, когда спортсмен тренируется всё меньше, чтобы подойти к соревнованиям свежим.",
            example = "After months of hard training, a short taper before the marathon lets tired legs recover.",
            exampleNative = "После месяцев тяжёлых тренировок короткое taper перед марафоном даёт усталым ногам восстановиться.",
            pos = "noun", semanticGroup = "health_pro_training", fillInBlankExclusions = listOf(35422L, 35425L),
            fillInBlankDistractors = listOf("sprint", "race", "lap", "relay", "hill run", "hike", "climb", "lecture", "speech", "storm", "queue", "fight", "interview", "medal ceremony", "contract", "quarrel", "duel", "dance class"),
            quizConflicts = listOf(35425L, 35422L)),

        WordEntity(id = 35422, setId = 354, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "supercompensation", transliteration = "[ˌsuːpərˌkɒmpɛnˈseɪʃən]", translation = "суперкомпенсация",
            definition = "A short window after rest when the body is stronger than before training.",
            definitionNative = "Короткое окно после отдыха, когда тело становится крепче, чем до нагрузки.",
            example = "Coaches time the next workout for supercompensation, when the rested body is stronger than before.",
            exampleNative = "Тренеры приурочивают следующую тренировку к supercompensation, когда отдохнувшее тело сильнее, чем раньше.",
            pos = "noun", semanticGroup = "health_pro_training", fillInBlankExclusions = listOf(35421L, 35425L),
            fillInBlankDistractors = listOf("overtraining", "exhaustion", "burnout", "dehydration", "muscle soreness", "inflammation", "sleep deprivation", "injury", "malnutrition", "hypothermia", "starvation", "insomnia", "jet lag", "dizziness", "sickness", "hunger", "paralysis", "anaemia"),
            quizConflicts = listOf(35425L, 35421L)),

        WordEntity(id = 35423, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "eccentric", transliteration = "[ɪkˈsɛntrɪk]", translation = "эксцентрический (о фазе упражнения)",
            definition = "Tied to the slow lowering phase of a lift, when a muscle stretches under load.",
            definitionNative = "Связанный с медленным опусканием веса, когда мышца растягивается под нагрузкой.",
            example = "Lowering the dumbbell slowly is the eccentric part of a biceps curl.",
            exampleNative = "Медленное опускание гантели — это eccentric часть сгибания на бицепс.",
            pos = "adjective", semanticGroup = "health_pro_training", fillInBlankExclusions = listOf(35424L),
            fillInBlankDistractors = listOf("concentric", "isometric", "aerobic", "explosive", "cardiovascular", "upward", "motionless", "mental", "verbal", "nutritional", "written", "theoretical", "musical", "digestive", "competitive", "respiratory", "financial"),
            quizConflicts = listOf(35424L)),

        WordEntity(id = 35424, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "isokinetic", transliteration = "[ˌaɪsoʊkɪˈnɛtɪk]", translation = "изокинетический (с постоянной скоростью)",
            definition = "Done on a machine that holds the speed steady no matter how hard you push.",
            definitionNative = "Выполняемый на тренажёре, где темп не меняется, как бы сильно ты ни давил.",
            example = "In isokinetic exercise, the machine keeps your speed constant however hard you push.",
            exampleNative = "При isokinetic упражнении тренажёр держит вашу скорость постоянной, как бы сильно вы ни давили.",
            pos = "adjective", semanticGroup = "health_pro_training", fillInBlankExclusions = listOf(35423L),
            fillInBlankDistractors = listOf("isometric", "isotonic", "plyometric", "ballistic", "bodyweight", "balance", "breathing", "freestyle", "outdoor", "floor", "mental", "vocal", "facial", "underwater", "barefoot", "equipment-free", "unassisted"),
            quizConflicts = listOf(35423L)),

        WordEntity(id = 35425, setId = 354, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mesocycle", transliteration = "[ˈmɛzoʊˌsaɪkəl]", translation = "мезоцикл (блок 3–6 недель)",
            definition = "A training block of three to six weeks aimed at one specific goal.",
            definitionNative = "Отрезок тренировочного плана примерно на месяц, посвящённый одной цели.",
            example = "The coach split the yearly plan into blocks, starting with a four-week strength mesocycle.",
            exampleNative = "Тренер разбил годовой план на блоки, начав с четырёхнедельного силового mesocycle.",
            pos = "noun", semanticGroup = "health_pro_training", fillInBlankExclusions = listOf(35421L, 35422L),
            fillInBlankDistractors = listOf("warm-up", "sprint", "final", "match", "relay", "push-up", "drill", "medal", "injury", "race", "stopwatch", "scoreboard", "barbell", "trophy", "meal", "referee", "nap", "treadmill"),
            quizConflicts = listOf(35421L, 35422L)),
    )
}
