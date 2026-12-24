package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Внешность и тело (L3, RARE+EPIC).
 *
 * Set 382: «Внешность и тело» — углублённый уровень.
 *          Анатомия лица, видимые детали скелета, типы фигуры,
 *          качество кожи и стиль/ухоженность.
 *
 * L1 (set 380) занял: cheek, chin, forehead, eyebrow, eyelash, blonde,
 *   curly, bald, beard, ponytail, freckle, wrinkle, mole, dimple,
 *   sunburn, slim, plump, skinny, muscular, slender, lips, teeth,
 *   palm, ankle, toe.
 *
 * L3-фокус (углублённый): тонкая анатомия лица (hairline/lobe/eyelid/
 * nostril/brow), кости и суставы (collarbone/knuckle/temple/jaw/
 * biceps), типы фигуры (hourglass/athletic/petite/wiry/curvaceous),
 * детали кожи (freckled/acne/tanned/olive/ruddy), стиль (groomed/
 * dishevelled/polished/scruffy/dapper).
 *
 * L2 (set 381) занял: bun, braid, fringe, sideburns, stubble, grin,
 * smirk, scowl, glare, wink, burly, stocky, chubby, scrawny, brawny,
 * gum, iris, blush, cleft, gap, tattoo, piercing, crease, birthmark,
 * pimple — повтора нет (свериться выше).
 *
 * Cross-topic совпадений нет — grep по WordData*.kt чистый.
 *
 * Распределение редкости: 18 RARE + 7 EPIC — два смежных уровня B2/C1.
 *
 * SemanticGroups (5 × 5):
 *   appearance_face_anatomy     — hairline, lobe, eyelid, nostril, brow
 *   appearance_skeletal         — collarbone, knuckle, temple, jaw, biceps
 *   appearance_body_shape       — hourglass, athletic, petite, wiry, curvaceous
 *   appearance_skin_quality     — freckled, acne, tanned, olive, ruddy
 *   appearance_grooming_style   — groomed, dishevelled, polished, scruffy, dapper
 *
 * Word IDs: setId × 100 + position (38201..38225).
 *
 * isFillInBlankSafe / fillInBlankExclusions — не задаём, defaults
 * сработают, FILL_IN_BLANK pipeline зальёт сам.
 */
