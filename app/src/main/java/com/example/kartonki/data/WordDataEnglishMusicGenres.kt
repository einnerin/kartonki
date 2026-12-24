package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Музыка (расширение темы, level 2-3, UNCOMMON+RARE).
 *
 * Set 457: «Музыка» — жанры и направления.
 *          25 жанров и поджанров мировой музыки уровня A2-B2: джаз и блюз
 *          (jazz, bebop, ragtime, fusion, rhythm and blues), рок и метал
 *          (grunge, hard rock, punk rock, heavy metal, death metal),
 *          электроника (techno, dubstep, drum and bass, trip-hop, synthwave),
 *          поп и R&B (K-pop, J-pop, R&B, funk, dream pop), мировая музыка
 *          (salsa, reggae, ska, samba, tango). Это шестой сет темы «Музыка»
 *          поверх L1-L5 (set 400-404), фокус не на теории/индустрии/
 *          инструментах, а именно на названиях стилей и жанров.
 *
 * Все 25 слов проверены grep'ом по `original = "..."` против
 * WordDataEnglish*.kt — пересечений нет. Часто встречающиеся жанры из
 * базовых сетов уже заняты и НЕ повторяются: hip-hop, rap, blues, folk,
 * disco (set 400 MusicL1); electronic, ambient (set 401 MusicL2);
 * bossa nova, bluegrass, gospel, prog rock, shoegaze (set 402 MusicL3);
 * flamenco, klezmer, gamelan, raga, qawwali (set 403 MusicL4); gagaku,
 * mbira, qanun, didgeridoo, throat singing (set 404 MusicL5); opera (set
 * 23 Искусство), baroque (set 239 Искусство, art context). Омонимы
 * country/house/garage/swing/metal/soul/drill заняты в других тематиках
 * (страны, дома, инструменты, душа), а не как музыкальные жанры — здесь
 * берём именно жанры, которых нет в базе.
 *
 * Распределение редкости: 17 UNCOMMON + 8 RARE — два смежных уровня
 * (A2-B1 + B2). Никаких COMMON/EPIC/LEGENDARY.
 *
 * SemanticGroups (5 × 5):
 *   music_genres_jazz_blues  — jazz, bebop, ragtime, fusion, rhythm and blues
 *   music_genres_rock_metal  — grunge, hard rock, punk rock, heavy metal, death metal
 *   music_genres_electronic  — techno, dubstep, drum and bass, trip-hop, synthwave
 *   music_genres_pop_rnb     — K-pop, J-pop, R&B, funk, dream pop
 *   music_genres_world       — salsa, reggae, ska, samba, tango
 *
 * Word IDs: setId × 100 + position (45701..45725).
 *
 * fillInBlankExclusions / isFillInBlankSafe — НЕ задаются здесь (defaults
 * в WordEntity). FILL_IN_BLANK pipeline инжектит их централизованно
 * после написания сета (известный баг: если выставить заранее, pipeline
 * пропустит запись).
 */
object WordDataEnglishMusicGenres {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 457,
            languagePair = "en-ru",
            orderIndex = 457,
            name = "Музыка",
            description = "Музыкальные жанры и направления",
            topic = "Музыка",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 457 — Музыка: жанры и направления (level 2-3, UNCOMMON+RARE) ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── music_genres_jazz_blues (5) ───────────────────────────────────

        WordEntity(id = 45701, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "jazz", transliteration = "[ʤæz]", translation = "джаз",
            definition = "An American style with swung rhythms and lots of room for solo improvisation.",
            definitionNative = "Американский стиль с качающимся ритмом и большим простором для сольных импровизаций.",
            example = "New Orleans is known as the birthplace of jazz.",
            exampleNative = "Новый Орлеан известен как родина jazz.",
            pos = "noun", semanticGroup = "music_genres_jazz_blues", fillInBlankExclusions = listOf(45702L, 45703L, 45704L, 45705L),
            fillInBlankDistractors = listOf("reggae", "samba", "tango", "salsa", "techno", "grunge", "punk rock", "heavy metal", "dubstep", "synthwave", "ska", "trip-hop", "opera", "flamenco", "disco", "bossa nova", "polka"),
            quizConflicts = listOf(45702L, 45703L, 45704L, 45705L, 45719L)),

