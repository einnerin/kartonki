package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Музыка (L3, RARE+UNCOMMON).
 *
 * Set 402: «Музыка» — углублённый.
 *          Терминология теории музыки, серьёзного исполнительства, студийной
 *          продакшен-кухни, продвинутых жанров и языка музыкальной критики
 *          уровня B1-B2. Лексика рецензий, интервью с продюсерами и
 *          фестивальных обзоров.
 *
 * Тема — продолжение L1 (set 400) и L2 (set 401, создаётся параллельно).
 * L1 покрывает базовую лексику A1-A2 (sound, tune, beat, note, hit, bass,
 * harp, trumpet, saxophone, tambourine, hip-hop, rap, blues, folk, disco,
 * hum, whistle, bop, strum, encore, musician, band, drummer, pianist, dj).
 * L2 (создаётся параллельно) — повседневные понятия B1 (chord, scale,
 * harmony типа слов, не покрыто здесь). L3 строго придерживается B1/B2 —
 * терминология теории, продакшена и критики.
 *
 * Все 25 слов этого сета не пересекаются с уже существующими английскими
 * словами в базе (проверено grep'ом по `original = "..."`). Обойдены, в
 * частности: dissonance, counterpoint, syncopation (set 205), recital, tempo,
 * crescendo, polyphony, refrain, vibrato, timbre, soprano, symphony, ballad,
 * harmony, rehearsal (set 205/239), prodigy (EducationL5), indie
 * (CinemaL3), tonal (set 239 art), а также базовые music-термины из L1
 * (set 400) и из set 23/33/CultureL1.
 *
 * Распределение редкости: 18 RARE + 7 UNCOMMON — два смежных уровня (B1 + B2).
 *
 * SemanticGroups (5 × 5):
 *   music_l3_theory          — modulation, fugue, cadenza, atonal, tonality
 *   music_l3_performance     — virtuoso, maestro, setlist, busking, frontman
 *   music_l3_production      — mastering, mixing, overdub, sampling, multitrack
 *   music_l3_genres_advanced — bossa nova, bluegrass, gospel, prog rock, shoegaze
 *   music_l3_critique        — pitch-perfect, off-key, in tune, earworm, technically flawless
 *
 * Word IDs: setId × 100 + position (40201..40225).
 *
 * fillInBlankExclusions / isFillInBlankSafe — не выставлены здесь (defaults в
 * WordEntity). FILL_IN_BLANK pipeline инжектит их централизованно после wave;
 * если поставить их заранее, pipeline пропустит запись (известный баг).
 */
object WordDataEnglishMusicL3 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 402,
            languagePair = "en-ru",
            orderIndex = 402,
            name = "Музыка",
            description = "Теория, исполнительство, продакшен и язык музыкальной критики",
            topic = "Музыка",
            level = 3,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 402 — Музыка: углублённый (L3, RARE+UNCOMMON)                ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── music_l3_theory (5) ───────────────────────────────────────────

        WordEntity(id = 40201, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "modulation", transliteration = "[ˌmɑʤəˈleɪʃən]", translation = "модуляция (смена тональности)",
            definition = "A smooth move of a piece of music from one key into another key.",
            definitionNative = "Когда пьеса плавно уходит, например, из до мажора в соль мажор.",
            example = "The modulation from C major to G major gives the last chorus a fresh lift.",
            exampleNative = "Благодаря modulation из до мажора в соль мажор последний припев звучит свежо и приподнято.",
            pos = "noun", semanticGroup = "music_l3_theory", fillInBlankExclusions = listOf(40202L, 40203L, 40205L),
            fillInBlankDistractors = listOf("cadenza", "fugue", "setlist", "overdub", "encore", "rehearsal", "duet", "microphone", "lyric", "metronome", "conductor", "drummer", "tempo", "applause", "audition", "soundtrack", "ballad", "orchestra"),
            quizConflicts = listOf(40205L)),

        WordEntity(id = 40202, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "fugue", transliteration = "[fjuɡ]", translation = "фуга",
            definition = "A piece in which one short tune is repeated and woven together by several voices.",
            definitionNative = "Произведение, в котором одна короткая тема повторяется и переплетается несколькими голосами.",
            example = "In a fugue, the voices enter one by one, each repeating the same short theme.",
            exampleNative = "В fugue голоса вступают один за другим, и каждый повторяет одну и ту же короткую тему.",
            pos = "noun", semanticGroup = "music_l3_theory", fillInBlankExclusions = listOf(40201L, 40203L, 40205L),
            fillInBlankDistractors = listOf("cadenza", "chord", "setlist", "drumbeat", "soundcheck", "metronome", "lullaby", "ringtone", "microphone", "guitar riff", "music stand", "playlist", "rhythm", "tempo", "semitone", "keyboard", "vocalist")),

        WordEntity(id = 40203, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "cadenza", transliteration = "[kəˈdɛnzə]", translation = "каденция (виртуозный сольный пассаж)",
            definition = "A showy passage in a concerto where the orchestra falls silent and one player shines alone.",
            definitionNative = "Место в концерте, где оркестр умолкает, а исполнитель в одиночку блещет мастерством.",
            example = "The orchestra stopped, and the violinist began the concerto's dazzling solo cadenza.",
            exampleNative = "Оркестр умолк, и скрипач начал блестящую сольную cadenza этого концерта.",
            pos = "noun", semanticGroup = "music_l3_theory", fillInBlankExclusions = listOf(40201L, 40202L, 40205L),
            fillInBlankDistractors = listOf("duet", "trio", "quartet", "symphony", "overture", "chorus", "setlist", "soundtrack", "libretto", "lyric", "opera", "ballet", "musical", "anthem", "drumbeat", "semitone", "metronome", "conductor"),
            quizConflicts = listOf(40206L)),

        WordEntity(id = 40204, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "atonal", transliteration = "[eɪˈtoʊnəl]", translation = "атональный (без главной тональности)",
            definition = "Made without a main key — no single note feels like the home base.",
            definitionNative = "Написанный так, что ни одна нота не звучит как «домашняя» и слуху не на что опереться.",
            example = "The piece is completely atonal: it has no main key at all.",
            exampleNative = "Эта пьеса полностью atonal: в ней вообще нет главной тональности.",
            pos = "adjective", semanticGroup = "music_l3_theory",
            fillInBlankDistractors = listOf("melodic", "catchy", "rhythmic", "acoustic", "vocal", "classical", "harmonious", "romantic", "amplified", "predictable", "orchestral", "danceable", "joyful", "relaxing", "traditional", "familiar", "sentimental"),
            quizConflicts = listOf(40205L, 40222L)),

        WordEntity(id = 40205, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "tonality", transliteration = "[toʊˈnæləti]", translation = "тональность (ладовая система)",
            definition = "The overall key system that gives a piece its sense of musical home.",
            definitionNative = "То, что даёт пьесе музыкальный «дом» — главную ноту, к которой всё стремится.",
            example = "The composer abandoned tonality, so his later works are in neither major nor minor.",
            exampleNative = "Композитор отказался от tonality, поэтому его поздние произведения — ни в мажоре, ни в миноре.",
            pos = "noun", semanticGroup = "music_l3_theory", fillInBlankExclusions = listOf(40201L, 40202L, 40203L),
            fillInBlankDistractors = listOf("rhythm", "percussion", "improvisation", "applause", "folklore", "jazz", "sampling", "mixing", "busking", "songwriting", "poetry", "amplification", "choreography", "publicity", "vibrato", "silence", "romance", "fame"),
            quizConflicts = listOf(40201L, 40204L)),

        // ── music_l3_performance (5) ──────────────────────────────────────

        WordEntity(id = 40206, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "virtuoso", transliteration = "[ˌvərʧuˈoʊsoʊ]", translation = "виртуоз",
            definition = "A musician with extraordinary technical skill that few others can match.",
            definitionNative = "Музыкант с выдающейся техникой, какой почти никто не может повторить.",
            example = "Only a true virtuoso could play Paganini's hardest pieces so effortlessly.",
            exampleNative = "Только настоящий virtuoso мог так легко играть самые трудные пьесы Паганини.",
            pos = "noun", semanticGroup = "music_l3_performance", fillInBlankExclusions = listOf(40207L, 40208L, 40209L, 40210L),
            fillInBlankDistractors = listOf("lyricist", "spectator", "critic", "frontman", "drummer", "promoter", "vocalist", "producer", "listener", "roadie", "choreographer", "ballerina", "manager", "poet", "publisher", "comedian", "narrator"),
            quizConflicts = listOf(40210L, 40203L, 40207L)),

        WordEntity(id = 40207, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "maestro", transliteration = "[ˈmaɪstroʊ]", translation = "маэстро",
            definition = "A respectful name for a great conductor or a senior musical master.",
            definitionNative = "Уважительное обращение к великому дирижёру или прославленному музыканту.",
            example = "Everyone in the orchestra respects the maestro and follows every move of his baton.",
            exampleNative = "Весь оркестр уважает своего maestro и следит за каждым движением его палочки.",
            pos = "noun", semanticGroup = "music_l3_performance", fillInBlankExclusions = listOf(40206L, 40208L, 40209L, 40210L),
            fillInBlankDistractors = listOf("drummer", "vocalist", "soloist", "cellist", "frontman", "producer", "critic", "usher", "dancer", "bassist", "lyricist", "trumpeter", "roadie", "songwriter", "spectator", "backing singer", "flautist", "guitarist"),
            quizConflicts = listOf(40206L)),

        WordEntity(id = 40208, setId = 402, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "setlist", transliteration = "[ˈsɛtˌlɪst]", translation = "сет-лист (порядок песен на концерте)",
            definition = "The written order of songs that a band plans to play during a show.",
            definitionNative = "Шпаргалка для группы: что играть сначала, что потом, а что оставить напоследок.",
            example = "The band taped the setlist to the stage floor so nobody forgot the next song.",
            exampleNative = "Группа приклеила setlist к полу сцены, чтобы никто не забыл, какая песня следующая.",
            pos = "noun", semanticGroup = "music_l3_performance", fillInBlankExclusions = listOf(40206L, 40207L, 40209L, 40210L),
            fillInBlankDistractors = listOf("microphone", "drumstick", "guitar strap", "ticket", "poster", "amplifier", "metronome", "spotlight", "contract", "banner", "trophy", "photograph", "autograph", "tambourine", "flute", "headset", "curtain", "backpack")),

        WordEntity(id = 40209, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "busking", transliteration = "[ˈbʌskɪŋ]", translation = "уличное музицирование за чаевые",
            definition = "Playing music in public places to entertain passers-by and collect tips.",
            definitionNative = "Когда кто-то играет на гитаре у метро, а прохожие бросают монеты в футляр.",
            example = "She earns a little extra by busking with her guitar outside the Tube station.",
            exampleNative = "Она немного подрабатывает, занимаясь busking с гитарой у станции метро.",
            pos = "noun", semanticGroup = "music_l3_performance", fillInBlankExclusions = listOf(40206L, 40207L, 40208L, 40210L),
            fillInBlankDistractors = listOf("mixing", "sampling", "mastering", "rehearsing", "composing", "tuning", "clapping", "waiting", "shopping", "jogging", "camping", "relaxing", "editing", "gardening", "sleeping", "daydreaming", "queuing", "applauding")),

        WordEntity(id = 40210, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "frontman", transliteration = "[ˈfrʌntˌmæn]", translation = "фронтмен (главный солист группы)",
            definition = "The lead singer who is the public face of a rock or pop band.",
            definitionNative = "Тот, кто поёт у микрофона в центре сцены и кого публика знает лучше всех в команде.",
            example = "Freddie Mercury was Queen's frontman: he sang lead and worked the crowd like nobody else.",
            exampleNative = "Фредди Меркьюри был frontman группы Queen: он пел и заводил публику, как никто другой.",
            pos = "noun", semanticGroup = "music_l3_performance", fillInBlankExclusions = listOf(40206L, 40207L, 40208L, 40209L),
            fillInBlankDistractors = listOf("drummer", "bassist", "conductor", "roadie", "choreographer", "manager", "promoter", "maestro", "organist", "trumpeter", "cellist", "ballet dancer", "violinist", "publisher", "critic", "narrator", "referee"),
            quizConflicts = listOf(40206L)),

        // ── music_l3_production (5) ───────────────────────────────────────

        WordEntity(id = 40211, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "mastering", transliteration = "[ˈmæstərɪŋ]", translation = "мастеринг (финальная обработка записи)",
            definition = "The last polishing stage that prepares mixed tracks for streaming or release.",
            definitionNative = "Заключительный этап шлифовки, готовящий сведённые треки к стримингу или релизу.",
            example = "Once the songs are mixed, the album goes to an engineer for final mastering.",
            exampleNative = "Когда песни сведены, альбом отправляют инженеру на финальный mastering.",
            pos = "noun", semanticGroup = "music_l3_production", fillInBlankExclusions = listOf(40212L, 40213L, 40214L, 40215L),
            fillInBlankDistractors = listOf("busking", "songwriting", "auditioning", "composing", "rehearsing", "clapping", "casting", "choreography", "percussion", "applause", "improvisation", "publicity", "conducting", "dancing", "singing", "photography", "lighting"),
            quizConflicts = listOf(40212L, 40215L)),

        WordEntity(id = 40212, setId = 402, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "mixing", transliteration = "[ˈmɪksɪŋ]", translation = "сведение (балансировка дорожек)",
            definition = "The studio stage where separate tracks are blended into one balanced song.",
            definitionNative = "Студийный этап, когда голос, гитары и барабаны выравнивают по громкости и собирают в одну песню.",
            example = "The engineer balances the vocals, guitars and drums during mixing.",
            exampleNative = "Во время mixing звукорежиссёр выравнивает громкость вокала, гитар и барабанов.",
            pos = "noun", semanticGroup = "music_l3_production", fillInBlankExclusions = listOf(40211L, 40213L, 40214L, 40215L),
            fillInBlankDistractors = listOf("busking", "songwriting", "casting", "composing", "applause", "auditioning", "choreography", "lunch", "publishing", "marketing", "shopping", "dancing", "sightseeing", "advertising", "packaging", "printing", "clapping"),
            quizConflicts = listOf(40211L, 40213L, 40214L, 40215L)),

        WordEntity(id = 40213, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "overdub", transliteration = "[ˈoʊvərˌdʌb]", translation = "овердаб (наложение дорожки поверх готовой)",
            definition = "An extra recorded layer added on top of tracks that are already laid down.",
            definitionNative = "Партия, которую музыкант дописывает позже, когда основа песни уже сыграна.",
            example = "The band recorded together, and the singer added a vocal overdub the next day.",
            exampleNative = "Группа записалась вместе, а на следующий день певица добавила вокальный overdub.",
            pos = "noun", semanticGroup = "music_l3_production", fillInBlankExclusions = listOf(40211L, 40212L, 40214L, 40215L),
            quizConflicts = listOf(40212L, 40214L, 40215L),
            fillInBlankDistractors = listOf("setlist", "concerto", "soundcheck", "symphony", "metronome", "orchestra", "amplifier", "banjo", "sonata", "keyboard", "contract", "audience", "tour", "stage", "ticket", "festival")),

        WordEntity(id = 40214, setId = 402, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "sampling", transliteration = "[ˈsæmplɪŋ]", translation = "сэмплинг (взятие фрагмента чужой записи)",
            definition = "Taking a short piece of an existing recording to reuse inside a new song.",
            definitionNative = "Когда кусочек старой песни вырезают и вставляют в новую.",
            example = "Hip-hop producers love sampling: they build new songs from bits of old records.",
            exampleNative = "Хип-хоп-продюсеры любят sampling: они собирают новые песни из кусочков старых пластинок.",
            pos = "noun", semanticGroup = "music_l3_production", fillInBlankExclusions = listOf(40211L, 40212L, 40213L, 40215L),
            fillInBlankDistractors = listOf("busking", "rehearsing", "mastering", "conducting", "touring", "dancing", "karaoke", "ballet", "improvisation", "choreography", "opera", "whistling", "tuning", "auditioning", "humming", "gambling", "painting"),
            quizConflicts = listOf(40212L, 40213L)),

        WordEntity(id = 40215, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "multitrack", transliteration = "[ˈmʌltiˌtræk]", translation = "многодорожечная запись",
            definition = "A studio recording where every instrument is kept separate, so each part can be edited alone.",
            definitionNative = "Студийный вариант песни, где голос и каждый инструмент хранятся отдельно и правятся по одному.",
            example = "The producer opened the original multitrack and muted everything except the vocals.",
            exampleNative = "Продюсер открыл исходную multitrack и заглушил всё, кроме вокала.",
            pos = "noun", semanticGroup = "music_l3_production", fillInBlankExclusions = listOf(40211L, 40212L, 40213L, 40214L),
            fillInBlankDistractors = listOf("setlist", "contract", "concerto", "poster", "libretto", "metronome", "keyboard", "microphone", "ticket", "songbook", "envelope", "dressing room", "concert hall", "gramophone", "amplifier", "diary", "drum kit", "curtain"),
            quizConflicts = listOf(40211L, 40212L, 40213L)),

        // ── music_l3_genres_advanced (5) ──────────────────────────────────

        WordEntity(id = 40216, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "bossa nova", transliteration = "[ˈbɑsə ˈnoʊvə]", translation = "босса-нова",
            definition = "A soft Brazilian style mixing samba rhythm with cool, jazz-flavoured guitar.",
            definitionNative = "Мягкий бразильский стиль, где ритм самбы соединили с негромкой джазовой гитарой.",
            example = "Brazilian musicians mixed samba with jazz and created bossa nova in the late 1950s.",
            exampleNative = "Бразильские музыканты смешали самбу с джазом и в конце 1950-х создали bossa nova.",
            pos = "noun", semanticGroup = "music_l3_genres_advanced", fillInBlankExclusions = listOf(40217L, 40218L, 40219L, 40220L),
            fillInBlankDistractors = listOf("reggae", "flamenco", "bluegrass", "gospel", "techno", "swing", "blues", "heavy metal", "punk", "country", "rap", "disco", "opera", "tango", "hip-hop", "grunge", "soul", "ska")),

        WordEntity(id = 40217, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "bluegrass", transliteration = "[ˈbluˌɡræs]", translation = "блюграсс",
            definition = "A fast American country style played on banjo, fiddle and acoustic guitar.",
            definitionNative = "Быстрый американский кантри-стиль, исполняемый на банджо, скрипке и акустической гитаре.",
            example = "The banjo and fiddle gave the old country tune a fast bluegrass sound.",
            exampleNative = "Банджо и скрипка придали старой кантри-мелодии быстрое звучание bluegrass.",
            pos = "noun", semanticGroup = "music_l3_genres_advanced", fillInBlankExclusions = listOf(40216L, 40218L, 40219L, 40220L),
            fillInBlankDistractors = listOf("techno", "reggae", "opera", "bossa nova", "hip-hop", "disco", "heavy metal", "grunge", "house", "synth-pop", "soul", "funk", "trance", "dubstep", "K-pop", "flamenco", "shoegaze", "prog rock")),

        WordEntity(id = 40218, setId = 402, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "gospel", transliteration = "[ˈɡɑspəl]", translation = "госпел",
            definition = "A powerful Christian song style born in Black American churches in the South.",
            definitionNative = "Мощный стиль христианского пения, родившийся в церквях афроамериканцев на юге США.",
            example = "The church choir sang gospel, clapping and praising God with every verse.",
            exampleNative = "Церковный хор пел gospel, хлопая в ладоши и славя Бога в каждом куплете.",
            pos = "noun", semanticGroup = "music_l3_genres_advanced", fillInBlankExclusions = listOf(40216L, 40217L, 40219L, 40220L),
            fillInBlankDistractors = listOf("techno", "reggae", "disco", "grunge", "bossa nova", "rap", "flamenco", "punk", "heavy metal", "shoegaze", "prog rock", "karaoke", "hip-hop", "tango", "swing", "funk", "synth-pop")),

        WordEntity(id = 40219, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "prog rock", transliteration = "[prɑɡ rɑk]", translation = "прог-рок (прогрессивный рок)",
            definition = "A complex guitar and keyboard style with long songs, odd time signatures and ambitious themes.",
            definitionNative = "Сложный стиль с гитарами и клавишными: длинные композиции, необычные размеры, большие темы.",
            example = "Fans of prog rock love twenty-minute songs with odd rhythms and long keyboard solos.",
            exampleNative = "Поклонники prog rock любят двадцатиминутные песни с необычными ритмами и долгими клавишными соло.",
            pos = "noun", semanticGroup = "music_l3_genres_advanced", fillInBlankExclusions = listOf(40216L, 40217L, 40218L, 40220L),
            fillInBlankDistractors = listOf("punk", "gospel", "bluegrass", "bossa nova", "disco", "reggae", "hip-hop", "swing", "country", "folk", "ska", "opera", "soul", "gangsta rap", "K-pop", "grunge", "flamenco", "chamber music"),
            quizConflicts = listOf(40220L)),

        WordEntity(id = 40220, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "shoegaze", transliteration = "[ˈʃuˌɡeɪz]", translation = "шугейз",
            definition = "A foggy guitar style where vocals drown inside thick walls of noisy effects.",
            definitionNative = "Туманный гитарный стиль, в котором вокал тонет в плотных стенах шумовых эффектов.",
            example = "The shoegaze band hid soft vocals behind a loud wall of blurred guitars.",
            exampleNative = "Группа в стиле shoegaze спрятала мягкий вокал за громкой стеной размытых гитар.",
            pos = "noun", semanticGroup = "music_l3_genres_advanced", fillInBlankExclusions = listOf(40216L, 40217L, 40218L, 40219L),
            fillInBlankDistractors = listOf("bluegrass", "gospel", "reggae", "swing", "hip-hop", "disco", "techno", "flamenco", "folk", "ska", "bossa nova", "synth-pop", "funk", "country", "klezmer", "soul", "brass", "marching"),
            quizConflicts = listOf(40219L)),

        // ── music_l3_critique (5) ─────────────────────────────────────────

        WordEntity(id = 40221, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "pitch-perfect", transliteration = "[pɪʧ ˈpərfɪkt]", translation = "идеально точный по звуку (о пении, игре)",
            definition = "Sung or played on exactly the right note every time, without any wobble.",
            definitionNative = "Такой, где каждая нота спета или сыграна безошибочно, без малейших колебаний.",
            example = "After years of lessons, her singing is pitch-perfect — she hits every note exactly.",
            exampleNative = "После многих лет уроков её пение pitch-perfect — она точно попадает в каждую ноту.",
            pos = "adjective", semanticGroup = "music_l3_critique", fillInBlankExclusions = listOf(40222L, 40223L, 40225L),
            fillInBlankDistractors = listOf("silent", "amplified", "nervous", "forgettable", "hoarse", "squeaky", "shaky", "tuneless", "monotonous", "muffled", "half-hearted", "clumsy", "breathless", "sloppy", "hesitant", "uneven", "inaudible", "whispery"),
            quizConflicts = listOf(40225L, 40223L)),

        WordEntity(id = 40222, setId = 402, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "off-key", transliteration = "[ɔf ki]", translation = "фальшивый (о пении, игре)",
            definition = "Sung or played slightly too high or too low, so that it hurts the ear.",
            definitionNative = "Спетый или сыгранный мимо нот, так что режет слух.",
            example = "Everyone winced at his off-key singing and secretly covered their ears.",
            exampleNative = "Все морщились от его off-key пения и украдкой затыкали уши.",
            pos = "adjective", semanticGroup = "music_l3_critique", fillInBlankExclusions = listOf(40221L, 40223L, 40225L),
            fillInBlankDistractors = listOf("soulful", "heavenly", "flawless", "gentle", "melodic", "pitch-perfect", "graceful", "tender", "angelic", "velvety", "virtuosic", "expressive", "soothing", "harmonious", "beautiful", "skilful", "polished", "silky"),
            quizConflicts = listOf(40204L)),

        WordEntity(id = 40223, setId = 402, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "in tune", transliteration = "[ɪn tun]", translation = "настроенный, звучащий чисто",
            definition = "Making exactly the right notes, so that it matches the rest of the music.",
            definitionNative = "Такой, у которого каждый звук нужной высоты и сливается с остальной музыкой.",
            example = "The old piano isn't in tune, so even simple songs sound wrong.",
            exampleNative = "Старое пианино не in tune, поэтому даже простые песни звучат неправильно.",
            pos = "adjective", semanticGroup = "music_l3_critique", fillInBlankExclusions = listOf(40221L, 40222L, 40225L),
            fillInBlankDistractors = listOf("on sale", "in stock", "on tour", "on display", "in fashion", "on time", "on loan", "for rent", "in danger", "on stage", "in use", "for sale", "in demand", "on fire", "on air", "in public", "in season", "in a hurry"),
            quizConflicts = listOf(40225L, 40221L)),

        WordEntity(id = 40224, setId = 402, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "earworm", transliteration = "[ˈɪrˌwərm]", translation = "навязчивая мелодия / прилипчивый мотив",
            definition = "A catchy tune that gets stuck in your head and keeps replaying for hours.",
            definitionNative = "Песенка, которая застревает в голове и крутится там часами.",
            example = "That jingle is a real earworm — I've been humming it in my head all day.",
            exampleNative = "Этот джингл — настоящий earworm: я весь день напеваю его про себя.",
            pos = "noun", semanticGroup = "music_l3_critique",
            fillInBlankDistractors = listOf("cadenza", "fugue", "setlist", "symphony", "concerto", "rehearsal", "overdub", "opera", "soundcheck", "monologue", "bargain", "mystery", "souvenir", "riddle", "tragedy", "failure", "fortune")),

        WordEntity(id = 40225, setId = 402, languagePair = "en-ru", rarity = "RARE",
            original = "technically flawless", transliteration = "[ˈtɛknɪkli ˈflɔləs]", translation = "технически безупречный",
            definition = "Performed with such precision that no mistake of skill can be heard.",
            definitionNative = "Исполненный с такой точностью, что придраться не к чему — ни одной ошибки.",
            example = "Her performance was technically flawless: not one wrong note, but no feeling either.",
            exampleNative = "Её исполнение было technically flawless: ни одной неверной ноты, но и никакого чувства.",
            pos = "adjective", semanticGroup = "music_l3_critique", fillInBlankExclusions = listOf(40221L, 40222L, 40223L),
            quizConflicts = listOf(40221L, 40223L),
            fillInBlankDistractors = listOf("badly rehearsed", "deeply emotional", "poorly attended", "wildly emotional", "surprisingly clumsy", "deeply moving", "hopelessly out of tune", "openly sentimental", "overly passionate", "badly organised", "rather sloppy", "warmly sincere", "cheerfully chaotic", "hastily prepared", "full of mistakes", "deeply heartfelt")),
    )
}
