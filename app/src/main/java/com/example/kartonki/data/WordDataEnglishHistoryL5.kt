package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — История (level 5, носитель языка).
 *
 * Set 313: «История: носитель языка» — академическая историография,
 * редкая терминология и архаика (C2+).
 *
 * Распределение редкости: 23 LEGENDARY + 2 EPIC — два смежных уровня шкалы.
 *
 * Дополняет уже существующие сеты темы «История»:
 *   - Set 31  (WordDataEnglish.kt)         — L2 UNCOMMON.
 *   - Set 217 (WordDataEnglishExpanded.kt) — L2-L3 UNCOMMON/RARE.
 *   - Set 306 (WordDataEnglishHistory2.kt) — L1 COMMON/UNCOMMON.
 *
 * Слова setId=313 не пересекаются ни с одним из этих наборов (проверено grep).
 *
 * SemanticGroups (5 × 5):
 *   history_archaic_periods    — merovingian, antonine, flavian, ottonian, carolingian
 *   history_archaic_terms      — jacquerie, manumission, simony, attainder, regicide
 *   history_dignitaries        — exarchate, margrave, seneschal, condottiere, antipope
 *   history_documents          — cartulary, capitulary, bulla, concordat, interdict
 *   history_historiography     — hagiography, prosopography, epigraphy, diplomatics, annalistic
 *
 * Word IDs: 31301..31325 (setId × 100 + position).
 */
object WordDataEnglishHistoryL5 {

    val sets: List<WordSetEntity> = listOf(
        WordSetEntity(
            id = 313, name = "История",
            description = "Академическая историография: редкая терминология и архаика",
            languagePair = "en-ru",
            orderIndex = 133,
            topic = "История", level = 5),
    )

