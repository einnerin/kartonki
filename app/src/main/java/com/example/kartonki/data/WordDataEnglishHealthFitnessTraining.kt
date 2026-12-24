package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — «Здоровье и фитнес» (level 2, дополнительный сет).
 *
 * Set 453: «Здоровье и фитнес» — виды тренировок и фитнес-форматы (L2 / UNCOMMON+RARE).
 *
 * Расширяет тему «Здоровье и фитнес» (уже 5 сетов: 345 L1, 346 L2, 347 L3, 354 L4, 355 L5).
 * Этот шестой сет фокусируется на ИМЕНОВАННЫХ форматах тренировок и стилях:
 *   - HIIT-протоколы (Tabata, EMOM, AMRAP, fartlek, metcon)
 *   - Боевые единоборства как фитнес (kickboxing, MMA, wrestling, capoeira, sparring)
 *   - Системные дисциплины (CrossFit, powerlifting, bodybuilding, tai chi, qigong)
 *   - Групповые занятия (bootcamp, aerobics, spinning, Zumba, barre)
 *   - Базовые движения с собственным весом (pull-up, push-up, chin-up, muscle-up, box jump)
 *
 * Распределение редкости: 11 UNCOMMON + 14 RARE — два смежных уровня шкалы.
 *
 * Все 25 слов проверены на дубли с уже существующими сетами темы (345/346/347/354/355).
 * Cross-topic дубли: НЕТ — слова не пересекаются ни с одним сетом базы (проверено
 * grep -rFlw по всей директории data/).
 *
 * SemanticGroups (5 × 5):
 *   fitness_training_intervals    — Tabata, EMOM, AMRAP, fartlek, metcon
 *   fitness_training_combat       — kickboxing, MMA, wrestling, capoeira, sparring
 *   fitness_training_disciplines  — CrossFit, powerlifting, bodybuilding, tai chi, qigong
 *   fitness_training_classes      — bootcamp, aerobics, spinning, Zumba, barre
 *   fitness_training_bodyweight   — pull-up, push-up, chin-up, muscle-up, box jump
 *
 * Word IDs: 45301..45325 (setId × 100 + position).
 *
 * fillInBlankExclusions заполнит pipeline (см. fill-in-blank-pipeline.md).
 * Регистрация в WordRegistry / bump WordDataVersion — централизованно.
 */
object WordDataEnglishHealthFitnessTraining {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 453, languagePair = "en-ru", orderIndex = 453,
            name = "Здоровье и фитнес",
            description = "Виды тренировок: интервальные, единоборства, групповые занятия",
            topic = "Здоровье и фитнес", level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── fitness_training_intervals (5) ────────────────────────────────────

        WordEntity(id = 45301, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "Tabata", transliteration = "[təˈbɑːtə]", translation = "табата",
            definition = "A short workout pattern of twenty seconds hard, ten seconds rest, eight rounds.",
            definitionNative = "Короткий формат: двадцать секунд на пределе, десять секунд паузы, восемь циклов.",
            example = "Twenty seconds of work, ten seconds of rest, eight times: that is Tabata.",
            exampleNative = "Двадцать секунд работы, десять секунд отдыха, и так восемь раз — это Tabata.",
            pos = "noun", semanticGroup = "fitness_training_intervals", fillInBlankExclusions = listOf(45302L, 45303L, 45304L, 45305L),
            fillInBlankDistractors = listOf("Zumba", "CrossFit", "Pilates", "Nordic walking", "Bikram yoga", "Muay Thai", "Krav Maga", "Thai boxing", "Brazilian jiu-jitsu", "Greco-Roman wrestling", "Irish dancing", "Scottish dancing", "Formula One", "Wimbledon", "Scrabble", "Monopoly", "Tetris"),
            quizConflicts = listOf(45304L, 45305L, 45302L, 45303L)),

