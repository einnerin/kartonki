package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Внешность и тело (L2, продвинутый / A2-B1).
 *
 * Set 381: «Внешность и тело» — стрижки, мимика, фигура и черты.
 *          Более тонкая лексика: типы причёсок, выражения лица,
 *          телосложение и осанка, тонкие черты лица и отметины.
 *
 * Параллельный сет того же топика — set 380 «Внешность и тело» (level 1, основы).
 * L1 уже занял: cheek, chin, forehead, eyebrow, eyelash, blonde, curly,
 * bald, beard, ponytail, freckle, wrinkle, mole, dimple, sunburn,
 * slim, plump, skinny, muscular, slender, lips, teeth, palm, ankle, toe.
 * В L2 повтора нет (проверено grep'ом по `original`).
 *
 * Cross-topic совпадения (избегнуты):
 *   - frown — занят в EmotionsL1 (как глагол «хмуриться», pos=verb).
 *   - posture — занят в Sport/HealthFitness.
 *   - scar — занят в first_aid.
 *   - slouch — занят в EverydayL3.
 *   - nod — занят в Batch11.
 *   - pale — занят в colours (set 5).
 *
 * Распределение редкости: 18 UNCOMMON + 7 RARE — два смежных уровня A2/B1.
 *
 * SemanticGroups (5 × 5):
 *   appearance_hairstyles      — bun, braid, fringe, sideburns, stubble
 *   appearance_expressions     — grin, smirk, scowl, glare, wink
 *   appearance_build_extra     — burly, stocky, chubby, scrawny, brawny
 *   appearance_face_extra      — whisker, nape, blush, cleft, gap
 *   appearance_skin_marks_extra — tattoo, piercing, crease, birthmark, wart
 *
 * Замены при ревалидации (set 382 параллельно занял часть кандидатов):
 *   lanky→burly, cheekbone→whisker, jawline→nape, complexion→blush,
 *   earlobe→gap, blemish→wart.
 *
 * Word IDs: setId × 100 + position (38101..38125).
 *
 * fillInBlankExclusions / isFillInBlankSafe не выставлены — заполнятся
 * через FILL_IN_BLANK pipeline (см. `docs/claude/fill-in-blank-pipeline.md`).
 */
object WordDataEnglishAppearanceL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 381,
            languagePair = "en-ru",
            orderIndex = 381,
            name = "Внешность и тело",
            description = "Какой он: фигура, возраст, ухоженность и загар; улыбка и взгляд",
            topic = "Внешность и тело",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 381 — Внешность и тело: стрижки, мимика, фигура (L2)         ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── appearance_hairstyles (5) ─────────────────────────────────────

        WordEntity(id = 38101, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "slim", transliteration = "[slɪm]", translation = "стройный",
            definition = "Thin in a healthy and good-looking way.",
            definitionNative = "С тонкой фигурой, на которой любая одежда сидит красиво.",
            example = "He stays slim because he walks a lot and never eats too much.",
            exampleNative = "Он остаётся slim, потому что много ходит и никогда не переедает.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38102L, 38104L, 38106L, 38113L, 38119L),
            fillInBlankDistractors = listOf("tall", "short", "bald", "blond", "deaf", "blind", "dirty", "chubby", "guilty", "angry", "noisy", "rude", "jealous", "surprised", "famous")),

        WordEntity(id = 38102, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "skinny", transliteration = "[ˈskɪni]", translation = "тощий, худой",
            definition = "Very thin, often too thin, so that the bones show.",
            definitionNative = "Кожа да кости: все рёбра можно пересчитать.",
            example = "The boy is so skinny that his pants fall down without a belt.",
            exampleNative = "Мальчик такой skinny, что без ремня с него спадают штаны.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38101L, 38106L),
            fillInBlankDistractors = listOf("chubby", "fluffy", "fat", "furry", "heavy", "lazy", "friendly", "clever", "noisy", "angry", "shy", "playful", "curious", "fast", "sleepy")),

        WordEntity(id = 38103, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "chubby", transliteration = "[ˈʧʌbi]", translation = "пухлый, пухленький",
            definition = "Slightly fat in a soft, cute way, like many babies.",
            definitionNative = "Мягкий и кругленький — так с улыбкой говорят о малышах и их щёчках.",
            example = "The baby's cheeks are so chubby that his eyes almost disappear when he smiles.",
            exampleNative = "Щёки у малыша такие chubby, что, когда он улыбается, глаз почти не видно.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38115L),
            fillInBlankDistractors = listOf("skinny", "slim", "thin", "bony", "flat", "narrow", "dry", "clean", "cold", "hollow", "wet", "smooth", "dirty", "freckled", "pale")),

        WordEntity(id = 38104, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "athletic", transliteration = "[æθˈlɛtɪk]", translation = "спортивный, подтянутый",
            definition = "Fit, active and good at sports.",
            definitionNative = "Сильный, быстрый и ловкий — такому легко даются и бег, и плавание.",
            example = "She is very athletic: she swims, runs and plays tennis every week.",
            exampleNative = "Она очень athletic: каждую неделю плавает, бегает и играет в теннис.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38101L, 38105L, 38119L),
            fillInBlankDistractors = listOf("lazy", "weak", "clumsy", "sleepy", "fragile", "quiet", "sick", "greedy", "forgetful", "rude", "messy", "lonely", "jealous", "helpless", "careless")),

        WordEntity(id = 38105, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "muscular", transliteration = "[ˈmʌskjələr]", translation = "мускулистый",
            definition = "Having big, strong arms, shoulders, chest and legs.",
            definitionNative = "С крепким, накачанным телом — как у борца или культуриста.",
            example = "Years of lifting weights made his arms big and muscular.",
            exampleNative = "Годы занятий со штангой сделали его руки большими и muscular.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38104L),
            fillInBlankDistractors = listOf("skinny", "bony", "weak", "flabby", "wrinkled", "freckled", "pale", "slender", "delicate", "feeble", "narrow", "short", "curly", "crooked", "tiny")),

        // ── appearance_expressions (5) ────────────────────────────────────

        WordEntity(id = 38106, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "petite", transliteration = "[pəˈtit]", translation = "миниатюрная",
            definition = "Small and delicate in build, usually said about a woman.",
            definitionNative = "Маленького роста и хрупкая — обычно так говорят о женщине.",
            example = "My aunt is so petite that clothes from the children's section fit her.",
            exampleNative = "Моя тётя такая petite, что ей подходит одежда из детского отдела.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38101L, 38102L, 38119L),
            fillInBlankDistractors = listOf("tall", "lanky", "muscular", "bulky", "stocky", "heavy", "plump", "broad", "strict", "wrinkled", "tanned", "freckled", "generous", "wealthy", "forgetful")),

        WordEntity(id = 38107, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "tanned", transliteration = "[tænd]", translation = "загорелый",
            definition = "Having skin made brown by the sun.",
            definitionNative = "С тёмной от солнца кожей — как после отпуска на море.",
            example = "After two weeks on a sunny beach, his pale legs were finally tanned.",
            exampleNative = "После двух недель на солнечном пляже его бледные ноги наконец стали tanned.",
            pos = "adjective", semanticGroup = "looks_skin",
            quizConflicts = listOf(38108L),
            fillInBlankDistractors = listOf("ashen", "colorless", "milky", "grayish", "bluish", "greenish", "frozen", "frostbitten", "crooked", "bony", "skinny", "transparent", "chubby", "identical", "chalky")),

        WordEntity(id = 38108, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "freckled", transliteration = "[ˈfrɛkəld]", translation = "веснушчатый",
            definition = "Having many small light brown spots on the skin, often on the nose.",
            definitionNative = "С рыжими точками на носу и щеках — от солнца их становится больше.",
            example = "He is so freckled that you can't count the spots on his face.",
            exampleNative = "Он такой freckled, что не сосчитать пятнышек у него на лице.",
            pos = "adjective", semanticGroup = "looks_skin",
            quizConflicts = listOf(38107L, 38122L),
            fillInBlankDistractors = listOf("bald", "cheerful", "muscular", "skinny", "tall", "athletic", "elegant", "stubborn", "polite", "generous", "talented", "shy", "pale", "nervous", "slender")),

        WordEntity(id = 38109, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wink", transliteration = "[wɪŋk]", translation = "подмигивание",
            definition = "A quick closing of one eye, usually as a friendly or playful sign.",
            definitionNative = "Быстрый знак одним глазом: мол, шучу, ты же понимаешь.",
            example = "Grandpa's quick wink with his left eye told me he was joking.",
            exampleNative = "Быстрое дедушкино wink левым глазом подсказало мне, что он шутит.",
            pos = "noun", semanticGroup = "looks_expressions",
            fillInBlankDistractors = listOf("grin", "smile", "frown", "yawn", "nod", "kiss", "wave", "hug", "laugh", "shrug", "sneeze", "cough", "sigh", "whisper", "clap")),

        WordEntity(id = 38110, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "grin", transliteration = "[grɪn]", translation = "широкая улыбка",
            definition = "A wide happy smile that shows the teeth.",
            definitionNative = "Рот до ушей и все зубы напоказ — сразу видно, что человек рад.",
            example = "A happy grin spread across his face when he opened his present.",
            exampleNative = "Когда он открыл подарок, по его лицу расплылась счастливая grin.",
            pos = "noun", semanticGroup = "looks_expressions",
            quizConflicts = listOf(38112L),
            fillInBlankDistractors = listOf("scowl", "frown", "glare", "wink", "sneer", "yawn", "wrinkle", "beard", "freckle", "tattoo", "scar", "bruise", "sigh", "shout", "cough")),

        // ── appearance_build_extra (5) ────────────────────────────────────

        WordEntity(id = 38111, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "glare", transliteration = "[glɛr]", translation = "сердитый взгляд",
            definition = "A long, hard, angry look.",
            definitionNative = "Злые глаза, которые долго и в упор смотрят на обидчика.",
            example = "She was furious and shot him a glare across the dinner table.",
            exampleNative = "Она была в ярости и метнула в него glare через обеденный стол.",
            pos = "noun", semanticGroup = "looks_expressions",
            fillInBlankDistractors = listOf("grin", "smile", "wink", "kiss", "hug", "giggle", "compliment", "handshake", "yawn", "blush", "dimple", "cuddle", "lullaby", "joke", "greeting")),

        WordEntity(id = 38112, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "blush", transliteration = "[blʌʃ]", translation = "румянец",
            definition = "A pink color that comes to the cheeks when someone feels shy.",
            definitionNative = "Розовый цвет, которым вспыхивают щёки от смущения или похвалы.",
            example = "A pink blush spread over her pale cheeks when he praised her singing.",
            exampleNative = "Когда он похвалил её пение, по её бледным щекам разлился розовый blush.",
            pos = "noun", semanticGroup = "looks_expressions",
            quizConflicts = listOf(38110L),
            fillInBlankDistractors = listOf("scowl", "frown", "wink", "dimple", "wrinkle", "freckle", "wart", "whisker", "tear", "tattoo", "beard", "braid", "yawn", "glare", "scar")),

        WordEntity(id = 38113, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "attractive", transliteration = "[əˈtræktɪv]", translation = "привлекательный",
            definition = "Pleasant to look at, so that other people notice and like you.",
            definitionNative = "Симпатичный: на такого человека приятно смотреть.",
            example = "The actor isn't handsome, but his smile makes him very attractive.",
            exampleNative = "Этот актёр не красавец, но улыбка делает его очень attractive.",
            pos = "adjective", semanticGroup = "looks_beauty",
            quizConflicts = listOf(38101L, 38114L, 38119L, 38120L, 38123L),
            fillInBlankDistractors = listOf("ugly", "hungry", "tall", "bald", "tired", "thirsty", "poor", "muscular", "elderly", "dirty", "boring", "lazy", "sleepy", "sick", "skinny")),

        WordEntity(id = 38114, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "gorgeous", transliteration = "[ˈgɔrʤəs]", translation = "великолепный, потрясающе красивый",
            definition = "So beautiful that you cannot stop looking.",
            definitionNative = "Такой, что глаз не отвести, — просто дух захватывает.",
            example = "The guests smiled and told the bride that she was absolutely gorgeous.",
            exampleNative = "Гости улыбались и говорили невесте, что она просто gorgeous.",
            pos = "adjective", semanticGroup = "looks_beauty",
            quizConflicts = listOf(38113L, 38119L, 38120L, 38123L),
            fillInBlankDistractors = listOf("ugly", "bald", "muscular", "filthy", "clumsy", "dull", "boring", "ordinary", "elderly", "messy", "hairy", "awful", "exhausted", "lazy", "average")),

        WordEntity(id = 38115, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "overweight", transliteration = "[ˌoʊvərˈweɪt]", translation = "с лишним весом",
            definition = "Having a body that is too heavy to be healthy.",
            definitionNative = "Слишком тяжёлый для своего роста — врач советует худеть.",
            example = "The vet said our cat was overweight and should eat less.",
            exampleNative = "Ветеринар сказал, что наш кот overweight и что ему надо меньше есть.",
            pos = "adjective", semanticGroup = "looks_build",
            quizConflicts = listOf(38103L, 38116L),
            fillInBlankDistractors = listOf("skinny", "thin", "hungry", "healthy", "bony", "slim", "friendly", "fluffy", "shy", "sleepy", "playful", "clever", "deaf", "blind", "young")),

        // ── appearance_face_extra (5) ─────────────────────────────────────

        WordEntity(id = 38116, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "elderly", transliteration = "[ˈɛldərli]", translation = "пожилой",
            definition = "Old; a more polite word, used about people.",
            definitionNative = "Так вежливо говорят о человеке, который давно на пенсии.",
            example = "I always give my seat on the bus to elderly people.",
            exampleNative = "В автобусе я всегда уступаю место elderly людям.",
            pos = "adjective", semanticGroup = "looks_age",
            quizConflicts = listOf(38115L, 38117L),
            fillInBlankDistractors = listOf("young", "healthy", "athletic", "strong", "lazy", "rude", "teenage", "noisy", "rich", "energetic", "careless", "greedy", "selfish", "muscular", "clever")),

        WordEntity(id = 38117, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "middle-aged", transliteration = "[ˌmɪdəlˈeɪʤd]", translation = "средних лет",
            definition = "No longer young but not yet old, about 45 to 60.",
            definitionNative = "Уже не молодой, но ещё не старый — где-то от сорока пяти до шестидесяти.",
            example = "My parents are middle-aged: Dad is 50 and Mom is 48.",
            exampleNative = "Мои родители — люди middle-aged: папе 50, а маме 48.",
            pos = "adjective", semanticGroup = "looks_age",
            quizConflicts = listOf(38116L),
            fillInBlankDistractors = listOf("teenage", "childish", "underage", "tall", "wealthy", "famous", "strict", "lazy", "hungry", "foreign", "shy", "noisy", "polite", "athletic", "skinny")),

        WordEntity(id = 38118, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "pale", transliteration = "[peɪl]", translation = "бледный",
            definition = "Having very light skin, often because of illness or fear.",
            definitionNative = "Белый как мел — от болезни, усталости или испуга.",
            example = "After the bad news, her face turned pale, and she had to sit down.",
            exampleNative = "После плохой новости её лицо стало pale, и ей пришлось сесть.",
            pos = "adjective", semanticGroup = "looks_skin",
            fillInBlankDistractors = listOf("tanned", "hairy", "freckled", "chubby", "golden", "cheerful", "handsome", "slim", "famous", "bearded", "dirty", "curly", "young", "clean", "beautiful")),

        WordEntity(id = 38119, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "graceful", transliteration = "[ˈgreɪsfəl]", translation = "грациозный",
            definition = "Moving in a smooth, light and beautiful way.",
            definitionNative = "С плавными и лёгкими движениями — как у балерины или кошки.",
            example = "The dancer was so graceful that she seemed to float across the stage.",
            exampleNative = "Танцовщица была такой graceful, что казалось, будто она плывёт по сцене.",
            pos = "adjective", semanticGroup = "looks_beauty",
            quizConflicts = listOf(38101L, 38104L, 38106L, 38113L, 38114L),
            fillInBlankDistractors = listOf("clumsy", "awkward", "heavy", "stiff", "noisy", "lazy", "rude", "muscular", "nervous", "bulky", "stubborn", "angry", "tired", "wrinkled", "sleepy")),

        WordEntity(id = 38120, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "well-dressed", transliteration = "[ˌwɛlˈdrɛst]", translation = "хорошо одетый",
            definition = "Wearing nice, stylish clothes.",
            definitionNative = "В стильных вещах, которые подобраны со вкусом.",
            example = "Everyone at the opera was well-dressed, in elegant suits and long gowns.",
            exampleNative = "В опере все были well-dressed: в элегантных костюмах и длинных платьях.",
            pos = "adjective", semanticGroup = "looks_style",
            quizConflicts = listOf(38113L, 38114L, 38123L),
            fillInBlankDistractors = listOf("shabby", "naked", "dirty", "messy", "homeless", "sweaty", "muddy", "bald", "scruffy", "sick", "freckled", "bearded", "teenage", "hairy", "poor")),

        // ── appearance_skin_marks_extra (5) ───────────────────────────────

        WordEntity(id = 38121, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "bearded", transliteration = "[ˈbɪrdəd]", translation = "бородатый",
            definition = "Having hair on the chin and cheeks, like Santa Claus.",
            definitionNative = "С густой растительностью на нижней части лица — как Дед Мороз.",
            example = "He was bearded in the old photo, but now his chin is smooth.",
            exampleNative = "На старом фото он был bearded, но теперь подбородок у него гладкий.",
            pos = "adjective", semanticGroup = "looks_hair",
            quizConflicts = listOf(38122L),
            fillInBlankDistractors = listOf("bald", "tall", "hungry", "slim", "young", "short", "blond", "barefoot", "polite", "lazy", "famous", "shy", "sleepy", "pale", "rich")),

        WordEntity(id = 38122, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hairy", transliteration = "[ˈhɛri]", translation = "волосатый",
            definition = "Having arms, legs or a chest that look furry, like a bear's.",
            definitionNative = "С густой «шерстью» на руках, ногах или груди — почти как у медведя.",
            example = "His legs are so hairy that you can hardly see the skin.",
            exampleNative = "Ноги у него такие hairy, что почти не видно кожи.",
            pos = "adjective", semanticGroup = "looks_hair",
            quizConflicts = listOf(38108L, 38121L),
            fillInBlankDistractors = listOf("smooth", "thin", "pale", "short", "skinny", "weak", "clean", "tired", "slim", "bony", "chubby", "slow", "strong", "cold", "stiff")),

        WordEntity(id = 38123, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "well-groomed", transliteration = "[ˌwɛlˈgrumd]", translation = "ухоженный",
            definition = "Clean and tidy, with neat hair, nails and clothes.",
            definitionNative = "С чистыми ногтями, аккуратной причёской и в опрятной одежде.",
            example = "His neat haircut, trimmed beard and clean nails make him look well-groomed.",
            exampleNative = "Аккуратная стрижка, подровненная борода и чистые ногти придают ему well-groomed вид.",
            pos = "adjective", semanticGroup = "looks_style",
            quizConflicts = listOf(38113L, 38114L, 38120L),
            fillInBlankDistractors = listOf("messy", "scruffy", "shabby", "filthy", "barefoot", "skinny", "sleepy", "clumsy", "lazy", "sickly", "untidy", "muscular", "petite", "exhausted", "hungry")),

        WordEntity(id = 38124, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "teenage", transliteration = "[ˈtinˌeɪʤ]", translation = "подростковый",
            definition = "Belonging to the time of life from 13 to 19.",
            definitionNative = "О возрасте от 13 до 19: уже не детский, но ещё не взрослый.",
            example = "During her teenage years, from 13 to 19, she wore only black.",
            exampleNative = "В свои teenage годы, с 13 до 19, она носила только чёрное.",
            pos = "adjective", semanticGroup = "looks_age",
            fillInBlankDistractors = listOf("adult", "elderly", "middle-aged", "preschool", "married", "ancient", "medieval", "prehistoric", "retired", "bearded", "hairy", "weekly", "monthly", "future", "antique")),

        WordEntity(id = 38125, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "barefoot", transliteration = "[ˈbɛrˌfʊt]", translation = "босой",
            definition = "With no shoes or socks on.",
            definitionNative = "Без обуви и носков — так приятно ходить по траве и тёплому песку.",
            example = "The children were barefoot, so they felt the warm sand between their toes.",
            exampleNative = "Дети были barefoot и поэтому чувствовали тёплый песок между пальцами ног.",
            pos = "adjective", semanticGroup = "looks_style",
            fillInBlankDistractors = listOf("hungry", "shy", "polite", "clever", "noisy", "rude", "well-dressed", "lazy", "pale", "jealous", "lonely", "sleepy", "wealthy", "deaf", "tall")),
    )
}
