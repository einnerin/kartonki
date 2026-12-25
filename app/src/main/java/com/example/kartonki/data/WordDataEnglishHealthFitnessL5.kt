package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — «Здоровье и фитнес» (level 5, носитель языка).
 *
 * Set 355: «Здоровье и фитнес: уровень носителя» — академическая медицинская
 * лексика на стыке эндокринологии, физиологии, патологии, фармакологии и
 * клинической доказательной медицины (C2+).
 *
 * Распределение редкости: 13 EPIC + 12 LEGENDARY — два смежных уровня шкалы.
 *
 * Дополняет уже существующие сеты темы «Здоровье и фитнес»:
 *   - Set 345 (WordDataEnglishHealthFitnessL1L2L3.kt) — L1 COMMON/UNCOMMON
 *   - Set 346 (WordDataEnglishHealthFitnessL1L2L3.kt) — L2 UNCOMMON/RARE
 *   - Set 347 (WordDataEnglishHealthFitnessL1L2L3.kt) — L3 RARE/EPIC
 *   - Set 354 (TBD) — L4 EPIC, клиническая лексика спортмеда
 *
 * Слова setId=355 не пересекаются ни с одним из перечисленных сетов
 * (проверено grep по всей директории data/). Cross-topic дубль
 * `contraindication` с set 322 (Медицина L4) допустим по правилу
 * «cross-topic дубли разрешены» (docs/claude/feedback_duplicate_words_policy.md).
 *
 * SemanticGroups (5 × 5):
 *   health_endocrine     — cortisol, insulin sensitivity, thyroid hormone, adrenal fatigue, leptin
 *   health_physiology    — homeostasis, mitochondrial function, neuroplasticity, autophagy, telomere
 *   health_pathology     — chronic inflammation, autoimmune disease, oxidative stress, metabolic syndrome, sarcopenia
 *   health_pharmacology  — pharmacokinetics, bioavailability, drug interaction, contraindication, off-label use
 *   health_clinical      — randomized controlled trial, placebo effect, evidence-based practice, longitudinal study, biomarker
 *
 * Word IDs: 35501..35525 (setId × 100 + position).
 *
 * isFillInBlankSafe = false для всех слов: множество многословных терминов
 * («randomized controlled trial», «evidence-based practice», «off-label use»)
 * и плотная семантическая близость соседей по подтеме (cortisol ↔ leptin,
 * pharmacokinetics ↔ bioavailability) делают пропуски плохо разрешимыми
 * без полного контекста — exclusion-списки были бы огромными.
 */