        WordEntity(id = 45302, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "EMOM", transliteration = "[ˈiːmɒm]", translation = "подход каждую минуту",
            definition = "A format where a new set of exercises starts every sixty seconds and you rest until the next one.",
            definitionNative = "Формат: раз в 60 секунд начинаешь новое задание, а оставшееся время отдыхаешь.",
            example = "At the start of every minute we did five push-ups, then rested: a classic EMOM.",
            exampleNative = "В начале каждой минуты мы делали пять отжиманий, а потом отдыхали — классический EMOM.",
            pos = "noun", semanticGroup = "fitness_training_intervals", fillInBlankExclusions = listOf(45301L, 45303L, 45304L, 45305L),
            quizConflicts = listOf(45305L, 45311L, 45301L, 45303L),
            fillInBlankDistractors = listOf("BMX", "GPS", "BMI", "MRI", "ECG", "EEG", "IQ", "CV", "PIN", "FAQ", "ATM", "SUV", "UFO", "SOS", "VIP", "MBA", "CEO", "AMRAP")),

        WordEntity(id = 45303, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "AMRAP", transliteration = "[ˈæmræp]", translation = "как можно больше раундов",
            definition = "A timed format where you repeat a list of exercises again and again until the clock stops.",
            definitionNative = "Формат с таймером: повторяешь список упражнений круг за кругом, пока не кончится время.",
            example = "Do as many rounds as you can in twenty minutes — that is what AMRAP means.",
            exampleNative = "Сделать как можно больше кругов за двадцать минут — вот что значит AMRAP.",
            pos = "noun", semanticGroup = "fitness_training_intervals", fillInBlankExclusions = listOf(45301L, 45302L, 45304L, 45305L),
            fillInBlankDistractors = listOf("EMOM", "MMA", "BMX", "BMI", "UFC", "NBA", "ECG", "MRI", "GPS", "DNA", "PIN", "FAQ", "VIP", "CEO", "SOS", "UFO", "ATM"),
            quizConflicts = listOf(45305L, 45301L, 45302L, 45311L)),

        WordEntity(id = 45304, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "fartlek", transliteration = "[ˈfɑːrtlek]", translation = "фартлек",
            definition = "A run that mixes fast bursts and slow easy parts on the fly, without strict timing.",
            definitionNative = "Бег с произвольным чередованием быстрых рывков и медленных лёгких отрезков.",
            example = "During a fartlek, runners sprint, jog and sprint again whenever they feel like it.",
            exampleNative = "Во время fartlek бегуны ускоряются, бегут трусцой и снова ускоряются, когда захотят.",
            pos = "noun", semanticGroup = "fitness_training_intervals", fillInBlankExclusions = listOf(45301L, 45302L, 45303L, 45305L),
            fillInBlankDistractors = listOf("push-up", "pull-up", "sit-up", "squat", "lunge", "plank", "deadlift", "bench press", "handstand", "headstand", "long jump", "high jump", "pole vault", "sack race", "boxing match", "swimming lesson", "massage"),
            quizConflicts = listOf(45305L, 45301L)),

        WordEntity(id = 45305, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "metcon", transliteration = "[ˈmetkɒn]", translation = "меткон",
            definition = "A short conditioning piece that hammers the heart and lungs to the limit.",
            definitionNative = "Короткий комплекс на выносливость, нагружающий сердце и лёгкие до предела.",
            example = "Our metcon today was ten fast minutes of rowing, burpees and kettlebells with no rest.",
            exampleNative = "Наш сегодняшний metcon — десять быстрых минут без отдыха: гребля, бёрпи и гири.",
            pos = "noun", semanticGroup = "fitness_training_intervals", fillInBlankExclusions = listOf(45301L, 45302L, 45303L, 45304L),
            fillInBlankDistractors = listOf("yoga class", "barre class", "stretching session", "dance lesson", "swimming lesson", "boxing match", "tennis match", "football match", "marathon", "hike", "bench press", "deadlift", "plank", "chess game", "massage", "sauna", "bike ride"),
            quizConflicts = listOf(45316L, 45301L, 45302L, 45303L, 45304L, 45311L)),

        // ── fitness_training_combat (5) ───────────────────────────────────────

