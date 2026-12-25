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
            description = "Тренировки спортсменов: виды нагрузки, питание мышц, перегрузка и травмы",
            topic = "Здоровье и фитнес", level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── health_pro_sportsmed (5) ──────────────────────────────────────────

        WordEntity(id = 35401, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "tendinitis", transliteration = "[ˌtɛndəˈnaɪtɪs]", translation = "тендинит (воспаление сухожилия)",
            definition = "Painful swelling of the tissue joining muscle to bone, often from overuse.",
            definitionNative = "Боль и отёк там, где мышца крепится к кости, — обычно от однообразной нагрузки.",
            example = "Hundreds of serves a day gave the tennis player tendinitis in her elbow.",
            exampleNative = "Из-за сотен подач в день у теннисистки начался tendinitis в локте.",
            pos = "noun", semanticGroup = "fitness_injuries",
            quizConflicts = listOf(35404L, 35423L, 35425L),
            fillInBlankDistractors = listOf("insomnia", "pneumonia", "asthma", "diabetes", "scurvy", "smallpox", "cholera", "tuberculosis", "delirium", "laryngitis", "hypertension", "bronchitis", "appendicitis", "tonsillitis", "conjunctivitis")),

        WordEntity(id = 35402, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "meniscus", transliteration = "[məˈnɪskəs]", translation = "мениск (хрящ в колене)",
            definition = "A C-shaped pad that cushions the bones inside the knee.",
            definitionNative = "Упругая прокладка в форме полумесяца между бедром и голенью.",
            example = "A sudden twist of the knee tore the soccer player's meniscus.",
            exampleNative = "Из-за резкого поворота колена у футболиста порвался meniscus.",
            pos = "noun", semanticGroup = "fitness_anatomy",
            quizConflicts = listOf(35405L, 35406L),
            fillInBlankDistractors = listOf("retina", "cornea", "eardrum", "diaphragm", "aorta", "eyelid", "earlobe", "spleen", "nostril", "bladder", "intestine", "tonsil", "scalp", "esophagus", "pancreas")),

        WordEntity(id = 35403, setId = 354, languagePair = "en-ru", rarity = "RARE",
            original = "concussion", transliteration = "[kənˈkʌʃən]", translation = "сотрясение мозга",
            definition = "A brain injury from a hard blow to the head that causes dizziness or confusion.",
            definitionNative = "Последствие сильного удара по голове: тошнит, всё кружится, путаются мысли.",
            example = "Dizzy after hitting her head on the ice, she was treated for a concussion.",
            exampleNative = "После удара головой о лёд у неё всё кружилось перед глазами, и её лечили от concussion.",
            pos = "noun", semanticGroup = "fitness_injuries",
            quizConflicts = listOf(35404L),
            fillInBlankDistractors = listOf("cavity", "hernia", "rash", "wart", "cataract", "kidney stone", "stomach ulcer", "bunion", "splinter", "food allergy", "blister", "snakebite", "sunburn", "cold sore", "chest infection")),

        WordEntity(id = 35404, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "whiplash", transliteration = "[ˈwɪpˌlæʃ]", translation = "хлыстовая травма (шеи)",
            definition = "A neck injury from the head snapping forward and back, often in a car crash.",
            definitionNative = "Голову резко мотнуло вперёд и назад, например в аварии, — и теперь её больно повернуть.",
            example = "A car hit us from behind, and the sudden jerk gave me whiplash.",
            exampleNative = "Сзади в нас врезалась машина, и от резкого рывка я получил whiplash.",
            pos = "noun", semanticGroup = "fitness_injuries",
            quizConflicts = listOf(35401L, 35403L, 35423L),
            fillInBlankDistractors = listOf("frostbite", "heatstroke", "pneumonia", "asthma", "measles", "scurvy", "smallpox", "cholera", "influenza", "dandruff", "rickets", "tonsillitis", "chickenpox", "hay fever", "food poisoning")),

        WordEntity(id = 35405, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "rotator cuff", transliteration = "[ˈroʊˌteɪtər ˌkʌf]", translation = "вращательная манжета (плеча)",
            definition = "Four muscles and their tendons that keep the upper arm steady in the shoulder.",
            definitionNative = "Четыре мышцы, которые удерживают верх руки в суставе и помогают её поднимать.",
            example = "The pitcher tore his rotator cuff and couldn't lift his arm above his shoulder.",
            exampleNative = "Питчер порвал rotator cuff и не мог поднять руку выше плеча.",
            pos = "noun", semanticGroup = "fitness_anatomy",
            quizConflicts = listOf(35402L, 35406L),
            fillInBlankDistractors = listOf("eardrum", "eyelid", "nostril", "spleen", "bladder", "intestine", "esophagus", "windpipe", "colon", "gallbladder", "hamstring", "retina", "cornea", "earlobe", "Achilles tendon")),

        // ── health_pro_nutrition (5) ──────────────────────────────────────────

        WordEntity(id = 35406, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "cartilage", transliteration = "[ˈkɑrtəlɪʤ]", translation = "хрящ",
            definition = "Firm but flexible tissue that covers bone ends and shapes the nose and ears.",
            definitionNative = "Плотная, но гибкая ткань: покрывает концы костей и держит форму ушей и носа.",
            example = "Your nose bends easily because its tip is made of cartilage, not bone.",
            exampleNative = "Нос легко гнётся, потому что его кончик состоит из cartilage, а не из кости.",
            pos = "noun", semanticGroup = "fitness_anatomy",
            quizConflicts = listOf(35402L, 35405L),
            fillInBlankDistractors = listOf("plasma", "insulin", "cholesterol", "adrenaline", "plaster", "clay", "marble", "limestone", "charcoal", "cortisol", "enamel", "marrow", "saliva", "mucus", "ivory")),

        WordEntity(id = 35407, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "taper", transliteration = "[ˈteɪpər]", translation = "снижение нагрузки (перед стартом)",
            definition = "A planned cut in training shortly before a big race so the body can rest.",
            definitionNative = "Последние недели подготовки: спортсмен занимается всё меньше, чтобы набраться сил к гонке.",
            example = "A two-week taper before the marathon gave her tired legs time to recover.",
            exampleNative = "Двухнедельное taper перед марафоном дало её усталым ногам время восстановиться.",
            pos = "noun", semanticGroup = "fitness_overload",
            quizConflicts = listOf(35422L),
            fillInBlankDistractors = listOf("pilgrimage", "expedition", "crusade", "excavation", "migration", "relay", "decathlon", "triathlon", "trek", "regatta", "siege", "uprising", "feud", "ordeal", "ascent")),

        WordEntity(id = 35408, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "isometric", transliteration = "[ˌaɪsəˈmɛtrɪk]", translation = "изометрический (статический)",
            definition = "Done by tensing the muscles while holding one still position.",
            definitionNative = "Выполняемый без движения: мышцы напряжены, а тело замерло в одной позе.",
            example = "Planks and wall sits are isometric exercises: your muscles work, but nothing moves.",
            exampleNative = "Планка и «стульчик» у стены — isometric упражнения: мышцы работают, но ничего не движется.",
            pos = "adjective", semanticGroup = "fitness_effort_types",
            fillInBlankDistractors = listOf("plyometric", "aerobic", "aquatic", "vocal", "nautical", "explosive", "rhythmic", "respiratory", "hectic", "brisk", "acrobatic", "equestrian", "high-speed", "high-impact", "facial"),
            quizConflicts = listOf(35409L, 35410L, 35413L)),

        WordEntity(id = 35409, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "anaerobic", transliteration = "[ˌænəˈroʊbɪk]", translation = "анаэробный",
            definition = "Describing effort so hard and short that muscles work without enough oxygen.",
            definitionNative = "О коротком и тяжёлом усилии, при котором мышцы получают энергию без кислорода.",
            example = "An all-out sprint is mostly anaerobic because your muscles burn fuel without oxygen.",
            exampleNative = "Спринт изо всех сил — в основном anaerobic нагрузка: мышцы сжигают топливо без кислорода.",
            pos = "adjective", semanticGroup = "fitness_effort_types",
            quizConflicts = listOf(35408L, 35410L),
            fillInBlankDistractors = listOf("aerobic", "sedentary", "nocturnal", "soothing", "leisurely", "lethargic", "sluggish", "decorative", "tranquil", "placid", "motionless", "effortless", "restful", "meditative", "nutritional")),

        WordEntity(id = 35410, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "anabolic", transliteration = "[ˌænəˈbɑlɪk]", translation = "анаболический (наращивающий)",
            definition = "Helping the body build muscle and other tissue instead of breaking it down.",
            definitionNative = "Такой, при котором тело строит мышцы и другие ткани, а не расходует их.",
            example = "Protein and sleep after a workout keep your body in an anabolic, muscle-building state.",
            exampleNative = "Белок и сон после тренировки держат тело в anabolic состоянии, при котором растут мышцы.",
            pos = "adjective", semanticGroup = "fitness_nutrition",
            quizConflicts = listOf(35408L, 35409L, 35411L),
            fillInBlankDistractors = listOf("emaciated", "unconscious", "infected", "inert", "atrophied", "idle", "indignant", "irritated", "exasperated", "agonizing", "exhausted", "inflamed", "anemic", "overheated", "intoxicated")),

        // ── health_pro_mental (5) ─────────────────────────────────────────────

        WordEntity(id = 35411, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "ketogenic", transliteration = "[ˌkitoʊˈʤɛnɪk]", translation = "кетогенный (о диете)",
            definition = "Very low in carbs and high in fat, so the body burns fat for energy.",
            definitionNative = "Почти без углеводов, зато с большой долей жира — о способе питания.",
            example = "On his ketogenic diet, he eats plenty of butter and bacon but no bread.",
            exampleNative = "На ketogenic диете он ест много сливочного масла и бекона, а хлеба не ест совсем.",
            pos = "adjective", semanticGroup = "fitness_nutrition",
            quizConflicts = listOf(35410L),
            fillInBlankDistractors = listOf("Mediterranean", "whole-grain", "spartan", "austere", "monastic", "meager", "frugal", "intravenous", "puritanical", "lean", "vegan", "plant-based", "low-fat", "meatless", "starchy")),

        WordEntity(id = 35412, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "deadlift", transliteration = "[ˈdɛdˌlɪft]", translation = "становая тяга",
            definition = "A barbell exercise: you pull the loaded bar off the floor and stand up straight.",
            definitionNative = "Упражнение со штангой: поднимаешь её с пола и выпрямляешься, а руки остаются внизу.",
            example = "For a deadlift, pull the barbell off the floor until you stand up straight.",
            exampleNative = "Во время deadlift поднимай штангу с пола, пока полностью не выпрямишься.",
            pos = "noun", semanticGroup = "fitness_exercises",
            quizConflicts = listOf(35413L, 35414L),
            fillInBlankDistractors = listOf("push-up", "plank", "bench press", "crunch", "leg press", "burpee", "chin-up", "somersault", "box jump", "dip", "muscle-up", "handstand", "cartwheel", "headstand", "sit-up")),

        WordEntity(id = 35413, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "calisthenics", transliteration = "[ˌkæləsˈθɛnɪks]", translation = "калистеника (тренировка с весом тела)",
            definition = "Exercises such as push-ups and pull-ups that use only your own body weight.",
            definitionNative = "Силовые упражнения без штанги и гантелей: только ты, турник, брусья и пол.",
            example = "With no weights at home, he does calisthenics: push-ups, squats, and pull-ups.",
            exampleNative = "Дома нет гантелей, и он занимается calisthenics: отжимается, приседает, подтягивается.",
            pos = "noun", semanticGroup = "fitness_exercises",
            fillInBlankDistractors = listOf("embroidery", "powerlifting", "tai chi", "archery", "fencing", "carpentry", "macrame", "upholstery", "masonry", "plumbing", "karate", "origami", "pottery", "calligraphy", "needlework"),
            quizConflicts = listOf(35408L, 35412L, 35414L)),

        WordEntity(id = 35414, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "lunge", transliteration = "[lʌnʤ]", translation = "выпад",
            definition = "An exercise: step far forward and bend until the back knee nears the floor.",
            definitionNative = "Широкий шаг вперёд с приседом: колено задней ноги почти касается пола.",
            example = "In a lunge, step far forward and lower your back knee toward the floor.",
            exampleNative = "Делая lunge, шагни далеко вперёд и опусти колено задней ноги к полу.",
            pos = "noun", semanticGroup = "fitness_exercises",
            quizConflicts = listOf(35412L, 35413L),
            fillInBlankDistractors = listOf("plank", "push-up", "bench press", "crunch", "leg press", "chin-up", "somersault", "box jump", "dip", "muscle-up", "pull-up", "backflip", "backbend", "shoulder press", "headstand")),

        WordEntity(id = 35415, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "kinesiology", transliteration = "[kɪˌnisiˈɑləʤi]", translation = "кинезиология (наука о движении)",
            definition = "The science of how muscles and joints move the human body.",
            definitionNative = "Дисциплина, которая изучает, как работают мышцы и суставы человека.",
            example = "She studied kinesiology to learn how every muscle helps the body move.",
            exampleNative = "Она изучала kinesiology, чтобы узнать, как каждая мышца помогает телу двигаться.",
            pos = "noun", semanticGroup = "fitness_science",
            quizConflicts = listOf(35416L),
            fillInBlankDistractors = listOf("meteorology", "archaeology", "jurisprudence", "cryptography", "botany", "astronomy", "semantics", "rhetoric", "cartography", "algebra", "metaphysics", "theology", "pharmacology", "dentistry", "linguistics")),

        // ── health_pro_biomech (5) ────────────────────────────────────────────

        WordEntity(id = 35416, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "biomechanics", transliteration = "[ˌbaɪoʊməˈkænɪks]", translation = "биомеханика",
            definition = "The study of forces acting on the body as it walks, runs, or jumps.",
            definitionNative = "Наука о том, какие силы действуют на тело, когда мы бежим, прыгаем или поднимаем груз.",
            example = "An expert in biomechanics measured how hard each step hits the runner's knee.",
            exampleNative = "Специалист по biomechanics измерил, с какой силой каждый шаг бьёт по колену бегуна.",
            pos = "noun", semanticGroup = "fitness_science",
            quizConflicts = listOf(35415L),
            fillInBlankDistractors = listOf("horticulture", "diplomacy", "genetics", "folklore", "mythology", "genealogy", "oceanography", "forestry", "logistics", "syntax", "ornithology", "etiquette", "taxidermy", "marketing", "hypnosis")),

        WordEntity(id = 35417, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "glycogen", transliteration = "[ˈglaɪkəʤən]", translation = "гликоген (запас углеводов)",
            definition = "A form of sugar that muscles and the liver store for quick energy.",
            definitionNative = "Сахар, который мышцы и печень откладывают впрок и тратят во время нагрузки.",
            example = "After a long run, pasta restores the glycogen in your muscles and liver.",
            exampleNative = "После долгой пробежки макароны восполняют glycogen в мышцах и печени.",
            pos = "noun", semanticGroup = "fitness_nutrition",
            quizConflicts = listOf(35419L),
            fillInBlankDistractors = listOf("plasma", "insulin", "cholesterol", "adrenaline", "caffeine", "cortisol", "penicillin", "lactose", "ammonia", "mercury", "keratin", "melanin", "nicotine", "estrogen", "saliva")),

        WordEntity(id = 35418, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "electrolyte", transliteration = "[ɪˈlɛktrəˌlaɪt]", translation = "электролит",
            definition = "A mineral like sodium or potassium that the body loses in sweat.",
            definitionNative = "Вещество вроде натрия или калия: уходит с потом, а без него мышцы сводит судорогой.",
            example = "Sodium is the main electrolyte you lose when you sweat.",
            exampleNative = "Натрий — главный electrolyte, который ты теряешь, когда потеешь.",
            pos = "noun", semanticGroup = "fitness_nutrition",
            quizConflicts = listOf(35420L),
            fillInBlankDistractors = listOf("enzyme", "antibody", "sweetener", "sedative", "antiseptic", "parasite", "placebo", "stimulant", "alloy", "microbe", "chromosome", "hormone", "steroid", "vaccine", "carbohydrate")),

        WordEntity(id = 35419, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "macros", transliteration = "[ˈmækroʊz]", translation = "макронутриенты",
            definition = "The three main nutrients people count in their food: protein, carbs, and fat.",
            definitionNative = "Белки, жиры и углеводы, граммы которых считают те, кто следит за питанием.",
            example = "To build muscle, she tracks her macros: protein, carbs, and fat.",
            exampleNative = "Чтобы нарастить мышцы, она считает macros: белки, углеводы и жиры.",
            pos = "noun", semanticGroup = "fitness_nutrition",
            quizConflicts = listOf(35417L, 35420L),
            fillInBlankDistractors = listOf("antibodies", "enzymes", "sedatives", "royalties", "dividends", "milestones", "migraines", "strides", "crunches", "burpees", "blisters", "reps", "vitamins", "minerals", "hormones")),

        WordEntity(id = 35420, setId = 354, languagePair = "en-ru", rarity = "EPIC",
            original = "micronutrient", transliteration = "[ˌmaɪkroʊˈnutriənt]", translation = "микронутриент (витамин или минерал)",
            definition = "A vitamin or mineral that the body needs only in tiny amounts.",
            definitionNative = "Полезное вещество из пищи, которого нужно совсем чуть-чуть, — например, железо или йод.",
            example = "Zinc is a micronutrient: your body needs it, but only in tiny amounts.",
            exampleNative = "Цинк — это micronutrient: он нужен организму, но лишь в крошечных количествах.",
            pos = "noun", semanticGroup = "fitness_nutrition",
            quizConflicts = listOf(35418L, 35419L),
            fillInBlankDistractors = listOf("sweetener", "preservative", "stimulant", "sedative", "pesticide", "parasite", "placebo", "solvent", "detergent", "microbe", "gemstone", "macronutrient", "carbohydrate", "laxative", "painkiller")),

        // ── health_pro_training (5) ───────────────────────────────────────────

        WordEntity(id = 35421, setId = 354, languagePair = "en-ru", rarity = "RARE",
            original = "mobility", transliteration = "[moʊˈbɪləti]", translation = "подвижность (суставов)",
            definition = "How far and how easily your joints can bend and turn.",
            definitionNative = "То, насколько легко и широко сгибаются и вращаются колени, бёдра и плечи.",
            example = "Stretching every day improved the mobility of his stiff hips.",
            exampleNative = "Ежедневная растяжка улучшила mobility его скованных тазобедренных суставов.",
            pos = "noun", semanticGroup = "fitness_condition",
            quizConflicts = listOf(35424L),
            fillInBlankDistractors = listOf("punctuality", "literacy", "eloquence", "eyesight", "visibility", "appetite", "acidity", "generosity", "popularity", "intelligence", "hygiene", "fertility", "vocabulary", "patience", "hearing")),

        WordEntity(id = 35422, setId = 354, languagePair = "en-ru", rarity = "RARE",
            original = "plateau", transliteration = "[plæˈtoʊ]", translation = "плато (застой)",
            definition = "A period when your progress stops even though you keep working out.",
            definitionNative = "Время, когда тренируешься как раньше, а результаты уже не растут.",
            example = "After months of progress, he reached a plateau and stopped getting stronger.",
            exampleNative = "После месяцев прогресса он вышел на plateau и перестал становиться сильнее.",
            pos = "noun", semanticGroup = "fitness_overload",
            quizConflicts = listOf(35407L, 35423L),
            fillInBlankDistractors = listOf("breakthrough", "podium", "verdict", "settlement", "compromise", "consensus", "checkpoint", "semifinal", "harbor", "village", "courtroom", "conclusion", "truce", "border", "decision")),

        WordEntity(id = 35423, setId = 354, languagePair = "en-ru", rarity = "RARE",
            original = "overtraining", transliteration = "[ˌoʊvərˈtreɪnɪŋ]", translation = "перетренированность",
            definition = "A worn-out state from exercising too hard for weeks without enough rest.",
            definitionNative = "Спортсмен неделями выжимал из себя всё, мало отдыхал и в итоге ослаб, а не окреп.",
            example = "The coach blamed overtraining for her slow times and ordered a week off.",
            exampleNative = "Тренер объяснил её слабые результаты overtraining и велел неделю отдыхать.",
            pos = "noun", semanticGroup = "fitness_overload",
            quizConflicts = listOf(35401L, 35404L, 35422L, 35425L),
            fillInBlankDistractors = listOf("diplomacy", "craftsmanship", "eloquence", "relaxation", "hydration", "flexibility", "sportsmanship", "punctuality", "teamwork", "self-confidence", "optimism", "obedience", "good posture", "meditation", "generosity")),

        WordEntity(id = 35424, setId = 354, languagePair = "en-ru", rarity = "RARE",
            original = "stamina", transliteration = "[ˈstæmənə]", translation = "выносливость",
            definition = "The strength to keep going for a long time without getting tired.",
            definitionNative = "Способность долго бежать, плыть или работать и не выдохнуться.",
            example = "She has the stamina to swim for two hours without stopping.",
            exampleNative = "Ей хватает stamina, чтобы плыть два часа без остановки.",
            pos = "noun", semanticGroup = "fitness_condition",
            quizConflicts = listOf(35421L),
            fillInBlankDistractors = listOf("eyesight", "vocabulary", "handwriting", "politeness", "luggage", "humor", "laziness", "boredom", "modesty", "elegance", "jealousy", "honesty", "ignorance", "weakness", "shyness")),

        WordEntity(id = 35425, setId = 354, languagePair = "en-ru", rarity = "RARE",
            original = "burnout", transliteration = "[ˈbɜrnˌaʊt]", translation = "выгорание (эмоциональное, профессиональное)",
            definition = "Total exhaustion and loss of interest after long stress at work.",
            definitionNative = "Когда от долгого стресса на работе уже нет ни сил, ни радости, ни интереса к делу.",
            example = "Years of nonstop work with no vacation left the lawyer with burnout.",
            exampleNative = "Годы непрерывной работы без отпуска довели юриста до burnout.",
            pos = "noun", semanticGroup = "fitness_overload",
            quizConflicts = listOf(35401L, 35423L),
            fillInBlankDistractors = listOf("frostbite", "seasickness", "sunburn", "jet lag", "hypothermia", "chickenpox", "malaria", "measles", "food poisoning", "hay fever", "color blindness", "tonsillitis", "rabies", "stage fright", "scurvy")),
    )
}
