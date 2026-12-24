package com.example.kartonki.data

import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

/**
 * English vocabulary — set 462.
 * Медицина: внутренние органы и анатомические системы (L3 / RARE + EPIC).
 *
 * Расширение темы «Медицина». Дополняет:
 *   - 3   (L1) — внешние части тела (head, eye, arm, leg).
 *   - 12  (L1) — здоровье и общая медицина.
 *   - 30, 254, 282 (L2) — питание, первая помощь, ощущения.
 *   - 212 (L3) — общая медицина: диагноз, перелом, симптом, опухоль.
 *   - 322 (L4) — клиническая терминология (диагностика, патология).
 *   - 323 (L5) — латинизмы, синдромы, эпонимы.
 *
 * Подтема — анатомия человека: внутренние органы и системы тела.
 * Пять семантических групп по системам организма:
 *   medicine_anatomy_digestive    — liver, pancreas, gallbladder, esophagus, duodenum, intestine
 *   medicine_anatomy_respiratory  — trachea, larynx, pharynx, bronchus, alveolus
 *   medicine_anatomy_circulatory  — artery, vein, aorta, ventricle, capillary
 *   medicine_anatomy_urogenital   — kidney, bladder, urethra, ovary, uterus
 *   medicine_anatomy_endocrine    — thyroid, adrenal, pituitary, gland
 *
 * Дубли atrium/ligament/cartilage/neuron/appendix уже заняты другими сетами
 * (setId=211 architecture, 212 medicine, 354 fitness, 55 science) — исключены.
 *
 * Word IDs: 46201..46225 (setId × 100 + position).
 */
object WordDataEnglishMedicineAnatomy {

    val sets = listOf(
        WordSetEntity(
            id = 462,
            name = "Медицина",
            description = "Внутренние органы и системы тела",
            languagePair = "en-ru",
            orderIndex = 462,
            topic = "Медицина",
            level = 3,
        ),
    )