object WordDataEnglishHealthFitnessL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 355, languagePair = "en-ru", orderIndex = 355,
            name = "Здоровье и фитнес",
            description = "Как тело отвечает на нагрузку: гормоны, рост мышц, усталость, работа клеток",
            topic = "Здоровье и фитнес", level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── health_endocrine (5) ──────────────────────────────────────────────

        WordEntity(id = 35501, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "cortisol", transliteration = "[ˈkɔrtɪˌsɔl]", translation = "кортизол (гормон стресса)",
            definition = "A hormone the body makes more of when you are worried or under pressure.",
            definitionNative = "Вещество, которое надпочечники выбрасывают в кровь, когда мы волнуемся или спешим.",
            example = "When a deadline makes you panic, your adrenal glands pump out cortisol.",
            exampleNative = "Когда ты паникуешь из-за дедлайна, надпочечники выбрасывают cortisol.",
            pos = "noun", semanticGroup = "physiology_substances",
            quizConflicts = listOf(35502L, 35505L, 35510L, 35522L),
            fillInBlankDistractors = listOf("cartilage", "chlorophyll", "glycogen", "starch", "sulfur", "hemoglobin", "brine", "collagen", "saliva", "bile", "mucus", "tannin", "magnesium", "sap", "resin")),

        WordEntity(id = 35502, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "leptin", transliteration = "[ˈlɛptɪn]", translation = "лептин (гормон сытости)",
            definition = "A hormone from fat cells that tells the brain you have enough energy stored.",
            definitionNative = "Сигнал от жировых клеток мозгу: запасов хватает, можно больше не есть.",
            example = "Fat cells release leptin, which tells the brain that you have eaten enough.",
            exampleNative = "Жировые клетки выделяют leptin, который сообщает мозгу, что ты съел достаточно.",
            pos = "noun", semanticGroup = "physiology_substances",
            quizConflicts = listOf(35501L),
            fillInBlankDistractors = listOf("cartilage", "glycogen", "chlorophyll", "magnesium", "starch", "tannin", "resin", "methane", "sulfur", "sediment", "brine", "saliva", "mucus", "bile", "enamel")),

        WordEntity(id = 35503, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "homeostasis", transliteration = "[ˌhoʊmioʊˈsteɪsɪs]", translation = "гомеостаз (внутреннее равновесие)",
            definition = "The body's steady inner state, with temperature, water and sugar kept within limits.",
            definitionNative = "Постоянство условий в организме: температура, вода и сахар держатся в норме.",
            example = "Sweating on a hot day helps maintain homeostasis by keeping body temperature stable.",
            exampleNative = "Пот в жаркий день помогает поддерживать homeostasis: температура тела остаётся стабильной.",
            pos = "noun", semanticGroup = "physiology_processes",
            quizConflicts = listOf(35505L, 35525L),
            fillInBlankDistractors = listOf("anonymity", "jurisdiction", "hierarchy", "seniority", "solvency", "eligibility", "notoriety", "austerity", "accountability", "meritocracy", "virtuosity", "impunity", "eloquence", "secrecy", "sobriety")),

        WordEntity(id = 35504, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "neuroplasticity", transliteration = "[ˌnʊroʊplæˈstɪsəti]", translation = "нейропластичность",
            definition = "The brain's ability to rewire itself as we learn or recover from an injury.",
            definitionNative = "Умение мозга перестраивать свои связи, когда мы учимся или восстанавливаемся.",
            example = "After a stroke, neuroplasticity lets the brain form new links and relearn speech.",
            exampleNative = "После инсульта neuroplasticity позволяет мозгу создавать новые связи и заново учиться речи.",
            pos = "noun", semanticGroup = "physiology_processes",
            quizConflicts = listOf(35511L, 35525L),
            fillInBlankDistractors = listOf("heredity", "atrophy", "osmosis", "oxidation", "pollination", "combustion", "hypertension", "claustrophobia", "lethargy", "buoyancy", "sarcopenia", "photosynthesis", "pronation", "refraction", "insomnia")),

        WordEntity(id = 35505, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "autophagy", transliteration = "[ɔˈtɑfəʤi]", translation = "аутофагия (самоочищение клеток)",
            definition = "The process in which a cell eats up and recycles its own damaged parts.",
            definitionNative = "Микроскопическая уборка: организм разбирает свои изношенные частицы и строит из них новое.",
            example = "During a long fast, autophagy helps cells break down and reuse their worn-out parts.",
            exampleNative = "Во время долгого голодания autophagy помогает клеткам расщеплять изношенные части и использовать их снова.",
            pos = "noun", semanticGroup = "physiology_processes",
            quizConflicts = listOf(35501L, 35503L, 35512L),
            fillInBlankDistractors = listOf("pollination", "hypertension", "buoyancy", "germination", "pronation", "periodization", "claustrophobia", "precipitation", "hypertrophy", "refraction", "convection", "insolation", "photosynthesis", "proprioception", "insomnia")),

        // ── health_physiology (5) ─────────────────────────────────────────────

        WordEntity(id = 35506, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "bone marrow", transliteration = "[ˈboʊn ˌmɛroʊ]", translation = "костный мозг",
            definition = "Soft tissue filling the hollow parts of the skeleton, where new blood cells form.",
            definitionNative = "Мягкая ткань внутри скелета, где рождаются новые клетки крови.",
            example = "New blood cells are made in your bone marrow, not in your heart.",
            exampleNative = "Новые клетки крови образуются в bone marrow, а не в сердце.",
            pos = "noun", semanticGroup = "physiology_anatomy",
            fillInBlankDistractors = listOf("gallbladder", "larynx", "pharynx", "trachea", "cartilage", "retina", "cornea", "bladder", "esophagus", "eardrum", "windpipe", "kneecap", "palate", "tendon", "pancreas")),

        WordEntity(id = 35507, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sarcopenia", transliteration = "[ˌsɑrkəˈpiniə]", translation = "саркопения (возрастная потеря мышц)",
            definition = "The slow loss of muscle that comes with old age.",
            definitionNative = "Ослабление тела в старости: мускулов с годами становится всё меньше.",
            example = "Grandpa lifts weights to slow sarcopenia and keep enough muscle to climb stairs.",
            exampleNative = "Дедушка занимается с гантелями, чтобы замедлить sarcopenia и сохранить достаточно мышц для ходьбы по лестнице.",
            pos = "noun", semanticGroup = "physiology_conditions",
            quizConflicts = listOf(35515L),
            fillInBlankDistractors = listOf("tendinitis", "laryngitis", "claustrophobia", "alopecia", "hypertrophy", "pronation", "periodization", "proprioception", "oxidation", "homeostasis", "insomnia", "asthma", "glaucoma", "tooth decay", "baldness")),

        WordEntity(id = 35508, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hypertrophy", transliteration = "[haɪˈpɜrtrəfi]", translation = "гипертрофия (рост мышц)",
            definition = "An increase in muscle size after regular weight training.",
            definitionNative = "Увеличение мускулов в объёме после регулярных силовых тренировок.",
            example = "Bodybuilders chase hypertrophy: they want bigger muscles, not better endurance.",
            exampleNative = "Бодибилдеры гонятся за hypertrophy: им нужны более крупные мышцы, а не выносливость.",
            pos = "noun", semanticGroup = "physiology_training",
            fillInBlankDistractors = listOf("sarcopenia", "atrophy", "serenity", "tranquility", "pronation", "homeostasis", "lethargy", "solitude", "anonymity", "enlightenment", "stoicism", "eloquence", "proprioception", "tendinitis", "frailty")),

        WordEntity(id = 35509, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "periodization", transliteration = "[ˌpɪriədəˈzeɪʃən]", translation = "периодизация (планирование тренировок)",
            definition = "Dividing a training year into phases of harder and easier work.",
            definitionNative = "Деление спортивного года на этапы, где трудная работа чередуется с лёгкой.",
            example = "With smart periodization, hard weeks are followed by easy ones before the race.",
            exampleNative = "При разумной periodization тяжёлые недели сменяются лёгкими перед забегом.",
            pos = "noun", semanticGroup = "physiology_training",
            fillInBlankDistractors = listOf("cinematography", "carpentry", "embroidery", "upholstery", "ventilation", "litigation", "procurement", "reforestation", "cryptography", "pollination", "plumbing", "craftsmanship", "distillation", "irrigation", "masonry")),

        WordEntity(id = 35510, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "lactate", transliteration = "[ˈlækteɪt]", translation = "лактат (соль молочной кислоты)",
            definition = "A substance that working muscles make from sugar when the effort is very hard.",
            definitionNative = "Вещество, которое копится в мышцах, когда бежишь или приседаешь на пределе сил.",
            example = "In a long sprint, lactate builds up in the legs and running gets harder.",
            exampleNative = "На длинном спринте lactate накапливается в ногах, и бежать становится тяжелее.",
            pos = "noun", semanticGroup = "physiology_substances",
            quizConflicts = listOf(35501L, 35520L),
            fillInBlankDistractors = listOf("chlorophyll", "tannin", "methane", "starch", "sulfur", "sediment", "resin", "silt", "sap", "polyphenol", "brine", "saliva", "bile", "helium", "enamel")),

        // ── health_pathology (5) ──────────────────────────────────────────────

        WordEntity(id = 35511, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "proprioception", transliteration = "[ˌproʊprioʊˈsɛpʃən]", translation = "проприоцепция (чувство тела)",
            definition = "The sense that tells you where your arms and legs are without looking.",
            definitionNative = "Особое ощущение: даже в темноте знаешь, где сейчас твои руки и ноги.",
            example = "You can touch your nose with your eyes closed thanks to proprioception.",
            exampleNative = "Ты можешь дотронуться до носа с закрытыми глазами благодаря proprioception.",
            pos = "noun", semanticGroup = "physiology_movement",
            quizConflicts = listOf(35504L),
            fillInBlankDistractors = listOf("hypertrophy", "pronation", "sarcopenia", "osmosis", "claustrophobia", "hypertension", "lethargy", "refraction", "hypocrisy", "atrophy", "autophagy", "altruism", "photosynthesis", "insomnia", "eloquence")),

        WordEntity(id = 35512, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "catabolic", transliteration = "[ˌkætəˈbɑlɪk]", translation = "катаболический (разрушающий)",
            definition = "Describing the state when the body breaks down its own tissue for energy.",
            definitionNative = "Такой, при котором организм разбирает собственные ткани, чтобы добыть энергию.",
            example = "After days without food, the body enters a catabolic state and burns muscle.",
            exampleNative = "После нескольких дней без еды организм переходит в catabolic состояние и сжигает мышцы.",
            pos = "adjective", semanticGroup = "physiology_processes",
            quizConflicts = listOf(35505L, 35518L, 35523L),
            fillInBlankDistractors = listOf("plyometric", "nautical", "synthetic", "volcanic", "lyrical", "magnetic", "neoclassical", "cinematic", "colloquial", "monochrome", "meteorological", "tectonic", "melodious", "bipartisan", "geothermal")),

        WordEntity(id = 35513, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "plyometric", transliteration = "[ˌplaɪəˈmɛtrɪk]", translation = "плиометрический (взрывной)",
            definition = "Using quick jumps and hops to build explosive power.",
            definitionNative = "Основанный на прыжках и рывках, которые учат мышцы срабатывать мгновенно.",
            example = "Box jumps are a plyometric drill that gives your legs speed and power.",
            exampleNative = "Прыжки на тумбу — это plyometric упражнение, которое даёт ногам скорость и мощь.",
            pos = "adjective", semanticGroup = "physiology_training",
            fillInBlankDistractors = listOf("sedentary", "nautical", "tranquil", "culinary", "gastronomic", "lyrical", "barometric", "genealogical", "mythological", "placid", "monetary", "colloquial", "procedural", "linguistic", "motionless")),

        WordEntity(id = 35514, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "pronation", transliteration = "[proʊˈneɪʃən]", translation = "пронация (поворот стопы внутрь)",
            definition = "The way the foot rolls inward as it lands while you walk or run.",
            definitionNative = "Движение при ходьбе и беге: нога слегка заваливается в сторону большого пальца.",
            example = "Her sneakers wear out on the inside edge because of strong pronation.",
            exampleNative = "Её кроссовки стираются по внутреннему краю из-за сильной pronation.",
            pos = "noun", semanticGroup = "physiology_movement",
            fillInBlankDistractors = listOf("hypertension", "refraction", "claustrophobia", "buoyancy", "infatuation", "sarcasm", "lethargy", "intuition", "hypertrophy", "insolation", "aversion", "euphoria", "pollination", "nostalgia", "convection")),

        WordEntity(id = 35515, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "frailty", transliteration = "[ˈfreɪlti]", translation = "немощь, дряхлость",
            definition = "Weak health, usually in old age, when even a cold can be dangerous.",
            definitionNative = "Состояние, когда человек так слаб, что ему опасны и сквозняк, и ступенька.",
            example = "Given her frailty, even a minor fall could put Grandma in the hospital.",
            exampleNative = "При её frailty даже лёгкое падение может уложить бабушку в больницу.",
            pos = "noun", semanticGroup = "physiology_conditions",
            quizConflicts = listOf(35507L, 35518L, 35519L, 35525L),
            fillInBlankDistractors = listOf("eloquence", "altruism", "generosity", "notoriety", "hospitality", "punctuality", "diligence", "sincerity", "craftsmanship", "modesty", "ingenuity", "intuition", "versatility", "frugality", "virtuosity")),

        // ── health_pharmacology (5) ───────────────────────────────────────────

        WordEntity(id = 35516, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "fascia", transliteration = "[ˈfæʃə]", translation = "фасция (оболочка мышц)",
            definition = "A thin, tough sheet that wraps around muscles and organs.",
            definitionNative = "Тонкая прочная плёнка, в которую, как в чулок, одеты мускулы и органы.",
            example = "Each muscle is wrapped in fascia, a thin but tough layer of tissue.",
            exampleNative = "Каждая мышца обёрнута в fascia — тонкий, но прочный слой ткани.",
            pos = "noun", semanticGroup = "physiology_anatomy",
            fillInBlankDistractors = listOf("leptin", "lactate", "chlorophyll", "starch", "sediment", "resin", "plumage", "foliage", "stucco", "varnish", "glycogen", "brine", "saliva", "bone marrow", "enamel")),

        WordEntity(id = 35517, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "polyphenol", transliteration = "[ˌpɑliˈfinɔl]", translation = "полифенол (растительное соединение)",
            definition = "A natural plant substance, common in tea, berries, cocoa and red wine.",
            definitionNative = "Природное вещество, которое даёт терпкость чаю, какао и красному вину.",
            example = "Green tea tastes slightly bitter because of a polyphenol in its leaves.",
            exampleNative = "Зелёный чай слегка горчит из-за того, что в его листьях есть polyphenol.",
            pos = "noun", semanticGroup = "physiology_substances",
            fillInBlankDistractors = listOf("femur", "vaccine", "neutron", "gallbladder", "ligament", "vertebrate", "crustacean", "mollusk", "pancreas", "larynx", "meniscus", "tendon", "pollinator", "microclimate", "scalpel")),

        WordEntity(id = 35518, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "lethargic", transliteration = "[ləˈθɑrʤɪk]", translation = "вялый, заторможенный",
            definition = "Having no energy and moving or reacting slowly.",
            definitionNative = "Без сил, будто батарейка села: еле двигается и медленно соображает.",
            example = "After a huge lunch, I felt too lethargic to get off the couch.",
            exampleNative = "После огромного обеда я чувствовал себя слишком lethargic, чтобы встать с дивана.",
            pos = "adjective", semanticGroup = "physiology_conditions",
            quizConflicts = listOf(35512L, 35515L, 35524L),
            fillInBlankDistractors = listOf("exuberant", "vigorous", "articulate", "eloquent", "conscientious", "judicious", "affluent", "ambitious", "victorious", "hospitable", "punctual", "vigilant", "altruistic", "knowledgeable", "observant")),

        WordEntity(id = 35519, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "metabolic syndrome", transliteration = "[ˌmɛtəˈbɑlɪk ˈsɪnˌdroʊm]", translation = "метаболический синдром",
            definition = "Too much belly fat along with high blood sugar and pressure.",
            definitionNative = "Опасный набор: жир на животе, высокие сахар и давление — прямой путь к диабету.",
            example = "His big belly and high blood sugar were early signs of metabolic syndrome.",
            exampleNative = "Большой живот и высокий сахар в крови были у него ранними признаками metabolic syndrome.",
            pos = "noun", semanticGroup = "physiology_conditions",
            quizConflicts = listOf(35515L, 35520L),
            fillInBlankDistractors = listOf("tendinitis", "laryngitis", "claustrophobia", "cleft palate", "glaucoma", "pronation", "frostbite", "sarcopenia", "insomnia", "tonsillitis", "alopecia", "narcolepsy", "hypothermia", "dyslexia", "pneumonia")),

        WordEntity(id = 35520, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "oxidative stress", transliteration = "[ˈɑksɪˌdeɪtɪv ˈstrɛs]", translation = "окислительный стресс",
            definition = "Harm done to cells when unstable molecules build up in the body.",
            definitionNative = "Перегрузка клеток: активные молекулы портят их быстрее, чем идёт починка.",
            example = "Smoking causes oxidative stress, which damages cells and speeds up aging.",
            exampleNative = "Курение вызывает oxidative stress, который повреждает клетки и ускоряет старение.",
            pos = "noun", semanticGroup = "physiology_conditions",
            quizConflicts = listOf(35510L, 35519L),
            fillInBlankDistractors = listOf("soil erosion", "peer pressure", "stage fright", "absenteeism", "claustrophobia", "insolvency", "pollination", "gentrification", "monotony", "precipitation", "seasickness", "nepotism", "favoritism", "inflation", "nostalgia")),

        // ── health_clinical (5) ───────────────────────────────────────────────

        WordEntity(id = 35521, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "exertion", transliteration = "[ɪgˈzɜrʃən]", translation = "физическое напряжение, нагрузка",
            definition = "Great effort by the body that makes you sweat and breathe hard.",
            definitionNative = "Большое усилие, от которого потеешь и сбивается дыхание.",
            example = "She was sweating from the exertion of shoveling deep snow.",
            exampleNative = "Она вспотела от exertion, разгребая глубокий снег.",
            pos = "noun", semanticGroup = "physiology_training",
            fillInBlankDistractors = listOf("serenity", "tranquility", "simplicity", "anonymity", "eligibility", "seniority", "hospitality", "authenticity", "ingenuity", "longevity", "elegance", "legality", "frugality", "coziness", "ventilation")),

        WordEntity(id = 35522, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "pituitary", transliteration = "[pəˈtuəˌtɛri]", translation = "гипофиз",
            definition = "A tiny gland at the base of the brain that directs the body's other glands.",
            definitionNative = "Крошечная железа у основания мозга, которая командует остальными железами.",
            example = "The pituitary is only as big as a pea, yet it controls other glands.",
            exampleNative = "Хотя pituitary размером всего с горошину, он управляет другими железами.",
            pos = "noun", semanticGroup = "physiology_anatomy",
            quizConflicts = listOf(35501L),
            fillInBlankDistractors = listOf("larynx", "gallbladder", "spleen", "pharynx", "trachea", "rotator cuff", "meniscus", "cartilage", "palate", "fascia", "bone marrow", "eardrum", "kneecap", "cornea", "tendon")),

        WordEntity(id = 35523, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "glycemic", transliteration = "[glaɪˈsimɪk]", translation = "гликемический (о сахаре в крови)",
            definition = "Connected with blood sugar and how food changes it.",
            definitionNative = "Связанный с уровнем глюкозы и с тем, как его меняет еда.",
            example = "White bread has a high glycemic index, so it raises blood sugar quickly.",
            exampleNative = "У белого хлеба высокий glycemic индекс, поэтому он быстро поднимает сахар в крови.",
            pos = "adjective", semanticGroup = "physiology_processes",
            quizConflicts = listOf(35512L),
            fillInBlankDistractors = listOf("barometric", "seismic", "nautical", "tectonic", "magnetic", "fiscal", "monetary", "procedural", "linguistic", "bilingual", "plyometric", "rhetorical", "neoclassical", "genealogical", "geothermal")),

        WordEntity(id = 35524, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "sedentary", transliteration = "[ˈsɛdənˌtɛri]", translation = "сидячий, малоподвижный",
            definition = "Spent mostly in a chair, with very little exercise.",
            definitionNative = "Такой, при котором человек почти весь день проводит на стуле.",
            example = "Driving a cab is sedentary work, so he goes to the gym every evening.",
            exampleNative = "Водить такси — sedentary работа, поэтому каждый вечер он ходит в спортзал.",
            pos = "adjective", semanticGroup = "physiology_lifestyle",
            quizConflicts = listOf(35518L),
            fillInBlankDistractors = listOf("nautical", "agricultural", "aquatic", "literary", "cinematic", "culinary", "scholarly", "archaeological", "editorial", "maternal", "surgical", "geological", "monastic", "ornamental", "plyometric")),

        WordEntity(id = 35525, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "longevity", transliteration = "[lɔnˈʤɛvəti]", translation = "долголетие",
            definition = "The fact of living to a very old age.",
            definitionNative = "Жизнь до глубокой старости, когда и девяносто не предел.",
            example = "Good sleep, daily walks and close friends are the keys to longevity.",
            exampleNative = "Хороший сон, ежедневные прогулки и близкие друзья — залог longevity.",
            pos = "noun", semanticGroup = "physiology_lifestyle",
            quizConflicts = listOf(35503L, 35504L, 35515L),
            fillInBlankDistractors = listOf("bankruptcy", "insomnia", "hypertension", "sarcopenia", "deforestation", "gentrification", "absenteeism", "claustrophobia", "pollution", "hypocrisy", "malnutrition", "erosion", "extinction", "insolvency", "lethargy")),
    )
}
