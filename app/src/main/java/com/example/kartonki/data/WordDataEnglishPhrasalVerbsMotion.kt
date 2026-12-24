package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Фразовые глаголы (Motion, UNCOMMON+RARE).
 *
 * Set 451: «Фразовые глаголы» — расширение темы (level 2). Это шестой
 *          сет в линейке Phrasal Verbs (продолжение L1=410, L2=411,
 *          L3=412, L4=413, L5=414). Узкий фокус — phrasal verbs
 *          движения: уход/прибытие, перемещение на транспорте,
 *          краткие визиты, ориентация в пространстве, темп и скорость.
 *
 * В отличие от L1-L5 (которые покрывают разные функциональные темы —
 * рутина, бизнес, эмоции, литературный регистр), этот сет полностью
 * посвящён физическому перемещению в пространстве.
 *
 * Phrasal verbs остаются отдельным классом от:
 *   • обычных verbs (run, walk, drive — одно слово)
 *   • idioms (kill two birds with one stone — образное выражение)
 *
 * Распределение редкости: 13 UNCOMMON (A2-B1) + 12 RARE (B2). Самые
 * частотные базовые движения (set off, come over, turn around, take off,
 * get off, run away, walk off, pull over, drive around, pass through,
 * stop by, drop in, cross over) — UNCOMMON. Менее частотные или с
 * метафорическим оттенком (head back, slip out, pop in, swing by,
 * double back, back away, step back, wander off, breeze past, plough
 * through, rush out, stroll along) — RARE.
 *
 * ⚠️ Коллизии при подготовке (проверено grep'ом по `original = "..."`):
 *   все 25 phrasal verbs Motion свободны — пересечений с L1 (410),
 *   L2 (411), L3 (412), L4 (413), L5 (414) и прочими сетами не
 *   обнаружено. Изначально рассматривались "go away", "come back",
 *   "drop by", "get on", "go through" — все заняты в L1-L3, потому
 *   заменены на семантически близкие свободные ("set off", "head
 *   back", "drop in"/"pop in", "get off", "pass through").
 *
 * SemanticGroups (5 × 5):
 *   phrasal_motion_arrival_departure — set off, head back, run away, walk off, slip out
 *   phrasal_motion_vehicles          — pull over, drive around, pass through, take off, get off
 *   phrasal_motion_visit             — pop in, swing by, stop by, come over, drop in
 *   phrasal_motion_orientation       — turn around, double back, cross over, back away, step back
 *   phrasal_motion_speed_pace        — wander off, breeze past, plough through, rush out, stroll along
 *
 * Word IDs: setId × 100 + position (45101..45125).
 *
 * Все слова — pos = "phrase". fillInBlankExclusions заполнятся через
 * FILL_IN_BLANK pipeline после черновика.
 */
object WordDataEnglishPhrasalVerbsMotion {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 451,
            languagePair = "en-ru",
            orderIndex = 451,
            name = "Фразовые глаголы",
            description = "Фразовые глаголы движения: уход, транспорт, визиты, ориентация и темп",
            topic = "Фразовые глаголы",
            level = 2,
        ),
    )

    val words: List<WordEntity> = listOf(

        // ╔══════════════════════════════════════════════════════════════════╗
        // ║ Set 451 — Фразовые глаголы: движение (UNCOMMON+RARE)                ║
        // ╚══════════════════════════════════════════════════════════════════╝

        // ── phrasal_motion_arrival_departure (5) ───────────────────────────

        WordEntity(id = 45101, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "set off", transliteration = "[sɛt ɔf]", translation = "отправиться в путь",
            definition = "To start a journey or trip towards a planned destination.",
            definitionNative = "Начать поездку — выйти из дома и двинуться к намеченному месту.",
            example = "The journey takes ten hours, so we must set off before sunrise.",
            exampleNative = "Дорога занимает десять часов, поэтому мы должны set off до рассвета.",
            pos = "phrase", semanticGroup = "phrasal_motion_arrival_departure", fillInBlankExclusions = listOf(45102L, 45103L, 45104L, 45105L, 45109L, 45124L),
            fillInBlankDistractors = listOf("slow down", "break down", "fall over", "give up", "sit down", "calm down", "grow up", "log out", "drop out", "show off", "throw up", "pass out", "hang up", "dress up", "settle down", "look back", "run out", "cool down"),
            quizConflicts = listOf(45104L, 45109L, 45102L)),

        WordEntity(id = 45102, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "head back", transliteration = "[hɛd bæk]", translation = "двинуться обратно",
            definition = "To start travelling towards the place you came from.",
            definitionNative = "Направиться туда, откуда пришёл.",
            example = "We've reached the top of the hill — now let's head back to the car.",
            exampleNative = "Мы добрались до вершины холма — теперь давай head back к машине.",
            pos = "phrase", semanticGroup = "phrasal_motion_arrival_departure", fillInBlankExclusions = listOf(45101L, 45103L, 45104L, 45105L, 45116L, 45117L, 45124L),
            fillInBlankDistractors = listOf("look forward", "look up", "stand up", "own up", "add up", "give in", "open up", "live up", "face up", "sign up", "log on", "break down", "sit down", "hang up", "dress up", "calm down", "grow up"),
            quizConflicts = listOf(45120L, 45101L, 45116L, 45117L, 45119L)),

        WordEntity(id = 45103, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "run away", transliteration = "[rʌn əˈweɪ]", translation = "сбежать, убежать",
            definition = "To escape quickly on foot, often because you are afraid.",
            definitionNative = "Быстро скрыться от того, кто или что пугает.",
            example = "Cats usually run away when a big dog starts barking at them.",
            exampleNative = "Кошки обычно run away, когда на них начинает лаять большая собака.",
            pos = "phrase", semanticGroup = "phrasal_motion_arrival_departure", fillInBlankExclusions = listOf(45101L, 45102L, 45104L, 45105L, 45109L, 45116L, 45117L, 45119L, 45120L, 45121L, 45124L),
            quizConflicts = listOf(45121L, 45124L, 45104L, 45105L, 45119L),
            fillInBlankDistractors = listOf("calm down", "settle down", "slow down", "cheer up", "drop in", "pop in", "stroll along", "join in", "move in", "show off", "sleep in", "check in", "dress up", "hang up", "log out", "sign up")),

        WordEntity(id = 45104, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "walk off", transliteration = "[wɔk ɔf]", translation = "уйти прочь",
            definition = "To leave a place on foot, often suddenly because you are upset or angry.",
            definitionNative = "Внезапно покинуть место или собеседника — часто от обиды или раздражения.",
            example = "Don't just walk off in the middle of an argument — stay and talk to me!",
            exampleNative = "Не надо просто walk off посреди ссоры — останься и поговори со мной!",
            pos = "phrase", semanticGroup = "phrasal_motion_arrival_departure", fillInBlankExclusions = listOf(45101L, 45102L, 45103L, 45105L, 45109L, 45124L),
            fillInBlankDistractors = listOf("cheer up", "settle in", "move in", "check in", "sleep in", "stay in", "stay over", "wake up", "grow up", "dress up", "warm up", "line up", "sign up", "log on", "catch up", "eat out", "tidy up"),
            quizConflicts = listOf(45121L, 45124L, 45101L, 45103L, 45105L, 45109L)),

        WordEntity(id = 45105, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "slip out", transliteration = "[slɪp aʊt]", translation = "выскользнуть, незаметно выйти",
            definition = "To leave a place quietly so that other people do not notice.",
            definitionNative = "Тихо покинуть помещение, чтобы другие не обратили внимания.",
            example = "The baby is asleep, so I'll slip out quietly and close the door.",
            exampleNative = "Малыш спит, поэтому я тихо slip out и закрою дверь.",
            pos = "phrase", semanticGroup = "phrasal_motion_arrival_departure", fillInBlankExclusions = listOf(45101L, 45102L, 45103L, 45104L, 45109L, 45111L, 45124L),
            quizConflicts = listOf(45121L, 45124L, 45103L, 45104L, 45110L),
            fillInBlankDistractors = listOf("shout out", "speak up", "fall over", "pull over", "show off", "break down", "throw up", "check in", "move in", "grow up", "give up", "dress up", "cheer up", "warm up", "sign up")),

        // ── phrasal_motion_vehicles (5) ────────────────────────────────────

        WordEntity(id = 45106, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "pull over", transliteration = "[pʊl ˈoʊvər]", translation = "съехать на обочину",
            definition = "To move a vehicle to the side of the road and stop there.",
            definitionNative = "Отвести машину к краю дороги и остановиться там.",
            example = "If you feel sleepy while driving, pull over and rest for ten minutes.",
            exampleNative = "Если за рулём вам хочется спать, pull over и отдохните десять минут.",
            pos = "phrase", semanticGroup = "phrasal_motion_vehicles", fillInBlankExclusions = listOf(45107L, 45108L, 45109L, 45110L, 45117L, 45120L),
            fillInBlankDistractors = listOf("speed up", "set off", "drive around", "carry on", "hurry up", "catch up", "take off", "run away", "drop in", "line up", "check in", "look back", "show off", "log out", "dress up", "grow up", "warm up")),

        WordEntity(id = 45107, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "drive around", transliteration = "[draɪv əˈraʊnd]", translation = "кататься на машине",
            definition = "To travel by car through an area without a fixed destination.",
            definitionNative = "Ездить за рулём по округе без определённой цели.",
            example = "Let's rent a car and drive around the island for a few days.",
            exampleNative = "Давай возьмём машину напрокат и несколько дней будем drive around по острову.",
            pos = "phrase", semanticGroup = "phrasal_motion_vehicles", fillInBlankExclusions = listOf(45106L, 45108L, 45109L, 45110L, 45125L),
            fillInBlankDistractors = listOf("climb over", "jump over", "run into", "walk into", "break into", "look after", "pick up", "set up", "turn down", "call off", "switch off", "throw away", "put on", "try on", "fill in", "hand in", "wrap up", "burn down"),
            quizConflicts = listOf(45121L, 45108L, 45125L)),

        WordEntity(id = 45108, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "pass through", transliteration = "[pæs θru]", translation = "проезжать через, проходить через",
            definition = "To go across a place on the way to somewhere else, without staying.",
            definitionNative = "Оказаться в каком-то месте лишь по дороге куда-то ещё.",
            example = "The train to the coast will pass through three tunnels on the way.",
            exampleNative = "Поезд к побережью будет pass through три туннеля по пути.",
            pos = "phrase", semanticGroup = "phrasal_motion_vehicles", fillInBlankExclusions = listOf(45106L, 45107L, 45109L, 45110L),
            fillInBlankDistractors = listOf("climb over", "jump over", "break into", "get on", "get off", "take off", "pick up", "look after", "look for", "turn down", "call off", "switch off", "throw away", "give up", "put on", "try on", "fill in", "hand in"),
            quizConflicts = listOf(45122L, 45123L, 45107L, 45112L, 45118L)),

        WordEntity(id = 45109, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "take off", transliteration = "[teɪk ɔf]", translation = "взлетать",
            definition = "To leave the ground and start flying, as a plane does.",
            definitionNative = "Отрываться от земли и подниматься в небо — как авиалайнер.",
            example = "Fasten your seat belts, please — the plane is about to take off.",
            exampleNative = "Пожалуйста, пристегните ремни — самолёт вот-вот должен take off.",
            pos = "phrase", semanticGroup = "phrasal_motion_vehicles", fillInBlankExclusions = listOf(45101L, 45106L, 45107L, 45108L, 45110L),
            fillInBlankDistractors = listOf("pull over", "cross over", "walk off", "get off", "run away", "back away", "check in", "drop in", "pop in", "move in", "sit down", "calm down", "log out", "hang up", "grow up", "dress up", "eat out", "show off"),
            quizConflicts = listOf(45104L, 45101L)),

        WordEntity(id = 45110, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "get off", transliteration = "[ɡɛt ɔf]", translation = "выйти из транспорта, сойти",
            definition = "To leave a bus, train or plane after a journey.",
            definitionNative = "Покинуть автобус, поезд или самолёт после поездки.",
            example = "This is our stop — we need to get off the bus now.",
            exampleNative = "Это наша остановка — нам пора get off из автобуса.",
            pos = "phrase", semanticGroup = "phrasal_motion_vehicles", fillInBlankExclusions = listOf(45106L, 45107L, 45108L, 45109L, 45112L, 45113L, 45116L),
            quizConflicts = listOf(45105L, 45124L),
            fillInBlankDistractors = listOf("take off", "call off", "knock down", "break into", "turn down", "look after", "look up", "fill in", "hand in", "plug in", "try on", "put on", "write down", "cut down", "throw away", "hang up", "bring up")),

        // ── phrasal_motion_visit (5) ───────────────────────────────────────

        WordEntity(id = 45111, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "pop in", transliteration = "[pɑp ɪn]", translation = "забежать на минутку",
            definition = "To enter a place for a very short visit, usually casually.",
            definitionNative = "Зайти куда-то совсем ненадолго, обычно по пути.",
            example = "I can't stay long — I'll just pop in to say happy birthday.",
            exampleNative = "Я не могу остаться надолго — я просто pop in, чтобы поздравить с днём рождения.",
            pos = "phrase", semanticGroup = "phrasal_motion_visit", fillInBlankExclusions = listOf(45105L, 45112L, 45113L, 45114L, 45115L),
            fillInBlankDistractors = listOf("run away", "walk off", "back away", "get off", "take off", "move out", "fall over", "break down", "give up", "grow up", "log out", "throw up", "sign up", "dress up", "calm down", "pass out", "show off", "run out"),
            quizConflicts = listOf(45112L, 45113L, 45114L, 45115L)),

        WordEntity(id = 45112, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "swing by", transliteration = "[swɪŋ baɪ]", translation = "заскочить по пути",
            definition = "To stop at a place briefly while travelling somewhere else.",
            definitionNative = "Ненадолго остановиться где-то, когда едешь в другое место.",
            example = "Could you swing by the post office and pick up a parcel on your way home?",
            exampleNative = "Не мог бы ты по дороге домой swing by на почту и забрать посылку?",
            pos = "phrase", semanticGroup = "phrasal_motion_visit", fillInBlankExclusions = listOf(45111L, 45113L, 45114L, 45115L),
            quizConflicts = listOf(45108L, 45111L, 45113L, 45114L, 45115L),
            fillInBlankDistractors = listOf("plough through", "climb over", "look after", "turn down", "call off", "switch off", "knock down", "burn down", "set up", "give up", "throw away", "fill in", "hand in", "try on", "put on")),

        WordEntity(id = 45113, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "stop by", transliteration = "[stɑp baɪ]", translation = "заехать ненадолго, заглянуть",
            definition = "To visit a place for a short time, often without staying long.",
            definitionNative = "Посетить кого-то или какое-то место на короткое время.",
            example = "If you have a question, stop by my office any time after lunch.",
            exampleNative = "Если у вас есть вопрос, stop by ко мне в кабинет в любое время после обеда.",
            pos = "phrase", semanticGroup = "phrasal_motion_visit", fillInBlankExclusions = listOf(45111L, 45112L, 45114L, 45115L),
            quizConflicts = listOf(45112L, 45114L, 45115L, 45111L),
            fillInBlankDistractors = listOf("drive around", "plough through", "take over", "look after", "turn down", "knock down", "call off", "switch off", "put off", "throw away", "give up", "fill in", "hand in", "try on", "hang up", "zip up")),

        WordEntity(id = 45114, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "come over", transliteration = "[kʌm ˈoʊvər]", translation = "прийти в гости",
            definition = "To visit someone at their home, usually for a friendly reason.",
            definitionNative = "Навестить кого-то дома — обычно по дружескому поводу.",
            example = "Do you want to come over to my place and watch a film tonight?",
            exampleNative = "Хочешь come over ко мне домой и посмотреть фильм сегодня вечером?",
            pos = "phrase", semanticGroup = "phrasal_motion_visit", fillInBlankExclusions = listOf(45111L, 45112L, 45113L, 45115L),
            fillInBlankDistractors = listOf("look forward", "look up", "stand up", "own up", "add up", "give in", "open up", "live up", "face up", "sign up", "log on", "break down", "hang up", "grow up", "dress up", "calm down", "throw up", "show off"),
            quizConflicts = listOf(45112L, 45113L, 45115L, 45111L)),

        WordEntity(id = 45115, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "drop in", transliteration = "[drɑp ɪn]", translation = "заглянуть без предупреждения",
            definition = "To visit someone unexpectedly, without telling them first.",
            definitionNative = "Зайти к кому-то неожиданно, не договариваясь заранее.",
            example = "Our door is always open to friends, so drop in without calling first.",
            exampleNative = "Наша дверь всегда открыта для друзей, так что drop in — можно и не звонить заранее.",
            pos = "phrase", semanticGroup = "phrasal_motion_visit", fillInBlankExclusions = listOf(45111L, 45112L, 45113L, 45114L),
            fillInBlankDistractors = listOf("run away", "back away", "double back", "cross over", "pull over", "get off", "slow down", "fall over", "break down", "give up", "grow up", "throw up", "line up", "dress up", "calm down", "pass out", "log out", "show off"),
            quizConflicts = listOf(45112L, 45113L, 45114L, 45111L)),

        // ── phrasal_motion_orientation (5) ─────────────────────────────────

        WordEntity(id = 45116, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "turn around", transliteration = "[tɜrn əˈraʊnd]", translation = "развернуться, обернуться",
            definition = "To move your body or a vehicle so that you face the opposite direction.",
            definitionNative = "Сменить направление на противоположное — пешком или на машине.",
            example = "Someone called my name behind me, so I had to turn around to look.",
            exampleNative = "Кто-то позади окликнул меня по имени, и мне пришлось turn around, чтобы посмотреть.",
            pos = "phrase", semanticGroup = "phrasal_motion_orientation", fillInBlankExclusions = listOf(45117L, 45118L, 45119L, 45120L),
            quizConflicts = listOf(45117L, 45102L),
            fillInBlankDistractors = listOf("lie down", "sit down", "calm down", "set off", "take off", "drop in", "check in", "move in", "sleep in", "eat out", "pass out", "give up", "grow up", "dress up", "warm up", "show off")),

        WordEntity(id = 45117, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "double back", transliteration = "[ˈdʌbəl bæk]", translation = "вернуться той же дорогой",
            definition = "To return along the same path you have just travelled.",
            definitionNative = "Пойти обратно по пути, которым только что шёл.",
            example = "We missed the turning and had to double back along the same road.",
            exampleNative = "Мы пропустили поворот, и нам пришлось double back по той же дороге.",
            pos = "phrase", semanticGroup = "phrasal_motion_orientation", fillInBlankExclusions = listOf(45102L, 45116L, 45118L, 45119L, 45120L),
            fillInBlankDistractors = listOf("take off", "drop in", "check in", "move in", "settle in", "sit down", "calm down", "speak up", "wake up", "grow up", "hang up", "give up", "throw up", "cheer up", "sign up", "dress up", "log out", "show off"),
            quizConflicts = listOf(45116L, 45102L)),

        WordEntity(id = 45118, setId = 451, languagePair = "en-ru", rarity = "UNCOMMON",
            original = "cross over", transliteration = "[krɔs ˈoʊvər]", translation = "перейти на другую сторону",
            definition = "To move from one side of a road, river or border to the other.",
            definitionNative = "Пересечь дорогу, реку или границу, чтобы попасть на противоположный край.",
            example = "The shop is on the other side of the street — let's cross over here.",
            exampleNative = "Магазин на другой стороне улицы — давай cross over здесь.",
            pos = "phrase", semanticGroup = "phrasal_motion_orientation", fillInBlankExclusions = listOf(45116L, 45117L, 45119L, 45120L),
            quizConflicts = listOf(45108L),
            fillInBlankDistractors = listOf("back away", "sit down", "lie down", "settle down", "calm down", "cool down", "check in", "move in", "sleep in", "eat out", "log on", "warm up", "dress up", "wake up", "hang up", "give up")),

        WordEntity(id = 45119, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "back away", transliteration = "[bæk əˈweɪ]", translation = "пятиться, отступать",
            definition = "To move slowly in reverse, still facing something you fear.",
            definitionNative = "Осторожно двигаться спиной вперёд — от страха или опасности.",
            example = "The dog growled, so I began to back away slowly without turning round.",
            exampleNative = "Собака зарычала, и я начал медленно back away, не поворачиваясь.",
            pos = "phrase", semanticGroup = "phrasal_motion_orientation", fillInBlankExclusions = listOf(45116L, 45117L, 45118L, 45120L, 45121L),
            fillInBlankDistractors = listOf("drop in", "pop in", "check in", "take off", "get off", "move out", "eat out", "log out", "wake up", "warm up", "cheer up", "dress up", "speak up", "grow up", "hang up", "sign up", "throw up", "show off"),
            quizConflicts = listOf(45120L, 45102L, 45103L)),

        WordEntity(id = 45120, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "step back", transliteration = "[stɛp bæk]", translation = "отступить на шаг",
            definition = "To move one pace away, to give others space or get a better view.",
            definitionNative = "Отойти чуть-чуть, чтобы освободить место или лучше рассмотреть.",
            example = "The picture is huge, so step back to see all of it.",
            exampleNative = "Картина огромная, поэтому step back, чтобы увидеть её целиком.",
            pos = "phrase", semanticGroup = "phrasal_motion_orientation", fillInBlankExclusions = listOf(45116L, 45117L, 45118L, 45119L),
            quizConflicts = listOf(45102L, 45119L),
            fillInBlankDistractors = listOf("run away", "set off", "get off", "pull over", "fall over", "calm down", "check in", "log out", "eat out", "wake up", "hang up", "grow up", "give up", "speak up", "dress up", "sign up", "throw up")),

        // ── phrasal_motion_speed_pace (5) ──────────────────────────────────

        WordEntity(id = 45121, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "wander off", transliteration = "[ˈwɑndər ɔf]", translation = "забрести куда-то",
            definition = "To move away slowly from a place without a clear plan or aim.",
            definitionNative = "Отойти от своих без определённого плана или цели.",
            example = "Hold the little boy's hand, or he might wander off and get lost.",
            exampleNative = "Держи малыша за руку, иначе он может wander off и потеряться.",
            pos = "phrase", semanticGroup = "phrasal_motion_speed_pace", fillInBlankExclusions = listOf(45103L, 45104L, 45105L, 45119L, 45122L, 45123L, 45124L, 45125L),
            fillInBlankDistractors = listOf("sit down", "lie down", "calm down", "settle down", "stay in", "join in", "sleep in", "line up", "wake up", "cheer up", "grow up", "dress up", "warm up", "speak up", "tidy up", "hang up", "eat out", "show off"),
            quizConflicts = listOf(45125L, 45103L, 45104L, 45105L, 45107L)),

        WordEntity(id = 45122, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "breeze past", transliteration = "[briz pæst]", translation = "легко пронестись мимо",
            definition = "To overtake someone or go by something quickly and without effort.",
            definitionNative = "Быстро и без видимых усилий обогнать кого-то или миновать что-то.",
            example = "She's so fit that she can breeze past the other runners without even trying.",
            exampleNative = "Она в такой хорошей форме, что может breeze past других бегунов, даже не стараясь.",
            pos = "phrase", semanticGroup = "phrasal_motion_speed_pace", fillInBlankExclusions = listOf(45121L, 45123L, 45124L, 45125L),
            quizConflicts = listOf(45123L, 45108L),
            fillInBlankDistractors = listOf("climb over", "break into", "look after", "look for", "take after", "wake up", "bring up", "turn down", "call off", "switch off", "throw away", "try on", "put on", "fill in", "plug in", "write down")),

        WordEntity(id = 45123, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "plough through", transliteration = "[plaʊ θru]", translation = "пробиваться, продираться",
            definition = "To force a way forward despite a crowd, deep snow or another heavy obstacle.",
            definitionNative = "Силой двигаться вперёд через толпу, снег или другую тяжёлую преграду.",
            example = "Only a big lorry could plough through the deep snow and reach the village.",
            exampleNative = "Только большой грузовик смог plough through сквозь глубокий снег и добраться до деревни.",
            pos = "phrase", semanticGroup = "phrasal_motion_speed_pace", fillInBlankExclusions = listOf(45107L, 45108L, 45121L, 45122L, 45124L, 45125L),
            fillInBlankDistractors = listOf("get on", "look after", "look for", "look into", "take after", "log into", "run out of", "turn down", "call off", "switch off", "write down", "give up", "bring up", "wake up", "hang up", "try on", "fill in", "hand in"),
            quizConflicts = listOf(45122L, 45108L)),

        WordEntity(id = 45124, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "rush out", transliteration = "[rʌʃ aʊt]", translation = "выбежать наружу, выскочить",
            definition = "To leave a place very quickly, often because of an emergency.",
            definitionNative = "Очень быстро покинуть место — часто из-за срочной ситуации.",
            example = "When the fire alarm rang, we had to rush out into the street.",
            exampleNative = "Когда сработала пожарная сигнализация, нам пришлось rush out на улицу.",
            pos = "phrase", semanticGroup = "phrasal_motion_speed_pace", fillInBlankExclusions = listOf(45101L, 45103L, 45104L, 45105L, 45121L, 45122L, 45123L, 45125L),
            fillInBlankDistractors = listOf("check in", "move in", "sleep in", "sit down", "lie down", "settle down", "calm down", "break down", "log on", "wake up", "warm up", "cheer up", "grow up", "hang up", "dress up", "sign up", "give up", "throw up"),
            quizConflicts = listOf(45104L, 45105L, 45110L, 45103L)),

        WordEntity(id = 45125, setId = 451, languagePair = "en-ru", rarity = "RARE",
            original = "stroll along", transliteration = "[stroʊl əˈlɔŋ]", translation = "прогуливаться",
            definition = "To walk slowly and calmly, just enjoying the surroundings.",
            definitionNative = "Ходить медленно и спокойно, наслаждаясь видами вокруг.",
            example = "On warm evenings, couples stroll along the beach and watch the sunset.",
            exampleNative = "Тёплыми вечерами пары stroll along по пляжу и смотрят на закат.",
            pos = "phrase", semanticGroup = "phrasal_motion_speed_pace", fillInBlankExclusions = listOf(45107L, 45108L, 45121L, 45122L, 45123L, 45124L),
            fillInBlankDistractors = listOf("break into", "knock over", "pull down", "burn down", "turn down", "write down", "blow up", "look up", "wake up", "give up", "call off", "put off", "take off", "switch off", "throw away", "put on", "try on", "fill in"),
            quizConflicts = listOf(45121L, 45107L)),
    )
}
