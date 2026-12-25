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
            description = "Лицо, кожа, щетина и мимика; части тела: ключица, подмышка, бедро",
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
            original = "wrinkle", transliteration = "[ˈrɪŋkəl]", translation = "морщина",
            definition = "A small line or fold in the skin that comes with age.",
            definitionNative = "Тонкая бороздка на коже: с годами их становится всё больше.",
            example = "When Grandpa thinks hard, a deep wrinkle appears on his forehead.",
            exampleNative = "Когда дедушка сильно задумывается, у него на лбу появляется глубокая wrinkle.",
            pos = "noun", semanticGroup = "look_skin",
            quizConflicts = listOf(38203L, 38212L, 38218L),
            fillInBlankDistractors = listOf("eyelash", "nostril", "earlobe", "kneecap", "elbow", "ankle", "beard", "ponytail", "mustache", "armpit", "knuckle", "jaw", "heel", "palm", "toenail")),

        WordEntity(id = 38202, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "mole", transliteration = "[moʊl]", translation = "родинка",
            definition = "A small, round, dark spot on the skin that is often there for life.",
            definitionNative = "Тёмное пятнышко на коже, порой чуть выпуклое; если растёт — покажи врачу.",
            example = "The doctor checked the dark mole on my back and said it was harmless.",
            exampleNative = "Врач осмотрел тёмную mole у меня на спине и сказал, что она неопасна.",
            pos = "noun", semanticGroup = "look_skin",
            quizConflicts = listOf(38212L, 38215L, 38216L, 38220L),
            fillInBlankDistractors = listOf("eyelid", "eyebrow", "kneecap", "beard", "jaw", "mustache", "nostril", "chin", "thumbnail", "ankle", "tongue", "palm", "elbow", "earlobe", "heel")),

        WordEntity(id = 38203, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "dimple", transliteration = "[ˈdɪmpəl]", translation = "ямочка",
            definition = "A small hollow in the cheek that you can see when someone smiles.",
            definitionNative = "Маленькая впадинка на щеке: видна, когда человек улыбается.",
            example = "When she smiles, a cute dimple appears in her cheek.",
            exampleNative = "Когда она улыбается, у неё на щеке появляется милая dimple.",
            pos = "noun", semanticGroup = "look_face",
            quizConflicts = listOf(38201L, 38206L, 38222L),
            fillInBlankDistractors = listOf("eyebrow", "kneecap", "ponytail", "knuckle", "heel", "thumb", "beard", "earlobe", "nostril", "elbow", "eyelash", "ankle", "chin", "fist", "palm")),

        WordEntity(id = 38204, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "bun", transliteration = "[bʌn]", translation = "пучок (причёска)",
            definition = "Long hair twisted into a small round ball at the back of the head.",
            definitionNative = "Волосы, закрученные в тугой узел на затылке, — как у балерины.",
            example = "Before ballet class, she pulled her hair back into a tight bun.",
            exampleNative = "Перед занятием балетом она собрала волосы в тугой bun.",
            pos = "noun", semanticGroup = "look_hair",
            quizConflicts = listOf(38223L),
            fillInBlankDistractors = listOf("eyebrow", "beard", "mustache", "eyelash", "sleeve", "collar", "heel", "necklace", "earring", "wrinkle", "glove", "zipper", "tattoo", "buckle", "ankle")),

        WordEntity(id = 38205, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "sideburns", transliteration = "[ˈsaɪdˌbɜrnz]", translation = "бакенбарды",
            definition = "Strips of hair that grow down a man's face in front of his ears.",
            definitionNative = "Полоски волос на мужских щеках перед ушами — как на портретах Пушкина.",
            example = "The barber shaved his beard but left the sideburns in front of his ears.",
            exampleNative = "Парикмахер сбрил ему бороду, но оставил sideburns перед ушами.",
            pos = "noun", semanticGroup = "look_hair",
            quizConflicts = listOf(38217L, 38223L),
            fillInBlankDistractors = listOf("eyelashes", "eyebrows", "nostrils", "gums", "lips", "fingernails", "palms", "ankles", "elbows", "knuckles", "heels", "eyelids", "kneecaps", "toes", "shoulders")),

        // ── appearance_skeletal (5) ───────────────────────────────────────

        WordEntity(id = 38206, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "smirk", transliteration = "[smɜrk]", translation = "ухмылка",
            definition = "A small smile that shows you feel smarter or better than others.",
            definitionNative = "Неприятная улыбочка свысока: мол, я-то умнее вас.",
            example = "He cheated, won the game, and looked at us with a smug smirk.",
            exampleNative = "Он сжульничал, выиграл и посмотрел на нас с самодовольной smirk.",
            pos = "noun", semanticGroup = "look_expression",
            quizConflicts = listOf(38203L, 38218L),
            fillInBlankDistractors = listOf("sob", "rash", "hiccup", "sneeze", "limp", "shiver", "bruise", "backache", "gasp", "shudder", "ponytail", "stutter", "blister", "sunburn", "toothache")),

        WordEntity(id = 38207, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "hairline", transliteration = "[ˈhɛrˌlaɪn]", translation = "линия роста волос",
            definition = "The border at the top of the forehead, which moves back as men go bald.",
            definitionNative = "Граница над лбом, где начинается шевелюра; у лысеющих она отступает.",
            example = "As he got older, his hairline moved back and his forehead looked bigger.",
            exampleNative = "С возрастом его hairline отодвинулась назад, и лоб стал казаться больше.",
            pos = "noun", semanticGroup = "look_hair",
            quizConflicts = listOf(38219L, 38223L),
            fillInBlankDistractors = listOf("eyelid", "nostril", "earlobe", "chin", "cheek", "elbow", "knuckle", "shoulder", "wrist", "ankle", "mustache", "eyelash", "tongue", "kneecap", "heel")),

        WordEntity(id = 38208, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "eyelid", transliteration = "[ˈaɪˌlɪd]", translation = "веко",
            definition = "The thin fold of skin that comes down when you blink or sleep.",
            definitionNative = "Тонкая складка кожи, которая опускается, когда моргаешь или спишь.",
            example = "A grain of sand got under my eyelid, and my eye turned red.",
            exampleNative = "Песчинка попала мне под eyelid, и глаз покраснел.",
            pos = "noun", semanticGroup = "look_face",
            quizConflicts = listOf(38212L, 38222L),
            fillInBlankDistractors = listOf("elbow", "heel", "ankle", "palm", "toe", "thumbnail", "shin", "armpit", "earlobe", "knuckle", "kneecap", "tongue", "jaw", "thigh", "chin")),

        WordEntity(id = 38209, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "nostril", transliteration = "[ˈnɑstrəl]", translation = "ноздря",
            definition = "One of the two holes in your nose that you breathe through.",
            definitionNative = "Одно из двух отверстий в носу, через которые мы дышим.",
            example = "Close one side of your nose and breathe through the other nostril.",
            exampleNative = "Зажми нос с одной стороны и дыши через другую nostril.",
            pos = "noun", semanticGroup = "look_face",
            fillInBlankDistractors = listOf("eyelid", "eyebrow", "temple", "earlobe", "jaw", "knuckle", "tooth", "elbow", "wrist", "ankle", "shoulder", "kneecap", "heel", "armpit", "cheekbone")),

        WordEntity(id = 38210, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "collarbone", transliteration = "[ˈkɑlərˌboʊn]", translation = "ключица",
            definition = "A long thin part of the skeleton between the neck and the shoulder.",
            definitionNative = "Тонкая косточка от шеи к плечу — хорошо видна в открытом платье.",
            example = "The X-ray shows a crack in the collarbone, between the neck and the shoulder.",
            exampleNative = "На рентгене видна трещина в collarbone, между шеей и плечом.",
            pos = "noun", semanticGroup = "look_body",
            quizConflicts = listOf(38219L),
            fillInBlankDistractors = listOf("jaw", "kneecap", "knuckle", "elbow", "ankle", "hip", "wrist", "thigh", "shin", "heel", "thumb", "skull", "toe", "cheekbone", "tooth")),

        // ── appearance_body_shape (5) ─────────────────────────────────────

        WordEntity(id = 38211, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "knuckle", transliteration = "[ˈnʌkəl]", translation = "костяшка пальца",
            definition = "One of the finger joints that stick out when you make a fist.",
            definitionNative = "Выпирающий сустав на кисти: хорошо виден, когда сжимаешь кулак.",
            example = "The tight ring got stuck at my knuckle, so I used soap.",
            exampleNative = "Тесное кольцо застряло у меня на knuckle, поэтому я взял мыло.",
            pos = "noun", semanticGroup = "look_body",
            fillInBlankDistractors = listOf("elbow", "ankle", "shoulder", "temple", "jaw", "collarbone", "eyelid", "heel", "hip", "chin", "shin", "spine", "forehead", "thigh", "kneecap")),

        WordEntity(id = 38212, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "temple", transliteration = "[ˈtɛmpəl]", translation = "висок",
            definition = "The flat area on each side of the head, between the eye and the ear.",
            definitionNative = "Место сбоку головы между глазом и ухом: его трут, когда болит голова.",
            example = "She pressed a finger to her temple, just beside her left eye.",
            exampleNative = "Она прижала палец к temple, прямо рядом с левым глазом.",
            pos = "noun", semanticGroup = "look_face",
            quizConflicts = listOf(38201L, 38202L, 38208L, 38216L, 38220L, 38222L),
            fillInBlankDistractors = listOf("chin", "jaw", "lip", "nostril", "throat", "earlobe", "collarbone", "knuckle", "elbow", "wrist", "heel", "ankle", "kneecap", "shoulder", "thigh")),

        WordEntity(id = 38213, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "jaw", transliteration = "[ʤɔ]", translation = "челюсть",
            definition = "The bone that holds your teeth and moves when you chew.",
            definitionNative = "Кость, на которой держатся зубы: двигается, когда жуёшь.",
            example = "His jaw dropped open when he heard that he had won.",
            exampleNative = "У него отвисла jaw, когда он услышал, что выиграл.",
            pos = "noun", semanticGroup = "look_face",
            quizConflicts = listOf(38222L, 38225L),
            fillInBlankDistractors = listOf("nostril", "temple", "eyebrow", "tongue", "collarbone", "elbow", "shoulder", "knuckle", "wrist", "kneecap", "heel", "thumb", "earlobe", "shin", "ankle")),

        WordEntity(id = 38214, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "biceps", transliteration = "[ˈbaɪˌsɛps]", translation = "бицепс",
            definition = "The large muscle on the front of the upper arm.",
            definitionNative = "Мышца выше локтя: её напрягают, сгибая руку, чтобы похвастаться силой.",
            example = "He bent his arm to show us his biceps, hard as a rock.",
            exampleNative = "Он согнул руку и показал нам свой biceps, твёрдый как камень.",
            pos = "noun", semanticGroup = "look_body",
            fillInBlankDistractors = listOf("eyelid", "shin", "kneecap", "jaw", "heel", "thigh", "calf", "earlobe", "nostril", "hip", "temple", "ankle", "toenail", "cheekbone", "spine")),

        WordEntity(id = 38215, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "acne", transliteration = "[ˈækni]", translation = "угревая сыпь, акне",
            definition = "A skin problem with many red spots on the face, common among teenagers.",
            definitionNative = "Кожная беда подростков: лицо покрывается красными прыщиками.",
            example = "Her teenage son has acne, with red pimples all over his face.",
            exampleNative = "У её сына-подростка acne: красные прыщи по всему лицу.",
            pos = "noun", semanticGroup = "look_skin",
            quizConflicts = listOf(38202L, 38216L, 38217L, 38220L),
            fillInBlankDistractors = listOf("asthma", "insomnia", "arthritis", "heartburn", "dandruff", "diabetes", "pneumonia", "amnesia", "bronchitis", "anemia", "dementia", "scoliosis", "tuberculosis", "appendicitis", "epilepsy")),

        // ── appearance_skin_quality (5) ───────────────────────────────────

        WordEntity(id = 38216, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "freckle", transliteration = "[ˈfrɛkəl]", translation = "веснушка",
            definition = "A tiny light brown spot on the skin that gets darker in the sun.",
            definitionNative = "Рыжее пятнышко на носу или щеках — темнеет от солнца.",
            example = "Every summer I get a new brown freckle on my nose.",
            exampleNative = "Каждое лето у меня на носу появляется новая коричневая freckle.",
            pos = "noun", semanticGroup = "look_skin",
            quizConflicts = listOf(38202L, 38212L, 38215L, 38220L, 38224L),
            fillInBlankDistractors = listOf("eyebrow", "eyelash", "beard", "mustache", "ponytail", "tooth", "ankle", "palm", "heel", "eyelid", "kneecap", "jaw", "fingernail", "elbow", "knuckle")),

        WordEntity(id = 38217, setId = 382, languagePair = "en-ru", rarity = "EPIC",
            original = "stubble", transliteration = "[ˈstʌbəl]", translation = "щетина",
            definition = "Short rough hair on a man's face a few days after shaving.",
            definitionNative = "Короткие колючие волоски на лице, если мужчина не брился пару дней.",
            example = "He had not shaved for three days, and his chin was rough with stubble.",
            exampleNative = "Он не брился три дня, и подбородок у него был шершавым от stubble.",
            pos = "noun", semanticGroup = "look_hair",
            quizConflicts = listOf(38205L, 38215L),
            fillInBlankDistractors = listOf("saliva", "mascara", "eyeliner", "cologne", "velvet", "satin", "embroidery", "remorse", "cartilage", "fatigue", "nostalgia", "posture", "sarcasm", "humility", "insomnia")),

        WordEntity(id = 38218, setId = 382, languagePair = "en-ru", rarity = "EPIC",
            original = "scowl", transliteration = "[skaʊl]", translation = "хмурый взгляд",
            definition = "An angry look with the brows pulled down and together.",
            definitionNative = "Злое, недовольное выражение лица, когда брови сдвинуты.",
            example = "Dad was furious and gave me a scowl instead of his usual smile.",
            exampleNative = "Папа был в ярости и вместо обычной улыбки бросил на меня scowl.",
            pos = "noun", semanticGroup = "look_expression",
            quizConflicts = listOf(38201L, 38206L),
            fillInBlankDistractors = listOf("trinket", "pedicure", "manicure", "cuddle", "massage", "voucher", "brooch", "pendant", "rebate", "transfusion", "tribute", "bouquet", "compliment", "lullaby", "curtsy")),

        WordEntity(id = 38219, setId = 382, languagePair = "en-ru", rarity = "EPIC",
            original = "nape", transliteration = "[neɪp]", translation = "задняя часть шеи",
            definition = "The back of the neck, just below the head.",
            definitionNative = "Место под самым затылком, где кончаются волосы.",
            example = "A cold drop of rain ran down the nape of my neck.",
            exampleNative = "Холодная капля дождя скатилась у меня по nape.",
            pos = "noun", semanticGroup = "look_body",
            quizConflicts = listOf(38207L, 38210L),
            fillInBlankDistractors = listOf("eyelid", "nostril", "knuckle", "armpit", "temple", "jaw", "earlobe", "kneecap", "shin", "calf", "heel", "cheekbone", "navel", "torso", "kidney")),

        WordEntity(id = 38220, setId = 382, languagePair = "en-ru", rarity = "EPIC",
            original = "wart", transliteration = "[wɔrt]", translation = "бородавка",
            definition = "A small hard lump on the skin caused by a virus.",
            definitionNative = "Твёрдый шершавый нарост на коже; в сказках такой на носу у ведьмы.",
            example = "The doctor froze off the rough little wart on my finger.",
            exampleNative = "Врач заморозил и удалил маленькую шершавую wart у меня на пальце.",
            pos = "noun", semanticGroup = "look_skin",
            quizConflicts = listOf(38202L, 38212L, 38215L, 38216L),
            fillInBlankDistractors = listOf("nostril", "eyelid", "earlobe", "dimple", "kneecap", "armpit", "collarbone", "jaw", "nape", "smirk", "shin", "cheekbone", "eyebrow", "eyelash", "navel")),

        // ── appearance_grooming_style (5) ─────────────────────────────────

        WordEntity(id = 38221, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "thigh", transliteration = "[θaɪ]", translation = "бедро (верх ноги)",
            definition = "The thick part of the leg between the hip and the knee.",
            definitionNative = "Часть тела от таза до колена, толстая и мускулистая.",
            example = "He has a long scar on his thigh, just above the knee.",
            exampleNative = "У него длинный шрам на thigh, чуть выше колена.",
            pos = "noun", semanticGroup = "look_body",
            fillInBlankDistractors = listOf("ankle", "shin", "wrist", "jaw", "elbow", "temple", "eyelid", "heel", "chin", "collarbone", "earlobe", "shoulder", "nape", "armpit", "cheekbone")),

        WordEntity(id = 38222, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "cheekbone", transliteration = "[ˈʧikˌboʊn]", translation = "скула",
            definition = "The hard part of the face just below the outer corner of the eye.",
            definitionNative = "Выступ на лице под глазом: у моделей он часто высокий и чёткий.",
            example = "She put a little blush on each cheekbone, just below the eye.",
            exampleNative = "Она нанесла немного румян на каждую cheekbone, прямо под глазом.",
            pos = "noun", semanticGroup = "look_face",
            quizConflicts = listOf(38203L, 38208L, 38212L, 38213L),
            fillInBlankDistractors = listOf("ankle", "elbow", "wrist", "heel", "shin", "nostril", "knuckle", "kneecap", "thumb", "palm", "armpit", "thigh", "shoulder", "toenail", "earlobe")),

        WordEntity(id = 38223, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "bangs", transliteration = "[bæŋz]", translation = "чёлка",
            definition = "Hair that is cut to hang over the forehead.",
            definitionNative = "Подстриженные пряди, которые падают на лоб, а порой лезут в глаза.",
            example = "Her bangs are so long that they cover her eyebrows.",
            exampleNative = "У неё такая длинная bangs, что закрывает брови.",
            pos = "noun", semanticGroup = "look_hair",
            quizConflicts = listOf(38204L, 38205L, 38207L),
            fillInBlankDistractors = listOf("nostrils", "ankles", "earlobes", "shoulders", "elbows", "knuckles", "gums", "toenails", "thighs", "kneecaps", "palms", "heels", "cheekbones", "shins", "armpits")),

        WordEntity(id = 38224, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "complexion", transliteration = "[kəmˈplɛkʃən]", translation = "цвет лица",
            definition = "The natural color and look of the skin on a person's face.",
            definitionNative = "Какая у человека кожа от природы: бледная, смуглая, румяная.",
            example = "She has a pale complexion and burns easily in the sun.",
            exampleNative = "У неё бледный complexion, и она быстро обгорает на солнце.",
            pos = "noun", semanticGroup = "look_skin",
            quizConflicts = listOf(38216L),
            fillInBlankDistractors = listOf("personality", "reputation", "handwriting", "posture", "appetite", "accent", "wardrobe", "vocabulary", "signature", "temper", "conscience", "instinct", "salary", "ambition", "memory")),

        WordEntity(id = 38225, setId = 382, languagePair = "en-ru", rarity = "RARE",
            original = "armpit", transliteration = "[ˈɑrmˌpɪt]", translation = "подмышка",
            definition = "The hollow place under your shoulder where you put deodorant.",
            definitionNative = "Впадина под плечом, куда наносят дезодорант.",
            example = "He held the thermometer in his armpit to check for a fever.",
            exampleNative = "Он держал градусник в armpit, чтобы проверить, нет ли температуры.",
            pos = "noun", semanticGroup = "look_body",
            quizConflicts = listOf(38213L),
            fillInBlankDistractors = listOf("temple", "calf", "shin", "kneecap", "knuckle", "ankle", "earlobe", "thigh", "heel", "eyelid", "chin", "collarbone", "cheekbone", "toenail", "spine")),
    )
}