        WordEntity(id = 45306, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "kickboxing", transliteration = "[ˈkɪkbɒksɪŋ]", translation = "кикбоксинг",
            definition = "A combat sport where you strike with your fists and your feet, popular in gyms too.",
            definitionNative = "Боевой спорт: бьют и руками, и ногами; в залах им занимаются и ради кардио.",
            example = "In kickboxing, you hit your opponent with both your fists and your feet.",
            exampleNative = "В kickboxing соперника бьют и кулаками, и ногами.",
            pos = "noun", semanticGroup = "fitness_training_combat", fillInBlankExclusions = listOf(45307L, 45308L, 45309L, 45310L),
            fillInBlankDistractors = listOf("boxing", "wrestling", "judo", "sumo", "fencing", "tai chi", "archery", "powerlifting", "bodybuilding", "weightlifting", "gymnastics", "aerobics", "badminton", "handball", "volleyball", "table tennis", "rowing", "squash"),
            quizConflicts = listOf(45307L, 45309L, 45310L)),

        WordEntity(id = 45307, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "MMA", transliteration = "[ˌemeˈmeɪ]", translation = "смешанные единоборства",
            definition = "A full-contact sport that lets fighters use striking, wrestling and ground holds.",
            definitionNative = "Полноконтактный спорт: можно бить руками и ногами, бросать соперника и удерживать его на полу.",
            example = "In MMA, fighters can punch, kick, wrestle and even choke an opponent on the ground.",
            exampleNative = "В MMA бойцы могут бить руками и ногами, бороться и даже душить соперника на полу.",
            pos = "noun", semanticGroup = "fitness_training_combat", fillInBlankExclusions = listOf(45306L, 45308L, 45309L, 45310L),
            quizConflicts = listOf(45306L, 45308L, 45309L, 45310L),
            fillInBlankDistractors = listOf("EMOM", "AMRAP", "HIIT", "BMX", "FIFA", "VAR", "PE", "BMI", "GPS", "DNA", "NASA", "IT", "HR", "DIY", "AI", "CCTV", "PR")),

        WordEntity(id = 45308, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wrestling", transliteration = "[ˈreslɪŋ]", translation = "борьба",
            definition = "A grappling sport where you try to pin the other person to the mat.",
            definitionNative = "Контактный спорт, в котором задача — прижать соперника спиной к ковру.",
            example = "In wrestling, you win by pinning your opponent's shoulders to the mat.",
            exampleNative = "В wrestling побеждает тот, кто прижмёт лопатки соперника к ковру.",
            pos = "noun", semanticGroup = "fitness_training_combat", fillInBlankExclusions = listOf(45306L, 45307L, 45309L, 45310L),
            fillInBlankDistractors = listOf("boxing", "kickboxing", "fencing", "karate", "taekwondo", "tai chi", "powerlifting", "bodybuilding", "weightlifting", "gymnastics", "archery", "aerobics", "badminton", "handball", "volleyball", "table tennis", "rowing", "squash"),
            quizConflicts = listOf(45307L, 45310L)),

        WordEntity(id = 45309, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "capoeira", transliteration = "[ˌkæpuˈeərə]", translation = "капоэйра",
            definition = "A Brazilian art that blends fight moves, dance and acrobatics with live music.",
            definitionNative = "Бразильское искусство, смешивающее боевые движения, танец и акробатику под живую музыку.",
            example = "In Brazil, people practise capoeira in a circle, mixing kicks, dance and acrobatics to live music.",
            exampleNative = "В Бразилии capoeira занимаются в кругу, смешивая удары ногами, танец и акробатику под живую музыку.",
            pos = "noun", semanticGroup = "fitness_training_combat", fillInBlankExclusions = listOf(45306L, 45307L, 45308L, 45310L),
            fillInBlankDistractors = listOf("boxing", "wrestling", "karate", "judo", "taekwondo", "kendo", "sumo", "fencing", "tai chi", "qigong", "yoga", "aerobics", "ballet", "archery", "powerlifting", "bodybuilding", "weightlifting"),
            quizConflicts = listOf(45306L, 45307L)),