        WordEntity(id = 45702, setId = 457, languagePair = "en-ru", rarity = "RARE",
            original = "bebop", transliteration = "[ˈbiˌbɑp]", translation = "бибоп",
            definition = "A fast, complex jazz style from the forties built on rapid solos and tricky chords.",
            definitionNative = "Быстрый, сложный джазовый стиль сороковых, построенный на быстрых соло и непростых аккордах.",
            example = "The fast, complex jazz that Charlie Parker played in the 1940s is called bebop.",
            exampleNative = "Быстрый, сложный джаз, который Чарли Паркер играл в 1940-х, называют bebop.",
            pos = "noun", semanticGroup = "music_genres_jazz_blues", fillInBlankExclusions = listOf(45703L, 45704L, 45705L),
            fillInBlankDistractors = listOf("ragtime", "grunge", "reggae", "ska", "techno", "dubstep", "trip-hop", "punk rock", "heavy metal", "synthwave", "samba", "tango", "disco", "flamenco", "opera", "country music", "polka"),
            quizConflicts = listOf(45704L, 45701L, 45703L)),

        WordEntity(id = 45703, setId = 457, languagePair = "en-ru", rarity = "RARE",
            original = "ragtime", transliteration = "[ˈræɡˌtaɪm]", translation = "рэгтайм",
            definition = "An early piano style with a hopping left hand and a syncopated right hand.",
            definitionNative = "Раннее фортепианное направление с подпрыгивающей левой рукой и синкопированной правой.",
            example = "Scott Joplin's lively piano pieces from around 1900 are classic ragtime.",
            exampleNative = "Бодрые фортепианные пьесы Скотта Джоплина, написанные около 1900 года, — это классический ragtime.",
            pos = "noun", semanticGroup = "music_genres_jazz_blues", fillInBlankExclusions = listOf(45701L, 45702L, 45704L, 45705L),
            fillInBlankDistractors = listOf("bebop", "reggae", "ska", "funk", "grunge", "techno", "dubstep", "trip-hop", "synthwave", "punk rock", "hard rock", "samba", "salsa", "flamenco", "disco", "hip-hop", "bossa nova"),
            quizConflicts = listOf(45701L, 45702L)),

        WordEntity(id = 45704, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "fusion", transliteration = "[ˈfjuʒən]", translation = "фьюжн",
            definition = "A mix of jazz with rock and electric sounds that grew big in the seventies.",
            definitionNative = "Смесь джаза с роком и электрическим звучанием, расцветшая в семидесятых.",
            example = "The mix of jazz and electric rock from the 1970s is called fusion.",
            exampleNative = "Смесь джаза и электрического рока 1970-х называют fusion.",
            pos = "noun", semanticGroup = "music_genres_jazz_blues", fillInBlankExclusions = listOf(45701L, 45702L, 45703L, 45705L),
            fillInBlankDistractors = listOf("ragtime", "bebop", "grunge", "techno", "dubstep", "trip-hop", "synthwave", "death metal", "reggae", "ska", "samba", "tango", "opera", "flamenco", "gospel", "polka", "country music"),
            quizConflicts = listOf(45701L, 45702L, 45719L)),

        WordEntity(id = 45705, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "rhythm and blues", transliteration = "[ˈrɪðəm ən bluz]", translation = "ритм-н-блюз",
            definition = "A Black American style from the forties with a strong beat and soulful singing.",
            definitionNative = "Музыка афроамериканцев сороковых годов, где сильный бит сочетается с душевным вокалом.",
            example = "Rock and roll grew out of gospel, country and the rhythm and blues of the 1940s.",
            exampleNative = "Рок-н-ролл вырос из госпела, кантри и rhythm and blues 1940-х.",
            pos = "noun", semanticGroup = "music_genres_jazz_blues", fillInBlankExclusions = listOf(45701L, 45702L, 45703L, 45704L),
            fillInBlankDistractors = listOf("drum and bass", "punk rock", "hard rock", "heavy metal", "death metal", "grunge", "techno", "dubstep", "trip-hop", "synthwave", "dream pop", "reggae", "ska", "disco", "hip-hop", "bossa nova", "tango"),
            quizConflicts = listOf(45701L, 45718L, 45719L)),

