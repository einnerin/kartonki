package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Музыка (L5, EPIC+LEGENDARY).
 *
 * Set 404: «Музыка» — носитель/архаика/музыковедение.
 *          Архаичные приёмы средневекового и ренессансного письма
 *          (ostinato, cantus firmus, hocket, organum, isorhythm),
 *          архаичные инструменты (sackbut, theorbo, hurdy-gurdy, shawm,
 *          virginal), академическое музыковедение (ethnomusicology,
 *          paleography, organology, musicology, neume), литературные
 *          описания звучания (plangent, sepulchral, dulcet, sonorous,
 *          elegiac) и редчайшие мировые жанры (gagaku, mbira, qanun,
 *          didgeridoo, throat singing).
 *
 * Тема «Музыка» — продолжение L1 (set 400), L2 (set 401), L3 (set 402).
 * L4 (set 403) — соседний уровень (B2-C1), создаётся в той же волне
 * параллельным агентом. Чтобы избежать дублей с L4, этот сет строго
 * придерживается LEGENDARY-уровня — устаревшие приёмы и инструменты,
 * академические дисциплины о музыке, литературные описания звучания,
 * редчайшие мировые традиции, — а не базовые/индустриальные термины.
 *
 * Все 25 слов этого сета не пересекаются ни с одним существующим
 * английским словом в базе (проверено grep по `original = "..."`).
 * В частности обойдены уже занятые слова: leitmotif (set 80, L5
 * EntertainmentL5), prosody (set 66), hermeneutics (Batch5),
 * hermeneutic (EducationL5), lugubrious/stentorian/mellifluous
 * (set 76), quotidian-производные (через esoteric/ineffable там же),
 * mellow (MusicL2), saudade (EmotionsL5), polyphony (set 239),
 * minimalism (Batch15), aleatory (set 78), atonal/fugue/cadenza/
 * virtuoso/maestro (MusicL3), dissonance/cadence/counterpoint/
 * vibrato/symphony/crescendo/timbre (set 205), composer/orchestra/
 * rhythm/opera/concert/conductor (set 23/205), gossamer (WeatherL5),
 * sibilance (Expanded), exegesis/hermeneutic (EducationL5).
 *
 * Распределение редкости: 17 LEGENDARY + 8 EPIC — два смежных уровня (C1 + C2+).
 *
 * SemanticGroups (5 × 5):
 *   music_l5_theory_advanced     — ostinato, cantus firmus, hocket, organum, isorhythm
 *   music_l5_archaic_instruments — sackbut, theorbo, hurdy-gurdy, shawm, virginal
 *   music_l5_musicology          — ethnomusicology, paleography, organology, musicology, neume
 *   music_l5_critic_advanced     — plangent, sepulchral, dulcet, sonorous, elegiac
 *   music_l5_obscure_genres      — gagaku, mbira, qanun, didgeridoo, throat singing
 *
 * Word IDs: setId × 100 + position (40401..40425).
 *
 * fillInBlankExclusions / isFillInBlankSafe — НЕ задаются здесь. Заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave (известный баг:
 * если выставить заранее, pipeline пропустит запись).
 */