        WordEntity(id = 45310, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "sparring", transliteration = "[ˈspɑːrɪŋ]", translation = "спарринг",
            definition = "A practice fight at controlled speed, used to test moves between two trained partners.",
            definitionNative = "Учебный бой в контролируемом темпе для отработки движений между двумя партнёрами.",
            example = "During sparring, two boxers practise real punches on each other but hold back their full power.",
            exampleNative = "Во время sparring два боксёра отрабатывают настоящие удары друг на друге, но бьют не в полную силу.",
            pos = "noun", semanticGroup = "fitness_training_combat", fillInBlankExclusions = listOf(45306L, 45307L, 45308L, 45309L),
            fillInBlankDistractors = listOf("stretching", "skipping", "jogging", "weightlifting", "powerlifting", "spinning", "aerobics", "yoga", "sprinting", "rowing", "cycling", "swimming", "climbing", "hiking", "dancing", "meditation", "physiotherapy", "massage"),
            quizConflicts = listOf(45306L, 45307L, 45308L)),

        // ── fitness_training_disciplines (5) ──────────────────────────────────

        WordEntity(id = 45311, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "CrossFit", transliteration = "[ˈkrɒsfɪt]", translation = "кроссфит",
            definition = "A branded gym system that mixes lifting, gymnastics and short hard cardio bouts.",
            definitionNative = "Фирменная система тренировок: штанга, гимнастика и короткое жёсткое кардио.",
            example = "In one CrossFit class you may lift a barbell, climb a rope and do pull-ups.",
            exampleNative = "На одном занятии CrossFit можно поднимать штангу, лазать по канату и подтягиваться.",
            pos = "noun", semanticGroup = "fitness_training_disciplines", fillInBlankExclusions = listOf(45312L, 45313L, 45314L, 45315L),
            fillInBlankDistractors = listOf("Zumba", "Pilates", "Nordic walking", "Bikram yoga", "Hatha yoga", "Thai boxing", "Muay Thai", "Brazilian jiu-jitsu", "Irish dancing", "Scottish dancing", "English", "French", "Spanish", "German", "Chinese", "Excel", "Photoshop"),
            quizConflicts = listOf(45312L, 45316L, 45302L, 45303L, 45305L)),

        WordEntity(id = 45312, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "powerlifting", transliteration = "[ˈpaʊərˌlɪftɪŋ]", translation = "пауэрлифтинг",
            definition = "A strength sport judged on three moves with a heavy barbell: the squat, bench press and deadlift.",
            definitionNative = "Спорт, где судят по трём тяжёлым движениям: приседу, жиму лёжа и становой тяге.",
            example = "In powerlifting, athletes compete in the squat, the bench press and the deadlift.",
            exampleNative = "В powerlifting спортсмены соревнуются в приседе, жиме лёжа и становой тяге.",
            pos = "noun", semanticGroup = "fitness_training_disciplines", fillInBlankExclusions = listOf(45311L, 45313L, 45314L, 45315L),
            fillInBlankDistractors = listOf("bodybuilding", "wrestling", "boxing", "kickboxing", "gymnastics", "judo", "karate", "fencing", "rowing", "archery", "cycling", "swimming", "figure skating", "badminton", "squash", "handball", "sprinting", "diving"),
            quizConflicts = listOf(45313L, 45311L)),

        WordEntity(id = 45313, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "bodybuilding", transliteration = "[ˈbɒdiˌbɪldɪŋ]", translation = "бодибилдинг",
            definition = "A sport that judges shape and size of muscles posed on a stage.",
            definitionNative = "Спорт, где судьи оценивают форму и объём мышц атлета на сцене.",
            example = "In bodybuilding, athletes pose on stage and judges compare their muscles.",
            exampleNative = "В bodybuilding спортсмены позируют на сцене, а судьи сравнивают их мышцы.",
            pos = "noun", semanticGroup = "fitness_training_disciplines", fillInBlankExclusions = listOf(45311L, 45312L, 45314L, 45315L),
            fillInBlankDistractors = listOf("powerlifting", "weightlifting", "wrestling", "boxing", "kickboxing", "gymnastics", "judo", "fencing", "rowing", "archery", "swimming", "cycling", "sprinting", "diving", "tennis", "squash", "badminton"),
            quizConflicts = listOf(45312L)),