    val words = listOf(

        // ── medicine_anatomy_digestive (пищеварительная система) ──────────────
        WordEntity(
            id = 46201, original = "liver", transliteration = "[ˈlɪvər]", translation = "печень",
            definition = "The large brown organ on the right side that filters blood and processes nutrients.",
            definitionNative = "Большой бурый орган справа: фильтрует кровь и перерабатывает питательные вещества.",
            example = "Bile is made in the liver and helps the body digest fat.",
            exampleNative = "Жёлчь вырабатывается в liver и помогает организму переваривать жир.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_digestive", fillInBlankExclusions = listOf(46202L, 46203L, 46204L, 46205L, 46206L),
            fillInBlankDistractors = listOf("kidney", "lung", "heart", "bladder", "spleen", "trachea", "larynx", "uterus", "ovary", "thyroid", "brain", "aorta", "windpipe", "throat", "tongue", "spine", "skull"),
            quizConflicts = listOf(46225L, 46217L, 46202L, 46203L)),
        WordEntity(
            id = 46202, original = "pancreas", transliteration = "[ˈpæŋkriəs]", translation = "поджелудочная железа",
            definition = "A flat gland behind the stomach that releases insulin and digestive juices.",
            definitionNative = "Плоский орган в глубине живота: выделяет инсулин и пищеварительный сок.",
            example = "The pancreas makes insulin, the hormone that lowers blood sugar.",
            exampleNative = "Именно pancreas вырабатывает инсулин — гормон, который снижает уровень сахара в крови.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_digestive", fillInBlankExclusions = listOf(46201L, 46203L, 46204L, 46205L, 46206L),
            fillInBlankDistractors = listOf("liver", "kidney", "gallbladder", "bladder", "spleen", "stomach", "heart", "lung", "trachea", "larynx", "uterus", "thyroid", "appendix", "brain", "windpipe", "throat", "spine"),
            quizConflicts = listOf(46222L, 46223L, 46224L, 46225L, 46201L, 46203L, 46205L)),
        WordEntity(
            id = 46203, original = "gallbladder", transliteration = "[ˈɡɔːlblædər]", translation = "жёлчный пузырь",
            definition = "A small pear-shaped sac under the liver that stores bile for digesting fat.",
            definitionNative = "Маленький мешочек под печенью в форме груши: копит сок для переваривания жира.",
            example = "Between meals, bile from the liver is stored in the gallbladder.",
            exampleNative = "Между приёмами пищи жёлчь из печени хранится в gallbladder.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_digestive", fillInBlankExclusions = listOf(46201L, 46202L, 46204L, 46205L, 46206L),
            fillInBlankDistractors = listOf("kidney", "lung", "heart", "spleen", "trachea", "uterus", "larynx", "ovary", "aorta", "thyroid", "brain", "throat", "windpipe", "skull", "spine", "tongue", "eardrum"),
            quizConflicts = listOf(46201L, 46218L, 46202L)),
        WordEntity(
            id = 46204, original = "oesophagus", transliteration = "[ɪˈsɒfəɡəs]", translation = "пищевод",
            definition = "A muscular tube that pushes swallowed food from the throat down to the stomach.",
            definitionNative = "Мышечная трубка: проталкивает проглоченную еду от горла к желудку.",
            example = "Swallowed food travels down the oesophagus to the stomach.",
            exampleNative = "Проглоченная еда движется вниз по oesophagus в желудок.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_digestive", fillInBlankExclusions = listOf(46201L, 46202L, 46203L, 46205L, 46206L),
            fillInBlankDistractors = listOf("aorta", "urethra", "liver", "kidney", "lung", "bladder", "pancreas", "spleen", "gallbladder", "vein", "artery", "spine", "uterus", "thyroid", "ovary", "heart", "skull", "eardrum"),
            quizConflicts = listOf(46208L, 46209L, 46219L, 46205L, 46206L, 46207L)),
        WordEntity(
            id = 46205, original = "duodenum", transliteration = "[ˌdjuːəˈdiːnəm]", translation = "двенадцатиперстная кишка",
            definition = "The short first section of the small bowel where food meets bile and pancreatic juice.",
            definitionNative = "Короткий отдел сразу за желудком: там еда смешивается с жёлчью.",
            example = "After the stomach, food goes straight into the duodenum.",
            exampleNative = "После желудка еда попадает прямо в duodenum.",
            rarity = "EPIC", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_digestive", fillInBlankExclusions = listOf(46201L, 46202L, 46203L, 46204L, 46206L),
            fillInBlankDistractors = listOf("kidney", "liver", "lung", "bladder", "spleen", "trachea", "larynx", "gallbladder", "aorta", "uterus", "heart", "windpipe", "thyroid", "ovary", "brain", "spine", "skull", "urethra"),
            quizConflicts = listOf(46202L, 46204L, 46206L)),
        WordEntity(
            id = 46206, original = "intestine", transliteration = "[ɪnˈtestɪn]", translation = "кишечник",
            definition = "The long coiled tube below the stomach that absorbs nutrients from food.",
            definitionNative = "Длинная свёрнутая трубка под желудком: всасывает питательные вещества из еды.",
            example = "An adult's intestine, several metres long, lies folded in loops inside the belly.",
            exampleNative = "У взрослого intestine длиной в несколько метров уложен петлями внутри живота.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_digestive", fillInBlankExclusions = listOf(46201L, 46202L, 46203L, 46204L, 46205L),
            fillInBlankDistractors = listOf("stomach", "liver", "kidney", "bladder", "pancreas", "spleen", "gallbladder", "appendix", "uterus", "heart", "lung", "trachea", "larynx", "ovary", "thyroid", "tongue", "skull", "throat"),
            quizConflicts = listOf(46204L, 46205L)),

        // ── medicine_anatomy_respiratory (дыхательная система) ────────────────
        WordEntity(
            id = 46207, original = "trachea", transliteration = "[trəˈkiːə]", translation = "трахея",
            definition = "The stiff tube of cartilage rings that carries air from the throat into the lungs.",
            definitionNative = "Жёсткая трубка из хрящевых колец: проводит воздух из горла в лёгкие.",
            example = "Air travels down the trachea before it reaches the lungs.",
            exampleNative = "Воздух проходит вниз по trachea, прежде чем попасть в лёгкие.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_respiratory", fillInBlankExclusions = listOf(46208L, 46209L, 46210L, 46211L),
            fillInBlankDistractors = listOf("aorta", "vein", "artery", "urethra", "intestine", "duodenum", "stomach", "liver", "kidney", "bladder", "spleen", "pancreas", "gallbladder", "uterus", "ovary", "spine", "skull"),
            quizConflicts = listOf(46208L, 46209L, 46210L, 46219L, 46204L)),
        WordEntity(
            id = 46208, original = "larynx", transliteration = "[ˈlærɪŋks]", translation = "гортань",
            definition = "The voice box at the top of the windpipe that vibrates to produce sound.",
            definitionNative = "Орган голоса у самого верха дыхательного горла: вибрирует и создаёт звук.",
            example = "The vocal cords are inside the larynx and vibrate when we speak.",
            exampleNative = "Голосовые связки находятся внутри larynx и вибрируют, когда мы говорим.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_respiratory", fillInBlankExclusions = listOf(46207L, 46209L, 46210L, 46211L),
            fillInBlankDistractors = listOf("lung", "stomach", "skull", "heart", "brain", "spine", "liver", "kidney", "eardrum", "intestine", "spleen", "pancreas", "aorta", "bladder", "nostril", "jaw", "duodenum"),
            quizConflicts = listOf(46209L, 46210L, 46204L, 46207L)),
        WordEntity(
            id = 46209, original = "pharynx", transliteration = "[ˈfærɪŋks]", translation = "глотка",
            definition = "The cavity behind the mouth where food and air paths cross before splitting.",
            definitionNative = "Полость за ртом: там пересекаются пути еды и воздуха, прежде чем разойтись.",
            example = "Both air and food pass through the pharynx on their way down.",
            exampleNative = "И воздух, и еда по пути вниз проходят через pharynx.",
            rarity = "EPIC", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_respiratory", fillInBlankExclusions = listOf(46207L, 46208L, 46210L, 46211L),
            fillInBlankDistractors = listOf("heart", "liver", "kidney", "bladder", "spleen", "pancreas", "aorta", "vein", "artery", "urethra", "gallbladder", "thyroid", "uterus", "ovary", "brain", "spine", "skull", "eardrum"),
            quizConflicts = listOf(46208L, 46210L, 46204L, 46207L)),
        WordEntity(
            id = 46210, original = "bronchus", transliteration = "[ˈbrɒŋkəs]", translation = "бронх",
            definition = "One of the two main airways that branch off the windpipe into each lung.",
            definitionNative = "Один из двух главных воздушных путей: отходит от дыхательного горла к своему лёгкому.",
            example = "The windpipe splits in two, and each bronchus leads into one lung.",
            exampleNative = "Трахея делится надвое, и каждый bronchus ведёт в одно лёгкое.",
            rarity = "EPIC", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_respiratory", fillInBlankExclusions = listOf(46207L, 46208L, 46209L, 46211L),
            fillInBlankDistractors = listOf("kidney", "ovary", "ventricle", "gland", "tonsil", "muscle", "rib", "joint", "tendon", "eardrum", "vertebra", "bladder", "ligament", "eyelid", "elbow", "knee", "ear"),
            quizConflicts = listOf(46208L, 46209L, 46211L, 46207L)),
        WordEntity(
            id = 46211, original = "alveolus", transliteration = "[ælˈviːələs]", translation = "альвеола",
            definition = "A tiny air sac deep in the lungs where oxygen passes into the blood.",
            definitionNative = "Крошечный воздушный мешочек в глубине лёгких: там кислород переходит в кровь.",
            example = "When you breathe in, every tiny alveolus in the lungs fills with air.",
            exampleNative = "На вдохе каждая крошечная alveolus в лёгких наполняется воздухом.",
            rarity = "EPIC", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_respiratory", fillInBlankExclusions = listOf(46207L, 46208L, 46209L, 46210L),
            fillInBlankDistractors = listOf("gland", "artery", "vein", "nerve", "muscle", "bone", "kidney", "ovary", "joint", "tendon", "tonsil", "rib", "bladder", "ventricle", "ligament", "tooth", "eardrum"),
            quizConflicts = listOf(46216L, 46210L)),

        // ── medicine_anatomy_circulatory (кровеносная система) ────────────────
        WordEntity(
            id = 46212, original = "artery", transliteration = "[ˈɑːrtəri]", translation = "артерия",
            definition = "A thick-walled vessel that carries blood away from the heart.",
            definitionNative = "Толстостенный сосуд: несёт кровь от сердца к органам.",
            example = "Each artery in the body carries blood away from the heart.",
            exampleNative = "Каждая artery в организме несёт кровь от сердца.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_circulatory", fillInBlankExclusions = listOf(46213L, 46214L, 46215L, 46216L),
            fillInBlankDistractors = listOf("nerve", "muscle", "bone", "gland", "kidney", "bronchus", "alveolus", "tendon", "ligament", "joint", "ovary", "tonsil", "rib", "tooth", "eardrum", "eyelid", "finger"),
            quizConflicts = listOf(46216L, 46213L, 46214L, 46215L)),
        WordEntity(
            id = 46213, original = "vein", transliteration = "[veɪn]", translation = "вена",
            definition = "A thin-walled vessel that brings blood from the body back to the heart.",
            definitionNative = "Тонкостенный сосуд: возвращает кровь от органов обратно к сердцу.",
            example = "The nurse put the needle into a vein and took a blood sample.",
            exampleNative = "Медсестра ввела иглу в vein и взяла кровь на анализ.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_circulatory", fillInBlankExclusions = listOf(46212L, 46214L, 46215L, 46216L),
            fillInBlankDistractors = listOf("bone", "gland", "tendon", "joint", "ligament", "kidney", "lung", "bladder", "tonsil", "bronchus", "rib", "tooth", "trachea", "larynx", "stomach", "skull", "fingernail"),
            quizConflicts = listOf(46216L, 46212L, 46214L)),
        WordEntity(
            id = 46214, original = "aorta", transliteration = "[eɪˈɔːrtə]", translation = "аорта",
            definition = "The largest vessel in the body, leaving the heart and feeding all major branches.",
            definitionNative = "Самый крупный сосуд в теле: выходит из сердца и питает все главные ветви.",
            example = "Blood leaves the heart through the aorta, the body's largest artery.",
            exampleNative = "Кровь выходит из сердца через aorta — самую крупную артерию организма.",
            rarity = "EPIC", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_circulatory", fillInBlankExclusions = listOf(46212L, 46213L, 46215L, 46216L),
            fillInBlankDistractors = listOf("trachea", "larynx", "pharynx", "bronchus", "urethra", "duodenum", "liver", "kidney", "spleen", "pancreas", "thyroid", "bladder", "uterus", "gallbladder", "ovary", "spine", "pituitary"),
            quizConflicts = listOf(46216L, 46212L, 46213L, 46215L)),
        WordEntity(
            id = 46215, original = "ventricle", transliteration = "[ˈventrɪkəl]", translation = "желудочек сердца",
            definition = "One of the two lower chambers of the heart that pumps blood out under pressure.",
            definitionNative = "Одна из двух нижних камер, которые с силой выталкивают кровь в артерии.",
            example = "A healthy left ventricle pushes blood into the aorta with every beat.",
            exampleNative = "Здоровый левый ventricle при каждом ударе выталкивает кровь в аорту.",
            rarity = "EPIC", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_circulatory", fillInBlankExclusions = listOf(46212L, 46213L, 46214L, 46216L),
            fillInBlankDistractors = listOf("kidney", "lung", "ovary", "bronchus", "tonsil", "eardrum", "nostril", "rib", "shoulder", "hip", "knee", "ankle", "wrist", "thumb", "ear", "eyelid", "elbow"),
            quizConflicts = listOf(46212L, 46214L)),
        WordEntity(
            id = 46216, original = "capillary", transliteration = "[ˈkæpɪleri]", translation = "капилляр",
            definition = "A microscopic vessel where oxygen and nutrients pass from blood into tissue.",
            definitionNative = "Микроскопический сосуд: через него кислород и питательные вещества переходят в ткань.",
            example = "Each capillary is so narrow that red blood cells pass through one by one.",
            exampleNative = "Каждый capillary настолько узкий, что красные клетки крови проходят по нему поодиночке.",
            rarity = "EPIC", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_circulatory", fillInBlankExclusions = listOf(46212L, 46213L, 46214L, 46215L),
            fillInBlankDistractors = listOf("bronchus", "nerve", "gland", "muscle", "tendon", "ligament", "bone", "kidney", "lung", "ventricle", "bladder", "ovary", "tonsil", "rib", "joint", "nostril", "tooth"),
            quizConflicts = listOf(46211L, 46212L, 46213L, 46214L)),

        // ── medicine_anatomy_urogenital (мочеполовая система) ─────────────────
        WordEntity(
            id = 46217, original = "kidney", transliteration = "[ˈkɪdni]", translation = "почка",
            definition = "A bean-shaped organ that cleans waste out of the blood and makes urine.",
            definitionNative = "Бобовидный орган: очищает кровь от отходов и образует мочу.",
            example = "Each kidney cleans the blood and sends urine to the bladder.",
            exampleNative = "Каждая kidney очищает кровь и отправляет мочу в мочевой пузырь.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_urogenital", fillInBlankExclusions = listOf(46218L, 46219L, 46220L, 46221L),
            fillInBlankDistractors = listOf("lung", "ovary", "bronchus", "ventricle", "tonsil", "gland", "alveolus", "nerve", "muscle", "bone", "joint", "tendon", "rib", "eardrum", "ligament", "nostril", "tooth"),
            quizConflicts = listOf(46201L, 46218L, 46219L, 46223L, 46225L)),
        WordEntity(
            id = 46218, original = "bladder", transliteration = "[ˈblædər]", translation = "мочевой пузырь",
            definition = "A stretchy pouch in the lower belly that holds urine until you go to the toilet.",
            definitionNative = "Растяжимый мешочек внизу живота: наполняется, пока не захочется в туалет.",
            example = "Urine stays in the bladder until you go to the toilet.",
            exampleNative = "Моча остаётся в bladder, пока не сходишь в туалет.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_urogenital", fillInBlankExclusions = listOf(46217L, 46219L, 46220L, 46221L),
            fillInBlankDistractors = listOf("liver", "stomach", "spleen", "pancreas", "lung", "heart", "duodenum", "trachea", "larynx", "thyroid", "aorta", "windpipe", "throat", "brain", "spine", "skull", "pharynx"),
            quizConflicts = listOf(46217L, 46203L, 46219L)),
        WordEntity(
            id = 46219, original = "urethra", transliteration = "[jʊˈriːθrə]", translation = "уретра",
            definition = "The narrow tube through which the bladder empties out of the body.",
            definitionNative = "Узкая трубка, через которую мочевой пузырь опорожняется наружу.",
            example = "Urine leaves the bladder through the urethra.",
            exampleNative = "Моча выходит из мочевого пузыря через urethra.",
            rarity = "EPIC", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_urogenital", fillInBlankExclusions = listOf(46217L, 46218L, 46220L, 46221L),
            fillInBlankDistractors = listOf("trachea", "larynx", "pharynx", "aorta", "duodenum", "stomach", "liver", "spleen", "pancreas", "gallbladder", "lung", "heart", "bronchus", "thyroid", "windpipe", "throat", "spine"),
            quizConflicts = listOf(46217L, 46218L, 46204L, 46207L)),
        WordEntity(
            id = 46220, original = "ovary", transliteration = "[ˈoʊvəri]", translation = "яичник",
            definition = "One of two small female glands that release eggs and make sex hormones.",
            definitionNative = "Один из двух небольших органов у женщины: вырабатывает женские половые гормоны.",
            example = "Usually one ovary releases a single egg each month.",
            exampleNative = "Обычно один ovary каждый месяц выпускает одну яйцеклетку.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_urogenital", fillInBlankExclusions = listOf(46217L, 46218L, 46219L, 46221L),
            fillInBlankDistractors = listOf("kidney", "lung", "bronchus", "ventricle", "tonsil", "alveolus", "artery", "capillary", "muscle", "nerve", "bladder", "larynx", "joint", "tendon", "rib", "eardrum", "bone"),
            quizConflicts = listOf(46225L, 46221L, 46223L)),
        WordEntity(
            id = 46221, original = "uterus", transliteration = "[ˈjuːtərəs]", translation = "матка",
            definition = "The hollow muscular organ in a woman's belly where a baby grows during pregnancy.",
            definitionNative = "Полый мышечный орган в женском животе: там растёт ребёнок во время беременности.",
            example = "During pregnancy, the baby grows inside the uterus.",
            exampleNative = "Во время беременности ребёнок растёт внутри uterus.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_urogenital", fillInBlankExclusions = listOf(46217L, 46218L, 46219L, 46220L),
            fillInBlankDistractors = listOf("kidney", "bladder", "liver", "pancreas", "spleen", "gallbladder", "intestine", "duodenum", "lung", "heart", "trachea", "larynx", "thyroid", "aorta", "urethra", "brain", "throat", "skull"),
            quizConflicts = listOf(46220L)),

        // ── medicine_anatomy_endocrine (эндокринная система и железы) ─────────
        WordEntity(
            id = 46222, original = "thyroid", transliteration = "[ˈθaɪrɔɪd]", translation = "щитовидная железа",
            definition = "A butterfly-shaped gland in the neck that controls how fast your body burns energy.",
            definitionNative = "Орган в форме бабочки на шее: управляет тем, как быстро тело сжигает энергию.",
            example = "The thyroid sits at the front of the neck and needs iodine to work properly.",
            exampleNative = "На шее спереди находится thyroid, и для нормальной работы ей нужен йод.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_endocrine", fillInBlankExclusions = listOf(46223L, 46224L, 46225L),
            fillInBlankDistractors = listOf("kidney", "liver", "spleen", "bladder", "gallbladder", "stomach", "lung", "heart", "aorta", "uterus", "duodenum", "intestine", "urethra", "appendix", "brain", "spine", "skull", "bronchus"),
            quizConflicts = listOf(46224L, 46225L, 46202L, 46223L)),
        WordEntity(
            id = 46223, original = "adrenal gland", transliteration = "[əˈdriːnəl]", translation = "надпочечник",
            definition = "A small organ sitting on top of each kidney that releases stress hormones.",
            definitionNative = "Маленькая парная железа в области поясницы: при испуге выбрасывает гормоны стресса.",
            example = "Each adrenal gland sits like a cap on top of a kidney and makes stress hormones.",
            exampleNative = "Каждый adrenal gland сидит, как шапочка, на верхушке почки и вырабатывает гормоны стресса.",
            rarity = "EPIC", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_endocrine", fillInBlankExclusions = listOf(46222L, 46224L, 46225L),
            fillInBlankDistractors = listOf("ovary", "lung", "tonsil", "bronchus", "ventricle", "alveolus", "capillary", "vein", "muscle", "tendon", "bladder", "rib", "joint", "bone", "vertebra", "eardrum", "nostril"),
            quizConflicts = listOf(46217L, 46220L, 46222L, 46224L, 46225L, 46202L)),
        WordEntity(
            id = 46224, original = "pituitary", transliteration = "[pɪˈtjuːɪteri]", translation = "гипофиз",
            definition = "A pea-sized organ at the base of the brain that tells many glands what to do.",
            definitionNative = "Орган размером с горошину у основания мозга: управляет работой многих желёз.",
            example = "The pituitary lies at the base of the brain and controls other glands.",
            exampleNative = "У основания мозга находится pituitary, который управляет другими железами.",
            rarity = "EPIC", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_endocrine", fillInBlankExclusions = listOf(46222L, 46223L, 46225L),
            fillInBlankDistractors = listOf("kidney", "liver", "pancreas", "spleen", "larynx", "trachea", "pharynx", "lung", "heart", "bladder", "uterus", "stomach", "duodenum", "gallbladder", "aorta", "urethra", "bronchus"),
            quizConflicts = listOf(46225L, 46202L, 46222L, 46223L)),
        WordEntity(
            id = 46225, original = "gland", transliteration = "[ɡlænd]", translation = "железа",
            definition = "An organ that produces a fluid or chemical released into the body or onto its surface.",
            definitionNative = "Орган, который вырабатывает жидкость или гормоны и выделяет их в кровь или наружу.",
            example = "Each drop of sweat comes from a tiny gland in the skin.",
            exampleNative = "Каждая капля пота выходит из крошечной gland в коже.",
            rarity = "RARE", setId = 462, languagePair = "en-ru", pos = "noun",
            semanticGroup = "medicine_anatomy_endocrine", fillInBlankExclusions = listOf(46222L, 46223L, 46224L),
            fillInBlankDistractors = listOf("nerve", "muscle", "bone", "joint", "tendon", "ligament", "kidney", "lung", "bladder", "tonsil", "bronchus", "ventricle", "tooth", "rib", "nostril", "eyelid", "bruise"),
            quizConflicts = listOf(46201L, 46202L, 46217L, 46220L, 46222L, 46223L, 46224L)),
    )
}
