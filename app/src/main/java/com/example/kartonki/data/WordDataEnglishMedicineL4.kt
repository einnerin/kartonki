package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Медицина (level 4, профессиональный).
 *
 * Set 322: «Медицина» — клиническая терминология, как звучит на врачебной
 * пятиминутке: диагностические методы, патология, клинические признаки,
 * неотложные состояния и фармакологические понятия (L4 / RARE+EPIC).
 *
 * Распределение редкости: 15 EPIC + 10 RARE — два смежных уровня шкалы,
 * EPIC преобладает (узкоспециальная клиническая лексика).
 *
 * Дополняет уже существующие сеты темы «Медицина»:
 *   - Set 282 (WordDataEnglishBatch12.kt)   — L1 COMMON/UNCOMMON, ощущения и тело
 *                                             (sneeze, dizzy, sore, faint, twitch).
 *   - Set 254 (WordDataEnglishBatch4.kt)    — L2 COMMON/UNCOMMON, первая помощь
 *                                             (first aid, stretcher, plaster, CPR).
 *   - Set 212 (WordDataEnglishExpanded.kt)  — L3 UNCOMMON/RARE, общая медицина
 *                                             (diagnosis, abscess, fracture, tumour).
 *
 * Слова setId=322 не пересекаются ни с одним из перечисленных сетов
 * (проверено grep по всей директории data/).
 *
 * SemanticGroups (5 × 5):
 *   medicine_diagnosis        — anamnesis, auscultation, palpation, biopsy, prognosis
 *   medicine_pathology        — pathology, etiology, lesion, neoplasm, atrophy
 *   medicine_symptoms         — syncope, dyspnea, edema, effusion, hypoxia
 *   medicine_pathophysiology  — sepsis, ischemia, embolism, hematoma, malignant
 *   medicine_clinical         — anaesthesia, palliative, prophylactic, contraindication, comorbidity
 *
 * Word IDs: 32201..32225 (setId × 100 + position).
 */
