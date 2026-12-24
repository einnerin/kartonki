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
            description = "Стрижки, мимика, фигура и черты",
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
            original = "bun", transliteration = "[bʌn]", translation = "пучок (причёска)",
            definition = "Hair gathered into a small round shape on the head.",
            definitionNative = "Волосы, собранные в маленький круглый узел на голове.",
            example = "Before the ballet, she put her hair up in a tight bun.",
            exampleNative = "Перед балетом она собрала волосы наверх в тугой bun.",
            pos = "noun", semanticGroup = "appearance_hairstyles", fillInBlankExclusions = listOf(38102L, 38103L, 38104L, 38105L),
            fillInBlankDistractors = listOf("fringe", "beard", "moustache", "nape", "eyebrow", "eyelash", "wrinkle", "freckle", "tattoo", "dimple", "necklace", "collar", "belt", "glove", "shoe", "sock", "sleeve", "pocket", "boot")),

        WordEntity(id = 38102, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "braid", transliteration = "[breɪd]", translation = "коса",
            definition = "Three strands of hair woven over and under each other.",
            definitionNative = "Три пряди волос, переплетённые между собой.",
            example = "Grandma divides her hair into three parts and weaves them into a long braid.",
            exampleNative = "Бабушка делит её волосы на три части и сплетает их в длинную braid.",
            pos = "noun", semanticGroup = "appearance_hairstyles", fillInBlankExclusions = listOf(38101L, 38103L, 38104L, 38105L),
            fillInBlankDistractors = listOf("fringe", "beard", "moustache", "sideburn", "eyebrow", "eyelash", "nape", "haircut", "hairbrush", "comb", "wrinkle", "freckle", "tattoo", "piercing", "necklace", "sleeve", "belt", "collar", "mirror")),

        WordEntity(id = 38103, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fringe", transliteration = "[frɪnʤ]", translation = "чёлка",
            definition = "Short hair cut to hang down over the forehead.",
            definitionNative = "Короткие волосы, спадающие на лоб.",
            example = "Her fringe has grown so long that it covers her eyes.",
            exampleNative = "Её fringe так отросла, что закрывает глаза.",
            pos = "noun", semanticGroup = "appearance_hairstyles", fillInBlankExclusions = listOf(38101L, 38102L, 38104L, 38105L),
            fillInBlankDistractors = listOf("ponytail", "bun", "beard", "moustache", "stubble", "nape", "chin", "cheek", "wart", "wrinkle", "grin", "nail", "ear", "tongue", "neck", "toe", "heel", "nose", "finger")),

        WordEntity(id = 38104, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "sideburns", transliteration = "[ˈsaɪdˌbɜːrnz]", translation = "бакенбарды",
            definition = "Strips of hair on the sides of a man's face, in front of the ears.",
            definitionNative = "Полоски волос по бокам мужского лица — перед ушами.",
            example = "The barber shaved off his beard but left the sideburns in front of his ears.",
            exampleNative = "Парикмахер сбрил ему бороду, но оставил sideburns перед ушами.",
            pos = "noun", semanticGroup = "appearance_hairstyles", fillInBlankExclusions = listOf(38101L, 38102L, 38103L, 38105L),
            fillInBlankDistractors = listOf("eyebrows", "eyelashes", "ponytails", "buns", "fringes", "lips", "teeth", "gums", "nostrils", "earrings", "glasses", "nails", "shoulders", "palms", "ankles", "knees", "elbows", "toes"),
            quizConflicts = listOf(38105L, 38116L)),

        WordEntity(id = 38105, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "stubble", transliteration = "[ˈstʌbəl]", translation = "щетина",
            definition = "Very short hair on a man's face, a few days after shaving.",
            definitionNative = "Очень короткие волосы на мужском лице — через пару дней после бритья.",
            example = "He had not shaved for three days, and his chin was rough with stubble.",
            exampleNative = "Он не брился три дня, и подбородок у него был шершавым от stubble.",
            pos = "noun", semanticGroup = "appearance_hairstyles", fillInBlankExclusions = listOf(38101L, 38102L, 38103L, 38104L, 38116L),
            fillInBlankDistractors = listOf("freckles", "blush", "sweat", "skin", "foam", "makeup", "lotion", "shampoo", "soap", "lipstick", "perfume", "cream", "oil", "milk", "honey", "butter", "ink", "silk", "jewellery"),
            quizConflicts = listOf(38104L, 38116L)),

        // ── appearance_expressions (5) ────────────────────────────────────

        WordEntity(id = 38106, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "grin", transliteration = "[ɡrɪn]", translation = "широкая улыбка",
            definition = "A wide happy smile that shows the teeth.",
            definitionNative = "Радостное выражение лица — рот растянут до ушей и видны зубы.",
            example = "He opened his present, and a huge happy grin spread across his face.",
            exampleNative = "Он открыл подарок, и по его лицу расплылась огромная счастливая grin.",
            pos = "noun", semanticGroup = "appearance_expressions", fillInBlankExclusions = listOf(38107L, 38108L, 38109L, 38110L, 38118L),
            fillInBlankDistractors = listOf("scowl", "frown", "glare", "wink", "sneer", "yawn", "wrinkle", "beard", "freckle", "birthmark", "tattoo", "wart", "scar", "bruise", "sigh", "shout", "cough", "fringe"),
            quizConflicts = listOf(38107L)),

        WordEntity(id = 38107, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "smirk", transliteration = "[smɜːrk]", translation = "самодовольная ухмылка",
            definition = "A small smile that looks pleased with itself or slightly mocking.",
            definitionNative = "Лёгкая улыбка свысока — будто человек считает себя умнее других.",
            example = "He had cheated and won, and now he looked at us with an amused smirk.",
            exampleNative = "Он сжульничал и выиграл, а теперь смотрел на нас с насмешливой smirk.",
            pos = "noun", semanticGroup = "appearance_expressions", fillInBlankExclusions = listOf(38106L, 38108L, 38109L, 38110L),
            quizConflicts = listOf(38106L),
            fillInBlankDistractors = listOf("scowl", "glare", "tear", "sob", "gasp", "yawn", "shiver", "limp", "wound", "wart", "fringe", "beard", "tattoo", "crease", "nape", "braid", "cough")),

        WordEntity(id = 38108, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "scowl", transliteration = "[skaʊl]", translation = "хмурый взгляд",
            definition = "An angry face with the brows pulled tight together.",
            definitionNative = "Злое лицо со сдвинутыми бровями — так смотрят, когда очень недовольны.",
            example = "His eyebrows came together in an angry scowl when he heard the lie.",
            exampleNative = "Когда он услышал ложь, его брови сошлись в сердитом scowl.",
            pos = "noun", semanticGroup = "appearance_expressions", fillInBlankExclusions = listOf(38106L, 38107L, 38109L, 38110L),
            fillInBlankDistractors = listOf("grin", "smile", "smirk", "wink", "blush", "laugh", "giggle", "yawn", "dimple", "kiss", "tear", "hug", "nod", "cheer", "bow", "whisper", "beard", "tattoo"),
            quizConflicts = listOf(38109L)),

        WordEntity(id = 38109, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "glare", transliteration = "[ɡlɛər]", translation = "пристальный сердитый взгляд",
            definition = "A long hard look that shows anger or strong feelings.",
            definitionNative = "Злые глаза, которые долго и в упор смотрят на обидчика.",
            example = "She shot him a furious glare across the dinner table.",
            exampleNative = "Через обеденный стол она метнула в него яростный glare.",
            pos = "noun", semanticGroup = "appearance_expressions", fillInBlankExclusions = listOf(38106L, 38107L, 38108L, 38110L),
            fillInBlankDistractors = listOf("grin", "smile", "smirk", "wink", "blush", "yawn", "giggle", "kiss", "hug", "nod", "shrug", "tear", "cuddle", "handshake", "compliment", "dimple", "freckle", "beard"),
            quizConflicts = listOf(38108L)),

        WordEntity(id = 38110, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wink", transliteration = "[wɪŋk]", translation = "подмигивание",
            definition = "A quick closing of one eye — usually a friendly or playful sign.",
            definitionNative = "Быстрое закрытие одного глаза — обычно дружеский или игривый знак.",
            example = "With a quick wink of his left eye, Grandpa showed that he was joking.",
            exampleNative = "Быстрым wink левого глаза дедушка показал, что шутит.",
            pos = "noun", semanticGroup = "appearance_expressions", fillInBlankExclusions = listOf(38106L, 38107L, 38108L, 38109L),
            fillInBlankDistractors = listOf("grin", "smile", "smirk", "scowl", "frown", "yawn", "nod", "kiss", "wave", "hug", "laugh", "shrug", "sneeze", "cough", "sigh", "sniff", "whisper", "clap")),

        // ── appearance_build_extra (5) ────────────────────────────────────

        WordEntity(id = 38111, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "burly", transliteration = "[ˈbɜːrli]", translation = "здоровенный, дюжий",
            definition = "Big and heavy in the body, looking rough and strong.",
            definitionNative = "Большой и тяжёлый телом — выглядит грубовато и крепко.",
            example = "He was so burly that his shoulders barely fitted through the door.",
            exampleNative = "Он был такой burly, что его плечи едва пролезали в дверь.",
            pos = "adjective", semanticGroup = "appearance_build_extra", fillInBlankExclusions = listOf(38112L, 38113L, 38114L, 38115L),
            fillInBlankDistractors = listOf("scrawny", "skinny", "slim", "slender", "thin", "bony", "frail", "tiny", "weak", "bald", "freckled", "curly", "blonde", "pale", "wrinkled", "shy", "polite", "sleepy", "clever"),
            quizConflicts = listOf(38112L, 38113L, 38115L)),

        WordEntity(id = 38112, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "stocky", transliteration = "[ˈstɒki]", translation = "коренастый",
            definition = "Short and solid, with a wide strong-looking body.",
            definitionNative = "Невысокий и плотный — с широким, крепким на вид телом.",
            example = "The bulldog is a short, stocky dog with a wide chest.",
            exampleNative = "Бульдог — невысокая stocky собака с широкой грудью.",
            pos = "adjective", semanticGroup = "appearance_build_extra", fillInBlankExclusions = listOf(38111L, 38113L, 38114L, 38115L),
            fillInBlankDistractors = listOf("slim", "slender", "skinny", "scrawny", "bony", "thin", "lanky", "frail", "delicate", "narrow", "tall", "weak", "graceful", "bald", "curly", "pointed", "hollow"),
            quizConflicts = listOf(38113L, 38115L, 38111L)),

        WordEntity(id = 38113, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "chubby", transliteration = "[ˈʧʌbi]", translation = "пухленький",
            definition = "Slightly fat in a soft, cute way — often said about kids or babies.",
            definitionNative = "Мягкий и кругленький — так с улыбкой говорят о малышах и их щёчках.",
            example = "The baby's cheeks are so chubby that his eyes almost disappear when he smiles.",
            exampleNative = "Щёки у малыша такие chubby, что, когда он улыбается, глаз почти не видно.",
            pos = "adjective", semanticGroup = "appearance_build_extra", fillInBlankExclusions = listOf(38111L, 38112L, 38114L, 38115L),
            fillInBlankDistractors = listOf("thin", "skinny", "bony", "scrawny", "slender", "slim", "hollow", "sunken", "muscular", "brawny", "narrow", "flat", "pale", "freckled", "smooth", "hairy", "dry", "clean", "cold"),
            quizConflicts = listOf(38112L, 38111L)),

        WordEntity(id = 38114, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "scrawny", transliteration = "[ˈskrɔːni]", translation = "тощий, костлявый",
            definition = "Unpleasantly thin and weak-looking — like you can see the bones.",
            definitionNative = "Неприятно худой и хилый на вид — будто его давно не кормили.",
            example = "The rescued kitten was so scrawny that we could feel every bone in its back.",
            exampleNative = "Спасённый котёнок был такой scrawny, что у него на спине прощупывалась каждая косточка.",
            pos = "adjective", semanticGroup = "appearance_build_extra", fillInBlankExclusions = listOf(38111L, 38112L, 38113L, 38115L),
            fillInBlankDistractors = listOf("plump", "chubby", "burly", "brawny", "stocky", "muscular", "fat", "heavy", "round", "huge", "strong", "fluffy", "curly", "playful", "clever", "loud", "lazy", "brave", "friendly")),

        WordEntity(id = 38115, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "brawny", transliteration = "[ˈbrɔːni]", translation = "крепкий, мускулистый",
            definition = "Big and strong in the body — with thick arms and broad shoulders.",
            definitionNative = "Большой и сильный телом — с толстыми руками и широкими плечами.",
            example = "He carried heavy stones for years and developed brawny arms and a powerful back.",
            exampleNative = "Он годами таскал тяжёлые камни, и руки у него стали brawny, а спина — мощной.",
            pos = "adjective", semanticGroup = "appearance_build_extra", fillInBlankExclusions = listOf(38111L, 38112L, 38113L, 38114L),
            quizConflicts = listOf(38112L, 38111L),
            fillInBlankDistractors = listOf("scrawny", "skinny", "slim", "slender", "thin", "bony", "chubby", "plump", "weak", "frail", "flabby", "feeble", "delicate", "tiny", "short", "narrow", "pale", "soft")),

        // ── appearance_face_extra (5) ─────────────────────────────────────

        WordEntity(id = 38116, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "whisker", transliteration = "[ˈwɪskər]", translation = "волосок (на лице)",
            definition = "A single hair that grows on a man's face, for example on his chin or cheek.",
            definitionNative = "Одна щетинка на подбородке или щеке мужчины — её легко пропустить при бритье.",
            example = "He shaved carefully but missed one long whisker under his chin.",
            exampleNative = "Он тщательно побрился, но пропустил один длинный whisker под подбородком.",
            pos = "noun", semanticGroup = "appearance_face_extra", fillInBlankExclusions = listOf(38117L, 38118L, 38119L, 38120L),
            fillInBlankDistractors = listOf("eyebrow", "eyelash", "sideburn", "wrinkle", "freckle", "wart", "dimple", "mole", "birthmark", "tattoo", "piercing", "fringe", "braid", "nostril", "crease", "gap", "cleft", "tooth", "tongue", "toe"),
            quizConflicts = listOf(38104L, 38105L)),

        WordEntity(id = 38117, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "nape", transliteration = "[neɪp]", translation = "задняя часть шеи",
            definition = "The back side of the neck, just below the head.",
            definitionNative = "Место сразу под затылком, где заканчиваются волосы.",
            example = "A cold drop of rain ran down the nape of my neck.",
            exampleNative = "Холодная капля дождя стекла у меня по nape.",
            pos = "noun", semanticGroup = "appearance_face_extra", fillInBlankExclusions = listOf(38116L, 38118L, 38119L, 38120L),
            fillInBlankDistractors = listOf("chin", "cheek", "forehead", "jaw", "palm", "heel", "ankle", "eyebrow", "eyelid", "elbow", "wrist", "lip", "toe", "nostril", "knee", "thumb", "shoulder", "ear", "fringe")),

        WordEntity(id = 38118, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "blush", transliteration = "[blʌʃ]", translation = "румянец",
            definition = "A soft pink colour on the cheeks from cold, joy or shame.",
            definitionNative = "Мягкий розовый оттенок на щеках — от холода, радости или стыда.",
            example = "A pink blush spread over her pale cheeks when he praised her singing.",
            exampleNative = "Когда он похвалил её пение, по её бледным щекам разлился розовый blush.",
            pos = "noun", semanticGroup = "appearance_face_extra", fillInBlankExclusions = listOf(38106L, 38107L, 38116L, 38117L, 38119L, 38120L),
            fillInBlankDistractors = listOf("scowl", "glare", "smirk", "frown", "wink", "dimple", "wrinkle", "freckle", "crease", "wart", "whisker", "tear", "tattoo", "piercing", "beard", "fringe", "braid", "gap", "yawn")),

        WordEntity(id = 38119, setId = 381, languagePair = "en-ru", rarity = "RARE",
            original = "cleft", transliteration = "[klɛft]", translation = "ямочка (на подбородке)",
            definition = "A small dent in the middle of the chin — common in some families.",
            definitionNative = "Небольшая бороздка посередине нижней части лица — будто делит её надвое.",
            example = "He finds it hard to shave the deep cleft in his chin.",
            exampleNative = "Ему трудно выбривать глубокую cleft на подбородке.",
            pos = "noun", semanticGroup = "appearance_face_extra", fillInBlankExclusions = listOf(38116L, 38117L, 38118L, 38120L, 38124L),
            fillInBlankDistractors = listOf("freckle", "whisker", "wart", "mole", "birthmark", "sideburn", "moustache", "eyebrow", "eyelash", "nostril", "cheek", "tattoo", "fringe", "braid", "blush", "grin", "tongue"),
            quizConflicts = listOf(38120L, 38123L)),

        WordEntity(id = 38120, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "gap", transliteration = "[ɡæp]", translation = "щель, промежуток",
            definition = "A small open space — for example, between two front teeth.",
            definitionNative = "Маленькое открытое пространство — например, между передними зубами.",
            example = "When she smiles, you can see a small gap between her front teeth.",
            exampleNative = "Когда она улыбается, видна небольшая gap между передними зубами.",
            pos = "noun", semanticGroup = "appearance_face_extra", fillInBlankExclusions = listOf(38116L, 38117L, 38118L, 38119L),
            fillInBlankDistractors = listOf("crease", "wrinkle", "freckle", "dimple", "wart", "birthmark", "tattoo", "piercing", "nostril", "cheek", "lip", "chin", "eyebrow", "braid", "fringe", "wink", "blush", "grin"),
            quizConflicts = listOf(38119L)),

        // ── appearance_skin_marks_extra (5) ───────────────────────────────

        WordEntity(id = 38121, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "tattoo", transliteration = "[təˈtuː]", translation = "татуировка",
            definition = "A picture or word inked into the skin so it stays for life.",
            definitionNative = "Рисунок или слово, нанесённые чернилами под кожу — на всю жизнь.",
            example = "He went to a studio and got a tattoo of a dragon on his back.",
            exampleNative = "Он пошёл в студию и сделал на спине tattoo с драконом.",
            pos = "noun", semanticGroup = "appearance_skin_marks_extra", fillInBlankExclusions = listOf(38122L, 38123L, 38124L, 38125L),
            fillInBlankDistractors = listOf("piercing", "birthmark", "wart", "freckle", "mole", "wrinkle", "crease", "dimple", "bruise", "blush", "beard", "fringe", "braid", "bun", "haircut", "massage", "whisker")),

        WordEntity(id = 38122, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "piercing", transliteration = "[ˈpɪərsɪŋ]", translation = "пирсинг",
            definition = "A small hole in the body for wearing rings or studs.",
            definitionNative = "Маленькое отверстие в теле — для колечек или маленьких украшений.",
            example = "She wears a tiny gold ring in the new piercing in her nose.",
            exampleNative = "В новом piercing в носу она носит крошечное золотое кольцо.",
            pos = "noun", semanticGroup = "appearance_skin_marks_extra", fillInBlankExclusions = listOf(38121L, 38123L, 38124L, 38125L),
            fillInBlankDistractors = listOf("tattoo", "birthmark", "wart", "freckle", "mole", "wrinkle", "crease", "dimple", "scar", "bruise", "pimple", "whisker", "eyelash", "eyebrow", "fringe", "braid", "beard", "blush", "grin")),

        WordEntity(id = 38123, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "crease", transliteration = "[kriːs]", translation = "складка, морщинка",
            definition = "A line on the skin where it folds — like at the corners of the eyes.",
            definitionNative = "Линия на коже в месте сгиба — например, в уголках глаз.",
            example = "The pillow left a deep red crease on his cheek while he slept.",
            exampleNative = "Пока он спал, подушка оставила у него на щеке глубокую красную crease.",
            pos = "noun", semanticGroup = "appearance_skin_marks_extra", fillInBlankExclusions = listOf(38121L, 38122L, 38124L, 38125L),
            fillInBlankDistractors = listOf("wart", "freckle", "mole", "birthmark", "tattoo", "piercing", "pimple", "whisker", "eyebrow", "eyelash", "beard", "sideburn", "fringe", "braid", "lip", "tooth", "grin", "wink", "smirk"),
            quizConflicts = listOf(38119L)),

        WordEntity(id = 38124, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "birthmark", transliteration = "[ˈbɜːrθˌmɑːrk]", translation = "родимое пятно",
            definition = "A coloured patch of skin that a baby already has when it comes into the world.",
            definitionNative = "Цветная отметина на коже, с которой человек появился на свет.",
            example = "She was born with a heart-shaped birthmark on her right shoulder.",
            exampleNative = "Она родилась с birthmark в форме сердца на правом плече.",
            pos = "noun", semanticGroup = "appearance_skin_marks_extra", fillInBlankExclusions = listOf(38121L, 38122L, 38123L, 38125L),
            fillInBlankDistractors = listOf("tattoo", "piercing", "wrinkle", "crease", "sunburn", "blister", "pimple", "whisker", "sideburn", "beard", "fringe", "braid", "haircut", "earring", "bandage", "badge")),

        WordEntity(id = 38125, setId = 381, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wart", transliteration = "[wɔːrt]", translation = "бородавка",
            definition = "A small hard rough lump on the skin, often on hands or fingers.",
            definitionNative = "Маленький твёрдый шершавый бугорок на коже — часто на руках или пальцах.",
            example = "He had a tiny wart on his thumb that the doctor froze off.",
            exampleNative = "У него на большом пальце руки была крошечная wart, которую врач удалил замораживанием.",
            pos = "noun", semanticGroup = "appearance_skin_marks_extra", fillInBlankExclusions = listOf(38121L, 38122L, 38123L, 38124L),
            fillInBlankDistractors = listOf("wrinkle", "crease", "dimple", "whisker", "piercing", "bruise", "cut", "nail", "eyelash", "tattoo", "gap", "blush", "beard", "fringe", "braid", "bandage", "plaster", "glove", "tooth")),
    )
}
