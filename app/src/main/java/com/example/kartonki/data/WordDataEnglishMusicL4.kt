package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Музыка (L4, RARE+EPIC).
 *
 * Set 403: «Музыка» — профессиональный.
 *          Продвинутая теория (chromatic, polyrhythm, hemiola, augmentation,
 *          diminution), мировые музыкальные традиции (flamenco, klezmer,
 *          gamelan, raga, qawwali), авангард XX века (atonality, serialism,
 *          aleatoric, microtonal, drone), язык музыкальной критики высокого
 *          уровня (virtuosic, formulaic, contrived, mesmerizing, bombastic) и
 *          углублённая индустрия (payola, A&R, publishing rights,
 *          distribution deal, advance) — лексика B2-C1 для разговоров о
 *          музыке на уровне статьи в The Wire или Pitchfork.
 *
 * Тема «Музыка» — продолжение L1 (set 400), L2 (set 401), L3 (set 402).
 * Все 25 слов проверены grep'ом по `original = "..."` против WordDataEnglish*.kt:
 *   - Кандидаты, оказавшиеся занятыми и заменённые: residuals (CinemaL4 set 398),
 *     distribution (set 303 boardgame — взято в составе фразы "distribution deal"),
 *     spectral (set 216 astronomy), derivative (FinanceL5), transcendent
 *     (CinemaL5), sublime (EmotionsL5/EntertainmentL5), polyphony (set 239),
 *     counterpoint/syncopation/dissonance/cadence/timbre/vibrato/soprano/symphony/
 *     overture/crescendo (set 205), prodigy (EducationL5), motif (set 60),
 *     leitmotif (set 80/EntertainmentL5), prelude (TimeL3), recital (set 239),
 *     panning (CinemaL3 — иное значение, во избежание путаницы),
 *     orchestration (TechL5 — омоним), cathartic/haunting/evocative/pastiche
 *     (set 60/80), nuanced (set 74), visceral (set 81), relentless (set 82),
 *     cliché (CinemaL2), homage (set 242), introspective (set 71).
 *   - Принятые: chromatic, polyrhythm, hemiola, augmentation, diminution,
 *     flamenco, klezmer, gamelan, raga, qawwali, atonality, serialism,
 *     aleatoric, microtonal, drone, virtuosic, formulaic, contrived,
 *     mesmerizing, bombastic, payola, A&R, publishing rights,
 *     distribution deal, advance.
 *
 * Распределение редкости: 17 EPIC + 8 RARE — два смежных уровня (B2 + C1).
 *
 * SemanticGroups (5 × 5):
 *   music_l4_theory_advanced  — chromatic, polyrhythm, hemiola, augmentation,
 *                               diminution
 *   music_l4_world_traditions — flamenco, klezmer, gamelan, raga, qawwali
 *   music_l4_avant_garde      — atonality, serialism, aleatoric, microtonal,
 *                               drone
 *   music_l4_critic_terms     — virtuosic, formulaic, contrived, mesmerizing,
 *                               bombastic
 *   music_l4_industry_advanced — payola, A&R, publishing rights,
 *                                distribution deal, advance
 *
 * Word IDs: setId × 100 + position (40301..40325).
 *
 * fillInBlankExclusions / isFillInBlankSafe — не выставлены здесь (defaults в
 * WordEntity). FILL_IN_BLANK pipeline инжектит их централизованно после wave;
 * если поставить их заранее, pipeline пропустит запись (известный баг).
 */
