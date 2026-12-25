package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Повседневная жизнь (level 5, носитель языка).
 *
 * Set 329: «Повседневная жизнь: носитель языка» — архаичная и поэтическая
 * лексика повседневности: устаревшие глаголы, литературные прилагательные,
 * редкие заимствованные концепции и архаизмы (C2+).
 *
 * Распределение редкости: 22 LEGENDARY + 3 EPIC — два смежных уровня шкалы.
 *
 * Дополняет уже существующие сеты темы «Повседневная жизнь»:
 *   - Set 25  (WordDataEnglish.kt)         — L2 UNCOMMON (привычки, расписание).
 *   - Set 256 (WordDataEnglishBatch5.kt)   — L2 COMMON/UNCOMMON (распорядок дня).
 *   - Set 265 (WordDataEnglishBatch8.kt)   — L1 COMMON/UNCOMMON (месяцы, сезоны, погода).
 *   - Set 327 (WordDataEnglishEverydayL3.kt) — L3 UNCOMMON/RARE (тонкая бытовая лексика).
 *   - Set 328 (параллельно) — L4 RARE/EPIC (более «земная» C1-лексика быта).
 *
 * Слова setId=329 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   everyday_archaic_wandering — gallivant, perambulate, peregrinate, wend, meander
 *   everyday_archaic_repose    — repose, slumber, drowse, reverie, torpor
 *   everyday_archaic_moods     — languid, listless, rueful, melancholic, dour
 *   everyday_borrowed_concepts — ennui, weltschmerz, schadenfreude, sangfroid, savoir-faire
 *   everyday_archaic_quirks    — cantankerous, doddery, dotty, twee, finicky
 *
 * Word IDs: 32901..32925 (setId × 100 + position).
 */
