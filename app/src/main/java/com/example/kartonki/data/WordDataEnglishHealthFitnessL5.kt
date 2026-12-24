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
            description = "Уровень носителя: эндокринология, физиология, патология, фармакология, клиника",
            topic = "Здоровье и фитнес", level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── health_endocrine (5) ──────────────────────────────────────────────

        WordEntity(id = 35501, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "cortisol", transliteration = "[ˈkɔːrtɪsɒl]", translation = "кортизол (гормон стресса)",
            definition = "A stress hormone the adrenal glands release to mobilise energy under pressure.",
            definitionNative = "Вещество, которое надпочечники выделяют в трудный момент, чтобы дать телу энергию.",
            example = "Known as the stress hormone, cortisol is released by the adrenal glands.",
            exampleNative = "Известный как гормон стресса, cortisol выделяется надпочечниками.",
            pos = "noun", semanticGroup = "health_endocrine", fillInBlankExclusions = listOf(35502L, 35503L, 35504L, 35505L),
            fillInBlankDistractors = listOf("insulin", "leptin", "melatonin", "oestrogen", "testosterone", "ghrelin", "serotonin", "histamine", "calcium", "haemoglobin", "collagen", "glucose", "cholesterol", "keratin", "saliva", "bile", "plasma", "vitamin D"),
            quizConflicts = listOf(35505L, 35503L)),

        WordEntity(id = 35502, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "insulin sensitivity", transliteration = "[ˈɪnsjəlɪn ˌsensəˈtɪvəti]", translation = "чувствительность к инсулину",
            definition = "The body's ability to respond well to the hormone that lowers blood sugar.",
            definitionNative = "Способность клеток хорошо откликаться на гормон, который снижает сахар в крови.",
            example = "With good insulin sensitivity, cells absorb sugar from the blood easily after a meal.",
            exampleNative = "При хорошей insulin sensitivity клетки легко усваивают сахар из крови после еды.",
            pos = "noun", semanticGroup = "health_endocrine", fillInBlankExclusions = listOf(35501L, 35503L, 35504L, 35505L, 35507L, 35508L),
            quizConflicts = listOf(35514L),
            fillInBlankDistractors = listOf("lung capacity", "bone density", "pain tolerance", "bladder control", "joint mobility", "skin elasticity", "colour vision", "night vision", "eyesight", "posture", "dental hygiene", "balance", "hearing", "hand-eye coordination", "grip strength", "sun protection", "time management")),

        WordEntity(id = 35503, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "thyroid hormone", transliteration = "[ˈθaɪrɔɪd ˈhɔːrmoʊn]", translation = "гормон щитовидной железы (тиреоидный)",
            definition = "A neck-gland chemical that sets how fast every cell burns its fuel.",
            definitionNative = "Вещество, которое вырабатывается в шее и задаёт, как быстро клетки тратят энергию.",
            example = "The butterfly-shaped gland in the neck makes thyroid hormone, which controls metabolism.",
            exampleNative = "Расположенная в шее железа в форме бабочки вырабатывает thyroid hormone, который управляет обменом веществ.",
            pos = "noun", semanticGroup = "health_endocrine", fillInBlankExclusions = listOf(35501L, 35502L, 35504L, 35505L),
            fillInBlankDistractors = listOf("growth hormone", "insulin", "melatonin", "oestrogen", "testosterone", "leptin", "adrenaline", "stomach acid", "bone marrow", "breast milk", "spinal fluid", "digestive juice", "ear wax", "blood plasma", "vitamin C", "nasal mucus", "bile", "sweat"),
            quizConflicts = listOf(35505L, 35507L, 35501L)),

        WordEntity(id = 35504, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "adrenal fatigue", transliteration = "[əˈdriːnəl fəˈtiːɡ]", translation = "усталость надпочечников",
            definition = "An unproven label for constant tiredness, blamed on overworked stress glands.",
            definitionNative = "Спорный ярлык для вечного упадка сил: медицина такого диагноза не признаёт.",
            example = "Despite its popularity online, adrenal fatigue isn't recognised by doctors as a real diagnosis.",
            exampleNative = "Несмотря на популярность в интернете, adrenal fatigue врачи не признают настоящим диагнозом.",
            pos = "noun", semanticGroup = "health_endocrine", fillInBlankExclusions = listOf(35501L, 35502L, 35503L, 35505L, 35511L),
            fillInBlankDistractors = listOf("anaemia", "diabetes", "asthma", "epilepsy", "osteoporosis", "arthritis", "pneumonia", "appendicitis", "malaria", "tuberculosis", "hepatitis", "bronchitis", "cholera", "tetanus", "rabies", "meningitis", "leukaemia"),
            quizConflicts = listOf(35515L)),

        WordEntity(id = 35505, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "leptin", transliteration = "[ˈleptɪn]", translation = "лептин (гормон сытости)",
            definition = "A hormone from fat cells that tells the brain the body has enough energy stored.",
            definitionNative = "Сигнальное вещество из жировых клеток: сообщает мозгу, что запасов энергии хватает.",
            example = "Fat cells release leptin, a hormone that tells the brain to reduce hunger.",
            exampleNative = "Жировые клетки выделяют leptin — гормон, который велит мозгу уменьшить чувство голода.",
            pos = "noun", semanticGroup = "health_endocrine", fillInBlankExclusions = listOf(35501L, 35502L, 35503L, 35504L),
            fillInBlankDistractors = listOf("ghrelin", "cortisol", "adrenaline", "melatonin", "testosterone", "oxytocin", "growth hormone", "thyroxine", "progesterone", "prolactin", "aldosterone", "calcitonin", "noradrenaline", "parathyroid hormone", "haemoglobin", "collagen", "keratin"),
            quizConflicts = listOf(35501L, 35503L)),

        // ── health_physiology (5) ─────────────────────────────────────────────

        WordEntity(id = 35506, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "homeostasis", transliteration = "[ˌhoʊmiəˈsteɪsɪs]", translation = "гомеостаз (внутреннее равновесие)",
            definition = "The way the body keeps its temperature, salt and sugar levels nearly constant.",
            definitionNative = "Способность тела сохранять температуру, соль и сахар почти неизменными.",
            example = "Sweating and shivering help the body maintain homeostasis by keeping its temperature stable.",
            exampleNative = "Потоотделение и дрожь помогают телу поддерживать homeostasis, сохраняя стабильную температуру.",
            pos = "noun", semanticGroup = "health_physiology", fillInBlankExclusions = listOf(35507L, 35508L, 35509L, 35510L),
            quizConflicts = listOf(35509L),
            fillInBlankDistractors = listOf("muscle mass", "fertility", "flexibility", "eyesight", "appetite", "good posture", "eye contact", "hygiene", "silence", "discipline", "secrecy", "independence", "sobriety", "popularity", "friendship")),

        WordEntity(id = 35507, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "mitochondrial function", transliteration = "[ˌmaɪtəˈkɒndriəl ˈfʌŋkʃən]", translation = "функция митохондрий",
            definition = "The work of the tiny power stations inside each cell that turn food into usable energy.",
            definitionNative = "Работа крошечных энергостанций клетки: они превращают еду в энергию.",
            example = "Muscles tire quickly when poor mitochondrial function stops cells turning food into energy.",
            exampleNative = "Мышцы быстро устают, когда слабая mitochondrial function мешает клеткам превращать пищу в энергию.",
            pos = "noun", semanticGroup = "health_physiology", fillInBlankExclusions = listOf(35502L, 35506L, 35508L, 35509L, 35510L),
            fillInBlankDistractors = listOf("bladder control", "bone density", "joint mobility", "colour vision", "night vision", "hand-eye coordination", "dental hygiene", "eyesight", "hearing", "handwriting", "table manners", "skin tone", "time management", "personal hygiene", "foot support", "hair growth", "spelling"),
            quizConflicts = listOf(35513L, 35509L, 35503L)),

        WordEntity(id = 35508, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "neuroplasticity", transliteration = "[ˌnʊəroʊplæˈstɪsəti]", translation = "нейропластичность",
            definition = "The brain's lifelong knack of rewiring itself when learning a new skill.",
            definitionNative = "Пожизненная способность мозга перестраиваться при освоении нового навыка.",
            example = "Thanks to neuroplasticity, the brain can form new connections and relearn skills after a stroke.",
            exampleNative = "Благодаря neuroplasticity мозг может создавать новые связи и заново осваивать навыки после инсульта.",
            pos = "noun", semanticGroup = "health_physiology", fillInBlankExclusions = listOf(35506L, 35507L, 35509L, 35510L),
            fillInBlankDistractors = listOf("digestion", "immunity", "blood clotting", "fertility", "heredity", "inflammation", "peripheral vision", "photosynthesis", "gravity", "colour vision", "evaporation", "natural selection", "condensation", "bone density", "magnetism", "dehydration", "osmosis")),

        WordEntity(id = 35509, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "autophagy", transliteration = "[ɔːˈtɒfəʤi]", translation = "аутофагия (самоочищение клеток)",
            definition = "The cell's housekeeping process of digesting its own worn-out parts to recycle them.",
            definitionNative = "Процесс на микроуровне: тело переваривает свои изношенные детали и использует их снова.",
            example = "Through autophagy, a cell breaks down its own damaged parts and recycles them.",
            exampleNative = "С помощью autophagy клетка расщепляет собственные повреждённые части и использует их повторно.",
            pos = "noun", semanticGroup = "health_physiology", fillInBlankExclusions = listOf(35502L, 35506L, 35507L, 35508L, 35510L),
            fillInBlankDistractors = listOf("cell division", "mutation", "fertilisation", "osmosis", "diffusion", "secretion", "photosynthesis", "evaporation", "pollination", "vaccination", "infection", "breathing", "hibernation", "blood clotting", "reproduction", "condensation", "hydration"),
            quizConflicts = listOf(35506L, 35507L)),

        WordEntity(id = 35510, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "telomere", transliteration = "[ˈtiːləˌmɪr]", translation = "теломера (концевой участок ДНК)",
            definition = "A protective cap at the end of a chromosome that gets shorter each time a cell divides.",
            definitionNative = "Защитный колпачок на краю хромосомы: с каждым делением клетки он всё короче.",
            example = "Each time a cell divides, the telomere at the tip of a chromosome gets shorter.",
            exampleNative = "Каждый раз, когда клетка делится, telomere на кончике хромосомы становится короче.",
            pos = "noun", semanticGroup = "health_physiology", fillInBlankExclusions = listOf(35506L, 35507L, 35508L, 35509L),
            fillInBlankDistractors = listOf("nucleus", "membrane", "neuron", "ribosome", "mitochondrion", "antibody", "synapse", "enzyme", "artery", "tendon", "hormone", "virus", "vertebra", "capillary", "bacterium", "ligament", "follicle", "gland"),
            quizConflicts = listOf(35525L)),

        // ── health_pathology (5) ──────────────────────────────────────────────

        WordEntity(id = 35511, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "chronic inflammation", transliteration = "[ˈkrɒnɪk ˌɪnfləˈmeɪʃən]", translation = "хроническое воспаление",
            definition = "A slow, low-grade fire in the tissues that quietly damages organs over years.",
            definitionNative = "Медленный тлеющий процесс в тканях, тихо разрушающий органы годами.",
            example = "Rheumatoid arthritis causes chronic inflammation, leaving joints swollen and painful for years.",
            exampleNative = "Ревматоидный артрит вызывает chronic inflammation, из-за которого суставы годами остаются опухшими и болят.",
            pos = "noun", semanticGroup = "health_pathology", fillInBlankExclusions = listOf(35512L, 35513L, 35514L, 35515L),
            fillInBlankDistractors = listOf("hearing loss", "memory loss", "high cholesterol", "blood loss", "lung cancer", "hay fever", "heartburn", "tooth decay", "hair loss", "food poisoning", "colour blindness", "morning sickness", "motion sickness", "stage fright", "sunburn", "jet lag", "tunnel vision", "chickenpox"),
            quizConflicts = listOf(35512L, 35513L, 35514L)),

        WordEntity(id = 35512, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "autoimmune disease", transliteration = "[ˌɔːtoʊɪˈmjuːn dɪˈziːz]", translation = "аутоиммунное заболевание",
            definition = "A disorder where the defence cells mistake the body's own tissues for invaders.",
            definitionNative = "Расстройство, при котором защитные клетки принимают свои ткани за чужаков.",
            example = "With any autoimmune disease, the body's defences attack its own healthy tissue by mistake.",
            exampleNative = "При любом autoimmune disease защитные силы организма по ошибке атакуют его же здоровые ткани.",
            pos = "noun", semanticGroup = "health_pathology", fillInBlankExclusions = listOf(35513L),
            fillInBlankDistractors = listOf("viral infection", "bacterial infection", "fungal infection", "vitamin deficiency", "sleep disorder", "eating disorder", "broken bone", "eye infection", "sports injury", "stomach bug", "heart attack", "common cold", "skin burn", "ear infection", "insect bite", "muscle cramp", "blood clot"),
            quizConflicts = listOf(35514L, 35511L)),

        WordEntity(id = 35513, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "oxidative stress", transliteration = "[ˈɒksɪdeɪtɪv stres]", translation = "окислительный стресс",
            definition = "Chemical wear and tear caused by unstable molecules that damage cell membranes and DNA.",
            definitionNative = "Химический износ, когда нестабильные молекулы повреждают мембраны клеток и ДНК.",
            example = "Too many free radicals cause oxidative stress, which damages DNA and cell membranes.",
            exampleNative = "Избыток свободных радикалов вызывает oxidative stress, который повреждает ДНК и мембраны клеток.",
            pos = "noun", semanticGroup = "health_pathology", fillInBlankExclusions = listOf(35511L, 35512L, 35514L, 35515L),
            fillInBlankDistractors = listOf("emotional stress", "exam stress", "financial stress", "work stress", "mental fatigue", "eye strain", "peer pressure", "muscle growth", "hair growth", "food poisoning", "jet lag", "stage fright", "traffic noise", "tooth decay", "sleep loss", "back pain", "hearing loss"),
            quizConflicts = listOf(35507L, 35511L)),

        WordEntity(id = 35514, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "metabolic syndrome", transliteration = "[ˌmetəˈbɒlɪk ˈsɪndroʊm]", translation = "метаболический синдром",
            definition = "A cluster of belly fat, high sugar and high pressure that warns of heart trouble.",
            definitionNative = "Сочетание жира на животе, высокого сахара и давления, предвещающее болезни сердца.",
            example = "High blood pressure, raised blood sugar and a large waist together suggest metabolic syndrome.",
            exampleNative = "Высокое давление, повышенный сахар в крови и большая талия вместе указывают на metabolic syndrome.",
            pos = "noun", semanticGroup = "health_pathology", fillInBlankExclusions = listOf(35511L, 35512L, 35513L, 35515L),
            fillInBlankDistractors = listOf("Down's syndrome", "carpal tunnel syndrome", "irritable bowel syndrome", "restless legs syndrome", "iron deficiency", "malnutrition", "osteoporosis", "food poisoning", "appendicitis", "whiplash", "hay fever", "tennis elbow", "lung cancer", "tonsillitis", "hearing loss", "colour blindness", "chickenpox", "seasickness"),
            quizConflicts = listOf(35512L, 35502L, 35511L)),

        WordEntity(id = 35515, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sarcopenia", transliteration = "[ˌsɑːrkoʊˈpiːniə]", translation = "саркопения (возрастная потеря мышц)",
            definition = "A gradual loss of muscle and strength as people grow old.",
            definitionNative = "Постепенное ослабление тела у пожилых: мускулы тают, и силы уходят.",
            example = "Weight training helps older people fight sarcopenia, the loss of muscle with age.",
            exampleNative = "Силовые тренировки помогают пожилым людям бороться с sarcopenia — потерей мышц с возрастом.",
            pos = "noun", semanticGroup = "health_pathology", fillInBlankExclusions = listOf(35511L, 35512L, 35513L, 35514L),
            fillInBlankDistractors = listOf("osteoporosis", "arthritis", "dementia", "glaucoma", "anaemia", "obesity", "gout", "deafness", "hair loss", "insomnia", "loneliness", "asthma", "baldness", "tooth decay", "high cholesterol", "hay fever", "tinnitus"),
            quizConflicts = listOf(35504L)),

        // ── health_pharmacology (5) ───────────────────────────────────────────

        WordEntity(id = 35516, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "pharmacokinetics", transliteration = "[ˌfɑːrməkoʊkɪˈnetɪks]", translation = "фармакокинетика",
            definition = "The study of how a drug moves through the body — entry, spread, breakdown and exit.",
            definitionNative = "Наука о пути лекарства в теле: всасывание, распределение, расщепление и выведение.",
            example = "In pharmacokinetics, students learn how the body absorbs, breaks down and removes a drug.",
            exampleNative = "На pharmacokinetics студенты изучают, как организм всасывает, расщепляет и выводит лекарство.",
            pos = "noun", semanticGroup = "health_pharmacology", fillInBlankExclusions = listOf(35517L, 35518L, 35519L, 35520L),
            fillInBlankDistractors = listOf("genetics", "radiology", "cardiology", "dermatology", "epidemiology", "virology", "anatomy", "astronomy", "optics", "linguistics", "botany", "geology", "psychiatry", "dentistry", "surgery", "ethics", "ophthalmology"),
            quizConflicts = listOf(35517L, 35518L)),

        WordEntity(id = 35517, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bioavailability", transliteration = "[ˌbaɪoʊəˌveɪləˈbɪləti]", translation = "биодоступность",
            definition = "The share of a drug or nutrient that actually reaches the bloodstream.",
            definitionNative = "Доля лекарства или питательного вещества, которая действительно попадает в кровь.",
            example = "A drug injected into a vein has full bioavailability: all of it reaches the bloodstream.",
            exampleNative = "У лекарства, введённого в вену, полная bioavailability: оно целиком попадает в кровоток.",
            pos = "noun", semanticGroup = "health_pharmacology", fillInBlankExclusions = listOf(35516L, 35518L, 35519L, 35520L),
            fillInBlankDistractors = listOf("immunity", "fertility", "acidity", "density", "viscosity", "elasticity", "conductivity", "flexibility", "visibility", "transparency", "maturity", "citizenship", "independence", "employment", "membership", "buoyancy", "mobility"),
            quizConflicts = listOf(35516L)),

        WordEntity(id = 35518, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "drug interaction", transliteration = "[drʌɡ ˌɪntərˈækʃən]", translation = "лекарственное взаимодействие",
            definition = "An effect in which one medicine changes how another works inside the body.",
            definitionNative = "Эффект, при котором один препарат усиливает или ослабляет другой.",
            example = "Taking these two medicines together can cause a dangerous drug interaction.",
            exampleNative = "Приём этих двух лекарств вместе может вызвать опасное drug interaction.",
            pos = "noun", semanticGroup = "health_pharmacology", fillInBlankExclusions = listOf(35516L, 35517L, 35519L, 35520L),
            fillInBlankDistractors = listOf("head injury", "sports injury", "bone fracture", "muscle tear", "snake bite", "tick bite", "broken bone", "dog bite", "power cut", "traffic jam", "forest fire", "gas leak", "landslide", "snowstorm", "oil spill", "short circuit", "flood"),
            quizConflicts = listOf(35516L, 35519L)),

        WordEntity(id = 35519, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "contraindication", transliteration = "[ˌkɒntrəˌɪndɪˈkeɪʃən]", translation = "противопоказание",
            definition = "A specific reason a treatment must not be given to a particular patient.",
            definitionNative = "Причина, по которой лечение нельзя назначать этому пациенту, — например, аллергия.",
            example = "A severe penicillin allergy is a clear contraindication for this antibiotic.",
            exampleNative = "Сильная аллергия на пенициллин — явное contraindication к приёму этого антибиотика.",
            pos = "noun", semanticGroup = "health_pharmacology", fillInBlankExclusions = listOf(35516L, 35517L, 35518L, 35520L),
            fillInBlankDistractors = listOf("prescription", "remedy", "cure", "dosage", "substitute", "recommendation", "treatment", "requirement", "replacement", "benefit", "vaccine", "trademark", "painkiller", "recipe", "placebo", "ingredient", "advertisement"),
            quizConflicts = listOf(35518L)),

        WordEntity(id = 35520, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "off-label use", transliteration = "[ˌɔːf ˈleɪbəl juːs]", translation = "применение препарата вне инструкции (офф-лейбл)",
            definition = "Prescribing a medicine for a problem not listed on its official paperwork.",
            definitionNative = "Назначение лекарства от болезни, которой нет в его официальных показаниях.",
            example = "Prescribing a drug for an illness that isn't on its approved list is called off-label use.",
            exampleNative = "Назначение препарата от болезни, которой нет в списке его одобренных показаний, называют off-label use.",
            pos = "noun", semanticGroup = "health_pharmacology", fillInBlankExclusions = listOf(35516L, 35517L, 35518L, 35519L),
            fillInBlankDistractors = listOf("self-medication", "herbal medicine", "gene therapy", "preventive care", "palliative care", "drug testing", "drug addiction", "plastic surgery", "first aid", "health insurance", "blood donation", "intensive care", "physical therapy", "family planning", "mass vaccination", "home delivery", "food poisoning")),

        // ── health_clinical (5) ───────────────────────────────────────────────

        WordEntity(id = 35521, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "randomized controlled trial", transliteration = "[ˈrændəmaɪzd kənˈtroʊld ˈtraɪəl]", translation = "рандомизированное контролируемое исследование",
            definition = "A gold-standard study where chance decides who gets the new drug or a dummy.",
            definitionNative = "Проверка лечения, в которой случай решает, кто получит лекарство, а кто — пустышку.",
            example = "In a randomized controlled trial, chance decides which patients get the new drug.",
            exampleNative = "В randomized controlled trial случай решает, каким пациентам достанется новое лекарство.",
            pos = "noun", semanticGroup = "health_clinical", fillInBlankExclusions = listOf(35522L, 35523L, 35524L, 35525L),
            fillInBlankDistractors = listOf("case study", "phone survey", "blood test", "physical examination", "medical check-up", "heart transplant", "job interview", "written exam", "weight-loss class", "fire drill", "court hearing", "police investigation", "staff meeting", "public lecture", "laboratory tour", "press conference"),
            quizConflicts = listOf(35523L, 35524L)),

        WordEntity(id = 35522, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "placebo effect", transliteration = "[pləˈsiːboʊ ɪˈfekt]", translation = "эффект плацебо",
            definition = "A real bodily improvement caused by belief in a fake or empty treatment.",
            definitionNative = "Настоящее улучшение самочувствия от веры в лечение, хотя таблетка — пустышка.",
            example = "The sugar pills eased her pain, which was simply the placebo effect.",
            exampleNative = "Сахарные таблетки облегчили ей боль — это был просто placebo effect.",
            pos = "noun", semanticGroup = "health_clinical", fillInBlankExclusions = listOf(35521L, 35523L, 35524L, 35525L),
            fillInBlankDistractors = listOf("halo effect", "domino effect", "butterfly effect", "ripple effect", "snowball effect", "greenhouse effect", "Doppler effect", "law of gravity", "main ingredient", "final diagnosis", "sound effect", "weather forecast", "waiting list", "common cold", "second opinion", "immune system", "recovery room")),

        WordEntity(id = 35523, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "evidence-based practice", transliteration = "[ˈevɪdəns beɪst ˈpræktɪs]", translation = "доказательная практика",
            definition = "Treating patients using only methods proven by careful published research.",
            definitionNative = "Лечение только теми методами, пользу которых подтвердила наука.",
            example = "Nurses trained in evidence-based practice choose treatments that solid research has shown to work.",
            exampleNative = "Медсёстры, обученные evidence-based practice, выбирают лечение, эффективность которого показали надёжные исследования.",
            pos = "noun", semanticGroup = "health_clinical", fillInBlankExclusions = listOf(35521L, 35522L, 35524L, 35525L),
            fillInBlankDistractors = listOf("folk medicine", "faith healing", "traditional healing", "food hygiene", "hand hygiene", "crowd control", "public speaking", "flower arranging", "self-defence", "customer service", "fortune-telling", "conflict resolution", "data entry", "time management", "foreign languages", "ballroom dancing"),
            quizConflicts = listOf(35521L)),

        WordEntity(id = 35524, setId = 355, languagePair = "en-ru", rarity = "EPIC",
            original = "longitudinal study", transliteration = "[ˌlɒnʤəˈtjuːdənəl ˈstʌdi]", translation = "лонгитюдное исследование",
            definition = "A research project that follows the same people for many years to watch changes.",
            definitionNative = "Многолетнее наблюдение учёных за одними и теми же людьми.",
            example = "The longitudinal study followed the same group of children for thirty years.",
            exampleNative = "В ходе longitudinal study учёные тридцать лет наблюдали за одной и той же группой детей.",
            pos = "noun", semanticGroup = "health_clinical", fillInBlankExclusions = listOf(35521L, 35522L, 35523L, 35525L),
            fillInBlankDistractors = listOf("cross-sectional survey", "opinion poll", "literature review", "case report", "clinical interview", "blood test", "school trip", "job interview", "medical check-up", "exit poll", "eye test", "one-day workshop", "weather forecast", "book review", "guided tour", "fire drill", "spelling test"),
            quizConflicts = listOf(35521L)),

        WordEntity(id = 35525, setId = 355, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "biomarker", transliteration = "[ˈbaɪoʊˌmɑːrkər]", translation = "биомаркер",
            definition = "A measurable signal in blood or tissue that reflects a disease or its course.",
            definitionNative = "Измеримый сигнал в крови или ткани, отражающий болезнь или её течение.",
            example = "High blood sugar is a biomarker that can reveal diabetes before any symptoms appear.",
            exampleNative = "Высокий сахар в крови — это biomarker, который может выдать диабет ещё до появления симптомов.",
            pos = "noun", semanticGroup = "health_clinical", fillInBlankExclusions = listOf(35521L, 35522L, 35523L, 35524L),
            fillInBlankDistractors = listOf("hormone", "vitamin", "virus", "bacterium", "tumour", "vaccine", "treatment", "cure", "painkiller", "surgeon", "bandage", "placebo", "vein", "muscle", "transplant", "sedative", "microscope"),
            quizConflicts = listOf(35510L)),
    )
}
