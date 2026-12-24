package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Внешность и тело (L4, профессиональный / C1).
 *
 * Set 383: «Внешность и тело» — медицинский / анатомический регистр.
 *          Лексика, которую используют врачи, антропологи, художники-
 *          портретисты и судебные эксперты: соматотипы, тонкая анатомия
 *          лица и черепа, кожные состояния и опорно-двигательная ось.
 *
 * Параллельные сеты того же топика:
 *   - set 380 (L1): cheek, chin, forehead, eyebrow, eyelash, blonde,
 *     curly, bald, beard, ponytail, freckle, wrinkle, mole, dimple,
 *     sunburn, slim, plump, skinny, muscular, slender, lips, teeth,
 *     palm, ankle, toe.
 *   - set 381 (L2): bun, braid, fringe, sideburns, stubble, grin,
 *     smirk, scowl, glare, wink, burly, stocky, chubby, scrawny, brawny,
 *     whisker, nape, blush, cleft, gap, tattoo, piercing, crease,
 *     birthmark, wart.
 *   - set 382 (L3): hairline, lobe, eyelid, nostril, brow, collarbone,
 *     knuckle, temple, jaw, biceps, hourglass, athletic, petite, wiry,
 *     curvaceous, freckled, acne, tanned, olive, ruddy, groomed,
 *     dishevelled, polished, scruffy, dapper.
 *
 * L4-фокус (профессиональный, медико-анатомический):
 *   соматотипы (mesomorph/ectomorph/endomorph/hirsute/cherubic),
 *   тонкая анатомия лица (philtrum/columella/vermilion/nasolabial/
 *   periorbital), скелет черепа и зубочелюстная система (prognathism/
 *   malocclusion/supraorbital/cleft palate/ptosis), кожно-волосяные
 *   состояния и слёзный аппарат (melanocyte/alopecia/vitiligo/
 *   dermatoglyphic/lacrimal), опорно-двигательная ось (contralateral/
 *   scapular/deltoid/clavicular/gluteal).
 *
 * Cross-topic совпадений нет — grep по WordData*.kt чистый
 * (включая `cleft palate` — отдельная фраза, set 381 содержит
 * только `cleft` как ямочка на подбородке).
 *
 * Распределение редкости: 8 RARE + 17 EPIC — два смежных уровня B2/C1.
 *   RARE — широко известные медицинские прилагательные, попадающиеся
 *   в популярной анатомии (nasolabial, periorbital, supraorbital,
 *   lacrimal, scapular, deltoid, clavicular, gluteal).
 *   EPIC — узкоспециальная терминология врачебного / научного регистра.
 *
 * SemanticGroups (5 × 5):
 *   appearance_anthropometry        — mesomorph, ectomorph, endomorph,
 *                                     hirsute, cherubic
 *   appearance_face_anatomy_med     — philtrum, columella, vermilion,
 *                                     nasolabial, periorbital
 *   appearance_skull_jaw            — prognathism, malocclusion,
 *                                     supraorbital, cleft palate, ptosis
 *   appearance_skin_conditions      — melanocyte, alopecia, vitiligo,
 *                                     dermatoglyphic, lacrimal
 *   appearance_musculoskeletal      — contralateral, scapular, deltoid,
 *                                     clavicular, gluteal
 *
 * Word IDs: setId × 100 + position (38301..38325).
 *
 * isFillInBlankSafe / fillInBlankExclusions — не задаём; FILL_IN_BLANK
 * pipeline (см. `docs/claude/fill-in-blank-pipeline.md`) заполнит
 * exclusion-списки автоматически после прохода LLM.
 */