        // ── music_genres_rock_metal (5) ───────────────────────────────────

        WordEntity(id = 45706, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "grunge", transliteration = "[ɡrʌnʤ]", translation = "гранж",
            definition = "A dirty Seattle rock style of the early nineties — loud guitars and gloomy lyrics.",
            definitionNative = "Грязный сиэтлский рок-стиль начала девяностых — громкие гитары и мрачные тексты.",
            example = "Seattle became famous in the early 1990s as the home of grunge.",
            exampleNative = "Сиэтл прославился в начале 1990-х как родина grunge.",
            pos = "noun", semanticGroup = "music_genres_rock_metal", fillInBlankExclusions = listOf(45707L, 45708L, 45709L, 45710L),
            fillInBlankDistractors = listOf("heavy metal", "jazz", "ragtime", "bebop", "techno", "dubstep", "trip-hop", "synthwave", "funk", "reggae", "ska", "salsa", "samba", "tango", "disco", "country music", "flamenco"),
            quizConflicts = listOf(45707L, 45708L, 45709L, 45710L)),

        WordEntity(id = 45707, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "hard rock", transliteration = "[hɑrd rɑk]", translation = "хард-рок",
            definition = "A loud guitar-driven style with thick power chords and forceful drumming.",
            definitionNative = "Громкое гитарное направление с плотными квинт-аккордами и напористой барабанной партией.",
            example = "Loud electric guitars and heavy drums are the sound of hard rock.",
            exampleNative = "Громкие электрогитары и мощные барабаны — вот как звучит hard rock.",
            pos = "noun", semanticGroup = "music_genres_rock_metal", fillInBlankExclusions = listOf(45706L, 45708L, 45709L, 45710L),
            fillInBlankDistractors = listOf("dream pop", "trip-hop", "ragtime", "bebop", "jazz", "reggae", "salsa", "samba", "tango", "synthwave", "folk music", "bossa nova", "opera", "gospel", "choral music", "chamber music", "classical music"),
            quizConflicts = listOf(45706L, 45708L, 45709L, 45710L)),

        WordEntity(id = 45708, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "punk rock", transliteration = "[pʌŋk rɑk]", translation = "панк-рок",
            definition = "A fast, raw style with short angry songs and a clear anti-system attitude.",
            definitionNative = "Быстрое, сырое направление с короткими злыми песнями и явной антисистемной позицией.",
            example = "Spiky mohawks, safety pins and short angry songs are all part of punk rock.",
            exampleNative = "Торчащие ирокезы, булавки и короткие злые песни — всё это часть punk rock.",
            pos = "noun", semanticGroup = "music_genres_rock_metal", fillInBlankExclusions = listOf(45706L, 45707L, 45709L, 45710L),
            fillInBlankDistractors = listOf("dream pop", "reggae", "jazz", "funk", "ragtime", "bebop", "techno", "trip-hop", "salsa", "samba", "tango", "disco", "country music", "folk music", "opera", "gospel", "bossa nova"),
            quizConflicts = listOf(45706L, 45707L, 45709L, 45710L)),

        WordEntity(id = 45709, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "heavy metal", transliteration = "[ˈhɛvi ˈmɛtəl]", translation = "хеви-метал",
            definition = "A loud guitar style with thunderous drums and high powerful vocals.",
            definitionNative = "Громкое гитарное направление с грохочущими барабанами и высоким мощным вокалом.",
            example = "Black leather jackets, long hair and thunderous guitars mean one thing: heavy metal.",
            exampleNative = "Чёрные кожаные куртки, длинные волосы и грохочущие гитары означают одно: heavy metal.",
            pos = "noun", semanticGroup = "music_genres_rock_metal", fillInBlankExclusions = listOf(45706L, 45707L, 45708L, 45710L),
            fillInBlankDistractors = listOf("dream pop", "trip-hop", "jazz", "bebop", "ragtime", "reggae", "ska", "salsa", "samba", "tango", "techno", "dubstep", "disco", "folk music", "bossa nova", "gospel", "chamber music"),
            quizConflicts = listOf(45706L, 45707L, 45708L, 45710L)),

