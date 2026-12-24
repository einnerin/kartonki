package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — Политика (level 5, носитель языка).
 *
 * Set 331: «Политика: носитель языка» — высокая политическая лексика
 * (политтеория, дипломатия, формы власти и архаизмы C2+).
 *
 * Распределение редкости: 22 LEGENDARY + 3 EPIC — два смежных уровня шкалы.
 *
 * Дополняет уже существующие сеты темы «Политика»:
 *   - Set 330 (WordDataEnglishPoliticsL1.kt) — L1 COMMON (создаётся параллельно).
 *   - Set 236 (WordDataEnglishExpanded.kt)   — L2 COMMON/UNCOMMON.
 *   - Set 237 (WordDataEnglishExpanded.kt)   — L3 RARE/EPIC.
 *   - Set 75  (WordDataEnglish.kt)           — L4 EPIC (общественно-политические глаголы).
 *
 * Слова setId=331 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   politics_theory          — demagogue, demagoguery, statecraft, polity, ideologue
 *   politics_diplomacy       — rapprochement, detente, entente, communique, plenipotentiary
 *   politics_forms_of_rule   — tyranny, autocracy, despotism, ochlocracy, kleptocracy
 *   politics_archaic         — fiefdom, satrapy, vassalage, potentate, diktat
 *   politics_rhetoric        — suffrage, partisanship, plenary, junta, demarche
 *
 * Word IDs: 33101..33125 (setId × 100 + position).
 */
