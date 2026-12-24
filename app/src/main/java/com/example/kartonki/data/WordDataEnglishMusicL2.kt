package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Музыка (L2, UNCOMMON+RARE).
 *
 * Set 401: «Музыка» — продвинутый уровень.
 *          Теория (scale, key, octave, notation, interval), техники
 *          (improvise, accompany, compose, arrange, conduct), настроение
 *          трека (uplifting, energetic, soothing, dreamy, mellow), индустрия
 *          (record label, studio, agent, royalties, gigging) и стили
 *          (electronic, instrumental, vocal, ambient, ensemble) уровня
 *          A2-B2 (UNCOMMON+RARE). Не пересекается с L1 (set 400) и со
 *          старыми «music/arts» сетами (23 «Искусство» — concert/opera/
 *          rhythm/stage/composer/orchestra/rehearse/score, 205 «Music»
 *          Expanded — melody/chord/harmony/lyrics/conductor/solo/cello/
 *          duet/tempo/acoustic/symphony/percussion/crescendo/timbre/
 *          dissonance/cadence/counterpoint/vibrato/syncopation/overture/
 *          soprano/trombone/rehearsal, CultureL1 — guitar/piano/violin/
 *          drum/flute/album/vinyl/chorus, 60 — haunting, EmotionsL4 —
 *          melancholy, set 22 — manager).
 *
 * Распределение редкости: 17 UNCOMMON + 8 RARE — два смежных уровня
 * (A2-B1 + B2).
 *
 * SemanticGroups (5 × 5):
 *   music_l2_theory     — scale, key, octave, notation, interval
 *   music_l2_techniques — improvise, accompany, compose, arrange, conduct
 *   music_l2_mood       — uplifting, energetic, soothing, dreamy, mellow
 *   music_l2_industry   — record label, studio, agent, royalties, gigging
 *   music_l2_styles     — electronic, instrumental, vocal, ambient, ensemble
 *
 * Word IDs: setId × 100 + position (40101..40125).
 *
 * fillInBlankExclusions / isFillInBlankSafe не задаются — заполнятся через
 * FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishMusicL2 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 401,
            languagePair = "en-ru",
            orderIndex = 401,
            name = "Музыка",
            description = "Теория, техники, настроение, индустрия и стили",
            topic = "Музыка",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 401 — Музыка: продвинутый (L2, UNCOMMON+RARE)                ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── music_l2_theory (5) ───────────────────────────────────────────

        WordEntity(id = 40101, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "scale", transliteration = "[skeɪl]", translation = "гамма (звукоряд)", senseNote = "в музыке",
            definition = "A row of notes that go up or down step by step inside one key.",
            definitionNative = "Ноты, идущие по порядку вверх или вниз внутри одной тональности.",
            example = "The pupil played a C major scale, going up eight notes and back down.",
            exampleNative = "Ученица сыграла scale до мажор: восемь нот вверх и обратно вниз.",
            pos = "noun", semanticGroup = "music_l2_theory", fillInBlankExclusions = listOf(40102L, 40103L, 40104L, 40105L),
            fillInBlankDistractors = listOf("rhythm", "lyric", "duet", "choir", "concert", "band", "album", "drum", "guitar", "trumpet", "violin", "microphone", "stage", "studio", "speaker", "ticket", "hit"),
            quizConflicts = listOf(40104L, 40105L, 40102L, 40103L)),

        WordEntity(id = 40102, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "key", transliteration = "[ki]", translation = "тональность", senseNote = "в музыке",
            definition = "The home set of notes a piece of music is built on — like C major.",
            definitionNative = "Набор нот, на котором построена музыка, — например, до мажор или ля минор.",
            example = "The song is too high for me, so let's sing it in a lower key.",
            exampleNative = "Песня для меня слишком высокая, поэтому давай споём её в более низкой key.",
            pos = "noun", semanticGroup = "music_l2_theory", fillInBlankExclusions = listOf(40101L, 40103L, 40104L, 40105L),
            fillInBlankDistractors = listOf("rhythm", "beat", "lyric", "chorus", "verse", "choir", "concert", "album", "duet", "title", "drum", "guitar", "microphone", "festival", "ticket", "price", "salary"),
            quizConflicts = listOf(40105L, 40101L, 40103L)),

        WordEntity(id = 40103, setId = 401, languagePair = "en-ru", rarity = "RARE",
            original = "octave", transliteration = "[ˈɑktɪv]", translation = "октава",
            definition = "The space between one note and the next note with the same name higher up.",
            definitionNative = "Расстояние между нотой и следующей нотой с тем же названием выше.",
            example = "From one A to the next A on the piano is exactly one octave.",
            exampleNative = "От одной ноты ля до следующей ля на пианино — ровно одна octave.",
            pos = "noun", semanticGroup = "music_l2_theory", fillInBlankExclusions = listOf(40101L, 40102L, 40104L, 40105L),
            fillInBlankDistractors = listOf("beat", "chord", "rhythm", "verse", "chorus", "tune", "melody", "song", "pedal", "string", "stage", "album", "concert", "rhyme", "metre", "kilometre", "minute", "hour", "page"),
            quizConflicts = listOf(40105L, 40101L, 40102L)),

        WordEntity(id = 40104, setId = 401, languagePair = "en-ru", rarity = "RARE",
            original = "notation", transliteration = "[noʊˈteɪʃən]", translation = "нотная запись",
            definition = "The system of written symbols used to put music on paper.",
            definitionNative = "Система знаков, с помощью которых музыку переносят на бумагу.",
            example = "He plays by ear and can't read musical notation.",
            exampleNative = "Он играет на слух и не умеет читать музыкальную notation.",
            pos = "noun", semanticGroup = "music_l2_theory", fillInBlankExclusions = listOf(40101L, 40102L, 40103L, 40105L),
            fillInBlankDistractors = listOf("talent", "taste", "equipment", "training", "ability", "entertainment", "theatre", "instruments", "applause", "success", "inspiration", "experience", "silence", "enjoyment", "fame", "toys"),
            quizConflicts = listOf(40101L)),

        WordEntity(id = 40105, setId = 401, languagePair = "en-ru", rarity = "RARE",
            original = "interval", transliteration = "[ˈɪntərvəl]", translation = "интервал",
            definition = "The difference in pitch between two musical notes you compare.",
            definitionNative = "Разница в высоте между двумя звуками, которые сравнивают.",
            example = "The teacher played two notes and asked us to name the interval between them.",
            exampleNative = "Учитель сыграл две ноты и попросил нас назвать interval между ними.",
            pos = "noun", semanticGroup = "music_l2_theory", fillInBlankExclusions = listOf(40101L, 40102L, 40103L, 40104L),
            fillInBlankDistractors = listOf("melody", "song", "tune", "chorus", "verse", "lyric", "tempo", "instrument", "album", "singer", "composer", "conductor", "pianist", "drum", "audience", "stage", "concert"),
            quizConflicts = listOf(40101L, 40102L, 40103L)),

        // ── music_l2_techniques (5) ───────────────────────────────────────

        WordEntity(id = 40106, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "improvise", transliteration = "[ˈɪmprəˌvaɪz]", translation = "импровизировать",
            definition = "To make up music on the spot without practising it first.",
            definitionNative = "Сочинять музыку прямо по ходу, не репетируя её заранее.",
            example = "Jazz musicians don't always follow the notes: they often improvise a new melody.",
            exampleNative = "Джазмены не всегда играют по нотам: часто они improvise новую мелодию.",
            pos = "verb", semanticGroup = "music_l2_techniques", fillInBlankExclusions = listOf(40107L, 40108L, 40109L, 40110L),
            quizConflicts = listOf(40107L, 40108L, 40109L),
            fillInBlankDistractors = listOf("photograph", "repair", "burn", "mix up", "translate", "buy", "paint", "punish", "bake", "hire", "invite", "marry", "postpone", "cancel", "weigh", "describe")),

        WordEntity(id = 40107, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "accompany", transliteration = "[əˈkʌmpəni]", translation = "аккомпанировать",
            definition = "To play an instrument quietly while another person sings or plays the main part.",
            definitionNative = "Играть на инструменте тихо, пока другой человек поёт или ведёт главную партию.",
            example = "She will sing, and her brother will accompany her on the piano.",
            exampleNative = "Она будет петь, а её брат будет accompany ей на пианино.",
            pos = "verb", semanticGroup = "music_l2_techniques", fillInBlankExclusions = listOf(40106L, 40108L, 40109L, 40110L),
            fillInBlankDistractors = listOf("conduct", "compose", "strum", "hum", "invite", "introduce", "hire", "interview", "marry", "phone", "email", "forgive", "thank", "visit", "greet", "punish", "warn", "employ"),
            quizConflicts = listOf(40106L)),

        WordEntity(id = 40108, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "compose", transliteration = "[kəmˈpoʊz]", translation = "сочинять (музыку)",
            definition = "To write a new piece of music by choosing notes and putting them together.",
            definitionNative = "Создавать новое произведение, подбирая ноты и складывая их вместе.",
            example = "Beethoven continued to compose symphonies even after he lost his hearing.",
            exampleNative = "Бетховен продолжал compose симфонии даже после того, как потерял слух.",
            pos = "verb", semanticGroup = "music_l2_techniques", fillInBlankExclusions = listOf(40106L, 40107L, 40109L, 40110L),
            fillInBlankDistractors = listOf("paint", "sculpt", "dance", "film", "illustrate", "draw", "translate", "strum", "photograph", "sew", "bake", "cook", "build", "knit", "borrow", "steal", "repair", "plant"),
            quizConflicts = listOf(40106L, 40109L)),

        WordEntity(id = 40109, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "arrange", transliteration = "[əˈreɪnʤ]", translation = "аранжировать", senseNote = "в музыке",
            definition = "To rework an existing song so different instruments and voices can play it.",
            definitionNative = "Переделать готовую песню, чтобы её могли исполнить другие инструменты и голоса.",
            example = "She had to arrange the old folk tune for a small string quartet.",
            exampleNative = "Ей пришлось arrange старую народную мелодию для маленького струнного квартета.",
            pos = "verb", semanticGroup = "music_l2_techniques", fillInBlankExclusions = listOf(40106L, 40107L, 40108L, 40110L),
            quizConflicts = listOf(40106L, 40108L),
            fillInBlankDistractors = listOf("applaud", "dance", "film", "translate", "illustrate", "paint", "sculpt", "photograph", "bake", "sew", "build", "wear", "repair", "feed", "knit", "weigh")),

        WordEntity(id = 40110, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "conduct", transliteration = "[kənˈdʌkt]", translation = "дирижировать", senseNote = "в музыке",
            definition = "To stand in front of musicians and guide them with hand movements.",
            definitionNative = "Стоять перед музыкантами и руководить ими движениями рук.",
            example = "He raised his baton and began to conduct the orchestra.",
            exampleNative = "Он поднял палочку и начал conduct оркестром.",
            pos = "verb", semanticGroup = "music_l2_techniques", fillInBlankExclusions = listOf(40106L, 40107L, 40108L, 40109L),
            fillInBlankDistractors = listOf("compose", "hum", "strum", "whistle", "sing", "dance", "write", "film", "paint", "photograph", "hire", "feed", "interview", "translate", "draw", "dress", "rent", "arrest"),
            quizConflicts = listOf(40125L)),

        // ── music_l2_mood (5) ─────────────────────────────────────────────

        WordEntity(id = 40111, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "uplifting", transliteration = "[ˌʌpˈlɪftɪŋ]", translation = "воодушевляющий",
            definition = "Making you feel happier and full of hope while you listen.",
            definitionNative = "Такой, от которого слушателю становится радостнее и появляется надежда.",
            example = "Her uplifting song gave tired people new hope and made them smile.",
            exampleNative = "Её uplifting песня подарила уставшим людям новую надежду и заставила их улыбнуться.",
            pos = "adjective", semanticGroup = "music_l2_mood", fillInBlankExclusions = listOf(40112L),
            fillInBlankDistractors = listOf("gloomy", "depressing", "mournful", "dull", "boring", "angry", "bitter", "aggressive", "hopeless", "miserable", "terrifying", "tedious", "awful", "cruel", "annoying", "silent", "dreadful"),
            quizConflicts = listOf(40112L, 40113L, 40114L)),

        WordEntity(id = 40112, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "energetic", transliteration = "[ˌɛnərˈʤɛtɪk]", translation = "энергичный",
            definition = "Full of fast strong sound that gives you power to move and dance.",
            definitionNative = "Полный быстрого мощного звука, который даёт силы двигаться и танцевать.",
            example = "The energetic dance music made everyone jump around the room.",
            exampleNative = "От energetic танцевальной музыки все запрыгали по комнате.",
            pos = "adjective", semanticGroup = "music_l2_mood", fillInBlankExclusions = listOf(40111L),
            fillInBlankDistractors = listOf("sleepy", "slow", "quiet", "gentle", "soothing", "calm", "relaxing", "peaceful", "mournful", "soft", "sad", "boring", "gloomy", "dull", "tired", "silent", "lazy", "tender"),
            quizConflicts = listOf(40111L)),

        WordEntity(id = 40113, setId = 401, languagePair = "en-ru", rarity = "RARE",
            original = "soothing", transliteration = "[ˈsuðɪŋ]", translation = "успокаивающий",
            definition = "Soft and slow in a way that helps you relax or fall asleep.",
            definitionNative = "Мягкий и медленный — так, что помогает расслабиться или уснуть.",
            example = "The soothing piano music helped the baby drift off to sleep.",
            exampleNative = "Малышу помогла уснуть soothing фортепианная музыка.",
            pos = "adjective", semanticGroup = "music_l2_mood", fillInBlankExclusions = listOf(40111L, 40112L, 40114L, 40115L),
            fillInBlankDistractors = listOf("loud", "noisy", "energetic", "aggressive", "harsh", "deafening", "frantic", "exciting", "scary", "angry", "terrifying", "shocking", "annoying", "disturbing", "unpleasant", "furious", "wild"),
            quizConflicts = listOf(40114L, 40115L, 40124L, 40111L)),

        WordEntity(id = 40114, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "dreamy", transliteration = "[ˈdrimi]", translation = "мечтательный",
            definition = "Soft, slow and a bit unreal — like floating on a cloud in your sleep.",
            definitionNative = "Мягкий, медленный и немного нереальный — будто плывёшь на облаке во сне.",
            example = "The slow, dreamy melody made me feel as if I were floating on clouds.",
            exampleNative = "От медленной, dreamy мелодии мне казалось, будто я парю в облаках.",
            pos = "adjective", semanticGroup = "music_l2_mood", fillInBlankExclusions = listOf(40111L, 40112L, 40113L, 40115L),
            fillInBlankDistractors = listOf("aggressive", "angry", "harsh", "noisy", "loud", "heavy", "gloomy", "depressing", "tense", "frightening", "boring", "irritating", "ugly", "clumsy", "furious", "nervous", "painful", "violent"),
            quizConflicts = listOf(40113L, 40115L, 40124L, 40111L)),

        WordEntity(id = 40115, setId = 401, languagePair = "en-ru", rarity = "RARE",
            original = "mellow", transliteration = "[ˈmɛloʊ]", translation = "мягкий, неспешный",
            definition = "Smooth, calm and warm — never loud or sharp on the ears.",
            definitionNative = "Плавный, спокойный и тёплый — никогда не громкий и не резкий для слуха.",
            example = "Nothing loud tonight, please — just some mellow jazz to help us relax.",
            exampleNative = "Сегодня вечером, пожалуйста, ничего громкого — просто немного mellow джаза, чтобы мы расслабились.",
            pos = "adjective", semanticGroup = "music_l2_mood", fillInBlankExclusions = listOf(40111L, 40112L, 40113L, 40114L),
            fillInBlankDistractors = listOf("noisy", "aggressive", "energetic", "harsh", "frantic", "deafening", "lively", "thunderous", "shrill", "heavy", "furious", "wild", "hectic", "angry", "tense", "powerful"),
            quizConflicts = listOf(40113L, 40114L, 40124L)),

        // ── music_l2_industry (5) ─────────────────────────────────────────

        WordEntity(id = 40116, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "record label", transliteration = "[ˈrɛkərd ˈleɪbəl]", translation = "звукозаписывающая компания",
            definition = "A company that pays artists to make songs and then sells those songs.",
            definitionNative = "Фирма, которая платит артистам за новые песни, а потом их продаёт.",
            example = "The new record label signed the singer and released her first album.",
            exampleNative = "Новая record label заключила контракт с певицей и выпустила её первый альбом.",
            pos = "noun", semanticGroup = "music_l2_industry", fillInBlankExclusions = listOf(40117L, 40118L, 40119L, 40120L),
            fillInBlankDistractors = listOf("film studio", "radio station", "concert hall", "music school", "fan club", "ticket office", "record shop", "dance school", "music festival", "theatre company", "book publisher", "art gallery", "football club", "travel agency", "law firm", "insurance company", "newspaper"),
            quizConflicts = listOf(40117L, 40118L)),

        WordEntity(id = 40117, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "studio", transliteration = "[ˈstudiˌoʊ]", translation = "студия (звукозаписи)",
            definition = "A quiet room with special microphones where artists record their songs.",
            definitionNative = "Тихая комната с особыми микрофонами, где артисты поют и играют для альбома.",
            example = "The band spent six weeks in the studio recording their second album.",
            exampleNative = "Группа провела шесть недель в studio, записывая второй альбом.",
            pos = "noun", semanticGroup = "music_l2_industry", fillInBlankExclusions = listOf(40116L, 40118L, 40119L, 40120L),
            fillInBlankDistractors = listOf("cinema", "box office", "gallery", "museum", "library", "stadium", "ticket office", "airport", "supermarket", "hospital", "classroom", "gym", "restaurant", "courtroom", "bank", "laboratory", "pharmacy", "factory"),
            quizConflicts = listOf(40116L)),

        WordEntity(id = 40118, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "agent", transliteration = "[ˈeɪʤənt]", translation = "агент (артиста)",
            definition = "A person who finds work for an artist and signs deals on their behalf.",
            definitionNative = "Человек, который находит певцу или актёру работу и заключает сделки от его имени.",
            example = "Her agent found her a film role and took ten per cent of her pay.",
            exampleNative = "Её agent нашёл ей роль в фильме и взял десять процентов её гонорара.",
            pos = "noun", semanticGroup = "music_l2_industry", fillInBlankExclusions = listOf(40116L, 40117L, 40119L, 40120L),
            fillInBlankDistractors = listOf("fan", "rival", "critic", "composer", "photographer", "hairdresser", "bodyguard", "drummer", "dancer", "listener", "reporter", "driver", "tailor", "guest", "neighbour", "cook", "dentist", "cleaner"),
            quizConflicts = listOf(40116L)),

        WordEntity(id = 40119, setId = 401, languagePair = "en-ru", rarity = "RARE",
            original = "royalties", transliteration = "[ˈrɔɪəltiz]", translation = "роялти (выплаты автору)",
            definition = "Money an artist gets every time their song is played, streamed or sold.",
            definitionNative = "Деньги, которые артист получает каждый раз, когда его песню играют, стримят или продают.",
            example = "The songwriter still gets royalties each time the radio plays his old hit.",
            exampleNative = "Автор песен до сих пор получает royalties каждый раз, когда радио крутит его старый хит.",
            pos = "noun", semanticGroup = "music_l2_industry", fillInBlankExclusions = listOf(40116L, 40117L, 40118L, 40120L),
            fillInBlankDistractors = listOf("fines", "taxes", "debts", "loans", "bills", "discounts", "tickets", "coupons", "lyrics", "instruments", "concerts", "posters", "rehearsals", "microphones", "passports", "deadlines", "exams")),

        WordEntity(id = 40120, setId = 401, languagePair = "en-ru", rarity = "RARE",
            original = "gigging", transliteration = "[ˈɡɪɡɪŋ]", translation = "выступления по клубам",
            definition = "Playing one short paid show after another at small clubs and bars.",
            definitionNative = "Один небольшой платный концерт за другим в маленьких барах и пабах.",
            example = "After years of gigging in tiny pubs, the band finally filled a stadium.",
            exampleNative = "После многих лет gigging в крошечных пабах группа наконец собрала стадион.",
            pos = "noun", semanticGroup = "music_l2_industry", fillInBlankExclusions = listOf(40116L, 40117L, 40118L, 40119L),
            fillInBlankDistractors = listOf("conducting", "filming", "sculpting", "directing", "lecturing", "broadcasting", "painting", "farming", "sailing", "skiing", "gardening", "fishing", "hiking", "swimming", "camping", "hunting", "cycling", "sewing")),

        // ── music_l2_styles (5) ───────────────────────────────────────────

        WordEntity(id = 40121, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "electronic", transliteration = "[ɪˌlɛkˈtrɑnɪk]", translation = "электронный (стиль)",
            definition = "Made mostly with computers and synths instead of normal instruments.",
            definitionNative = "Сделанный в основном на компьютерах и синтезаторах, а не на обычных инструментах.",
            example = "All he needs for electronic music is a laptop: he owns no real instruments.",
            exampleNative = "Для electronic музыки ему нужен только ноутбук: настоящих инструментов у него нет.",
            pos = "adjective", semanticGroup = "music_l2_styles", fillInBlankExclusions = listOf(40122L, 40123L, 40124L),
            quizConflicts = listOf(40122L, 40124L),
            fillInBlankDistractors = listOf("acoustic", "unplugged", "medieval", "ancient", "silent", "military", "rural", "wooden", "handmade", "historic", "chamber", "brass", "choral", "marching", "bagpipe", "fiddle")),

        WordEntity(id = 40122, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "instrumental", transliteration = "[ˌɪnstrəˈmɛntəl]", translation = "инструментальный (без вокала)",
            definition = "Played on guitars, pianos or violins, with no singing at all.",
            definitionNative = "Такой, где звучат только гитары, скрипки или пианино, но никто не поёт.",
            example = "The instrumental version of the song has no words, only guitar and piano.",
            exampleNative = "В instrumental версии песни нет слов — только гитара и пианино.",
            pos = "adjective", semanticGroup = "music_l2_styles", fillInBlankExclusions = listOf(40121L, 40123L, 40124L),
            fillInBlankDistractors = listOf("vocal", "choral", "operatic", "spoken", "rhyming", "poetic", "translated", "bilingual", "dubbed", "narrated", "printed", "written", "handwritten", "typed", "verbal", "English", "French"),
            quizConflicts = listOf(40121L, 40124L)),

        WordEntity(id = 40123, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "vocal", transliteration = "[ˈvoʊkəl]", translation = "вокальный (с голосом)",
            definition = "Sung by one or more people rather than played on instruments.",
            definitionNative = "Такой, который поют, а не исполняют на скрипках или гитарах.",
            example = "The choir sang a purely vocal piece, without a piano or any other instrument.",
            exampleNative = "Хор спел чисто vocal произведение, без пианино и любых других инструментов.",
            pos = "adjective", semanticGroup = "music_l2_styles", fillInBlankExclusions = listOf(40121L, 40122L, 40124L),
            fillInBlankDistractors = listOf("instrumental", "orchestral", "electronic", "electric", "visual", "digital", "mechanical", "written", "theoretical", "physical", "medical", "financial", "mathematical", "scientific", "decorative", "industrial", "culinary")),

        WordEntity(id = 40124, setId = 401, languagePair = "en-ru", rarity = "RARE",
            original = "ambient", transliteration = "[ˈæmbiənt]", translation = "фоновый (в стиле эмбиент)",
            definition = "Slow and quiet, with soft layers of sound that stay in the background.",
            definitionNative = "Медленный и тихий, с мягкими слоями звука, которые почти не отвлекают.",
            example = "Soft ambient music plays in the spa, so quietly you hardly notice it.",
            exampleNative = "В спа играет мягкая ambient музыка — так тихо, что её почти не замечаешь.",
            pos = "adjective", semanticGroup = "music_l2_styles", fillInBlankExclusions = listOf(40121L, 40122L, 40123L),
            fillInBlankDistractors = listOf("energetic", "upbeat", "aggressive", "deafening", "loud", "noisy", "harsh", "thunderous", "heavy", "military", "frantic", "furious", "angry", "hectic", "rebellious", "powerful", "wild"),
            quizConflicts = listOf(40113L, 40114L, 40115L, 40121L, 40122L)),

        WordEntity(id = 40125, setId = 401, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "ensemble", transliteration = "[ɑnˈsɑmbəl]", translation = "ансамбль (малая группа)",
            definition = "A small group of musicians who play together as one team.",
            definitionNative = "Несколько музыкантов, которые играют вместе как одна команда.",
            example = "Our ensemble of five musicians played without a conductor.",
            exampleNative = "Наш ensemble из пяти музыкантов играл без дирижёра.",
            pos = "noun", semanticGroup = "music_l2_styles",
            fillInBlankDistractors = listOf("audience", "concert", "stage", "instrument", "studio", "rehearsal", "festival", "applause", "microphone", "costume", "poster", "ticket", "review", "interview", "contract", "salary", "portrait", "biography"),
            quizConflicts = listOf(40110L)),
    )
}