        WordEntity(id = 45314, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "tai chi", transliteration = "[ˌtaɪ ˈʧiː]", translation = "тайцзи, тай-чи",
            definition = "A Chinese practice of slow flowing poses, used for balance and inner calm.",
            definitionNative = "Китайская практика медленных текучих поз для равновесия и внутреннего покоя.",
            example = "In Chinese parks, older people practise tai chi with very slow, flowing movements.",
            exampleNative = "В китайских парках пожилые люди занимаются tai chi, двигаясь очень медленно и плавно.",
            pos = "noun", semanticGroup = "fitness_training_disciplines", fillInBlankExclusions = listOf(45311L, 45312L, 45313L, 45315L),
            fillInBlankDistractors = listOf("kickboxing", "boxing", "wrestling", "sparring", "judo", "fencing", "aerobics", "skipping", "parkour", "powerlifting", "weightlifting", "gymnastics", "sprinting", "hurdling", "table tennis", "badminton", "basketball", "squash"),
            quizConflicts = listOf(45315L)),

        WordEntity(id = 45315, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "qigong", transliteration = "[ˌʧiːˈɡɒŋ]", translation = "цигун",
            definition = "Soft Chinese exercises that join slow moves with deep breathing and a calm mind.",
            definitionNative = "Китайские упражнения: мягкие движения вместе с глубоким дыханием и спокойным вниманием.",
            example = "At the qigong class, a Chinese master teaches slow movements and deep breathing.",
            exampleNative = "На занятии qigong китайский мастер учит медленным движениям и глубокому дыханию.",
            pos = "noun", semanticGroup = "fitness_training_disciplines", fillInBlankExclusions = listOf(45311L, 45312L, 45313L, 45314L),
            fillInBlankDistractors = listOf("kickboxing", "boxing", "wrestling", "aerobics", "spinning", "powerlifting", "bodybuilding", "weightlifting", "gymnastics", "fencing", "sprinting", "skipping", "rowing", "parkour", "badminton", "squash", "salsa", "karaoke"),
            quizConflicts = listOf(45314L)),

        // ── fitness_training_classes (5) ──────────────────────────────────────

        WordEntity(id = 45316, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "bootcamp", transliteration = "[ˈbuːtkæmp]", translation = "буткемп",
            definition = "A tough group class run like army drill with running, jumps and short rests.",
            definitionNative = "Жёсткое групповое занятие в армейском стиле: бег, прыжки и короткий отдых.",
            example = "At the outdoor bootcamp, the trainer shouted like an army sergeant while we ran and crawled.",
            exampleNative = "На уличном bootcamp тренер кричал, как армейский сержант, пока мы бегали и ползали.",
            pos = "noun", semanticGroup = "fitness_training_classes", fillInBlankExclusions = listOf(45317L, 45318L, 45319L, 45320L),
            fillInBlankDistractors = listOf("yoga class", "barre class", "stretching class", "tai chi class", "ballet class", "dance class", "meditation class", "art class", "concert", "cinema", "theatre", "picnic", "barbecue", "wedding", "market", "chess club", "museum"),
            quizConflicts = listOf(45305L, 45317L, 45318L, 45311L)),

        WordEntity(id = 45317, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "aerobics", transliteration = "[eəˈroʊbɪks]", translation = "аэробика",
            definition = "A group class of music-led moves that lift the heart rate for a long stretch.",
            definitionNative = "Групповое занятие под музыку, поднимающее пульс на долгий отрезок времени.",
            example = "In aerobics, the whole group steps, jumps and claps together to fast music.",
            exampleNative = "На aerobics вся группа вместе шагает, прыгает и хлопает под быструю музыку.",
            pos = "noun", semanticGroup = "fitness_training_classes", fillInBlankExclusions = listOf(45316L, 45318L, 45319L, 45320L),
            fillInBlankDistractors = listOf("powerlifting", "weightlifting", "bodybuilding", "wrestling", "boxing", "sparring", "yoga", "tai chi", "judo", "karate", "fencing", "rowing", "climbing", "archery", "golf", "tennis", "squash", "meditation"),
            quizConflicts = listOf(45320L, 45316L, 45318L, 45319L)),

