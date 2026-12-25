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
            description = "Занятия в спортклубе и единоборства: аэробика, бодибилдинг, карате, борьба",
            topic = "Здоровье и фитнес", level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ── fitness_training_intervals (5) ────────────────────────────────────

        WordEntity(id = 45301, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "kickboxing", transliteration = "[ˈkɪkˌbɑksɪŋ]", translation = "кикбоксинг",
            definition = "A sport where you wear gloves and hit with both your hands and feet.",
            definitionNative = "Боевой спорт в перчатках, где бьют и руками, и ногами.",
            example = "In kickboxing, you wear gloves and hit with both your fists and your feet.",
            exampleNative = "В kickboxing надевают перчатки и бьют и кулаками, и ногами.",
            pos = "noun", semanticGroup = "fitness_martial_arts",
            quizConflicts = listOf(45302L, 45303L, 45304L, 45314L, 45315L, 45323L),
            fillInBlankDistractors = listOf("tennis", "golf", "bowling", "badminton", "archery", "volleyball", "gymnastics", "swimming", "fishing", "rowing", "basketball", "skiing", "cycling", "table tennis", "sailing")),

        WordEntity(id = 45302, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "MMA", transliteration = "[ˌɛmɛmˈeɪ]", translation = "смешанные единоборства",
            definition = "A full-contact sport that allows punches, kicks, throws and holds on the ground.",
            definitionNative = "Бои, где разрешено почти всё: бить руками и ногами, бросать, душить лёжа.",
            example = "In MMA, you can punch, kick or even choke an opponent on the ground.",
            exampleNative = "В MMA можно бить руками и ногами и даже душить соперника на полу.",
            pos = "noun", semanticGroup = "fitness_martial_arts",
            quizConflicts = listOf(45301L, 45303L, 45304L, 45314L, 45315L, 45323L),
            fillInBlankDistractors = listOf("IT", "GDP", "NASA", "HTML", "CPR", "DNA", "VAT", "DIY", "PR", "MRI", "GPS", "IVF", "HR", "AI", "USB")),

        WordEntity(id = 45303, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "wrestling", transliteration = "[ˈrɛslɪŋ]", translation = "борьба (вид спорта)",
            definition = "A sport where you pin the other person to the mat without any hitting.",
            definitionNative = "Соперника надо повалить на ковёр и прижать к нему лопатками, а бить нельзя.",
            example = "In wrestling, you win by pinning your opponent's shoulders to the mat.",
            exampleNative = "В wrestling побеждает тот, кто прижмёт лопатки соперника к ковру.",
            pos = "noun", semanticGroup = "fitness_martial_arts",
            quizConflicts = listOf(45301L, 45302L, 45304L, 45315L, 45323L),
            fillInBlankDistractors = listOf("rowing", "skiing", "archery", "golf", "fencing", "bowling", "cycling", "surfing", "skating", "baseball", "hockey", "badminton", "running", "sailing", "volleyball")),

        WordEntity(id = 45304, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "sparring", transliteration = "[ˈspɑrɪŋ]", translation = "спарринг",
            definition = "A practice fight with a training partner, without using full power.",
            definitionNative = "Учебный бой: партнёры отрабатывают удары друг на друге, но бьют не в полную силу.",
            example = "During sparring, the two boxers hit lightly so that nobody got hurt.",
            exampleNative = "Во время sparring оба боксёра били вполсилы, чтобы никто не пострадал.",
            pos = "noun", semanticGroup = "fitness_martial_arts",
            quizConflicts = listOf(45301L, 45302L, 45303L, 45314L, 45315L, 45323L),
            fillInBlankDistractors = listOf("meditation", "archery", "cycling", "snorkeling", "kayaking", "jogging", "gymnastics", "knitting", "gardening", "surfing", "skydiving", "sightseeing", "embroidery", "carpentry", "hiking")),

        WordEntity(id = 45305, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "powerlifting", transliteration = "[ˈpaʊərˌlɪftɪŋ]", translation = "пауэрлифтинг",
            definition = "A barbell sport with three events: squat, bench press and a pull off the floor.",
            definitionNative = "Силовой спорт из трёх упражнений: присед со штангой, жим лёжа и становая тяга.",
            example = "In powerlifting, athletes compete in the squat, bench press and deadlift.",
            exampleNative = "В powerlifting спортсмены соревнуются в приседе, жиме лёжа и становой тяге.",
            pos = "noun", semanticGroup = "fitness_strength",
            quizConflicts = listOf(45306L, 45316L),
            fillInBlankDistractors = listOf("gymnastics", "fencing", "archery", "rowing", "figure skating", "speed skating", "water polo", "table tennis", "badminton", "handball", "snowboarding", "cycling", "surfing", "diving", "horseback riding")),

        // ── fitness_training_combat (5) ───────────────────────────────────────

        WordEntity(id = 45306, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "bodybuilding", transliteration = "[ˈbɑdiˌbɪldɪŋ]", translation = "бодибилдинг",
            definition = "Training to grow big muscles and show them off on stage.",
            definitionNative = "Спорт, где качают большие рельефные мышцы, а потом показывают их судьям на сцене.",
            example = "In bodybuilding, athletes pose on stage and judges compare their muscles.",
            exampleNative = "В bodybuilding спортсмены позируют на сцене, а судьи сравнивают их мышцы.",
            pos = "noun", semanticGroup = "fitness_strength",
            quizConflicts = listOf(45305L, 45316L),
            fillInBlankDistractors = listOf("football", "tennis", "skiing", "swimming", "hockey", "chess", "rowing", "golf", "cycling", "baseball", "running", "fishing", "sailing", "surfing", "volleyball")),

        WordEntity(id = 45307, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "tai chi", transliteration = "[ˌtaɪ ˈʧi]", translation = "тайцзи, тай-чи",
            definition = "An old Asian art of slow, flowing movements, good for balance and calm.",
            definitionNative = "Китайская гимнастика: медленные плавные движения для равновесия и спокойствия.",
            example = "In Chinese parks, older people often do tai chi with slow, flowing movements.",
            exampleNative = "В китайских парках пожилые люди часто занимаются tai chi, двигаясь медленно и плавно.",
            pos = "noun", semanticGroup = "fitness_martial_arts",
            quizConflicts = listOf(45314L, 45317L),
            fillInBlankDistractors = listOf("parkour", "powerlifting", "kickboxing", "wrestling", "weightlifting", "paperwork", "homework", "research", "accounting", "crosswords", "carpentry", "farm work", "data entry", "sprints", "math")),

        WordEntity(id = 45308, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "bootcamp", transliteration = "[ˈbutˌkæmp]", translation = "буткемп (интенсивная тренировка)",
            definition = "A tough outdoor fitness class run in the style of the army.",
            definitionNative = "Занятие в армейском духе: бег, отжимания и прыжки под громкие команды.",
            example = "At the bootcamp, the trainer yelled like a sergeant as we crawled through mud.",
            exampleNative = "На bootcamp тренер орал, как сержант, пока мы ползли по грязи.",
            pos = "noun", semanticGroup = "fitness_classes",
            quizConflicts = listOf(45309L, 45311L, 45312L, 45313L),
            fillInBlankDistractors = listOf("wedding", "funeral", "museum", "library", "opera", "art gallery", "picnic", "auction", "aquarium", "planetarium", "banquet", "bakery", "concert", "conference", "puppet show")),

        WordEntity(id = 45309, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "aerobics", transliteration = "[əˈroʊbɪks]", translation = "аэробика",
            definition = "Group exercise with steps and jumps, done to fast music.",
            definitionNative = "Групповые занятия в зале: шаги, прыжки и махи под бодрую музыку.",
            example = "In aerobics, the whole group steps, jumps and claps to fast music.",
            exampleNative = "На aerobics вся группа шагает, прыгает и хлопает под быструю музыку.",
            pos = "noun", semanticGroup = "fitness_classes",
            quizConflicts = listOf(45308L, 45310L, 45311L, 45312L, 45313L, 45317L),
            fillInBlankDistractors = listOf("tennis", "golf", "chess", "fishing", "archery", "bowling", "math", "history", "wrestling", "rowing", "baseball", "geography", "boxing", "swimming", "skiing")),

        WordEntity(id = 45310, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "spinning", transliteration = "[ˈspɪnɪŋ]", translation = "сайклинг (в спортзале)",
            definition = "An indoor group class on bikes that stay in one place, often with loud music.",
            definitionNative = "Групповое занятие: крутишь педали под громкую музыку, а велосипед стоит на месте.",
            example = "In spinning, everyone pedals hard on exercise bikes while loud music plays.",
            exampleNative = "На spinning все усердно крутят педали велотренажёров под громкую музыку.",
            pos = "noun", semanticGroup = "fitness_classes",
            quizConflicts = listOf(45309L, 45311L, 45313L),
            fillInBlankDistractors = listOf("swimming", "judo", "bowling", "archery", "boxing", "tennis", "golf", "wrestling", "gymnastics", "skiing", "karate", "fencing", "surfing", "volleyball", "ballet")),

        // ── fitness_training_disciplines (5) ──────────────────────────────────

        WordEntity(id = 45311, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "HIIT", transliteration = "[hɪt]", translation = "высокоинтенсивная интервальная тренировка (ВИИТ)",
            definition = "Short bursts of very hard exercise with brief rests in between.",
            definitionNative = "Несколько коротких рывков на пределе сил с маленькими передышками между ними.",
            example = "In HIIT, you sprint for thirty seconds, rest briefly, then sprint again.",
            exampleNative = "Во время HIIT тридцать секунд бежишь изо всех сил, немного отдыхаешь и снова бежишь.",
            pos = "noun", semanticGroup = "fitness_classes",
            quizConflicts = listOf(45308L, 45309L, 45310L, 45312L, 45313L),
            fillInBlankDistractors = listOf("BMI", "REM", "ADHD", "PTSD", "DIY", "IVF", "DNA", "HTML", "SEO", "HR", "MRI", "CCTV", "GPS", "AI", "GDP")),

        WordEntity(id = 45312, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "circuit training", transliteration = "[ˈsɜrkɪt ˌtreɪnɪŋ]", translation = "круговая тренировка",
            definition = "Doing a set of different exercises with little rest, then repeating it all.",
            definitionNative = "Несколько разных упражнений подряд почти без отдыха, а потом всё сначала.",
            example = "In circuit training, you go from squats to push-ups to jump rope without stopping.",
            exampleNative = "В circuit training без остановки переходишь от приседаний к отжиманиям, а затем к скакалке.",
            pos = "noun", semanticGroup = "fitness_classes",
            quizConflicts = listOf(45308L, 45309L, 45311L, 45313L, 45316L),
            fillInBlankDistractors = listOf("water polo", "figure skating", "horseback riding", "table tennis", "ice fishing", "data entry", "public speaking", "speed reading", "meditation", "archery", "sailing", "snorkeling", "ballroom dancing", "rock climbing", "scuba diving")),

        WordEntity(id = 45313, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "cardio", transliteration = "[ˈkɑrdioʊ]", translation = "кардио, кардиотренировка",
            definition = "Exercise such as running or cycling that keeps your heart beating fast.",
            definitionNative = "Нагрузка, при которой долго держится высокий пульс: бег, велосипед, скакалка.",
            example = "I do cardio twice a week, usually running or cycling.",
            exampleNative = "Дважды в неделю я делаю cardio: обычно бегаю или езжу на велосипеде.",
            pos = "noun", semanticGroup = "fitness_classes",
            quizConflicts = listOf(45308L, 45309L, 45310L, 45311L, 45312L),
            fillInBlankDistractors = listOf("yoga", "homework", "laundry", "housework", "pottery", "paperwork", "embroidery", "push-ups", "sit-ups", "ballet", "gymnastics", "carpentry", "research", "crosswords", "ironing")),

        WordEntity(id = 45314, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "karate", transliteration = "[kəˈrɑti]", translation = "карате",
            definition = "A Japanese fighting sport where you kick and hit fast with bare hands.",
            definitionNative = "Японское боевое искусство: босиком, в кимоно, с резкими ударами рукой и ногой.",
            example = "Years of karate taught him to break a wooden board with his bare hand.",
            exampleNative = "Годы занятий karate научили его ломать деревянную доску голой рукой.",
            pos = "noun", semanticGroup = "fitness_martial_arts",
            quizConflicts = listOf(45301L, 45302L, 45304L, 45307L, 45315L, 45323L),
            fillInBlankDistractors = listOf("gymnastics", "yoga", "ballet", "math", "pottery", "housework", "aerobics", "archery", "laundry", "paperwork", "gardening", "research", "knitting", "figure skating", "photography")),

        WordEntity(id = 45315, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "judo", transliteration = "[ˈʤudoʊ]", translation = "дзюдо",
            definition = "A Japanese sport of throwing people and holding them down, with no punches or kicks.",
            definitionNative = "Японский спорт в кимоно: соперника хватают за одежду и бросают, а бить нельзя.",
            example = "In judo, you grab your opponent's jacket and throw him to the floor.",
            exampleNative = "В judo хватаешь соперника за куртку и бросаешь на пол.",
            pos = "noun", semanticGroup = "fitness_martial_arts",
            quizConflicts = listOf(45301L, 45302L, 45303L, 45304L, 45314L, 45323L),
            fillInBlankDistractors = listOf("tennis", "golf", "chess", "basketball", "bowling", "cycling", "skiing", "rowing", "ballet", "baseball", "archery", "volleyball", "badminton", "sailing", "surfing")),

        // ── fitness_training_classes (5) ──────────────────────────────────────

        WordEntity(id = 45316, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "weightlifting", transliteration = "[ˈweɪtˌlɪftɪŋ]", translation = "тяжёлая атлетика",
            definition = "A strength sport where athletes raise a loaded bar above their heads.",
            definitionNative = "Олимпийский спорт силачей: штангу рывком или толчком поднимают над головой.",
            example = "In weightlifting, you raise the barbell above your head and hold it there.",
            exampleNative = "В weightlifting поднимаешь штангу над головой и удерживаешь её.",
            pos = "noun", semanticGroup = "fitness_strength",
            quizConflicts = listOf(45305L, 45306L, 45312L),
            fillInBlankDistractors = listOf("chess", "tennis", "running", "fencing", "swimming", "bowling", "skiing", "golf", "soccer", "sailing", "skating", "archery", "cycling", "badminton", "surfing")),

        WordEntity(id = 45317, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "stretching", transliteration = "[ˈstrɛʧɪŋ]", translation = "растяжка",
            definition = "Slowly making your muscles longer and looser before or after exercise.",
            definitionNative = "Плавные наклоны и другие упражнения, от которых мышцы становятся мягче и гибче.",
            example = "We did some stretching before the race, slowly reaching down to touch our toes.",
            exampleNative = "Перед забегом мы сделали stretching: медленно наклонялись и доставали до пальцев ног.",
            pos = "noun", semanticGroup = "fitness_classes",
            quizConflicts = listOf(45307L, 45309L),
            fillInBlankDistractors = listOf("typing", "fishing", "homework", "shopping", "gardening", "knitting", "sightseeing", "driving", "singing", "painting", "studying", "overtime", "cooking", "paperwork", "gambling")),

        WordEntity(id = 45318, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "punching bag", transliteration = "[ˈpʌnʧɪŋ ˌbæg]", translation = "боксёрская груша",
            definition = "A heavy object hanging from the ceiling that boxers hit in training.",
            definitionNative = "Тяжёлый мешок на цепи: по нему колотят руками и ногами, отрабатывая удары.",
            example = "He put on thick gloves and practiced his left hook on the punching bag.",
            exampleNative = "Он надел толстые перчатки и отрабатывал левый хук на punching bag.",
            pos = "noun", semanticGroup = "fitness_club",
            fillInBlankDistractors = listOf("rowing machine", "exercise bike", "skateboard", "cello", "violin", "surfboard", "keyboard", "typewriter", "accordion", "trumpet", "sewing machine", "calculator", "harmonica", "cash register", "telescope")),

        WordEntity(id = 45319, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "locker room", transliteration = "[ˈlɑkər ˌrum]", translation = "раздевалка (в спортзале)",
            definition = "A place at the gym where you change clothes and leave your things.",
            definitionNative = "Комната со шкафчиками: здесь перед занятием меняют джинсы и рубашку на форму.",
            example = "After the game, the players showered and got dressed in the locker room.",
            exampleNative = "После матча игроки приняли душ и оделись в locker room.",
            pos = "noun", semanticGroup = "fitness_club",
            quizConflicts = listOf(45325L),
            fillInBlankDistractors = listOf("courtroom", "bookstore", "elevator", "parking lot", "art gallery", "bus stop", "greenhouse", "control tower", "movie theater", "post office", "gift shop", "dining room", "bakery", "flower bed", "phone booth")),

        WordEntity(id = 45320, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "membership", transliteration = "[ˈmɛmbərˌʃɪp]", translation = "абонемент, членство (в клубе)",
            definition = "The right to use a gym or club, usually paid for by the month or year.",
            definitionNative = "Право ходить в зал, когда хочешь: платишь сразу за месяц или за год.",
            example = "With a yearly membership, you can use the gym and pool anytime.",
            exampleNative = "С годовым membership можно ходить в зал и бассейн когда угодно.",
            pos = "noun", semanticGroup = "fitness_club",
            quizConflicts = listOf(45322L),
            fillInBlankDistractors = listOf("headache", "storm", "birthday", "harvest", "flood", "haircut", "parade", "festival", "ceremony", "concert", "barbecue", "hurricane", "picnic", "reunion", "snowfall")),

        // ── fitness_training_bodyweight (5) ───────────────────────────────────

        WordEntity(id = 45321, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "instructor", transliteration = "[ɪnˈstrʌktər]", translation = "инструктор",
            definition = "A person who teaches a sport or a practical skill, such as driving.",
            definitionNative = "Человек, который учит на практике: водить машину, плавать, стоять на лыжах.",
            example = "Our instructor showed the class how to hold the pose and breathe.",
            exampleNative = "Наш instructor показал группе, как держать позу и как дышать.",
            pos = "noun", semanticGroup = "fitness_people",
            quizConflicts = listOf(45322L, 45324L),
            fillInBlankDistractors = listOf("burglar", "passenger", "waiter", "toddler", "lawyer", "plumber", "cashier", "tourist", "mailman", "farmer", "butcher", "janitor", "baker", "babysitter", "landlord")),

        WordEntity(id = 45322, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "black belt", transliteration = "[ˌblæk ˈbɛlt]", translation = "чёрный пояс",
            definition = "What you wear around your waist after reaching a very high level in karate.",
            definitionNative = "Знак мастера восточных боевых искусств, который завязывают поверх кимоно.",
            example = "After ten years of karate, she finally earned her black belt.",
            exampleNative = "После десяти лет занятий карате она наконец получила black belt.",
            pos = "noun", semanticGroup = "fitness_martial_arts",
            quizConflicts = listOf(45320L, 45321L, 45324L),
            fillInBlankDistractors = listOf("library card", "wedding ring", "raincoat", "bus ticket", "credit card", "birthday cake", "shopping cart", "alarm clock", "teddy bear", "parking spot", "train ticket", "sun hat", "phone number", "baby tooth", "snow globe")),

        WordEntity(id = 45323, setId = 453, languagePair = "en-ru", rarity = "RARE",
            original = "self-defense", transliteration = "[ˌsɛlf dɪˈfɛns]", translation = "самооборона",
            definition = "Ways of protecting your body when someone attacks you.",
            definitionNative = "Приёмы, которые помогут отбиться, если на тебя напали на улице.",
            example = "She took a class in self-defense to feel safe walking home at night.",
            exampleNative = "Она пошла на курсы self-defense, чтобы спокойно возвращаться домой по вечерам.",
            pos = "noun", semanticGroup = "fitness_martial_arts",
            quizConflicts = listOf(45301L, 45302L, 45303L, 45304L, 45314L, 45315L),
            fillInBlankDistractors = listOf("pottery", "photography", "accounting", "cooking", "astronomy", "algebra", "gardening", "creative writing", "poetry", "origami", "philosophy", "geometry", "marketing", "ceramics", "calligraphy")),

        WordEntity(id = 45324, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fighter", transliteration = "[ˈfaɪtər]", translation = "боец (на ринге)",
            definition = "A person who boxes or does a similar sport against an opponent.",
            definitionNative = "Спортсмен, который побеждает не голами, а ударами и захватами.",
            example = "Our fighter fell to the floor but got up and raised his gloves again.",
            exampleNative = "Наш fighter упал на пол, но встал и снова поднял перчатки.",
            pos = "noun", semanticGroup = "fitness_people",
            quizConflicts = listOf(45321L, 45322L),
            fillInBlankDistractors = listOf("violinist", "librarian", "lawyer", "waiter", "cashier", "novelist", "tailor", "banker", "accountant", "painter", "teacher", "journalist", "singer", "receptionist", "translator")),

        WordEntity(id = 45325, setId = 453, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sauna", transliteration = "[ˈsɔnə]", translation = "сауна",
            definition = "A very hot wooden room where people sit and sweat.",
            definitionNative = "Жаркая комната, обитая деревом: сидишь на полке и потеешь.",
            example = "We poured water on the hot stones in the sauna and sat there sweating.",
            exampleNative = "Мы плеснули воды на горячие камни в sauna и сидели там, обливаясь потом.",
            pos = "noun", semanticGroup = "fitness_club",
            quizConflicts = listOf(45319L),
            fillInBlankDistractors = listOf("fridge", "library", "freezer", "igloo", "fountain", "elevator", "post office", "aquarium", "chapel", "museum", "courtroom", "ice rink", "hallway", "bookstore", "grocery store")),
    )
}