object WordDataEnglishAppearanceL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 382,
            languagePair = "en-ru",
            orderIndex = 382,
            name = "Внешность и тело",
            description = "Анатомия лица, типы фигуры и стиль",
            topic = "Внешность и тело",
            level = 3,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 382 — Внешность и тело: углублённый (L3, RARE+EPIC)         ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── appearance_face_anatomy (5) ───────────────────────────────────

        WordEntity(id = 38201, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "hairline",
            transliteration = "[ˈhɛrˌlaɪn]",
            translation = "линия роста волос",
            definition = "The border at the top of the forehead — it may move back with age.",
            definitionNative = "Граница над лбом, за которой начинается шевелюра, — с возрастом может отступать.",
            example = "As he got older, his hairline slowly moved back and his forehead looked bigger.",
            exampleNative = "С возрастом его hairline постепенно отступала назад, и лоб казался больше.",
            pos = "noun", semanticGroup = "appearance_face_anatomy", fillInBlankExclusions = listOf(38202L, 38203L, 38204L, 38205L),
            fillInBlankDistractors = listOf("eyelid", "eyebrow", "nostril", "earlobe", "chin", "cheek", "lip", "tooth", "moustache", "beard", "collar", "elbow", "knuckle", "shoulder", "wrist", "ankle", "nose"),
            quizConflicts = listOf(38205L)),

        WordEntity(id = 38202, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "lobe",
            transliteration = "[loʊb]",
            translation = "мочка (уха)",
            definition = "The soft round part at the bottom of the outer ear.",
            definitionNative = "Мягкая округлая часть, которую прокалывают, чтобы носить серёжки.",
            example = "The earring hangs from the soft lobe at the bottom of her ear.",
            exampleNative = "Серёжка висит на мягкой lobe в нижней части её уха.",
            pos = "noun", semanticGroup = "appearance_face_anatomy", fillInBlankExclusions = listOf(38201L, 38203L, 38204L, 38205L),
            fillInBlankDistractors = listOf("nostril", "eyelid", "jaw", "chin", "cheek", "lip", "gum", "brow", "temple", "tongue", "tooth", "knuckle", "ankle", "elbow", "thumb", "wrist", "palm", "heel")),

        WordEntity(id = 38203, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "eyelid",
            transliteration = "[ˈaɪˌlɪd]",
            translation = "веко",
            definition = "The thin fold of skin that comes down when you blink or sleep.",
            definitionNative = "Тонкая кожа, закрывающая глаз при моргании.",
            example = "She closed one eyelid and put some silver eyeshadow on it.",
            exampleNative = "Она опустила одно eyelid и нанесла на него серебристые тени.",
            pos = "noun", semanticGroup = "appearance_face_anatomy", fillInBlankExclusions = listOf(38201L, 38202L, 38204L, 38205L),
            fillInBlankDistractors = listOf("nostril", "eyebrow", "lip", "cheek", "temple", "ear", "jaw", "chin", "earlobe", "knuckle", "elbow", "wrist", "shoulder", "ankle", "thumb", "knee", "heel")),

        WordEntity(id = 38204, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "nostril",
            transliteration = "[ˈnɑstrəl]",
            translation = "ноздря",
            definition = "One of the two openings at the bottom of the nose.",
            definitionNative = "Одно из двух отверстий внизу носа.",
            example = "Close one side of your nose and breathe through the other nostril.",
            exampleNative = "Зажми нос с одной стороны и дыши через другую nostril.",
            pos = "noun", semanticGroup = "appearance_face_anatomy", fillInBlankExclusions = listOf(38201L, 38202L, 38203L, 38205L),
            fillInBlankDistractors = listOf("eyelid", "ear", "eyebrow", "cheek", "temple", "earlobe", "jaw", "knuckle", "tooth", "elbow", "wrist", "ankle", "shoulder", "thumb", "knee", "heel", "eye")),

        WordEntity(id = 38205, setId = 382, languagePair = "en-ru", rarity = "EPIC",
            original = "brow",
            transliteration = "[braʊ]",
            translation = "лоб (книжн.)",
            definition = "The part of the face above the eyes — it wrinkles when you frown.",
            definitionNative = "Часть лица над глазами — на ней выступает пот и собираются морщины.",
            example = "When she frowned, deep lines appeared across her brow.",
            exampleNative = "Когда она хмурилась, её brow прорезали глубокие морщины.",
            pos = "noun", semanticGroup = "appearance_face_anatomy", fillInBlankExclusions = listOf(38201L, 38202L, 38203L, 38204L, 38208L, 38209L),
            fillInBlankDistractors = listOf("nostril", "eyelid", "earlobe", "collarbone", "tongue", "tooth", "knuckle", "elbow", "wrist", "ankle", "shoulder", "heel", "thumb", "hip", "knee", "calf", "spine"),
            quizConflicts = listOf(38208L, 38201L)),

        // ── appearance_skeletal (5) ───────────────────────────────────────

        WordEntity(id = 38206, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "collarbone",
            transliteration = "[ˈkɑlərˌboʊn]",
            translation = "ключица",
            definition = "A long thin part of the skeleton between the shoulder and the throat.",
            definitionNative = "Длинная тонкая кость от плеча к горлу — её видно у худых.",
            example = "On the X-ray, you can see the collarbone running from the shoulder to the neck.",
            exampleNative = "На рентгене видна collarbone, идущая от плеча к шее.",
            pos = "noun", semanticGroup = "appearance_skeletal", fillInBlankExclusions = listOf(38207L, 38208L, 38209L, 38210L),
            fillInBlankDistractors = listOf("jaw", "kneecap", "knuckle", "elbow", "ankle", "hip", "wrist", "temple", "thigh", "shin", "heel", "thumb", "eyelid", "nostril", "calf", "chin", "toe")),

        WordEntity(id = 38207, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "knuckle",
            transliteration = "[ˈnəkəl]",
            translation = "костяшка пальца",
            definition = "A small joint where a finger bends — it sticks out when you make a fist.",
            definitionNative = "Небольшой выступающий сустав на кисти — хорошо виден, если сжать кулак.",
            example = "The ring got stuck at the knuckle, so I couldn't pull it off my finger.",
            exampleNative = "Кольцо застряло на knuckle, и я не смог снять его с пальца.",
            pos = "noun", semanticGroup = "appearance_skeletal", fillInBlankExclusions = listOf(38205L, 38206L, 38208L, 38209L, 38210L),
            fillInBlankDistractors = listOf("elbow", "ankle", "shoulder", "temple", "jaw", "collarbone", "eyelid", "knee", "heel", "hip", "chin", "cheek", "shin", "spine", "forehead", "thigh", "calf", "skull")),

        WordEntity(id = 38208, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "temple",
            transliteration = "[ˈtɛmpəl]",
            translation = "висок",
            definition = "The flat soft area on the side of the head, near each eye.",
            definitionNative = "Ровное мягкое место сбоку головы — рядом с каждым глазом.",
            example = "He pressed two fingers to his temple, just beside the left eye.",
            exampleNative = "Он прижал два пальца к temple, прямо рядом с левым глазом.",
            pos = "noun", semanticGroup = "appearance_skeletal", fillInBlankExclusions = listOf(38205L, 38206L, 38207L, 38209L, 38210L),
            fillInBlankDistractors = listOf("chin", "jaw", "lip", "nostril", "throat", "earlobe", "collarbone", "knuckle", "elbow", "wrist", "heel", "ankle", "knee", "shoulder", "palm", "hip", "shin", "thigh"),
            quizConflicts = listOf(38205L)),

        WordEntity(id = 38209, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "jaw",
            transliteration = "[ʤɔ]",
            translation = "челюсть",
            definition = "The bone that holds the teeth — moves when you chew or talk.",
            definitionNative = "Кость, в которой сидят зубы, — двигается, когда жуёшь или говоришь.",
            example = "His jaw dropped open when he heard that he had won.",
            exampleNative = "Его jaw отвисла, когда он услышал, что выиграл.",
            pos = "noun", semanticGroup = "appearance_skeletal", fillInBlankExclusions = listOf(38206L, 38207L, 38208L, 38210L),
            fillInBlankDistractors = listOf("eyelid", "nostril", "temple", "cheek", "brow", "tongue", "nose", "ear", "collarbone", "elbow", "shoulder", "knuckle", "wrist", "knee", "heel", "neck", "thumb")),

        WordEntity(id = 38210, setId = 382, languagePair = "en-ru", rarity = "EPIC",
            original = "biceps",
            transliteration = "[ˈbaɪsɛps]",
            translation = "бицепс",
            definition = "The big round muscle on the front of the upper arm.",
            definitionNative = "Большая округлая мышца на передней части плеча.",
            example = "He lifts small dumbbells with bent arms to make his biceps stronger.",
            exampleNative = "Он поднимает небольшие гантели, сгибая руки, чтобы сделать biceps сильнее.",
            pos = "noun", semanticGroup = "appearance_skeletal", fillInBlankExclusions = listOf(38206L, 38207L, 38208L, 38209L),
            fillInBlankDistractors = listOf("calves", "thighs", "ankles", "knees", "hips", "shins", "heels", "toes", "teeth", "gums", "nails", "eyelids", "nostrils", "eyesight", "eyebrows", "ears", "cheeks", "hair")),

        // ── appearance_body_shape (5) ─────────────────────────────────────

        WordEntity(id = 38211, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "hourglass",
            transliteration = "[ˈaʊərˌglæs]",
            translation = "«песочные часы» (тип фигуры)",
            definition = "A body shape with a narrow waist and wider hips and shoulders.",
            definitionNative = "Силуэт с узкой талией и более широкими бёдрами и плечами.",
            example = "Wide shoulders, a narrow waist and wide hips make the classic hourglass shape.",
            exampleNative = "Широкие плечи, узкая талия и широкие бёдра создают классическую форму hourglass.",
            pos = "noun", semanticGroup = "appearance_body_shape", fillInBlankExclusions = listOf(38212L, 38213L, 38214L, 38215L),
            fillInBlankDistractors = listOf("pear", "apple", "square", "oval", "circle", "egg", "barrel", "tube", "column", "pencil", "star", "ring", "crescent", "box", "balloon", "banana", "moon", "ball"),
            quizConflicts = listOf(38215L)),

        WordEntity(id = 38212, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "athletic",
            transliteration = "[æθˈlɛtɪk]",
            translation = "атлетический",
            definition = "Strong and fit — like a person who plays sport regularly.",
            definitionNative = "Сильный и подтянутый — как человек, который регулярно занимается спортом.",
            example = "Her athletic build came from years of swimming and morning runs.",
            exampleNative = "Её athletic телосложение — результат многих лет плавания и утренних пробежек.",
            pos = "adjective", semanticGroup = "appearance_body_shape", fillInBlankExclusions = listOf(38211L, 38213L, 38214L, 38215L),
            quizConflicts = listOf(38214L),
            fillInBlankDistractors = listOf("petite", "plump", "frail", "fragile", "weak", "delicate", "clumsy", "unfit", "sickly", "feeble", "stiff", "freckled", "ruddy", "scruffy", "dishevelled")),

        WordEntity(id = 38213, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "petite",
            transliteration = "[pəˈtit]",
            translation = "миниатюрная",
            definition = "Small and delicate in size — usually said about a woman.",
            definitionNative = "Маленькая и изящная — обычно так говорят о женщине.",
            example = "My aunt is so petite that clothes from the children's section fit her.",
            exampleNative = "Моя тётя такая petite, что ей подходит одежда из детского отдела.",
            pos = "adjective", semanticGroup = "appearance_body_shape", fillInBlankExclusions = listOf(38212L, 38214L, 38215L, 38216L, 38218L, 38220L, 38222L, 38224L),
            fillInBlankDistractors = listOf("tall", "lanky", "muscular", "broad", "stout", "athletic", "plump", "heavy", "bulky", "stocky", "large", "tanned", "freckled", "ruddy", "dishevelled", "polished", "wrinkled")),

        WordEntity(id = 38214, setId = 382, languagePair = "en-ru", rarity = "EPIC",
            original = "wiry",
            transliteration = "[ˈwaɪri]",
            translation = "жилистый",
            definition = "Thin but very strong — like a body made of tight ropes.",
            definitionNative = "Худой, но очень сильный — будто тело собрано из тугих верёвок.",
            example = "Years of climbing gave him thin but wiry arms and a powerful grip.",
            exampleNative = "Благодаря годам скалолазания у него тонкие, но wiry руки и мощная хватка.",
            pos = "adjective", semanticGroup = "appearance_body_shape", fillInBlankExclusions = listOf(38212L, 38213L, 38215L, 38218L),
            fillInBlankDistractors = listOf("frail", "weak", "feeble", "fragile", "bony", "skinny", "flabby", "plump", "limp", "delicate", "slender", "lifeless", "soft", "puffy", "numb", "clumsy", "petite"),
            quizConflicts = listOf(38212L)),

        WordEntity(id = 38215, setId = 382, languagePair = "en-ru", rarity = "EPIC",
            original = "curvaceous",
            transliteration = "[kərˈveɪʃəs]",
            translation = "фигуристая",
            definition = "Having a full, rounded figure with smooth lines — said about women.",
            definitionNative = "С мягкими округлыми формами — обычно говорят о женщине.",
            example = "The museum has a marble statue of a curvaceous goddess with full, rounded hips.",
            exampleNative = "В музее стоит мраморная статуя curvaceous богини с полными округлыми бёдрами.",
            pos = "adjective", semanticGroup = "appearance_body_shape", fillInBlankExclusions = listOf(38212L, 38213L, 38214L, 38218L),
            quizConflicts = listOf(38211L),
            fillInBlankDistractors = listOf("skinny", "bony", "wiry", "thin", "skeletal", "lanky", "gaunt", "narrow", "boyish", "frail", "scrawny", "shapeless", "starving", "stick-thin", "flat")),

        // ── appearance_skin_quality (5) ───────────────────────────────────

        WordEntity(id = 38216, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "freckled",
            transliteration = "[ˈfrɛkəld]",
            translation = "веснушчатый",
            definition = "Covered with many small light brown dots on the skin.",
            definitionNative = "С множеством мелких светло-коричневых точек на коже.",
            example = "My red-haired brother is so freckled that you can't count the spots on his face.",
            exampleNative = "Мой рыжий брат такой freckled, что не сосчитать пятнышек у него на лице.",
            pos = "adjective", semanticGroup = "appearance_skin_quality", fillInBlankExclusions = listOf(38218L, 38219L, 38220L),
            fillInBlankDistractors = listOf("tanned", "pale", "wrinkled", "ruddy", "bald", "smooth", "hairy", "bearded", "sunburnt", "groomed", "polished", "scruffy", "dishevelled", "muscular", "athletic", "tall", "skinny", "petite"),
            quizConflicts = listOf(38217L, 38218L)),

        WordEntity(id = 38217, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "acne",
            transliteration = "[ˈækni]",
            translation = "угревая сыпь",
            definition = "A skin problem with many small red bumps — common in teenage years.",
            definitionNative = "Кожная проблема со множеством красных бугорков — частая у подростков.",
            example = "The red spots on the teenager's chin were caused by acne.",
            exampleNative = "Красные прыщики на подбородке подростка появились из-за acne.",
            pos = "noun", semanticGroup = "appearance_skin_quality",
            fillInBlankDistractors = listOf("dandruff", "wrinkles", "baldness", "toothache", "earache", "migraine", "asthma", "insomnia", "arthritis", "deafness", "backache", "heartburn", "hiccups", "obesity", "anaemia", "blindness", "snoring"),
            quizConflicts = listOf(38216L)),

        WordEntity(id = 38218, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "tanned",
            transliteration = "[tænd]",
            translation = "загорелый",
            definition = "Having brown skin from spending time in strong sunlight.",
            definitionNative = "С коричневой кожей — после долгого пребывания на ярком солнце.",
            example = "After two weeks on a sunny beach, his pale skin became tanned.",
            exampleNative = "После двух недель на солнечном пляже его бледная кожа стала tanned.",
            pos = "adjective", semanticGroup = "appearance_skin_quality", fillInBlankExclusions = listOf(38216L, 38219L, 38220L, 38221L, 38223L, 38225L),
            fillInBlankDistractors = listOf("ashen", "colourless", "milky", "snow-white", "greyish", "bluish", "greenish", "ghostly", "transparent", "hairy", "furry", "bald", "frozen", "frostbitten", "petite", "scruffy", "dapper"),
            quizConflicts = listOf(38216L, 38219L, 38220L)),

        WordEntity(id = 38219, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "olive",
            transliteration = "[ˈɑlɪv]",
            translation = "оливковый",
            definition = "Of skin — having a light yellow-brown shade common in the Mediterranean.",
            definitionNative = "О коже — со светлым жёлто-коричневым оттенком, как у многих южан.",
            example = "Like many people from southern Italy, she has dark hair and olive skin.",
            exampleNative = "Как и у многих жителей юга Италии, у неё тёмные волосы и olive кожа.",
            pos = "adjective", semanticGroup = "appearance_skin_quality", fillInBlankExclusions = listOf(38216L, 38218L, 38220L),
            fillInBlankDistractors = listOf("purple", "violet", "turquoise", "blue", "crimson", "silver", "navy", "lime", "scarlet", "emerald", "indigo", "orange", "lavender", "maroon", "lilac", "grey", "magenta"),
            quizConflicts = listOf(38218L)),

        WordEntity(id = 38220, setId = 382, languagePair = "en-ru", rarity = "EPIC",
            original = "ruddy",
            transliteration = "[ˈrədi]",
            translation = "румяный",
            definition = "Having a healthy red-pink colour in the face — usually from cold or wind.",
            definitionNative = "С розово-красным здоровым цветом лица — от холода или ветра.",
            example = "After skating in the frosty air, the children had ruddy cheeks.",
            exampleNative = "После катания на коньках на морозном воздухе у детей были ruddy щёки.",
            pos = "adjective", semanticGroup = "appearance_skin_quality", fillInBlankExclusions = listOf(38216L, 38218L),
            quizConflicts = listOf(38218L),
            fillInBlankDistractors = listOf("tanned", "freckled", "olive", "wrinkled", "hollow", "sunken", "bearded", "hairy", "greenish", "dusty", "powdered", "tattooed", "bony", "scarred", "stubbly")),

        // ── appearance_grooming_style (5) ─────────────────────────────────

        WordEntity(id = 38221, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "groomed",
            transliteration = "[grumd]",
            translation = "ухоженный",
            definition = "Looking neat and clean — hair, nails and clothes all in good order.",
            definitionNative = "С опрятным видом — волосы, ногти и одежда в полном порядке.",
            example = "His beard is always neatly groomed, with not a single hair out of place.",
            exampleNative = "Его борода всегда groomed — ни один волосок не выбивается.",
            pos = "adjective", semanticGroup = "appearance_grooming_style", fillInBlankExclusions = listOf(38222L, 38223L, 38224L, 38225L),
            fillInBlankDistractors = listOf("dressed", "ironed", "buttoned", "laced", "knitted", "stitched", "tanned", "folded", "packed", "parked", "stacked", "wrapped", "printed", "sewn", "sliced", "peeled", "labelled", "typed"),
            quizConflicts = listOf(38225L, 38223L)),

        WordEntity(id = 38222, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "dishevelled",
            transliteration = "[dɪˈʃɛvəld]",
            translation = "растрёпанный, взлохмаченный",
            definition = "Looking messy — like after sleep, wind or a hurry to leave.",
            definitionNative = "С беспорядком в волосах и одежде — как после сна, ветра или быстрых сборов.",
            example = "With his hair sticking up and his shirt half undone, he looked dishevelled.",
            exampleNative = "С торчащими волосами и наполовину расстёгнутой рубашкой он выглядел dishevelled.",
            pos = "adjective", semanticGroup = "appearance_grooming_style", fillInBlankExclusions = listOf(38220L, 38221L, 38223L, 38224L, 38225L),
            fillInBlankDistractors = listOf("elegant", "polished", "dapper", "neat", "tidy", "smart", "stylish", "bald", "spotless", "immaculate", "formal", "well-dressed", "presentable", "trim", "refined", "glamorous", "chic"),
            quizConflicts = listOf(38224L)),

        WordEntity(id = 38223, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "polished",
            transliteration = "[ˈpɑlɪʃt]",
            translation = "безупречный (о виде)",
            definition = "Smart and finished in look — every detail thought through.",
            definitionNative = "Аккуратный и продуманный до мелочей — так, что не к чему придраться.",
            example = "She looked polished at the interview in a pressed suit and shiny shoes.",
            exampleNative = "На собеседовании она выглядела polished — в отглаженном костюме и начищенных туфлях.",
            pos = "adjective", semanticGroup = "appearance_grooming_style", fillInBlankExclusions = listOf(38221L, 38222L, 38224L, 38225L),
            fillInBlankDistractors = listOf("scruffy", "shabby", "dishevelled", "sloppy", "messy", "untidy", "ragged", "filthy", "rumpled", "grubby", "unkempt", "careless", "muddy", "barefoot", "crumpled", "dusty", "tatty"),
            quizConflicts = listOf(38225L, 38221L)),

        WordEntity(id = 38224, setId = 382, languagePair = "en-ru", rarity = "EPIC",
            original = "scruffy",
            transliteration = "[ˈskrəfi]",
            translation = "неряшливый, неопрятный",
            definition = "Looking shabby and untidy — old clothes, messy hair, no care.",
            definitionNative = "С небрежным видом — старая одежда, нечёсаные волосы.",
            example = "He looked too scruffy for the restaurant in his torn jumper and muddy trainers.",
            exampleNative = "В рваном джемпере и грязных кроссовках он выглядел слишком scruffy для ресторана.",
            pos = "adjective", semanticGroup = "appearance_grooming_style", fillInBlankExclusions = listOf(38212L, 38213L, 38214L, 38216L, 38218L, 38220L, 38221L, 38222L, 38223L, 38225L),
            fillInBlankDistractors = listOf("elegant", "polished", "dapper", "neat", "tidy", "smart", "stylish", "groomed", "spotless", "immaculate", "formal", "chic", "glamorous", "well-dressed", "refined", "trim", "presentable"),
            quizConflicts = listOf(38222L)),

        WordEntity(id = 38225, setId = 382, languagePair = "en-ru", rarity = "EPIC",
            original = "dapper",
            transliteration = "[ˈdæpər]",
            translation = "щеголеватый",
            definition = "Smartly dressed in a stylish way — said mostly about a man.",
            definitionNative = "Стильно и франтовато одетый — обычно говорят о мужчине.",
            example = "My grandad looked very dapper in his new suit, bow tie and hat.",
            exampleNative = "Мой дедушка выглядел очень dapper в новом костюме, бабочке и шляпе.",
            pos = "adjective", semanticGroup = "appearance_grooming_style", fillInBlankExclusions = listOf(38212L, 38214L, 38216L, 38218L, 38220L, 38221L, 38222L, 38223L, 38224L),
            fillInBlankDistractors = listOf("scruffy", "shabby", "dishevelled", "sloppy", "messy", "untidy", "ragged", "filthy", "rumpled", "grubby", "unkempt", "muddy", "crumpled", "tatty", "casual", "sporty", "hairy", "careless"),
            quizConflicts = listOf(38221L, 38223L)),
    )
}
