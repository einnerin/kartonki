package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 469.
 * Философия: школы и направления (L4 / RARE + EPIC).
 *
 * Расширение темы «Философия». Дополняет существующие сеты:
 *   - 42, 62, 63, 78, 82  — общая лексика мышления, логики и понятий.
 *   - 68, 87              — рассуждение, аргументация, fallacies.
 *   - 83                  — стиль "Влияние, рост и изменения".
 *   - 258                 — L4 RARE/EPIC, профессиональная философия
 *                            (ontology, deontology, hermeneutics,
 *                             phenomenology, existentialism, nihilism,
 *                             utilitarianism, determinism, …).
 *   - 341 (L1)            — основы (truth, life, mind, death).
 *   - 342 (L2)            — продвинутая лексика (morality, duty, identity).
 *
 * Подтема — конкретные философские школы и -измы:
 *   античные течения (stoicism, epicureanism, skepticism, cynicism, platonism),
 *   континентальные направления XIX-XX вв. (absurdism, perspectivism,
 *     romanticism, transcendentalism, fatalism),
 *   метафизика (materialism, idealism, dualism, monism, panpsychism),
 *   методология и наука о познании (humanism, scientism, functionalism,
 *     foundationalism, holism),
 *   этические школы (hedonism, asceticism, consequentialism,
 *     virtue ethics, eudaimonia).
 *
 * НЕ дубли с set 258: existentialism, phenomenology, hermeneutics, nihilism,
 *   utilitarianism, deontology, determinism, free will, moral relativism,
 *   pragmatism, rationalism, empiricism, solipsism, deconstruction,
 *   structuralism, postmodernism, positivism, reductionism — все уже там
 *   или в смежных сетах (Batch5, Batch15, ScienceL5, CinemaL5).
 *
 * Распределение редкости (2 смежных уровня по `validate_rarity_spread`):
 *   RARE  — 9 слов  (stoicism, skepticism, romanticism, materialism,
 *                    idealism, dualism, humanism, hedonism, asceticism).
 *   EPIC  — 16 слов (epicureanism, cynicism, platonism, absurdism,
 *                    perspectivism, fatalism, transcendentalism,
 *                    monism, panpsychism, scientism, functionalism,
 *                    foundationalism, holism, consequentialism,
 *                    eudaimonia, virtue ethics).
 *
 * Пять семантических групп по 5 слов:
 *   philo_school_ancient      — античные школы
 *   philo_school_continental  — направления XIX-XX вв.
 *   philo_school_metaphysics  — онтологические позиции о природе реальности
 *   philo_school_metascience  — школы о методе и роли науки/человека
 *   philo_school_ethics       — этические доктрины
 *
 * Word IDs: 46901..46925 (setId × 100 + position).
 */
object WordDataEnglishPhilosophySchools {

    val sets = listOf(
        WordSetEntity(
            id = 469,
            name = "Философия",
            description = "Философские школы и этические учения",
            languagePair = "en-ru",
            orderIndex = 469,
            topic = "Философия",
            level = 4,
        ),
    )