        WordEntity(id = 45710, setId = 457, languagePair = "en-ru", rarity = "RARE",
            original = "death metal", transliteration = "[dɛθ ˈmɛtəl]", translation = "дэт-метал",
            definition = "An extreme rock style with growled vocals and very fast brutal drumming.",
            definitionNative = "Экстремальный стиль тяжёлого рока с рычащим вокалом и очень быстрыми жёсткими барабанами.",
            example = "Deep growling instead of singing is typical of death metal.",
            exampleNative = "Низкое рычание вместо пения характерно для death metal.",
            pos = "noun", semanticGroup = "music_genres_rock_metal", fillInBlankExclusions = listOf(45706L, 45707L, 45708L, 45709L),
            fillInBlankDistractors = listOf("dream pop", "synthwave", "trip-hop", "reggae", "ska", "funk", "bebop", "ragtime", "salsa", "samba", "tango", "disco", "country music", "folk music", "opera", "gospel", "bossa nova"),
            quizConflicts = listOf(45706L, 45707L, 45708L, 45709L)),

        // ── music_genres_electronic (5) ───────────────────────────────────

        WordEntity(id = 45711, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "techno", transliteration = "[ˈtɛknoʊ]", translation = "техно",
            definition = "A fast electronic dance style built on repeating beats and machine sounds.",
            definitionNative = "Быстрое электронное танцевальное направление на повторяющихся битах и машинных звуках.",
            example = "The electronic dance music born in Detroit in the 1980s is called techno.",
            exampleNative = "Электронную танцевальную музыку, которая родилась в Детройте в 1980-х, называют techno.",
            pos = "noun", semanticGroup = "music_genres_electronic", fillInBlankExclusions = listOf(45712L, 45713L, 45714L, 45715L),
            quizConflicts = listOf(45712L, 45713L, 45715L),
            fillInBlankDistractors = listOf("grunge", "punk rock", "bebop", "ragtime", "reggae", "ska", "salsa", "samba", "tango", "jazz", "flamenco", "bossa nova", "country music", "gospel", "polka", "opera", "heavy metal")),

        WordEntity(id = 45712, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "dubstep", transliteration = "[ˈdʌbˌstɛp]", translation = "дабстеп",
            definition = "A British electronic style with slow heavy beats and very deep wobbling bass.",
            definitionNative = "Британское электронное направление с медленными тяжёлыми битами и очень глубоким качающимся басом.",
            example = "London clubs of the early 2000s gave the world the wobbling bass of dubstep.",
            exampleNative = "Лондонские клубы начала 2000-х подарили миру качающийся бас dubstep.",
            pos = "noun", semanticGroup = "music_genres_electronic", fillInBlankExclusions = listOf(45711L, 45713L, 45714L, 45715L),
            fillInBlankDistractors = listOf("synthwave", "dream pop", "grunge", "bebop", "ragtime", "reggae", "ska", "salsa", "samba", "tango", "jazz", "disco", "flamenco", "bossa nova", "hard rock", "country music", "gospel"),
            quizConflicts = listOf(45713L, 45714L, 45715L, 45711L)),

        WordEntity(id = 45713, setId = 457, languagePair = "en-ru", rarity = "RARE",
            original = "drum and bass", transliteration = "[drʌm ən beɪs]", translation = "драм-н-бейс",
            definition = "A British dance style with very fast broken beats and deep, heavy low notes.",
            definitionNative = "Британское танцевальное направление с очень быстрыми ломаными битами и тяжёлыми низкими нотами.",
            example = "The 1990s British rave music with very fast broken beats is called drum and bass.",
            exampleNative = "Британскую рейв-музыку 1990-х с очень быстрыми ломаными битами называют drum and bass.",
            pos = "noun", semanticGroup = "music_genres_electronic", fillInBlankExclusions = listOf(45711L, 45712L, 45714L, 45715L),
            fillInBlankDistractors = listOf("rhythm and blues", "synthwave", "dream pop", "death metal", "grunge", "punk rock", "bebop", "ragtime", "reggae", "ska", "salsa", "samba", "funk", "disco", "bossa nova", "country music", "gospel"),
            quizConflicts = listOf(45712L, 45714L, 45711L)),

