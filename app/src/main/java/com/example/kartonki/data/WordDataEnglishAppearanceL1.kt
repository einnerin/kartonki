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
            description = "Части лица и тела, причёски, борода и усы, приметы внешности",
            topic = "Внешность и тело",
            level = 1,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 380 — Внешность и тело: основы (L1, COMMON+UNCOMMON)         ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── appearance_face_features (5) ──────────────────────────────────

        WordEntity(id = 38001, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "cheek", transliteration = "[ʧik]", translation = "щека",
            definition = "The soft side of the face, between the nose and the ear.",
            definitionNative = "Мягкая часть лица: на морозе краснеет, а от улыбки округляется.",
            example = "A tear ran slowly from her eye down her cheek.",
            exampleNative = "Слеза медленно скатилась из глаза по её cheek.",
            pos = "noun", semanticGroup = "looks_face",
            quizConflicts = listOf(38002L, 38003L, 38021L),
            fillInBlankDistractors = listOf("elbow", "ankle", "thumb", "heel", "knee", "wrist", "toe", "hip", "spoon", "tongue", "eyebrow", "kneecap", "fingernail", "shadow", "bracelet")),

        WordEntity(id = 38002, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "chin", transliteration = "[ʧɪn]", translation = "подбородок",
            definition = "The part of the face just below the mouth.",
            definitionNative = "Часть лица под нижней губой: её подпирают рукой, когда задумались.",
            example = "Fasten the strap of your helmet under your chin.",
            exampleNative = "Застегни ремешок шлема под chin.",
            pos = "noun", semanticGroup = "looks_face",
            quizConflicts = listOf(38001L, 38006L, 38020L),
            fillInBlankDistractors = listOf("elbow", "ankle", "knee", "wrist", "eyebrow", "thumb", "shoulder", "stomach", "forehead", "pocket", "tongue", "eyelash", "foot", "pillow", "sleeve")),

        WordEntity(id = 38003, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "forehead", transliteration = "[ˈfɔrhɛd]", translation = "лоб",
            definition = "The part of the face above the eyes and below the hair.",
            definitionNative = "Часть лица над глазами: её морщат, когда думают.",
            example = "Mom put her hand on my forehead to check for a fever.",
            exampleNative = "Мама положила руку мне на forehead, чтобы проверить, нет ли температуры.",
            pos = "noun", semanticGroup = "looks_face",
            quizConflicts = listOf(38001L, 38004L, 38020L, 38021L),
            fillInBlankDistractors = listOf("elbow", "ankle", "heel", "toe", "thumb", "ponytail", "haircut", "sleeve", "backpack", "notebook", "sock", "pocket", "eyelash", "homework", "kneecap")),

        WordEntity(id = 38004, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "eyebrow", transliteration = "[ˈaɪˌbraʊ]", translation = "бровь",
            definition = "A short line of hair on the face, at the bottom of the forehead.",
            definitionNative = "Полоска коротких волосков над каждым глазом.",
            example = "She raised one eyebrow in surprise when she heard my story.",
            exampleNative = "Она удивлённо подняла одну eyebrow, когда услышала мою историю.",
            pos = "noun", semanticGroup = "looks_face",
            quizConflicts = listOf(38003L, 38005L),
            fillInBlankDistractors = listOf("tongue", "nose", "stomach", "throat", "freckle", "tooth", "waist", "neck", "beard", "spine", "haircut", "mouth", "skeleton", "ponytail", "brain")),

        WordEntity(id = 38005, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "eyelash", transliteration = "[ˈaɪˌlæʃ]", translation = "ресница",
            definition = "One of the tiny curved hairs that many people make black with makeup.",
            definitionNative = "Волосок на краю века: такие красят тушью.",
            example = "Her eye hurt because there was a loose eyelash in it.",
            exampleNative = "У неё болел глаз, потому что туда попала выпавшая eyelash.",
            pos = "noun", semanticGroup = "looks_face",
            quizConflicts = listOf(38004L),
            fillInBlankDistractors = listOf("elbow", "tongue", "shoulder", "cheek", "chin", "wrist", "lip", "nose", "ear", "neck", "shoelace", "sweater", "drawer", "wheel", "doorbell")),

        // ── appearance_hair (5) ───────────────────────────────────────────

        WordEntity(id = 38006, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "beard", transliteration = "[bɪrd]", translation = "борода",
            definition = "The hair that grows on a man's chin and cheeks.",
            definitionNative = "Растёт у мужчин на нижней части лица; у Деда Мороза она длинная и белая.",
            example = "Santa Claus is famous for his long white beard.",
            exampleNative = "Санта-Клаус известен своей длинной белой beard.",
            pos = "noun", semanticGroup = "looks_hair",
            quizConflicts = listOf(38002L, 38022L),
            fillInBlankDistractors = listOf("tail", "tongue", "skirt", "neck", "nose", "finger", "ponytail", "toe", "forehead", "dress", "umbrella", "boat", "guitar", "pencil", "fence")),

        WordEntity(id = 38007, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "ponytail", transliteration = "[ˈpoʊniˌteɪl]", translation = "хвост (причёска)",
            definition = "Long hair tied together at the back of the head.",
            definitionNative = "Пучок волос на затылке, стянутый резинкой.",
            example = "She pulled her long hair back into a high ponytail with an elastic band.",
            exampleNative = "Она стянула длинные волосы резинкой в высокий ponytail.",
            pos = "noun", semanticGroup = "looks_hair",
            quizConflicts = listOf(38008L, 38023L),
            fillInBlankDistractors = listOf("collar", "forehead", "eyebrow", "heel", "shelf", "ceiling", "beard", "mountain", "shoulder", "fence", "ladder", "voice", "chair", "waist", "mustache")),

        WordEntity(id = 38008, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "braid", transliteration = "[breɪd]", translation = "коса (из волос)",
            definition = "Three parts of long hair crossed over each other again and again.",
            definitionNative = "Три длинные пряди, переплетённые между собой, часто с лентой на конце.",
            example = "Mom divides my hair into three parts and makes a long braid.",
            exampleNative = "Мама делит мои волосы на три части и заплетает длинную braid.",
            pos = "noun", semanticGroup = "looks_hair",
            quizConflicts = listOf(38007L, 38023L),
            fillInBlankDistractors = listOf("beard", "eyebrow", "sleeve", "skirt", "eyelash", "tunnel", "bridge", "mustache", "ladder", "train", "sandwich", "pencil", "tongue", "river")),

        WordEntity(id = 38009, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "tattoo", transliteration = "[tæˈtu]", translation = "татуировка",
            definition = "A picture or word put into the skin with a needle and ink.",
            definitionNative = "Рисунок или надпись на теле, которые не смыть: они на всю жизнь.",
            example = "He got a colorful tattoo of a dragon on his back.",
            exampleNative = "Он сделал на спине цветную tattoo с драконом.",
            pos = "noun", semanticGroup = "looks_marks",
            quizConflicts = listOf(38010L, 38014L, 38021L),
            fillInBlankDistractors = listOf("haircut", "mustache", "elbow", "throat", "freckle", "headache", "ticket", "ponytail", "vacation", "password", "breakfast", "salary", "wrinkle", "shower", "massage")),

        WordEntity(id = 38010, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "piercing", transliteration = "[ˈpɪrsɪŋ]", translation = "пирсинг",
            definition = "A small hole made in the body for a ring or other jewelry.",
            definitionNative = "Маленький прокол в теле — для колечка или другого украшения.",
            example = "She got a nose piercing and now wears a tiny gold ring in it.",
            exampleNative = "Она сделала piercing носа и теперь носит в нём крошечное золотое кольцо.",
            pos = "noun", semanticGroup = "looks_marks",
            quizConflicts = listOf(38009L),
            fillInBlankDistractors = listOf("haircut", "freckle", "beard", "eyelash", "ponytail", "braid", "sweater", "ticket", "wrinkle", "massage", "pillow", "headache", "sunburn", "password", "cough")),

        // ── appearance_skin_marks (5) ─────────────────────────────────────

        WordEntity(id = 38011, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "ankle", transliteration = "[ˈæŋkəl]", translation = "лодыжка",
            definition = "The part of the body where the foot joins the leg.",
            definitionNative = "Сустав прямо над ступнёй: его легко подвернуть на каблуках.",
            example = "He twisted his ankle while running down the wet stone steps.",
            exampleNative = "Он подвернул ankle, сбегая по мокрым каменным ступенькам.",
            pos = "noun", semanticGroup = "looks_body",
            quizConflicts = listOf(38012L, 38019L),
            fillInBlankDistractors = listOf("chin", "forehead", "cheek", "eyebrow", "eyelash", "ear", "tooth", "skin", "freckle", "beard", "haircut", "throat", "stomach", "voice", "palm")),

        WordEntity(id = 38012, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "toe", transliteration = "[toʊ]", translation = "палец ноги",
            definition = "One of the five small parts at the end of each foot.",
            definitionNative = "Одна из пяти маленьких подвижных частей на конце ступни.",
            example = "My big toe sticks out of a hole in my sock.",
            exampleNative = "Мой большой toe торчит из дырки в носке.",
            pos = "noun", semanticGroup = "looks_body",
            quizConflicts = listOf(38011L, 38021L),
            fillInBlankDistractors = listOf("throat", "elbow", "forehead", "cheek", "nose", "shoulder", "stomach", "chin", "ear", "tongue", "beard", "eyebrow", "brother", "tooth", "mouth")),

        WordEntity(id = 38013, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "palm", transliteration = "[pɑm]", translation = "ладонь",
            definition = "The inside part of the hand between the wrist and the fingers.",
            definitionNative = "Внутренняя сторона кисти: двумя такими мы хлопаем артистам.",
            example = "She held a tiny seashell in the palm of her hand.",
            exampleNative = "Она держала на palm крошечную ракушку.",
            pos = "noun", semanticGroup = "looks_body",
            quizConflicts = listOf(38021L),
            fillInBlankDistractors = listOf("forehead", "cheek", "throat", "eyebrow", "toe", "knee", "shoulder", "tongue", "hip", "waist", "neck", "beard", "eyelash", "ear", "stomach")),

        WordEntity(id = 38014, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sunburn", transliteration = "[ˈsʌnˌbɜrn]", translation = "солнечный ожог",
            definition = "Red, sore skin after too much time outside on a hot, bright day.",
            definitionNative = "Когда спина красная и горит после целого дня на пляже без крема.",
            example = "I forgot my beach umbrella and got a terrible sunburn on my shoulders.",
            exampleNative = "Я забыл пляжный зонт и получил ужасный sunburn на плечах.",
            pos = "noun", semanticGroup = "looks_marks",
            quizConflicts = listOf(38009L, 38021L),
            fillInBlankDistractors = listOf("haircut", "toothache", "mustache", "vacation", "sandwich", "eyebrow", "ponytail", "accent", "breakfast", "ticket", "dream", "beard", "movie", "cough", "salary")),

        WordEntity(id = 38015, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "blonde", transliteration = "[blɑnd]", translation = "светловолосый",
            definition = "Having pale yellow or golden hair.",
            definitionNative = "С прядями цвета соломы, мёда или золота.",
            example = "My sister dyed her black hair, and now she is blonde.",
            exampleNative = "Моя сестра покрасила свои чёрные волосы, и теперь она blonde.",
            pos = "adjective", semanticGroup = "looks_hair_type",
            quizConflicts = listOf(38016L, 38017L, 38024L),
            fillInBlankDistractors = listOf("tall", "thirsty", "short", "married", "hungry", "strong", "deaf", "asleep", "slim", "barefoot", "shy", "lost", "rich", "fat")),

        // ── appearance_build (5) ──────────────────────────────────────────

        WordEntity(id = 38016, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "curly", transliteration = "[ˈkɜrli]", translation = "кудрявый",
            definition = "Growing in small rings or waves.",
            definitionNative = "Из колечек и завитков, как шерсть у пуделя.",
            example = "My hair is so curly that it makes little rings.",
            exampleNative = "Мои волосы такие curly, что завиваются в маленькие колечки.",
            pos = "adjective", semanticGroup = "looks_hair_type",
            quizConflicts = listOf(38015L),
            fillInBlankDistractors = listOf("straight", "yellow", "dirty", "white", "flat", "clean", "gray", "dark", "black", "heavy", "smooth", "red", "brown", "expensive", "oily")),

        WordEntity(id = 38017, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "bald", transliteration = "[bɔld]", translation = "лысый",
            definition = "Having no hair on the head.",
            definitionNative = "Без волос на голове — расчёска такому человеку ни к чему.",
            example = "My grandpa is bald, so he never needs a comb.",
            exampleNative = "Мой дедушка bald, поэтому ему никогда не нужна расчёска.",
            pos = "adjective", semanticGroup = "looks_hair_type",
            quizConflicts = listOf(38015L),
            fillInBlankDistractors = listOf("tall", "kind", "polite", "hungry", "generous", "funny", "strong", "shy", "thirsty", "friendly", "honest", "lonely", "brave", "serious", "healthy")),

        WordEntity(id = 38018, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "waist", transliteration = "[weɪst]", translation = "талия",
            definition = "The narrow middle part of the body where you wear a belt.",
            definitionNative = "Узкое место посередине фигуры, где затягивают ремень.",
            example = "He gained weight, and now his pants won't close at the waist.",
            exampleNative = "Он набрал вес, и теперь брюки не сходятся у него в waist.",
            pos = "noun", semanticGroup = "looks_body",
            quizConflicts = listOf(38019L),
            fillInBlankDistractors = listOf("throat", "cheek", "forehead", "elbow", "ear", "nose", "chin", "shoulder", "thumb", "tongue", "eyebrow", "palm", "heart", "neck", "wrist")),

        WordEntity(id = 38019, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hip", transliteration = "[hɪp]", translation = "бедро (сбоку)",
            definition = "The part on each side of the body where the leg begins.",
            definitionNative = "Место, где начинается нога: там ковбой носит кобуру.",
            example = "Mom held the baby on her hip and stirred the soup with one hand.",
            exampleNative = "Мама держала малыша на hip и одной рукой мешала суп.",
            pos = "noun", semanticGroup = "looks_body",
            quizConflicts = listOf(38011L, 38018L),
            fillInBlankDistractors = listOf("eyelash", "toe", "forehead", "cheek", "elbow", "chin", "nose", "thumb", "tongue", "eyebrow", "heel", "ear", "throat", "wrist", "tooth")),

        WordEntity(id = 38020, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "throat", transliteration = "[θroʊt]", translation = "горло",
            definition = "The part inside the neck that food and air go through.",
            definitionNative = "По нему еда и воздух идут из рта внутрь; часто болит при простуде.",
            example = "My throat hurts when I swallow, so I drink warm tea with honey.",
            exampleNative = "У меня болит throat, когда я глотаю, поэтому я пью тёплый чай с мёдом.",
            pos = "noun", semanticGroup = "looks_body",
            quizConflicts = listOf(38002L, 38003L),
            fillInBlankDistractors = listOf("ankle", "elbow", "knee", "toe", "thumb", "wrist", "heel", "shoulder", "hip", "finger", "foot", "waist", "palm", "leg", "hand")),

        // ── appearance_body_parts (5) ─────────────────────────────────────

        WordEntity(id = 38021, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "skin", transliteration = "[skɪn]", translation = "кожа",
            definition = "The thin outside layer that covers your whole body.",
            definitionNative = "Тонкий слой, который покрывает всё тело снаружи; летом он загорает.",
            example = "After a long bath, the skin on my fingers gets soft and wrinkled.",
            exampleNative = "После долгой ванны skin на пальцах становится мягкой и сморщенной.",
            pos = "noun", semanticGroup = "looks_body",
            quizConflicts = listOf(38001L, 38003L, 38009L, 38012L, 38013L, 38014L, 38022L),
            fillInBlankDistractors = listOf("ring", "wind", "ink", "jewelry", "milk", "metal", "gold", "snow", "silver", "salt", "dust", "blood", "sunshine", "smoke", "sand")),

        WordEntity(id = 38022, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "mustache", transliteration = "[ˈmʌˌstæʃ]", translation = "усы",
            definition = "The hair that grows between a man's nose and mouth.",
            definitionNative = "Волосы над верхней губой, иногда с закрученными кончиками.",
            example = "Some milk foam stuck to the mustache above his lip.",
            exampleNative = "Немного молочной пены прилипло к mustache над его губой.",
            pos = "noun", semanticGroup = "looks_hair",
            quizConflicts = listOf(38006L, 38021L),
            fillInBlankDistractors = listOf("elbow", "ankle", "wallet", "toe", "chin", "throat", "shoulder", "waist", "necktie", "palm", "heel", "knee", "ponytail", "belt", "shoe")),

        WordEntity(id = 38023, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "haircut", transliteration = "[ˈhɛrˌkʌt]", translation = "стрижка",
            definition = "What a barber gives you with scissors to make you look neat.",
            definitionNative = "За ней идут к парикмахеру, когда чёлка закрывает глаза.",
            example = "My bangs cover my eyes, so I need a haircut.",
            exampleNative = "Чёлка закрывает мне глаза, так что мне нужна haircut.",
            pos = "noun", semanticGroup = "looks_hair",
            quizConflicts = listOf(38007L, 38008L),
            fillInBlankDistractors = listOf("vacation", "sandwich", "passport", "map", "bicycle", "tattoo", "ticket", "massage", "job", "sweater", "password", "beard", "receipt", "ladder", "blanket")),

        WordEntity(id = 38024, setId = 380, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "straight", transliteration = "[streɪt]", translation = "прямой (о волосах)",
            definition = "Without any curls or waves.",
            definitionNative = "Без завитков и волн — будто пряди вытянули утюжком.",
            example = "She uses a flat iron to make her curly hair straight.",
            exampleNative = "Утюжком она делает свои кудрявые волосы straight.",
            pos = "adjective", semanticGroup = "looks_hair_type",
            quizConflicts = listOf(38015L),
            fillInBlankDistractors = listOf("heavy", "wet", "gray", "blue", "green", "black", "red", "brown", "purple", "yellow", "orange", "cold", "loud", "clean", "dirty")),

        WordEntity(id = 38025, setId = 380, languagePair = "en-ru", rarity = "COMMON",
            original = "fat", transliteration = "[fæt]", translation = "толстый",
            definition = "Having a big, heavy body.",
            definitionNative = "Весит много, и живот у него большой и круглый.",
            example = "Our cat eats all day and is too fat to jump onto the sofa.",
            exampleNative = "Наш кот ест весь день и слишком fat, чтобы запрыгнуть на диван.",
            pos = "adjective", semanticGroup = "looks_build",
            fillInBlankDistractors = listOf("tall", "clever", "fast", "strong", "loud", "quick", "cheap", "beautiful", "active", "brave", "striped", "energetic", "light", "famous", "healthy")),
    )
}
