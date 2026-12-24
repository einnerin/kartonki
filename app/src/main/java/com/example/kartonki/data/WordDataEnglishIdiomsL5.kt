package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Идиомы и устойчивые выражения (L5, LEGENDARY+EPIC).
 *
 * Set 409: «Идиомы и устойчивые выражения» — носительский / литературный
 *          уровень. Финальный сет темы (после L1 = 405, L2 = 406,
 *          L3 = 407, L4 = 408). Здесь — латинские крылатые выражения,
 *          вошедшие в английский высокий регистр (carpe diem, sine qua non,
 *          quid pro quo и т.д.), литературные классические идиомы
 *          (gild the lily, hoist by your own petard — Шекспир, the die
 *          is cast — Цезарь), пословицы (birds of a feather, a stitch in
 *          time saves nine), отсылки к классическому миру (sword of
 *          Damocles, achilles' heel, gordian knot, pyrrhic victory) и
 *          формулы классического регистра (ad hominem, ipso facto,
 *          modus operandi). Эти выражения встречаются в качественной
 *          прозе, юридическом и академическом дискурсе и эрудированной
 *          речи — их понимание = метка C2.
 *
 * Распределение редкости: 17 LEGENDARY (C2) + 8 EPIC (C1).
 * Это два смежных уровня — правило разброса соблюдено. COMMON-слов
 * в идиомах не бывает по определению (см. комментарий к L1).
 *
 * Дублей с L1-L3 нет — все 25 фраз новые. Cross-topic пересечения:
 *   - "ad hominem" уже есть в set 87 (Философия / logic_fallacies)
 *   - "ipso facto" уже есть в set 298 (Право / law_latin_formulas_evidence)
 * Это разные темы — по политике дублей (см. feedback_duplicate_words_policy)
 * допустимо.
 *
 * SemanticGroups (5 × 5):
 *   idioms_l5_latin_archaic       — carpe diem, sine qua non, ad nauseam,
 *                                   mea culpa, status quo
 *   idioms_l5_literary_archaic    — gild the lily, hoist by your own
 *                                   petard, the die is cast, the proof
 *                                   is in the pudding, a man of straw
 *   idioms_l5_proverbial          — birds of a feather flock together,
 *                                   a stitch in time saves nine, fortune
 *                                   favors the bold, every cloud has a
 *                                   silver lining, where there's smoke
 *                                   there's fire
 *   idioms_l5_advanced_idiomatic  — pyrrhic victory, throw down the
 *                                   gauntlet, sword of Damocles,
 *                                   achilles' heel, gordian knot
 *   idioms_l5_classical_register  — quid pro quo, ad hominem, vox populi,
 *                                   ipso facto, modus operandi
 *
 * Word IDs: setId × 100 + position (40901..40925).
 *
 * Все слова — pos = "phrase". fillInBlankExclusions пустые — заполнятся
 * через FILL_IN_BLANK pipeline централизованно после wave.
 */
object WordDataEnglishIdiomsL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 409,
            languagePair = "en-ru",
            orderIndex = 409,
            name = "Идиомы и устойчивые выражения",
            description = "Латинские, литературные и пословичные идиомы высокого регистра",
            topic = "Идиомы и устойчивые выражения",
            level = 5,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 409 — Идиомы: носительский уровень (L5, LEGENDARY+EPIC)      ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── idioms_l5_latin_archaic (5) ───────────────────────────────────

        WordEntity(id = 40901, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "carpe diem", transliteration = "[ˈkɑrpeɪ ˈdiɛm]", translation = "лови момент / живи настоящим",
            definition = "A call to seize the present moment and not to delay enjoying life.",
            definitionNative = "Призыв радоваться сегодняшнему дню и не откладывать удовольствия на потом.",
            example = "My gran's motto is carpe diem, so she never puts off a trip or a party.",
            exampleNative = "Девиз моей бабушки — carpe diem, поэтому она никогда не откладывает поездки и праздники.",
            pos = "phrase", semanticGroup = "idioms_l5_latin_archaic",  fillInBlankExclusions = listOf(40902L, 40903L, 40904L, 40905L, 40913L),
            fillInBlankDistractors = listOf("caveat emptor", "mea culpa", "status quo", "persona non grata", "habeas corpus", "quid pro quo", "terra firma", "alter ego", "rigor mortis", "let sleeping dogs lie", "silence is golden", "honesty is the best policy", "practice makes perfect", "too many cooks spoil the broth", "no news is good news", "beggars can't be choosers", "walls have ears", "curiosity killed the cat"),
            quizConflicts = listOf(40912L, 40913L)),

        WordEntity(id = 40902, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sine qua non", transliteration = "[ˌsɪneɪ kwɑ ˈnoʊn]", translation = "обязательное условие",
            definition = "An essential condition without which something cannot exist or succeed.",
            definitionNative = "То, без чего ничего не получится и не будет работать.",
            example = "Without trust, no marriage can last: it's the sine qua non of a happy home.",
            exampleNative = "Без доверия не выживет ни один брак: это sine qua non счастливой семьи.",
            pos = "phrase", semanticGroup = "idioms_l5_latin_archaic",  fillInBlankExclusions = listOf(40901L, 40903L, 40904L, 40905L),
            quizConflicts = listOf(40920L),
            fillInBlankDistractors = listOf("status quo", "magnum opus", "persona non grata", "alter ego", "post-mortem", "terra firma", "curriculum vitae", "vox populi", "last straw", "tip of the iceberg", "lion's share", "sword of Damocles", "black sheep", "swan song", "short straw", "wild goose chase", "red herring")),

        WordEntity(id = 40903, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ad nauseam", transliteration = "[æd ˈnɔziəm]", translation = "до тошноты / без конца",
            definition = "So often or for so long that everyone finds it annoying.",
            definitionNative = "Так часто и долго, что это уже всех раздражает.",
            example = "He told us the same joke ad nauseam until nobody could bear it.",
            exampleNative = "Он рассказывал нам одну и ту же шутку ad nauseam, пока она всем не опротивела.",
            pos = "phrase", semanticGroup = "idioms_l5_latin_archaic",  fillInBlankExclusions = listOf(40901L, 40902L, 40904L, 40905L),
            fillInBlankDistractors = listOf("in absentia", "pro bono", "per capita", "in vitro", "post mortem", "ex officio", "per annum", "in loco parentis", "once in a blue moon", "by the skin of his teeth", "in the nick of time", "behind closed doors", "on a shoestring", "under lock and key", "out of pocket", "on the dot", "at the eleventh hour", "by word of mouth")),

        WordEntity(id = 40904, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "mea culpa", transliteration = "[ˌmeɪə ˈkʊlpə]", translation = "моя вина / признание своей вины",
            definition = "A formal admission that one is personally responsible for a mistake.",
            definitionNative = "Когда человек открыто берёт на себя ответственность за ошибку.",
            example = "The newspaper printed a mea culpa, apologising for yesterday's mistake.",
            exampleNative = "Газета напечатала mea culpa, извинившись за вчерашнюю ошибку.",
            pos = "phrase", semanticGroup = "idioms_l5_latin_archaic",  fillInBlankExclusions = listOf(40901L, 40902L, 40903L, 40905L),
            quizConflicts = listOf(40907L),
            fillInBlankDistractors = listOf("status quo", "quid pro quo", "modus operandi", "sine qua non", "persona non grata", "magnum opus", "curriculum vitae", "weather forecast", "job advert", "travel guide", "birthday greeting", "rave review", "red herring", "swan song", "wild goose chase")),

        WordEntity(id = 40905, setId = 409, languagePair = "en-ru", rarity = "EPIC",
            original = "status quo", transliteration = "[ˈsteɪtəs kwoʊ]", translation = "существующее положение дел / статус-кво",
            definition = "The way things are now, especially in society or politics.",
            definitionNative = "То, как всё устроено сейчас, пока никто ничего не поменял.",
            example = "Some people fear change and want to keep the status quo.",
            exampleNative = "Некоторые люди боятся перемен и хотят сохранить status quo.",
            pos = "phrase", semanticGroup = "idioms_l5_latin_archaic",  fillInBlankExclusions = listOf(40901L, 40902L, 40903L, 40904L, 40925L),
            quizConflicts = listOf(40925L),
            fillInBlankDistractors = listOf("vox populi", "sine qua non", "magnum opus", "curriculum vitae", "alter ego", "mea culpa", "persona non grata", "short straw", "last straw", "wild goose chase", "black sheep", "tip of the iceberg", "sword of Damocles", "devil's advocate", "cold shoulder", "red herring", "swan song")),

        // ── idioms_l5_literary_archaic (5) ────────────────────────────────

        WordEntity(id = 40906, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gild the lily", transliteration = "[ɡɪld ðə ˈlɪli]", translation = "украшать и без того красивое",
            definition = "To add unnecessary decoration to something already beautiful or fine.",
            definitionNative = "Добавлять лишнее туда, где всё уже идеально, и только портить.",
            example = "The cake is already beautiful, so don't gild the lily with more icing.",
            exampleNative = "Торт и так красивый, поэтому не надо gild the lily, добавляя ещё глазури.",
            pos = "phrase", semanticGroup = "idioms_l5_literary_archaic",  fillInBlankExclusions = listOf(40907L, 40908L, 40909L, 40910L),
            fillInBlankDistractors = listOf("count your chickens", "sit on the fence", "kick the bucket", "pass the buck", "break the ice", "spill the beans", "cook the books", "jump the gun", "call it a day", "cut corners", "tie the knot", "bury the hatchet", "miss the boat", "turn a blind eye", "toe the line", "burn the midnight oil")),

        WordEntity(id = 40907, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hoist by your own petard", transliteration = "[hɔɪst baɪ jər oʊn pəˈtɑrd]", translation = "попавшийся в собственную ловушку",
            definition = "Harmed by the very plan or device with which you intended to harm others.",
            definitionNative = "Пострадавший от того самого плана, которым хотел навредить другим.",
            example = "Set a trap for others, and you may be hoist by your own petard.",
            exampleNative = "Поставишь ловушку другим — и сам можешь оказаться hoist by your own petard.",
            pos = "phrase", semanticGroup = "idioms_l5_literary_archaic",  fillInBlankExclusions = listOf(40906L, 40908L, 40909L, 40910L),
            quizConflicts = listOf(40904L, 40916L, 40918L),
            fillInBlankDistractors = listOf("dressed to the nines", "tickled pink", "given the green light", "snowed under with work", "made to measure", "welcomed with open arms", "bored to tears", "spoilt for choice", "green with envy", "over the moon", "head and shoulders above the rest", "worth your weight in gold", "saved by the bell", "the apple of their eye", "as right as rain", "in seventh heaven", "born with a silver spoon in your mouth")),

        WordEntity(id = 40908, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "the die is cast", transliteration = "[ðə daɪ ɪz kæst]", translation = "жребий брошен",
            definition = "An irreversible decision has been made and events must now run their course.",
            definitionNative = "Решение принято, отменить его нельзя — остаётся ждать, что будет.",
            example = "We've sold our house and can't go back now — the die is cast.",
            exampleNative = "Мы продали дом, и назад пути уже нет — the die is cast.",
            pos = "phrase", semanticGroup = "idioms_l5_literary_archaic",  fillInBlankExclusions = listOf(40906L, 40907L, 40909L, 40910L, 40913L),
            fillInBlankDistractors = listOf("blood is thicker than water", "silence is golden", "the early bird catches the worm", "too many cooks spoil the broth", "many hands make light work", "money doesn't grow on trees", "walls have ears", "practice makes perfect", "great minds think alike", "two heads are better than one", "like father, like son", "the coast is clear", "the pen is mightier than the sword", "love is blind", "familiarity breeds contempt", "ignorance is bliss", "still waters run deep", "curiosity killed the cat"),
            quizConflicts = listOf(40913L, 40917L)),

        WordEntity(id = 40909, setId = 409, languagePair = "en-ru", rarity = "EPIC",
            original = "the proof is in the pudding", transliteration = "[ðə pruf ɪz ɪn ðə ˈpʊdɪŋ]", translation = "всё проверяется на практике",
            definition = "The real value or quality of something can only be judged by trying it.",
            definitionNative = "Судить о качестве можно, только когда попробуешь сам.",
            example = "The builder promises miracles, but the proof is in the pudding: let's see his work first.",
            exampleNative = "Строитель обещает чудеса, но the proof is in the pudding: давай сначала посмотрим на его работу.",
            pos = "phrase", semanticGroup = "idioms_l5_literary_archaic",  fillInBlankExclusions = listOf(40906L, 40907L, 40908L, 40910L),
            fillInBlankDistractors = listOf("blood is thicker than water", "silence is golden", "the early bird catches the worm", "too many cooks spoil the broth", "many hands make light work", "home is where the heart is", "money doesn't grow on trees", "walls have ears", "love is blind", "two heads are better than one", "great minds think alike", "absence makes the heart grow fonder", "let sleeping dogs lie", "every dog has its day", "still waters run deep", "laughter is the best medicine", "out of sight, out of mind", "the more the merrier"),
            quizConflicts = listOf(40915L)),

        WordEntity(id = 40910, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "a man of straw", transliteration = "[ə mæn əv strɔ]", translation = "пустое место / человек-пустышка",
            definition = "Someone who seems strong or important but is really weak and has no influence.",
            definitionNative = "Тот, кто кажется сильным и важным, но на деле ничего не решает.",
            example = "He looks powerful but has no real strength — he's just a man of straw.",
            exampleNative = "С виду он могущественный, но настоящей силы у него нет — он просто a man of straw.",
            pos = "phrase", semanticGroup = "idioms_l5_literary_archaic",  fillInBlankExclusions = listOf(40906L, 40907L, 40908L, 40909L),
            quizConflicts = listOf(40919L),
            fillInBlankDistractors = listOf("a man of his word", "a jack of all trades", "a chip off the old block", "a night owl", "an early bird", "a tough cookie", "a safe pair of hands", "a rising star", "a knight in shining armour", "a self-made man", "a dab hand", "a man of many talents", "a creature of habit", "a busy bee", "a morning person")),

        // ── idioms_l5_proverbial (5) ──────────────────────────────────────

        WordEntity(id = 40911, setId = 409, languagePair = "en-ru", rarity = "EPIC",
            original = "birds of a feather flock together", transliteration = "[bɜrdz əv ə ˈfɛðər flɑk təˈɡɛðər]", translation = "рыбак рыбака видит издалека",
            definition = "People who are alike tend to become friends and keep each other company.",
            definitionNative = "Люди с похожими вкусами и характерами легко находят друг друга.",
            example = "Of course two chess fans became friends — birds of a feather flock together.",
            exampleNative = "Конечно, два любителя шахмат подружились — birds of a feather flock together.",
            pos = "phrase", semanticGroup = "idioms_l5_proverbial",  fillInBlankExclusions = listOf(40912L, 40913L, 40914L, 40915L),
            fillInBlankDistractors = listOf("a stitch in time saves nine", "still waters run deep", "practice makes perfect", "silence is golden", "too many cooks spoil the broth", "the early bird catches the worm", "time is money", "actions speak louder than words", "all that glitters is not gold", "where there's smoke there's fire", "no news is good news", "better late than never", "ignorance is bliss", "money doesn't grow on trees", "every dog has its day", "curiosity killed the cat", "old habits die hard", "walls have ears")),

        WordEntity(id = 40912, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "a stitch in time saves nine", transliteration = "[ə stɪʧ ɪn taɪm seɪvz naɪn]", translation = "лучше сделать вовремя, чем потом переделывать",
            definition = "A small action taken early can prevent much bigger problems later.",
            definitionNative = "Небольшое усилие сейчас спасает от больших хлопот в будущем.",
            example = "Fix that tiny leak before it floods the kitchen — a stitch in time saves nine.",
            exampleNative = "Почини эту крошечную протечку, пока она не затопила кухню, — a stitch in time saves nine.",
            pos = "phrase", semanticGroup = "idioms_l5_proverbial",  fillInBlankExclusions = listOf(40901L, 40911L, 40913L, 40914L, 40915L),
            fillInBlankDistractors = listOf("blood is thicker than water", "silence is golden", "the early bird catches the worm", "too many cooks spoil the broth", "many hands make light work", "home is where the heart is", "walls have ears", "every dog has its day", "love is blind", "great minds think alike", "absence makes the heart grow fonder", "no news is good news", "ignorance is bliss", "beauty is in the eye of the beholder", "birds of a feather flock together", "the pen is mightier than the sword", "laughter is the best medicine"),
            quizConflicts = listOf(40913L, 40901L)),

        WordEntity(id = 40913, setId = 409, languagePair = "en-ru", rarity = "EPIC",
            original = "fortune favours the bold", transliteration = "[ˈfɔrʧən ˈfeɪvərz ðə boʊld]", translation = "удача любит смелых",
            definition = "People who take risks are more likely to achieve great success.",
            definitionNative = "Кто не боится рисковать, тот чаще добивается большого успеха.",
            example = "Take the risk and enter the contest — fortune favours the bold!",
            exampleNative = "Рискни и прими участие в конкурсе — fortune favours the bold!",
            pos = "phrase", semanticGroup = "idioms_l5_proverbial",  fillInBlankExclusions = listOf(40901L, 40908L, 40911L, 40912L, 40914L, 40915L),
            quizConflicts = listOf(40912L, 40917L, 40908L, 40901L),
            fillInBlankDistractors = listOf("blood is thicker than water", "silence is golden", "too many cooks spoil the broth", "many hands make light work", "home is where the heart is", "money doesn't grow on trees", "walls have ears", "let sleeping dogs lie", "no news is good news", "curiosity killed the cat", "ignorance is bliss", "beggars can't be choosers", "where there's smoke there's fire", "old habits die hard", "like father, like son", "absence makes the heart grow fonder", "familiarity breeds contempt")),

        WordEntity(id = 40914, setId = 409, languagePair = "en-ru", rarity = "EPIC",
            original = "every cloud has a silver lining", transliteration = "[ˈɛvri klaʊd hæz ə ˈsɪlvər ˈlaɪnɪŋ]", translation = "нет худа без добра",
            definition = "Even a sad or difficult situation brings something good with it.",
            definitionNative = "Даже в неприятной ситуации можно найти что-то хорошее.",
            example = "She missed her train but met her future husband — every cloud has a silver lining.",
            exampleNative = "Она опоздала на поезд, но встретила будущего мужа — every cloud has a silver lining.",
            pos = "phrase", semanticGroup = "idioms_l5_proverbial",  fillInBlankExclusions = listOf(40911L, 40912L, 40913L, 40915L),
            fillInBlankDistractors = listOf("practice makes perfect", "too many cooks spoil the broth", "money doesn't grow on trees", "silence is golden", "the early bird catches the worm", "old habits die hard", "walls have ears", "time is money", "many hands make light work", "a stitch in time saves nine", "let sleeping dogs lie", "beggars can't be choosers", "the pen is mightier than the sword", "curiosity killed the cat", "where there's smoke there's fire", "familiarity breeds contempt", "honesty is the best policy", "still waters run deep"),
            quizConflicts = listOf(40916L)),

        WordEntity(id = 40915, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "where there's smoke there's fire", transliteration = "[wɛr ðɛrz smoʊk ðɛrz ˈfaɪər]", translation = "нет дыма без огня",
            definition = "If people keep repeating a rumour, it is probably at least partly true.",
            definitionNative = "Если о чём-то ходят слухи, в них, вероятно, есть доля правды.",
            example = "He denies the rumours of theft, but where there's smoke there's fire.",
            exampleNative = "Он отрицает слухи о краже, но where there's smoke there's fire.",
            pos = "phrase", semanticGroup = "idioms_l5_proverbial",  fillInBlankExclusions = listOf(40911L, 40912L, 40913L, 40914L),
            fillInBlankDistractors = listOf("practice makes perfect", "two heads are better than one", "laughter is the best medicine", "the early bird catches the worm", "many hands make light work", "too many cooks spoil the broth", "every cloud has a silver lining", "home is where the heart is", "time flies", "beauty is in the eye of the beholder", "a stitch in time saves nine", "better late than never", "an apple a day keeps the doctor away", "the more the merrier", "money doesn't grow on trees", "absence makes the heart grow fonder", "great minds think alike", "variety is the spice of life"),
            quizConflicts = listOf(40922L, 40923L, 40909L)),

        // ── idioms_l5_advanced_idiomatic (5) ──────────────────────────────

        WordEntity(id = 40916, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Pyrrhic victory", transliteration = "[ˈpɪrɪk ˈvɪktəri]", translation = "пиррова победа",
            definition = "A success that is gained at such great cost that it is hardly worth it.",
            definitionNative = "Успех, который обошёлся так дорого, что больше похож на поражение.",
            example = "We won the case, but the legal fees ruined us — it was a Pyrrhic victory.",
            exampleNative = "Мы выиграли дело, но судебные расходы нас разорили — это была Pyrrhic victory.",
            pos = "phrase", semanticGroup = "idioms_l5_advanced_idiomatic",  fillInBlankExclusions = listOf(40917L, 40918L, 40920L),
            quizConflicts = listOf(40914L, 40907L),
            fillInBlankDistractors = listOf("Dutch auction", "Swiss watch", "Turkish delight", "Christmas miracle", "Hollywood ending", "Midas touch", "Freudian slip", "Mexican wave", "Scotch egg", "Persian carpet", "Good Samaritan", "French window", "Christmas present", "Halloween costume", "Bunsen burner", "Panama hat")),

        WordEntity(id = 40917, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "throw down the gauntlet", transliteration = "[θroʊ daʊn ðə ˈɡɔntlət]", translation = "бросить вызов",
            definition = "To openly challenge someone to a fight, contest or argument.",
            definitionNative = "Открыто позвать соперника на бой, состязание или спор.",
            example = "The young chess player wants to throw down the gauntlet and challenge the champion.",
            exampleNative = "Молодой шахматист хочет throw down the gauntlet и сразиться с чемпионом.",
            pos = "phrase", semanticGroup = "idioms_l5_advanced_idiomatic",  fillInBlankExclusions = listOf(40916L, 40918L, 40919L, 40920L),
            fillInBlankDistractors = listOf("sit on the fence", "call it a day", "turn a blind eye", "bury the hatchet", "pass the buck", "throw in the towel", "beat about the bush", "keep a low profile", "let sleeping dogs lie", "kick the bucket", "cook the books", "miss the boat", "cut corners", "hit the sack", "rest on his laurels", "cry over spilt milk", "get cold feet", "tighten his belt"),
            quizConflicts = listOf(40913L, 40908L)),

        WordEntity(id = 40918, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sword of Damocles", transliteration = "[sɔrd əv ˈdæməkliz]", translation = "дамоклов меч",
            definition = "A constant threat that could bring disaster at any moment.",
            definitionNative = "Постоянная угроза, из-за которой человек всё время ждёт беды.",
            example = "The threat of losing his job hung over him like a sword of Damocles.",
            exampleNative = "Угроза потерять работу висела над ним, как sword of Damocles.",
            pos = "phrase", semanticGroup = "idioms_l5_advanced_idiomatic",  fillInBlankExclusions = listOf(40916L, 40917L, 40920L),
            fillInBlankDistractors = listOf("bed of roses", "piece of cake", "breath of fresh air", "golden opportunity", "red herring", "feather in his cap", "walk in the park", "shot in the arm", "drop in the ocean", "knight in shining armour", "level playing field", "clean slate", "pot of gold", "wild goose chase", "white lie", "jack of all trades", "blessing in disguise", "rule of thumb"),
            quizConflicts = listOf(40920L, 40907L, 40919L)),

        WordEntity(id = 40919, setId = 409, languagePair = "en-ru", rarity = "EPIC",
            original = "Achilles' heel", transliteration = "[əˈkɪliz hil]", translation = "ахиллесова пята / уязвимое место",
            definition = "A small but serious weakness in an otherwise strong person or system.",
            definitionNative = "Единственная слабость того, кто во всём остальном силён.",
            example = "He's a strong tennis player, but his weak serve is his Achilles' heel.",
            exampleNative = "Он сильный теннисист, но слабая подача — его Achilles' heel.",
            pos = "phrase", semanticGroup = "idioms_l5_advanced_idiomatic",  fillInBlankExclusions = listOf(40916L, 40917L, 40918L, 40920L),
            quizConflicts = listOf(40910L, 40918L),
            fillInBlankDistractors = listOf("Midas touch", "Hollywood ending", "Oscar speech", "Christmas present", "Oxford accent", "Persian cat", "Swiss watch", "Olympic medal", "Nobel Prize", "Facebook page", "Wikipedia page", "London flat", "Spanish teacher", "Halloween costume", "Christian name", "Turkish barber")),

        WordEntity(id = 40920, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Gordian knot", transliteration = "[ˈɡɔrdiən nɑt]", translation = "гордиев узел",
            definition = "An extremely difficult problem that is solved only by a bold, unexpected action.",
            definitionNative = "Настолько запутанная проблема, что решить её можно лишь смелым шагом.",
            example = "The family quarrel was a Gordian knot that no lawyer could untangle.",
            exampleNative = "Семейная ссора была как Gordian knot, который не мог распутать ни один юрист.",
            pos = "phrase", semanticGroup = "idioms_l5_advanced_idiomatic",  fillInBlankExclusions = listOf(40916L, 40917L, 40918L, 40919L),
            quizConflicts = listOf(40918L, 40902L),
            fillInBlankDistractors = listOf("Hollywood ending", "Midas touch", "Christmas present", "Freudian slip", "Swiss watch", "Turkish delight", "Mexican wave", "Good Samaritan", "Nobel Prize", "Dutch auction", "Scotch egg", "Halloween costume", "French window", "Bunsen burner", "Panama hat", "Caesar salad")),

        // ── idioms_l5_classical_register (5) ──────────────────────────────

        WordEntity(id = 40921, setId = 409, languagePair = "en-ru", rarity = "EPIC",
            original = "quid pro quo", transliteration = "[ˌkwɪd proʊ ˈkwoʊ]", translation = "услуга за услугу",
            definition = "A favour or advantage given in return for something of similar value.",
            definitionNative = "Когда что-то дают в обмен на равноценное: ты мне, я тебе.",
            example = "He'll fix my car if I teach his son — it's a simple quid pro quo.",
            exampleNative = "Он починит мне машину, если я буду учить его сына, — простое quid pro quo.",
            pos = "phrase", semanticGroup = "idioms_l5_classical_register",  fillInBlankExclusions = listOf(40923L, 40925L),
            fillInBlankDistractors = listOf("status quo", "curriculum vitae", "persona non grata", "magnum opus", "alter ego", "post-mortem", "case of mistaken identity", "wild goose chase", "red herring", "white lie", "sweet tooth", "storm in a teacup", "false alarm", "swan song", "poker face", "gut feeling", "slip of the tongue", "night owl"),
            quizConflicts = listOf(40922L)),

        WordEntity(id = 40922, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cui bono", transliteration = "[kuˈi ˈboʊnoʊ]", translation = "кому это выгодно?",
            definition = "A question about who gains from an event and so may be responsible for it.",
            definitionNative = "Вопрос, который помогает найти виновника: кто получил пользу от случившегося.",
            example = "Detectives often ask cui bono: who gained from the old man's death?",
            exampleNative = "Детективы часто спрашивают cui bono: кто выиграл от смерти старика?",
            pos = "phrase", semanticGroup = "idioms_l5_classical_register",
            fillInBlankDistractors = listOf("quid pro quo", "mea culpa", "carpe diem", "modus operandi", "persona non grata", "habeas corpus", "alter ego", "status quo", "caveat emptor", "magnum opus", "vox populi", "terra firma", "rigor mortis", "sine qua non", "curriculum vitae", "compos mentis", "tabula rasa", "alma mater"),
            quizConflicts = listOf(40921L, 40915L)),

        WordEntity(id = 40923, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "vox populi", transliteration = "[ˌvɑks ˈpɑpjəlaɪ]", translation = "глас народа",
            definition = "The opinion or voice of ordinary people, especially as a force in politics.",
            definitionNative = "То, что думают и говорят обычные люди, а не власть и не эксперты.",
            example = "Reporters stopped shoppers in the street to hear the vox populi.",
            exampleNative = "Репортёры останавливали покупателей на улице, чтобы услышать vox populi.",
            pos = "phrase", semanticGroup = "idioms_l5_classical_register",  fillInBlankExclusions = listOf(40921L, 40922L, 40924L, 40925L),
            fillInBlankDistractors = listOf("status quo", "modus operandi", "sine qua non", "magnum opus", "curriculum vitae", "alter ego", "quid pro quo", "terra firma", "persona non grata", "post-mortem", "red tape", "lion's share", "wild goose chase", "tip of the iceberg", "black sheep", "short straw", "rule of thumb", "nest egg"),
            quizConflicts = listOf(40915L)),

        WordEntity(id = 40924, setId = 409, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "in absentia", transliteration = "[ɪn æbˈsɛnʃə]", translation = "заочно",
            definition = "Without the person being there, for example at a trial or a ceremony.",
            definitionNative = "Без личного присутствия человека — например, на суде или церемонии.",
            example = "The thief had fled abroad, so the court sentenced him in absentia.",
            exampleNative = "Вор сбежал за границу, поэтому суд вынес ему приговор in absentia.",
            pos = "phrase", semanticGroup = "idioms_l5_classical_register",
            fillInBlankDistractors = listOf("ad nauseam", "pro bono", "per capita", "in vitro", "per annum", "in utero", "in the nick of time", "on a shoestring", "by word of mouth", "on the dot", "out of pocket", "by the skin of his teeth", "tooth and nail", "around the clock", "once in a blue moon", "to his heart's content", "from cover to cover", "for donkey's years")),

        WordEntity(id = 40925, setId = 409, languagePair = "en-ru", rarity = "EPIC",
            original = "modus operandi", transliteration = "[ˈmoʊdəs ˌɑpəˈrændi]", translation = "образ действий / почерк",
            definition = "A characteristic way in which a person or group habitually performs tasks.",
            definitionNative = "Привычный способ, которым человек каждый раз делает своё дело.",
            example = "The burglar always enters through the roof: that's his modus operandi.",
            exampleNative = "Этот взломщик всегда проникает через крышу: таков его modus operandi.",
            pos = "phrase", semanticGroup = "idioms_l5_classical_register",  fillInBlankExclusions = listOf(40905L, 40921L, 40922L, 40923L, 40924L),
            fillInBlankDistractors = listOf("alter ego", "magnum opus", "curriculum vitae", "swan song", "better half", "next of kin", "nest egg", "guinea pig", "poker face", "family tree", "partner in crime", "sweet tooth", "golden handshake", "mea culpa", "second wind", "lucky number", "birth certificate", "right-hand man"),
            quizConflicts = listOf(40905L)),
    )
}
