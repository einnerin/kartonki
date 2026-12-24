package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Внешность и тело (L1, COMMON+UNCOMMON).
 *
 * Set 380: «Внешность и тело» — основы.
 *          Базовые черты лица, волосы и причёска, телосложение,
 *          отметины на коже и редко-используемые части тела.
 *
 * Тематический фокус — описание ВНЕШНОСТИ человека, а не части тела
 * как таковые. Базовые части (head/face/eye/nose/hand/leg…) уже
 * закрыты в set 3 «Медицина / Части тела» — здесь повтора нет.
 * Базовые прилагательные (tall/young/old/beautiful) живут в
 * set 6 «Лингвистика / Базовые прилагательные» — повтора нет.
 *
 * Cross-topic совпадения (тема «Внешность» vs другие — допустимо):
 *   - lips, teeth, palm, ankle, toe → части тела, не пересекающиеся с set 3
 *     (set 3 даёт lip ед.ч., tooth ед.ч., finger, foot, heel — но не их «соседей»).
 *   - mole — нет дублей в базе.
 *   - freckle/wrinkle/dimple/sunburn — кожа/метки, не пересекаются.
 *   - blonde/curly/bald/beard/ponytail — волосы и причёска, FREE.
 *   - slim/plump/skinny/muscular/slender — телосложение, FREE.
 *
 * Распределение редкости: 18 COMMON + 7 UNCOMMON — два смежных уровня A1/A2.
 *
 * SemanticGroups (5 × 5):
 *   appearance_face_features  — cheek, chin, forehead, eyebrow, eyelash
 *   appearance_hair           — blonde, curly, bald, beard, ponytail
 *   appearance_skin_marks     — freckle, wrinkle, mole, dimple, sunburn
 *   appearance_build          — slim, plump, skinny, muscular, slender
 *   appearance_body_parts     — lips, teeth, palm, ankle, toe
 *
 * Word IDs: setId × 100 + position (38001..38025).
 *
 * isFillInBlankSafe = true; fillInBlankExclusions пустые
 * (заполнятся через FILL_IN_BLANK pipeline).
 */
