package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 466.
 * Психология: когнитивные искажения и предубеждения (cognitive biases)
 * по работам Канемана/Тверски и поведенческой экономики (L4 / RARE + EPIC).
 *
 * Расширение темы «Психология». Дополняет:
 *   - 28, 35, 36   (L2) — чувства, рост, отношения.
 *   - 45, 52, 53, 54 (L3) — поведение, черты, процессы, риски.
 *   - 64, 71       (L4) — опыт и ценности.
 *   - 81           (L5) — описание ума и характера.
 *   - 215          (L2) — терминология психологии (WordDataEnglishExpanded).
 *   - 334          (L1) — основы (WordDataEnglishPsychologyL1).
 *
 * Подтема — конкретные именованные когнитивные искажения: confirmation bias,
 * anchoring, sunk cost fallacy, dunning-kruger effect, endowment effect и др.
 * Терминология поведенческой экономики и социальной психологии.
 *
 * Пять семантических групп:
 *   psy_bias_judgment — confirmation bias, anchoring, availability heuristic,
 *                       base rate fallacy, gambler's fallacy
 *   psy_bias_memory   — recency bias, hindsight bias, primacy effect,
 *                       peak-end rule, negativity bias
 *   psy_bias_social   — attribution error, self-serving bias, in-group bias,
 *                       out-group homogeneity, false consensus effect
 *   psy_bias_decision — sunk cost fallacy, status quo bias, endowment effect,
 *                       IKEA effect, ostrich effect
 *   psy_bias_self     — dunning-kruger effect, optimism bias, planning fallacy,
 *                       illusory correlation, survivorship bias
 *
 * Исключены из набора кандидатов (уже есть в других сетах):
 *   - halo effect, framing effect, loss aversion — set 287 (ShoppingL5).
 *   - bandwagon-effect, decoy-effect — set 286 (ShoppingL4).
 *
 * Word IDs: 46601..46625 (setId × 100 + position).
 */
object WordDataEnglishPsychologyBiases {

    val sets = listOf(
        WordSetEntity(
            id = 466,
            name = "Психология",
            description = "Когнитивные искажения: ловушки мышления",
            languagePair = "en-ru",
            orderIndex = 466,
            topic = "Психология",
            level = 4,
        ),
    )