    val words = listOf(

        // ── philo_school_ancient (античные школы) ─────────────────────────────
        WordEntity(
            id = 46901, original = "stoicism", transliteration = "[ˈstoʊɪsɪzəm]", translation = "стоицизм",
            definition = "Ancient school founded by Zeno teaching calm acceptance of fate and control of desires.",
            definitionNative = "Античная школа Зенона, учившая спокойному принятию судьбы и контролю над желаниями.",
            example = "Ancient stoicism taught people to accept fate calmly and not fear what they cannot control.",
            exampleNative = "Античный stoicism учил людей спокойно принимать судьбу и не бояться того, что им неподвластно.",
            rarity = "RARE", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_ancient", fillInBlankExclusions = listOf(46902L, 46903L, 46904L, 46905L),
            fillInBlankDistractors = listOf("hedonism", "materialism", "romanticism", "scientism", "egoism", "surrealism", "capitalism", "feudalism", "consumerism", "imperialism", "nationalism", "perfectionism", "commercialism", "cubism", "tourism", "journalism", "vandalism", "plagiarism"),
            quizConflicts = listOf(46904L, 46922L, 46908L)),
        WordEntity(
            id = 46902, original = "epicureanism", transliteration = "[ˌɛpɪkjʊˈriːənɪzəm]", translation = "эпикуреизм",
            definition = "Ancient teaching that sought quiet happiness in modest pleasures, friendship and freedom from fear.",
            definitionNative = "Античное учение о тихом счастье через скромные удовольствия, дружбу и свободу от страхов.",
            example = "For ancient epicureanism, happiness meant simple meals, good friends and freedom from fear.",
            exampleNative = "Для античного epicureanism счастьем были простая еда, хорошие друзья и свобода от страха.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_ancient", fillInBlankExclusions = listOf(46901L, 46903L, 46904L, 46905L),
            fillInBlankDistractors = listOf("fatalism", "scientism", "dualism", "egoism", "capitalism", "feudalism", "militarism", "imperialism", "colonialism", "consumerism", "commercialism", "nationalism", "perfectionism", "cubism", "alcoholism", "journalism", "vandalism", "plagiarism"),
            quizConflicts = listOf(46904L, 46921L, 46922L, 46925L)),
        WordEntity(
            id = 46903, original = "scepticism", transliteration = "[ˈskɛptɪsɪzəm]", translation = "скептицизм",
            definition = "School holding that certain knowledge is impossible and every claim deserves to be doubted.",
            definitionNative = "Школа, считающая, что достоверное знание недостижимо и каждое утверждение стоит подвергать сомнению.",
            example = "Ancient scepticism held that we can never be certain of anything, so every claim deserves doubt.",
            exampleNative = "Античный scepticism утверждал, что ни в чём нельзя быть уверенным и любое утверждение заслуживает сомнения.",
            rarity = "RARE", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_ancient", fillInBlankExclusions = listOf(46901L, 46902L, 46904L, 46905L),
            fillInBlankDistractors = listOf("hedonism", "asceticism", "romanticism", "optimism", "humanism", "egoism", "scientism", "feudalism", "patriotism", "capitalism", "heroism", "militarism", "urbanism", "consumerism", "nationalism", "vegetarianism", "commercialism", "cubism"),
            quizConflicts = listOf(46904L, 46907L)),
        WordEntity(
            id = 46904, original = "cynicism", transliteration = "[ˈsɪnɪsɪzəm]", translation = "кинизм",
            definition = "School of Diogenes that rejected wealth and social conventions in favour of a natural, simple life.",
            definitionNative = "Школа Диогена, отвергавшая богатство и условности ради простой жизни по природе.",
            example = "True to cynicism, Diogenes rejected wealth, mocked social rules and lived, legend says, in a barrel.",
            exampleNative = "Верный cynicism, Диоген отвергал богатство, высмеивал правила общества и жил, по легенде, в бочке.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_ancient", fillInBlankExclusions = listOf(46901L, 46902L, 46903L, 46905L),
            fillInBlankDistractors = listOf("hedonism", "scientism", "dualism", "conformism", "consumerism", "capitalism", "commercialism", "careerism", "elitism", "feudalism", "patriotism", "nationalism", "professionalism", "perfectionism", "militarism", "imperialism", "colonialism"),
            quizConflicts = listOf(46922L, 46901L, 46902L, 46903L)),
        WordEntity(
            id = 46905, original = "platonism", transliteration = "[ˈpleɪtənɪzəm]", translation = "платонизм",
            definition = "Ancient Greek tradition holding that perfect abstract forms are more real than the physical world.",
            definitionNative = "Древнегреческая традиция: совершенные вечные идеи реальнее изменчивого физического мира.",
            example = "According to platonism, perfect ideas exist on their own, and everyday things are only their copies.",
            exampleNative = "Согласно platonism, совершенные идеи существуют сами по себе, а обычные вещи — лишь их копии.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_ancient", fillInBlankExclusions = listOf(46901L, 46902L, 46903L, 46904L),
            fillInBlankDistractors = listOf("hedonism", "consequentialism", "fatalism", "absurdism", "functionalism", "asceticism", "egoism", "pacifism", "capitalism", "vegetarianism", "feudalism", "consumerism", "journalism", "patriotism", "urbanism", "nationalism", "tourism"),
            quizConflicts = listOf(46912L, 46913L)),

        // ── philo_school_continental (направления XIX–XX вв.) ────────────────
        WordEntity(
            id = 46906, original = "absurdism", transliteration = "[əbˈsɜːrdɪzəm]", translation = "абсурдизм",
            definition = "View developed by Camus that life has no inherent meaning yet must be lived with revolt and joy.",
            definitionNative = "Взгляд Камю: у жизни нет изначального смысла, но её надо проживать с бунтом и радостью.",
            example = "In the absurdism of Camus, life has no meaning, yet we should live it fully anyway.",
            exampleNative = "В absurdism Камю у жизни нет смысла, но прожить её всё равно надо сполна.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_continental", fillInBlankExclusions = listOf(46907L, 46908L, 46909L, 46910L),
            fillInBlankDistractors = listOf("idealism", "holism", "scientism", "dualism", "asceticism", "foundationalism", "functionalism", "mysticism", "spiritualism", "puritanism", "patriotism", "perfectionism", "feudalism", "capitalism", "consumerism", "nationalism", "colonialism"),
            quizConflicts = listOf(46908L)),
        WordEntity(
            id = 46907, original = "perspectivism", transliteration = "[pərˈspɛktɪvɪzəm]", translation = "перспективизм",
            definition = "Nietzsche's view that every truth is shaped by the angle and interests of whoever sees it.",
            definitionNative = "Идея Ницше: всякая истина определена углом зрения и интересами того, кто смотрит.",
            example = "Nietzsche's perspectivism says we always see the world from some angle, never as it is.",
            exampleNative = "Согласно perspectivism Ницше, мы всегда видим мир под каким-то углом, а не таким, какой он есть.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_continental", fillInBlankExclusions = listOf(46906L, 46908L, 46909L, 46910L),
            fillInBlankDistractors = listOf("hedonism", "consequentialism", "asceticism", "humanism", "fatalism", "materialism", "foundationalism", "pacifism", "feudalism", "patriotism", "capitalism", "vegetarianism", "optimism", "consumerism", "militarism", "urbanism", "commercialism"),
            quizConflicts = listOf(46903L, 46912L)),
        WordEntity(
            id = 46908, original = "fatalism", transliteration = "[ˈfeɪtəlɪzəm]", translation = "фатализм",
            definition = "Belief that whatever happens has been fixed in advance and human effort cannot change it.",
            definitionNative = "Убеждение, что любое событие предрешено и человеческие усилия ничего не меняют.",
            example = "His fatalism stops him from trying: whatever he does, he thinks, the future is already decided.",
            exampleNative = "Из-за своего fatalism он даже не пытается: что ни делай, думает он, будущее уже решено.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_continental", fillInBlankExclusions = listOf(46906L, 46907L, 46909L, 46910L),
            fillInBlankDistractors = listOf("idealism", "hedonism", "humanism", "materialism", "dualism", "romanticism", "optimism", "rationalism", "individualism", "altruism", "egoism", "activism", "patriotism", "professionalism", "vegetarianism", "heroism", "athleticism", "favouritism"),
            quizConflicts = listOf(46906L, 46901L)),
        WordEntity(
            id = 46909, original = "romanticism", transliteration = "[roʊˈmæntɪsɪzəm]", translation = "романтизм",
            definition = "Movement after the Enlightenment that prized feeling, nature and the lone creative individual.",
            definitionNative = "Движение после Просвещения, ценившее чувство, природу и одинокую творческую личность.",
            example = "After an age of cold reason, romanticism celebrated strong feelings, wild nature and lonely genius.",
            exampleNative = "После эпохи холодного рассудка romanticism воспевал сильные чувства, дикую природу и одинокого гения.",
            rarity = "RARE", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_continental", fillInBlankExclusions = listOf(46906L, 46907L, 46908L, 46910L),
            fillInBlankDistractors = listOf("materialism", "scientism", "rationalism", "classicism", "realism", "functionalism", "consequentialism", "utilitarianism", "stoicism", "feudalism", "capitalism", "industrialism", "cubism", "minimalism", "urbanism", "consumerism", "commercialism", "journalism"),
            quizConflicts = listOf(46910L)),
        WordEntity(
            id = 46910, original = "transcendentalism", transliteration = "[ˌtrænsɛnˈdɛntəlɪzəm]", translation = "трансцендентализм",
            definition = "American 19th-century movement of Emerson and Thoreau that sought truth in nature and personal intuition.",
            definitionNative = "Американское движение XIX века Эмерсона и Торо: искало истину в природе и личной интуиции.",
            example = "In American transcendentalism, truth is found in nature and in each person's own intuition.",
            exampleNative = "В американском transcendentalism истину находят в природе и в собственной интуиции каждого человека.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_continental", fillInBlankExclusions = listOf(46906L, 46907L, 46908L, 46909L),
            fillInBlankDistractors = listOf("scientism", "materialism", "functionalism", "consequentialism", "rationalism", "capitalism", "consumerism", "commercialism", "industrialism", "journalism", "imperialism", "colonialism", "patriotism", "protectionism", "urbanism", "minimalism", "tourism", "vandalism"),
            quizConflicts = listOf(46912L, 46909L)),

        // ── philo_school_metaphysics (онтологические позиции) ─────────────────
        WordEntity(
            id = 46911, original = "materialism", transliteration = "[məˈtɪəriəlɪzəm]", translation = "материализм",
            definition = "View that only physical things exist, and thoughts are just processes in the brain.",
            definitionNative = "Взгляд, что существует только физический мир, а мысли и чувства — лишь работа мозга.",
            example = "According to materialism, only the physical world exists, and thoughts are just brain processes.",
            exampleNative = "Согласно materialism, существует только физический мир, а мысли — лишь процессы в мозге.",
            rarity = "RARE", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_metaphysics", fillInBlankExclusions = listOf(46912L, 46913L, 46914L, 46915L),
            fillInBlankDistractors = listOf("platonism", "romanticism", "asceticism", "hedonism", "mysticism", "spiritualism", "animism", "consequentialism", "egoism", "pacifism", "optimism", "vegetarianism", "feudalism", "patriotism", "capitalism", "nationalism", "heroism"),
            quizConflicts = listOf(46914L, 46917L, 46918L)),
        WordEntity(
            id = 46912, original = "idealism", transliteration = "[aɪˈdiːəlɪzəm]", translation = "идеализм",
            definition = "Position of Berkeley and Hegel that mind comes first and the physical world depends on it.",
            definitionNative = "Позиция Беркли и Гегеля: сознание первично, а физический мир зависит от него.",
            example = "In philosophical idealism, reality is built from mind and thought, not from physical matter.",
            exampleNative = "В философском idealism реальность состоит из разума и мысли, а не из физической материи.",
            rarity = "RARE", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_metaphysics", fillInBlankExclusions = listOf(46911L, 46913L, 46914L, 46915L),
            fillInBlankDistractors = listOf("hedonism", "fatalism", "consequentialism", "stoicism", "pragmatism", "naturalism", "asceticism", "egoism", "pessimism", "optimism", "pacifism", "capitalism", "vegetarianism", "feudalism", "patriotism", "minimalism", "journalism"),
            quizConflicts = listOf(46905L, 46907L, 46910L, 46914L, 46915L)),
        WordEntity(
            id = 46913, original = "dualism", transliteration = "[ˈduːəlɪzəm]", translation = "дуализм",
            definition = "Descartes' view that mind and body are two separate substances that somehow interact.",
            definitionNative = "Взгляд Декарта: ум и тело — две отдельные субстанции, которые как-то взаимодействуют.",
            example = "Descartes defended dualism: for him, mind and body were two completely different things.",
            exampleNative = "Декарт отстаивал dualism: для него разум и тело были двумя совершенно разными вещами.",
            rarity = "RARE", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_metaphysics", fillInBlankExclusions = listOf(46911L, 46912L, 46914L, 46915L),
            fillInBlankDistractors = listOf("hedonism", "fatalism", "romanticism", "asceticism", "cynicism", "scientism", "egoism", "pacifism", "optimism", "patriotism", "capitalism", "feudalism", "nationalism", "vegetarianism", "consumerism", "colonialism", "perfectionism"),
            quizConflicts = listOf(46905L)),
        WordEntity(
            id = 46914, original = "monism", transliteration = "[ˈmɒnɪzəm]", translation = "монизм",
            definition = "Position that the world is made of only one ultimate substance, whether mind, matter or something else.",
            definitionNative = "Позиция: мир состоит из одной основной субстанции — будь то ум, материя или нечто иное.",
            example = "According to monism, everything in the world is made of one single basic substance.",
            exampleNative = "Согласно monism, всё в мире состоит из одной-единственной основной субстанции.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_metaphysics", fillInBlankExclusions = listOf(46911L, 46912L, 46913L, 46915L),
            fillInBlankDistractors = listOf("hedonism", "fatalism", "humanism", "asceticism", "consequentialism", "absurdism", "romanticism", "egoism", "pacifism", "optimism", "capitalism", "feudalism", "patriotism", "vegetarianism", "consumerism", "journalism", "urbanism"),
            quizConflicts = listOf(46912L, 46915L, 46920L, 46911L)),
        WordEntity(
            id = 46915, original = "panpsychism", transliteration = "[pænˈsaɪkɪzəm]", translation = "панпсихизм",
            definition = "Claim that consciousness is a basic feature of all matter, not just brains.",
            definitionNative = "Утверждение, что сознание — фундаментальное свойство всей материи, а не только мозга.",
            example = "According to panpsychism, even a stone or an electron has some tiny spark of consciousness.",
            exampleNative = "Согласно panpsychism, даже у камня или электрона есть крошечная искра сознания.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_metaphysics", fillInBlankExclusions = listOf(46911L, 46912L, 46913L, 46914L),
            fillInBlankDistractors = listOf("hedonism", "consequentialism", "humanism", "scientism", "asceticism", "foundationalism", "absurdism", "stoicism", "egoism", "pacifism", "capitalism", "feudalism", "patriotism", "consumerism", "nationalism", "perfectionism", "journalism"),
            quizConflicts = listOf(46912L, 46914L)),

        // ── philo_school_metascience (метод и наука) ──────────────────────────
        WordEntity(
            id = 46916, original = "humanism", transliteration = "[ˈhjuːmənɪzəm]", translation = "гуманизм",
            definition = "Tradition that puts people, their dignity, reason and freedom at the centre of thought.",
            definitionNative = "Традиция, которая ставит в центр внимания человека: его достоинство, разум и свободу.",
            example = "Renaissance humanism put people, their dignity and talents at the centre of art and learning.",
            exampleNative = "Ренессансный humanism поставил человека, его достоинство и таланты в центр искусства и учёности.",
            rarity = "RARE", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_metascience", fillInBlankExclusions = listOf(46917L, 46918L, 46919L, 46920L),
            fillInBlankDistractors = listOf("fatalism", "asceticism", "scientism", "dualism", "panpsychism", "consequentialism", "mysticism", "paganism", "feudalism", "militarism", "nationalism", "colonialism", "capitalism", "urbanism", "favouritism", "alcoholism", "plagiarism", "vandalism")),
        WordEntity(
            id = 46917, original = "scientism", transliteration = "[ˈsaɪəntɪzəm]", translation = "сциентизм",
            definition = "View that only experiments and measurement can give real knowledge about anything important.",
            definitionNative = "Взгляд: настоящее знание о мире дают только опыты и измерения.",
            example = "According to scientism, only experiments and measurements can tell us anything true about the world.",
            exampleNative = "Согласно scientism, только опыты и измерения могут сказать нам правду о мире.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_metascience", fillInBlankExclusions = listOf(46916L, 46918L, 46919L, 46920L),
            fillInBlankDistractors = listOf("romanticism", "platonism", "hedonism", "asceticism", "transcendentalism", "stoicism", "mysticism", "spiritualism", "egoism", "pacifism", "patriotism", "feudalism", "vegetarianism", "capitalism", "surrealism", "cubism", "tourism"),
            quizConflicts = listOf(46911L)),
        WordEntity(
            id = 46918, original = "functionalism", transliteration = "[ˈfʌŋkʃənəlɪzəm]", translation = "функционализм",
            definition = "Theory of mind saying mental states are defined by what they do, not what they are made of.",
            definitionNative = "Теория сознания: психические состояния определяются тем, что они делают, а не тем, из чего они состоят.",
            example = "For functionalism, what matters is what a mind does, so even a machine could think.",
            exampleNative = "Для functionalism важно то, что разум делает, поэтому мыслить могла бы даже машина.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_metascience", fillInBlankExclusions = listOf(46916L, 46917L, 46919L, 46920L),
            fillInBlankDistractors = listOf("hedonism", "asceticism", "romanticism", "stoicism", "humanism", "fatalism", "transcendentalism", "mysticism", "egoism", "pacifism", "feudalism", "patriotism", "vegetarianism", "capitalism", "nationalism", "heroism", "consumerism"),
            quizConflicts = listOf(46911L)),
        WordEntity(
            id = 46919, original = "foundationalism", transliteration = "[faʊnˈdeɪʃənəlɪzəm]", translation = "фундационализм",
            definition = "Idea in epistemology that all knowledge rests on a base of self-evident beliefs.",
            definitionNative = "Идея в теории познания: всё знание держится на базовых убеждениях, не требующих доказательств.",
            example = "According to foundationalism, all knowledge rests on basic beliefs that need no proof themselves.",
            exampleNative = "Согласно foundationalism, всё знание держится на базовых убеждениях, которые сами не требуют доказательств.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_metascience", fillInBlankExclusions = listOf(46916L, 46917L, 46918L, 46920L),
            fillInBlankDistractors = listOf("hedonism", "consequentialism", "absurdism", "fatalism", "asceticism", "romanticism", "panpsychism", "materialism", "egoism", "pacifism", "feudalism", "capitalism", "patriotism", "vegetarianism", "consumerism", "urbanism", "perfectionism")),
        WordEntity(
            id = 46920, original = "holism", transliteration = "[ˈhoʊlɪzəm]", translation = "холизм",
            definition = "Position that wholes cannot be understood just by breaking them into separate parts.",
            definitionNative = "Позиция: целое нельзя понять, разложив его на отдельные части.",
            example = "In medicine, holism means treating the whole person, not just a single sick organ.",
            exampleNative = "В медицине holism означает, что лечат всего человека, а не один больной орган.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_metascience", fillInBlankExclusions = listOf(46916L, 46917L, 46918L, 46919L),
            fillInBlankDistractors = listOf("dualism", "materialism", "fatalism", "hedonism", "surgery", "cardiology", "dermatology", "radiology", "dentistry", "vaccination", "disinfection", "anaesthesia", "malpractice", "alcoholism", "commercialism", "favouritism", "plagiarism"),
            quizConflicts = listOf(46914L)),

        // ── philo_school_ethics (этические доктрины) ──────────────────────────
        WordEntity(
            id = 46921, original = "hedonism", transliteration = "[ˈhiːdənɪzəm]", translation = "гедонизм",
            definition = "Ethical view that pleasure is the highest good and pain the only real evil.",
            definitionNative = "Этический взгляд: удовольствие — высшее благо, а боль — единственное настоящее зло.",
            example = "For hedonism, pleasure is the highest good, so life should be as enjoyable as possible.",
            exampleNative = "Для hedonism удовольствие — высшее благо, поэтому жизнь должна быть как можно приятнее.",
            rarity = "RARE", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_ethics", fillInBlankExclusions = listOf(46922L, 46923L, 46925L),
            fillInBlankDistractors = listOf("asceticism", "stoicism", "fatalism", "foundationalism", "dualism", "platonism", "scientism", "functionalism", "puritanism", "pessimism", "militarism", "feudalism", "patriotism", "nationalism", "perfectionism", "journalism", "colonialism"),
            quizConflicts = listOf(46925L, 46902L)),
        WordEntity(
            id = 46922, original = "asceticism", transliteration = "[əˈsɛtɪsɪzəm]", translation = "аскетизм",
            definition = "Way of life that gives up bodily comfort and pleasure to reach spiritual or moral goals.",
            definitionNative = "Образ жизни, при котором отказываются от телесного комфорта и удовольствий ради духовных целей.",
            example = "The hermit chose asceticism: a bare cell, little food and no comforts at all.",
            exampleNative = "Отшельник выбрал asceticism: голая келья, скудная еда и никаких удобств.",
            rarity = "RARE", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_ethics", fillInBlankExclusions = listOf(46921L, 46923L, 46925L),
            fillInBlankDistractors = listOf("hedonism", "materialism", "romanticism", "scientism", "functionalism", "consumerism", "capitalism", "commercialism", "patriotism", "nationalism", "militarism", "colonialism", "activism", "tourism", "journalism", "alcoholism", "vandalism", "surrealism"),
            quizConflicts = listOf(46904L, 46901L, 46902L)),
        WordEntity(
            id = 46923, original = "consequentialism", transliteration = "[ˌkɒnsɪˈkwɛnʃəlɪzəm]", translation = "консеквенциализм",
            definition = "Ethical view that judges actions only by their results, not by intentions or rules.",
            definitionNative = "Этический взгляд: поступок оценивают только по последствиям, а не по намерениям или правилам.",
            example = "Under consequentialism, even a lie can be right if it leads to a better result.",
            exampleNative = "Согласно consequentialism, даже ложь может быть правильной, если она ведёт к лучшему результату.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_ethics", fillInBlankExclusions = listOf(46921L, 46922L, 46925L),
            fillInBlankDistractors = listOf("absurdism", "stoicism", "asceticism", "holism", "panpsychism", "platonism", "dualism", "foundationalism", "romanticism", "mysticism", "feudalism", "patriotism", "vegetarianism", "surrealism", "urbanism", "perfectionism", "puritanism")),
        WordEntity(
            id = 46924, original = "virtue ethics", transliteration = "[ˈvɜːrtʃuː ˈɛθɪks]", translation = "этика добродетели",
            definition = "Approach of Aristotle that asks what kind of person to be, not which rule to follow.",
            definitionNative = "Подход Аристотеля: спрашивает не «какому правилу следовать», а «каким человеком быть».",
            example = "In virtue ethics, being a good person matters more than simply following the rules.",
            exampleNative = "В virtue ethics быть хорошим человеком важнее, чем просто следовать правилам.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_ethics",
            fillInBlankDistractors = listOf("formal logic", "game theory", "political science", "criminal law", "contract law", "art history", "corporate law", "modern physics", "tax law", "applied mathematics", "quantum physics", "computer science", "civil engineering", "data analysis", "military training", "market research", "traffic control"),
            quizConflicts = listOf(46925L)),
        WordEntity(
            id = 46925, original = "eudaimonia", transliteration = "[ˌjuːdaɪˈmoʊniə]", translation = "эвдемония",
            definition = "Aristotle's idea of flourishing — the deep, lasting kind of happiness you earn by living well.",
            definitionNative = "Идея Аристотеля о процветании — глубокое и стойкое счастье, заработанное достойной жизнью.",
            example = "For Aristotle, eudaimonia was lasting happiness earned through a whole life lived well.",
            exampleNative = "Для Аристотеля eudaimonia была прочным счастьем, которое заслуживают всей достойно прожитой жизнью.",
            rarity = "EPIC", setId = 469, languagePair = "en-ru", pos = "noun",
            semanticGroup = "philo_school_ethics", fillInBlankExclusions = listOf(46921L, 46922L, 46923L),
            fillInBlankDistractors = listOf("rhetoric", "logic", "tragedy", "democracy", "tyranny", "irony", "melancholy", "vanity", "anarchy", "astronomy", "grammar", "nostalgia", "jealousy", "boredom", "poverty", "ignorance", "laziness", "chaos"),
            quizConflicts = listOf(46921L, 46924L, 46902L)),
    )
}