object WordDataEnglishAppearanceL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 380,
            languagePair = "en-ru",
            orderIndex = 380,
            name = "Внешность и тело",
            description = "Части тела и базовое описание человека",
            topic = "Внешность и тело",
            level = 1,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 380 — Внешность и тело: основы (L1, COMMON+UNCOMMON)         ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── appearance_face_features (5) ──────────────────────────────────

        WordEntity(id = 38001, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "cheek", transliteration = "[ʧik]", translation = "щека",
            definition = "The soft round part of the face below each eye.",
            definitionNative = "Мягкое округлое место на лице — под каждым глазом.",
            example = "A tear ran slowly down her cheek.",
            exampleNative = "По её cheek медленно скатилась слеза.",
            pos = "noun", semanticGroup = "appearance_face_features",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38002L, 38003L, 38004L, 38005L, 38014L),
            fillInBlankDistractors = listOf("forehead", "eyebrow", "eyelash", "ear", "ankle", "toe", "tongue", "shoulder", "wrist", "elbow", "thumb", "heel", "foot", "knee", "hip", "finger", "hand")),

        WordEntity(id = 38002, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "chin", transliteration = "[ʧɪn]", translation = "подбородок",
            definition = "The small part of the face just under the mouth.",
            definitionNative = "Небольшая часть лица — прямо под ртом.",
            example = "My grandad has a short white beard on his chin.",
            exampleNative = "У моего дедушки на chin короткая белая борода.",
            pos = "noun", semanticGroup = "appearance_face_features",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38001L, 38003L, 38004L, 38005L, 38009L, 38013L, 38015L, 38021L, 38023L, 38024L, 38025L),
            fillInBlankDistractors = listOf("forehead", "nose", "eyebrow", "eyelash", "ear", "tongue", "ankle", "toe", "elbow", "knee", "heel", "wrist", "shoulder", "thumb", "foot", "eye", "finger")),

        WordEntity(id = 38003, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "forehead", transliteration = "[ˈfɔrˌhɛd]", translation = "лоб",
            definition = "The flat part of the face above the eyes and below the hair.",
            definitionNative = "Ровная часть лица — над глазами и ниже линии волос.",
            example = "Mum put her hand on my forehead to check for a fever.",
            exampleNative = "Мама положила руку мне на forehead, чтобы проверить, нет ли температуры.",
            pos = "noun", semanticGroup = "appearance_face_features",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38001L, 38002L, 38004L, 38005L),
            fillInBlankDistractors = listOf("eyebrow", "eyelash", "nose", "ear", "lips", "teeth", "ankle", "toe", "tongue", "elbow", "knee", "heel", "thumb", "shoulder", "finger", "foot")),

        WordEntity(id = 38004, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "eyebrow", transliteration = "[ˈaɪˌbraʊ]", translation = "бровь",
            definition = "A short line of hair on the face, at the bottom of the forehead.",
            definitionNative = "Полоска коротких волосков над каждым глазом.",
            example = "She raised one eyebrow in surprise when she heard my story.",
            exampleNative = "Она удивлённо подняла одну eyebrow, когда услышала мою историю.",
            pos = "noun", semanticGroup = "appearance_face_features",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38001L, 38002L, 38003L, 38005L),
            fillInBlankDistractors = listOf("eyelash", "cheek", "chin", "forehead", "nose", "ear", "lip", "tongue", "beard", "wrinkle", "freckle", "tooth", "neck", "hip", "ankle", "mouth", "back", "heel"),
            quizConflicts = listOf(38005L)),

        WordEntity(id = 38005, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "eyelash", transliteration = "[ˈaɪˌlæʃ]", translation = "ресница",
            definition = "One of the short curved hairs that people often darken with mascara.",
            definitionNative = "Один из коротких волосков по краю века у глаза.",
            example = "Her eye hurt because there was a loose eyelash in it.",
            exampleNative = "У неё болел глаз, потому что туда попала выпавшая eyelash.",
            pos = "noun", semanticGroup = "appearance_face_features",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38001L, 38002L, 38003L, 38004L),
            fillInBlankDistractors = listOf("eyebrow", "eyelid", "cheek", "forehead", "chin", "beard", "ponytail", "freckle", "wrinkle", "dimple", "mole", "palm", "ankle", "toe", "tooth", "lip", "nose", "thumb", "heel"),
            quizConflicts = listOf(38004L)),

        // ── appearance_hair (5) ───────────────────────────────────────────

        WordEntity(id = 38006, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "blonde", transliteration = "[blɑnd]", translation = "светловолосый",
            definition = "Having pale yellow or golden hair on the head.",
            definitionNative = "С причёской цвета соломы, мёда или золота.",
            example = "My sister dyed her black hair, and now she is blonde.",
            exampleNative = "Моя сестра покрасила свои чёрные волосы, и теперь она blonde.",
            pos = "adjective", semanticGroup = "appearance_hair",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38007L, 38008L, 38016L, 38017L, 38018L, 38019L, 38020L),
            fillInBlankDistractors = listOf("bald", "curly", "slim", "plump", "skinny", "muscular", "slender", "freckled", "tall", "short", "wrinkled", "sunburnt", "strong", "heavy", "hungry", "thirsty", "married", "shy")),

        WordEntity(id = 38007, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "curly", transliteration = "[ˈkərli]", translation = "кудрявый",
            definition = "Forming round shapes — said about hair that twists into rings.",
            definitionNative = "Завивающийся в круглые витки — говорят о волосах в колечках.",
            example = "My hair is so curly that it makes little rings.",
            exampleNative = "Мои волосы такие curly, что завиваются в маленькие колечки.",
            pos = "adjective", semanticGroup = "appearance_hair",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38006L, 38008L),
            fillInBlankDistractors = listOf("straight", "blonde", "dark", "short", "thin", "flat", "smooth", "shiny", "greasy", "black", "red", "brown", "grey", "white", "dry", "clean", "dirty")),

        WordEntity(id = 38008, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "bald", transliteration = "[bɔld]", translation = "лысый",
            definition = "Having no hair, or almost no hair, on top of the head.",
            definitionNative = "Без волос на голове — или с очень небольшим их остатком.",
            example = "My grandad is bald — he has no hair on his head.",
            exampleNative = "Мой дедушка bald — у него нет волос на голове.",
            pos = "adjective", semanticGroup = "appearance_hair",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38006L, 38007L),
            fillInBlankDistractors = listOf("blonde", "curly", "hairy", "slim", "plump", "skinny", "muscular", "slender", "tall", "short", "young", "strong", "happy", "rich", "kind", "shy", "polite", "heavy")),

        WordEntity(id = 38009, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "beard", transliteration = "[bɪrd]", translation = "борода",
            definition = "The hair that grows on a man's chin and lower face.",
            definitionNative = "Волосы у мужчины на нижней части лица — под ртом и на щеках.",
            example = "Santa Claus is famous for his long white beard.",
            exampleNative = "Санта-Клаус известен своей длинной белой beard.",
            pos = "noun", semanticGroup = "appearance_hair",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38010L),
            fillInBlankDistractors = listOf("ponytail", "fringe", "eyebrow", "eyelash", "chin", "cheek", "forehead", "nose", "neck", "tongue", "finger", "toe", "ankle", "tail", "tattoo", "ear", "palm", "skirt")),

        WordEntity(id = 38010, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "ponytail", transliteration = "[ˈpoʊniˌteɪl]", translation = "хвост (причёска)",
            definition = "A bunch of hair tied at the back of the head with a band.",
            definitionNative = "Пучок волос, завязанный сзади резинкой или лентой.",
            example = "She pulled her long hair back into a high ponytail with an elastic band.",
            exampleNative = "Она собрала длинные волосы сзади в высокий ponytail с помощью резинки.",
            pos = "noun", semanticGroup = "appearance_hair",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38009L),
            fillInBlankDistractors = listOf("fringe", "beard", "moustache", "eyebrow", "eyelash", "forehead", "freckle", "wrinkle", "dimple", "mole", "comb", "hairbrush", "hairdryer", "haircut", "necklace", "earring", "collar", "mirror", "heel")),

        // ── appearance_skin_marks (5) ─────────────────────────────────────

        WordEntity(id = 38011, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "freckle", transliteration = "[ˈfrɛkəl]", translation = "веснушка",
            definition = "A small light brown spot on the skin, often after sunlight.",
            definitionNative = "Маленькая светло-коричневая точка на коже — часто от солнца.",
            example = "Every summer I get a new brown freckle on my nose.",
            exampleNative = "Каждое лето у меня на носу появляется новая коричневая freckle.",
            pos = "noun", semanticGroup = "appearance_skin_marks",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38012L, 38013L, 38014L, 38015L),
            fillInBlankDistractors = listOf("wrinkle", "dimple", "eyebrow", "eyelash", "beard", "moustache", "cheek", "chin", "forehead", "ponytail", "tooth", "toe", "ankle", "palm", "lip", "ear", "tongue", "finger", "nail"),
            quizConflicts = listOf(38013L)),

        WordEntity(id = 38012, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "wrinkle", transliteration = "[ˈrɪŋkəl]", translation = "морщина",
            definition = "A small line on the skin that appears as a person grows older.",
            definitionNative = "Маленькая линия на коже — появляется с возрастом.",
            example = "When Grandpa thinks hard, a deep wrinkle appears on his forehead.",
            exampleNative = "Когда дедушка сильно задумывается, у него на лбу появляется глубокая wrinkle.",
            pos = "noun", semanticGroup = "appearance_skin_marks",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38011L, 38013L, 38014L, 38015L),
            fillInBlankDistractors = listOf("freckle", "mole", "sunburn", "eyebrow", "eyelash", "beard", "moustache", "ponytail", "fringe", "tattoo", "tear", "tooth", "cheek", "chin", "lip", "palm", "ear", "nose")),

        WordEntity(id = 38013, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "mole", transliteration = "[moʊl]", translation = "родинка",
            definition = "A small dark round spot on the skin from birth or later in life.",
            definitionNative = "Маленькое тёмное округлое пятнышко на коже — с рождения или позже.",
            example = "The doctor checked the small dark mole on my back and said it was harmless.",
            exampleNative = "Врач осмотрел маленькую тёмную mole у меня на спине и сказал, что она неопасна.",
            pos = "noun", semanticGroup = "appearance_skin_marks",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38011L, 38012L, 38014L, 38015L),
            quizConflicts = listOf(38011L),
            fillInBlankDistractors = listOf("wrinkle", "eyebrow", "beard", "ponytail", "cheek", "chin", "forehead", "palm", "ankle", "lip", "toe", "tooth", "tongue", "elbow", "thumb", "knee", "heel")),

        WordEntity(id = 38014, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "dimple", transliteration = "[ˈdɪmpəl]", translation = "ямочка",
            definition = "A small soft hollow on a cheek that appears when someone smiles.",
            definitionNative = "Маленькая мягкая впадинка на щеке — появляется при улыбке.",
            example = "When she smiles, a cute dimple appears in her cheek.",
            exampleNative = "Когда она улыбается, у неё на щеке появляется милая dimple.",
            pos = "noun", semanticGroup = "appearance_skin_marks",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38011L, 38012L, 38013L, 38015L),
            fillInBlankDistractors = listOf("freckle", "mole", "sunburn", "eyebrow", "eyelash", "chin", "forehead", "lip", "beard", "moustache", "ponytail", "fringe", "tooth", "ear", "nose", "ankle", "palm", "thumb", "toe")),

        WordEntity(id = 38015, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "sunburn", transliteration = "[ˈsənˌbərn]", translation = "солнечный ожог",
            definition = "Red sore skin you get after staying outside too long on a hot bright day.",
            definitionNative = "Красная болезненная кожа — если долго лежать на пляже в жару без крема.",
            example = "Too much sun gave me a painful sunburn on my back.",
            exampleNative = "Из-за избытка солнца у меня на спине появился болезненный sunburn.",
            pos = "noun", semanticGroup = "appearance_skin_marks",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38011L, 38012L, 38013L, 38014L),
            fillInBlankDistractors = listOf("wrinkle", "dimple", "bruise", "scar", "tattoo", "piercing", "bite", "cut", "haircut", "beard", "moustache", "ponytail", "eyebrow", "eyelash", "tooth", "toe", "ankle", "palm", "forehead")),

        // ── appearance_build (5) ──────────────────────────────────────────

        WordEntity(id = 38016, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "slim", transliteration = "[slɪm]", translation = "стройный",
            definition = "Having a thin and pleasant body shape — not heavy at all.",
            definitionNative = "С тонкой, пропорциональной фигурой — без лишнего веса.",
            example = "My sister is slim: not too thin and not too heavy.",
            exampleNative = "Моя сестра slim: не слишком худая и не слишком полная.",
            pos = "adjective", semanticGroup = "appearance_build",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38017L, 38018L, 38019L, 38020L),
            fillInBlankDistractors = listOf("skinny", "plump", "bald", "blonde", "curly", "tall", "short", "huge", "freckled", "wrinkled", "old", "young", "hungry", "rich", "shy", "clever", "loud", "lazy", "tired"),
            quizConflicts = listOf(38018L, 38020L)),

        WordEntity(id = 38017, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "plump", transliteration = "[pləmp]", translation = "пухлый",
            definition = "Pleasantly full and round in the body — soft and a bit heavy.",
            definitionNative = "Приятно округлый телом — мягкий и немного полный.",
            example = "The baby's arms are so plump that there are soft folds at the wrists.",
            exampleNative = "Ручки у малыша такие plump, что на запястьях мягкие складочки.",
            pos = "adjective", semanticGroup = "appearance_build",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38016L, 38018L, 38019L, 38020L),
            fillInBlankDistractors = listOf("skinny", "slim", "slender", "thin", "bony", "muscular", "hairy", "strong", "weak", "long", "freckled", "pale", "bald", "curly", "blonde", "cold", "straight", "clean", "warm")),

        WordEntity(id = 38018, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "skinny", transliteration = "[ˈskɪni]", translation = "очень худой",
            definition = "Very thin in the body — almost too thin, with little flesh.",
            definitionNative = "Такой тонкий телом, что почти видны рёбра.",
            example = "The street cat was so skinny that we could see its ribs.",
            exampleNative = "Уличный кот был такой skinny, что мы видели его рёбра.",
            pos = "adjective", semanticGroup = "appearance_build",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38006L, 38008L, 38016L, 38017L, 38019L, 38020L),
            fillInBlankDistractors = listOf("plump", "muscular", "heavy", "fat", "big", "strong", "hairy", "fluffy", "curly", "blonde", "tall", "clever", "friendly", "angry", "shy", "lazy", "noisy", "dirty"),
            quizConflicts = listOf(38016L, 38020L)),

        WordEntity(id = 38019, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "muscular", transliteration = "[ˈməskjələr]", translation = "мускулистый",
            definition = "Having a strong body with big, well-developed arms, chest and legs.",
            definitionNative = "Сильный телом — с заметными, хорошо развитыми руками и ногами.",
            example = "Years of lifting weights made his arms big and muscular.",
            exampleNative = "Годы силовых тренировок сделали его руки большими и muscular.",
            pos = "adjective", semanticGroup = "appearance_build",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38006L, 38008L, 38016L, 38017L, 38018L, 38020L),
            fillInBlankDistractors = listOf("skinny", "slim", "slender", "plump", "thin", "bony", "weak", "flabby", "bald", "curly", "blonde", "wrinkled", "freckled", "pale", "hairy", "short", "shy", "lazy", "soft")),

        WordEntity(id = 38020, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "slender", transliteration = "[ˈslɛndər]", translation = "тонкий, изящный",
            definition = "Pleasingly thin and graceful — usually said in a kind way.",
            definitionNative = "Худощавый и грациозный — обычно говорят с одобрением.",
            example = "Only her slender fingers could fit into the narrow jar.",
            exampleNative = "Только её slender пальцы могли пролезть в узкую банку.",
            pos = "adjective", semanticGroup = "appearance_build",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38016L, 38017L, 38018L, 38019L),
            fillInBlankDistractors = listOf("plump", "muscular", "chubby", "thick", "fat", "broad", "wide", "swollen", "heavy", "round", "big", "large", "huge", "giant", "enormous", "clumsy", "bald", "curly"),
            quizConflicts = listOf(38016L, 38018L)),

        // ── appearance_body_parts (5) ─────────────────────────────────────

        WordEntity(id = 38021, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "lips", transliteration = "[lɪps]", translation = "губы",
            definition = "The two soft edges around the opening of the mouth.",
            definitionNative = "Два мягких края вокруг рта.",
            example = "He put the flute to his lips and began to play.",
            exampleNative = "Он поднёс флейту к lips и начал играть.",
            pos = "noun", semanticGroup = "appearance_body_parts",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38001L, 38022L, 38023L, 38024L, 38025L),
            fillInBlankDistractors = listOf("cheeks", "eyebrows", "eyelashes", "ears", "eyes", "ankles", "toes", "knees", "feet", "elbows", "shoulders", "heels", "legs", "hips", "nails", "freckles", "moles", "wrinkles")),

        WordEntity(id = 38022, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "teeth", transliteration = "[tiθ]", translation = "зубы",
            definition = "The hard white parts inside the mouth used to bite and chew food.",
            definitionNative = "Твёрдые белые части во рту — ими откусывают и пережёвывают еду.",
            example = "A crocodile has a lot of sharp teeth in its mouth.",
            exampleNative = "У крокодила в пасти много острых teeth.",
            pos = "noun", semanticGroup = "appearance_body_parts",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38010L, 38021L, 38023L, 38024L, 38025L),
            fillInBlankDistractors = listOf("lips", "cheeks", "ears", "eyes", "eyebrows", "eyelashes", "palms", "toes", "claws", "nails", "fingers", "ankles", "feet", "legs", "knees", "shoulders", "elbows", "wrinkles", "freckles")),

        WordEntity(id = 38023, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "palm", transliteration = "[pɑm]", translation = "ладонь",
            definition = "The flat inside part of the hand between the wrist and fingers.",
            definitionNative = "Ровная внутренняя часть руки — между запястьем и пальцами.",
            example = "She held a tiny seashell in the palm of her hand.",
            exampleNative = "Она держала на palm крошечную ракушку.",
            pos = "noun", semanticGroup = "appearance_body_parts",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38021L, 38022L, 38024L, 38025L),
            fillInBlankDistractors = listOf("ankle", "toe", "cheek", "chin", "forehead", "eyebrow", "lips", "elbow", "knee", "neck", "shoulder", "ear", "nose", "tooth", "tongue", "foot", "hip")),

        WordEntity(id = 38024, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "ankle", transliteration = "[ˈæŋkəl]", translation = "лодыжка",
            definition = "The thin part of the leg that joins the foot below.",
            definitionNative = "Тонкая часть ноги — соединяет ступню с голенью.",
            example = "He twisted his ankle while running down the wet stone steps.",
            exampleNative = "Он подвернул ankle, сбегая по мокрым каменным ступенькам.",
            pos = "noun", semanticGroup = "appearance_body_parts",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38021L, 38022L, 38023L, 38025L),
            fillInBlankDistractors = listOf("chin", "cheek", "forehead", "palm", "eyebrow", "eyelash", "nose", "ear", "tooth", "tongue", "eye", "stomach", "skin", "nail", "freckle", "mole", "dimple", "wrinkle")),

        WordEntity(id = 38025, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "toe", transliteration = "[toʊ]", translation = "палец ноги",
            definition = "One of the five small parts at the front end of each foot.",
            definitionNative = "Одна из пяти маленьких подвижных частей на конце ступни.",
            example = "My big toe sticks out of a hole in my sock.",
            exampleNative = "Мой большой toe торчит из дырки в носке.",
            pos = "noun", semanticGroup = "appearance_body_parts",
            isFillInBlankSafe = true, fillInBlankExclusions = listOf(38021L, 38022L, 38023L, 38024L),
            fillInBlankDistractors = listOf("thumb", "palm", "chin", "cheek", "forehead", "elbow", "knee", "nose", "ear", "eyebrow", "shoulder", "tongue", "tooth", "lip", "beard", "eye", "hand", "neck", "stomach")),
    )
}