object WordDataEnglishAppearanceL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 383,
            languagePair = "en-ru",
            orderIndex = 383,
            name = "Внешность и тело",
            description = "Медицинская анатомия и типология телосложения",
            topic = "Внешность и тело",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 383 — Внешность и тело: профессиональный (L4, RARE+EPIC)    ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── appearance_anthropometry (5) ──────────────────────────────────

        WordEntity(id = 38301, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "mesomorph",
            transliteration = "[ˈmɛzəˌmɔrf]",
            translation = "мезоморф",
            definition = "A person who is naturally muscular and broad-shouldered — like many boxers.",
            definitionNative = "Человек, мускулистый и широкоплечий от природы, — как многие боксёры.",
            example = "A typical mesomorph is lean, with broad shoulders, and builds muscle without much effort.",
            exampleNative = "Типичный mesomorph подтянутый, с широкими плечами, и мышцы он наращивает без особых усилий.",
            pos = "noun", semanticGroup = "appearance_anthropometry", fillInBlankExclusions = listOf(38302L, 38303L),
            fillInBlankDistractors = listOf("ectomorph", "endomorph", "jockey", "ballerina", "pensioner", "beginner", "toddler", "newborn", "baby", "smoker", "bookworm", "hermit", "librarian", "vegetarian", "accountant", "insomniac"),
            quizConflicts = listOf(38302L, 38303L)),

        WordEntity(id = 38302, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "ectomorph",
            transliteration = "[ˈɛktəˌmɔrf]",
            translation = "эктоморф",
            definition = "A person who is naturally lean with long arms and legs — like many marathon runners.",
            definitionNative = "Человек, худой от природы, с длинными конечностями, — как многие марафонцы.",
            example = "He is a true ectomorph: tall, thin, with long arms and legs.",
            exampleNative = "Он настоящий ectomorph: высокий, худой, с длинными руками и ногами.",
            pos = "noun", semanticGroup = "appearance_anthropometry", fillInBlankExclusions = listOf(38303L),
            fillInBlankDistractors = listOf("mesomorph", "endomorph", "bodybuilder", "wrestler", "weightlifter", "heavyweight", "boxer", "jockey", "bodyguard", "blacksmith", "lumberjack", "toddler", "newborn", "baby", "hobbit", "gnome"),
            quizConflicts = listOf(38301L, 38303L)),

        WordEntity(id = 38303, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "endomorph",
            transliteration = "[ˈɛndəˌmɔrf]",
            translation = "эндоморф",
            definition = "A person who is naturally soft and round in build and gains weight easily.",
            definitionNative = "Человек мягкого, округлого сложения, который легко набирает вес.",
            example = "Soft and rounded by nature, the endomorph puts on weight more easily than others.",
            exampleNative = "Мягкий и округлый от природы, endomorph набирает вес легче других.",
            pos = "noun", semanticGroup = "appearance_anthropometry", fillInBlankExclusions = listOf(38302L),
            fillInBlankDistractors = listOf("ectomorph", "mesomorph", "marathoner", "jockey", "ballerina", "bodybuilder", "sprinter", "gymnast", "weightlifter", "cyclist", "skeleton", "climber", "boxer", "triathlete", "hurdler", "acrobat"),
            quizConflicts = listOf(38301L, 38302L)),

        WordEntity(id = 38304, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "hirsute",
            transliteration = "[ˈhɜrsut]",
            translation = "волосатый (мед.)",
            definition = "Having a lot of body hair — used in books and medicine.",
            definitionNative = "Густо покрытый растительностью на теле или лице — о человеке.",
            example = "He was so hirsute that thick dark hair covered his arms and back.",
            exampleNative = "Он был таким hirsute, что густые тёмные волосы покрывали его руки и спину.",
            pos = "adjective", semanticGroup = "appearance_anthropometry", fillInBlankExclusions = listOf(38305L),
            fillInBlankDistractors = listOf("bald", "hairless", "clean-shaven", "beardless", "smooth", "shaven", "cherubic", "skinny", "pale", "tanned", "freckled", "muscular", "slim", "wrinkled", "toothless", "tall", "youthful")),

        WordEntity(id = 38305, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "cherubic",
            transliteration = "[ʧəˈrubɪk]",
            translation = "ангельский, херувимский",
            definition = "Having a sweet round face — like a small angel in old paintings.",
            definitionNative = "Милый, круглощёкий и невинный на вид — как малыш с крыльями на старых картинах.",
            example = "With his round pink cheeks and curls, the baby looked cherubic.",
            exampleNative = "С круглыми розовыми щеками и кудряшками малыш выглядел cherubic.",
            pos = "adjective", semanticGroup = "appearance_anthropometry", fillInBlankExclusions = listOf(38304L),
            fillInBlankDistractors = listOf("gaunt", "haggard", "bony", "wrinkled", "hirsute", "rugged", "skeletal", "bearded", "elderly", "hollow-cheeked", "sinister", "stern", "menacing", "ghostly", "fierce", "scary", "lanky")),

        // ── appearance_face_anatomy_med (5) ───────────────────────────────

        WordEntity(id = 38306, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "philtrum",
            transliteration = "[ˈfɪltrəm]",
            translation = "губной желобок",
            definition = "The small vertical groove on the upper lip below the nose.",
            definitionNative = "Маленькая вертикальная бороздка между носом и ртом.",
            example = "The artist drew the philtrum, the small groove between the nose and the mouth.",
            exampleNative = "Художник нарисовал philtrum — маленькую бороздку между носом и ртом.",
            pos = "noun", semanticGroup = "appearance_face_anatomy_med", fillInBlankExclusions = listOf(38307L, 38308L),
            fillInBlankDistractors = listOf("chin", "eyelid", "jaw", "temple", "cheekbone", "earlobe", "forehead", "eyebrow", "tongue", "palate", "collarbone", "knuckle", "navel", "spine", "elbow", "ankle", "shin", "heel"),
            quizConflicts = listOf(38307L, 38308L, 38309L)),

        WordEntity(id = 38307, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "columella",
            transliteration = "[ˌkɑljəˈmɛlə]",
            translation = "колумелла, кожная перегородка носа",
            definition = "The fleshy strip of skin between the two openings of the nose.",
            definitionNative = "Узкая мясистая полоска между ноздрями — видна, если смотреть снизу.",
            example = "The columella separates the two nostrils at the base of the nose.",
            exampleNative = "У основания носа columella разделяет две ноздри.",
            pos = "noun", semanticGroup = "appearance_face_anatomy_med", fillInBlankExclusions = listOf(38306L, 38308L),
            fillInBlankDistractors = listOf("philtrum", "eyelid", "jaw", "chin", "tongue", "earlobe", "cheekbone", "temple", "forehead", "eyebrow", "lip", "tonsil", "eyelash", "gum", "palate", "vermilion", "collarbone", "throat"),
            quizConflicts = listOf(38306L, 38309L)),

        WordEntity(id = 38308, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "vermilion",
            transliteration = "[vərˈmɪljən]",
            translation = "красная кайма губ",
            definition = "The red part of the lips — the area where people put lipstick.",
            definitionNative = "Яркая часть рта, на которую наносят помаду.",
            example = "She carefully filled in the vermilion of both lips with red lipstick.",
            exampleNative = "Она аккуратно закрасила красной помадой vermilion обеих губ.",
            pos = "noun", semanticGroup = "appearance_face_anatomy_med", fillInBlankExclusions = listOf(38306L, 38307L),
            fillInBlankDistractors = listOf("columella", "eyelid", "nostril", "jaw", "temple", "earlobe", "eyebrow", "eyelash", "cheekbone", "chin", "forehead", "palate", "gum", "pupil", "iris", "knuckle", "collarbone"),
            quizConflicts = listOf(38306L)),

        WordEntity(id = 38309, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "nasolabial",
            transliteration = "[ˌneɪzoʊˈleɪbiəl]",
            translation = "носогубный",
            definition = "Of the area between the side of the nose and the corner of the mouth.",
            definitionNative = "Относящийся к складке, которая идёт от ноздри к уголку рта.",
            example = "When you smile, the nasolabial folds between your nose and mouth look deeper.",
            exampleNative = "Когда улыбаешься, nasolabial складки между носом и ртом выглядят глубже.",
            pos = "adjective", semanticGroup = "appearance_face_anatomy_med", fillInBlankExclusions = listOf(38310L),
            fillInBlankDistractors = listOf("periorbital", "supraorbital", "lacrimal", "cranial", "dental", "ocular", "gluteal", "scapular", "clavicular", "abdominal", "spinal", "vocal", "pelvic", "cervical", "lumbar", "renal", "femoral", "tibial"),
            quizConflicts = listOf(38306L, 38307L)),

        WordEntity(id = 38310, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "periorbital",
            transliteration = "[ˌpɛriˈɔrbɪtəl]",
            translation = "периорбитальный, окологлазничный",
            definition = "Of or near the area around the eye socket.",
            definitionNative = "Расположенный вокруг органа зрения — там, где бывают синяки от недосыпа.",
            example = "Dark periorbital circles around the eyes often appear after a sleepless night.",
            exampleNative = "Тёмные periorbital круги вокруг глаз часто появляются после бессонной ночи.",
            pos = "adjective", semanticGroup = "appearance_face_anatomy_med", fillInBlankExclusions = listOf(38309L),
            fillInBlankDistractors = listOf("nasolabial", "nasal", "dental", "gluteal", "scapular", "clavicular", "abdominal", "spinal", "pelvic", "lumbar", "femoral", "renal", "tibial", "vocal", "cardiac", "thoracic", "dermatoglyphic", "plantar"),
            quizConflicts = listOf(38320L, 38313L, 38315L)),

        // ── appearance_skull_jaw (5) ──────────────────────────────────────

        WordEntity(id = 38311, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "prognathism",
            transliteration = "[ˈprɑɡnəθɪzəm]",
            translation = "прогнатизм",
            definition = "A condition where one or both jaws stick forward more than usual.",
            definitionNative = "Состояние, при котором одна или обе челюсти заметно выступают вперёд.",
            example = "Both his jaws stick forward slightly because he has mild prognathism.",
            exampleNative = "Обе его челюсти немного выступают вперёд, потому что у него лёгкий prognathism.",
            pos = "noun", semanticGroup = "appearance_skull_jaw", fillInBlankExclusions = listOf(38312L, 38314L, 38315L, 38317L),
            fillInBlankDistractors = listOf("ptosis", "alopecia", "vitiligo", "acne", "eczema", "rosacea", "dandruff", "asthma", "anaemia", "deafness", "insomnia", "baldness", "hay fever", "diabetes", "scoliosis", "short-sightedness", "sunburn", "backache"),
            quizConflicts = listOf(38312L)),

        WordEntity(id = 38312, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "malocclusion",
            transliteration = "[ˌmæləˈkluʒən]",
            translation = "неправильный прикус",
            definition = "A condition where the upper and lower teeth do not meet correctly.",
            definitionNative = "Состояние, при котором верхние и нижние зубы плохо смыкаются.",
            example = "The orthodontist fitted braces on the boy's teeth to correct his malocclusion.",
            exampleNative = "Ортодонт поставил мальчику на зубы брекеты, чтобы исправить его malocclusion.",
            pos = "noun", semanticGroup = "appearance_skull_jaw", fillInBlankExclusions = listOf(38311L, 38314L, 38315L),
            fillInBlankDistractors = listOf("ptosis", "alopecia", "vitiligo", "acne", "squint", "stammer", "deafness", "short-sightedness", "baldness", "insomnia", "asthma", "eczema", "anaemia", "dandruff", "diabetes", "hay fever", "obesity", "arthritis"),
            quizConflicts = listOf(38314L, 38311L)),

        WordEntity(id = 38313, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "supraorbital",
            transliteration = "[ˌsupraˈɔrbɪtəl]",
            translation = "надглазничный",
            definition = "Of the bony ridge just above the eye socket.",
            definitionNative = "Относящийся к костному валику черепа, на котором растут брови.",
            example = "The skull had a thick supraorbital ridge just above the eye sockets.",
            exampleNative = "У черепа был толстый supraorbital валик прямо над глазницами.",
            pos = "adjective", semanticGroup = "appearance_skull_jaw",
            fillInBlankDistractors = listOf("nasolabial", "nasal", "dental", "lacrimal", "cervical", "vertebral", "gluteal", "scapular", "clavicular", "pelvic", "lumbar", "abdominal", "spinal", "femoral", "tibial", "thoracic", "plantar", "vocal"),
            quizConflicts = listOf(38310L)),

        WordEntity(id = 38314, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "cleft palate",
            transliteration = "[ˈklɛft ˈpælət]",
            translation = "расщелина нёба",
            definition = "A birth condition where the roof of the mouth has an open split.",
            definitionNative = "Врождённая особенность: верхний свод рта не сросся до конца.",
            example = "Surgeons repaired the baby's cleft palate by closing the gap in his mouth.",
            exampleNative = "Хирурги исправили малышу cleft palate, закрыв щель во рту.",
            pos = "noun", semanticGroup = "appearance_skull_jaw", fillInBlankExclusions = listOf(38311L, 38312L, 38315L),
            fillInBlankDistractors = listOf("torn eyelid", "blocked nostril", "inner ear", "ear canal", "tear duct", "heart valve", "broken rib", "burst appendix", "hip joint", "spinal cord", "shoulder blade", "club foot", "ankle bone", "broken wrist", "shin bone", "collarbone", "kneecap", "kidney"),
            quizConflicts = listOf(38312L)),

        WordEntity(id = 38315, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "ptosis",
            transliteration = "[ˈtoʊsɪs]",
            translation = "птоз, опущение века",
            definition = "A medical condition where the upper eyelid droops down lower than normal.",
            definitionNative = "Медицинское состояние: глаз полузакрыт, потому что складка над ним обвисает.",
            example = "Because of ptosis, his left upper eyelid droops and half covers the eye.",
            exampleNative = "Из-за ptosis его левое верхнее веко опускается и наполовину закрывает глаз.",
            pos = "noun", semanticGroup = "appearance_skull_jaw", fillInBlankExclusions = listOf(38311L, 38312L, 38314L),
            fillInBlankDistractors = listOf("alopecia", "vitiligo", "malocclusion", "prognathism", "acne", "baldness", "deafness", "dandruff", "asthma", "anaemia", "arthritis", "scoliosis", "toothache", "heartburn", "backache", "indigestion"),
            quizConflicts = listOf(38310L)),

        // ── appearance_skin_conditions (5) ────────────────────────────────

        WordEntity(id = 38316, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "melanocyte",
            transliteration = "[məˈlænəˌsaɪt]",
            translation = "меланоцит",
            definition = "A skin cell that makes the dark colour of skin, hair and eyes.",
            definitionNative = "Клетка, вырабатывающая тёмный пигмент кожи, волос и глаз.",
            example = "Sunlight makes each melanocyte produce more pigment to protect the skin.",
            exampleNative = "Солнечный свет заставляет каждый melanocyte вырабатывать больше пигмента для защиты кожи.",
            pos = "noun", semanticGroup = "appearance_skin_conditions", fillInBlankExclusions = listOf(38317L, 38318L),
            fillInBlankDistractors = listOf("neuron", "platelet", "nerve", "eyelash", "eyelid", "nostril", "tendon", "ligament", "muscle", "artery", "vein", "joint", "tonsil", "bone", "tooth", "kidney", "lung", "knuckle"),
            quizConflicts = listOf(38318L)),

        WordEntity(id = 38317, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "alopecia",
            transliteration = "[ˌæləˈpiʃə]",
            translation = "алопеция, облысение",
            definition = "A medical condition where hair falls out in patches or all over.",
            definitionNative = "Медицинское состояние — выпадение волос участками или сплошь.",
            example = "He wears a cap because alopecia has left bald patches on his head.",
            exampleNative = "Он носит кепку, потому что из-за alopecia у него на голове появились проплешины.",
            pos = "noun", semanticGroup = "appearance_skin_conditions", fillInBlankExclusions = listOf(38316L, 38318L),
            fillInBlankDistractors = listOf("vitiligo", "ptosis", "malocclusion", "prognathism", "short-sightedness", "deafness", "asthma", "insomnia", "arthritis", "toothache", "backache", "heartburn", "hay fever", "scoliosis", "obesity", "indigestion"),
            quizConflicts = listOf(38318L)),

        WordEntity(id = 38318, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "vitiligo",
            transliteration = "[ˌvɪtəˈlaɪɡoʊ]",
            translation = "витилиго",
            definition = "A skin condition where some areas lose colour and turn pale white.",
            definitionNative = "Кожное состояние — отдельные участки теряют пигмент и белеют.",
            example = "The white patches on her hands are a sign of vitiligo.",
            exampleNative = "Белые пятна на её руках — признак vitiligo.",
            pos = "noun", semanticGroup = "appearance_skin_conditions", fillInBlankExclusions = listOf(38316L, 38317L),
            fillInBlankDistractors = listOf("alopecia", "ptosis", "malocclusion", "prognathism", "acne", "baldness", "dandruff", "asthma", "deafness", "insomnia", "arthritis", "toothache", "obesity", "short-sightedness", "hay fever", "scoliosis", "heartburn", "backache"),
            quizConflicts = listOf(38316L, 38317L)),

        WordEntity(id = 38319, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "dermatoglyphic",
            transliteration = "[ˌdɜrmətoʊˈɡlɪfɪk]",
            translation = "дерматоглифический",
            definition = "Of the small ridge patterns on the skin of fingers, palms and soles.",
            definitionNative = "Относящийся к узорам тонких гребешков на пальцах, ладонях и ступнях.",
            example = "Police compared the dermatoglyphic patterns on the suspect's fingertips with those on the glass.",
            exampleNative = "Полиция сравнила dermatoglyphic узоры на пальцах подозреваемого с узорами на стакане.",
            pos = "adjective", semanticGroup = "appearance_skin_conditions", fillInBlankExclusions = listOf(38320L),
            fillInBlankDistractors = listOf("nasolabial", "periorbital", "supraorbital", "lacrimal", "clavicular", "scapular", "gluteal", "dental", "spinal", "abdominal", "vocal", "pelvic", "cardiac", "lumbar", "nasal", "renal", "digestive")),

        WordEntity(id = 38320, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "lacrimal",
            transliteration = "[ˈlækrəməl]",
            translation = "слёзный",
            definition = "Of the tiny glands and ducts that produce and carry tears.",
            definitionNative = "Относящийся к железам и протокам, которые увлажняют глаз и позволяют плакать.",
            example = "A blocked lacrimal duct made tears run down the baby's cheek all day.",
            exampleNative = "Из-за закупоренного lacrimal протока слёзы весь день текли у малыша по щеке.",
            pos = "adjective", semanticGroup = "appearance_skin_conditions", fillInBlankExclusions = listOf(38319L),
            fillInBlankDistractors = listOf("nasolabial", "supraorbital", "dental", "vocal", "pancreatic", "biliary", "digestive", "scapular", "gluteal", "clavicular", "abdominal", "spinal", "pelvic", "renal", "lumbar", "femoral", "cardiac", "thoracic"),
            quizConflicts = listOf(38310L)),

        // ── appearance_musculoskeletal (5) ────────────────────────────────

        WordEntity(id = 38321, setId = 383, languagePair = "en-ru", rarity = "EPIC",
            original = "contralateral",
            transliteration = "[ˌkɑntrəˈlætərəl]",
            translation = "контралатеральный, противоположный",
            definition = "On the opposite side of the body — like the left foot and the right hand.",
            definitionNative = "Расположенный на другой стороне тела — как левая нога по отношению к правой руке.",
            example = "The left side of the brain controls movement on the contralateral, right side of the body.",
            exampleNative = "Левое полушарие мозга управляет движениями на contralateral, правой стороне тела.",
            pos = "adjective", semanticGroup = "appearance_musculoskeletal", fillInBlankExclusions = listOf(38322L, 38323L, 38324L, 38325L),
            fillInBlankDistractors = listOf("ipsilateral", "scapular", "gluteal", "clavicular", "nasolabial", "periorbital", "supraorbital", "lacrimal", "dental", "spinal", "renal", "cardiac", "vocal", "digestive", "dermatoglyphic", "nasal")),

        WordEntity(id = 38322, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "scapular",
            transliteration = "[ˈskæpjələr]",
            translation = "лопаточный",
            definition = "Of the flat triangular bone on the upper back, behind the shoulder.",
            definitionNative = "Относящийся к плоской треугольной кости на верхней части спины.",
            example = "Pulling your shoulder blades together strengthens the scapular muscles of the upper back.",
            exampleNative = "Сведение лопаток укрепляет scapular мышцы верхней части спины.",
            pos = "adjective", semanticGroup = "appearance_musculoskeletal", fillInBlankExclusions = listOf(38321L, 38323L, 38324L, 38325L),
            fillInBlankDistractors = listOf("gluteal", "facial", "abdominal", "pelvic", "lumbar", "femoral", "tibial", "plantar", "nasolabial", "periorbital", "supraorbital", "lacrimal", "vocal", "cardiac", "nasal", "dental", "digestive"),
            quizConflicts = listOf(38323L, 38324L)),

        WordEntity(id = 38323, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "deltoid",
            transliteration = "[ˈdɛltɔɪd]",
            translation = "дельтовидная мышца",
            definition = "The thick triangular muscle that covers the top of each shoulder.",
            definitionNative = "Толстый треугольный мускул, который покрывает плечо сверху.",
            example = "Raising your arm to the side works the deltoid at the top of the shoulder.",
            exampleNative = "Подъём руки в сторону нагружает deltoid в верхней части плеча.",
            pos = "noun", semanticGroup = "appearance_musculoskeletal", fillInBlankExclusions = listOf(38321L, 38322L, 38324L, 38325L),
            fillInBlankDistractors = listOf("calf", "hamstring", "thigh", "buttock", "jaw", "diaphragm", "tongue", "shin", "abdomen", "hip", "eyelid", "ankle", "kneecap", "heel", "spine", "temple", "knuckle"),
            quizConflicts = listOf(38322L, 38324L)),

        WordEntity(id = 38324, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "clavicular",
            transliteration = "[kləˈvɪkjələr]",
            translation = "ключичный",
            definition = "Of the long thin bone that runs from the shoulder to the throat.",
            definitionNative = "Относящийся к длинной тонкой кости от плеча к горлу.",
            example = "The doctor felt along his collarbone and found a small clavicular fracture.",
            exampleNative = "Врач прощупал его ключицу и обнаружил небольшой clavicular перелом.",
            pos = "adjective", semanticGroup = "appearance_musculoskeletal", fillInBlankExclusions = listOf(38321L, 38322L, 38323L, 38325L),
            fillInBlankDistractors = listOf("femoral", "tibial", "nasal", "dental", "pelvic", "spinal", "cranial", "facial", "vertebral", "lumbar", "gluteal", "supraorbital", "periorbital", "abdominal", "lacrimal", "vocal", "plantar"),
            quizConflicts = listOf(38322L, 38323L)),

        WordEntity(id = 38325, setId = 383, languagePair = "en-ru", rarity = "RARE",
            original = "gluteal",
            transliteration = "[ˈɡlutiəl]",
            translation = "ягодичный",
            definition = "Of the large muscles that form the rounded shape of the buttocks.",
            definitionNative = "Относящийся к крупным мышцам, на которых мы сидим.",
            example = "Squats and lunges strengthen the gluteal muscles that we sit on.",
            exampleNative = "Приседания и выпады укрепляют gluteal мышцы, на которых мы сидим.",
            pos = "adjective", semanticGroup = "appearance_musculoskeletal", fillInBlankExclusions = listOf(38321L, 38322L, 38323L, 38324L),
            fillInBlankDistractors = listOf("deltoid", "facial", "abdominal", "scapular", "clavicular", "thoracic", "cervical", "plantar", "nasolabial", "periorbital", "supraorbital", "vocal", "nasal", "cardiac", "lacrimal", "dental", "ocular", "cranial")),
    )
}