    val words: List<WordEntity> = listOf(

        // ── history_archaic_periods (5) ───────────────────────────────────

        WordEntity(id = 31301, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Merovingian", transliteration = "[ˌmɛrəˈvɪnʤiən]", translation = "меровингский (династия первых франкских королей)",
            definition = "Of the long-haired Frankish kings who ruled before Charlemagne's family rose.",
            definitionNative = "Относящийся к роду Хлодвига — длинноволосым правителям до эпохи Карла Великого.",
            example = "Long before Charlemagne, the Merovingian king Clovis united the Franks.",
            exampleNative = "Задолго до Карла Великого Merovingian король Хлодвиг объединил франков.",
            pos = "adjective", semanticGroup = "history_archaic_periods",
            fillInBlankExclusions = listOf(31302L, 31303L, 31304L, 31305L),
            fillInBlankDistractors = listOf("Norman", "Viking", "Byzantine", "Plantagenet", "Habsburg", "Hungarian", "Tudor", "Ottoman", "Persian", "Aztec", "Mongol", "Babylonian", "Egyptian", "Sumerian", "Hittite", "Inca", "Spanish", "Danish", "Scottish"),
            quizConflicts = listOf(31304L, 31305L)),

        WordEntity(id = 31302, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Antonine", transliteration = "[ˈæntəˌnaɪn]", translation = "антонинский (период римских императоров)",
            definition = "Of the second-century Roman dynasty that included Marcus Aurelius and Commodus.",
            definitionNative = "Относящийся к роду Марка Аврелия, правившему державой на Тибре во II веке.",
            example = "Marcus Aurelius, the philosopher emperor, belonged to the Antonine dynasty.",
            exampleNative = "Марк Аврелий, император-философ, принадлежал к Antonine династии.",
            pos = "adjective", semanticGroup = "history_archaic_periods",
            fillInBlankExclusions = listOf(31301L, 31303L, 31304L, 31305L),
            fillInBlankDistractors = listOf("Ptolemaic", "Seleucid", "Merovingian", "Carolingian", "Capetian", "Plantagenet", "Tudor", "Ottoman", "Habsburg", "Ming", "Romanov", "Bourbon", "Stuart", "Mughal", "Windsor", "Han", "Qing", "Safavid"),
            quizConflicts = listOf(31303L)),

        WordEntity(id = 31303, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Flavian", transliteration = "[ˈfleɪviən]", translation = "флавианский (династия Веспасиана)",
            definition = "Linked to the family of Vespasian and Titus — first-century rulers of Rome.",
            definitionNative = "Связанный с родом Тита, при котором в Риме построили Колизей.",
            example = "Vespasian and his sons Titus and Domitian were the three Flavian emperors of Rome.",
            exampleNative = "Веспасиан и его сыновья Тит и Домициан были тремя Flavian императорами Рима.",
            pos = "adjective", semanticGroup = "history_archaic_periods",
            fillInBlankExclusions = listOf(31301L, 31302L, 31304L, 31305L),
            fillInBlankDistractors = listOf("Ptolemaic", "Macedonian", "Byzantine", "Carolingian", "Merovingian", "Persian", "Ottoman", "Habsburg", "Tudor", "Egyptian", "Chinese", "Mongol", "Mughal", "Japanese", "Russian", "Austrian", "Ethiopian"),
            quizConflicts = listOf(31302L)),

        WordEntity(id = 31304, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Ottonian", transliteration = "[ɔˈtoʊniən]", translation = "оттоновский (династия германских королей)",
            definition = "Tied to a tenth-century German royal family that revived the western empire.",
            definitionNative = "Относящийся к немецкому правящему дому X века, возродившему западную империю.",
            example = "In tenth-century Germany, Ottonian rulers revived the empire of Charlemagne.",
            exampleNative = "В Германии X века Ottonian правители возродили империю Карла Великого.",
            pos = "adjective", semanticGroup = "history_archaic_periods",
            fillInBlankExclusions = listOf(31301L, 31302L, 31303L, 31305L),
            fillInBlankDistractors = listOf("Habsburg", "Bourbon", "Tudor", "Stuart", "Viking", "Romanov", "Ottoman", "Aztec", "Mongol", "Babylonian", "Persian", "Egyptian", "Mughal", "Hittite", "Sumerian", "Inca", "Phoenician", "Ptolemaic", "Etruscan"),
            quizConflicts = listOf(31305L, 31301L)),

        WordEntity(id = 31305, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "Carolingian", transliteration = "[ˌkærəˈlɪnʤiən]", translation = "каролингский (династия Карла Великого)",
            definition = "Of the line of Charlemagne — the Frankish kings who ruled much of western Europe.",
            definitionNative = "Связанный с родом, правившим большей частью Западной Европы около 800 года.",
            example = "At Charlemagne's court in Aachen, Carolingian scholars revived the study of Latin.",
            exampleNative = "При дворе Карла Великого в Ахене Carolingian учёные возродили изучение латыни.",
            pos = "adjective", semanticGroup = "history_archaic_periods",
            fillInBlankExclusions = listOf(31301L, 31302L, 31303L, 31304L),
            fillInBlankDistractors = listOf("Tudor", "Habsburg", "Elizabethan", "Ottoman", "Persian", "Etruscan", "Aztec", "Victorian", "Babylonian", "Mongol", "Confucian", "Egyptian", "Soviet", "Mughal", "Phoenician", "Sumerian", "Edwardian", "Hittite"),
            quizConflicts = listOf(31304L, 31301L)),

        // ── history_archaic_terms (5) ─────────────────────────────────────

        WordEntity(id = 31306, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "jacquerie", transliteration = "[ʒækˈri]", translation = "жакерия (крестьянский бунт)",
            definition = "A peasant uprising against feudal lords — fields and manors set ablaze.",
            definitionNative = "Восстание французской деревни против сеньоров — усадьбы в огне.",
            example = "Nobles crushed the jacquerie, a revolt of hungry French peasants.",
            exampleNative = "Знать подавила jacquerie — восстание голодных французских крестьян.",
            pos = "noun", semanticGroup = "history_archaic_terms",
            fillInBlankExclusions = listOf(31307L, 31308L, 31309L, 31310L),
            fillInBlankDistractors = listOf("crusade", "inquisition", "cavalry", "garrison", "monarchy", "guild", "coronation", "tournament", "pilgrimage", "armada", "banquet", "monastery", "fortress", "truce", "procession", "dynasty", "parliament", "plague", "armistice"),
            quizConflicts = listOf(31310L)),

        WordEntity(id = 31307, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "manumission", transliteration = "[ˌmænjʊˈmɪʃən]", translation = "манумиссия (освобождение раба)",
            definition = "The legal release of a slave by the master — a written act of freedom.",
            definitionNative = "Юридический акт, по которому хозяин отпускал невольника на волю.",
            example = "A Roman slave who received manumission became a free man.",
            exampleNative = "Римский раб, получивший manumission, становился свободным человеком.",
            pos = "noun", semanticGroup = "history_archaic_terms",
            fillInBlankExclusions = listOf(31306L, 31308L, 31309L, 31310L),
            fillInBlankDistractors = listOf("punishment", "condemnation", "supervision", "tuition", "hospitality", "correspondence", "medication", "vaccination", "inspiration", "criticism", "surgery", "treatment", "applause", "ammunition", "sympathy", "nourishment", "encouragement")),

        WordEntity(id = 31308, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "simony", transliteration = "[ˈsaɪməni]", translation = "симония (продажа церковных должностей)",
            definition = "The sin of buying or selling sacred offices — bishop's seats traded for gold.",
            definitionNative = "Грех торговли духовным саном — например, когда епископскую кафедру уступали за золото.",
            example = "The bishop was accused of simony after he sold church offices for gold.",
            exampleNative = "Епископа обвинили в simony после того, как он продал церковные должности за золото.",
            pos = "noun", semanticGroup = "history_archaic_terms",
            fillInBlankExclusions = listOf(31306L, 31307L, 31309L, 31310L),
            fillInBlankDistractors = listOf("blasphemy", "witchcraft", "sorcery", "adultery", "gluttony", "piracy", "arson", "treason", "perjury", "espionage", "forgery", "cowardice", "idleness", "regicide", "murder", "plagiarism", "drunkenness", "burglary")),

        WordEntity(id = 31309, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "attainder", transliteration = "[əˈteɪndər]", translation = "лишение прав состояния (по приговору)",
            definition = "An old legal penalty stripping a convicted traitor of name, lands and noble title.",
            definitionNative = "Старинная кара: у осуждённого за измену отнимали честное имя, земли и титул.",
            example = "Through an act of attainder, Parliament stripped the traitor of his lands and title.",
            exampleNative = "Актом об attainder парламент отобрал у изменника земли и титул.",
            pos = "noun", semanticGroup = "history_archaic_terms",
            fillInBlankExclusions = listOf(31306L, 31307L, 31308L, 31310L),
            quizConflicts = listOf(31320L),
            fillInBlankDistractors = listOf("worship", "devotion", "kindness", "charity", "faith", "friendship", "generosity", "love", "hospitality", "gratitude", "vandalism", "archery", "gardening", "arithmetic", "cookery", "astronomy")),

        WordEntity(id = 31310, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "regicide", transliteration = "[ˈrɛʤəˌsaɪd]", translation = "цареубийство",
            definition = "The killing of a reigning king — a crime that shook every old kingdom.",
            definitionNative = "Преступление, при котором лишают жизни правящего монарха.",
            example = "Those who had voted to execute the king were later charged with regicide.",
            exampleNative = "Тех, кто голосовал за казнь короля, позже обвинили в regicide.",
            pos = "noun", semanticGroup = "history_archaic_terms",
            fillInBlankExclusions = listOf(31306L, 31307L, 31308L, 31309L),
            quizConflicts = listOf(31306L),
            fillInBlankDistractors = listOf("espionage", "perjury", "witchcraft", "kidnapping", "piracy", "forgery", "smuggling", "arson", "burglary", "fraud", "simony", "theft", "trespassing", "adultery", "plagiarism", "shoplifting", "vandalism")),

        // ── history_dignitaries (5) ───────────────────────────────────────

        WordEntity(id = 31311, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "exarchate", transliteration = "[ɛɡˈzɑrkeɪt]", translation = "экзархат (византийская провинция)",
            definition = "A distant Byzantine province ruled by a viceroy on behalf of the emperor.",
            definitionNative = "Отдалённое владение Константинополя, которым от имени императора правил наместник.",
            example = "From Ravenna, the emperor's viceroy governed the Byzantine exarchate in Italy.",
            exampleNative = "Из Равенны наместник императора управлял византийским exarchate в Италии.",
            pos = "noun", semanticGroup = "history_dignitaries",
            fillInBlankExclusions = listOf(31312L, 31313L, 31314L, 31315L),
            fillInBlankDistractors = listOf("dynasty", "guild", "cathedral", "amphitheatre", "aqueduct", "marketplace", "library", "orchestra", "vineyard", "lighthouse", "bathhouse", "hospital", "embassy", "shipyard", "calendar", "mosaic", "alphabet", "orphanage"),
            quizConflicts = listOf(31312L)),

        WordEntity(id = 31312, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "margrave", transliteration = "[ˈmɑrɡreɪv]", translation = "маркграф (правитель пограничной марки)",
            definition = "A medieval lord set to guard a dangerous border province of the empire.",
            definitionNative = "Средневековый владыка, поставленный охранять опасную окраину империи.",
            example = "As margrave, he ruled a border province and guarded it against invaders.",
            exampleNative = "Будучи margrave, он правил пограничной провинцией и охранял её от захватчиков.",
            pos = "noun", semanticGroup = "history_dignitaries",
            fillInBlankExclusions = listOf(31311L, 31313L, 31314L, 31315L),
            quizConflicts = listOf(31313L, 31314L, 31311L),
            fillInBlankDistractors = listOf("treasurer", "squire", "cupbearer", "falconer", "chaplain", "butler", "jester", "minstrel", "physician", "librarian", "scribe", "tutor", "astronomer", "apprentice", "gardener", "blacksmith")),

        WordEntity(id = 31313, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "seneschal", transliteration = "[ˈsɛnəʃəl]", translation = "сенешаль (управляющий двором)",
            definition = "A medieval steward who ran the household and lands of a great lord.",
            definitionNative = "Средневековый слуга высокого ранга, ведавший хозяйством и землями знатного господина.",
            example = "The lord's seneschal managed his household, servants and accounts while he was at war.",
            exampleNative = "Пока лорд был на войне, его seneschal управлял домом, слугами и счетами.",
            pos = "noun", semanticGroup = "history_dignitaries",
            fillInBlankExclusions = listOf(31311L, 31312L, 31314L, 31315L),
            fillInBlankDistractors = listOf("falconer", "armourer", "huntsman", "minstrel", "jester", "archer", "blacksmith", "physician", "barber", "astrologer", "executioner", "coachman", "swordsmith", "tutor", "trumpeter", "gardener", "confessor", "stonemason", "tailor"),
            quizConflicts = listOf(31312L, 31314L)),

        WordEntity(id = 31314, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "condottiere", transliteration = "[ˌkɑndəˈtjɛri]", translation = "кондотьер (наёмный военачальник)",
            definition = "An Italian mercenary captain who hired out his troops to warring cities.",
            definitionNative = "Итальянский командир, за плату водивший свои отряды на войну между городами.",
            example = "The Italian city hired a condottiere and his mercenaries to fight its enemies.",
            exampleNative = "Итальянский город нанял condottiere и его наёмников, чтобы те сражались с врагами.",
            pos = "noun", semanticGroup = "history_dignitaries",
            fillInBlankExclusions = listOf(31311L, 31312L, 31313L, 31315L),
            fillInBlankDistractors = listOf("merchant", "banker", "navigator", "cardinal", "shipbuilder", "goldsmith", "sculptor", "physician", "lawyer", "painter", "minstrel", "philosopher", "composer", "poet", "monk", "cartographer", "tailor", "glassblower", "stonemason", "librarian"),
            quizConflicts = listOf(31312L, 31313L)),

        WordEntity(id = 31315, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "antipope", transliteration = "[ˈæntiˌpoʊp]", translation = "антипапа (соперничающий папа)",
            definition = "A rival claimant to the throne of St Peter, backed by only part of the Church.",
            definitionNative = "Претендент на престол святого Петра, которого признавала лишь часть церкви.",
            example = "Catholics had to choose between the pontiff in Rome and the antipope in Avignon.",
            exampleNative = "Католикам приходилось выбирать между понтификом в Риме и antipope в Авиньоне.",
            pos = "noun", semanticGroup = "history_dignitaries",
            fillInBlankExclusions = listOf(31311L, 31312L, 31313L, 31314L),
            fillInBlankDistractors = listOf("abbess", "abbot", "sultan", "ambassador", "mayor", "judge", "cathedral", "bridge", "jester", "minstrel", "executioner", "goldsmith", "architect", "innkeeper", "physician", "vineyard")),

        // ── history_documents (5) ─────────────────────────────────────────

        WordEntity(id = 31316, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "cartulary", transliteration = "[ˈkɑrtjəˌlɛri]", translation = "картулярий (сборник грамот)",
            definition = "A bound collection of land charters copied for safekeeping in a monastery.",
            definitionNative = "Толстая книга, куда монахи переписывали документы на землю, чтобы те не пропали.",
            example = "The monks copied every land charter into a thick cartulary for safekeeping.",
            exampleNative = "Монахи переписали каждую земельную грамоту в толстый cartulary для сохранности.",
            pos = "noun", semanticGroup = "history_documents",
            fillInBlankExclusions = listOf(31317L, 31318L, 31319L, 31320L),
            fillInBlankDistractors = listOf("bestiary", "hymnal", "missal", "psalter", "almanac", "sermon", "dictionary", "cookbook", "calendar", "novel", "thesaurus", "tapestry", "ballad", "tragedy", "songbook", "textbook"),
            quizConflicts = listOf(31324L, 31317L, 31318L)),

        WordEntity(id = 31317, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "capitulary", transliteration = "[kəˈpɪtjəˌlɛri]", translation = "капитулярий (королевский указ Каролингов)",
            definition = "A royal decree of the Frankish kings, divided into numbered chapters.",
            definitionNative = "Закон франкского правителя, разбитый на нумерованные главы.",
            example = "Charlemagne's new capitulary listed, chapter by chapter, the laws his counts must enforce.",
            exampleNative = "Новый capitulary Карла Великого глава за главой перечислял законы, которые должны были исполнять графы.",
            pos = "noun", semanticGroup = "history_documents",
            fillInBlankExclusions = listOf(31316L, 31318L, 31319L, 31320L),
            quizConflicts = listOf(31320L, 31316L, 31318L, 31319L),
            fillInBlankDistractors = listOf("psalter", "hymnal", "bestiary", "sermon", "epitaph", "chapel", "coronation", "palace", "sword", "hymn", "portrait", "cathedral", "treasury", "tapestry", "crown", "banquet", "ballad", "calendar", "elegy")),

        WordEntity(id = 31318, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "bulla", transliteration = "[ˈbʊlə]", translation = "булла (свинцовая печать)",
            definition = "A round lead seal hung from a medieval pope's letter to prove it was genuine.",
            definitionNative = "Металлический диск на шнуре, подтверждавший подлинность папского письма.",
            example = "A lead bulla on a silk cord proved that the pope's letter was genuine.",
            exampleNative = "Свинцовая bulla на шёлковом шнуре доказывала, что письмо папы подлинное.",
            pos = "noun", semanticGroup = "history_documents",
            fillInBlankExclusions = listOf(31316L, 31317L, 31319L, 31320L),
            fillInBlankDistractors = listOf("sceptre", "crown", "goblet", "dagger", "shield", "helmet", "candlestick", "chandelier", "cannon", "statue", "anchor", "bullet", "pipe", "hinge", "tray", "kettle", "horseshoe", "spoon", "coffin"),
            quizConflicts = listOf(31316L, 31317L, 31319L, 31320L, 31324L)),

        WordEntity(id = 31319, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "concordat", transliteration = "[kənˈkɔrdæt]", translation = "конкордат (договор Святого престола и государства)",
            definition = "A formal treaty between the pope and a state about church matters.",
            definitionNative = "Официальное соглашение между Римом и светской властью о делах церкви.",
            example = "Napoleon signed a concordat with the pope, settling the Church's position in France.",
            exampleNative = "Наполеон подписал с папой concordat, определив положение церкви во Франции.",
            pos = "noun", semanticGroup = "history_documents",
            fillInBlankExclusions = listOf(31316L, 31317L, 31318L, 31320L),
            fillInBlankDistractors = listOf("warrant", "verdict", "lease", "mortgage", "diploma", "manuscript", "cheque", "portrait", "prescription", "receipt", "postcard", "sermon", "painting", "passport", "biography", "timetable", "catalogue", "diary", "menu"),
            quizConflicts = listOf(31320L, 31317L, 31318L)),

        WordEntity(id = 31320, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "interdict", transliteration = "[ˈɪntərˌdɪkt]", translation = "интердикт (церковный запрет)",
            definition = "A papal ban that suspends most sacraments across an entire kingdom.",
            definitionNative = "Кара папы римского: в целом королевстве почти прекращались службы и таинства.",
            example = "The pope lifted the interdict, and priests could say Mass again across the kingdom.",
            exampleNative = "Папа снял interdict, и священники по всему королевству снова могли служить мессу.",
            pos = "noun", semanticGroup = "history_documents",
            fillInBlankExclusions = listOf(31316L, 31317L, 31318L, 31319L),
            fillInBlankDistractors = listOf("sceptre", "crown", "banner", "scroll", "tapestry", "drawbridge", "curtain", "veil", "goblet", "sword", "lid", "anchor", "candlestick", "gate", "chandelier", "trophy", "blindfold", "crate"),
            quizConflicts = listOf(31309L, 31317L, 31318L, 31319L)),

        // ── history_historiography (5) ────────────────────────────────────

        WordEntity(id = 31321, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "hagiography", transliteration = "[ˌhæɡiˈɑɡrəfi]", translation = "агиография (жития святых)",
            definition = "The writing of saints' lives — pious biographies full of miracles and trials.",
            definitionNative = "Жанр благочестивых рассказов о праведниках — с чудесами и испытаниями.",
            example = "In medieval hagiography, saints heal the sick, tame lions and face cruel emperors.",
            exampleNative = "В средневековой hagiography святые исцеляют больных, укрощают львов и противостоят жестоким императорам.",
            pos = "noun", semanticGroup = "history_historiography",
            fillInBlankExclusions = listOf(31322L, 31323L, 31324L),
            quizConflicts = listOf(31322L, 31325L),
            fillInBlankDistractors = listOf("heraldry", "cartography", "calligraphy", "astronomy", "law", "cuisine", "agriculture", "commerce", "metallurgy", "warfare", "falconry", "geometry", "masonry", "navigation", "anatomy", "trade", "diplomacy")),

        WordEntity(id = 31322, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "prosopography", transliteration = "[ˌprɑsəˈpɑɡrəfi]", translation = "просопография (коллективное жизнеописание)",
            definition = "Scholarly study of a group through the lives of all its known members.",
            definitionNative = "Научное изучение группы через биографии всех её известных участников.",
            example = "Using prosopography, she pieced together Roman society from the careers of hundreds of senators.",
            exampleNative = "С помощью prosopography она воссоздала картину римского общества по карьерам сотен сенаторов.",
            pos = "noun", semanticGroup = "history_historiography",
            fillInBlankExclusions = listOf(31321L, 31323L, 31324L),
            fillInBlankDistractors = listOf("stratigraphy", "cartography", "heraldry", "cryptography", "calligraphy", "metallurgy", "astronomy", "botany", "geology", "choreography", "meteorology", "optics", "geometry", "acoustics", "hydraulics", "pharmacology", "anatomy", "photography", "seismology", "oceanography"),
            quizConflicts = listOf(31321L, 31323L, 31324L)),

        WordEntity(id = 31323, setId = 313, languagePair = "en-ru", rarity = "EPIC",
            original = "epigraphy", transliteration = "[ɪˈpɪɡrəfi]", translation = "эпиграфика (изучение надписей)",
            definition = "The scholarly study of inscriptions cut into stone, bronze or temple walls.",
            definitionNative = "Наука о текстах, высеченных в камне, бронзе или на стенах храмов.",
            example = "An expert in epigraphy deciphered the worn inscription on the Roman tombstone.",
            exampleNative = "Специалист по epigraphy расшифровал стёртую надпись на римском надгробии.",
            pos = "noun", semanticGroup = "history_historiography",
            fillInBlankExclusions = listOf(31321L, 31322L, 31324L),
            quizConflicts = listOf(31322L, 31324L),
            fillInBlankDistractors = listOf("cartography", "metallurgy", "ceramics", "botany", "astronomy", "choreography", "ballistics", "zoology", "cardiology", "nutrition", "ecology", "acoustics", "meteorology", "aviation", "pharmacology", "hydraulics", "finance", "oceanography")),

        WordEntity(id = 31324, setId = 313, languagePair = "en-ru", rarity = "LEGENDARY",
            original = "diplomatics", transliteration = "[ˌdɪpləˈmætɪks]", translation = "дипломатика (наука о грамотах)",
            definition = "The scholarly art of judging whether old charters and seals are genuine.",
            definitionNative = "Учёное искусство определять подлинность старинных документов и печатей.",
            example = "Experts in diplomatics compared the seals and wording and proved the charter was forged.",
            exampleNative = "Специалисты по diplomatics сравнили печати и формулировки и доказали, что грамота подделана.",
            pos = "noun", semanticGroup = "history_historiography",
            fillInBlankExclusions = listOf(31321L, 31322L, 31323L),
            fillInBlankDistractors = listOf("economics", "ethics", "ceramics", "logistics", "mathematics", "ballistics", "acoustics", "athletics", "gymnastics", "robotics", "genetics", "aerodynamics", "hydraulics", "obstetrics", "electronics", "optics", "physics", "astronomy"),
            quizConflicts = listOf(31322L, 31323L, 31316L, 31318L)),

        WordEntity(id = 31325, setId = 313, languagePair = "en-ru", rarity = "EPIC",
            original = "annalistic", transliteration = "[ˌænəˈlɪstɪk]", translation = "анналистический (стиль летописания по годам)",
            definition = "Written year by year as bare events — no analysis, just dates and deeds.",
            definitionNative = "Отмечающий события в порядке их дат — сухо, без анализа и выводов.",
            example = "The chronicle's style is strictly annalistic: one dry entry for each year, no commentary.",
            exampleNative = "Стиль этой хроники строго annalistic: одна сухая запись на каждый год, без комментариев.",
            pos = "adjective", semanticGroup = "history_historiography",
            fillInBlankDistractors = listOf("rhetorical", "allegorical", "epic", "philosophical", "lyrical", "satirical", "poetic", "romantic", "theatrical", "conversational", "melodramatic", "sentimental", "humorous", "ornate", "persuasive", "flowery", "playful", "ironic", "comic"),
            quizConflicts = listOf(31321L)),
    )
}
