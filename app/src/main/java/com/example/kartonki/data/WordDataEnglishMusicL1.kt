package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Музыка (L1, COMMON+UNCOMMON).
 *
 * Set 400: «Музыка» — основы.
 *          Базовая лексика A1-A2 о музыке: звуки, инструменты, жанры,
 *          действия и люди. Слова, которые встречаются в наушниках,
 *          на афишах концертов и в обычных разговорах «что слушаешь».
 *
 * Тема пересекается с несколькими существующими наборами: set 23 «Искусство»
 * (где живут concert, opera, rhythm, stage, composer, orchestra, rehearse),
 * set 33 «Развлечения и досуг» (festival, stream, playlist), set 205 «Music»
 * в WordDataEnglishExpanded (melody, chord, lyrics, conductor, solo, cello,
 * duet), set 238 (music, song), CultureL1 (guitar, piano, violin, drum,
 * flute, album, vinyl, chorus). А также базовые глаголы listen/play/sing
 * заняты в WordDataEnglish/Holidays/Batch8. Поэтому все 25 слов этого сета
 * не пересекаются с существующими английскими словами в базе (проверено
 * grep'ом по `original = "..."`). Пришлось обойти базовые лексемы (music,
 * song, sing, play, listen, guitar, piano, drum, violin, flute, rock, jazz,
 * classical, pop, country, singer, artist, fan, perform, album, melody,
 * chord, lyrics, concert, rhythm, stage, composer, orchestra) и взять
 * смежные понятия того же уровня — tune, beat, note, hit, bass, harp,
 * trumpet, saxophone, tambourine, hip-hop, rap, blues, folk, disco, hum,
 * whistle, bop, strum, encore, musician, band, drummer, pianist, dj.
 *
 * Распределение редкости: 18 COMMON + 7 UNCOMMON — два смежных уровня (A1 + A2).
 *
 * SemanticGroups (5 × 5):
 *   music_l1_basic       — sound, tune, beat, note, hit
 *   music_l1_instruments — bass, harp, trumpet, saxophone, tambourine
 *   music_l1_genres      — hip-hop, rap, blues, folk, disco
 *   music_l1_actions     — hum, whistle, bop, strum, encore
 *   music_l1_people      — musician, band, drummer, pianist, dj
 *
 * Word IDs: setId × 100 + position (40001..40025).
 *
 * isFillInBlankSafe = false на всех словах. fillInBlankExclusions пустые —
 * заполнятся через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishMusicL1 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 400,
            languagePair = "en-ru",
            orderIndex = 400,
            name = "Музыка",
            description = "Звуки, инструменты, жанры и базовые слова о музыке",
            topic = "Музыка",
            level = 1,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 400 — Музыка: основы (L1, COMMON+UNCOMMON)                   ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── music_l1_basic (5) ────────────────────────────────────────────

        WordEntity(id = 40001, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "sound", transliteration = "[saʊnd]", translation = "звук",
            definition = "Anything you hear with your ears — voices, music or noises around you.",
            definitionNative = "Всё, что слышишь ушами — голоса, музыку или шумы вокруг.",
            example = "I can see the picture, but I can't hear any sound.",
            exampleNative = "Я вижу картинку, но не слышу никакого sound.",
            pos = "noun", semanticGroup = "music_l1_basic", fillInBlankExclusions = listOf(40002L, 40003L, 40004L, 40005L),
            fillInBlankDistractors = listOf("silence", "light", "colour", "smell", "taste", "dance", "speed", "paint", "paper", "space", "air", "heat", "smoke", "sugar", "food", "weather", "snow", "sand"),
            quizConflicts = listOf(40002L, 40003L, 40004L)),

        WordEntity(id = 40002, setId = 400, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "tune", transliteration = "[tun]", translation = "мотив / мелодия",
            definition = "A short series of musical notes that is easy to remember and hum.",
            definitionNative = "Короткая последовательность нот, которую легко запомнить и напеть.",
            example = "She can't get that catchy tune out of her head.",
            exampleNative = "Она не может выкинуть эту привязчивую tune из головы.",
            pos = "noun", semanticGroup = "music_l1_basic", fillInBlankExclusions = listOf(40001L, 40003L, 40004L, 40005L),
            fillInBlankDistractors = listOf("piano", "guitar", "violin", "drum", "concert", "stage", "microphone", "orchestra", "choir", "festival", "speaker", "instrument", "studio", "ticket", "poster", "camera", "lesson"),
            quizConflicts = listOf(40001L, 40003L, 40004L, 40005L, 40014L)),

        WordEntity(id = 40003, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "beat", transliteration = "[bit]", translation = "бит / ритм",
            definition = "The steady pulse you tap your foot to when listening to a song.",
            definitionNative = "Ровный пульс, под который притопываешь ногой, слушая песню.",
            example = "We clapped our hands to the beat of the song.",
            exampleNative = "Мы хлопали в ладоши под beat песни.",
            pos = "noun", semanticGroup = "music_l1_basic", fillInBlankExclusions = listOf(40001L, 40002L, 40004L, 40005L, 40006L),
            fillInBlankDistractors = listOf("title", "name", "writer", "author", "cover", "meaning", "story", "topic", "language", "price", "date", "length", "history", "copy", "owner", "colour", "size"),
            quizConflicts = listOf(40001L, 40002L, 40004L, 40011L, 40012L, 40015L)),

        WordEntity(id = 40004, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "note", transliteration = "[noʊt]", translation = "нота",
            definition = "One single sound in a piece of music — high, low or somewhere between.",
            definitionNative = "Один отдельный звук в музыке — высокий, низкий или средний.",
            example = "The singer couldn't reach the highest note in the song.",
            exampleNative = "Певица не смогла взять самую высокую note в песне.",
            pos = "noun", semanticGroup = "music_l1_basic", fillInBlankExclusions = listOf(40001L, 40002L, 40003L),
            fillInBlankDistractors = listOf("drum", "guitar", "microphone", "piano", "violin", "album", "studio", "speaker", "concert", "ticket", "radio", "price", "shelf", "roof", "hill", "ladder", "window", "tower"),
            quizConflicts = listOf(40001L, 40002L, 40003L)),

        WordEntity(id = 40005, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "hit", transliteration = "[hɪt]", translation = "хит",
            definition = "A song that becomes very popular and is loved by many people.",
            definitionNative = "Песня, которая становится очень популярной и нравится многим.",
            example = "Everyone was singing the biggest hit of the summer.",
            exampleNative = "Все пели самый большой hit лета.",
            pos = "noun", semanticGroup = "music_l1_basic", fillInBlankExclusions = listOf(40001L, 40002L, 40003L, 40004L),
            fillInBlankDistractors = listOf("concert", "festival", "band", "stage", "guitar", "piano", "radio", "singer", "crowd", "ticket", "party", "holiday", "storm", "sale", "trip", "prize", "game"),
            quizConflicts = listOf(40002L, 40020L)),

        // ── music_l1_instruments (5) ──────────────────────────────────────

        WordEntity(id = 40006, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "bass", transliteration = "[beɪs]", translation = "бас-гитара",
            definition = "An electric instrument with thick strings and a deep, low sound — common in rock bands.",
            definitionNative = "Электрический инструмент с толстыми струнами и глубоким низким звуком — без него редко обходится рок-группа.",
            example = "My brother plays the bass, a guitar with four thick strings.",
            exampleNative = "Мой брат играет на bass — гитаре с четырьмя толстыми струнами.",
            pos = "noun", semanticGroup = "music_l1_instruments", fillInBlankExclusions = listOf(40007L, 40008L, 40009L, 40010L),
            fillInBlankDistractors = listOf("piano", "violin", "trumpet", "flute", "harp", "saxophone", "tambourine", "accordion", "clarinet", "organ", "keyboard", "trombone", "harmonica", "triangle", "recorder", "xylophone", "drums")),

        WordEntity(id = 40007, setId = 400, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "harp", transliteration = "[hɑrp]", translation = "арфа",
            definition = "A tall instrument with many strings — the player plucks them with fingers.",
            definitionNative = "Высокий инструмент со множеством струн, которые перебирают пальцами.",
            example = "The tall golden harp has over forty strings that you pluck by hand.",
            exampleNative = "У высокой золотой harp больше сорока струн, которые перебирают руками.",
            pos = "noun", semanticGroup = "music_l1_instruments", fillInBlankExclusions = listOf(40006L, 40008L, 40009L, 40010L),
            fillInBlankDistractors = listOf("trumpet", "flute", "drum", "saxophone", "tambourine", "trombone", "organ", "clarinet", "whistle", "bell", "accordion", "triangle", "xylophone", "harmonica", "microphone", "gong", "keyboard", "recorder")),

        WordEntity(id = 40008, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "trumpet", transliteration = "[ˈtrʌmpət]", translation = "труба",
            definition = "A shiny brass instrument you blow into — it makes a bright, loud sound.",
            definitionNative = "Блестящий медный инструмент, в который дуют — даёт яркий громкий звук.",
            example = "He blew hard, and his trumpet gave a loud, bright sound.",
            exampleNative = "Он сильно дунул, и его trumpet издала громкий, яркий звук.",
            pos = "noun", semanticGroup = "music_l1_instruments", fillInBlankExclusions = listOf(40006L, 40007L, 40009L, 40010L),
            fillInBlankDistractors = listOf("guitar", "piano", "drum", "violin", "harp", "cello", "keyboard", "tambourine", "banjo", "bass", "xylophone", "triangle", "ukulele", "microphone", "speaker", "radio", "gong"),
            quizConflicts = listOf(40009L)),

        WordEntity(id = 40009, setId = 400, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "saxophone", transliteration = "[ˈsæksəˌfoʊn]", translation = "саксофон",
            definition = "A curved metal instrument with keys — famous in jazz for its smooth voice.",
            definitionNative = "Изогнутый металлический инструмент с клапанами — в джазе его любят за мягкий голос.",
            example = "A saxophone looks like a curved golden pipe with lots of keys.",
            exampleNative = "По виду saxophone похож на изогнутую золотистую трубку с множеством клапанов.",
            pos = "noun", semanticGroup = "music_l1_instruments", fillInBlankExclusions = listOf(40006L, 40007L, 40008L, 40010L),
            fillInBlankDistractors = listOf("drum", "violin", "guitar", "harp", "piano", "tambourine", "banjo", "cello", "keyboard", "triangle", "microphone", "harmonica", "gong", "xylophone", "whistle", "bell", "radio"),
            quizConflicts = listOf(40008L)),

        WordEntity(id = 40010, setId = 400, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "tambourine", transliteration = "[ˌtæmbəˈrin]", translation = "бубен",
            definition = "A small round frame with little metal discs that jingle when you shake it.",
            definitionNative = "Маленький круглый обод с металлическими дисками — звенит, когда трясёшь.",
            example = "She shook the tambourine, and its little metal discs jingled.",
            exampleNative = "Она потрясла tambourine, и его маленькие металлические диски зазвенели.",
            pos = "noun", semanticGroup = "music_l1_instruments", fillInBlankExclusions = listOf(40006L, 40007L, 40008L, 40009L),
            fillInBlankDistractors = listOf("drum", "guitar", "trumpet", "flute", "piano", "violin", "harp", "saxophone", "whistle", "cello", "keyboard", "microphone", "triangle", "xylophone", "accordion", "trombone", "clarinet")),

        // ── music_l1_genres (5) ───────────────────────────────────────────

        WordEntity(id = 40011, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "hip-hop", transliteration = "[ˈhɪpˌhɑp]", translation = "хип-хоп",
            definition = "A style with strong beats and rhymed words — born on US city streets.",
            definitionNative = "Стиль с мощными битами и рифмованными словами — родился на улицах США.",
            example = "Rap and breakdance are both part of hip-hop culture.",
            exampleNative = "И рэп, и брейк-данс — часть культуры hip-hop.",
            pos = "noun", semanticGroup = "music_l1_genres", fillInBlankExclusions = listOf(40012L, 40013L, 40014L, 40015L),
            fillInBlankDistractors = listOf("jazz", "opera", "ballet", "blues", "tango", "waltz", "samba", "flamenco", "punk", "theatre", "circus", "chess", "football", "farming", "village", "cowboy", "rugby"),
            quizConflicts = listOf(40003L, 40012L, 40015L)),

        WordEntity(id = 40012, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "rap", transliteration = "[ræp]", translation = "рэп",
            definition = "A style where words are spoken fast in rhyme over a strong beat.",
            definitionNative = "Стиль, где слова быстро проговариваются в рифму под мощный бит.",
            example = "In rap, artists speak the words fast instead of singing them.",
            exampleNative = "В rap исполнители быстро произносят слова, а не поют их.",
            pos = "noun", semanticGroup = "music_l1_genres", fillInBlankExclusions = listOf(40011L, 40013L, 40014L, 40015L),
            fillInBlankDistractors = listOf("opera", "jazz", "ballet", "blues", "disco", "folk", "rock", "tango", "pop", "soul", "techno", "gospel", "metal", "karaoke", "yoga", "chess", "swimming", "football"),
            quizConflicts = listOf(40011L, 40003L)),

        WordEntity(id = 40013, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "blues", transliteration = "[bluz]", translation = "блюз",
            definition = "A slow, sad style with deep feelings — born among Black workers in the American South.",
            definitionNative = "Медленный, грустный стиль с глубокими чувствами — родился у чернокожих рабочих юга США.",
            example = "My heart is broken, so I'm listening to slow, sad blues.",
            exampleNative = "Моё сердце разбито, поэтому я слушаю медленный, грустный blues.",
            pos = "noun", semanticGroup = "music_l1_genres", fillInBlankExclusions = listOf(40011L, 40012L, 40014L, 40015L),
            fillInBlankDistractors = listOf("disco", "techno", "samba", "salsa", "polka", "punk", "funk", "karaoke", "ballet", "comedy", "dancing", "painting", "football", "traffic", "homework", "weather", "cinema"),
            quizConflicts = listOf(40014L)),

        WordEntity(id = 40014, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "folk", transliteration = "[foʊk]", translation = "фолк / народная музыка",
            definition = "Traditional songs of ordinary people — usually with a guitar and simple words.",
            definitionNative = "Традиционные песни простых людей — обычно с гитарой и простыми словами.",
            example = "My great-grandmother sang old folk songs from her village.",
            exampleNative = "Моя прабабушка пела старые folk-песни из своей деревни.",
            pos = "noun", semanticGroup = "music_l1_genres", fillInBlankExclusions = listOf(40011L, 40012L, 40013L, 40015L),
            quizConflicts = listOf(40002L, 40013L),
            fillInBlankDistractors = listOf("disco", "techno", "rap", "punk", "metal", "hip-hop", "rock", "opera", "ballet", "club", "computer", "radio", "TV", "robot", "internet")),

        WordEntity(id = 40015, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "disco", transliteration = "[ˈdɪskoʊ]", translation = "диско",
            definition = "Lively dance music from the seventies — flashing lights and a strong beat.",
            definitionNative = "Бойкая танцевальная музыка из семидесятых — мигающий свет и сильный бит.",
            example = "They danced to disco under a mirror ball, wearing shiny flared trousers.",
            exampleNative = "Они танцевали под disco в свете зеркального шара, в блестящих брюках клёш.",
            pos = "noun", semanticGroup = "music_l1_genres", fillInBlankExclusions = listOf(40011L, 40012L, 40013L, 40014L),
            quizConflicts = listOf(40011L, 40003L, 40018L),
            fillInBlankDistractors = listOf("opera", "ballet", "poetry", "theatre", "comedy", "cinema", "television", "fashion", "furniture", "football", "cooking", "painting", "architecture", "photography", "homework", "sculpture")),

        // ── music_l1_actions (5) ──────────────────────────────────────────

        WordEntity(id = 40016, setId = 400, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hum", transliteration = "[hʌm]", translation = "напевать",
            definition = "To make a soft musical sound with closed lips — without using words.",
            definitionNative = "Издавать тихий музыкальный звук с закрытыми губами — без слов.",
            example = "Close your lips and try to hum the tune without any words.",
            exampleNative = "Сомкни губы и попробуй hum мелодию без всяких слов.",
            pos = "verb", semanticGroup = "music_l1_actions", fillInBlankExclusions = listOf(40017L, 40018L, 40019L),
            fillInBlankDistractors = listOf("shout", "scream", "read", "translate", "pronounce", "announce", "spell", "write", "print", "type", "sign", "draw", "paint", "photograph", "buy", "cook", "cut"),
            quizConflicts = listOf(40017L)),

        WordEntity(id = 40017, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "whistle", transliteration = "[ˈwɪsəl]", translation = "свистеть",
            definition = "To make a high musical sound by blowing air through rounded lips.",
            definitionNative = "Издавать высокий музыкальный звук, дуя сквозь сложенные губы.",
            example = "He can whistle through his fingers so loudly that dogs bark.",
            exampleNative = "Он умеет так громко whistle сквозь пальцы, что собаки лают.",
            pos = "verb", semanticGroup = "music_l1_actions", fillInBlankExclusions = listOf(40016L, 40018L, 40019L),
            fillInBlankDistractors = listOf("hum", "clap", "dance", "knock", "whisper", "yawn", "strum", "read", "jump", "knit", "draw", "swim", "sleep", "walk", "cook", "write", "drive", "climb"),
            quizConflicts = listOf(40016L)),

        WordEntity(id = 40018, setId = 400, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "bop", transliteration = "[bɑp]", translation = "пританцовывать",
            definition = "To move your head or body lightly along with music you enjoy.",
            definitionNative = "Слегка двигать головой или телом в такт музыке, которая нравится.",
            example = "We love to bop around the kitchen to cheerful pop songs.",
            exampleNative = "Мы любим bop по кухне под весёлые поп-песни.",
            pos = "verb", semanticGroup = "music_l1_actions", fillInBlankExclusions = listOf(40016L, 40017L, 40019L),
            quizConflicts = listOf(40015L),
            fillInBlankDistractors = listOf("applaud", "conduct", "compose", "record", "whisper", "yawn", "kneel", "sleep", "snore", "knit", "sew", "swim", "sail", "ski", "drive", "dive", "type")),

        WordEntity(id = 40019, setId = 400, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "strum", transliteration = "[strʌm]", translation = "бренчать",
            definition = "To brush your fingers across guitar strings to make a soft chord.",
            definitionNative = "Проводить пальцами по струнам гитары, чтобы звучал мягкий аккорд.",
            example = "She learned to strum three simple chords on her guitar.",
            exampleNative = "Она научилась strum три простых аккорда на своей гитаре.",
            pos = "verb", semanticGroup = "music_l1_actions", fillInBlankExclusions = listOf(40016L, 40017L, 40018L),
            fillInBlankDistractors = listOf("blow", "whistle", "clap", "hum", "dance", "conduct", "shout", "whisper", "paint", "boil", "kick", "chew", "sew", "iron", "knit", "bake", "ride", "swim")),

        WordEntity(id = 40020, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "encore", transliteration = "[ˈɑnˌkɔr]", translation = "номер на бис",
            definition = "An extra song the band plays at the end when fans cheer for more.",
            definitionNative = "Дополнительная песня в конце концерта, которую играют по просьбе зрителей.",
            example = "The fans shouted for more until the band played its encore.",
            exampleNative = "Поклонники кричали, требуя ещё, пока группа не сыграла свой encore.",
            pos = "noun", semanticGroup = "music_l1_actions", fillInBlankExclusions = listOf(40002L, 40004L, 40005L),
            fillInBlankDistractors = listOf("stage", "microphone", "studio", "ticket", "poster", "manager", "costume", "interval", "contract", "break", "holiday", "hotel", "journey", "salary", "queue", "timetable", "website"),
            quizConflicts = listOf(40005L)),

        // ── music_l1_people (5) ───────────────────────────────────────────

        WordEntity(id = 40021, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "musician", transliteration = "[mjuˈzɪʃən]", translation = "музыкант",
            definition = "A person whose job or hobby is to play instruments or sing.",
            definitionNative = "Человек, чья работа или хобби — играть на инструментах или петь.",
            example = "Mozart became a great musician when he was still a child.",
            exampleNative = "Моцарт стал великим musician, когда был ещё ребёнком.",
            pos = "noun", semanticGroup = "music_l1_people", fillInBlankExclusions = listOf(40022L, 40023L, 40024L, 40025L),
            fillInBlankDistractors = listOf("painter", "dancer", "writer", "poet", "photographer", "sculptor", "scientist", "doctor", "sailor", "farmer", "teacher", "lawyer", "footballer", "soldier", "builder", "baker", "driver", "pilot"),
            quizConflicts = listOf(40024L, 40025L, 40022L, 40023L)),

        WordEntity(id = 40022, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "band", transliteration = "[bænd]", translation = "группа",
            definition = "A small group of people who play music together — usually three to six.",
            definitionNative = "Небольшой коллектив людей, которые играют музыку вместе — обычно три-шесть человек.",
            example = "The Beatles were a famous band from Liverpool.",
            exampleNative = "«Битлз» были знаменитой band из Ливерпуля.",
            pos = "noun", semanticGroup = "music_l1_people", fillInBlankExclusions = listOf(40021L, 40023L, 40024L, 40025L),
            fillInBlankDistractors = listOf("team", "choir", "family", "class", "company", "crew", "gang", "army", "orchestra", "crowd", "committee", "couple", "jury", "circus", "government", "newspaper", "restaurant", "club"),
            quizConflicts = listOf(40021L)),

        WordEntity(id = 40023, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "drummer", transliteration = "[ˈdrʌmər]", translation = "барабанщик",
            definition = "The person at the back of a band who keeps the beat with two sticks.",
            definitionNative = "Человек в группе, который сидит позади всех и держит ритм двумя палочками.",
            example = "The drummer hit the cymbals so hard that his stick broke.",
            exampleNative = "Так сильно drummer ударил по тарелкам, что у него сломалась палочка.",
            pos = "noun", semanticGroup = "music_l1_people", fillInBlankExclusions = listOf(40021L, 40022L, 40024L, 40025L),
            fillInBlankDistractors = listOf("singer", "pianist", "guitarist", "violinist", "trumpeter", "cellist", "harpist", "dancer", "composer", "songwriter", "actor", "painter", "poet", "waiter", "driver", "guard", "photographer"),
            quizConflicts = listOf(40021L)),

        WordEntity(id = 40024, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "pianist", transliteration = "[piˈænɪst]", translation = "пианист",
            definition = "A person who plays music on a big instrument with black and white keys.",
            definitionNative = "Человек, который играет на большом инструменте с чёрными и белыми клавишами.",
            example = "A good pianist practises on the black and white keys every day.",
            exampleNative = "Хороший pianist каждый день упражняется на чёрных и белых клавишах.",
            pos = "noun", semanticGroup = "music_l1_people", fillInBlankExclusions = listOf(40021L, 40022L, 40023L, 40025L),
            quizConflicts = listOf(40021L),
            fillInBlankDistractors = listOf("drummer", "guitarist", "violinist", "trumpeter", "harpist", "cellist", "dancer", "painter", "ballerina", "cook", "nurse", "tailor", "gardener", "actress", "poet", "swimmer")),

        WordEntity(id = 40025, setId = 400, languagePair = "en-ru", rarity = "COMMON",
            original = "DJ", transliteration = "[ˈdiˈʤeɪ]", translation = "диджей",
            definition = "A person who chooses and mixes songs at parties, on radio or in clubs.",
            definitionNative = "Человек, который выбирает и сводит песни на вечеринках, на радио или в клубах.",
            example = "The DJ mixed songs all night, and nobody left the dance floor.",
            exampleNative = "Всю ночь DJ сводил песни, и никто не уходил с танцпола.",
            pos = "noun", semanticGroup = "music_l1_people", fillInBlankExclusions = listOf(40021L, 40022L, 40023L, 40024L),
            fillInBlankDistractors = listOf("drummer", "pianist", "guitarist", "violinist", "dancer", "conductor", "barman", "waiter", "bouncer", "photographer", "actor", "cook", "poet", "cleaner", "CEO", "GP", "VIP", "MP"),
            quizConflicts = listOf(40021L)),
    )
}