object WordDataEnglishMusicL4 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 403,
            languagePair = "en-ru",
            orderIndex = 403,
            name = "Музыка",
            description = "Продвинутая теория, мировые традиции, авангард, критика и индустрия",
            topic = "Музыка",
            level = 4,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 403 — Музыка: профессиональный (L4, RARE+EPIC)               ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── music_l4_theory_advanced (5) ──────────────────────────────────

        WordEntity(id = 40301, setId = 403, languagePair = "en-ru", rarity = "RARE",
            original = "chromatic", transliteration = "[kroʊˈmætɪk]", translation = "хроматический (по полутонам)",
            definition = "Moving by the smallest steps that the Western scale can take.",
            definitionNative = "Идущий по самым мелким шагам, какие знает западная гамма.",
            example = "A chromatic scale uses every key on the piano, both white and black.",
            exampleNative = "Для chromatic гаммы нужны все клавиши фортепиано — и белые, и чёрные.",
            pos = "adjective", semanticGroup = "music_l4_theory_advanced", fillInBlankExclusions = listOf(40314L, 40316L),
            fillInBlankDistractors = listOf("major", "minor", "pentatonic", "seven-note", "five-note", "vocal", "percussive", "romantic", "rhythmic", "catchy", "formulaic", "contrived", "bombastic", "virtuosic", "silent", "sentimental", "temporary", "digital"),
            quizConflicts = listOf(40314L, 40311L)),

        WordEntity(id = 40302, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "polyrhythm", transliteration = "[ˈpɑliˌrɪðəm]", translation = "полиритмия (несколько ритмов одновременно)",
            definition = "Two different beat patterns played at once, such as three against two.",
            definitionNative = "Когда сразу звучат два разных рисунка долей — например, три удара против двух.",
            example = "Her left hand played three beats against two in the right — a tricky polyrhythm.",
            exampleNative = "Её левая рука играла три доли против двух в правой — непростая polyrhythm.",
            pos = "noun", semanticGroup = "music_l4_theory_advanced", fillInBlankExclusions = listOf(40303L, 40304L, 40305L),
            fillInBlankDistractors = listOf("drone", "raga", "lullaby", "chorus", "semitone", "lyric", "fanfare", "ballad", "overture", "microphone", "lawsuit", "crescendo", "key change", "serenade", "anthem", "soundtrack", "libretto", "hymn"),
            quizConflicts = listOf(40303L)),

        WordEntity(id = 40303, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "hemiola", transliteration = "[ˌhɛmiˈoʊlə]", translation = "гемиола (сдвиг акцентов в ритме)",
            definition = "A trick where three beats fit into the space normally given to two.",
            definitionNative = "Приём, при котором три доли укладываются в место, обычно отведённое двум.",
            example = "A brief hemiola squeezes three beats into the time of two and shifts the pulse.",
            exampleNative = "Короткая hemiola втискивает три доли во время, отведённое двум, и сдвигает пульс.",
            pos = "noun", semanticGroup = "music_l4_theory_advanced", fillInBlankExclusions = listOf(40302L, 40304L, 40305L),
            fillInBlankDistractors = listOf("lullaby", "drone", "fanfare", "ballad", "encore", "raga", "anthem", "key change", "semitone", "overture", "duet", "chorus", "crescendo", "hymn", "soundcheck", "intermission", "serenade", "libretto"),
            quizConflicts = listOf(40304L, 40305L, 40302L)),

        WordEntity(id = 40304, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "augmentation", transliteration = "[ˌɔɡmənˈteɪʃən]", translation = "аугментация, увеличение (растягивание длительностей)",
            definition = "A way of restating a tune in which every note is held twice as long.",
            definitionNative = "Способ повторного проведения темы, при котором каждую ноту держат вдвое дольше.",
            example = "With augmentation, the theme returns at half speed, each note lasting twice as long.",
            exampleNative = "При augmentation тема возвращается вдвое медленнее, и каждая нота длится вдвое дольше.",
            pos = "noun", semanticGroup = "music_l4_theory_advanced", fillInBlankExclusions = listOf(40302L, 40303L, 40305L),
            fillInBlankDistractors = listOf("diminution", "improvisation", "serialism", "atonality", "payola", "applause", "syncopation", "percussion", "amplification", "vibrato", "polyphony", "distortion", "publicity", "choreography", "rhyme", "silence", "orchestration", "harmony"),
            quizConflicts = listOf(40305L, 40303L)),

        WordEntity(id = 40305, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "diminution", transliteration = "[ˌdɪməˈnuʃən]", translation = "диминуция, уменьшение (сжатие длительностей)",
            definition = "The opposite of stretching: a tune restated with every note made shorter.",
            definitionNative = "Противоположность растягиванию: повторение темы, где каждую ноту делают короче.",
            example = "The composer used diminution, halving every note so the theme races by twice as fast.",
            exampleNative = "Композитор применил diminution: сократил каждую ноту вдвое, и тема проносится вдвое быстрее.",
            pos = "noun", semanticGroup = "music_l4_theory_advanced", fillInBlankExclusions = listOf(40302L, 40303L, 40304L),
            fillInBlankDistractors = listOf("augmentation", "improvisation", "atonality", "serialism", "percussion", "vibrato", "harmony", "legato", "amplification", "polyphony", "distortion", "repetition", "orchestration", "dissonance", "sampling", "rhyme", "payola", "falsetto"),
            quizConflicts = listOf(40304L, 40303L)),

        // ── music_l4_world_traditions (5) ─────────────────────────────────

        WordEntity(id = 40306, setId = 403, languagePair = "en-ru", rarity = "RARE",
            original = "flamenco", transliteration = "[fləˈmɛŋkoʊ]", translation = "фламенко",
            definition = "A passionate Spanish style of guitar, singing, hand claps and stamping dance.",
            definitionNative = "Страстный испанский стиль: гитара, пение, хлопки и дробный стук каблуков.",
            example = "In Seville we watched flamenco: a guitarist, a singer and a dancer stamping her heels.",
            exampleNative = "В Севилье мы смотрели flamenco: гитарист, певец и танцовщица, стучащая каблуками.",
            pos = "noun", semanticGroup = "music_l4_world_traditions", fillInBlankExclusions = listOf(40307L, 40308L, 40309L, 40310L),
            fillInBlankDistractors = listOf("opera", "klezmer", "gamelan", "qawwali", "ballet", "karaoke", "techno", "reggae", "hip-hop", "bluegrass", "bossa nova", "gospel", "disco", "pantomime", "puppetry", "heavy metal")),

        WordEntity(id = 40307, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "klezmer", transliteration = "[ˈklɛzmər]", translation = "клезмер",
            definition = "An old Eastern European Jewish folk style played on clarinet, fiddle and accordion.",
            definitionNative = "Старинная народная музыка евреев Восточной Европы: кларнет, скрипка и аккордеон.",
            example = "At the Jewish wedding, a clarinet and a fiddle played lively klezmer for the dancers.",
            exampleNative = "На еврейской свадьбе кларнет и скрипка играли для танцующих весёлый klezmer.",
            pos = "noun", semanticGroup = "music_l4_world_traditions", fillInBlankExclusions = listOf(40306L, 40308L, 40309L, 40310L),
            fillInBlankDistractors = listOf("techno", "flamenco", "gamelan", "qawwali", "reggae", "opera", "gospel", "bossa nova", "hip-hop", "heavy metal", "disco", "punk", "K-pop", "grunge", "funk", "trance")),

        WordEntity(id = 40308, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "gamelan", transliteration = "[ˈɡæməˌlæn]", translation = "гамелан",
            definition = "An Indonesian ensemble built around tuned bronze gongs and metal bars.",
            definitionNative = "Индонезийский ансамбль, построенный вокруг настроенных бронзовых гонгов и металлических пластин.",
            example = "In the Indonesian gamelan, players strike bronze gongs and metal bars with hammers.",
            exampleNative = "В индонезийском gamelan музыканты бьют молоточками по бронзовым гонгам и металлическим пластинам.",
            pos = "noun", semanticGroup = "music_l4_world_traditions", fillInBlankExclusions = listOf(40306L, 40307L, 40309L, 40310L),
            fillInBlankDistractors = listOf("choir", "string quartet", "brass band", "raga", "hymn", "rock band", "lullaby", "sitar", "rap battle", "karaoke bar", "flute", "qawwali", "violin section", "guitar trio", "jazz trio", "church organ", "drum kit")),

        WordEntity(id = 40309, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "raga", transliteration = "[ˈrɑɡə]", translation = "рага",
            definition = "An Indian musical pattern that sets the notes and mood for an improvised piece.",
            definitionNative = "Индийская музыкальная схема, что задаёт ноты и настроение для импровизированной пьесы.",
            example = "The sitar player improvised for an hour on a single Indian raga.",
            exampleNative = "Ситарист целый час импровизировал на основе одной индийской raga.",
            pos = "noun", semanticGroup = "music_l4_world_traditions", fillInBlankExclusions = listOf(40306L, 40307L, 40308L, 40310L),
            fillInBlankDistractors = listOf("fugue", "waltz", "polka", "symphony", "sonata", "gamelan", "encore", "setlist", "concerto", "opera", "libretto", "microphone", "ballet", "march", "chorus", "duet", "semitone", "tango", "overture"),
            quizConflicts = listOf(40315L, 40310L)),

        WordEntity(id = 40310, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "qawwali", transliteration = "[kəˈwɑli]", translation = "каввали",
            definition = "A loud Sufi devotional style sung by a group with hand drums and clapping.",
            definitionNative = "Громкие духовные песнопения суфиев: группа поёт под ручные барабаны и хлопки.",
            example = "At the Sufi shrine, singers clapped and performed devotional qawwali until dawn.",
            exampleNative = "У суфийской святыни певцы хлопали в ладоши и до рассвета исполняли духовное qawwali.",
            pos = "noun", semanticGroup = "music_l4_world_traditions", fillInBlankExclusions = listOf(40306L, 40307L, 40308L, 40309L),
            fillInBlankDistractors = listOf("techno", "flamenco", "klezmer", "opera", "gamelan", "reggae", "bluegrass", "karaoke", "bossa nova", "hip-hop", "ballet", "disco", "punk", "heavy metal", "tango", "jazz", "K-pop", "prog rock"),
            quizConflicts = listOf(40309L)),

        // ── music_l4_avant_garde (5) ──────────────────────────────────────

        WordEntity(id = 40311, setId = 403, languagePair = "en-ru", rarity = "RARE",
            original = "atonality", transliteration = "[ˌeɪtoʊˈnæləti]", translation = "атональность (отсутствие тональной опоры)",
            definition = "A way of writing music in which no single note feels like the home base.",
            definitionNative = "Способ письма, при котором ни одна нота не звучит как «домашняя».",
            example = "Schoenberg rejected major and minor keys and became a pioneer of atonality.",
            exampleNative = "Шёнберг отказался от мажора и минора и стал первопроходцем atonality.",
            pos = "noun", semanticGroup = "music_l4_avant_garde", fillInBlankExclusions = listOf(40312L, 40313L, 40314L, 40315L),
            fillInBlankDistractors = listOf("opera", "jazz", "flamenco", "reggae", "bossa nova", "karaoke", "choreography", "payola", "gospel", "radio", "hip-hop", "stereo sound", "bluegrass", "percussion", "rock and roll", "synth-pop", "disco"),
            quizConflicts = listOf(40312L, 40313L, 40314L, 40301L)),

        WordEntity(id = 40312, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "serialism", transliteration = "[ˈsɪriəˌlɪzəm]", translation = "сериализм, серийная техника",
            definition = "A system that orders all twelve notes into a fixed row used as the basis of a piece.",
            definitionNative = "Система, что выстраивает все двенадцать нот в строгий ряд, лежащий в основе пьесы.",
            example = "In strict serialism, all twelve notes must appear in a fixed order.",
            exampleNative = "В строгом serialism все двенадцать нот должны появляться в заданном порядке.",
            pos = "noun", semanticGroup = "music_l4_avant_garde", fillInBlankExclusions = listOf(40311L, 40313L, 40314L, 40315L),
            fillInBlankDistractors = listOf("flamenco", "jazz", "bluegrass", "improvisation", "reggae", "gospel", "karaoke", "klezmer", "ballet", "opera", "blues", "hip-hop", "rhyme", "disco", "percussion", "payola", "punk", "romanticism"),
            quizConflicts = listOf(40314L, 40311L)),

        WordEntity(id = 40313, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "aleatoric", transliteration = "[ˌeɪliəˈtɔrɪk]", translation = "алеаторический (с элементом случайности)",
            definition = "Written so that chance, or the player's choice on the night, decides some parts.",
            definitionNative = "Написанный так, что часть решений оставлена исполнителю — или броску монеты.",
            example = "The score is aleatoric: the players toss coins to decide what comes next.",
            exampleNative = "Эта партитура aleatoric: исполнители бросают монеты, чтобы решить, что будет дальше.",
            pos = "adjective", semanticGroup = "music_l4_avant_garde", fillInBlankExclusions = listOf(40311L, 40312L, 40314L, 40315L),
            fillInBlankDistractors = listOf("chromatic", "predictable", "microtonal", "romantic", "sentimental", "formulaic", "bombastic", "melodic", "conventional", "strict", "lyrical", "patriotic", "catchy", "slow", "solemn", "old-fashioned", "tonal"),
            quizConflicts = listOf(40311L)),

        WordEntity(id = 40314, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "microtonal", transliteration = "[ˌmaɪkroʊˈtoʊnəl]", translation = "микротоновый (с шагом меньше полутона)",
            definition = "Using pitches that fall between the standard keys of the Western piano.",
            definitionNative = "Использующий звуки, которые попадают между соседними клавишами фортепиано.",
            example = "A piano cannot play microtonal intervals, which are smaller than a semitone.",
            exampleNative = "На фортепиано нельзя сыграть microtonal интервалы, которые меньше полутона.",
            pos = "adjective", semanticGroup = "music_l4_avant_garde", fillInBlankExclusions = listOf(40311L, 40312L, 40313L, 40315L),
            fillInBlankDistractors = listOf("major", "minor", "chromatic", "wide", "large", "rhythmic", "vocal", "percussive", "romantic", "bombastic", "virtuosic", "formulaic", "huge", "familiar", "standard", "traditional", "lengthy", "orchestral"),
            quizConflicts = listOf(40312L, 40301L, 40311L)),

        WordEntity(id = 40315, setId = 403, languagePair = "en-ru", rarity = "RARE",
            original = "drone", transliteration = "[droʊn]", translation = "бурдон, дрон (непрерывный низкий звук)",
            definition = "A long held bass tone that hums under the music for minutes on end.",
            definitionNative = "Долгая басовая нота, которая минутами гудит под мелодией.",
            example = "The bagpipes play the tune over one low, constant drone.",
            exampleNative = "Волынка ведёт мелодию поверх одного низкого непрерывного drone.",
            pos = "noun", semanticGroup = "music_l4_avant_garde", fillInBlankExclusions = listOf(40311L, 40312L, 40313L, 40314L),
            fillInBlankDistractors = listOf("chorus", "lyric", "raga", "fanfare", "lullaby", "key change", "semitone", "crescendo", "encore", "ballad", "cadenza", "overture", "anthem", "hymn", "verse", "pause", "rhyme", "duet"),
            quizConflicts = listOf(40309L)),

        // ── music_l4_critic_terms (5) ─────────────────────────────────────

        WordEntity(id = 40316, setId = 403, languagePair = "en-ru", rarity = "RARE",
            original = "virtuosic", transliteration = "[ˌvərʧuˈoʊsɪk]", translation = "виртуозный",
            definition = "Played with skill so high that very few musicians on Earth could match it.",
            definitionNative = "Исполненный с мастерством, какое могут повторить лишь немногие на Земле.",
            example = "Her virtuosic solo was so fast and difficult that other guitarists were amazed.",
            exampleNative = "Её virtuosic соло было таким быстрым и сложным, что другие гитаристы изумились.",
            pos = "adjective", semanticGroup = "music_l4_critic_terms", fillInBlankExclusions = listOf(40317L, 40318L, 40319L, 40320L),
            fillInBlankDistractors = listOf("slow", "clumsy", "simple", "forgettable", "timid", "sleepy", "hesitant", "gentle", "monotonous", "lazy", "quiet", "basic", "sloppy", "modest", "half-hearted", "silent", "relaxed", "tuneless"),
            quizConflicts = listOf(40319L)),

        WordEntity(id = 40317, setId = 403, languagePair = "en-ru", rarity = "RARE",
            original = "formulaic", transliteration = "[ˌfɔrmjəˈleɪɪk]", translation = "шаблонный",
            definition = "Built on the same tired pattern as everything else, with nothing fresh added.",
            definitionNative = "Сделанный по затёртой схеме, без единой свежей идеи.",
            example = "The album is so formulaic that every song sounds exactly like the last one.",
            exampleNative = "Альбом настолько formulaic, что каждая песня звучит точь-в-точь как предыдущая.",
            pos = "adjective", semanticGroup = "music_l4_critic_terms", fillInBlankExclusions = listOf(40316L, 40318L, 40319L, 40320L),
            fillInBlankDistractors = listOf("experimental", "original", "inventive", "unpredictable", "varied", "mesmerising", "bold", "daring", "unusual", "surprising", "moving", "chromatic", "aleatoric", "imaginative", "fresh", "diverse", "adventurous", "ambitious"),
            quizConflicts = listOf(40320L, 40318L)),

        WordEntity(id = 40318, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "contrived", transliteration = "[kənˈtraɪvd]", translation = "натянутый, искусственный",
            definition = "Forced and unnatural — clearly arranged on purpose rather than felt.",
            definitionNative = "Натужный и неестественный — явно подстроенный нарочно, а не пережитый.",
            example = "The key change felt contrived, as if someone had forced it into the song.",
            exampleNative = "Смена тональности казалась contrived, будто кто-то насильно втиснул её в песню.",
            pos = "adjective", semanticGroup = "music_l4_critic_terms", fillInBlankExclusions = listOf(40316L, 40317L, 40319L, 40320L),
            fillInBlankDistractors = listOf("natural", "sincere", "spontaneous", "genuine", "moving", "mesmerising", "effortless", "honest", "touching", "heartfelt", "inevitable", "logical", "subtle", "graceful", "smooth", "organic", "virtuosic", "catchy"),
            quizConflicts = listOf(40320L, 40317L)),

        WordEntity(id = 40319, setId = 403, languagePair = "en-ru", rarity = "RARE",
            original = "mesmerising", transliteration = "[ˈmɛzməˌraɪzɪŋ]", translation = "завораживающий",
            definition = "So strangely beautiful that it grips the ear and refuses to let go.",
            definitionNative = "Настолько красивый и необычный, что слушаешь и не можешь оторваться.",
            example = "Her mesmerising voice held the crowd still — nobody even whispered.",
            exampleNative = "Её mesmerising голос заставил толпу замереть — никто даже не шептался.",
            pos = "adjective", semanticGroup = "music_l4_critic_terms", fillInBlankExclusions = listOf(40316L, 40317L, 40318L, 40320L),
            quizConflicts = listOf(40316L),
            fillInBlankDistractors = listOf("forgettable", "irritating", "monotonous", "squeaky", "ordinary", "boring", "formulaic", "tuneless", "dull", "whiny", "bland", "grating", "contrived", "off-putting", "annoying")),

        WordEntity(id = 40320, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "bombastic", transliteration = "[bɑmˈbæstɪk]", translation = "напыщенный",
            definition = "Loud and grand in a showy empty way that mistakes volume for depth.",
            definitionNative = "Громкий и пышный напоказ, но пустой: путает силу звука с глубиной.",
            example = "The finale was loud, pompous and bombastic, with cannons, trumpets and no real ideas.",
            exampleNative = "Финал был громким, помпезным и bombastic — с пушками, трубами и без настоящих идей.",
            pos = "adjective", semanticGroup = "music_l4_critic_terms", fillInBlankExclusions = listOf(40316L, 40317L, 40318L, 40319L),
            fillInBlankDistractors = listOf("subtle", "modest", "gentle", "delicate", "quiet", "humble", "restrained", "tender", "understated", "minimalist", "soothing", "shy", "simple", "intimate", "sparse", "peaceful", "microtonal", "soft"),
            quizConflicts = listOf(40317L, 40318L)),

        // ── music_l4_industry_advanced (5) ────────────────────────────────

        WordEntity(id = 40321, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "payola", transliteration = "[peɪˈoʊlə]", translation = "пайола (взятка за ротацию в эфире)",
            definition = "Secret cash slipped to radio staff to make them play one song over others.",
            definitionNative = "Деньги, которые тайком суют диджеям, чтобы те крутили нужную песню чаще других.",
            example = "The DJ lost his job over payola — record companies secretly paid him for airplay.",
            exampleNative = "Диджей лишился работы из-за payola — звукозаписывающие компании тайно платили ему за эфир.",
            pos = "noun", semanticGroup = "music_l4_industry_advanced", fillInBlankExclusions = listOf(40322L, 40323L, 40324L, 40325L),
            fillInBlankDistractors = listOf("applause", "karaoke", "vibrato", "publicity", "atonality", "choreography", "percussion", "improvisation", "lateness", "piracy", "plagiarism", "laziness", "vandalism", "gossip", "harmony", "stage fright", "shoplifting", "nepotism"),
            quizConflicts = listOf(40325L)),

        WordEntity(id = 40322, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "A&R", transliteration = "[ˌeɪ ən ˈɑr]", translation = "отдел лейбла по поиску и развитию артистов",
            definition = "The label staff whose job is to spot new talent and shape what they record.",
            definitionNative = "Люди в звукозаписывающей компании, которые находят новые таланты и помогают им с записью.",
            example = "She works in A&R, so she spends every night looking for new bands to sign.",
            exampleNative = "Она работает в A&R, поэтому каждый вечер ищет новые группы, чтобы подписать с ними контракт.",
            pos = "noun", semanticGroup = "music_l4_industry_advanced", fillInBlankExclusions = listOf(40321L, 40323L, 40324L, 40325L),
            fillInBlankDistractors = listOf("catering", "accounting", "security", "HR", "IT", "choreography", "journalism", "tourism", "advertising", "lighting", "ticketing", "customer service", "fashion", "retail", "logistics", "law")),

        WordEntity(id = 40323, setId = 403, languagePair = "en-ru", rarity = "RARE",
            original = "publishing rights", transliteration = "[ˈpʌblɪʃɪŋ raɪts]", translation = "издательские права на песню",
            definition = "The legal hold over a song's words and tune that earns money each time it is used.",
            definitionNative = "То, благодаря чему автор получает деньги всякий раз, когда звучат его слова и мелодия.",
            example = "She kept the publishing rights and earns money whenever a film uses her song.",
            exampleNative = "Она оставила за собой publishing rights и получает деньги всякий раз, когда её песню берут в фильм.",
            pos = "noun", semanticGroup = "music_l4_industry_advanced", fillInBlankExclusions = listOf(40321L, 40322L, 40324L, 40325L),
            fillInBlankDistractors = listOf("backing vocals", "concert tickets", "stage costumes", "guitar strings", "fan letters", "music stands", "rehearsal notes", "stage lights", "autographed photos", "old posters", "tour dates", "hotel keys", "sound effects", "earplugs", "drumsticks", "dance shoes", "microphone stands"),
            quizConflicts = listOf(40324L)),

        WordEntity(id = 40324, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "distribution deal", transliteration = "[ˌdɪstrəˈbjuʃən dil]", translation = "контракт на дистрибуцию",
            definition = "A contract that lets a partner put an artist's music in shops and on streaming services.",
            definitionNative = "Соглашение, по которому партнёр поставляет музыку артиста в магазины и на стриминговые сервисы.",
            example = "Under the distribution deal, a bigger label will get our album into shops worldwide.",
            exampleNative = "По условиям distribution deal более крупный лейбл доставит наш альбом в магазины по всему миру.",
            pos = "noun", semanticGroup = "music_l4_industry_advanced", fillInBlankExclusions = listOf(40321L, 40322L, 40323L, 40325L),
            fillInBlankDistractors = listOf("peace treaty", "rental agreement", "loan agreement", "insurance policy", "dress code", "gym membership", "tenancy agreement", "ceasefire agreement", "divorce settlement", "school rules", "parking permit", "safety regulations", "travel visa", "mortgage agreement", "concert programme", "seating plan", "stage name", "opening act"),
            quizConflicts = listOf(40323L, 40325L)),

        WordEntity(id = 40325, setId = 403, languagePair = "en-ru", rarity = "EPIC",
            original = "advance", transliteration = "[ədˈvæns]", translation = "аванс",
            definition = "Money paid up front by a label that the artist later earns back from sales.",
            definitionNative = "Деньги, выплаченные лейблом вперёд, которые артист потом отрабатывает с продаж.",
            example = "The label paid her a large advance before she had recorded a single song.",
            exampleNative = "Лейбл выплатил ей крупный advance ещё до того, как она записала хоть одну песню.",
            pos = "noun", semanticGroup = "music_l4_industry_advanced", fillInBlankExclusions = listOf(40321L, 40322L, 40323L, 40324L),
            fillInBlankDistractors = listOf("audience", "mortgage", "discount", "setlist", "receipt", "drum", "guitar", "stage", "orchestra", "contract", "ticket", "rehearsal", "festival", "autograph", "chorus", "microphone", "choir", "trophy"),
            quizConflicts = listOf(40321L, 40324L)),
    )
}