        WordEntity(id = 45318, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "spinning", transliteration = "[ˈspɪnɪŋ]", translation = "сайклинг",
            definition = "A high-energy group class on stationary bikes led by music and a coach.",
            definitionNative = "Энергичное групповое занятие на велотренажёрах под музыку и команды тренера.",
            example = "In spinning, everyone pedals hard on exercise bikes while the coach shouts over loud music.",
            exampleNative = "На spinning все усиленно крутят педали велотренажёров, а тренер перекрикивает громкую музыку.",
            pos = "noun", semanticGroup = "fitness_training_classes", fillInBlankExclusions = listOf(45316L, 45317L, 45319L, 45320L),
            fillInBlankDistractors = listOf("aerobics", "yoga", "kickboxing", "boxing", "rowing", "skipping", "stretching", "powerlifting", "weightlifting", "tai chi", "ballet", "wrestling", "swimming", "climbing", "gymnastics", "judo", "karate", "fencing"),
            quizConflicts = listOf(45316L, 45317L, 45319L)),

        WordEntity(id = 45319, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "Zumba", transliteration = "[ˈzʌmbə]", translation = "зумба",
            definition = "A group class that mixes Latin dance steps with cardio moves under loud music.",
            definitionNative = "Групповое занятие, сочетающее латинские танцевальные шаги и кардио под громкую музыку.",
            example = "In our Zumba class we dance to loud salsa and merengue music to get fit.",
            exampleNative = "На занятии Zumba мы танцуем под громкую сальсу и меренге, чтобы быть в форме.",
            pos = "noun", semanticGroup = "fitness_training_classes", fillInBlankExclusions = listOf(45316L, 45317L, 45318L, 45320L),
            fillInBlankDistractors = listOf("CrossFit", "Tabata", "Pilates", "Nordic walking", "Bikram yoga", "Hatha yoga", "Thai boxing", "Muay Thai", "Krav Maga", "Brazilian jiu-jitsu", "Greco-Roman wrestling", "English", "French", "German", "Chinese", "Excel", "Photoshop"),
            quizConflicts = listOf(45317L, 45318L)),

        WordEntity(id = 45320, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "barre", transliteration = "[bɑːr]", translation = "барре",
            definition = "A class with small ballet moves at a wall rail to train the legs and core.",
            definitionNative = "Занятие у балетного станка с мелкими движениями для проработки ног и корпуса.",
            example = "In barre, you hold a ballet rail and do tiny leg movements.",
            exampleNative = "На barre держатся за балетный станок и делают мелкие движения ногами.",
            pos = "noun", semanticGroup = "fitness_training_classes", fillInBlankExclusions = listOf(45316L, 45317L, 45318L, 45319L),
            fillInBlankDistractors = listOf("spinning", "aerobics", "yoga", "tai chi", "boxing", "kickboxing", "wrestling", "rowing", "powerlifting", "weightlifting", "swimming", "climbing", "skipping", "sprinting", "karate", "judo", "fencing", "archery"),
            quizConflicts = listOf(45317L)),

        // ── fitness_training_bodyweight (5) ───────────────────────────────────

        WordEntity(id = 45321, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "pull-up", transliteration = "[ˈpʊlʌp]", translation = "подтягивание",
            definition = "A move where you hang from a bar, palms away from you, and rise until your chin is above it.",
            definitionNative = "Движение: повиснуть на перекладине ладонями от себя и подняться, пока подбородок не окажется над ней.",
            example = "He hung from the bar, palms facing away, and did a slow pull-up.",
            exampleNative = "Он повис на перекладине ладонями от себя и сделал медленное pull-up.",
            pos = "noun", semanticGroup = "fitness_training_bodyweight", fillInBlankExclusions = listOf(45322L, 45323L, 45324L, 45325L),
            fillInBlankDistractors = listOf("push-up", "squat", "lunge", "sit-up", "burpee", "plank", "press-up", "box jump", "deadlift", "bench press", "star jump", "calf raise", "side lunge", "headstand", "cartwheel", "forward roll", "long jump"),
            quizConflicts = listOf(45323L, 45324L)),