object WordDataEnglishPoliticsL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 331, name = "Политика",
            description = "Высокая политическая лексика: политическая теория, дипломатия, архаизмы и редкая терминология",
            languagePair = "en-ru",
            topic = "Политика", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── politics_theory (5) ───────────────────────────────────────────

        WordEntity(id = 33101, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "demagogue", transliteration = "[ˈdɛməˌɡɑɡ]", translation = "демагог (политик-популист)",
            definition = "A leader who whips up the crowd's fears and prejudices to gain power.",
            definitionNative = "Вождь, разжигающий страхи и предрассудки толпы ради собственной власти.",
            example = "He was no honest leader but a demagogue who won the crowd with fear and flattery.",
            exampleNative = "Он был не честным вождём, а demagogue, который покорил толпу страхом и лестью.",
            pos = "noun", semanticGroup = "politics_theory",
            fillInBlankExclusions = listOf(33102L, 33105L),
            fillInBlankDistractors = listOf("mediator", "pacifist", "peacemaker", "vassal", "jurist", "scribe", "hermit", "scholar", "recluse", "librarian", "monk", "courier", "bodyguard", "cartographer", "clerk", "translator", "botanist", "philanthropist"),
            quizConflicts = listOf(33105L, 33102L)),

        WordEntity(id = 33102, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "demagoguery", transliteration = "[ˈdɛməˌɡɑɡəri]", translation = "демагогия (приёмы популиста)",
            definition = "Political talk that stirs base emotions instead of offering real arguments.",
            definitionNative = "Политическая риторика, давящая на низменные чувства вместо честных доводов.",
            example = "His speech was pure demagoguery: loud slogans, cheap flattery and not one honest argument.",
            exampleNative = "Его речь была чистой demagoguery: громкие лозунги, дешёвая лесть и ни одного честного довода.",
            pos = "noun", semanticGroup = "politics_theory",
            fillInBlankExclusions = listOf(33101L),
            fillInBlankDistractors = listOf("diplomacy", "statecraft", "neutrality", "impartiality", "pragmatism", "jurisprudence", "logic", "wisdom", "scholarship", "erudition", "pedantry", "modesty", "candour", "sincerity", "humility", "reticence", "secrecy"),
            quizConflicts = listOf(33122L, 33101L)),

        WordEntity(id = 33103, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "statecraft", transliteration = "[ˈsteɪtˌkræft]", translation = "искусство управления государством",
            definition = "The skill of running a country wisely — making laws, alliances and peace.",
            definitionNative = "Умение мудро вести дела страны: издавать законы, заключать союзы, хранить мир.",
            example = "The old king taught his heir statecraft: how to make laws, alliances and peace.",
            exampleNative = "Старый король учил наследника statecraft: как издавать законы, заключать союзы и мир.",
            pos = "noun", semanticGroup = "politics_theory", fillInBlankExclusions = listOf(33101L, 33102L, 33104L, 33105L),
            fillInBlankDistractors = listOf("heraldry", "swordsmanship", "horsemanship", "etiquette", "archery", "falconry", "theology", "navigation", "astronomy", "calligraphy", "botany", "poetry", "carpentry", "alchemy", "geometry", "anatomy", "grammar", "medicine"),
            quizConflicts = listOf(33104L)),

        WordEntity(id = 33104, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "polity", transliteration = "[ˈpɑləti]", translation = "государство, политическое сообщество",
            definition = "An organised society or community seen as a body that governs itself.",
            definitionNative = "Люди, живущие под единой властью и по единым законам, — от вольного города до империи.",
            example = "The island was a tiny polity with its own laws, coins and council.",
            exampleNative = "Остров был крошечным polity со своими законами, монетами и советом.",
            pos = "noun", semanticGroup = "politics_theory",
            fillInBlankExclusions = listOf(33103L),
            fillInBlankDistractors = listOf("parliament", "treasury", "treaty", "tribunal", "dynasty", "ceremony", "battlefield", "temple", "shrine", "harbour", "marketplace", "monument", "library", "orchard", "quarry", "peninsula", "lighthouse", "theatre"),
            quizConflicts = listOf(33112L, 33116L, 33117L, 33103L)),

        WordEntity(id = 33105, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ideologue", transliteration = "[ˈaɪdiəˌlɔɡ]", translation = "идеолог (фанатичный сторонник доктрины)",
            definition = "A person rigidly devoted to a political doctrine, valuing theory over reality.",
            definitionNative = "Тот, кто слепо верит в своё учение и ставит теорию выше жизни.",
            example = "Facts meant nothing to the stubborn ideologue, who loved only his political theory.",
            exampleNative = "Факты ничего не значили для упрямого ideologue, любившего лишь свою политическую теорию.",
            pos = "noun", semanticGroup = "politics_theory",
            fillInBlankExclusions = listOf(33101L),
            fillInBlankDistractors = listOf("pragmatist", "sceptic", "realist", "mercenary", "vassal", "hedonist", "gourmet", "gambler", "pirate", "peasant", "blacksmith", "goldsmith", "bodyguard", "innkeeper", "huntsman", "gardener", "sailor"),
            quizConflicts = listOf(33122L, 33101L)),

        // ── politics_diplomacy (5) ────────────────────────────────────────

        WordEntity(id = 33106, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "rapprochement", transliteration = "[ˌræprɒʃˈmɑ̃]", translation = "сближение (восстановление отношений)",
            definition = "A renewal of friendly ties between two states after a period of coldness.",
            definitionNative = "Постепенное возвращение доверия и дружбы между странами, которые враждовали.",
            example = "After decades of silence, gifts and letters brought a slow rapprochement between the two courts.",
            exampleNative = "После десятилетий молчания подарки и письма привели к медленному rapprochement двух дворов.",
            pos = "noun", semanticGroup = "politics_diplomacy",
            fillInBlankExclusions = listOf(33107L, 33108L),
            fillInBlankDistractors = listOf("rift", "feud", "rivalry", "schism", "blockade", "embargo", "boycott", "vendetta", "standoff", "stalemate", "conflict", "clash", "quarrel", "duel", "misunderstanding", "separation", "collision", "divorce"),
            quizConflicts = listOf(33107L, 33108L)),

        WordEntity(id = 33107, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "detente", transliteration = "[deɪˈtɑnt]", translation = "разрядка напряжённости",
            definition = "An easing of strained relations, especially between hostile powers.",
            definitionNative = "Время, когда враждующие державы смягчают тон и перестают грозить друг другу войной.",
            example = "The royal wedding brought a brief detente, and both hostile kingdoms pulled back their troops.",
            exampleNative = "Королевская свадьба принесла короткую detente, и оба враждующих королевства отвели войска.",
            pos = "noun", semanticGroup = "politics_diplomacy",
            fillInBlankExclusions = listOf(33106L, 33108L),
            quizConflicts = listOf(33106L, 33108L),
            fillInBlankDistractors = listOf("siege", "blockade", "feud", "vendetta", "crusade", "invasion", "rivalry", "conflict", "raid", "duel", "battle", "massacre", "bombardment", "ambush", "onslaught")),

        WordEntity(id = 33108, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "entente", transliteration = "[ɑnˈtɑnt]", translation = "дружественная договорённость (между державами)",
            definition = "A friendly understanding between two governments that stops short of a treaty.",
            definitionNative = "Взаимное обещание двух правительств действовать сообща, данное без подписанных бумаг.",
            example = "The two kings signed nothing; their friendly entente rested on trust alone.",
            exampleNative = "Два короля ничего не подписали: их дружеская entente держалась на одном доверии.",
            pos = "noun", semanticGroup = "politics_diplomacy",
            fillInBlankExclusions = listOf(33106L, 33107L),
            fillInBlankDistractors = listOf("ultimatum", "embargo", "communique", "annexation", "blockade", "feud", "siege", "decree", "tribunal", "parliament", "embassy", "army", "dynasty", "coronation", "declaration", "chancellor", "courtier", "palace"),
            quizConflicts = listOf(33106L, 33107L, 33109L)),

        WordEntity(id = 33109, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "communique", transliteration = "[kəˌmjunəˈkeɪ]", translation = "коммюнике (официальное заявление)",
            definition = "An official written statement issued after a meeting between governments.",
            definitionNative = "Совместное сообщение для прессы, которое правительства публикуют после встречи.",
            example = "After the talks, the two kings issued a joint communique, which heralds read aloud.",
            exampleNative = "После переговоров два короля выпустили совместное communique, которое глашатаи зачитали вслух.",
            pos = "noun", semanticGroup = "politics_diplomacy", fillInBlankExclusions = listOf(33106L, 33107L, 33108L, 33110L, 33125L),
            fillInBlankDistractors = listOf("embassy", "truce", "siege", "rivalry", "garrison", "conquest", "invasion", "rebellion", "fiefdom", "dynasty", "coronation", "banquet", "feast", "parade", "marriage", "tournament", "expedition", "hunt"),
            quizConflicts = listOf(33120L, 33108L, 33125L)),

        WordEntity(id = 33110, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "plenipotentiary", transliteration = "[ˌplɛnəpəˈtɛnʃiˌɛri]", translation = "полномочный представитель",
            definition = "An envoy who holds the full authority of his government to act and sign.",
            definitionNative = "Посланник, который вправе сам решать и подписывать всё от имени правителя.",
            example = "The king sent a plenipotentiary with full power to sign the peace treaty for him.",
            exampleNative = "Король отправил plenipotentiary с полным правом подписать за него мирный договор.",
            pos = "noun", semanticGroup = "politics_diplomacy", fillInBlankExclusions = listOf(33101L, 33106L, 33107L, 33109L, 33119L),
            fillInBlankDistractors = listOf("hostage", "captive", "fugitive", "prisoner", "bodyguard", "falconer", "jester", "minstrel", "juggler", "blacksmith", "gardener", "tailor", "shepherd", "coachman", "cook", "peasant"),
            quizConflicts = listOf(33123L)),

        // ── politics_forms_of_rule (5) ────────────────────────────────────

        WordEntity(id = 33111, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "tyranny", transliteration = "[ˈtɪrəni]", translation = "тирания (жестокое единовластие)",
            definition = "Cruel and absolute rule by one person who answers to no law or court.",
            definitionNative = "Правление, которое держит всех в страхе и не подчиняется ни закону, ни суду.",
            example = "The people rose against the cruel king and ended years of tyranny.",
            exampleNative = "Народ восстал против жестокого короля и положил конец годам tyranny.",
            pos = "noun", semanticGroup = "politics_forms_of_rule",
            fillInBlankExclusions = listOf(33112L, 33113L),
            quizConflicts = listOf(33120L, 33124L, 33112L, 33113L, 33114L, 33115L, 33119L),
            fillInBlankDistractors = listOf("democracy", "diplomacy", "statecraft", "freedom", "equality", "justice", "friendship", "wealth", "education", "tourism", "leisure", "generosity", "hospitality", "humour", "politeness")),

        WordEntity(id = 33112, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "autocracy", transliteration = "[ɔˈtɑkrəsi]", translation = "автократия (единоличное правление)",
            definition = "A system in which one ruler holds total power, unchecked by parliament or law.",
            definitionNative = "Порядок, при котором вся страна подчиняется воле лидера, а парламент и законы ему не помеха.",
            example = "The king abolished the council and ruled alone, turning the realm into a pure autocracy.",
            exampleNative = "Король упразднил совет и правил один, превратив страну в чистую autocracy.",
            pos = "noun", semanticGroup = "politics_forms_of_rule",
            fillInBlankExclusions = listOf(33111L, 33113L),
            fillInBlankDistractors = listOf("democracy", "republic", "meritocracy", "federation", "confederation", "ochlocracy", "parliament", "commune", "cooperative", "wilderness", "desert", "monastery", "marketplace", "sanctuary", "swamp", "vineyard", "museum", "harbour"),
            quizConflicts = listOf(33124L, 33104L, 33111L, 33113L, 33114L, 33115L, 33119L)),

        WordEntity(id = 33113, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "despotism", transliteration = "[ˈdɛspəˌtɪzəm]", translation = "деспотизм (произвол правителя)",
            definition = "Government by a ruler who acts on personal will, ignoring rights and custom.",
            definitionNative = "Порядок, при котором монарх делает что хочет и не считается ни с подданными, ни с законом, ни с обычаями.",
            example = "Jailing subjects on a whim, the emperor slid into cruel despotism.",
            exampleNative = "Бросая подданных в тюрьму по прихоти, император скатился в жестокий despotism.",
            pos = "noun", semanticGroup = "politics_forms_of_rule",
            fillInBlankExclusions = listOf(33111L, 33112L),
            fillInBlankDistractors = listOf("democracy", "diplomacy", "statecraft", "neutrality", "equality", "pacifism", "tolerance", "justice", "harmony", "friendship", "hospitality", "prosperity", "charity", "modesty", "generosity", "humility", "chivalry", "compassion"),
            quizConflicts = listOf(33120L, 33124L, 33111L, 33112L, 33114L, 33115L, 33119L)),

        WordEntity(id = 33114, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "ochlocracy", transliteration = "[ɒkˈlɒkrəsi]", translation = "охлократия (власть толпы)",
            definition = "Mob rule — government driven by the passions of the unruly crowd.",
            definitionNative = "Состояние страны, когда решения диктуют страсти разъярённой улицы, а не закон.",
            example = "When the angry mob seized the palace and made the laws, order gave way to ochlocracy.",
            exampleNative = "Когда разъярённая толпа захватила дворец и стала издавать законы, порядок сменился ochlocracy.",
            pos = "noun", semanticGroup = "politics_forms_of_rule",
            fillInBlankExclusions = listOf(33115L),
            fillInBlankDistractors = listOf("monarchy", "meritocracy", "aristocracy", "bureaucracy", "theocracy", "autocracy", "plutocracy", "gerontocracy", "feudalism", "vassalage", "diplomacy", "statecraft", "neutrality", "harmony", "prosperity", "tranquillity", "stability", "discipline"),
            quizConflicts = listOf(33112L, 33113L, 33115L, 33111L)),

        WordEntity(id = 33115, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "kleptocracy", transliteration = "[klɛpˈtɑkrəsi]", translation = "клептократия (власть воров)",
            definition = "Rule by leaders who use public office mainly to steal from the treasury.",
            definitionNative = "Правление, при котором руководители используют пост в основном для расхищения казны.",
            example = "The ministers robbed the treasury so openly that the kingdom became a kleptocracy.",
            exampleNative = "Министры грабили казну так открыто, что королевство стало kleptocracy.",
            pos = "noun", semanticGroup = "politics_forms_of_rule",
            fillInBlankExclusions = listOf(33114L),
            quizConflicts = listOf(33124L, 33111L, 33112L, 33113L, 33114L),
            fillInBlankDistractors = listOf("meritocracy", "theocracy", "matriarchy", "federation", "confederation", "satrapy", "superpower", "utopia", "paradise", "sanctuary", "desert", "wilderness", "monastery", "battlefield", "peninsula")),

        // ── politics_archaic (5) ──────────────────────────────────────────

        WordEntity(id = 33116, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "fiefdom", transliteration = "[ˈfifdəm]", translation = "феод (владение вассала)",
            definition = "Land granted by a lord to a vassal in return for service and loyalty.",
            definitionNative = "Земля, которую сеньор давал рыцарю за службу и верность.",
            example = "The king rewarded the loyal knight with a fiefdom of three villages and a mill.",
            exampleNative = "Король наградил верного рыцаря fiefdom из трёх деревень и мельницы.",
            pos = "noun", semanticGroup = "politics_archaic",
            fillInBlankExclusions = listOf(33117L, 33118L),
            fillInBlankDistractors = listOf("treaty", "decree", "communique", "junta", "parliament", "siege", "crown", "medal", "banquet", "tournament", "feast", "sword", "helmet", "shield", "dagger", "goblet", "saddle", "necklace"),
            quizConflicts = listOf(33104L, 33117L, 33118L)),

        WordEntity(id = 33117, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "satrapy", transliteration = "[ˈseɪtrəpi]", translation = "сатрапия (провинция Персии)",
            definition = "A province of the old Persian empire, ruled by a governor for the king.",
            definitionNative = "Область древней державы на Востоке, где от имени царя правил наместник.",
            example = "The Persian king sent a trusted governor to rule each distant satrapy.",
            exampleNative = "Персидский царь посылал надёжного наместника править каждой далёкой satrapy.",
            pos = "noun", semanticGroup = "politics_archaic",
            fillInBlankExclusions = listOf(33116L, 33118L),
            quizConflicts = listOf(33104L, 33116L),
            fillInBlankDistractors = listOf("treaty", "junta", "parliament", "dynasty", "throne", "communique", "demarche", "rebellion", "coronation", "caravan", "temple", "shrine", "pyramid", "orchard", "ocean", "planet", "star")),

        WordEntity(id = 33118, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "vassalage", transliteration = "[ˈvæsəlɪʤ]", translation = "вассальная зависимость",
            definition = "The bound state of a lesser lord who owes service and loyalty to a greater one.",
            definitionNative = "Положение младшего сеньора, который обязан старшему службой и верностью.",
            example = "Kneeling before the king, the duke swore loyalty and accepted vassalage for life.",
            exampleNative = "Преклонив колени перед королём, герцог поклялся в верности и принял пожизненную vassalage.",
            pos = "noun", semanticGroup = "politics_archaic",
            fillInBlankExclusions = listOf(33116L, 33117L),
            fillInBlankDistractors = listOf("independence", "sovereignty", "neutrality", "tyranny", "despotism", "autocracy", "anarchy", "treason", "rebellion", "mutiny", "rivalry", "hostility", "revenge", "victory", "liberty", "freedom", "idleness"),
            quizConflicts = listOf(33116L)),

        WordEntity(id = 33119, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "potentate", transliteration = "[ˈpoʊtənˌteɪt]", translation = "властитель (могущественный правитель)",
            definition = "A mighty ruler, especially one of an old eastern realm with absolute power.",
            definitionNative = "Тот, перед кем дрожит целое царство: его слово — закон для всех.",
            example = "The eastern potentate ruled a vast empire and received ambassadors on a golden throne.",
            exampleNative = "Восточный potentate правил огромной империей и принимал послов на золотом троне.",
            pos = "noun", semanticGroup = "politics_archaic", fillInBlankExclusions = listOf(33101L, 33105L, 33110L, 33116L, 33117L, 33118L, 33120L),
            fillInBlankDistractors = listOf("vassal", "diplomat", "courier", "scribe", "merchant", "trader", "hermit", "pilgrim", "monk", "minstrel", "beggar", "peasant", "shepherd", "craftsman", "nomad", "juggler", "fisherman", "weaver"),
            quizConflicts = listOf(33112L, 33113L, 33111L)),

        WordEntity(id = 33120, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "diktat", transliteration = "[dɪkˈtɑt]", translation = "диктат (навязанное условие)",
            definition = "A harsh order forced upon a defeated party with no room for any discussion.",
            definitionNative = "Жёсткое требование победителя, которое побеждённый не вправе обсуждать.",
            example = "It was no fair treaty but a diktat the victors forced on the beaten king.",
            exampleNative = "Это был не честный договор, а diktat, который победители навязали разбитому королю.",
            pos = "noun", semanticGroup = "politics_archaic", fillInBlankExclusions = listOf(33109L, 33116L, 33117L, 33118L, 33119L, 33125L),
            quizConflicts = listOf(33113L, 33109L, 33125L, 33111L),
            fillInBlankDistractors = listOf("consensus", "debate", "privilege", "favour", "courtesy", "handshake", "reward", "gift", "toast", "banquet", "ballad", "souvenir", "blessing", "compliment", "poem")),

        // ── politics_rhetoric (5) ─────────────────────────────────────────

        WordEntity(id = 33121, setId = 331, languagePair = "en-ru", rarity = "EPIC",
            original = "suffrage", transliteration = "[ˈsəfrɪʤ]", translation = "избирательное право",
            definition = "The legal right of a citizen to take part in elections by casting a vote.",
            definitionNative = "Возможность каждого гражданина голосовать и решать, кто будет у власти.",
            example = "Universal suffrage gave every adult in the island republic a vote.",
            exampleNative = "Всеобщее suffrage дало голос каждому взрослому жителю островной республики.",
            pos = "noun", semanticGroup = "politics_rhetoric", fillInBlankExclusions = listOf(33122L, 33124L, 33125L),
            fillInBlankDistractors = listOf("conscription", "taxation", "healthcare", "disarmament", "employment", "despotism", "poverty", "hunger", "famine", "harmony", "silence", "grief", "joy", "praise", "gratitude", "boredom", "admiration", "tourism")),

        WordEntity(id = 33122, setId = 331, languagePair = "en-ru", rarity = "EPIC",
            original = "partisanship", transliteration = "[ˈpɑrtəzənˌʃɪp]", translation = "партийная предвзятость",
            definition = "Blind loyalty to your own political side that blocks fair judgement.",
            definitionNative = "Слепая верность своему лагерю, мешающая судить честно.",
            example = "Fierce partisanship split the council: nobody would back a good idea from the other side.",
            exampleNative = "Яростная partisanship расколола совет: никто не хотел поддержать хорошую идею другой стороны.",
            pos = "noun", semanticGroup = "politics_rhetoric", fillInBlankExclusions = listOf(33102L, 33121L, 33124L, 33125L),
            fillInBlankDistractors = listOf("impartiality", "neutrality", "objectivity", "diplomacy", "statecraft", "cooperation", "tolerance", "unity", "harmony", "courtesy", "hospitality", "modesty", "generosity", "humility", "compassion", "curiosity", "politeness", "patience"),
            quizConflicts = listOf(33105L, 33102L)),

        WordEntity(id = 33123, setId = 331, languagePair = "en-ru", rarity = "EPIC",
            original = "plenary", transliteration = "[ˈplinəri]", translation = "пленарный (общий, в полном составе)",
            definition = "Attended by every member who has the right to be there.",
            definitionNative = "Такой, на который собираются все участники, а не только их часть.",
            example = "All three hundred members came to the plenary session in the great hall.",
            exampleNative = "Все триста членов пришли на plenary заседание в большом зале.",
            pos = "adjective", semanticGroup = "politics_rhetoric",
            quizConflicts = listOf(33110L),
            fillInBlankDistractors = listOf("individual", "partial", "personal", "solitary", "intimate", "cancelled", "unattended", "deserted", "empty", "abandoned", "imaginary", "tiny", "solo", "lonely", "dental")),

        WordEntity(id = 33124, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "junta", transliteration = "[ˈhʊntə]", translation = "хунта (военное правительство)",
            definition = "A small group of military officers who seize power and rule a country together.",
            definitionNative = "Кучка офицеров, которые силой захватили власть и вместе командуют страной.",
            example = "In the novel, a junta of five generals seizes the island and locks up its king.",
            exampleNative = "В романе junta из пяти генералов захватывает остров и сажает под замок его короля.",
            pos = "noun", semanticGroup = "politics_rhetoric", fillInBlankExclusions = listOf(33101L, 33105L, 33111L, 33112L, 33113L, 33114L, 33115L, 33119L, 33121L, 33122L, 33125L),
            fillInBlankDistractors = listOf("republic", "satrapy", "fiefdom", "treaty", "communique", "coronation", "parade", "monument", "portrait", "biography", "manuscript", "diary", "legend", "speech", "uniform", "medal", "funeral", "banquet"),
            quizConflicts = listOf(33112L, 33113L, 33115L, 33111L)),

        WordEntity(id = 33125, setId = 331, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "demarche", transliteration = "[deɪˈmɑrʃ]", translation = "демарш (дипломатический жест)",
            definition = "A formal diplomatic step taken by one government to protest to another.",
            definitionNative = "Официальный шаг, которым одно правительство выражает протест другому.",
            example = "The envoy delivered a formal demarche, protesting the seizure of his king's ships.",
            exampleNative = "Посланник совершил официальный demarche, протестуя против захвата кораблей своего короля.",
            pos = "noun", semanticGroup = "politics_rhetoric", fillInBlankExclusions = listOf(33109L, 33121L, 33122L, 33124L),
            fillInBlankDistractors = listOf("alliance", "truce", "garrison", "coronation", "ceremony", "tournament", "parade", "banquet", "dowry", "marriage", "wedding", "friendship", "uniform", "gown", "dinner", "portrait", "compliment", "curtsy"),
            quizConflicts = listOf(33120L, 33109L)),
    )
}