object WordDataEnglishMedicineL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 322, name = "Медицина",
            description = "Язык медицинских статей: гипертония, отёк, очаг поражения, прогноз, ремиссия",
            languagePair = "en-ru",
            topic = "Медицина", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ── medicine_diagnosis (5) ────────────────────────────────────────

        WordEntity(id = 32201, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "hypertension", transliteration = "[ˌhaɪpərˈtɛnʃən]", translation = "гипертония, повышенное давление",
            definition = "Blood pressure that stays too high for a long time.",
            definitionNative = "Когда тонометр день за днём показывает слишком большие цифры.",
            example = "Blood pressure of 170 over 100 is a clear sign of hypertension.",
            exampleNative = "Давление 170 на 100 — явный признак hypertension.",
            pos = "noun", semanticGroup = "clinical_circulation",
            quizConflicts = listOf(32214L, 32215L),
            fillInBlankDistractors = listOf("malnutrition", "dehydration", "tuberculosis", "arthritis", "laryngitis", "frostbite", "tendinitis", "malaria", "paralysis", "hypothermia", "jaundice", "dyslexia", "scurvy", "leprosy", "insomnia")),

        WordEntity(id = 32202, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "palpation", transliteration = "[pælˈpeɪʃən]", translation = "пальпация",
            definition = "Examining a patient by pressing and feeling the body with the hands.",
            definitionNative = "Когда врач мнёт вам живот или шею пальцами и спрашивает: «Здесь болит?»",
            example = "Through gentle palpation, the doctor's fingers found a small lump in her neck.",
            exampleNative = "При осторожной palpation пальцы врача нащупали у неё на шее небольшое уплотнение.",
            pos = "noun", semanticGroup = "clinical_assessment",
            fillInBlankDistractors = listOf("auscultation", "resuscitation", "ventilation", "convalescence", "electrolysis", "distillation", "litigation", "arbitration", "pollination", "diction", "anesthesia", "chemotherapy", "hypnosis", "vaccination", "transfusion")),

        WordEntity(id = 32203, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "prognosis", transliteration = "[prɑgˈnoʊsɪs]", translation = "прогноз (исхода болезни)",
            definition = "A doctor's opinion on how an illness will probably develop and end.",
            definitionNative = "Чего врач ждёт дальше: поправится ли пациент, как скоро и с какими последствиями.",
            example = "The doctor's prognosis was good: a full recovery within a month.",
            exampleNative = "Prognosis врача был хорошим: полное выздоровление в течение месяца.",
            pos = "noun", semanticGroup = "clinical_assessment",
            quizConflicts = listOf(32204L, 32222L),
            fillInBlankDistractors = listOf("stethoscope", "syringe", "scalpel", "alibi", "posture", "complexion", "silhouette", "pension", "jurisdiction", "diction", "metabolism", "handwriting", "superstition", "subscription", "receptionist")),

        WordEntity(id = 32204, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "etiology", transliteration = "[ˌitiˈɑləʤi]", translation = "этиология (причина болезни)",
            definition = "The cause, or set of causes, behind a disease.",
            definitionNative = "То, из-за чего возникает недуг: например, вирус, наследственность или образ жизни.",
            example = "Nobody knows what triggers this disease, so its etiology remains a mystery.",
            exampleNative = "Никто не знает, что вызывает эту болезнь, поэтому её etiology остаётся загадкой.",
            pos = "noun", semanticGroup = "clinical_assessment",
            fillInBlankDistractors = listOf("syntax", "diction", "jurisdiction", "craftsmanship", "auscultation", "convalescence", "salinity", "seniority", "upholstery", "resuscitation", "posture", "complexion", "pension", "stethoscope", "pregnancy"),
            quizConflicts = listOf(32203L, 32223L)),

        WordEntity(id = 32205, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "lesion", transliteration = "[ˈliʒən]", translation = "очаг поражения",
            definition = "An area of tissue damaged by injury or disease.",
            definitionNative = "Участок ткани, повреждённый травмой или болезнью.",
            example = "The scan showed a small lesion where the disease had damaged her brain.",
            exampleNative = "Снимок показал небольшой lesion там, где болезнь повредила её мозг.",
            pos = "noun", semanticGroup = "clinical_tissue",
            quizConflicts = listOf(32206L, 32207L, 32210L, 32211L, 32214L, 32215L, 32216L),
            fillInBlankDistractors = listOf("kneecap", "biceps", "splint", "tendon", "pancreas", "larynx", "epidemic", "antidote", "syringe", "stethoscope", "placebo", "phobia", "dosage", "vaccine", "eyelash")),

        // ── medicine_pathology (5) ────────────────────────────────────────

        WordEntity(id = 32206, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "neoplasm", transliteration = "[ˈniəˌplæzəm]", translation = "новообразование",
            definition = "An abnormal growth of new tissue, which may be harmless or cancerous.",
            definitionNative = "Разросшаяся ткань, которой быть не должно, — от безобидной до раковой.",
            example = "The surgeon removed a benign neoplasm before it could grow any larger.",
            exampleNative = "Хирург удалил доброкачественное neoplasm, прежде чем оно успело вырасти ещё больше.",
            pos = "noun", semanticGroup = "clinical_tissue",
            fillInBlankDistractors = listOf("larynx", "pancreas", "trachea", "duodenum", "esophagus", "spleen", "splint", "suture", "scalpel", "aorta", "pelvis", "stethoscope", "syringe", "epidemic", "antidote"),
            quizConflicts = listOf(32205L, 32216L, 32217L)),

        WordEntity(id = 32207, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "atrophy", transliteration = "[ˈætrəfi]", translation = "атрофия",
            definition = "The shrinking and weakening of a body part from illness or lack of use.",
            definitionNative = "Нога долго была в гипсе и похудела: без работы ткань слабеет и уменьшается.",
            example = "After months in bed, he suffered muscle atrophy and could hardly stand.",
            exampleNative = "После месяцев в постели у него развилась atrophy мышц, и он едва мог стоять.",
            pos = "noun", semanticGroup = "clinical_tissue",
            quizConflicts = listOf(32205L, 32214L),
            fillInBlankDistractors = listOf("dandruff", "malaria", "nausea", "insomnia", "obesity", "migraine", "frostbite", "pneumonia", "tuberculosis", "smallpox", "claustrophobia", "laryngitis", "jaundice", "deafness", "baldness")),

        WordEntity(id = 32208, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "syncope", transliteration = "[ˈsɪŋkəpi]", translation = "обморок, синкопе",
            definition = "A brief loss of consciousness when too little blood reaches the brain.",
            definitionNative = "Сознание вдруг отключается на несколько секунд: мозгу не хватило крови.",
            example = "He passed out for a few seconds, and the doctor called it syncope.",
            exampleNative = "Он на несколько секунд потерял сознание, и врач назвал это syncope.",
            pos = "noun", semanticGroup = "clinical_symptoms",
            quizConflicts = listOf(32212L, 32214L),
            fillInBlankDistractors = listOf("diphtheria", "scurvy", "gout", "leprosy", "laryngitis", "tendinitis", "rickets", "lumbago", "dyspepsia", "cholera", "smallpox", "arthritis", "dandruff", "bronchitis", "obesity")),

        WordEntity(id = 32209, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dyspnea", transliteration = "[dɪspˈniə]", translation = "одышка, диспноэ",
            definition = "Difficult breathing, as if you can never get enough air.",
            definitionNative = "Человек ловит ртом воздух, будто только что взбежал на десятый этаж.",
            example = "Her dyspnea got so bad that she gasped for air on every stair.",
            exampleNative = "Её dyspnea так усилилась, что на каждой ступеньке она хватала ртом воздух.",
            pos = "noun", semanticGroup = "clinical_symptoms",
            quizConflicts = listOf(32210L, 32211L, 32212L, 32215L),
            fillInBlankDistractors = listOf("tinnitus", "kleptomania", "rickets", "leprosy", "alopecia", "dyspepsia", "squint", "sarcasm", "snobbery", "hypocrisy", "tendinitis", "complacency", "hubris", "nearsightedness", "dyslexia")),

        WordEntity(id = 32210, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "edema", transliteration = "[ɪˈdimə]", translation = "отёк",
            definition = "Swelling caused by too much fluid trapped in the body's tissues.",
            definitionNative = "В тканях скопилась лишняя жидкость: надавишь пальцем — останется ямка.",
            example = "Extra fluid caused edema in her ankles, so her shoes felt tight.",
            exampleNative = "Лишняя жидкость вызвала edema лодыжек, поэтому туфли стали ей тесны.",
            pos = "noun", semanticGroup = "clinical_fluids",
            quizConflicts = listOf(32205L, 32209L, 32211L, 32212L, 32215L, 32216L),
            fillInBlankDistractors = listOf("laryngitis", "claustrophobia", "diphtheria", "dyspepsia", "cholera", "leprosy", "smallpox", "delirium", "euphoria", "scurvy", "typhoid", "dandruff", "insomnia", "amnesia", "deafness")),

        // ── medicine_symptoms (5) ─────────────────────────────────────────

        WordEntity(id = 32211, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "effusion", transliteration = "[ɪˈfjuʒən]", translation = "выпот",
            definition = "An abnormal pool of fluid inside a body cavity, such as around the lungs.",
            definitionNative = "Жидкость, которая собралась там, где ей не место: вокруг лёгкого или в суставе.",
            example = "The X-ray showed a large effusion: fluid had collected around her left lung.",
            exampleNative = "Рентген показал большой effusion: вокруг её левого лёгкого скопилась жидкость.",
            pos = "noun", semanticGroup = "clinical_fluids",
            quizConflicts = listOf(32205L, 32209L, 32210L, 32215L, 32216L),
            fillInBlankDistractors = listOf("duodenum", "pancreas", "splint", "suture", "spleen", "gallbladder", "pelvis", "cartilage", "larynx", "tendon", "wart", "scalpel", "kidney", "biceps", "kneecap")),

        WordEntity(id = 32212, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "hypoxia", transliteration = "[haɪˈpɑksiə]", translation = "гипоксия",
            definition = "A state in which the body's tissues do not get enough oxygen.",
            definitionNative = "Органам не хватает кислорода — такое бывает, например, высоко в горах.",
            example = "The thin mountain air held so little oxygen that the climber developed hypoxia.",
            exampleNative = "В разреженном горном воздухе было так мало кислорода, что у альпиниста началась hypoxia.",
            pos = "noun", semanticGroup = "clinical_circulation",
            quizConflicts = listOf(32208L, 32209L, 32210L, 32213L, 32214L),
            fillInBlankDistractors = listOf("malaria", "scurvy", "arthritis", "diabetes", "obesity", "leprosy", "cholera", "tuberculosis", "measles", "smallpox", "tendinitis", "dandruff", "rabies", "eczema", "tonsillitis")),

        WordEntity(id = 32213, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "sepsis", transliteration = "[ˈsɛpsɪs]", translation = "сепсис",
            definition = "A life-threatening reaction of the whole body to an infection.",
            definitionNative = "Организм так бурно отвечает на инфекцию, что начинает разрушать собственные органы.",
            example = "The infection spread to his blood, and he nearly died of sepsis.",
            exampleNative = "Инфекция попала ему в кровь, и он едва не умер от sepsis.",
            pos = "noun", semanticGroup = "clinical_diagnoses",
            quizConflicts = listOf(32212L, 32215L, 32224L),
            fillInBlankDistractors = listOf("heatstroke", "starvation", "rickets", "silicosis", "obesity", "asthma", "loneliness", "homesickness", "scurvy", "strangulation", "frostbite", "emphysema", "hypothermia", "alcoholism", "drowning")),

        WordEntity(id = 32214, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ischemia", transliteration = "[ɪˈskimiə]", translation = "ишемия",
            definition = "A poor supply of blood to an organ because its vessels are narrowed or blocked.",
            definitionNative = "Сосуд сузился, и орган — чаще всего сердце — недополучает кровь.",
            example = "A narrowed artery caused ischemia, starving the heart muscle of blood.",
            exampleNative = "Суженная артерия вызвала ischemia: сердечной мышце не хватало крови.",
            pos = "noun", semanticGroup = "clinical_circulation",
            quizConflicts = listOf(32201L, 32205L, 32207L, 32208L, 32212L, 32215L),
            fillInBlankDistractors = listOf("alopecia", "diphtheria", "typhoid", "tendinitis", "laryngitis", "scurvy", "claustrophobia", "smallpox", "leprosy", "rickets", "gout", "malaria", "dyslexia", "appendicitis", "frostbite")),

        WordEntity(id = 32215, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "embolism", transliteration = "[ˈɛmbəˌlɪzəm]", translation = "эмболия",
            definition = "A sudden blockage of a vessel by a clot or bubble that traveled in the blood.",
            definitionNative = "Оторвавшийся сгусток доплыл до узкого места и внезапно перекрыл сосуд.",
            example = "A clot from her leg reached her lungs and caused a pulmonary embolism.",
            exampleNative = "Тромб из её ноги попал в лёгкие и вызвал лёгочную embolism.",
            pos = "noun", semanticGroup = "clinical_circulation",
            fillInBlankDistractors = listOf("wart", "squint", "hernia", "splint", "suture", "tendon", "incision", "larynx", "duodenum", "pelvis", "phobia", "concussion", "migraine", "stammer", "freckle"),
            quizConflicts = listOf(32201L, 32205L, 32209L, 32210L, 32211L, 32213L, 32214L, 32216L)),

        // ── medicine_pathophysiology (5) ──────────────────────────────────

        WordEntity(id = 32216, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "hematoma", transliteration = "[ˌhiməˈtoʊmə]", translation = "гематома",
            definition = "A swollen pool of clotted blood under the skin or inside the body.",
            definitionNative = "Кровь вытекла из лопнувших сосудов и собралась под кожей — синяк посерьёзнее.",
            example = "After the fall, blood collected under his skin and formed a large hematoma.",
            exampleNative = "После падения кровь скопилась у него под кожей и образовала большую hematoma.",
            pos = "noun", semanticGroup = "clinical_fluids",
            fillInBlankDistractors = listOf("fracture", "wart", "tendon", "kidney", "splint", "kneecap", "biceps", "larynx", "freckle", "placebo", "pancreas", "sprain", "concussion", "vertebra", "tonsil"),
            quizConflicts = listOf(32205L, 32206L, 32210L, 32211L, 32215L)),

        WordEntity(id = 32217, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "malignant", transliteration = "[məˈlɪgnənt]", translation = "злокачественный",
            definition = "Cancerous and able to spread to other parts of the body.",
            definitionNative = "Об опухоли, которая быстро растёт и даёт метастазы.",
            example = "The tumor was malignant and had already spread to her liver.",
            exampleNative = "Опухоль была malignant и уже распространилась на печень.",
            pos = "adjective", semanticGroup = "clinical_descriptions",
            fillInBlankDistractors = listOf("benign", "dental", "unconscious", "nutritious", "sedentary", "defective", "palatable", "hypocritical", "culpable", "antiseptic", "preventive", "lucrative", "edible", "obese", "vaccinated"),
            quizConflicts = listOf(32206L)),

        WordEntity(id = 32218, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "palliative", transliteration = "[ˈpæliətɪv]", translation = "паллиативный",
            definition = "Easing pain and other symptoms without curing the illness itself.",
            definitionNative = "О помощи, которая снимает боль, когда вылечить человека уже нельзя.",
            example = "No cure was possible, so she received palliative care to ease her pain.",
            exampleNative = "Вылечить её было невозможно, поэтому она получала palliative помощь для облегчения боли.",
            pos = "adjective", semanticGroup = "clinical_descriptions",
            fillInBlankDistractors = listOf("prophylactic", "seasonal", "preventive", "defective", "counterfeit", "parasitic", "lucrative", "contagious", "toxic", "infectious", "punitive", "cosmetic", "clerical", "forensic", "horticultural"),
            quizConflicts = listOf(32219L)),

        WordEntity(id = 32219, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "prophylactic", transliteration = "[ˌproʊfəˈlæktɪk]", translation = "профилактический",
            definition = "Used to prevent a disease before it starts.",
            definitionNative = "О том, что делают заранее, чтобы потом не заболеть, — например, о прививке.",
            example = "To avoid catching malaria, the travelers took prophylactic pills.",
            exampleNative = "Чтобы не заразиться малярией, путешественники принимали prophylactic таблетки.",
            pos = "adjective", semanticGroup = "clinical_descriptions",
            fillInBlankDistractors = listOf("aphrodisiac", "diuretic", "anabolic", "contagious", "palliative", "soporific", "caffeinated", "parasitic", "sedative", "lucrative", "narcotic", "addictive", "hallucinogenic", "contraceptive", "laxative"),
            quizConflicts = listOf(32218L)),

        WordEntity(id = 32220, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "contraindication", transliteration = "[ˌkɑntrəˌɪndəˈkeɪʃən]", translation = "противопоказание",
            definition = "A reason why a certain drug or treatment would be unsafe for a patient.",
            definitionNative = "Из-за чего конкретному пациенту нельзя давать лекарство или делать процедуру.",
            example = "Pregnancy is a contraindication to this drug, so the doctor chose a safer one.",
            exampleNative = "Беременность — contraindication к приёму этого препарата, поэтому врач выбрал более безопасный.",
            pos = "noun", semanticGroup = "clinical_assessment",
            quizConflicts = listOf(32221L),
            fillInBlankDistractors = listOf("tribute", "prelude", "witness", "sequel", "preface", "monument", "rival", "counterpart", "subscription", "testimony", "dedication", "predecessor", "beneficiary", "successor", "stimulus")),

        // ── medicine_clinical (5) ─────────────────────────────────────────

        WordEntity(id = 32221, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "comorbidity", transliteration = "[ˌkoʊmɔrˈbɪdəti]", translation = "сопутствующее заболевание",
            definition = "A second illness that a patient has at the same time as the main one.",
            definitionNative = "Второй недуг, который есть у пациента вместе с основным.",
            example = "Besides heart disease, the patient had one comorbidity: diabetes.",
            exampleNative = "Помимо болезни сердца, у пациента было одно comorbidity — диабет.",
            pos = "noun", semanticGroup = "clinical_diagnoses",
            quizConflicts = listOf(32220L, 32224L),
            fillInBlankDistractors = listOf("splint", "incision", "suture", "scalpel", "wart", "hernia", "aneurysm", "abscess", "epiphany", "beneficiary", "biopsy", "concussion", "placebo", "birthmark", "antidote")),

        WordEntity(id = 32222, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "remission", transliteration = "[riˈmɪʃən]", translation = "ремиссия",
            definition = "A period when the signs of a serious illness lessen or disappear.",
            definitionNative = "Недуг отступил, и человек живёт почти как раньше, но врачи ещё наблюдают.",
            example = "Her cancer is in remission: the latest tests found no sign of it.",
            exampleNative = "Рак у неё в стадии remission: последние анализы не выявили никаких его признаков.",
            pos = "noun", semanticGroup = "clinical_diagnoses",
            quizConflicts = listOf(32203L),
            fillInBlankDistractors = listOf("quarantine", "jeopardy", "transit", "retirement", "bankruptcy", "exile", "circulation", "custody", "detention", "rehearsal", "solitude", "captivity", "disarray", "mourning", "storage")),

        WordEntity(id = 32223, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "idiopathic", transliteration = "[ˌɪdiəˈpæθɪk]", translation = "идиопатический (неясной причины)",
            definition = "Arising for no reason that doctors can find.",
            definitionNative = "О недуге, который возник неизвестно отчего: врачи так и не нашли объяснения.",
            example = "No cause was ever found, so doctors called her seizures idiopathic.",
            exampleNative = "Причину так и не нашли, поэтому врачи назвали её приступы idiopathic.",
            pos = "adjective", semanticGroup = "clinical_descriptions",
            fillInBlankDistractors = listOf("traumatic", "parasitic", "occupational", "iatrogenic", "sedentary", "prophylactic", "melodious", "judicious", "palatable", "hypocritical", "postoperative", "infectious", "allergic", "viral", "contagious"),
            quizConflicts = listOf(32204L)),

        WordEntity(id = 32224, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "autoimmune disease", transliteration = "[ˌɔtoʊɪˈmjun dɪˈziz]", translation = "аутоиммунное заболевание",
            definition = "A condition in which the body's own defenses attack its healthy cells.",
            definitionNative = "Организм принимает собственные ткани за чужие и борется сам с собой.",
            example = "With any autoimmune disease, the body attacks its own healthy tissue by mistake.",
            exampleNative = "При любом autoimmune disease организм по ошибке атакует собственные здоровые ткани.",
            pos = "noun", semanticGroup = "clinical_diagnoses",
            quizConflicts = listOf(32213L, 32221L),
            fillInBlankDistractors = listOf("fracture", "concussion", "migraine", "sprain", "hernia", "phobia", "cataract", "wart", "squint", "pimple", "insect bite", "sprained ankle", "vitamin deficiency", "sleep disorder", "fungal infection")),

        WordEntity(id = 32225, setId = 322, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "pruritus", transliteration = "[prʊˈraɪtəs]", translation = "кожный зуд",
            definition = "The medical name for severe itching of the skin.",
            definitionNative = "Неприятное ощущение, из-за которого без конца хочется чесаться.",
            example = "The pruritus was so bad that she scratched her arms until they bled.",
            exampleNative = "Pruritus был таким сильным, что она расчесала руки до крови.",
            pos = "noun", semanticGroup = "clinical_symptoms",
            fillInBlankDistractors = listOf("lumbago", "laryngitis", "dyspepsia", "gout", "squint", "hernia", "stenosis", "aneurysm", "diphtheria", "typhoid", "nausea", "stammer", "migraine", "indigestion", "deafness")),
    )
}