        WordEntity(id = 45322, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "push-up", transliteration = "[ˈpʊʃʌp]", translation = "отжимание",
            definition = "A floor move: on your hands and toes, bend your arms to lower your chest, then straighten them.",
            definitionNative = "Упражнение на полу в упоре на руки: сгибаешь локти, опускаешь грудь и поднимаешься.",
            example = "Lie face down, put your hands on the floor and do one push-up.",
            exampleNative = "Ляг лицом вниз, поставь ладони на пол и сделай одно push-up.",
            pos = "noun", semanticGroup = "fitness_training_bodyweight", fillInBlankExclusions = listOf(45321L, 45323L, 45324L, 45325L),
            fillInBlankDistractors = listOf("pull-up", "chin-up", "sit-up", "squat", "lunge", "muscle-up", "box jump", "deadlift", "bench press", "step-up", "star jump", "calf raise", "side lunge", "leg press", "backflip", "high jump", "long jump")),

        WordEntity(id = 45323, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "chin-up", transliteration = "[ˈʧɪnʌp]", translation = "подтягивание обратным хватом",
            definition = "A bar move done with palms facing you, which loads the biceps a bit harder.",
            definitionNative = "Движение на перекладине ладонями к себе — даёт чуть больше нагрузки на бицепс.",
            example = "Grip the bar with your palms towards you and lift your whole body: that's a chin-up.",
            exampleNative = "Возьмись за перекладину ладонями к себе и подними всё тело — это chin-up.",
            pos = "noun", semanticGroup = "fitness_training_bodyweight", fillInBlankExclusions = listOf(45321L, 45322L, 45324L, 45325L),
            fillInBlankDistractors = listOf("push-up", "sit-up", "squat", "lunge", "burpee", "plank", "press-up", "box jump", "step-up", "star jump", "calf raise", "side lunge", "headstand", "cartwheel", "forward roll", "high jump", "long jump"),
            quizConflicts = listOf(45321L, 45324L)),

        WordEntity(id = 45324, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "muscle-up", transliteration = "[ˈmʌsəlʌp]", translation = "выход силой",
            definition = "An advanced move that pulls the body from a hang up over the bar in one flow.",
            definitionNative = "Сложное упражнение: из виса одним движением подняться над перекладиной и выпрямить руки.",
            example = "He pulled himself up until his waist was above the bar: a perfect muscle-up.",
            exampleNative = "Он подтянулся так высоко, что пояс оказался над перекладиной: идеальный muscle-up.",
            pos = "noun", semanticGroup = "fitness_training_bodyweight", fillInBlankExclusions = listOf(45321L, 45322L, 45323L, 45325L),
            fillInBlankDistractors = listOf("push-up", "sit-up", "squat", "lunge", "burpee", "plank", "press-up", "box jump", "deadlift", "bench press", "step-up", "star jump", "calf raise", "headstand", "cartwheel", "forward roll", "long jump"),
            quizConflicts = listOf(45321L, 45323L)),

        WordEntity(id = 45325, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "box jump", transliteration = "[bɒks ʤʌmp]", translation = "запрыгивание на тумбу",
            definition = "An explosive move where you leap from the floor onto a sturdy raised platform.",
            definitionNative = "Взрывное упражнение: с места отрываешься от пола и приземляешься обеими ногами на устойчивую платформу.",
            example = "For a box jump, bend your knees, leap and land with both feet on the platform.",
            exampleNative = "Для box jump согни колени, оттолкнись и приземлись обеими ногами на платформу.",
            pos = "noun", semanticGroup = "fitness_training_bodyweight", fillInBlankExclusions = listOf(45321L, 45322L, 45323L, 45324L),
            fillInBlankDistractors = listOf("push-up", "pull-up", "sit-up", "chin-up", "muscle-up", "squat", "lunge", "plank", "side plank", "deadlift", "bench press", "leg press", "bicep curl", "crunch", "handstand", "headstand", "forward roll")),
    )
}