        WordEntity(id = 45714, setId = 457, languagePair = "en-ru", rarity = "RARE",
            original = "trip-hop", transliteration = "[ˈtrɪpˌhɑp]", translation = "трип-хоп",
            definition = "A slow moody Bristol style that blends relaxed drum beats with dreamy electronic sounds.",
            definitionNative = "Медленное задумчивое направление из Бристоля: неспешные биты и мечтательный электронный звук.",
            example = "The slow, moody electronic music of 1990s Bristol is known as trip-hop.",
            exampleNative = "Медленную, мрачноватую электронную музыку Бристоля 1990-х называют trip-hop.",
            pos = "noun", semanticGroup = "music_genres_electronic", fillInBlankExclusions = listOf(45711L, 45712L, 45713L, 45715L),
            fillInBlankDistractors = listOf("techno", "synthwave", "death metal", "punk rock", "grunge", "bebop", "ragtime", "reggae", "ska", "salsa", "samba", "tango", "funk", "disco", "country music", "flamenco", "hard rock"),
            quizConflicts = listOf(45712L, 45713L, 45715L, 45718L, 45720L)),

        WordEntity(id = 45715, setId = 457, languagePair = "en-ru", rarity = "RARE",
            original = "synthwave", transliteration = "[ˈsɪnθˌweɪv]", translation = "синтвейв",
            definition = "A modern electronic style that copies the bright keyboard sound of eighties film scores.",
            definitionNative = "Современное электронное направление, которое копирует яркий клавишный звук из киномузыки восьмидесятых.",
            example = "Modern electronic music that copies the sound of 1980s films is called synthwave.",
            exampleNative = "Современную электронную музыку, которая копирует звучание фильмов 1980-х, называют synthwave.",
            pos = "noun", semanticGroup = "music_genres_electronic", fillInBlankExclusions = listOf(45711L, 45712L, 45713L, 45714L),
            fillInBlankDistractors = listOf("dubstep", "trip-hop", "drum and bass", "grunge", "death metal", "punk rock", "bebop", "ragtime", "reggae", "ska", "salsa", "samba", "tango", "jazz", "gospel", "country music", "flamenco"),
            quizConflicts = listOf(45712L, 45714L, 45711L)),

        // ── music_genres_pop_rnb (5) ──────────────────────────────────────

        WordEntity(id = 45716, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "K-pop", transliteration = "[ˈkeɪˌpɑp]", translation = "кей-поп",
            definition = "Polished dance songs from Seoul with tight choreography, bright videos and global fan armies.",
            definitionNative = "Отточенные танцевальные песни из Сеула: чёткая хореография, яркие клипы и армии фанатов по всему миру.",
            example = "Boy bands and girl groups from Seoul made K-pop famous around the world.",
            exampleNative = "Бой-бенды и гёрл-группы из Сеула прославили K-pop на весь мир.",
            pos = "noun", semanticGroup = "music_genres_pop_rnb", fillInBlankExclusions = listOf(45717L, 45718L, 45719L, 45720L),
            fillInBlankDistractors = listOf("J-pop", "Britpop", "Afrobeat", "Dixieland jazz", "Celtic music", "Delta blues", "reggae", "ska", "salsa", "samba", "tango", "techno", "grunge", "death metal", "bebop", "flamenco", "opera"),
            quizConflicts = listOf(45717L)),

        WordEntity(id = 45717, setId = 457, languagePair = "en-ru", rarity = "RARE",
            original = "J-pop", transliteration = "[ˈʤeɪˌpɑp]", translation = "джей-поп",
            definition = "Japanese chart music with bright melodies and a strong link to anime themes.",
            definitionNative = "Японская эстрадная музыка с яркими мелодиями и крепкой связью с темами аниме.",
            example = "Bright Japanese songs, often heard in anime, are known as J-pop.",
            exampleNative = "Яркие японские песни, которые часто звучат в аниме, называют J-pop.",
            pos = "noun", semanticGroup = "music_genres_pop_rnb", fillInBlankExclusions = listOf(45716L, 45718L, 45719L, 45720L),
            fillInBlankDistractors = listOf("K-pop", "Britpop", "Afrobeat", "Dixieland jazz", "Celtic music", "Delta blues", "reggae", "ska", "salsa", "samba", "tango", "grunge", "death metal", "bebop", "ragtime", "flamenco", "gospel"),
            quizConflicts = listOf(45716L)),