    val words = listOf(

        // ── psy_bias_judgment (суждение и оценка вероятности) ─────────────────
        WordEntity(
            id = 46601, original = "confirmation bias", transliteration = "[ˌkɑːnfərˈmeɪʃən ˈbaɪəs]", translation = "склонность к подтверждению",
            definition = "The habit of noticing evidence that backs your view and skipping anything that quietly argues against it.",
            definitionNative = "Привычка замечать факты в поддержку своей позиции и обходить вниманием то, что ей мешает.",
            example = "He reads only articles that agree with him and skips the rest — that's confirmation bias.",
            exampleNative = "Он читает только статьи, которые с ним согласны, а остальные пропускает — это confirmation bias.",
            rarity = "RARE", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_judgment", fillInBlankExclusions = listOf(46602L, 46603L, 46604L, 46605L),
            fillInBlankDistractors = listOf("anchoring", "recency bias", "hindsight bias", "negativity bias", "attribution error", "out-group homogeneity", "optimism bias", "illusory correlation", "survivorship bias", "stage fright", "impostor syndrome", "peer pressure", "reverse psychology", "muscle memory", "culture shock", "burnout", "separation anxiety", "claustrophobia"),
            quizConflicts = listOf(46624L, 46625L, 46603L, 46607L, 46615L, 46620L)),
        WordEntity(
            id = 46602, original = "anchoring", transliteration = "[ˈæŋkərɪŋ]", translation = "якорный эффект",
            definition = "Latching onto the first number or fact you hear and judging everything that follows against it.",
            definitionNative = "Цепляние за первое услышанное число или факт и оценка всего последующего относительно него.",
            example = "The shop showed a £900 sofa first, so £400 seemed cheap — that's anchoring.",
            exampleNative = "В магазине сначала показали диван за 900 фунтов, поэтому 400 показались низкой ценой — это anchoring.",
            rarity = "RARE", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_judgment", fillInBlankExclusions = listOf(46601L, 46603L, 46604L, 46605L, 46613L),
            fillInBlankDistractors = listOf("confirmation bias", "hindsight bias", "negativity bias", "attribution error", "self-serving bias", "in-group bias", "out-group homogeneity", "status quo bias", "optimism bias", "illusory correlation", "survivorship bias", "stage fright", "impostor syndrome", "peer pressure", "muscle memory", "culture shock", "burnout", "separation anxiety"),
            quizConflicts = listOf(46608L, 46606L)),
        WordEntity(
            id = 46603, original = "availability heuristic", transliteration = "[əˌveɪləˈbɪləti hjʊˈrɪstɪk]", translation = "эвристика доступности",
            definition = "Judging how likely a thing is by how easily a vivid example of it pops into your head.",
            definitionNative = "Оценка вероятности события по тому, насколько легко в голове всплывает яркий пример.",
            example = "After one shark film, she thinks attacks happen every day — it's the availability heuristic.",
            exampleNative = "После одного фильма про акул она думает, что нападения случаются каждый день, — это availability heuristic.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_judgment", fillInBlankExclusions = listOf(46601L, 46602L, 46604L, 46605L),
            fillInBlankDistractors = listOf("gambler's fallacy", "false consensus effect", "sunk cost fallacy", "endowment effect", "IKEA effect", "ostrich effect", "Dunning-Kruger effect", "planning fallacy", "placebo effect", "bystander effect", "greenhouse effect", "spotlight effect", "halo effect", "generation gap", "Doppler effect", "midlife crisis"),
            quizConflicts = listOf(46624L, 46625L, 46601L, 46604L, 46606L, 46610L)),
        WordEntity(
            id = 46604, original = "base rate fallacy", transliteration = "[beɪs reɪt ˈfæləsi]", translation = "ошибка базового процента",
            definition = "Trusting a vivid specific case so much that you forget how rare or common the thing actually is.",
            definitionNative = "Доверие яркому частному случаю настолько, что забываешь, насколько вообще редко или часто бывает явление.",
            example = "She heard hooves and guessed zebra, forgetting zebras are rare here — the base rate fallacy.",
            exampleNative = "Услышав стук копыт, она подумала о зебре, хотя зебры здесь редкость, — это base rate fallacy.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_judgment", fillInBlankExclusions = listOf(46601L, 46602L, 46603L, 46605L, 46625L),
            fillInBlankDistractors = listOf("gambler's fallacy", "primacy effect", "peak-end rule", "false consensus effect", "sunk cost fallacy", "endowment effect", "IKEA effect", "ostrich effect", "planning fallacy", "placebo effect", "bystander effect", "greenhouse effect", "spotlight effect", "halo effect", "butterfly effect", "domino effect", "snowball effect", "generation gap"),
            quizConflicts = listOf(46624L, 46625L, 46603L, 46605L)),
        WordEntity(
            id = 46605, original = "gambler's fallacy", transliteration = "[ˈɡæmblərz ˈfæləsi]", translation = "ошибка игрока",
            definition = "Belief that a streak of one outcome makes the opposite outcome more likely on the very next try.",
            definitionNative = "Вера, что после серии одинаковых исходов в следующий раз обязательно выпадет противоположное.",
            example = "After five heads in a row, he was sure tails was due — the gambler's fallacy.",
            exampleNative = "После пяти орлов подряд он был уверен, что теперь должна выпасть решка, — это gambler's fallacy.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_judgment", fillInBlankExclusions = listOf(46601L, 46602L, 46603L, 46604L, 46611L),
            fillInBlankDistractors = listOf("primacy effect", "peak-end rule", "false consensus effect", "sunk cost fallacy", "endowment effect", "IKEA effect", "ostrich effect", "Dunning-Kruger effect", "planning fallacy", "placebo effect", "bystander effect", "greenhouse effect", "spotlight effect", "halo effect", "butterfly effect", "generation gap", "survival instinct", "Doppler effect"),
            quizConflicts = listOf(46624L, 46604L)),

        // ── psy_bias_memory (искажения памяти и впечатления) ──────────────────
        WordEntity(
            id = 46606, original = "recency bias", transliteration = "[ˈriːsənsi ˈbaɪəs]", translation = "эффект недавности",
            definition = "Giving the last thing you saw or heard far more weight than older, equally important facts.",
            definitionNative = "Когда последнее увиденное или услышанное весит больше, чем столь же важное, но более раннее.",
            example = "The boss remembered only December when he judged the whole year — that's recency bias.",
            exampleNative = "Начальник вспомнил только декабрь, когда оценивал весь год, — это recency bias.",
            rarity = "RARE", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_memory", fillInBlankExclusions = listOf(46607L, 46608L, 46609L, 46610L),
            fillInBlankDistractors = listOf("negativity bias", "attribution error", "self-serving bias", "in-group bias", "out-group homogeneity", "status quo bias", "optimism bias", "illusory correlation", "survivorship bias", "stage fright", "impostor syndrome", "peer pressure", "reverse psychology", "muscle memory", "culture shock", "burnout", "separation anxiety", "claustrophobia"),
            quizConflicts = listOf(46608L, 46609L, 46602L, 46603L)),
        WordEntity(
            id = 46607, original = "hindsight bias", transliteration = "[ˈhaɪndsaɪt ˈbaɪəs]", translation = "ретроспективное искажение",
            definition = "The feeling, after the outcome is known, that the result was obvious from the start all along.",
            definitionNative = "Ощущение задним числом, что известный исход был очевиден с самого начала.",
            example = "Only after the match did he say, \"I always knew they'd lose\" — that's hindsight bias.",
            exampleNative = "Только после матча он сказал: «Я всегда знал, что они проиграют», — это hindsight bias.",
            rarity = "RARE", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_memory", fillInBlankExclusions = listOf(46606L, 46608L, 46609L, 46610L),
            fillInBlankDistractors = listOf("anchoring", "recency bias", "attribution error", "in-group bias", "out-group homogeneity", "status quo bias", "optimism bias", "illusory correlation", "survivorship bias", "stage fright", "impostor syndrome", "peer pressure", "reverse psychology", "muscle memory", "culture shock", "burnout", "separation anxiety", "claustrophobia"),
            quizConflicts = listOf(46601L, 46621L)),
        WordEntity(
            id = 46608, original = "primacy effect", transliteration = "[ˈpraɪməsi ɪˈfekt]", translation = "эффект первичности",
            definition = "The pull of the first items in a list or first moments of a meeting, which stick best in memory.",
            definitionNative = "То, что было в начале списка или знакомства, запоминается лучше и влияет сильнее остального.",
            example = "From a long shopping list, he remembered only the first few items — the primacy effect.",
            exampleNative = "Из длинного списка покупок он запомнил только первые несколько пунктов — это primacy effect.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_memory", fillInBlankExclusions = listOf(46606L, 46607L, 46609L, 46610L),
            fillInBlankDistractors = listOf("base rate fallacy", "gambler's fallacy", "false consensus effect", "sunk cost fallacy", "endowment effect", "IKEA effect", "ostrich effect", "Dunning-Kruger effect", "planning fallacy", "placebo effect", "bystander effect", "greenhouse effect", "spotlight effect", "halo effect", "butterfly effect", "domino effect", "snowball effect", "generation gap"),
            quizConflicts = listOf(46609L, 46602L, 46606L)),
        WordEntity(
            id = 46609, original = "peak-end rule", transliteration = "[piːk end ruːl]", translation = "правило пика и конца",
            definition = "We judge an experience by its strongest moment and its finish, not by the average of the whole.",
            definitionNative = "Опыт оценивают по самому яркому моменту и финалу, а не по среднему впечатлению от всех минут.",
            example = "A superb last day made the dull trip seem great — the peak-end rule.",
            exampleNative = "Из-за великолепного последнего дня скучная поездка показалась отличной — это peak-end rule.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_memory", fillInBlankExclusions = listOf(46606L, 46607L, 46608L, 46610L),
            fillInBlankDistractors = listOf("base rate fallacy", "gambler's fallacy", "false consensus effect", "sunk cost fallacy", "endowment effect", "IKEA effect", "ostrich effect", "Dunning-Kruger effect", "planning fallacy", "bystander effect", "greenhouse effect", "spotlight effect", "generation gap", "survival instinct", "Doppler effect", "midlife crisis"),
            quizConflicts = listOf(46608L, 46606L)),
        WordEntity(
            id = 46610, original = "negativity bias", transliteration = "[ˌneɡəˈtɪvəti ˈbaɪəs]", translation = "склонность к негативу",
            definition = "The pull of bad news, harsh words and threats, which stay in the mind longer than equally strong good things.",
            definitionNative = "Тяга к плохим новостям, резким словам и угрозам — они запоминаются глубже равных по силе хороших.",
            example = "Fifty guests praised her cake, but she remembers only the one complaint — that's negativity bias.",
            exampleNative = "Пятьдесят гостей похвалили её торт, но она помнит только одну жалобу — это negativity bias.",
            rarity = "RARE", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_memory", fillInBlankExclusions = listOf(46606L, 46607L, 46608L, 46609L),
            fillInBlankDistractors = listOf("anchoring", "hindsight bias", "attribution error", "self-serving bias", "in-group bias", "out-group homogeneity", "status quo bias", "optimism bias", "illusory correlation", "survivorship bias", "stage fright", "peer pressure", "reverse psychology", "muscle memory", "culture shock", "burnout", "separation anxiety", "claustrophobia"),
            quizConflicts = listOf(46603L)),

        // ── psy_bias_social (социальные искажения и группы) ───────────────────
        WordEntity(
            id = 46611, original = "attribution error", transliteration = "[ˌætrɪˈbjuːʃən ˈerər]", translation = "ошибка атрибуции",
            definition = "Blaming others' bad acts on their character while excusing your own by circumstances around you.",
            definitionNative = "Когда чужой промах объясняют плохим характером человека и не замечают обстоятельств.",
            example = "He calls late colleagues lazy but blames traffic when he is late — classic attribution error.",
            exampleNative = "Опоздавших коллег он называет ленивыми, а когда опаздывает сам, винит пробки — классическая attribution error.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_social", fillInBlankExclusions = listOf(46612L, 46613L, 46614L, 46615L),
            fillInBlankDistractors = listOf("anchoring", "recency bias", "hindsight bias", "negativity bias", "status quo bias", "optimism bias", "illusory correlation", "survivorship bias", "stage fright", "impostor syndrome", "peer pressure", "reverse psychology", "muscle memory", "culture shock", "burnout", "separation anxiety", "claustrophobia", "homesickness"),
            quizConflicts = listOf(46612L, 46613L, 46614L)),
        WordEntity(
            id = 46612, original = "self-serving bias", transliteration = "[self ˈsɜːrvɪŋ ˈbaɪəs]", translation = "искажение в свою пользу",
            definition = "Crediting your wins to your own talent and pinning your losses on bad luck or other people.",
            definitionNative = "Успехи человек объясняет личным талантом, а неудачи — невезением или другими людьми.",
            example = "When he wins, it's talent; when he loses, it's bad luck — that's self-serving bias.",
            exampleNative = "Когда он выигрывает, дело в таланте, а когда проигрывает — в невезении; это self-serving bias.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_social", fillInBlankExclusions = listOf(46611L, 46613L, 46614L, 46615L),
            fillInBlankDistractors = listOf("anchoring", "recency bias", "hindsight bias", "negativity bias", "in-group bias", "out-group homogeneity", "status quo bias", "illusory correlation", "survivorship bias", "stage fright", "impostor syndrome", "peer pressure", "reverse psychology", "muscle memory", "culture shock", "burnout", "separation anxiety", "claustrophobia"),
            quizConflicts = listOf(46621L, 46611L, 46613L, 46622L)),
        WordEntity(
            id = 46613, original = "in-group bias", transliteration = "[ɪn ɡruːp ˈbaɪəs]", translation = "внутригрупповой фаворитизм",
            definition = "The tendency to trust, defend and reward members of your own circle over people from outside it.",
            definitionNative = "Привычка доверять своим, защищать и поощрять их в ущерб посторонним.",
            example = "The coach picks players from his old school over better ones — that's in-group bias.",
            exampleNative = "Тренер берёт игроков из своей старой школы вместо более сильных — это in-group bias.",
            rarity = "RARE", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_social", fillInBlankExclusions = listOf(46611L, 46612L, 46614L, 46615L),
            fillInBlankDistractors = listOf("anchoring", "recency bias", "hindsight bias", "negativity bias", "attribution error", "optimism bias", "illusory correlation", "survivorship bias", "stage fright", "impostor syndrome", "reverse psychology", "muscle memory", "culture shock", "burnout", "separation anxiety", "claustrophobia", "sleep deprivation", "cognitive dissonance"),
            quizConflicts = listOf(46611L, 46612L, 46614L, 46615L)),
        WordEntity(
            id = 46614, original = "out-group homogeneity", transliteration = "[aʊt ɡruːp ˌhoʊmoʊdʒəˈniːəti]", translation = "однородность чужой группы",
            definition = "Feeling that strangers are all alike, while your own circle seems full of very different people.",
            definitionNative = "Ощущение, что «они там все похожи как две капли воды», а среди своих каждый неповторим.",
            example = "Dog owners say cat owners are all alike, but they themselves aren't — that's out-group homogeneity.",
            exampleNative = "Собачники говорят, что кошатники все одинаковые, а сами они — нет; это out-group homogeneity.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_social", fillInBlankExclusions = listOf(46611L, 46612L, 46613L, 46615L),
            fillInBlankDistractors = listOf("anchoring", "recency bias", "hindsight bias", "status quo bias", "optimism bias", "illusory correlation", "survivorship bias", "stage fright", "impostor syndrome", "peer pressure", "reverse psychology", "muscle memory", "culture shock", "burnout", "separation anxiety", "claustrophobia", "homesickness", "sleep deprivation"),
            quizConflicts = listOf(46611L, 46613L)),
        WordEntity(
            id = 46615, original = "false consensus effect", transliteration = "[fɔːls kənˈsensəs ɪˈfekt]", translation = "эффект ложного согласия",
            definition = "Overestimating how many people share your tastes, opinions and choices simply because they feel normal to you.",
            definitionNative = "Человек думает, что его вкусы и взгляды разделяет куда больше людей, чем на самом деле, ведь ему они кажутся обычными.",
            example = "He loves jazz, so he assumes all his colleagues do too — the false consensus effect.",
            exampleNative = "Он любит джаз и поэтому считает, что все его коллеги тоже его любят, — это false consensus effect.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_social", fillInBlankExclusions = listOf(46611L, 46612L, 46613L, 46614L),
            fillInBlankDistractors = listOf("base rate fallacy", "gambler's fallacy", "primacy effect", "peak-end rule", "sunk cost fallacy", "endowment effect", "IKEA effect", "ostrich effect", "Dunning-Kruger effect", "planning fallacy", "placebo effect", "bystander effect", "greenhouse effect", "spotlight effect", "butterfly effect", "domino effect", "snowball effect", "generation gap"),
            quizConflicts = listOf(46601L, 46613L)),

        // ── psy_bias_decision (искажения принятия решений) ────────────────────
        WordEntity(
            id = 46616, original = "sunk cost fallacy", transliteration = "[sʌŋk kɒst ˈfæləsi]", translation = "ошибка невозвратных затрат",
            definition = "Sticking with a losing project because of money or time already spent, not because the future looks good.",
            definitionNative = "Продолжение провального проекта из-за уже вложенных денег или времени, а не из-за будущей выгоды.",
            example = "The film is awful, but she stays because she paid — the sunk cost fallacy.",
            exampleNative = "Фильм ужасный, но она остаётся, потому что заплатила, — это sunk cost fallacy.",
            rarity = "RARE", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_decision", fillInBlankExclusions = listOf(46604L, 46605L, 46617L, 46618L, 46619L, 46620L, 46625L),
            fillInBlankDistractors = listOf("availability heuristic", "base rate fallacy", "gambler's fallacy", "primacy effect", "peak-end rule", "false consensus effect", "ostrich effect", "Dunning-Kruger effect", "planning fallacy", "placebo effect", "bystander effect", "greenhouse effect", "spotlight effect", "halo effect", "butterfly effect", "domino effect", "snowball effect", "generation gap"),
            quizConflicts = listOf(46617L, 46618L, 46619L, 46623L)),
        WordEntity(
            id = 46617, original = "status quo bias", transliteration = "[ˈsteɪtəs kwoʊ ˈbaɪəs]", translation = "склонность к сохранению статус-кво",
            definition = "Preferring whatever is already in place, even when a clearly better option is sitting right there.",
            definitionNative = "Предпочтение того, что уже есть, даже когда рядом лежит явно лучший вариант.",
            example = "He keeps his old phone plan, though it's dearer and worse — that's status quo bias.",
            exampleNative = "Он не меняет старый телефонный тариф, хотя тот дороже и хуже, — это status quo bias.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_decision", fillInBlankExclusions = listOf(46616L, 46618L, 46619L, 46620L),
            fillInBlankDistractors = listOf("recency bias", "hindsight bias", "negativity bias", "attribution error", "self-serving bias", "in-group bias", "out-group homogeneity", "illusory correlation", "survivorship bias", "stage fright", "impostor syndrome", "peer pressure", "reverse psychology", "culture shock", "burnout", "separation anxiety", "claustrophobia", "homesickness"),
            quizConflicts = listOf(46616L, 46618L, 46620L)),
        WordEntity(
            id = 46618, original = "endowment effect", transliteration = "[ɪnˈdaʊmənt ɪˈfekt]", translation = "эффект владения",
            definition = "Valuing something more once you own it than you would pay to buy the very same thing in a shop.",
            definitionNative = "Завышение цены вещи только потому, что она уже твоя: за такую же в магазине столько бы не отдал.",
            example = "He wants £50 for his mug but offers £5 for its twin — the endowment effect.",
            exampleNative = "Он просит за свою кружку 50 фунтов, а за такую же предлагает 5 — это endowment effect.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_decision", fillInBlankExclusions = listOf(46616L, 46617L, 46619L, 46620L),
            fillInBlankDistractors = listOf("availability heuristic", "base rate fallacy", "gambler's fallacy", "primacy effect", "peak-end rule", "false consensus effect", "Dunning-Kruger effect", "planning fallacy", "placebo effect", "bystander effect", "greenhouse effect", "spotlight effect", "halo effect", "butterfly effect", "domino effect", "snowball effect", "generation gap", "survival instinct"),
            quizConflicts = listOf(46616L, 46617L, 46619L)),
        WordEntity(
            id = 46619, original = "IKEA effect", transliteration = "[aɪˈkiːə ɪˈfekt]", translation = "эффект ИКЕА",
            definition = "Placing extra value on furniture, code or food you made yourself, just because of the work you put in.",
            definitionNative = "Завышение ценности мебели, кода или блюда, сделанных своими руками, из-за вложенного труда.",
            example = "His homemade shelf wobbles, but he loves it more than any other — the IKEA effect.",
            exampleNative = "Его самодельная полка шатается, но он любит её больше любой другой — это IKEA effect.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_decision", fillInBlankExclusions = listOf(46616L, 46617L, 46618L, 46620L),
            fillInBlankDistractors = listOf("availability heuristic", "base rate fallacy", "gambler's fallacy", "primacy effect", "peak-end rule", "false consensus effect", "ostrich effect", "planning fallacy", "placebo effect", "bystander effect", "greenhouse effect", "spotlight effect", "butterfly effect", "domino effect", "snowball effect", "generation gap", "survival instinct", "Doppler effect"),
            quizConflicts = listOf(46616L, 46618L)),
        WordEntity(
            id = 46620, original = "ostrich effect", transliteration = "[ˈɑːstrɪtʃ ɪˈfekt]", translation = "эффект страуса",
            definition = "Ducking news you sense will be bad — unread medical letters, untouched bank statements, ignored alerts.",
            definitionNative = "Уход от информации, которая, по предчувствию, окажется плохой: непрочитанные письма врача, неоткрытые выписки из банка.",
            example = "He suspects his bank balance is bad, so he never checks it — the ostrich effect.",
            exampleNative = "Он подозревает, что на счёте всё плохо, и поэтому никогда его не проверяет — это ostrich effect.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_decision", fillInBlankExclusions = listOf(46616L, 46617L, 46618L, 46619L),
            fillInBlankDistractors = listOf("availability heuristic", "base rate fallacy", "gambler's fallacy", "primacy effect", "peak-end rule", "false consensus effect", "sunk cost fallacy", "endowment effect", "IKEA effect", "Dunning-Kruger effect", "planning fallacy", "placebo effect", "bystander effect", "greenhouse effect", "spotlight effect", "halo effect", "butterfly effect", "domino effect"),
            quizConflicts = listOf(46601L, 46617L, 46622L)),

        // ── psy_bias_self (искажения самооценки и прогнозов) ──────────────────
        WordEntity(
            id = 46621, original = "Dunning-Kruger effect", transliteration = "[ˈdʌnɪŋ ˈkruːɡər ɪˈfekt]", translation = "эффект Даннинга — Крюгера",
            definition = "Beginners feel like experts because they lack the knowledge to see how much they actually do not know.",
            definitionNative = "Новички ощущают себя экспертами, потому что им не хватает знаний, чтобы увидеть, чего они не знают.",
            example = "After one chess lesson, I felt like a grandmaster — the Dunning-Kruger effect got me too.",
            exampleNative = "После одного урока шахмат я почувствовал себя гроссмейстером — Dunning-Kruger effect подвёл и меня.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_self", fillInBlankExclusions = listOf(46622L, 46623L, 46624L, 46625L),
            fillInBlankDistractors = listOf("availability heuristic", "base rate fallacy", "gambler's fallacy", "false consensus effect", "sunk cost fallacy", "endowment effect", "IKEA effect", "ostrich effect", "planning fallacy", "bystander effect", "greenhouse effect", "spotlight effect", "butterfly effect", "domino effect", "snowball effect", "generation gap", "survival instinct", "Doppler effect"),
            quizConflicts = listOf(46607L, 46612L, 46622L, 46623L)),
        WordEntity(
            id = 46622, original = "optimism bias", transliteration = "[ˈɑːptəmɪzəm ˈbaɪəs]", translation = "оптимистическое искажение",
            definition = "Belief that bad outcomes — crashes, divorces, illnesses — happen to other people, not personally to you.",
            definitionNative = "Уверенность, что плохое — аварии, разводы, болезни — случается с другими, а не лично с тобой.",
            example = "He thinks theft happens only to others and never locks his bike — that's optimism bias.",
            exampleNative = "Он думает, что кражи случаются только с другими, и никогда не пристёгивает велосипед — это optimism bias.",
            rarity = "RARE", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_self", fillInBlankExclusions = listOf(46621L, 46623L, 46624L, 46625L),
            fillInBlankDistractors = listOf("anchoring", "recency bias", "hindsight bias", "negativity bias", "attribution error", "status quo bias", "illusory correlation", "stage fright", "impostor syndrome", "peer pressure", "reverse psychology", "muscle memory", "culture shock", "burnout", "separation anxiety", "claustrophobia", "homesickness", "sleep deprivation"),
            quizConflicts = listOf(46621L, 46612L, 46620L, 46623L)),
        WordEntity(
            id = 46623, original = "planning fallacy", transliteration = "[ˈplænɪŋ ˈfæləsi]", translation = "ошибка планирования",
            definition = "Underestimating how long a task will take, even when past tasks of the same kind always ran longer.",
            definitionNative = "Занижение оценки времени на задачу, даже если прошлые такие же задачи всегда растягивались.",
            example = "Each essay takes a week, yet she always allows one day — the planning fallacy.",
            exampleNative = "Каждое эссе занимает неделю, но она всегда отводит на него один день — это planning fallacy.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_self", fillInBlankExclusions = listOf(46621L, 46622L, 46624L, 46625L),
            fillInBlankDistractors = listOf("gambler's fallacy", "primacy effect", "peak-end rule", "false consensus effect", "sunk cost fallacy", "endowment effect", "IKEA effect", "ostrich effect", "placebo effect", "bystander effect", "greenhouse effect", "spotlight effect", "halo effect", "butterfly effect", "domino effect", "snowball effect", "generation gap", "survival instinct"),
            quizConflicts = listOf(46616L, 46621L, 46622L)),
        WordEntity(
            id = 46624, original = "illusory correlation", transliteration = "[ɪˈluːsəri ˌkɔːrəˈleɪʃən]", translation = "иллюзорная корреляция",
            definition = "Seeing a tie between two things that just happen to occur together, when no real link is there at all.",
            definitionNative = "Когда между двумя явлениями видят связь только потому, что они совпали, хотя на деле её нет.",
            example = "He wore green socks for two wins and now calls them lucky — that's illusory correlation.",
            exampleNative = "Он был в зелёных носках во время двух побед и теперь называет их счастливыми — это illusory correlation.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_self", fillInBlankExclusions = listOf(46621L, 46622L, 46623L, 46625L),
            fillInBlankDistractors = listOf("anchoring", "hindsight bias", "negativity bias", "self-serving bias", "in-group bias", "out-group homogeneity", "status quo bias", "stage fright", "impostor syndrome", "peer pressure", "reverse psychology", "muscle memory", "culture shock", "burnout", "separation anxiety", "claustrophobia", "homesickness", "sleep deprivation"),
            quizConflicts = listOf(46601L, 46603L, 46604L, 46605L)),
        WordEntity(
            id = 46625, original = "survivorship bias", transliteration = "[sərˈvaɪvərʃɪp ˈbaɪəs]", translation = "ошибка выжившего",
            definition = "Drawing lessons only from the winners you can see, while the silent losers quietly skew every conclusion.",
            definitionNative = "Выводы делают только по победителям, которые на виду, а о тех, кто проиграл и забыт, не вспоминают.",
            example = "People copy famous singers but forget the many who tried and failed — that's survivorship bias.",
            exampleNative = "Люди подражают знаменитым певцам, но забывают о многих, кто пытался и не смог, — это survivorship bias.",
            rarity = "EPIC", setId = 466, languagePair = "en-ru", pos = "noun",
            semanticGroup = "psy_bias_self", fillInBlankExclusions = listOf(46604L, 46616L, 46621L, 46622L, 46623L, 46624L),
            fillInBlankDistractors = listOf("anchoring", "hindsight bias", "negativity bias", "attribution error", "self-serving bias", "in-group bias", "out-group homogeneity", "status quo bias", "stage fright", "impostor syndrome", "reverse psychology", "muscle memory", "culture shock", "burnout", "separation anxiety", "claustrophobia", "homesickness", "sleep deprivation"),
            quizConflicts = listOf(46601L, 46603L, 46604L)),
    )
}