object WordDataEnglishMusicL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 404,
            languagePair = "en-ru",
            orderIndex = 404,
            name = "Музыка",
            description = "Архаика, музыковедение и редчайшие мировые традиции",
            topic = "Музыка",
            level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 404 — Музыка: носитель/архаика (L5, EPIC+LEGENDARY)          ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── music_l5_theory_advanced (5) ──────────────────────────────────

        WordEntity(id = 40401, setId = 404, languagePair = "en-ru", rarity = "EPIC",
            original = "ostinato",
            transliteration = "[ˌɑstɪˈnɑtoʊ]",
            translation = "остинато (повторяемый мотив)",
            definition = "A short musical phrase that one voice repeats stubbornly while others change above it.",
            definitionNative = "Короткая мелодия, которая звучит снова и снова, пока остальные голоса меняются.",
            example = "The cellos repeat the same four notes over and over, forming a dark ostinato.",
            exampleNative = "Виолончели снова и снова повторяют одни и те же четыре ноты, создавая мрачное ostinato.",
            pos = "noun", semanticGroup = "music_l5_theory_advanced", fillInBlankExclusions = listOf(40402L, 40403L, 40404L, 40405L),
            quizConflicts = listOf(40402L, 40403L, 40405L),
            fillInBlankDistractors = listOf("cadenza", "glissando", "concerto", "encore", "libretto", "soprano", "symphony", "fermata", "recital", "quartet", "duet", "baton", "conductor", "orchestra", "tuning fork")),

        WordEntity(id = 40402, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cantus firmus",
            transliteration = "[ˈkæntəs ˈfɜrməs]",
            translation = "кантус фирмус (мелодия-основа)",
            definition = "A borrowed tune, often an old chant, around which a composer weaves new voices.",
            definitionNative = "Заранее взятый старинный напев, вокруг которого композитор сплетает новые голоса.",
            example = "The tenor sings the cantus firmus, an old chant, while new voices weave around it.",
            exampleNative = "Тенор поёт cantus firmus, старинный распев, а вокруг него сплетаются новые голоса.",
            pos = "noun", semanticGroup = "music_l5_theory_advanced", fillInBlankExclusions = listOf(40403L),
            fillInBlankDistractors = listOf("high note", "love duet", "key signature", "time signature", "bass clef", "string quartet", "piano solo", "drum roll", "guitar riff", "brass section", "curtain call", "dress rehearsal", "sound check", "sheet music", "tuning fork", "music stand", "concert hall", "opening night"),
            quizConflicts = listOf(40401L, 40403L, 40404L, 40405L, 40415L)),

        WordEntity(id = 40403, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hocket",
            transliteration = "[ˈhɑkɪt]",
            translation = "гокет (дробление мелодии между голосами)",
            definition = "An old way of splitting one tune between voices, so that each sings every other note.",
            definitionNative = "Старинный приём: два певца исполняют один напев по очереди, буквально через ноту.",
            example = "In a hocket, two singers share one tune, each filling the other's rests note by note.",
            exampleNative = "В hocket два певца делят одну мелодию, и каждый, нота за нотой, заполняет паузы другого.",
            pos = "noun", semanticGroup = "music_l5_theory_advanced", fillInBlankExclusions = listOf(40401L, 40402L, 40404L, 40405L),
            fillInBlankDistractors = listOf("solo", "crescendo", "cadenza", "glissando", "fermata", "trill", "chord", "scale", "sonata", "symphony", "march", "piano concerto", "string quartet", "drum roll", "drum solo", "guitar riff", "libretto", "key signature"),
            quizConflicts = listOf(40425L, 40401L, 40402L, 40404L, 40405L)),

        WordEntity(id = 40404, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "organum",
            transliteration = "[ˈɔrɡənəm]",
            translation = "органум (раннее многоголосие)",
            definition = "An early form of part-singing in which a second voice runs in parallel with the chant.",
            definitionNative = "Старинное церковное пение, где к напеву добавлена вторая, параллельная линия.",
            example = "In early organum, a second voice moved in parallel with the chant.",
            exampleNative = "В раннем organum второй голос двигался параллельно распеву.",
            pos = "noun", semanticGroup = "music_l5_theory_advanced", fillInBlankExclusions = listOf(40401L, 40402L, 40403L, 40405L),
            fillInBlankDistractors = listOf("jazz", "ragtime", "swing", "blues", "flamenco", "reggae", "funk", "disco", "techno", "hip-hop", "rap", "heavy metal", "punk rock", "rock and roll", "ballet", "karaoke", "percussion", "vibrato"),
            quizConflicts = listOf(40425L, 40402L, 40403L, 40405L)),

        WordEntity(id = 40405, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "isorhythm",
            transliteration = "[ˈaɪsoʊˌrɪðəm]",
            translation = "изоритмия (повтор ритма при новой мелодии)",
            definition = "A late-medieval device: one long pattern of note lengths returns while the tune changes.",
            definitionNative = "Средневековый приём: длинный рисунок длительностей возвращается, а ноты уже другие.",
            example = "The motet is built on isorhythm: one pattern of note lengths returns while the tune changes.",
            exampleNative = "Мотет построен на isorhythm: один рисунок длительностей возвращается, а мелодия меняется.",
            pos = "noun", semanticGroup = "music_l5_theory_advanced", fillInBlankExclusions = listOf(40401L, 40402L, 40403L, 40404L),
            fillInBlankDistractors = listOf("harmony", "melody", "dissonance", "improvisation", "vibrato", "falsetto", "staccato", "legato", "pizzicato", "rubato", "silence", "humming", "whistling", "applause", "birdsong", "laughter", "poetry"),
            quizConflicts = listOf(40401L, 40402L, 40403L, 40404L)),

        // ── music_l5_archaic_instruments (5) ──────────────────────────────

        WordEntity(id = 40406, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sackbut",
            transliteration = "[ˈsækbʌt]",
            translation = "сакбут (предшественник тромбона)",
            definition = "An old brass instrument with a sliding tube and a soft voice, popular in the Renaissance.",
            definitionNative = "Медный духовой инструмент эпохи Возрождения с выдвижной кулисой и мягким звуком.",
            example = "He moved the slide of his sackbut, an early trombone with a softer tone.",
            exampleNative = "Он двигал кулису своего sackbut, раннего тромбона с более мягким звуком.",
            pos = "noun", semanticGroup = "music_l5_archaic_instruments", fillInBlankExclusions = listOf(40407L, 40408L, 40409L, 40410L),
            fillInBlankDistractors = listOf("oboe", "lute", "recorder", "bassoon", "clarinet", "flute", "piccolo", "violin", "cello", "harp", "lyre", "harpsichord", "banjo", "accordion", "tambourine", "kettledrum", "xylophone", "triangle"),
            quizConflicts = listOf(40424L, 40409L)),

        WordEntity(id = 40407, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "theorbo",
            transliteration = "[θiˈɔrboʊ]",
            translation = "теорба (большая басовая лютня)",
            definition = "A Baroque lute with a very long neck and extra low strings.",
            definitionNative = "Барочный щипковый инструмент с очень длинным грифом и добавочными низкими струнами.",
            example = "He tuned the long bass strings of his theorbo, the largest lute in the group.",
            exampleNative = "Он настроил длинные басовые струны своей theorbo, самой большой лютни в ансамбле.",
            pos = "noun", semanticGroup = "music_l5_archaic_instruments", fillInBlankExclusions = listOf(40406L, 40408L, 40409L, 40410L),
            fillInBlankDistractors = listOf("harpsichord", "flute", "oboe", "bassoon", "recorder", "clarinet", "trumpet", "trombone", "tuba", "French horn", "piccolo", "saxophone", "accordion", "harmonica", "drum", "tambourine", "xylophone", "triangle"),
            quizConflicts = listOf(40408L, 40410L, 40423L)),

        WordEntity(id = 40408, setId = 404, languagePair = "en-ru", rarity = "EPIC",
            original = "hurdy-gurdy",
            transliteration = "[ˈhɜrdiˌɡɜrdi]",
            translation = "колёсная лира",
            definition = "A folk instrument with a crank that turns a wooden wheel against the strings.",
            definitionNative = "Струнный инструмент: музыкант крутит ручку, а деревянный обод трётся о струны и гудит.",
            example = "He turned the crank of his hurdy-gurdy, and its wheel rubbed the strings.",
            exampleNative = "Он крутил ручку своей hurdy-gurdy, и её колесо тёрлось о струны.",
            pos = "noun", semanticGroup = "music_l5_archaic_instruments", fillInBlankExclusions = listOf(40406L, 40407L, 40409L, 40410L),
            fillInBlankDistractors = listOf("violin", "viola", "cello", "double bass", "guitar", "mandolin", "banjo", "ukulele", "lute", "harp", "flute", "oboe", "clarinet", "trumpet", "trombone", "accordion", "harmonica", "drum"),
            quizConflicts = listOf(40410L, 40423L, 40407L)),

        WordEntity(id = 40409, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "shawm",
            transliteration = "[ʃɔm]",
            translation = "шалмей (средневековый предок гобоя)",
            definition = "A loud old wooden wind instrument with a double reed and a sharp, rough sound.",
            definitionNative = "Громкий деревянный духовой инструмент с двойной тростью и резким звуком.",
            example = "He blew into the double reed of his shawm, a loud medieval ancestor of the oboe.",
            exampleNative = "Он подул в двойную трость своего shawm, громкого средневекового предка гобоя.",
            pos = "noun", semanticGroup = "music_l5_archaic_instruments", fillInBlankExclusions = listOf(40406L, 40407L, 40408L, 40410L),
            fillInBlankDistractors = listOf("lute", "lyre", "harp", "fiddle", "flute", "trumpet", "trombone", "bugle", "tuba", "French horn", "drum", "tambourine", "harpsichord", "mandolin", "guitar", "violin", "cello", "xylophone"),
            quizConflicts = listOf(40424L, 40406L)),

        WordEntity(id = 40410, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "virginal",
            transliteration = "[ˈvɜrʤənəl]",
            translation = "вёрджинел (маленький родственник клавесина)",
            definition = "A small Renaissance keyboard instrument, box-shaped, with strings that are plucked.",
            definitionNative = "Небольшой ящик с клавишами, где струны щиплет механизм; его любили в Англии эпохи Тюдоров.",
            example = "Inside the virginal, a small cousin of the harpsichord, each key plucks a string.",
            exampleNative = "Внутри virginal, маленького родственника клавесина, каждая клавиша щиплет струну.",
            pos = "noun", semanticGroup = "music_l5_archaic_instruments", fillInBlankExclusions = listOf(40406L, 40407L, 40408L, 40409L),
            fillInBlankDistractors = listOf("lute", "harp", "violin", "cello", "guitar", "banjo", "flute", "oboe", "recorder", "clarinet", "trumpet", "trombone", "tuba", "saxophone", "tambourine", "drum", "xylophone", "double bass"),
            quizConflicts = listOf(40408L, 40407L, 40423L)),

        // ── music_l5_musicology (5) ───────────────────────────────────────

        WordEntity(id = 40411, setId = 404, languagePair = "en-ru", rarity = "EPIC",
            original = "ethnomusicology",
            transliteration = "[ˌɛθnoʊˌmjuzɪˈkɑləʤi]",
            translation = "этномузыкология",
            definition = "The study of songs and instruments as part of living cultures around the world.",
            definitionNative = "Изучение песен, инструментов и обрядов как части живой культуры разных народов.",
            example = "Her degree in ethnomusicology took her to remote villages to record songs and rituals.",
            exampleNative = "Учёба по специальности ethnomusicology привела её в далёкие деревни записывать песни и обряды.",
            pos = "noun", semanticGroup = "music_l5_musicology", fillInBlankExclusions = listOf(40412L, 40413L, 40414L, 40415L),
            fillInBlankDistractors = listOf("conducting", "piano performance", "ballet", "sculpture", "fashion design", "accountancy", "dentistry", "astronomy", "chemistry", "mathematics", "computer science", "pharmacy", "engineering", "economics", "genetics", "optics", "nuclear physics"),
            quizConflicts = listOf(40413L, 40414L)),

        WordEntity(id = 40412, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "palaeography",
            transliteration = "[ˌpeɪliˈɑɡrəfi]",
            translation = "палеография (наука о старинных рукописях)",
            definition = "The study of old handwriting: how to read it and work out when it was written.",
            definitionNative = "Изучение древних почерков: как их прочесть и узнать возраст текста.",
            example = "After a course in palaeography, she could read the difficult handwriting in medieval books.",
            exampleNative = "После курса palaeography она могла читать трудный почерк в средневековых книгах.",
            pos = "noun", semanticGroup = "music_l5_musicology", fillInBlankExclusions = listOf(40411L, 40413L, 40414L, 40415L),
            fillInBlankDistractors = listOf("choral singing", "conducting", "sculpture", "pottery", "photography", "geography", "geology", "botany", "astronomy", "journalism", "economics", "statistics", "embroidery", "carpentry", "cookery", "gardening", "nutrition", "first aid"),
            quizConflicts = listOf(40414L, 40415L)),

        WordEntity(id = 40413, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "organology",
            transliteration = "[ˌɔrɡəˈnɑləʤi]",
            translation = "органология / инструментоведение",
            definition = "The study of musical instruments: how they are built, played and grouped.",
            definitionNative = "Область знаний о том, как устроены и чем различаются флейты, скрипки и барабаны.",
            example = "The museum's expert in organology can tell how any old flute or drum was made.",
            exampleNative = "Музейный специалист по organology может сказать, как сделали любую старую флейту или барабан.",
            pos = "noun", semanticGroup = "music_l5_musicology", fillInBlankExclusions = listOf(40411L, 40412L, 40414L, 40415L),
            fillInBlankDistractors = listOf("opera", "ballet", "choral singing", "poetry", "painting", "photography", "porcelain", "fashion", "botany", "zoology", "astronomy", "geology", "meteorology", "marine biology", "genetics", "economics", "dentistry", "heraldry"),
            quizConflicts = listOf(40411L, 40414L)),

        WordEntity(id = 40414, setId = 404, languagePair = "en-ru", rarity = "EPIC",
            original = "musicology",
            transliteration = "[ˌmjuzɪˈkɑləʤi]",
            translation = "музыковедение",
            definition = "The academic study of composers, their works and the history and theory of their art.",
            definitionNative = "Научное изучение творчества композиторов, истории и теории их искусства.",
            example = "She studied musicology and wrote her thesis on the symphonies of Beethoven.",
            exampleNative = "Она изучала musicology и написала диссертацию о симфониях Бетховена.",
            pos = "noun", semanticGroup = "music_l5_musicology", fillInBlankExclusions = listOf(40411L, 40412L, 40413L, 40415L),
            fillInBlankDistractors = listOf("sculpture", "ballet", "fashion design", "architecture", "geology", "zoology", "botany", "astronomy", "chemistry", "physics", "genetics", "medicine", "dentistry", "nursing", "pharmacy", "accountancy", "engineering", "agriculture"),
            quizConflicts = listOf(40411L, 40412L, 40413L)),

        WordEntity(id = 40415, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "neume",
            transliteration = "[njum]",
            translation = "невма (знак в старинной нотной записи)",
            definition = "A small mark above the words of a chant that shows how the melody moves.",
            definitionNative = "Крючок или чёрточка над текстом церковного пения: показывает, куда движется мелодия.",
            example = "A neume above the Latin words showed the monks whether the tune rose or fell.",
            exampleNative = "Значок neume над латинскими словами показывал монахам, поднимается мелодия или опускается.",
            pos = "noun", semanticGroup = "music_l5_musicology", fillInBlankExclusions = listOf(40411L, 40412L, 40413L, 40414L),
            fillInBlankDistractors = listOf("key signature", "time signature", "treble clef", "bass clef", "bar line", "metronome", "tuning fork", "comma", "full stop", "semicolon", "question mark", "hyphen", "capital letter", "page number", "footnote", "bookmark", "barcode"),
            quizConflicts = listOf(40402L, 40412L)),

        // ── music_l5_critic_advanced (5) ──────────────────────────────────

        WordEntity(id = 40416, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "plangent",
            transliteration = "[ˈplænʤənt]",
            translation = "заунывный, жалобный",
            definition = "Loud, ringing and mournful, like a deep bell over still water.",
            definitionNative = "Громкий, протяжный и печальный — такой звук похож на плач.",
            example = "The bagpipes gave a plangent wail, so sad that the whole crowd fell silent.",
            exampleNative = "Волынка издала plangent вой, такой печальный, что вся толпа притихла.",
            pos = "adjective", semanticGroup = "music_l5_critic_advanced", fillInBlankExclusions = listOf(40417L, 40418L, 40419L),
            quizConflicts = listOf(40417L, 40419L, 40420L),
            fillInBlankDistractors = listOf("cheerful", "joyful", "merry", "jolly", "playful", "jaunty", "lively", "festive", "triumphant", "light-hearted", "carefree", "gleeful", "humorous", "comical", "witty", "sunny", "bubbly")),

        WordEntity(id = 40417, setId = 404, languagePair = "en-ru", rarity = "EPIC",
            original = "sepulchral",
            transliteration = "[səˈpʌlkrəl]",
            translation = "гробовой, замогильный",
            definition = "So deep, hollow and gloomy that it seems to rise from a grave.",
            definitionNative = "Такой низкий и глухой, будто доносится из каменного склепа.",
            example = "The ghost spoke in a sepulchral voice, as if from deep inside a tomb.",
            exampleNative = "Призрак говорил sepulchral голосом, словно из глубины склепа.",
            pos = "adjective", semanticGroup = "music_l5_critic_advanced", fillInBlankExclusions = listOf(40416L, 40418L, 40419L),
            quizConflicts = listOf(40416L, 40419L, 40420L),
            fillInBlankDistractors = listOf("squeaky", "tuneful", "chirpy", "bubbly", "cheerful", "jolly", "playful", "lively", "girlish", "childish", "giggly", "flirty", "sugary", "sunny", "friendly", "perky")),

        WordEntity(id = 40418, setId = 404, languagePair = "en-ru", rarity = "EPIC",
            original = "dulcet",
            transliteration = "[ˈdʌlsɪt]",
            translation = "сладкозвучный, нежный",
            definition = "Soft, sweet and pleasant to listen to.",
            definitionNative = "Мягкий и приятный для слуха — такой голос успокаивает и ласкает.",
            example = "The dulcet tones of her voice soon sent the baby to sleep.",
            exampleNative = "Звуки её dulcet голоса вскоре усыпили малыша.",
            pos = "adjective", semanticGroup = "music_l5_critic_advanced", fillInBlankExclusions = listOf(40416L, 40417L, 40419L, 40420L),
            fillInBlankDistractors = listOf("harsh", "shrill", "grating", "piercing", "strident", "rasping", "gruff", "hoarse", "croaky", "jarring", "screeching", "raucous", "deafening", "thunderous", "angry", "furious", "menacing", "threatening"),
            quizConflicts = listOf(40419L)),

        WordEntity(id = 40419, setId = 404, languagePair = "en-ru", rarity = "EPIC",
            original = "sonorous",
            transliteration = "[ˈsɑnərəs]",
            translation = "звучный, полнозвучный",
            definition = "Deep, rich and strong, like a large bell or an opera bass.",
            definitionNative = "Глубокий, сильный и насыщенный — как у большого колокола или оперного баса.",
            example = "His deep, sonorous voice filled the whole church without a microphone.",
            exampleNative = "Его глубокий, sonorous голос заполнял всю церковь без микрофона.",
            pos = "adjective", semanticGroup = "music_l5_critic_advanced", fillInBlankExclusions = listOf(40416L, 40417L, 40418L),
            fillInBlankDistractors = listOf("squeaky", "shrill", "high-pitched", "reedy", "tinny", "wheezy", "whispery", "hushed", "muffled", "inaudible", "faint", "feeble", "weak", "frail", "timid", "mousy", "girlish", "childish"),
            quizConflicts = listOf(40416L, 40417L, 40418L)),

        WordEntity(id = 40420, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "elegiac",
            transliteration = "[ˌɛləˈʤaɪək]",
            translation = "элегический, печально-задумчивый",
            definition = "Full of quiet sorrow for someone or something lost.",
            definitionNative = "Полный тихой грусти о том, что ушло и уже не вернётся.",
            example = "The slow movement, written for a dead friend, is quiet and elegiac in mood.",
            exampleNative = "Медленная часть, написанная в память об умершем друге, — тихая и elegiac по настроению.",
            pos = "adjective", semanticGroup = "music_l5_critic_advanced",
            fillInBlankDistractors = listOf("cheerful", "playful", "lively", "jolly", "merry", "upbeat", "festive", "jubilant", "triumphant", "celebratory", "light-hearted", "comic", "humorous", "witty", "sarcastic", "mocking", "flirtatious", "boastful"),
            quizConflicts = listOf(40416L, 40417L)),

        // ── music_l5_obscure_genres (5) ───────────────────────────────────

        WordEntity(id = 40421, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gagaku",
            transliteration = "[ɡɑˈɡɑku]",
            translation = "гагаку (церемониальная музыка Японии)",
            definition = "Ancient, slow and solemn Japanese music for the emperor's court, with flutes and drums.",
            definitionNative = "Старинные медленные мелодии императорского двора: флейты, барабаны, губные органы.",
            example = "Court musicians in Japan have played gagaku for over a thousand years.",
            exampleNative = "Придворные музыканты в Японии играют gagaku больше тысячи лет.",
            pos = "noun", semanticGroup = "music_l5_obscure_genres", fillInBlankExclusions = listOf(40422L, 40423L, 40424L, 40425L),
            fillInBlankDistractors = listOf("jazz", "blues", "ragtime", "swing", "flamenco", "tango", "samba", "salsa", "bossa nova", "reggae", "funk", "disco", "techno", "hip-hop", "heavy metal", "punk rock", "country music", "rock and roll")),

        WordEntity(id = 40422, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mbira",
            transliteration = "[əmˈbɪrə]",
            translation = "мбира (африканский щипковый инструмент)",
            definition = "A small wooden board with metal tongues played with the thumbs, common in southern Africa.",
            definitionNative = "Деревянная дощечка с металлическими язычками: на них играют большими пальцами.",
            example = "He plucked the metal tongues of the mbira with his thumbs.",
            exampleNative = "Он щипал металлические язычки mbira большими пальцами.",
            pos = "noun", semanticGroup = "music_l5_obscure_genres", fillInBlankExclusions = listOf(40421L, 40423L, 40424L, 40425L),
            fillInBlankDistractors = listOf("xylophone", "tambourine", "drum", "balalaika", "lute", "harp", "guitar", "violin", "cello", "flute", "piccolo", "oboe", "clarinet", "saxophone", "trumpet", "trombone", "French horn", "accordion"),
            quizConflicts = listOf(40423L)),

        WordEntity(id = 40423, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "qanun",
            transliteration = "[kɑˈnun]",
            translation = "канун (арабская цитра)",
            definition = "A flat, many-stringed zither of the Arab world, plucked on the player's knees.",
            definitionNative = "Плоский щипковый инструмент Ближнего Востока со множеством струн; лежит на коленях.",
            example = "She plucked the strings of her qanun, a flat Arab zither lying on her knees.",
            exampleNative = "Она перебирала струны своего qanun, плоской арабской цитры, лежавшей у неё на коленях.",
            pos = "noun", semanticGroup = "music_l5_obscure_genres", fillInBlankExclusions = listOf(40421L, 40422L, 40424L, 40425L),
            fillInBlankDistractors = listOf("violin", "viola", "cello", "double bass", "banjo", "ukulele", "balalaika", "harp", "piano", "bass guitar", "electric guitar", "lyre", "mandolin", "fiddle", "harpsichord", "grand piano"),
            quizConflicts = listOf(40408L, 40410L, 40422L, 40407L)),

        WordEntity(id = 40424, setId = 404, languagePair = "en-ru", rarity = "EPIC",
            original = "didgeridoo",
            transliteration = "[ˌdɪʤəriˈdu]",
            translation = "диджериду (духовой инструмент аборигенов Австралии)",
            definition = "A long hollow wooden pipe from Australia with a deep, droning sound.",
            definitionNative = "Длинная полая труба из ствола эвкалипта с низким непрерывным гулом.",
            example = "The Aboriginal musician blew into his didgeridoo, a long hollow tree branch.",
            exampleNative = "Музыкант-абориген подул в свой didgeridoo — длинную полую ветку дерева.",
            pos = "noun", semanticGroup = "music_l5_obscure_genres", fillInBlankExclusions = listOf(40421L, 40422L, 40423L, 40425L),
            fillInBlankDistractors = listOf("trumpet", "trombone", "tuba", "French horn", "saxophone", "clarinet", "oboe", "harmonica", "bugle", "piccolo", "tin whistle", "bassoon", "cornet", "bagpipes", "mouth organ", "flugelhorn"),
            quizConflicts = listOf(40409L, 40406L)),

        WordEntity(id = 40425, setId = 404, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "throat singing",
            transliteration = "[θroʊt ˈsɪŋɪŋ]",
            translation = "горловое пение",
            definition = "A technique in which one person's voice sounds two or more notes at once.",
            definitionNative = "Редкая техника: один человек голосом издаёт сразу две и более ноты.",
            example = "In Tuvan throat singing, one person produces two notes at the same time.",
            exampleNative = "В тувинском throat singing один человек издаёт две ноты одновременно.",
            pos = "noun", semanticGroup = "music_l5_obscure_genres", fillInBlankExclusions = listOf(40421L, 40422L, 40423L, 40424L),
            fillInBlankDistractors = listOf("choral singing", "songwriting", "sight-reading", "folk dancing", "tap dancing", "line dancing", "belly dancing", "ballroom dancing", "storytelling", "instrument making", "stage lighting", "costume design", "public speaking", "wood carving", "horse riding", "sheep farming", "wrestling", "archery"),
            quizConflicts = listOf(40403L, 40404L)),
    )
}