        WordEntity(id = 45718, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "R&B", transliteration = "[ˌɑr ən ˈbi]", translation = "ар-эн-би",
            definition = "A modern Black American style with smooth singing over slow groovy electronic beats.",
            definitionNative = "Современная музыка афроамериканцев с мягким вокалом поверх медленных грувовых электронных битов.",
            example = "Smooth, soulful singing over slow modern beats is typical of R&B.",
            exampleNative = "Мягкое, душевное пение поверх медленных современных битов характерно для R&B.",
            pos = "noun", semanticGroup = "music_genres_pop_rnb", fillInBlankExclusions = listOf(45716L, 45717L, 45719L, 45720L),
            fillInBlankDistractors = listOf("Britpop", "Celtic music", "Dixieland jazz", "Irish folk music", "techno", "punk rock", "hard rock", "heavy metal", "death metal", "grunge", "ska", "ragtime", "bebop", "drum and bass", "samba", "polka", "flamenco"),
            quizConflicts = listOf(45705L, 45714L, 45719L)),

        WordEntity(id = 45719, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "funk", transliteration = "[fʌŋk]", translation = "фанк",
            definition = "A Black American style built on a heavy danceable groove and a tight bass line.",
            definitionNative = "Афроамериканский стиль на тяжёлом танцевальном груве и плотной басовой партии.",
            example = "James Brown made people dance to the tight bass and heavy groove of funk.",
            exampleNative = "Джеймс Браун заставлял людей танцевать под плотный бас и тяжёлый грув funk.",
            pos = "noun", semanticGroup = "music_genres_pop_rnb", fillInBlankExclusions = listOf(45716L, 45717L, 45718L, 45720L),
            fillInBlankDistractors = listOf("techno", "dubstep", "trip-hop", "synthwave", "grunge", "death metal", "dream pop", "ragtime", "bebop", "reggae", "ska", "salsa", "samba", "tango", "flamenco", "bossa nova", "country music"),
            quizConflicts = listOf(45704L, 45705L, 45701L, 45718L)),

        WordEntity(id = 45720, setId = 457, languagePair = "en-ru", rarity = "RARE",
            original = "dream pop", transliteration = "[drim pɑp]", translation = "дрим-поп",
            definition = "A soft style with hazy guitars and breathy vocals that seem to float in the air.",
            definitionNative = "Мягкая музыка с туманными гитарами и пением с придыханием, которое будто парит в воздухе.",
            example = "Soft, whispery vocals float over hazy guitars in dream pop.",
            exampleNative = "В dream pop мягкий, шепчущий вокал парит над туманными гитарами.",
            pos = "noun", semanticGroup = "music_genres_pop_rnb", fillInBlankExclusions = listOf(45716L, 45717L, 45718L, 45719L),
            fillInBlankDistractors = listOf("death metal", "heavy metal", "hard rock", "punk rock", "techno", "dubstep", "drum and bass", "ragtime", "bebop", "ska", "salsa", "samba", "funk", "hip-hop", "disco", "polka", "opera"),
            quizConflicts = listOf(45714L)),

        // ── music_genres_world (5) ────────────────────────────────────────

        WordEntity(id = 45721, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "salsa", transliteration = "[ˈsɑlsə]", translation = "сальса",
            definition = "A lively Latin dance style with New York roots, built on Cuban rhythms and brass.",
            definitionNative = "Живая латиноамериканская музыка для танцев: кубинские ритмы, духовые и корни в Нью-Йорке.",
            example = "Latin musicians in 1970s New York turned Cuban dance rhythms into salsa.",
            exampleNative = "Латиноамериканские музыканты в Нью-Йорке 1970-х превратили кубинские танцевальные ритмы в salsa.",
            pos = "noun", semanticGroup = "music_genres_world", fillInBlankExclusions = listOf(45722L, 45723L, 45724L, 45725L),
            fillInBlankDistractors = listOf("samba", "tango", "flamenco", "bossa nova", "reggae", "ska", "techno", "dubstep", "trip-hop", "synthwave", "grunge", "heavy metal", "ragtime", "bebop", "polka", "country music", "opera"),
            quizConflicts = listOf(45724L, 45725L)),

