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
            description = "Архаичная и узкоспециальная медицинская лексика: латинизмы, синдромы, эпонимы, редкая клиническая терминология",
            languagePair = "en-ru",
            topic = "Медицина", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── medicine_eponyms (5) ──────────────────────────────────────────

        WordEntity(id = 32301, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Hashimoto", transliteration = "[ˌhɑʃiˈmoʊtoʊ]", translation = "болезнь Хашимото (аутоиммунный тиреоидит)",
            definition = "An autoimmune thyroid disease named after the Japanese doctor who described it.",
            definitionNative = "Хроническое воспаление щитовидной железы, названное по имени японского врача.",
            example = "She takes thyroid hormones every day because of Hashimoto disease.",
            exampleNative = "Из-за болезни Hashimoto она каждый день принимает гормоны щитовидной железы.",
            pos = "noun", semanticGroup = "medicine_eponyms", fillInBlankExclusions = listOf(32306L, 32307L, 32309L, 32310L, 32312L, 32313L, 32314L, 32315L),
            quizConflicts = listOf(32302L),
            fillInBlankDistractors = listOf("Alzheimer", "Parkinson", "Crohn", "Lyme", "Huntington", "Paget", "Raynaud", "Wilson", "Gaucher", "Pompe", "Hansen", "Kawasaki", "Pott", "Peyronie", "Chagas")),

        WordEntity(id = 32302, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "addisonian", transliteration = "[ˌædɪˈsoʊniən]", translation = "аддисонический (при недостаточности надпочечников)",
            definition = "Tied to the adrenal failure first described by an English physician in the 1850s.",
            definitionNative = "Характерный для редкой болезни, при которой организму не хватает кортизола.",
            example = "When his adrenal glands failed, doctors treated the addisonian crisis with steroids.",
            exampleNative = "Когда у него отказали надпочечники, врачи лечили addisonian криз стероидами.",
            pos = "adjective", semanticGroup = "medicine_eponyms", fillInBlankExclusions = listOf(32316L, 32317L),
            fillInBlankDistractors = listOf("cushingoid", "parkinsonian", "marfanoid", "epileptic", "psychiatric", "menopausal", "dental", "paediatric", "postnatal", "maternal", "marital", "financial", "economic", "diplomatic", "existential", "seasonal"),
            quizConflicts = listOf(32301L, 32303L)),

        WordEntity(id = 32303, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cushingoid", transliteration = "[ˈkʊʃɪŋˌɔɪd]", translation = "кушингоидный (вид при избытке кортизола)",
            definition = "Looking like a patient with too much cortisol — round face, thin limbs, fatty belly.",
            definitionNative = "Имеющий круглое «лунное» лицо, большой живот и тонкие конечности из-за гормонов.",
            example = "Months of high-dose steroids gave her a round, cushingoid face.",
            exampleNative = "После нескольких месяцев приёма больших доз стероидов у неё появилось круглое cushingoid лицо.",
            pos = "adjective", semanticGroup = "medicine_eponyms", fillInBlankExclusions = listOf(32302L, 32304L, 32305L, 32320L),
            quizConflicts = listOf(32305L, 32302L),
            fillInBlankDistractors = listOf("marfanoid", "parkinsonian", "addisonian", "skeletal", "bony", "gaunt", "hollow", "angular", "skinny", "emaciated", "toothless", "bearded", "haggard", "sunken", "moustached")),

        WordEntity(id = 32304, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "parkinsonian", transliteration = "[ˌpɑrkɪnˈsoʊniən]", translation = "паркинсонический (связанный с болезнью Паркинсона)",
            definition = "Showing tremor, stiffness and slow movements, as in a well-known brain disease.",
            definitionNative = "Такой, как при недуге, который вызывает дрожь, скованность и замедленные движения.",
            example = "His trembling hands and slow, shuffling steps were typical parkinsonian symptoms.",
            exampleNative = "Дрожащие руки и медленные шаркающие шаги были у него типичными parkinsonian симптомами.",
            pos = "adjective", semanticGroup = "medicine_eponyms", fillInBlankExclusions = listOf(32302L, 32303L, 32305L, 32317L, 32320L),
            fillInBlankDistractors = listOf("cushingoid", "marfanoid", "addisonian", "allergic", "asthmatic", "menopausal", "diabetic", "postnatal", "digestive", "respiratory", "gastric", "cardiac", "bronchial", "dental", "seasonal", "dermatological")),

        WordEntity(id = 32305, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "marfanoid", transliteration = "[ˈmɑrfəˌnɔɪd]", translation = "марфаноидный (как при синдроме Марфана)",
            definition = "Tall and slender, with unusually long arms, legs and fingers.",
            definitionNative = "Высокий и худой, с необычно длинными руками, ногами и пальцами.",
            example = "Tall and thin with very long fingers, he had a typical marfanoid build.",
            exampleNative = "Высокий, худой, с очень длинными пальцами, он отличался типичным marfanoid телосложением.",
            pos = "adjective", semanticGroup = "medicine_eponyms", fillInBlankExclusions = listOf(32302L, 32303L, 32304L),
            fillInBlankDistractors = listOf("cushingoid", "parkinsonian", "stocky", "chubby", "plump", "sturdy", "burly", "squat", "heavy", "stout", "petite", "bulky", "tubby", "corpulent", "obese", "massive"),
            quizConflicts = listOf(32303L)),

        // ── medicine_latinisms (5) ────────────────────────────────────────

        WordEntity(id = 32306, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "pruritus", transliteration = "[prʊˈraɪtəs]", translation = "кожный зуд",
            definition = "The medical name for an unpleasant skin sensation that makes you want to scratch.",
            definitionNative = "Неприятное ощущение, из-за которого всё время хочется чесаться.",
            example = "The pruritus was so bad that he scratched his arms until they bled.",
            exampleNative = "Этот pruritus был таким сильным, что он расчесал руки до крови.",
            pos = "noun", semanticGroup = "medicine_latinisms", fillInBlankExclusions = listOf(32307L, 32308L, 32309L, 32310L, 32312L),
            fillInBlankDistractors = listOf("nausea", "dizziness", "vertigo", "tenesmus", "fever", "cough", "headache", "toothache", "backache", "heartburn", "diarrhoea", "constipation", "deafness", "hunger", "thirst", "noise"),
            quizConflicts = listOf(32310L)),

        WordEntity(id = 32307, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tenesmus", transliteration = "[təˈnɛzməs]", translation = "тенезмы (мучительные позывы)",
            definition = "A painful, useless urge to empty the bowel or bladder when nothing comes out.",
            definitionNative = "Болезненное и напрасное желание опорожнить кишечник, когда ничего не выходит.",
            example = "Because of tenesmus, he kept going to the toilet even though his bowel was empty.",
            exampleNative = "Из-за tenesmus он то и дело ходил в туалет, хотя кишечник был пуст.",
            pos = "noun", semanticGroup = "medicine_latinisms", fillInBlankExclusions = listOf(32306L, 32308L, 32309L, 32310L),
            fillInBlankDistractors = listOf("pruritus", "paresthesia", "vertigo", "jaundice", "asthma", "arthritis", "tonsillitis", "laryngitis", "rheumatism", "toothache", "deafness", "myopia", "baldness", "dandruff", "sunburn", "frostbite"),
            quizConflicts = listOf(32308L)),

        WordEntity(id = 32308, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "borborygmi", transliteration = "[ˌbɔrbəˈrɪɡmaɪ]", translation = "урчание в животе (борборигмы)",
            definition = "The rumbling sounds made by gas and fluid moving through the gut.",
            definitionNative = "Бурлящие звуки, которые издают газ и жидкость, проходя по кишечнику.",
            example = "Hungry and embarrassed, she hoped no one heard the loud borborygmi from her stomach.",
            exampleNative = "Голодная и смущённая, она надеялась, что никто не слышит громких borborygmi у неё в животе.",
            pos = "noun", semanticGroup = "medicine_latinisms", fillInBlankExclusions = listOf(32306L, 32307L, 32309L, 32310L),
            fillInBlankDistractors = listOf("snores", "sneezes", "coughs", "yawns", "sighs", "sobs", "giggles", "whispers", "heartbeats", "cramps", "fasciculations", "screams", "whistles", "footsteps", "sirens", "barks"),
            quizConflicts = listOf(32307L)),

        WordEntity(id = 32309, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "fasciculation", transliteration = "[fəˌsɪkjəˈleɪʃən]", translation = "фасцикуляция (мышечное подёргивание)",
            definition = "A small, involuntary twitch of a few muscle fibres visible under the skin.",
            definitionNative = "Мелкое непроизвольное сокращение пучка волокон, заметное под кожей.",
            example = "The muscle in his calf twitched by itself — a harmless fasciculation.",
            exampleNative = "Мышца в икре у него подёргивалась сама по себе — безобидная fasciculation.",
            pos = "noun", semanticGroup = "medicine_latinisms", fillInBlankExclusions = listOf(32306L, 32307L, 32308L, 32310L),
            fillInBlankDistractors = listOf("blister", "bruise", "rash", "cyst", "wart", "mole", "pimple", "freckle", "scar", "wrinkle", "birthmark", "sneeze", "cough", "yawn", "headache", "sunburn"),
            quizConflicts = listOf(32310L)),

        WordEntity(id = 32310, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "paresthesia", transliteration = "[ˌpærəsˈθiʒə]", translation = "парестезия (покалывание/онемение)",
            definition = "An odd burning, tingling or pins-and-needles feeling in the skin.",
            definitionNative = "Странное чувство жжения или бегающих по коже «мурашек» — например, когда отсидишь ногу.",
            example = "Sitting on her foot too long caused paresthesia, like pins and needles.",
            exampleNative = "Из-за слишком долгого сидения на ноге у неё возникла paresthesia, похожая на покалывание иголками.",
            pos = "noun", semanticGroup = "medicine_latinisms", fillInBlankExclusions = listOf(32306L, 32307L, 32308L, 32309L, 32312L),
            fillInBlankDistractors = listOf("tenesmus", "dropsy", "jaundice", "vertigo", "nausea", "heartburn", "indigestion", "fever", "blindness", "deafness", "insomnia", "asthma", "toothache", "amnesia", "sunburn", "acne"),
            quizConflicts = listOf(32306L, 32309L)),

        // ── medicine_archaic_diagnoses (5) ────────────────────────────────

        WordEntity(id = 32311, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "apoplexy", transliteration = "[ˈæpəˌplɛksi]", translation = "апоплексия (старое название инсульта)",
            definition = "An old word for a sudden stroke that left the patient stunned and paralysed.",
            definitionNative = "Так когда-то говорили о внезапном ударе, после которого человека разбивал паралич.",
            example = "In the old novel, the general dies of apoplexy, a sudden stroke at dinner.",
            exampleNative = "В старом романе генерал умирает от apoplexy — внезапного инсульта за ужином.",
            pos = "noun", semanticGroup = "medicine_archaic_diagnoses", fillInBlankExclusions = listOf(32312L, 32313L, 32314L, 32315L),
            fillInBlankDistractors = listOf("dropsy", "phthisis", "scrofula", "ague", "malaria", "tuberculosis", "smallpox", "cholera", "scurvy", "leprosy", "rabies", "starvation", "hunger", "thirst", "grief", "loneliness"),
            quizConflicts = listOf(32312L)),

        WordEntity(id = 32312, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dropsy", transliteration = "[ˈdrɑpsi]", translation = "водянка (устаревшее)",
            definition = "An old name for the body filling up with fluid — bloated belly and swollen legs.",
            definitionNative = "Так когда-то называли скопление жидкости в теле: раздутый живот и отёчные ноги.",
            example = "Swollen with fluid, the old man's legs showed signs of dropsy.",
            exampleNative = "Распухшие от жидкости, ноги старика выдавали признаки dropsy.",
            pos = "noun", semanticGroup = "medicine_archaic_diagnoses", fillInBlankExclusions = listOf(32311L, 32313L, 32314L, 32315L),
            fillInBlankDistractors = listOf("apoplexy", "phthisis", "ague", "scrofula", "jaundice", "asthma", "smallpox", "measles", "tuberculosis", "rabies", "eczema", "sunburn", "deafness", "baldness", "madness", "hunger"),
            quizConflicts = listOf(32311L)),

        WordEntity(id = 32313, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "phthisis", transliteration = "[ˈθaɪsɪs]", translation = "чахотка (устаревшее: туберкулёз лёгких)",
            definition = "An old medical name for tuberculosis of the lungs, with wasting and a bloody cough.",
            definitionNative = "Так когда-то называли болезнь, от которой худели и подолгу кашляли кровью.",
            example = "Coughing blood and growing thinner, the young poet was dying of phthisis.",
            exampleNative = "Кашляя кровью и всё больше худея, молодой поэт умирал от phthisis.",
            pos = "noun", semanticGroup = "medicine_archaic_diagnoses", fillInBlankExclusions = listOf(32311L, 32312L, 32314L, 32315L),
            fillInBlankDistractors = listOf("dropsy", "apoplexy", "ague", "malaria", "smallpox", "cholera", "scurvy", "leprosy", "rabies", "tetanus", "measles", "jaundice", "hypothermia", "sunstroke", "thirst", "boredom"),
            quizConflicts = listOf(32314L, 32315L)),

        WordEntity(id = 32314, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ague", transliteration = "[ˈeɪɡju]", translation = "лихоманка (устаревшее: малярийная лихорадка)",
            definition = "An old word for fever and shaking chills, usually meaning malaria.",
            definitionNative = "Так когда-то называли приступы жара с сильным ознобом.",
            example = "First burning hot, then shaking with chills, the sailor suffered from ague.",
            exampleNative = "Сначала пылая жаром, а затем дрожа в ознобе, моряк страдал от ague.",
            pos = "noun", semanticGroup = "medicine_archaic_diagnoses", fillInBlankExclusions = listOf(32306L, 32311L, 32312L, 32313L, 32315L),
            fillInBlankDistractors = listOf("dropsy", "scrofula", "apoplexy", "gout", "scurvy", "jaundice", "leprosy", "asthma", "arthritis", "rheumatism", "toothache", "constipation", "vertigo", "amnesia", "deafness", "baldness"),
            quizConflicts = listOf(32313L)),

        WordEntity(id = 32315, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "scrofula", transliteration = "[ˈskrɑfjələ]", translation = "золотуха, скрофулёз (устаревшее)",
            definition = "An old name for tuberculosis of the neck glands — kings were said to cure it by touch.",
            definitionNative = "Туберкулёз лимфоузлов на шее: когда-то верили, что его исцеляет прикосновение короля.",
            example = "Their necks were badly swollen with scrofula, so they begged for the king's touch.",
            exampleNative = "Их шеи сильно распухли от scrofula, поэтому они молили короля о прикосновении.",
            pos = "noun", semanticGroup = "medicine_archaic_diagnoses", fillInBlankExclusions = listOf(32311L, 32312L, 32313L, 32314L),
            fillInBlankDistractors = listOf("ague", "apoplexy", "rabies", "jaundice", "leprosy", "cholera", "scurvy", "asthma", "rheumatism", "insomnia", "amnesia", "blindness", "deafness", "baldness", "madness", "dandruff"),
            quizConflicts = listOf(32313L)),

        // ── medicine_rare_concepts (5) ────────────────────────────────────

        WordEntity(id = 32316, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "iatrogenic", transliteration = "[aɪˌætrəˈʤɛnɪk]", translation = "ятрогенный (вызванный лечением)",
            definition = "Caused by the doctor or the treatment itself — harm born from medical care.",
            definitionNative = "Возникший из-за действий самих врачей, хотя они хотели помочь.",
            example = "The infection was iatrogenic: the patient caught it from a badly cleaned surgical tool.",
            exampleNative = "Инфекция была iatrogenic: пациент заразился через плохо очищенный хирургический инструмент.",
            pos = "adjective", semanticGroup = "medicine_rare_concepts", fillInBlankExclusions = listOf(32317L),
            fillInBlankDistractors = listOf("idiopathic", "pathognomonic", "congenital", "hereditary", "genetic", "innate", "ancestral", "prenatal", "menopausal", "parkinsonian", "psychological", "imaginary", "fictional", "seasonal", "dietary", "cosmetic"),
            quizConflicts = listOf(32317L)),

        WordEntity(id = 32317, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "idiopathic", transliteration = "[ˌɪdiəˈpæθɪk]", translation = "идиопатический (неясной причины)",
            definition = "Of unknown origin — the doctors cannot point to any specific cause.",
            definitionNative = "Возникший неизвестно отчего: врачи так и не нашли объяснения.",
            example = "No cause was ever found, so doctors called her seizures idiopathic.",
            exampleNative = "Причину так и не нашли, поэтому врачи назвали её приступы idiopathic.",
            pos = "adjective", semanticGroup = "medicine_rare_concepts", fillInBlankExclusions = listOf(32316L, 32320L),
            fillInBlankDistractors = listOf("iatrogenic", "pathognomonic", "parkinsonian", "hereditary", "congenital", "genetic", "contagious", "infectious", "viral", "allergic", "diabetic", "alcoholic", "traumatic", "vascular", "hormonal", "toxic"),
            quizConflicts = listOf(32316L)),

        WordEntity(id = 32318, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "prodrome", transliteration = "[ˈproʊˌdroʊm]", translation = "продром (предвестник болезни)",
            definition = "An early warning sign that comes before the full disease takes hold.",
            definitionNative = "Ранний сигнал, который появляется незадолго до самого приступа или недуга.",
            example = "Hours before each migraine, yawning and a stiff neck are the usual prodrome.",
            exampleNative = "За несколько часов до каждой мигрени обычный prodrome — зевота и скованность шеи.",
            pos = "noun", semanticGroup = "medicine_rare_concepts", fillInBlankExclusions = listOf(32319L),
            fillInBlankDistractors = listOf("sequela", "aftermath", "cure", "remedy", "treatment", "recovery", "diagnosis", "vaccine", "prescription", "painkiller", "antidote", "dose", "bandage", "autopsy", "discharge", "epilogue"),
            quizConflicts = listOf(32319L)),

        WordEntity(id = 32319, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sequela", transliteration = "[sɪˈkwilə]", translation = "последствие болезни или травмы (секвела)",
            definition = "A chronic problem that lingers after the acute illness is gone.",
            definitionNative = "Хроническая проблема, которая остаётся, когда острый период уже позади.",
            example = "Years after the brain injury, poor memory was its one lasting sequela.",
            exampleNative = "Спустя годы после травмы мозга плохая память осталась её единственным стойким sequela.",
            pos = "noun", semanticGroup = "medicine_rare_concepts", fillInBlankExclusions = listOf(32318L),
            fillInBlankDistractors = listOf("prodrome", "cause", "trigger", "warning", "omen", "cure", "remedy", "treatment", "antidote", "vaccine", "diagnosis", "prescription", "biopsy", "operation", "preparation", "rehearsal"),
            quizConflicts = listOf(32318L)),

        WordEntity(id = 32320, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "pathognomonic", transliteration = "[ˌpæθəɡnəˈmɑnɪk]", translation = "патогномоничный (специфический для болезни)",
            definition = "So specific to one disease that finding it alone confirms the diagnosis.",
            definitionNative = "Встречающийся только при одном недуге и потому сразу подтверждающий диагноз.",
            example = "This rash is pathognomonic: it occurs in one disease only and confirms the diagnosis.",
            exampleNative = "Эта сыпь pathognomonic: она бывает только при одной болезни и подтверждает диагноз.",
            pos = "adjective", semanticGroup = "medicine_rare_concepts", fillInBlankExclusions = listOf(32316L, 32317L),
            fillInBlankDistractors = listOf("idiopathic", "iatrogenic", "nonspecific", "inconclusive", "ambiguous", "misleading", "meaningless", "irrelevant", "questionable", "vague", "common", "widespread", "ordinary", "commonplace", "imaginary", "cosmetic")),

        // ── medicine_rare_procedures (5) ──────────────────────────────────

        WordEntity(id = 32321, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "venesection", transliteration = "[ˌvɛnəˈsɛkʃən]", translation = "кровопускание (венесекция)",
            definition = "Opening a vein to let out blood as a treatment, once used for almost every illness.",
            definitionNative = "Лечебный приём прошлого: лекарь вскрывал сосуд на руке больного над чашей.",
            example = "The old doctor believed in venesection: he cut a vein to let out bad blood.",
            exampleNative = "Старый врач верил в venesection: он вскрывал вену, чтобы выпустить дурную кровь.",
            pos = "noun", semanticGroup = "medicine_rare_procedures", fillInBlankExclusions = listOf(32322L, 32323L, 32324L, 32325L),
            fillInBlankDistractors = listOf("cautery", "trephination", "amputation", "anaesthesia", "vaccination", "acupuncture", "homeopathy", "hypnosis", "massage", "aromatherapy", "herbalism", "fasting", "astrology", "prayer", "meditation", "hygiene"),
            quizConflicts = listOf(32323L, 32324L, 32325L)),

        WordEntity(id = 32322, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "trephination", transliteration = "[ˌtrɛfɪˈneɪʃən]", translation = "трепанация (вскрытие черепа)",
            definition = "An ancient surgery of drilling a round hole through the bone of the skull.",
            definitionNative = "Древняя операция: в кости головы высверливали круглое отверстие.",
            example = "The hole in the ancient skull is clear evidence of trephination with a stone tool.",
            exampleNative = "Отверстие в древнем черепе — явное свидетельство trephination каменным инструментом.",
            pos = "noun", semanticGroup = "medicine_rare_procedures", fillInBlankExclusions = listOf(32321L, 32323L, 32324L, 32325L),
            fillInBlankDistractors = listOf("phlebotomy", "venesection", "cautery", "cupping", "amputation", "acupuncture", "vaccination", "massage", "hypnosis", "cremation", "dentistry", "tattooing", "shaving", "hairdressing", "pottery", "weaving")),

        WordEntity(id = 32323, setId = 323, languagePair = "en-ru", rarity = "EPIC",
            original = "phlebotomy", transliteration = "[fləˈbɑtəmi]", translation = "флеботомия (взятие крови из вены)",
            definition = "The medical procedure of drawing blood from a vein with a needle.",
            definitionNative = "Процедура, при которой медсестра набирает пробирку для анализа, вводя иглу в сгиб руки.",
            example = "The course in phlebotomy taught nurses to draw blood from a vein with a needle.",
            exampleNative = "Курс phlebotomy научил медсестёр брать кровь из вены иглой.",
            pos = "noun", semanticGroup = "medicine_rare_procedures", fillInBlankExclusions = listOf(32321L, 32322L, 32324L, 32325L),
            fillInBlankDistractors = listOf("cupping", "trephination", "cautery", "massage", "physiotherapy", "psychotherapy", "radiology", "dermatology", "dentistry", "optometry", "pharmacy", "nutrition", "hypnosis", "hairdressing", "cookery", "accounting"),
            quizConflicts = listOf(32321L)),

        WordEntity(id = 32324, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cautery", transliteration = "[ˈkɔtəri]", translation = "прижигание, каутеризация",
            definition = "Burning tissue with heat or electric current to stop bleeding or seal a wound.",
            definitionNative = "Способ остановить кровь: рану обрабатывают раскалённым железом или электрическим током.",
            example = "The surgeon used cautery with a hot iron to burn the wound closed.",
            exampleNative = "Хирург применил cautery раскалённым железом, чтобы закрыть рану.",
            pos = "noun", semanticGroup = "medicine_rare_procedures", fillInBlankExclusions = listOf(32321L, 32322L, 32323L, 32325L),
            fillInBlankDistractors = listOf("cupping", "phlebotomy", "trephination", "venesection", "acupuncture", "anaesthesia", "massage", "bandaging", "vaccination", "ultrasound", "ointment", "chemotherapy", "radiotherapy", "hypnosis", "homeopathy", "meditation"),
            quizConflicts = listOf(32321L, 32325L)),

        WordEntity(id = 32325, setId = 323, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cupping", transliteration = "[ˈkʌpɪŋ]", translation = "баночная терапия, постановка банок",
            definition = "An old treatment in which heated glass jars are placed on the skin to create suction.",
            definitionNative = "Народный приём: к спине приставляют нагретые стеклянные чашечки, и они присасываются.",
            example = "After cupping, the round marks from the glass jars stayed on her back for days.",
            exampleNative = "После cupping круглые следы от стеклянных банок оставались на её спине несколько дней.",
            pos = "noun", semanticGroup = "medicine_rare_procedures", fillInBlankExclusions = listOf(32321L, 32322L, 32323L, 32324L),
            fillInBlankDistractors = listOf("phlebotomy", "venesection", "trephination", "cautery", "acupuncture", "massage", "surgery", "physiotherapy", "radiotherapy", "vaccination", "hypnosis", "yoga", "meditation", "swimming", "sunbathing", "waxing"),
            quizConflicts = listOf(32321L, 32324L)),
    )
}