object WordDataEnglishEverydayL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 329, name = "Повседневная жизнь",
            description = "Книжные и шутливые слова о людях и их нраве: грёзы, томность, хладнокровие, проделки",
            languagePair = "en-ru",
            topic = "Повседневная жизнь", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── everyday_archaic_wandering (5) ────────────────────────────────

        WordEntity(id = 32901, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gallivant", transliteration = "[ˈgæləˌvænt]", translation = "шляться (ради развлечений)",
            definition = "To go around having fun in many places — without any serious purpose.",
            definitionNative = "Слоняться то тут, то там и веселиться — без всякой серьёзной цели.",
            example = "You can't gallivant around town every night and still expect good grades.",
            exampleNative = "Нельзя каждый вечер gallivant по городу и при этом ждать хороших оценок.",
            pos = "verb", semanticGroup = "people_movement",
            quizConflicts = listOf(32902L, 32919L, 32920L),
            fillInBlankDistractors = listOf("hibernate", "stagnate", "ossify", "coalesce", "culminate", "dissipate", "deteriorate", "disintegrate", "capitulate", "dwindle", "crystallize", "evaporate", "shrivel", "germinate", "corrode")),

        WordEntity(id = 32902, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "perambulate", transliteration = "[pəˈræmbjəˌleɪt]", translation = "прогуливаться (чинно)",
            definition = "To stroll around a place in no hurry — a grand, old-fashioned word for it.",
            definitionNative = "Неспешно расхаживать туда-сюда — словечко напыщенное и старомодное.",
            example = "In the painting, gentlemen in top hats perambulate slowly around the park.",
            exampleNative = "На картине джентльмены в цилиндрах неторопливо perambulate по парку.",
            pos = "verb", semanticGroup = "people_movement",
            quizConflicts = listOf(32901L, 32919L),
            fillInBlankDistractors = listOf("capitulate", "abstain", "extrapolate", "emulsify", "prevaricate", "burgeon", "litigate", "persevere", "collaborate", "erode", "metamorphose", "atrophy", "adhere", "retaliate", "ferment")),

        WordEntity(id = 32903, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "drowse", transliteration = "[draʊz]", translation = "дремать, клевать носом",
            definition = "To be half asleep, with your eyes closing and your head nodding.",
            definitionNative = "Сидеть и понемногу отключаться: глаза слипаются, голова клонится вниз.",
            example = "After lunch, Grandpa would drowse in his armchair with his eyes half closed.",
            exampleNative = "После обеда дедушка, бывало, drowse в своём кресле с полузакрытыми глазами.",
            pos = "verb", semanticGroup = "people_rest",
            quizConflicts = listOf(32914L, 32915L, 32916L),
            fillInBlankDistractors = listOf("traipse", "prowl", "promenade", "abscond", "proliferate", "cascade", "converge", "crusade", "bustle", "decamp", "peregrinate", "scurry", "gallop", "migrate", "stampede")),

        WordEntity(id = 32904, setId = 329, languagePair = "en-ru", rarity = "EPIC",
            original = "vexed", transliteration = "[vɛkst]", translation = "раздосадованный, раздражённый",
            definition = "Annoyed and bothered by something that keeps causing trouble.",
            definitionNative = "Недовольный и выбитый из колеи какой-то неприятностью или помехой.",
            example = "My aunt was vexed by the constant barking that ruined her afternoon nap.",
            exampleNative = "Моя тётя была vexed постоянным лаем, который испортил ей послеобеденный сон.",
            pos = "adjective", semanticGroup = "people_mood",
            quizConflicts = listOf(32906L, 32908L, 32909L, 32910L),
            fillInBlankDistractors = listOf("elated", "betrothed", "illuminated", "emaciated", "impeached", "acquitted", "extradited", "bloated", "wizened", "gnarled", "soothed", "flattered", "enchanted", "refreshed", "reassured")),

        WordEntity(id = 32905, setId = 329, languagePair = "en-ru", rarity = "EPIC",
            original = "mollified", transliteration = "[ˈmɑləˌfaɪd]", translation = "умиротворённый, смягчившийся",
            definition = "No longer angry, because someone said sorry or did something nice.",
            definitionNative = "Тот, кто сердился, но остыл после извинений или доброго слова.",
            example = "Mom was angry at first, but she was mollified by our apology and flowers.",
            exampleNative = "Сначала мама сердилась, но была mollified нашими извинениями и цветами.",
            pos = "adjective", semanticGroup = "people_mood",
            quizConflicts = listOf(32921L),
            fillInBlankDistractors = listOf("disgruntled", "antagonized", "aggravated", "castigated", "vilified", "denounced", "discredited", "subjugated", "impersonated", "impeached", "menaced", "intimidated", "insulted", "outraged", "harassed")),

        // ── everyday_archaic_repose (5) ───────────────────────────────────

        WordEntity(id = 32906, setId = 329, languagePair = "en-ru", rarity = "EPIC",
            original = "melancholic", transliteration = "[ˌmɛlənˈkɑlɪk]", translation = "меланхоличный (грустно-задумчивый)",
            definition = "Full of a quiet sadness that stays with you, often without a clear reason.",
            definitionNative = "Полный тихой, долгой тоски, у которой часто и ясной причины-то нет.",
            example = "The melancholic tune made everyone think of lost love, and some wept.",
            exampleNative = "Эта melancholic мелодия напомнила всем о потерянной любви, и некоторые заплакали.",
            pos = "adjective", semanticGroup = "people_mood",
            quizConflicts = listOf(32904L, 32907L, 32908L, 32909L),
            fillInBlankDistractors = listOf("jaunty", "ebullient", "euphoric", "exuberant", "victorious", "bubbly", "sarcastic", "belligerent", "menacing", "truculent", "jubilant", "rowdy", "comical", "jolly", "festive")),

        WordEntity(id = 32907, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "languid", transliteration = "[ˈlæŋgwɪd]", translation = "томный, вялый",
            definition = "Slow and relaxed, as if moving takes too much effort.",
            definitionNative = "Расслабленный и медлительный, будто каждое движение даётся с трудом.",
            example = "Too hot to get up, she answered with a languid wave from the hammock.",
            exampleNative = "Вставать было слишком жарко, и она ответила из гамака languid взмахом руки.",
            pos = "adjective", semanticGroup = "people_mood",
            quizConflicts = listOf(32906L, 32908L, 32909L, 32916L, 32921L, 32922L),
            fillInBlankDistractors = listOf("belligerent", "ferocious", "fiscal", "tempestuous", "torrential", "truculent", "voracious", "punitive", "seismic", "carnivorous", "cataclysmic", "posthumous", "subterranean", "lucrative", "botanical")),

        WordEntity(id = 32908, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "rueful", transliteration = "[ˈrufəl]", translation = "виновато-печальный, сокрушённый",
            definition = "Sorry about your own mistake, often with a small sad smile.",
            definitionNative = "Грустно улыбающийся собственному промаху: мол, эх, сам же и напортачил.",
            example = "With a rueful smile, he apologized for burning the cake again.",
            exampleNative = "С rueful улыбкой он извинился за то, что снова сжёг торт.",
            pos = "adjective", semanticGroup = "people_mood",
            quizConflicts = listOf(32904L, 32906L, 32907L, 32909L, 32921L),
            fillInBlankDistractors = listOf("victorious", "rapturous", "deciduous", "nomadic", "terrestrial", "fiendish", "lascivious", "mercenary", "confrontational", "monastic", "ferocious", "triumphant", "boastful", "murderous", "greedy")),

        WordEntity(id = 32909, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "dour", transliteration = "[ˈdaʊər]", translation = "хмурый, суровый (неулыбчивый)",
            definition = "Stern and gloomy, hardly ever saying a friendly word.",
            definitionNative = "С каменным лицом: ни шутки, ни приветливого слова от него не дождёшься.",
            example = "The dour guard never smiled and answered every question with a grunt.",
            exampleNative = "Этот dour охранник никогда не улыбался и на любой вопрос отвечал ворчанием.",
            pos = "adjective", semanticGroup = "people_temper",
            quizConflicts = listOf(32904L, 32906L, 32907L, 32908L, 32910L, 32921L, 32922L),
            fillInBlankDistractors = listOf("ebullient", "loquacious", "verbose", "winsome", "exuberant", "agreeable", "elated", "sanguine", "magnanimous", "jaunty", "chatty", "jolly", "hospitable", "sociable", "witty")),

        WordEntity(id = 32910, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cantankerous", transliteration = "[kænˈtæŋkərəs]", translation = "сварливый, склочный",
            definition = "Always ready to argue, complain, and find fault with everyone.",
            definitionNative = "Всегда готовый спорить, ворчать и жаловаться на всех вокруг.",
            example = "Our cantankerous neighbor argues with everyone and complains about everything.",
            exampleNative = "Наш cantankerous сосед со всеми спорит и на всё жалуется.",
            pos = "adjective", semanticGroup = "people_temper",
            quizConflicts = listOf(32904L, 32909L),
            fillInBlankDistractors = listOf("placid", "magnanimous", "benign", "demure", "agreeable", "altruistic", "timid", "compliant", "unflappable", "taciturn", "stoic", "easygoing", "courteous", "tolerant", "bashful")),

        // ── everyday_archaic_moods (5) ────────────────────────────────────

        WordEntity(id = 32911, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "twee", transliteration = "[twi]", translation = "приторно-милый, слащавый",
            definition = "Cute in a way that tries too hard — pink ribbons and tiny porcelain cats.",
            definitionNative = "Хорошенький до тошноты: сплошные розовые ленточки и фарфоровые котята.",
            example = "The gift shop was unbearably twee: lace hearts and kittens on every cup.",
            exampleNative = "Сувенирная лавка была невыносимо twee: кружевные сердечки и котята на каждой чашке.",
            pos = "adjective", semanticGroup = "people_manners",
            fillInBlankDistractors = listOf("austere", "somber", "bleak", "gruesome", "desolate", "threadbare", "sepulchral", "puritanical", "clammy", "scholarly", "lugubrious", "masculine", "gloomy", "minimalist", "filthy")),

        WordEntity(id = 32912, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hubbub", transliteration = "[ˈhʌbəb]", translation = "гул, гомон",
            definition = "The mixed noise of many voices and movements in a crowded place.",
            definitionNative = "Слитный шум толпы, где все разом говорят, смеются и ходят.",
            example = "I could hardly hear her over the hubbub of the crowded market.",
            exampleNative = "Я едва слышал её сквозь hubbub переполненного рынка.",
            pos = "noun", semanticGroup = "people_fuss",
            quizConflicts = listOf(32913L, 32923L, 32924L),
            fillInBlankDistractors = listOf("opulence", "anonymity", "topography", "serenity", "tranquility", "salinity", "austerity", "foliage", "curvature", "lineage", "solvency", "fragrance", "humidity", "hygiene", "layout")),

        WordEntity(id = 32913, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "brouhaha", transliteration = "[ˈbruhɑˌhɑ]", translation = "шумиха, переполох",
            definition = "A lot of public excitement or anger over something that hardly matters.",
            definitionNative = "Когда все бурно возмущаются и спорят, а повод-то и выеденного яйца не стоит.",
            example = "The singer's new haircut caused a huge brouhaha in the newspapers for a week.",
            exampleNative = "Новая стрижка певицы на целую неделю подняла в газетах огромную brouhaha.",
            pos = "noun", semanticGroup = "people_fuss",
            quizConflicts = listOf(32912L, 32923L, 32924L),
            fillInBlankDistractors = listOf("hematoma", "cloudburst", "waterspout", "downburst", "moraine", "fjord", "caldera", "embankment", "tributary", "atoll", "famine", "toothache", "blister", "puddle", "drought")),

        WordEntity(id = 32914, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "repose", transliteration = "[riˈpoʊz]", translation = "покой, отдых",
            definition = "A state of peaceful rest, with nothing to do or worry about.",
            definitionNative = "Безмятежная тишина для души и тела, когда никуда не надо спешить.",
            example = "After years of hard work, the old sailor finally found repose by the sea.",
            exampleNative = "После долгих лет тяжёлого труда старый моряк наконец обрёл repose у моря.",
            pos = "noun", semanticGroup = "people_rest",
            quizConflicts = listOf(32903L, 32915L, 32916L),
            fillInBlankDistractors = listOf("litigation", "insolvency", "claustrophobia", "friction", "hostility", "eviction", "hypertension", "extortion", "gentrification", "deprivation", "serfdom", "turmoil", "toil", "exhaustion", "haste")),

        WordEntity(id = 32915, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "reverie", transliteration = "[ˈrɛvəri]", translation = "грёзы, мечтания",
            definition = "A pleasant daydream — your mind drifts off and forgets the world.",
            definitionNative = "Приятное состояние: мысли уплыли далеко, и ничего вокруг не замечаешь.",
            example = "The phone rang and woke her from a pleasant reverie about summer vacation.",
            exampleNative = "Зазвонил телефон и вырвал её из приятных reverie о летнем отпуске.",
            pos = "noun", semanticGroup = "people_rest",
            quizConflicts = listOf(32903L, 32914L, 32916L),
            fillInBlankDistractors = listOf("eulogy", "manifesto", "couplet", "anthology", "dissertation", "recital", "soliloquy", "affidavit", "elegy", "aphorism", "prospectus", "brochure", "postcard", "questionnaire", "leaflet")),

        // ── everyday_borrowed_concepts (5) ────────────────────────────────

        WordEntity(id = 32916, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "torpor", transliteration = "[ˈtɔrpər]", translation = "оцепенение, сонная вялость",
            definition = "A heavy, sluggish state in which you hardly want to move or think.",
            definitionNative = "Состояние, когда тело будто свинцом налито и лень даже думать.",
            example = "The midday heat reduced the whole village to a state of drowsy torpor.",
            exampleNative = "Полуденная жара погрузила всю деревню в состояние дремотного torpor.",
            pos = "noun", semanticGroup = "people_rest",
            quizConflicts = listOf(32903L, 32907L, 32914L, 32915L, 32922L),
            fillInBlankDistractors = listOf("exuberance", "agility", "tenacity", "revelry", "combustion", "hostility", "ingenuity", "proliferation", "spontaneity", "philanthropy", "autonomy", "hysteria", "frenzy", "defiance", "rage")),

        WordEntity(id = 32917, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "sangfroid", transliteration = "[ˌsɑŋˈfrwɑ]", translation = "хладнокровие, самообладание",
            definition = "The ability to stay calm in danger, while others lose their heads.",
            definitionNative = "Выдержка перед лицом опасности: руки не дрожат, голос ровный.",
            example = "While everyone else panicked, the pilot landed the damaged plane with complete sangfroid.",
            exampleNative = "Пока все остальные паниковали, пилот с полным sangfroid посадил повреждённый самолёт.",
            pos = "noun", semanticGroup = "people_temper",
            quizConflicts = listOf(32918L, 32921L, 32925L),
            fillInBlankDistractors = listOf("hypocrisy", "timidity", "claustrophobia", "infatuation", "lethargy", "nepotism", "hedonism", "insolvency", "symbiosis", "austerity", "lassitude", "hysteria", "cowardice", "jealousy", "despair")),

        WordEntity(id = 32918, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "savoir-faire", transliteration = "[ˌsævwɑrˈfɛr]", translation = "светская ловкость, умение держаться в обществе",
            definition = "Always knowing the right thing to say or do in any social situation.",
            definitionNative = "Дар всегда находить нужные слова и тон, даже когда гости вот-вот рассорятся.",
            example = "With perfect savoir-faire, the hostess calmed two quarreling guests and saved the party.",
            exampleNative = "С безупречной savoir-faire хозяйка успокоила двух ссорящихся гостей и спасла вечеринку.",
            pos = "noun", semanticGroup = "people_manners",
            quizConflicts = listOf(32917L, 32925L),
            fillInBlankDistractors = listOf("snobbery", "hostility", "contempt", "inertia", "monotony", "complacency", "elasticity", "notoriety", "lethargy", "solvency", "absenteeism", "rudeness", "clumsiness", "cowardice", "ignorance")),

        WordEntity(id = 32919, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hobnob", transliteration = "[ˈhɑbˌnɑb]", translation = "водить дружбу, якшаться",
            definition = "To spend time in a friendly way with rich, famous, or important people.",
            definitionNative = "По-приятельски проводить время со знаменитостями и большими шишками.",
            example = "He got a job at the studio just to hobnob with movie stars.",
            exampleNative = "Он устроился на студию, только чтобы hobnob с кинозвёздами.",
            pos = "verb", semanticGroup = "people_manners",
            quizConflicts = listOf(32901L, 32902L),
            fillInBlankDistractors = listOf("oscillate", "proliferate", "culminate", "burgeon", "atrophy", "stagnate", "deviate", "hibernate", "erode", "dwindle", "fluctuate", "evaporate", "corrode", "wither", "dissolve")),

        WordEntity(id = 32920, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "skedaddle", transliteration = "[skɪˈdædəl]", translation = "улепётывать, смываться",
            definition = "To run away in a hurry, usually to avoid trouble.",
            definitionNative = "Быстро уносить ноги, пока не поймали или не попало.",
            example = "It's time to skedaddle before the farmer sees us stealing his apples.",
            exampleNative = "Пора skedaddle, пока фермер не увидел, что мы воруем у него яблоки.",
            pos = "verb", semanticGroup = "people_movement",
            quizConflicts = listOf(32901L),
            fillInBlankDistractors = listOf("reminisce", "ruminate", "extrapolate", "litigate", "burgeon", "metamorphose", "crystallize", "dither", "cohabit", "ossify", "stagnate", "dawdle", "linger", "snore", "yodel")),

        // ── everyday_archaic_quirks (5) ───────────────────────────────────

        WordEntity(id = 32921, setId = 329, languagePair = "en-ru", rarity = "EPIC",
            original = "nonchalant", transliteration = "[ˌnɑnʃəˈlɑnt]", translation = "невозмутимый, небрежно-спокойный",
            definition = "Looking calm and relaxed, as if nothing matters or worries you.",
            definitionNative = "С виду совершенно расслабленный: мол, подумаешь, ничего особенного.",
            example = "He tried to look nonchalant, but his shaking hands gave him away.",
            exampleNative = "Он старался выглядеть nonchalant, но его выдали дрожащие руки.",
            pos = "adjective", semanticGroup = "people_temper",
            quizConflicts = listOf(32905L, 32907L, 32908L, 32909L, 32917L, 32922L),
            fillInBlankDistractors = listOf("apprehensive", "fidgety", "timid", "hysterical", "petrified", "ashen", "distraught", "agitated", "gaunt", "frail", "wizened", "disheveled", "traumatized", "terrified", "anxious")),

        WordEntity(id = 32922, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "lackadaisical", transliteration = "[ˌlækəˈdeɪzɪkəl]", translation = "ленивый, без огонька",
            definition = "Showing little interest or effort, as if the result doesn't matter.",
            definitionNative = "Делающий всё спустя рукава, словно результат его не волнует.",
            example = "The coach was tired of the team's lackadaisical play and made them run laps.",
            exampleNative = "Тренеру надоела lackadaisical игра команды, и он заставил всех наматывать круги.",
            pos = "adjective", semanticGroup = "people_mood",
            quizConflicts = listOf(32907L, 32909L, 32916L, 32921L),
            fillInBlankDistractors = listOf("conscientious", "victorious", "impeccable", "virtuosic", "judicious", "steadfast", "immaculate", "insightful", "indefatigable", "stellar", "vigorous", "energetic", "meticulous", "diligent", "brilliant")),

        WordEntity(id = 32923, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "shenanigans", transliteration = "[ʃəˈnænɪgənz]", translation = "проделки, выходки",
            definition = "Silly tricks or playful behavior that breaks the rules a little.",
            definitionNative = "Озорные шалости или хитрости, за которые может и влететь.",
            example = "The substitute teacher allowed no shenanigans: no paper planes, no silly voices.",
            exampleNative = "Учительница на замене не допускала никаких shenanigans: ни бумажных самолётиков, ни дурацких голосов.",
            pos = "noun", semanticGroup = "people_fuss",
            quizConflicts = listOf(32912L, 32913L, 32924L),
            fillInBlankDistractors = listOf("heirlooms", "tributaries", "aqueducts", "verdicts", "membranes", "dividends", "obelisks", "ailments", "mollusks", "pilgrimages", "moats", "glaciers", "fossils", "volcanoes", "treaties")),

        WordEntity(id = 32924, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "rigmarole", transliteration = "[ˈrɪgməˌroʊl]", translation = "канитель, волокита",
            definition = "A long, silly, complicated process you must go through for something simple.",
            definitionNative = "Когда ради пустяка приходится обойти десять кабинетов и заполнить кучу бумаг.",
            example = "Returning the socks was a whole rigmarole: three forms and two phone calls.",
            exampleNative = "Вернуть носки оказалось целой rigmarole: три бланка и два телефонных звонка.",
            pos = "noun", semanticGroup = "people_fuss",
            quizConflicts = listOf(32912L, 32913L, 32923L),
            fillInBlankDistractors = listOf("anthology", "aquarium", "colonnade", "tapestry", "atrium", "sarcophagus", "floodplain", "genealogy", "trousseau", "pergola", "peninsula", "orchard", "hemisphere", "cathedral", "bakery")),

        WordEntity(id = 32925, setId = 329, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "gumption", transliteration = "[ˈgʌmpʃən]", translation = "решительность, смекалка",
            definition = "The courage and good sense to act on your own without being told.",
            definitionNative = "Когда человек не ждёт подсказок, а сам смело и с умом берётся за дело.",
            example = "She had the gumption to walk in and ask the owner for a job.",
            exampleNative = "Ей хватило gumption войти и попросить у хозяина работу.",
            pos = "noun", semanticGroup = "people_temper",
            quizConflicts = listOf(32917L, 32918L),
            fillInBlankDistractors = listOf("timidity", "lethargy", "inertia", "aversion", "monotony", "hypertension", "claustrophobia", "infatuation", "elasticity", "lassitude", "laryngitis", "shyness", "laziness", "nostalgia", "boredom")),
    )
}
