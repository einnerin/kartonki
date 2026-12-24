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
            description = "Клиническая терминология: диагностика, патология, лечение, медицинский жаргон",
            languagePair = "en-ru",
            topic = "Медицина", level = 4),
    )

    val words: List<WordEntity> = listOf(

        // ── medicine_diagnosis (5) ────────────────────────────────────────

        WordEntity(id = 32201, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "anamnesis", transliteration = "[ˌænəmˈnisɪs]", translation = "анамнез",
            definition = "The patient's history of illness gathered before any examination.",
            definitionNative = "Сведения о прошлых болезнях и жалобах пациента, которые врач собирает до осмотра.",
            example = "A good anamnesis covers past illnesses, allergies and family history.",
            exampleNative = "Хороший anamnesis включает перенесённые болезни, аллергии и болезни родственников.",
            pos = "noun", semanticGroup = "medicine_diagnosis", fillInBlankExclusions = listOf(32202L, 32203L, 32204L, 32205L),
            fillInBlankDistractors = listOf("biopsy", "palpation", "auscultation", "injection", "transfusion", "incision", "vaccine", "stethoscope", "bandage", "scalpel", "ointment", "syringe", "thermometer", "ward", "tablet", "massage"),
            quizConflicts = listOf(32206L)),

        WordEntity(id = 32202, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "auscultation", transliteration = "[ˌɔskəlˈteɪʃən]", translation = "аускультация",
            definition = "Listening to internal body sounds, usually through a stethoscope.",
            definitionNative = "Выслушивание внутренних звуков тела — обычно через стетоскоп.",
            example = "Careful auscultation with a stethoscope revealed a faint heart murmur.",
            exampleNative = "Внимательная auscultation стетоскопом выявила слабый шум в сердце.",
            pos = "noun", semanticGroup = "medicine_diagnosis", fillInBlankExclusions = listOf(32201L, 32203L, 32204L, 32205L),
            fillInBlankDistractors = listOf("palpation", "anaesthesia", "surgery", "vaccination", "sterilisation", "disinfection", "physiotherapy", "massage", "medication", "radiotherapy", "bandaging", "acupuncture", "hypnosis", "nursing", "hygiene", "rehabilitation"),
            quizConflicts = listOf(32203L)),

        WordEntity(id = 32203, setId = 322, languagePair = "en-ru", rarity = "RARE",
            original = "palpation", transliteration = "[pælˈpeɪʃən]", translation = "пальпация",
            definition = "Examining a patient by feeling the body with the hands.",
            definitionNative = "Обследование пациента ощупыванием рукой через кожу.",
            example = "Through gentle palpation, the doctor's fingers found a small lump in the neck.",
            exampleNative = "При осторожной palpation пальцы врача нащупали небольшое уплотнение на шее.",
            pos = "noun", semanticGroup = "medicine_diagnosis", fillInBlankExclusions = listOf(32201L, 32202L, 32204L, 32205L),
            fillInBlankDistractors = listOf("auscultation", "anaesthesia", "sedation", "vaccination", "medication", "sterilisation", "radiotherapy", "disinfection", "ventilation", "resuscitation", "inhalation", "immunisation", "hypnosis", "nutrition", "hygiene", "conversation"),
            quizConflicts = listOf(32202L)),

        WordEntity(id = 32204, setId = 322, languagePair = "en-ru", rarity = "RARE",
            original = "biopsy", transliteration = "[ˈbaɪˌɑpsi]", translation = "биопсия",
            definition = "Taking a small tissue sample from a patient for laboratory study.",
            definitionNative = "Забор маленького образца ткани у пациента для лабораторного изучения.",
            example = "To check the tumour for cancer cells, the surgeon performed a biopsy.",
            exampleNative = "Чтобы проверить опухоль на раковые клетки, хирург провёл biopsy.",
            pos = "noun", semanticGroup = "medicine_diagnosis", fillInBlankExclusions = listOf(32201L, 32202L, 32203L, 32205L),
            fillInBlankDistractors = listOf("transfusion", "transplant", "vaccination", "massage", "caesarean", "tracheotomy", "bypass", "facelift", "vasectomy", "delivery", "reconstruction", "resuscitation", "sterilisation", "circumcision", "tonsillectomy", "cremation")),

        WordEntity(id = 32205, setId = 322, languagePair = "en-ru", rarity = "RARE",
            original = "prognosis", transliteration = "[prɑɡˈnoʊsɪs]", translation = "прогноз (исхода болезни)",
            definition = "A medical forecast of how a disease is likely to develop and end.",
            definitionNative = "Предположение врача о том, как будет протекать недуг и чем он закончится.",
            example = "The early diagnosis improved her prognosis, and doctors now expect a full recovery.",
            exampleNative = "Ранний диагноз улучшил её prognosis, и теперь врачи ожидают полного выздоровления.",
            pos = "noun", semanticGroup = "medicine_diagnosis", fillInBlankExclusions = listOf(32201L, 32202L, 32203L, 32204L),
            fillInBlankDistractors = listOf("biopsy", "anaesthesia", "etiology", "pathology", "contraindication", "embolism", "vaccine", "stethoscope", "scalpel", "prescription", "ward", "relapse", "syringe", "ambulance", "epidemic", "bandage")),

        // ── medicine_pathology (5) ────────────────────────────────────────

        WordEntity(id = 32206, setId = 322, languagePair = "en-ru", rarity = "RARE",
            original = "pathology", transliteration = "[pəˈθɑləʤi]", translation = "патология (наука о болезнях)",
            definition = "The branch of medicine that studies disease processes in tissues.",
            definitionNative = "Врачебная дисциплина, изучающая, как недуги меняют ткани и органы.",
            example = "To study how diseases change human tissue, she specialised in pathology.",
            exampleNative = "Чтобы изучать, как болезни меняют ткани человека, она специализировалась по pathology.",
            pos = "noun", semanticGroup = "medicine_pathology", fillInBlankExclusions = listOf(32204L, 32207L, 32208L, 32209L, 32210L),
            fillInBlankDistractors = listOf("anaesthesia", "dentistry", "nursing", "midwifery", "psychiatry", "physiotherapy", "obstetrics", "orthopaedics", "nutrition", "accounting", "architecture", "astronomy", "geology", "linguistics", "botany", "journalism", "law"),
            quizConflicts = listOf(32225L, 32201L, 32207L, 32208L, 32209L)),

        WordEntity(id = 32207, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "etiology", transliteration = "[ˌitiˈɑləʤi]", translation = "этиология (причина болезни)",
            definition = "The cause, or set of causes, behind a disease.",
            definitionNative = "То, из-за чего возникает недуг: например, вирус, наследственность или образ жизни.",
            example = "No one could find the cause, so the etiology of the disease remained unknown.",
            exampleNative = "Причину никто не смог найти, поэтому etiology болезни осталась неизвестной.",
            pos = "noun", semanticGroup = "medicine_pathology", fillInBlankExclusions = listOf(32201L, 32205L, 32206L, 32208L, 32209L, 32210L),
            fillInBlankDistractors = listOf("biopsy", "palpation", "auscultation", "anaesthesia", "atrophy", "effusion", "contraindication", "syncope", "patient", "ward", "scalpel", "bandage", "nurse", "ambulance", "injection", "dose"),
            quizConflicts = listOf(32206L)),

        WordEntity(id = 32208, setId = 322, languagePair = "en-ru", rarity = "RARE",
            original = "lesion", transliteration = "[ˈliʒən]", translation = "очаг поражения",
            definition = "An area of damaged tissue caused by injury or disease.",
            definitionNative = "Участок повреждённой ткани, возникший из-за травмы или болезни.",
            example = "The scan showed a small lesion where the disease had damaged brain tissue.",
            exampleNative = "Снимок показал небольшой lesion там, где болезнь повредила ткань мозга.",
            pos = "noun", semanticGroup = "medicine_pathology", fillInBlankExclusions = listOf(32206L, 32207L, 32209L, 32210L, 32219L),
            fillInBlankDistractors = listOf("biopsy", "fever", "dose", "tablet", "syringe", "bandage", "prescription", "scalpel", "stethoscope", "vaccine", "needle", "pill", "pulse", "sneeze", "nurse", "clinic"),
            quizConflicts = listOf(32206L, 32209L, 32210L, 32217L, 32219L)),

        WordEntity(id = 32209, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "neoplasm", transliteration = "[ˈniəˌplæzəm]", translation = "новообразование",
            definition = "A new and abnormal growth of tissue, either benign or cancerous.",
            definitionNative = "Ненормальное разрастание ткани — от безобидного до ракового.",
            example = "The surgeon removed a benign neoplasm before it could grow any larger.",
            exampleNative = "Хирург удалил доброкачественное neoplasm, прежде чем оно успело увеличиться.",
            pos = "noun", semanticGroup = "medicine_pathology", fillInBlankExclusions = listOf(32206L, 32207L, 32208L, 32210L, 32219L),
            fillInBlankDistractors = listOf("bandage", "catheter", "splinter", "bullet", "syringe", "needle", "kidney", "tooth", "bone", "muscle", "nerve", "vein", "implant", "plaster", "rib", "lung"),
            quizConflicts = listOf(32208L, 32220L, 32206L)),

        WordEntity(id = 32210, setId = 322, languagePair = "en-ru", rarity = "RARE",
            original = "atrophy", transliteration = "[ˈætrəfi]", translation = "атрофия",
            definition = "Wasting away of an organ or tissue from disuse or disease.",
            definitionNative = "Уменьшение и истощение органа или ткани из-за бездействия или болезни.",
            example = "After months in bed, he suffered muscle atrophy and could hardly stand.",
            exampleNative = "После месяцев в постели у него развилась atrophy мышц, и он едва мог стоять.",
            pos = "noun", semanticGroup = "medicine_pathology", fillInBlankExclusions = listOf(32206L, 32207L, 32208L, 32209L),
            fillInBlankDistractors = listOf("syncope", "anaesthesia", "sepsis", "embolism", "dyspnea", "palpation", "pregnancy", "hygiene", "vaccination", "fever", "dementia", "blindness", "deafness", "insomnia", "obesity", "jaundice"),
            quizConflicts = listOf(32208L)),

        // ── medicine_symptoms (5) ─────────────────────────────────────────

        WordEntity(id = 32211, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "syncope", transliteration = "[ˈsɪŋkəpi]", translation = "синкопе (обморок)",
            definition = "A brief loss of consciousness caused by a drop in blood flow to the brain.",
            definitionNative = "Кратковременная потеря сознания из-за падения кровотока в мозге.",
            example = "He briefly lost consciousness, and the doctor recorded an episode of syncope.",
            exampleNative = "Он ненадолго потерял сознание, и врач зафиксировал эпизод syncope.",
            pos = "noun", semanticGroup = "medicine_symptoms", fillInBlankExclusions = listOf(32212L, 32213L, 32214L, 32215L, 32216L, 32217L),
            quizConflicts = listOf(32217L, 32215L),
            fillInBlankDistractors = listOf("dyspnea", "edema", "jaundice", "insomnia", "deafness", "constipation", "heartburn", "toothache", "indigestion", "itching", "sneezing", "earache", "tinnitus", "blindness", "obesity")),

        WordEntity(id = 32212, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "dyspnea", transliteration = "[dɪspˈniə]", translation = "диспноэ (одышка)",
            definition = "Difficult, laboured breathing, as if there is never enough air.",
            definitionNative = "Мучительное ощущение, что не хватает воздуха, — например, после быстрого бега.",
            example = "After climbing the stairs, she had such dyspnea that she could hardly breathe.",
            exampleNative = "После подъёма по лестнице у неё была такая dyspnea, что она едва могла дышать.",
            pos = "noun", semanticGroup = "medicine_symptoms", fillInBlankExclusions = listOf(32211L, 32213L, 32214L, 32215L, 32219L),
            fillInBlankDistractors = listOf("edema", "atrophy", "jaundice", "itching", "deafness", "insomnia", "hunger", "thirst", "sleepiness", "blindness", "constipation", "amnesia", "dandruff", "toothache", "boredom", "baldness"),
            quizConflicts = listOf(32215L)),

        WordEntity(id = 32213, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "edema", transliteration = "[ɪˈdimə]", translation = "отёк",
            definition = "Excess fluid trapped in body tissues, making them swell.",
            definitionNative = "Избыток жидкости в тканях организма, приводящий к их набуханию.",
            example = "Extra fluid caused edema in her ankles, so her shoes felt tight.",
            exampleNative = "Лишняя жидкость вызвала edema лодыжек, поэтому туфли стали ей тесны.",
            pos = "noun", semanticGroup = "medicine_symptoms", fillInBlankExclusions = listOf(32211L, 32212L, 32214L, 32215L),
            fillInBlankDistractors = listOf("atrophy", "sepsis", "syncope", "dyspnea", "anaesthesia", "jaundice", "frostbite", "sunburn", "eczema", "paralysis", "fever", "acne", "blindness", "insomnia", "deafness", "obesity"),
            quizConflicts = listOf(32219L, 32214L)),

        WordEntity(id = 32214, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "effusion", transliteration = "[ɪˈfjuʒən]", translation = "выпот",
            definition = "An abnormal collection of fluid inside a body cavity, such as around the lungs.",
            definitionNative = "Аномальное скопление жидкости в полости тела — например, в плевральной.",
            example = "The X-ray revealed a large effusion: fluid had collected around the left lung.",
            exampleNative = "Рентген выявил большой effusion: вокруг левого лёгкого скопилась жидкость.",
            pos = "noun", semanticGroup = "medicine_symptoms", fillInBlankExclusions = listOf(32208L, 32209L, 32211L, 32212L, 32213L, 32215L, 32219L),
            fillInBlankDistractors = listOf("fracture", "ulcer", "scar", "gallstone", "bullet", "rib", "biopsy", "kidney", "muscle", "nerve", "spine", "tooth", "bruise", "bandage", "needle", "coin"),
            quizConflicts = listOf(32219L, 32213L)),

        WordEntity(id = 32215, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "hypoxia", transliteration = "[haɪˈpɑksiə]", translation = "гипоксия",
            definition = "A state where tissues do not receive enough oxygen for normal function.",
            definitionNative = "Состояние, когда ткани не получают достаточно кислорода для нормальной работы.",
            example = "At high altitude, thin air can cause hypoxia because the body lacks oxygen.",
            exampleNative = "На большой высоте разреженный воздух может вызвать hypoxia, потому что организму не хватает кислорода.",
            pos = "noun", semanticGroup = "medicine_symptoms", fillInBlankExclusions = listOf(32211L, 32212L, 32213L, 32214L),
            fillInBlankDistractors = listOf("sepsis", "jaundice", "atrophy", "anaesthesia", "diabetes", "obesity", "constipation", "toothache", "acne", "scurvy", "rabies", "malaria", "measles", "baldness", "dandruff", "arthritis"),
            quizConflicts = listOf(32217L, 32211L, 32212L)),

        // ── medicine_pathophysiology (5) ──────────────────────────────────

        WordEntity(id = 32216, setId = 322, languagePair = "en-ru", rarity = "RARE",
            original = "sepsis", transliteration = "[ˈsɛpsɪs]", translation = "сепсис",
            definition = "A life-threatening reaction of the whole body to an infection.",
            definitionNative = "Опасная для жизни реакция всего организма на инфекцию.",
            example = "The infection spread into his blood, and he nearly died of sepsis.",
            exampleNative = "Инфекция попала в кровь, и он едва не умер от sepsis.",
            pos = "noun", semanticGroup = "medicine_pathophysiology", fillInBlankExclusions = listOf(32206L, 32208L, 32209L, 32211L, 32214L, 32215L, 32217L, 32218L, 32219L, 32224L, 32225L),
            fillInBlankDistractors = listOf("atrophy", "syncope", "edema", "asthma", "hypothermia", "heatstroke", "diabetes", "dementia", "malnutrition", "starvation", "scurvy", "frostbite", "insomnia", "thirst", "exhaustion", "loneliness")),

        WordEntity(id = 32217, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "ischemia", transliteration = "[ɪˈskimiə]", translation = "ишемия",
            definition = "An insufficient blood supply to a tissue, threatening it with damage.",
            definitionNative = "Недостаточное кровоснабжение ткани, угрожающее её повреждением.",
            example = "A blocked artery caused ischemia, leaving the heart muscle short of blood.",
            exampleNative = "Закупоренная артерия вызвала ischemia, и сердечной мышце стало не хватать крови.",
            pos = "noun", semanticGroup = "medicine_pathophysiology", fillInBlankExclusions = listOf(32208L, 32209L, 32213L, 32215L, 32216L, 32218L, 32219L),
            fillInBlankDistractors = listOf("sepsis", "jaundice", "pneumonia", "asthma", "diabetes", "arthritis", "tonsillitis", "appendicitis", "eczema", "indigestion", "malaria", "measles", "deafness", "insomnia", "constipation", "rabies"),
            quizConflicts = listOf(32208L, 32218L, 32211L, 32215L)),

        WordEntity(id = 32218, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "embolism", transliteration = "[ˈɛmbəˌlɪzəm]", translation = "эмболия",
            definition = "Sudden blocking of a vessel by a clot or air bubble carried in the blood.",
            definitionNative = "Внезапная закупорка сосуда сгустком или пузырьком воздуха, принесённым кровью.",
            example = "A clot from her leg reached the lungs and caused a pulmonary embolism.",
            exampleNative = "Тромб из её ноги попал в лёгкие и вызвал лёгочную embolism.",
            pos = "noun", semanticGroup = "medicine_pathophysiology", fillInBlankExclusions = listOf(32208L, 32209L, 32213L, 32214L, 32216L, 32217L, 32219L),
            fillInBlankDistractors = listOf("neoplasm", "contraindication", "fracture", "transplant", "biopsy", "virus", "allergy", "fever", "rash", "ulcer", "sprain", "headache", "toothache", "pregnancy", "burn", "cough"),
            quizConflicts = listOf(32217L, 32219L)),

        WordEntity(id = 32219, setId = 322, languagePair = "en-ru", rarity = "RARE",
            original = "hematoma", transliteration = "[ˌhiməˈtoʊmə]", translation = "гематома",
            definition = "A collection of clotted blood that has leaked outside the vessels into tissue.",
            definitionNative = "Скопление свернувшейся крови, вышедшей из сосудов в окружающие ткани.",
            example = "Blood collected under the skin after the blow and formed a hematoma.",
            exampleNative = "После удара кровь скопилась под кожей и образовала hematoma.",
            pos = "noun", semanticGroup = "medicine_pathophysiology", fillInBlankExclusions = listOf(32208L, 32214L, 32216L, 32217L, 32218L),
            fillInBlankDistractors = listOf("fracture", "neoplasm", "sprain", "fever", "virus", "wart", "muscle", "tendon", "nerve", "vein", "bone", "rib", "kidney", "lung", "tooth", "headache"),
            quizConflicts = listOf(32208L, 32218L, 32213L, 32214L)),

        WordEntity(id = 32220, setId = 322, languagePair = "en-ru", rarity = "RARE",
            original = "malignant", transliteration = "[məˈlɪɡnənt]", translation = "злокачественный",
            definition = "Cancerous and likely to invade surrounding tissue or spread elsewhere.",
            definitionNative = "Раковый, склонный прорастать в окружающие ткани и давать отдалённые очаги.",
            example = "The tumour was malignant and had already spread to her liver.",
            exampleNative = "Опухоль была malignant и уже распространилась на печень.",
            pos = "adjective", semanticGroup = "medicine_pathophysiology",
            fillInBlankDistractors = listOf("benign", "palliative", "prophylactic", "harmless", "contagious", "sterile", "artificial", "imaginary", "dental", "unconscious", "allergic", "vaccinated", "pregnant", "dizzy", "breathless", "edible"),
            quizConflicts = listOf(32209L)),

        // ── medicine_clinical (5) ─────────────────────────────────────────

        WordEntity(id = 32221, setId = 322, languagePair = "en-ru", rarity = "RARE",
            original = "anaesthesia", transliteration = "[ˌænəsˈθiʒə]", translation = "анестезия",
            definition = "Loss of sensation produced by drugs so that surgery can be performed painlessly.",
            definitionNative = "Утрата чувствительности, вызванная препаратами, чтобы провести операцию без боли.",
            example = "The operation was painless because the patient was under general anaesthesia.",
            exampleNative = "Операция прошла безболезненно, потому что пациент был под общей anaesthesia.",
            pos = "noun", semanticGroup = "medicine_clinical", fillInBlankExclusions = listOf(32224L, 32225L),
            fillInBlankDistractors = listOf("surgery", "medicine", "palpation", "auscultation", "sepsis", "hygiene", "nursing", "vaccination", "sterilisation", "nutrition", "practice", "pressure", "construction", "discussion", "attack", "knowledge", "management")),

        WordEntity(id = 32222, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "palliative", transliteration = "[ˈpæliətɪv]", translation = "паллиативный",
            definition = "Aimed at relieving suffering rather than curing the underlying disease.",
            definitionNative = "Направленный на облегчение страданий, а не на излечение основной болезни.",
            example = "The disease could not be cured, so she received palliative care to ease her pain.",
            exampleNative = "Болезнь нельзя было вылечить, поэтому она получала palliative помощь для облегчения боли.",
            pos = "adjective", semanticGroup = "medicine_clinical", fillInBlankExclusions = listOf(32223L),
            fillInBlankDistractors = listOf("prophylactic", "preventive", "malignant", "benign", "dental", "postnatal", "prenatal", "neonatal", "obstetric", "orthodontic", "cosmetic", "veterinary", "maternal", "parental", "contagious", "sterile")),

        WordEntity(id = 32223, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "prophylactic", transliteration = "[ˌproʊfəˈlæktɪk]", translation = "профилактический",
            definition = "Given to prevent a disease before it has had a chance to develop.",
            definitionNative = "Назначаемый для предупреждения болезни до того, как она успеет развиться.",
            example = "To avoid catching malaria, the travellers took prophylactic tablets.",
            exampleNative = "Чтобы не заразиться малярией, путешественники принимали prophylactic таблетки.",
            pos = "adjective", semanticGroup = "medicine_clinical", fillInBlankExclusions = listOf(32222L),
            fillInBlankDistractors = listOf("palliative", "painkilling", "contraceptive", "sleeping", "slimming", "narcotic", "addictive", "hallucinogenic", "poisonous", "toxic", "lethal", "expired", "fake", "cosmetic", "malignant", "contagious")),

        WordEntity(id = 32224, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "contraindication", transliteration = "[ˌkɑntrəˌɪndəˈkeɪʃən]", translation = "противопоказание",
            definition = "A condition that makes a particular treatment unsafe for the patient.",
            definitionNative = "Состояние, при котором конкретное лечение небезопасно для пациента.",
            example = "Pregnancy is a contraindication to this drug, so the doctor chose a safer one.",
            exampleNative = "Беременность — contraindication к этому препарату, поэтому врач выбрал более безопасный.",
            pos = "noun", semanticGroup = "medicine_clinical", fillInBlankExclusions = listOf(32225L),
            fillInBlankDistractors = listOf("reaction", "response", "sensitivity", "tolerance", "supplement", "solution", "key", "guide", "witness", "successor", "contribution", "gateway", "rival", "donor", "visitor", "prelude", "tribute")),

        WordEntity(id = 32225, setId = 322, languagePair = "en-ru", rarity = "EPIC",
            original = "comorbidity", transliteration = "[ˌkoʊmɔrˈbɪdəti]", translation = "сопутствующее заболевание (коморбидность)",
            definition = "Another disease present in the same patient alongside the main diagnosis.",
            definitionNative = "Ещё один недуг, который есть у пациента помимо основного диагноза.",
            example = "Besides his heart disease, the patient had a common comorbidity: diabetes.",
            exampleNative = "Помимо болезни сердца, у пациента было распространённое comorbidity — диабет.",
            pos = "noun", semanticGroup = "medicine_clinical", fillInBlankExclusions = listOf(32206L, 32207L, 32221L, 32224L),
            fillInBlankDistractors = listOf("contraindication", "prognosis", "lesion", "hematoma", "biopsy", "embolism", "fracture", "injury", "infection", "allergy", "virus", "vaccine", "prescription", "treatment", "nickname", "hobby"),
            quizConflicts = listOf(32206L)),
    )
}