        WordEntity(id = 45722, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "reggae", transliteration = "[ˈrɛɡeɪ]", translation = "регги",
            definition = "A Jamaican style with a laid-back offbeat rhythm and warm tropical guitar sound.",
            definitionNative = "Ямайское направление с расслабленным офф-битом и тёплым тропическим звучанием гитары.",
            example = "Bob Marley made Jamaican reggae famous all over the world.",
            exampleNative = "Боб Марли прославил ямайское reggae на весь мир.",
            pos = "noun", semanticGroup = "music_genres_world", fillInBlankExclusions = listOf(45721L, 45723L, 45724L, 45725L),
            fillInBlankDistractors = listOf("salsa", "samba", "tango", "flamenco", "bossa nova", "techno", "trip-hop", "synthwave", "grunge", "punk rock", "heavy metal", "ragtime", "bebop", "opera", "polka", "country music", "disco"),
            quizConflicts = listOf(45723L)),

        WordEntity(id = 45723, setId = 457, languagePair = "en-ru", rarity = "RARE",
            original = "ska", transliteration = "[skɑ]", translation = "ска",
            definition = "A fast Jamaican style from the sixties with brass stabs and a jumpy upbeat guitar.",
            definitionNative = "Быстрый ямайский стиль шестидесятых с отрывистыми духовыми и подпрыгивающей гитарой.",
            example = "Before reggae, people in Jamaica danced to quick, jumpy music called ska.",
            exampleNative = "До регги люди на Ямайке танцевали под быструю, прыгучую музыку под названием ska.",
            pos = "noun", semanticGroup = "music_genres_world", fillInBlankExclusions = listOf(45721L, 45722L, 45724L, 45725L),
            fillInBlankDistractors = listOf("salsa", "samba", "tango", "flamenco", "bossa nova", "techno", "dubstep", "trip-hop", "synthwave", "grunge", "punk rock", "death metal", "ragtime", "bebop", "polka", "disco", "hip-hop"),
            quizConflicts = listOf(45722L)),

        WordEntity(id = 45724, setId = 457, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "samba", transliteration = "[ˈsɑmbə]", translation = "самба",
            definition = "A Brazilian dance style with fast percussion and the carnival of Rio at its heart.",
            definitionNative = "Бразильская танцевальная музыка с быстрой перкуссией — главный звук карнавала в Рио.",
            example = "Drummers and dancers fill Rio's carnival with the sound of samba.",
            exampleNative = "Барабанщики и танцоры наполняют карнавал в Рио звуками samba.",
            pos = "noun", semanticGroup = "music_genres_world", fillInBlankExclusions = listOf(45721L, 45722L, 45723L, 45725L),
            fillInBlankDistractors = listOf("tango", "flamenco", "reggae", "ska", "techno", "dubstep", "trip-hop", "synthwave", "grunge", "punk rock", "heavy metal", "ragtime", "bebop", "polka", "country music", "opera", "gospel"),
            quizConflicts = listOf(45721L, 45725L)),

        WordEntity(id = 45725, setId = 457, languagePair = "en-ru", rarity = "RARE",
            original = "tango", transliteration = "[ˈtæŋɡoʊ]", translation = "танго",
            definition = "An Argentine style for couples to dance to, with sad melodies and very dramatic stops.",
            definitionNative = "Аргентинская музыка для танца в паре, с грустными мелодиями и резкими, эффектными паузами.",
            example = "Couples in Buenos Aires dance close together to the sad music of tango.",
            exampleNative = "Пары в Буэнос-Айресе танцуют, тесно прижавшись друг к другу, под грустную музыку tango.",
            pos = "noun", semanticGroup = "music_genres_world", fillInBlankExclusions = listOf(45721L, 45722L, 45723L, 45724L),
            fillInBlankDistractors = listOf("samba", "salsa", "flamenco", "reggae", "ska", "funk", "techno", "dubstep", "trip-hop", "grunge", "punk rock", "heavy metal", "ragtime", "bebop", "polka", "disco", "country music"),
            quizConflicts = listOf(45721L, 45724L)),
    )
}
