package com.example.kartonki.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.kartonki.data.db.dao.AchievementDao
import com.example.kartonki.data.db.dao.CollectionDao
import com.example.kartonki.data.db.dao.DeckDao
import com.example.kartonki.data.db.dao.ProgressDao
import com.example.kartonki.data.db.dao.PvpMatchDao
import com.example.kartonki.data.db.dao.StudyStreakDao
import com.example.kartonki.data.db.dao.WordDao
import com.example.kartonki.data.db.dao.WordSetDao
import com.example.kartonki.data.db.entity.AchievementEntity
import com.example.kartonki.data.db.entity.CollectionEntity
import com.example.kartonki.data.db.entity.DeckCardCrossRef
import com.example.kartonki.data.db.entity.DeckEntity
import com.example.kartonki.data.db.entity.ProgressEntity
import com.example.kartonki.data.db.entity.PvpMatchEntity
import com.example.kartonki.data.db.entity.RetainedFavoriteEntity
import com.example.kartonki.data.db.entity.StudyStreakEntity
import com.example.kartonki.data.db.entity.WordEntity
import com.example.kartonki.data.db.entity.WordSetEntity

@Database(
    entities = [
        WordEntity::class,
        WordSetEntity::class,
        CollectionEntity::class,
        DeckEntity::class,
        DeckCardCrossRef::class,
        ProgressEntity::class,
        AchievementEntity::class,
        StudyStreakEntity::class,
        PvpMatchEntity::class,
        RetainedFavoriteEntity::class,
    ],
    version = 50,
    exportSchema = true,
)
@TypeConverters(WordConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun wordDao(): WordDao
    abstract fun wordSetDao(): WordSetDao
    abstract fun collectionDao(): CollectionDao
    abstract fun deckDao(): DeckDao
    abstract fun progressDao(): ProgressDao
    abstract fun achievementDao(): AchievementDao
    abstract fun studyStreakDao(): StudyStreakDao
    abstract fun pvpMatchDao(): PvpMatchDao

    companion object {
        val MIGRATION_16_17 = object : Migration(16, 17) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE word_sets ADD COLUMN languagePair TEXT NOT NULL DEFAULT 'en-ru'")
                db.execSQL("ALTER TABLE words ADD COLUMN transliteration TEXT")
            }
        }
        /** Removes incorrectly-seeded Hebrew data so ensureSeeded() re-inserts it cleanly. */
        val MIGRATION_17_18 = object : Migration(17, 18) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DELETE FROM words WHERE setId IN (101, 102, 103)")
                db.execSQL("DELETE FROM word_sets WHERE id IN (101, 102, 103)")
            }
        }
        /** Adds definitionNative and exampleNative columns; reseeds Hebrew with corrected data. */
        val MIGRATION_18_19 = object : Migration(18, 19) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE words ADD COLUMN definitionNative TEXT")
                db.execSQL("ALTER TABLE words ADD COLUMN exampleNative TEXT")
                db.execSQL("DELETE FROM words WHERE setId IN (101, 102, 103)")
                db.execSQL("DELETE FROM word_sets WHERE id IN (101, 102, 103)")
            }
        }
        /** Adds PvP-specific counters to progress for problem-words source filtering. */
        val MIGRATION_19_20 = object : Migration(19, 20) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE progress ADD COLUMN pvpCorrectCount INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE progress ADD COLUMN pvpIncorrectCount INTEGER NOT NULL DEFAULT 0")
            }
        }
        /**
         * Resets the collection so ensureStarterPack() re-seeds it with ~500 cards
         * instead of the old behaviour of adding every word to the collection.
         * PvE no longer requires collection ownership — it uses wordDao directly.
         */
        val MIGRATION_20_21 = object : Migration(20, 21) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DELETE FROM collection")
            }
        }
        /** Adds surrender flag to pvp_matches for WHITE_FLAG hidden achievement. */
        val MIGRATION_21_22 = object : Migration(21, 22) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE pvp_matches ADD COLUMN wasSurrender INTEGER NOT NULL DEFAULT 0")
            }
        }
        /** Adds isFavorite flag to word_sets for the Favourites tab in StudyScreen. */
        val MIGRATION_22_23 = object : Migration(22, 23) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE word_sets ADD COLUMN isFavorite INTEGER NOT NULL DEFAULT 0")
            }
        }
        /**
         * Fixes sets 211–219 (Архитектура … Химия) which may have been seeded with the wrong
         * setId in older builds. Deleting by word-ID range guarantees removal regardless of
         * whatever setId is currently stored. ensureSeeded() / doSeed() will re-insert them
         * with the correct setId immediately after the migration.
         * Word IDs 2266–2490 belong exclusively to sets 211–219 (25 words × 9 sets = 225 rows).
         */
        val MIGRATION_23_24 = object : Migration(23, 24) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DELETE FROM words WHERE id BETWEEN 2266 AND 2490")
            }
        }
        /**
         * Corrects 6 rarity misclassifications found during full audit:
         *  id=357  library:    COMMON   → UNCOMMON
         *  id=391  bargain:    COMMON   → UNCOMMON
         *  id=915  atom:       UNCOMMON → COMMON
         *  id=1323 narcissism: RARE     → EPIC
         *  id=1597 anticipate: EPIC     → RARE
         *  id=2122 pilot(noun):COMMON   → UNCOMMON
         */
        val MIGRATION_24_25 = object : Migration(24, 25) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("UPDATE words SET rarity = 'UNCOMMON' WHERE id IN (357, 391, 2122)")
                db.execSQL("UPDATE words SET rarity = 'COMMON'   WHERE id = 915")
                db.execSQL("UPDATE words SET rarity = 'EPIC'     WHERE id = 1323")
                db.execSQL("UPDATE words SET rarity = 'RARE'     WHERE id = 1597")
            }
        }
        /**
         * Full rarity audit — 27 corrections:
         *
         * COMMON → UNCOMMON (слова выше A1):
         *  274 region, 275 suburb, 288 ambulance, 289 prescription, 290 allergy,
         *  299 ache, 364 canteen, 368 assembly, 418 tournament, 423 championship,
         *  479 luggage, 490 hostel, 493 boarding, 531 colleague, 532 salary,
         *  548 absence, 2125 architect, 2583 arrest, 2584 victim
         *
         * LEGENDARY → EPIC (подтверждённые C1, не C2+):
         *  1903 euphemism, 1905 anomaly, 1953 circumvent,
         *  2050 eradicate, 2052 proliferate, 2056 culminate
         *
         * RARE → UNCOMMON: 1254 journalist (B1)
         * EPIC → RARE:     1609 refugee (B2)
         */
        val MIGRATION_25_26 = object : Migration(25, 26) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("""UPDATE words SET rarity = 'UNCOMMON'
                    WHERE id IN (274,275,288,289,290,299,364,368,418,423,
                                 479,490,493,531,532,548,2125,2583,2584,1254)""")
                db.execSQL("UPDATE words SET rarity = 'EPIC' WHERE id IN (1903,1905,1953,2050,2052,2056)")
                db.execSQL("UPDATE words SET rarity = 'RARE' WHERE id = 1609")
            }
        }
        /**
         * Splits 9 thematic sets (200,201,202,203,204,206,208,209,219) that mixed
         * COMMON+EPIC/LEGENDARY words into two halves:
         *   - "X: основы"    (sets 200–219, COMMON+UNCOMMON words stay)
         *   - "X: углублённо" (sets 240–248, RARE/EPIC/LEGENDARY words move here)
         *
         * For existing users: creates the new word_sets rows and re-points the
         * 113 moved words to their new setId. New words (id >= 3076) are inserted
         * by doSeed() via the word-count sentinel check.
         */
        val MIGRATION_26_27 = object : Migration(26, 27) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // Rename the 9 split sets to "основы" variant
                db.execSQL("UPDATE word_sets SET name='Супермаркет: основы',      description='Покупки в магазине — базовая лексика'          WHERE id=200")
                db.execSQL("UPDATE word_sets SET name='Инструменты: основы',      description='Базовые инструменты и материалы'                WHERE id=201")
                db.execSQL("UPDATE word_sets SET name='Праздники: основы',        description='Праздники и торжества — базовая лексика'        WHERE id=202")
                db.execSQL("UPDATE word_sets SET name='Профессии 2: основы',      description='Распространённые профессии и специальности'     WHERE id=203")
                db.execSQL("UPDATE word_sets SET name='Быт: основы',              description='Домашний быт — базовая лексика'                 WHERE id=204")
                db.execSQL("UPDATE word_sets SET name='Кино и театр: основы',     description='Кино и театр — базовая лексика'                 WHERE id=206")
                db.execSQL("UPDATE word_sets SET name='Садоводство: основы',      description='Сад и огород — базовая лексика'                 WHERE id=208")
                db.execSQL("UPDATE word_sets SET name='Интернет и соцсети: основы',description='Цифровой мир — базовая лексика'                WHERE id=209")
                db.execSQL("UPDATE word_sets SET name='Химия: основы',            description='Химия — базовые понятия'                        WHERE id=219")
                // Create the new "углублённо" word_set rows
                db.execSQL("INSERT OR IGNORE INTO word_sets(id,name,description,orderIndex,languagePair,isFavorite) VALUES(240,'Супермаркет: углублённо','Торговля и ритейл — продвинутая лексика',123,'en-ru',0)")
                db.execSQL("INSERT OR IGNORE INTO word_sets(id,name,description,orderIndex,languagePair,isFavorite) VALUES(241,'Инструменты: углублённо','Специализированные инструменты и техники',124,'en-ru',0)")
                db.execSQL("INSERT OR IGNORE INTO word_sets(id,name,description,orderIndex,languagePair,isFavorite) VALUES(242,'Праздники: углублённо','Торжества и церемонии — продвинутая лексика',125,'en-ru',0)")
                db.execSQL("INSERT OR IGNORE INTO word_sets(id,name,description,orderIndex,languagePair,isFavorite) VALUES(243,'Профессии 2: углублённо','Редкие и узкоспециализированные профессии',126,'en-ru',0)")
                db.execSQL("INSERT OR IGNORE INTO word_sets(id,name,description,orderIndex,languagePair,isFavorite) VALUES(244,'Быт: углублённо','Домашний быт — продвинутая и техническая лексика',127,'en-ru',0)")
                db.execSQL("INSERT OR IGNORE INTO word_sets(id,name,description,orderIndex,languagePair,isFavorite) VALUES(245,'Кино и театр: углублённо','Кинематограф и сцена — профессиональная лексика',128,'en-ru',0)")
                db.execSQL("INSERT OR IGNORE INTO word_sets(id,name,description,orderIndex,languagePair,isFavorite) VALUES(246,'Садоводство: углублённо','Ботаника и агрономия — продвинутая лексика',129,'en-ru',0)")
                db.execSQL("INSERT OR IGNORE INTO word_sets(id,name,description,orderIndex,languagePair,isFavorite) VALUES(247,'Интернет и соцсети: углублённо','Кибербезопасность и технологии — продвинутая лексика',130,'en-ru',0)")
                db.execSQL("INSERT OR IGNORE INTO word_sets(id,name,description,orderIndex,languagePair,isFavorite) VALUES(248,'Химия: углублённо','Химия — углублённая и специализированная лексика',131,'en-ru',0)")
                // Move RARE/EPIC/LEGENDARY words from basics sets to their new advanced sets
                db.execSQL("UPDATE words SET setId=240 WHERE id IN (2076,2083,2085,2086,2087,2089,2090,2091,2092,2494,2495,2496,2497,2498)")
                db.execSQL("UPDATE words SET setId=241 WHERE id IN (2102,2103,2104,2106,2107,2505,2506,2507,2508)")
                db.execSQL("UPDATE words SET setId=242 WHERE id IN (2115,2117,2119,2517,2518,2519,2520)")
                db.execSQL("UPDATE words SET setId=243 WHERE id IN (2130,2132,2133,2134,2135,2525,2526,2527,2528,2529,2530)")
                db.execSQL("UPDATE words SET setId=244 WHERE id IN (2146,2147,2148,2149,2150,2536,2537,2538,2539,2540)")
                db.execSQL("UPDATE words SET setId=245 WHERE id IN (2176,2178,2181,2182,2183,2184,2185,2186,2187,2188,2189,2190,2549,2550)")
                db.execSQL("UPDATE words SET setId=246 WHERE id IN (2211,2212,2213,2215,2216,2217,2219,2221,2222,2223,2224,2225,2226,2227,2228,2559,2560,2561,2562)")
                db.execSQL("UPDATE words SET setId=247 WHERE id IN (2237,2240,2241,2242,2243,2244,2245,2246,2247,2568)")
                db.execSQL("UPDATE words SET setId=248 WHERE id IN (2471,2472,2474,2475,2476,2477,2478,2479,2480,2481,2482,2483,2484,2485,2486,2487,2488,2489,2490)")
            }
        }

        /**
         * Directly inserts all new words (id 3076-3303) added in the set-split update.
         * Uses INSERT OR IGNORE so existing rows are preserved.
         * Guarantees new words are present regardless of doSeed() sentinel state.
         */
        val MIGRATION_27_28 = object : Migration(27, 28) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("""INSERT OR IGNORE INTO words(id,original,translation,rarity,setId,languagePair,pos,semanticGroup,definition,example) VALUES (3076,'groceries','продукты','COMMON',200,'en-ru','noun','shopping','Food and household items bought at a supermarket.','She put the groceries in the boot of the car.'),(3077,'weight','вес','COMMON',200,'en-ru','noun','shopping','The heaviness of a product, often shown on the label.','Check the weight on the packet before buying.'),(3078,'fresh','свежий','COMMON',200,'en-ru','adj','shopping','Recently produced and not preserved or frozen.','Always buy fresh fruit and vegetables when possible.'),(3079,'tin','консервная банка','UNCOMMON',200,'en-ru','noun','shopping','A sealed metal container used to preserve food.','She bought two tins of tomatoes for the sauce.'),(3080,'packet','пакет / упаковка','UNCOMMON',200,'en-ru','noun','shopping','A small container or wrapper for goods.','A packet of biscuits costs about a pound.'),(3081,'loaf','буханка','UNCOMMON',200,'en-ru','noun','shopping','A shaped mass of bread baked as a single unit.','Could you pick up a loaf of bread on your way home?'),(3082,'section','отдел (магазина)','UNCOMMON',200,'en-ru','noun','shopping','A part of a store dedicated to a particular type of product.','The dairy section is at the back of the supermarket.'),(3083,'price tag','ценник','UNCOMMON',200,'en-ru','noun','shopping','A label attached to an item showing its price.','She checked the price tag before putting it in the basket.'),(3084,'self-checkout','касса самообслуживания','UNCOMMON',200,'en-ru','noun','shopping','A machine that lets customers scan and pay for items themselves.','The self-checkout queue was shorter than the staffed tills.'),(3085,'carton','картонная упаковка / пачка','UNCOMMON',200,'en-ru','noun','shopping','A box made of cardboard used to package food or drink.','Please recycle the carton after finishing the juice.'),(3086,'shelf life','срок годности','UNCOMMON',200,'en-ru','noun','shopping','The length of time a product can be stored before it spoils.','The shelf life of this yoghurt is only five days.'),(3087,'portion','порция','UNCOMMON',200,'en-ru','noun','shopping','The amount of food suitable for one person.','The portion size on the packet feeds two people.'),(3088,'reusable bag','многоразовая сумка','UNCOMMON',200,'en-ru','noun','shopping','A durable bag designed to be used many times instead of plastic bags.','Bring a reusable bag to avoid paying for plastic ones.'),(3089,'paint','краска','COMMON',201,'en-ru','noun','tools','A coloured liquid applied to surfaces to colour or protect them.','We need two tins of paint for the living room walls.'),(3090,'brush','кисть','COMMON',201,'en-ru','noun','tools','A tool with bristles used for painting or cleaning.','Use a wide brush to cover large areas quickly.'),(3091,'rope','верёвка','COMMON',201,'en-ru','noun','tools','A thick strong cord made of twisted fibres.','Tie the rope tightly around the post.'),(3092,'bucket','ведро','COMMON',201,'en-ru','noun','tools','An open container with a handle used to carry liquids.','Fill the bucket with warm water and add some detergent.'),(3093,'hook','крючок','COMMON',201,'en-ru','noun','tools','A curved piece of metal or plastic for hanging things.','Hang your coat on the hook by the door.'),(3094,'glue','клей','UNCOMMON',201,'en-ru','noun','tools','A sticky substance used to join things together.','Apply glue to both surfaces and press them firmly together.'),(3095,'hinge','петля (дверная)','UNCOMMON',201,'en-ru','noun','tools','A jointed fitting that allows a door or lid to swing open.','The hinge is loose — we need to tighten the screws.'),(3096,'plank','доска','UNCOMMON',201,'en-ru','noun','tools','A long flat piece of timber.','Lay the planks side by side to make the floor.'),(3097,'latch','щеколда / задвижка','UNCOMMON',201,'en-ru','noun','tools','A fastening on a door or gate that can be lifted to open it.','Push the latch down to open the garden gate.'),(3099,'gift','подарок','COMMON',202,'en-ru','noun','celebrations','Something given to someone as a present.','She wrapped the gift in colourful paper.'),(3100,'party','вечеринка / праздник','COMMON',202,'en-ru','noun','celebrations','A social event at which people enjoy themselves.','We are having a party to celebrate her birthday.'),(3101,'cake','торт / пирог','COMMON',202,'en-ru','noun','celebrations','A sweet baked food often decorated and served at celebrations.','The birthday cake had twenty candles on top.'),(3102,'dance','танец','COMMON',202,'en-ru','noun','celebrations','Moving rhythmically to music, especially at a celebration.','Everyone joined in the dance at the wedding reception.'),(3103,'ribbon','лента','UNCOMMON',202,'en-ru','noun','celebrations','A long narrow strip of fabric used as decoration.','She tied a red ribbon around the gift box.'),(3104,'banner','баннер / транспарант','UNCOMMON',202,'en-ru','noun','celebrations','A large piece of cloth with a message, hung at events.','The banner above the stage read Happy New Year.'),(3105,'theme','тема (праздника)','UNCOMMON',202,'en-ru','noun','celebrations','A subject or idea that gives a party a distinctive character.','The party theme was tropical, so guests wore bright colours.'),(3106,'teacher','учитель','COMMON',203,'en-ru','noun','professions','A person who educates students in a school.','The teacher explained the grammar rule very clearly.'),(3107,'doctor','врач','COMMON',203,'en-ru','noun','professions','A person qualified to treat people who are ill.','She went to see the doctor about her sore throat.'),(3108,'nurse','медсестра / медбрат','COMMON',203,'en-ru','noun','professions','A person trained to care for sick or injured people.','The nurse checked the patient''s temperature every hour.'),(3109,'driver','водитель','COMMON',203,'en-ru','noun','professions','A person who drives a vehicle as a job.','The bus driver waited for all passengers to board.'),(3110,'farmer','фермер','COMMON',203,'en-ru','noun','professions','A person who grows crops or raises animals for food.','The farmer woke up at dawn to feed the animals.'),(3111,'waiter','официант','COMMON',203,'en-ru','noun','professions','A person who serves food and drinks in a restaurant.','The waiter brought the menus and listed the daily specials.'),(3112,'firefighter','пожарный','UNCOMMON',203,'en-ru','noun','professions','A person trained to put out fires and rescue people.','The firefighters arrived within minutes of the emergency call.'),(3113,'engineer','инженер','UNCOMMON',203,'en-ru','noun','professions','A person who designs or builds machines or structures.','The engineer inspected the bridge for structural damage.'),(3114,'lawyer','адвокат / юрист','UNCOMMON',203,'en-ru','noun','professions','A person qualified to advise on legal matters.','She hired a lawyer to represent her in court.'),(3115,'receptionist','ресепционист','UNCOMMON',203,'en-ru','noun','professions','A person who greets visitors and answers phones in an office.','The receptionist directed them to the waiting room.'),(3116,'librarian','библиотекарь','UNCOMMON',203,'en-ru','noun','professions','A person who manages a library and helps people find books.','Ask the librarian if you need help finding a reference book.'),(3117,'sink','раковина','COMMON',204,'en-ru','noun','home','A fixed basin with a water supply, used for washing.','Leave the dishes in the sink and I will wash them later.'),(3118,'lamp','лампа','COMMON',204,'en-ru','noun','home','A device that produces light.','Turn on the lamp — it is getting dark in here.'),(3119,'rug','ковёр / коврик','COMMON',204,'en-ru','noun','home','A small carpet that covers part of a floor.','The dog likes to sleep on the rug in front of the fireplace.'),(3120,'shelf','полка','COMMON',204,'en-ru','noun','home','A flat board fixed to a wall for storing things.','Put the books on the shelf above the desk.'),(3121,'drawer','ящик (стола/шкафа)','UNCOMMON',204,'en-ru','noun','home','A sliding box-shaped compartment in a piece of furniture.','The scissors are in the top drawer of the desk.'),(3122,'cloth','тряпка / ткань','UNCOMMON',204,'en-ru','noun','home','A piece of fabric used for cleaning or wiping surfaces.','Wipe the counter with a damp cloth.'),(3123,'mould','плесень','UNCOMMON',204,'en-ru','noun','home','A fungus that grows in damp conditions.','Check the bathroom walls for mould every few weeks.'),(3124,'drain','слив / канализация','UNCOMMON',204,'en-ru','noun','home','A pipe that carries away waste water.','The drain is blocked — we need to call a plumber.'),(3125,'thermostat','термостат','UNCOMMON',204,'en-ru','noun','home','A device that automatically controls temperature.','Set the thermostat to 20 degrees to save energy.'),(3126,'plug','вилка / пробка','UNCOMMON',204,'en-ru','noun','home','A device that connects an appliance to an electrical socket.','Pull out the plug before you leave the house.')""")
                db.execSQL("""INSERT OR IGNORE INTO words(id,original,translation,rarity,setId,languagePair,pos,semanticGroup,definition,example) VALUES (3128,'film','фильм','COMMON',206,'en-ru','noun','cinema','A story recorded as moving images shown on a screen.','Let us watch a film tonight — any preferences?'),(3129,'actor','актёр','COMMON',206,'en-ru','noun','cinema','A person who performs a role in a film or play.','The lead actor won an award for his performance.'),(3130,'cinema','кинотеатр','COMMON',206,'en-ru','noun','cinema','A building where films are shown to the public.','The cinema in town has twelve screens.'),(3131,'seat','место (в зале)','COMMON',206,'en-ru','noun','cinema','A chair in a theatre or cinema.','We reserved seats in the front row.'),(3132,'screen','экран','COMMON',206,'en-ru','noun','cinema','The flat surface on which films are projected.','The image on the screen was incredibly sharp.'),(3133,'audience','зрители / аудитория','UNCOMMON',206,'en-ru','noun','cinema','The people gathered to watch a performance.','The audience applauded enthusiastically at the end of the play.'),(3134,'role','роль','UNCOMMON',206,'en-ru','noun','cinema','A character played by an actor.','She landed the lead role in the new thriller.'),(3135,'performance','выступление / спектакль','UNCOMMON',206,'en-ru','noun','cinema','An act of presenting a play to an audience.','The evening performance starts at eight o''clock.'),(3136,'rehearsal','репетиция','UNCOMMON',206,'en-ru','noun','cinema','A practice session for a performance.','The director called an extra rehearsal before opening night.'),(3137,'script','сценарий','UNCOMMON',206,'en-ru','noun','cinema','The written text of a film or play.','She spent months writing the script for the short film.'),(3138,'interval','антракт','UNCOMMON',206,'en-ru','noun','cinema','A pause between acts of a play.','We bought ice cream during the interval.'),(3139,'comedy','комедия','UNCOMMON',206,'en-ru','noun','cinema','A film or play intended to make the audience laugh.','He prefers comedy to drama when choosing a film.'),(3140,'act','акт / действие','UNCOMMON',206,'en-ru','noun','cinema','A division of a play or opera.','The twist in the final act shocked everyone.'),(3141,'flower','цветок','COMMON',208,'en-ru','noun','gardening','The colourful part of a plant that produces seeds.','She planted flowers along the path to the front door.'),(3142,'seed','семя','COMMON',208,'en-ru','noun','gardening','A small object produced by a plant from which a new plant can grow.','Sow the seeds in early spring for summer flowers.'),(3143,'grass','трава','COMMON',208,'en-ru','noun','gardening','Low green plants that cover lawns and fields.','Cut the grass before it gets too long.'),(3144,'soil','почва / земля','COMMON',208,'en-ru','noun','gardening','The top layer of the earth in which plants grow.','Mix compost into the soil before planting.'),(3145,'plant','растение','COMMON',208,'en-ru','noun','gardening','A living organism that grows in soil and has leaves.','Water the plant every two days in summer.'),(3146,'garden','сад / огород','COMMON',208,'en-ru','noun','gardening','An outdoor area where plants are grown.','She spent the weekend tidying the garden.'),(3147,'water','поливать','COMMON',208,'en-ru','verb','gardening','To pour water onto plants or soil.','Remember to water the tomatoes every evening.'),(3148,'grow','выращивать','COMMON',208,'en-ru','verb','gardening','To cultivate a plant or allow it to develop.','We grow our own herbs on the kitchen windowsill.'),(3149,'leaf','лист растения','COMMON',208,'en-ru','noun','gardening','A flat green part of a plant that grows from a stem.','The leaves turned yellow in autumn.'),(3150,'tree','дерево','COMMON',208,'en-ru','noun','gardening','A tall plant with a wooden trunk and branches.','The apple tree in the garden produces fruit every year.'),(3151,'dig','копать','UNCOMMON',208,'en-ru','verb','gardening','To break up and move soil with a tool.','Dig the soil to a depth of 30 cm before planting potatoes.'),(3152,'rake','грабли','UNCOMMON',208,'en-ru','noun','gardening','A garden tool with a long handle and teeth for gathering leaves.','Rake up the fallen leaves and add them to the compost.'),(3153,'pot','горшок (цветочный)','UNCOMMON',208,'en-ru','noun','gardening','A container in which plants are grown.','Move the pot indoors before the first frost.'),(3154,'trim','подрезать / стричь','UNCOMMON',208,'en-ru','verb','gardening','To cut away unwanted parts of a plant to keep it tidy.','Trim the hedge once a month in summer.'),(3155,'bloom','цвести / цветение','UNCOMMON',208,'en-ru','verb','gardening','To produce flowers; the state of flowering.','Roses bloom from late spring through to autumn.'),(3156,'root','корень','UNCOMMON',208,'en-ru','noun','gardening','The part of a plant that grows underground and absorbs water.','The roots of the old oak tree spread far underground.'),(3157,'branch','ветка','UNCOMMON',208,'en-ru','noun','gardening','A part of a tree that grows from the main trunk.','Prune the lower branches to let more light into the garden.'),(3158,'petal','лепесток','UNCOMMON',208,'en-ru','noun','gardening','One of the coloured parts of a flower.','Rose petals fell gently onto the path.'),(3159,'stem','стебель','UNCOMMON',208,'en-ru','noun','gardening','The main stalk of a plant that supports its leaves and flowers.','Cut the stem at an angle so the flower can absorb water.'),(3161,'email','электронная почта','COMMON',209,'en-ru','noun','internet','Electronic messages sent over the internet.','Send me an email with the details of the meeting.'),(3162,'profile','профиль','COMMON',209,'en-ru','noun','internet','A personal page on a social network showing your information.','Update your profile with a recent photo.'),(3163,'post','пост / публикация','UNCOMMON',209,'en-ru','noun','internet','A piece of content published on a social media platform.','Her post about the trip got hundreds of likes.'),(3164,'share','делиться / репостить','UNCOMMON',209,'en-ru','verb','internet','To repost or distribute content to your own followers.','If you liked the article, share it with your friends.'),(3165,'like','лайк','UNCOMMON',209,'en-ru','noun','internet','A positive reaction button on social media.','The video got over a million likes in one day.'),(3166,'comment','комментарий','UNCOMMON',209,'en-ru','noun','internet','A written response left below a post or video.','Leave a comment below if you have any questions.'),(3167,'chat','чат','UNCOMMON',209,'en-ru','noun','internet','Real-time text communication over the internet.','We stayed in touch through a group chat.'),(3168,'video call','видеозвонок','UNCOMMON',209,'en-ru','noun','internet','A phone call in which you can see the other person on screen.','They had a video call every Sunday to catch up.'),(3169,'feed','лента (новостей)','UNCOMMON',209,'en-ru','noun','internet','A continuously updated list of posts on a social media platform.','Scroll through your feed to see the latest updates.'),(3170,'account','аккаунт','UNCOMMON',209,'en-ru','noun','internet','A registered user profile on a website or app.','Create an account to access all the features.'),(3171,'gas','газ','COMMON',219,'en-ru','noun','chemistry','A substance that expands to fill any container.','Carbon dioxide is a gas released when fuels burn.'),(3172,'liquid','жидкость','COMMON',219,'en-ru','noun','chemistry','A substance that flows freely and takes the shape of its container.','Water is the most common liquid on Earth.'),(3173,'solid','твёрдое тело','COMMON',219,'en-ru','noun','chemistry','A substance with a fixed shape that does not flow.','Ice is the solid form of water.'),(3174,'metal','металл','COMMON',219,'en-ru','noun','chemistry','A material such as iron that conducts electricity and heat.','Iron is a metal that rusts when exposed to moisture.'),(3175,'heat','тепло / нагрев','COMMON',219,'en-ru','noun','chemistry','Energy that causes a rise in temperature.','Applying heat to the substance causes it to melt.'),(3176,'test','опыт / испытание','COMMON',219,'en-ru','noun','chemistry','A procedure carried out to check a scientific hypothesis.','The litmus test shows whether a solution is acid or alkaline.'),(3177,'base','основание','UNCOMMON',219,'en-ru','noun','chemistry','A chemical that neutralises an acid to form a salt.','Sodium hydroxide is a strong base used in many reactions.'),(3178,'salt','соль (химическая)','UNCOMMON',219,'en-ru','noun','chemistry','A compound formed when an acid reacts with a base.','Common table salt is sodium chloride.')""")
                db.execSQL("""INSERT OR IGNORE INTO words(id,original,translation,rarity,setId,languagePair,pos,semanticGroup,definition,example) VALUES (3179,'oxygen','кислород','UNCOMMON',219,'en-ru','noun','chemistry','A colourless gas that makes up about 21% of the atmosphere.','Oxygen is essential for combustion and respiration.'),(3180,'hydrogen','водород','UNCOMMON',219,'en-ru','noun','chemistry','The lightest element, which combines with oxygen to form water.','Hydrogen burns easily and is used as a fuel.'),(3181,'carbon','углерод','UNCOMMON',219,'en-ru','noun','chemistry','An element found in all living things and fossil fuels.','Carbon forms the backbone of organic molecules.'),(3182,'solution','раствор','UNCOMMON',219,'en-ru','noun','chemistry','A liquid mixture in which a substance is evenly dissolved.','Add the salt to the water to make a saline solution.'),(3183,'mixture','смесь','UNCOMMON',219,'en-ru','noun','chemistry','A combination of two or more substances not chemically joined.','Sand and water form a mixture, not a compound.'),(3184,'experiment','эксперимент','UNCOMMON',219,'en-ru','noun','chemistry','A scientific test to discover or prove something.','The experiment confirmed the hypothesis about reaction rates.'),(3185,'dissolve','растворять(ся)','UNCOMMON',219,'en-ru','verb','chemistry','To mix completely with a liquid and become part of it.','Sugar dissolves quickly in warm water.'),(3186,'burn','гореть / сжигать','UNCOMMON',219,'en-ru','verb','chemistry','To undergo combustion, producing heat and light.','The magnesium ribbon burns with a bright white flame.'),(3187,'particle','частица','UNCOMMON',219,'en-ru','noun','chemistry','A very small piece of matter.','Heat causes particles to move faster.'),(3188,'density','плотность','UNCOMMON',219,'en-ru','noun','chemistry','The mass of a substance per unit of volume.','Gold has a much higher density than water.'),(3189,'formula','формула (химическая)','UNCOMMON',219,'en-ru','noun','chemistry','A combination of symbols representing a chemical compound.','The formula for water is H2O.'),(3190,'markdown','уценка / снижение цены','RARE',240,'en-ru','noun','retail','A reduction in the selling price of an item.','The markdown on winter coats was fifty percent.'),(3191,'turnover','товарооборот / выручка','RARE',240,'en-ru','noun','retail','The total sales revenue of a business over a period.','Annual turnover rose by twelve percent last year.'),(3192,'shrinkage','потери товара (кражи, порча)','RARE',240,'en-ru','noun','retail','The loss of inventory due to theft or damage.','Shrinkage accounts for two percent of annual revenue.'),(3193,'margin','маржа / прибыль','RARE',240,'en-ru','noun','retail','The difference between the cost of a product and its selling price.','The profit margin on fresh produce is typically low.'),(3194,'markup','наценка','RARE',240,'en-ru','noun','retail','The amount added to the cost price to set the selling price.','A 40% markup covers overhead costs and profit.'),(3195,'stock-take','инвентаризация','RARE',240,'en-ru','noun','retail','The process of counting all items held in a store.','The store closes on Sunday night for the monthly stock-take.'),(3196,'net weight','вес нетто','RARE',240,'en-ru','noun','retail','The weight of a product excluding its packaging.','The net weight of cereal in the box is 500 g.'),(3197,'supplier','поставщик','RARE',240,'en-ru','noun','retail','A company that provides goods or materials to a retailer.','The supplier delivered the new stock on Tuesday morning.'),(3198,'supply chain','цепочка поставок','EPIC',240,'en-ru','noun','retail','The entire sequence of processes involved in producing and distributing a product.','Disruptions to the supply chain raised prices globally.'),(3199,'footfall','посещаемость (магазина)','EPIC',240,'en-ru','noun','retail','The number of people entering a shop or shopping centre.','Footfall increased sharply during the Christmas period.'),(3200,'loss leader','товар-приманка','EPIC',240,'en-ru','noun','retail','A product sold at a low profit to attract customers.','Supermarkets use milk as a loss leader to bring in shoppers.'),(3201,'soldering iron','паяльник','RARE',241,'en-ru','noun','tools','A hand tool used to melt solder and join electronic components.','Use the soldering iron carefully to avoid burning the circuit board.'),(3202,'lathe','токарный станок','RARE',241,'en-ru','noun','tools','A machine that rotates a workpiece so a cutting tool can shape it.','The lathe turned the wooden block into a smooth cylinder.'),(3203,'jigsaw','лобзик','RARE',241,'en-ru','noun','tools','A power tool with a narrow blade used to cut curves in wood.','Use a jigsaw to cut the curved shapes for the shelf supports.'),(3204,'angle grinder','болгарка','RARE',241,'en-ru','noun','tools','A handheld power tool used for cutting and grinding.','Wear safety goggles when using an angle grinder.'),(3205,'plane','рубанок','RARE',241,'en-ru','noun','tools','A woodworking tool used to shave thin layers from a surface.','Run the plane along the door edge to make it fit the frame.'),(3206,'rasp','рашпиль','RARE',241,'en-ru','noun','tools','A coarse file with raised teeth for shaping wood.','Shape the curve with a rasp before sanding smooth.'),(3207,'rivet','заклёпка','RARE',241,'en-ru','noun','tools','A metal pin used to join two pieces of material permanently.','Aircraft panels are held together with thousands of rivets.'),(3208,'brace','распорка / скоба','RARE',241,'en-ru','noun','tools','A device that holds two things firmly together in position.','Fit a diagonal brace to stop the frame from racking.'),(3209,'blowtorch','паяльная лампа','EPIC',241,'en-ru','noun','tools','A device that produces a hot flame for soldering or stripping paint.','The plumber used a blowtorch to sweat the copper joints.'),(3210,'tile cutter','плиткорез','EPIC',241,'en-ru','noun','tools','A tool used to score and snap ceramic tiles to size.','Score the tile with the tile cutter before snapping it along the line.'),(3211,'router','фрезер','EPIC',241,'en-ru','noun','tools','A power tool used to hollow out or shape an area of wood.','Use the router to cut the groove for the shelf panel.'),(3212,'pneumatic drill','отбойный молоток','EPIC',241,'en-ru','noun','tools','A power tool driven by compressed air for breaking up hard surfaces.','The workers used a pneumatic drill to break up the old concrete.'),(3213,'torque wrench','динамометрический ключ','LEGENDARY',241,'en-ru','noun','tools','A wrench that applies a specific torque to a fastener.','Always tighten wheel bolts to the specified torque with a torque wrench.'),(3214,'mitre saw','торцовочная пила','LEGENDARY',241,'en-ru','noun','tools','A power saw used to make accurate crosscuts and mitre cuts in wood.','Cut the skirting boards to 45 degrees with a mitre saw.'),(3215,'calibrate','калибровать','LEGENDARY',241,'en-ru','verb','tools','To adjust an instrument to make it accurate.','Calibrate the torque wrench before each use.'),(3216,'dovetail','ласточкин хвост (соединение)','LEGENDARY',241,'en-ru','noun','tools','A strong interlocking joint used in furniture-making.','The drawer sides were joined with hand-cut dovetails.'),(3217,'gala','торжественный вечер','RARE',242,'en-ru','noun','celebrations','A festive occasion with special entertainment or performances.','The charity gala raised over fifty thousand pounds.'),(3218,'banquet','банкет','RARE',242,'en-ru','noun','celebrations','A grand formal meal for many people.','The state banquet was attended by heads of government.'),(3219,'memorial','траурный / памятный','RARE',242,'en-ru','adj','celebrations','Relating to remembering a person or event from the past.','A memorial service was held at the cathedral.'),(3220,'inaugural','инаугурационный','RARE',242,'en-ru','adj','celebrations','Relating to the beginning of an important role or period.','The inaugural ceremony marked the opening of the new museum.'),(3221,'pageant','красочное шествие','RARE',242,'en-ru','noun','celebrations','An elaborate public entertainment or display.','The medieval pageant attracted thousands of spectators.'),(3222,'rite','обряд','RARE',242,'en-ru','noun','celebrations','A religious or solemn ceremony or act.','Baptism is an important rite in many Christian traditions.'),(3223,'ovation','овация','RARE',242,'en-ru','noun','celebrations','A long enthusiastic round of applause.','The audience gave the conductor a standing ovation.'),(3224,'festivity','торжество / праздничность','RARE',242,'en-ru','noun','celebrations','The celebration of something in a joyful manner.','The street was full of festivity on New Year''s Eve.'),(3225,'eulogy','надгробная / хвалебная речь','EPIC',242,'en-ru','noun','celebrations','A speech praising someone, typically at their funeral.','He delivered a moving eulogy that brought many to tears.'),(3226,'jubilee','юбилей (особый)','EPIC',242,'en-ru','noun','celebrations','A special anniversary, especially a 25th or 50th.','The company celebrated its golden jubilee with a grand party.'),(3227,'consecration','освящение / посвящение','EPIC',242,'en-ru','noun','celebrations','The act of making something sacred in a religious ceremony.','The consecration of the new church drew hundreds of worshippers.'),(3228,'commemoration','увековечение памяти','EPIC',242,'en-ru','noun','celebrations','An official ceremony that preserves the memory of a person or event.','The commemoration of the battle took place at dawn.')""")
                db.execSQL("""INSERT OR IGNORE INTO words(id,original,translation,rarity,setId,languagePair,pos,semanticGroup,definition,example) VALUES (3229,'pomp','пышность / помпа','EPIC',242,'en-ru','noun','celebrations','Ceremony and splendid display associated with great occasions.','The royal wedding was celebrated with great pomp and pageantry.'),(3230,'benediction','благословение','EPIC',242,'en-ru','noun','celebrations','The utterance of a blessing, especially at the end of a service.','The priest gave a benediction at the close of the ceremony.'),(3231,'exuberance','ликование / бурная радость','EPIC',242,'en-ru','noun','celebrations','The quality of being full of energy, excitement, and cheerfulness.','The crowd greeted the victory with unrestrained exuberance.'),(3232,'panegyric','панегирик','LEGENDARY',242,'en-ru','noun','celebrations','A public speech praising someone enthusiastically.','The ambassador delivered a panegyric in honour of the retiring diplomat.'),(3233,'solemnity','торжественность','LEGENDARY',242,'en-ru','noun','celebrations','The quality of being serious and dignified in tone or manner.','The solemnity of the occasion demanded respectful silence.'),(3234,'extravaganza','экстраваганца','LEGENDARY',242,'en-ru','noun','celebrations','An elaborate and spectacular entertainment or production.','The closing ceremony was a musical extravaganza.'),(3235,'magistrate','магистрат / мировой судья','RARE',243,'en-ru','noun','professions','A civil officer who administers the law.','The case was heard by a magistrate in the local court.'),(3236,'underwriter','андеррайтер','RARE',243,'en-ru','noun','professions','A person who assesses and assumes financial risk.','The underwriter evaluated the insurance application carefully.'),(3237,'osteopath','остеопат','RARE',243,'en-ru','noun','professions','A practitioner who treats conditions by manipulating the musculoskeletal framework.','The osteopath treated her chronic back pain with gentle manipulation.'),(3238,'surveyor','геодезист / инспектор','RARE',243,'en-ru','noun','professions','A person who measures and maps land or inspects buildings.','The surveyor identified several structural problems with the property.'),(3239,'metallurgist','металлург','RARE',243,'en-ru','noun','professions','A scientist who studies the properties and processing of metals.','The metallurgist analysed the composition of the alloy.'),(3240,'toxicologist','токсиколог','EPIC',243,'en-ru','noun','professions','A scientist who studies the adverse effects of chemicals on living organisms.','The toxicologist determined the cause of the poisoning.'),(3241,'neurologist','невролог','EPIC',243,'en-ru','noun','professions','A doctor specialising in disorders of the nervous system.','The neurologist ordered an MRI to investigate the symptoms.'),(3242,'forensic scientist','судебный эксперт','EPIC',243,'en-ru','noun','professions','A scientist who applies scientific methods to criminal investigations.','The forensic scientist analysed the evidence collected at the scene.'),(3243,'geophysicist','геофизик','EPIC',243,'en-ru','noun','professions','A scientist who studies the physical properties of the Earth.','The geophysicist used seismic waves to map underground structures.'),(3244,'cryptographer','криптограф','EPIC',243,'en-ru','noun','professions','A specialist in the theory and practice of writing or solving codes.','The cryptographer designed an encryption algorithm for the secure service.'),(3245,'biostatistician','биостатистик','LEGENDARY',243,'en-ru','noun','professions','A specialist who applies statistics to biological and medical research.','The biostatistician designed the clinical trial analysis plan.'),(3246,'palaeontologist','палеонтолог','LEGENDARY',243,'en-ru','noun','professions','A scientist who studies fossil plants and animals.','The palaeontologist discovered a previously unknown species of dinosaur.'),(3247,'numismatist','нумизмат','LEGENDARY',243,'en-ru','noun','professions','A collector or expert in coins and medals.','The numismatist authenticated the rare Roman denarius.'),(3248,'lexicographer','лексикограф','LEGENDARY',243,'en-ru','noun','professions','A person who compiles dictionaries.','Samuel Johnson was one of the most famous lexicographers in English history.'),(3249,'damp-proof course','гидроизоляционный слой','RARE',244,'en-ru','noun','home','A layer of waterproof material in a wall that prevents moisture rising.','The damp-proof course must be intact to keep the walls dry.'),(3250,'joinery','столярные изделия','RARE',244,'en-ru','noun','home','Items made by a joiner, such as doors, windows, and staircases.','The quality of the joinery throughout the house was excellent.'),(3251,'cavity wall','двойная стена (с полостью)','RARE',244,'en-ru','noun','home','A wall built of two leaves with a gap between them for insulation.','The cavity wall insulation keeps the house warmer in winter.'),(3252,'downpipe','водосточная труба','RARE',244,'en-ru','noun','home','A pipe that carries rainwater from a gutter to a drain.','The downpipe was blocked with leaves, causing the gutter to overflow.'),(3253,'rendering','штукатурная отделка фасада','RARE',244,'en-ru','noun','home','A coat of plaster applied to the outside of a wall.','The exterior rendering was cracked and needed replacing.'),(3254,'dado rail','горизонтальный молдинг','RARE',244,'en-ru','noun','home','A horizontal moulding fixed to a wall at about waist height.','The dado rail divides the wallpaper from the painted lower half.'),(3255,'ridge tile','конёк (крыши)','RARE',244,'en-ru','noun','home','A tile used to cover the ridge of a roof.','Several ridge tiles were dislodged by the storm.'),(3256,'fascia board','подшивочная доска (карниза)','RARE',244,'en-ru','noun','home','A board fixed horizontally at the edge of a roof to support the guttering.','Replace the rotten fascia board before fitting new gutters.'),(3257,'alcove','ниша (в стене)','EPIC',244,'en-ru','noun','home','A recess in the wall of a room, often used to fit shelving.','They built bookshelves in the alcoves on either side of the fireplace.'),(3258,'architrave','наличник / обналичка','EPIC',244,'en-ru','noun','home','The moulding around a door or window frame.','Sand down the architrave before applying a fresh coat of paint.'),(3259,'soffit','подшив / потолок свеса','EPIC',244,'en-ru','noun','home','The underside of an architectural element such as an arch or overhang.','The soffit beneath the stairs was painted white to brighten the space.'),(3260,'coving','потолочный карниз / лепнина','EPIC',244,'en-ru','noun','home','A curved junction between the wall and ceiling, usually moulded.','Decorative coving was added to the living room to give it a period feel.'),(3261,'fenestration','остекление / расположение окон','EPIC',244,'en-ru','noun','home','The arrangement of windows and doors in a building.','The fenestration on the south facade maximises natural light.'),(3262,'inglenook','ниша у камина','LEGENDARY',244,'en-ru','noun','home','A recess on either side of a large fireplace.','The inglenook fireplace with its wooden beams gave the cottage great character.'),(3263,'wainscoting','дощатая обшивка стен','LEGENDARY',244,'en-ru','noun','home','Wooden panelling lining the lower part of an interior wall.','The dining room featured original Victorian wainscoting painted in dark green.'),(3264,'voice-over','закадровый голос','RARE',245,'en-ru','noun','cinema','A narration recorded for a film but not seen on screen.','The documentary used a voice-over to explain the historical context.'),(3265,'storyboard','раскадровка','RARE',245,'en-ru','noun','cinema','A series of drawings showing the planned sequence of shots in a film.','The director sketched the storyboard before shooting began.'),(3266,'score','саундтрек / музыкальная тема','RARE',245,'en-ru','noun','cinema','The music composed for a film or theatrical production.','The score by Ennio Morricone perfectly captured the mood of the film.'),(3267,'grip','грип (технический специалист)','RARE',245,'en-ru','noun','cinema','A member of a film crew responsible for camera movement equipment.','The grip rigged the dolly tracks for the tracking shot.'),(3268,'continuity','монтажная непрерывность','RARE',245,'en-ru','noun','cinema','The consistency of details in a film from one shot to the next.','The continuity error was spotted by eagle-eyed viewers.'),(3269,'mise-en-scene','мизансцена','EPIC',245,'en-ru','noun','cinema','The visual arrangement of elements within a film frame.','The director''s use of mise-en-scene conveyed isolation without dialogue.'),(3270,'auteur','автор-режиссёр','EPIC',245,'en-ru','noun','cinema','A filmmaker with a strong personal style regarded as the creative author of a film.','Kubrick is regarded as the ultimate auteur of the twentieth century.'),(3271,'narrative arc','нарративная дуга','EPIC',245,'en-ru','noun','cinema','The chronological construction of plot in a film or story.','The narrative arc of the trilogy builds to a satisfying climax.'),(3272,'cinematheque','синематека','EPIC',245,'en-ru','noun','cinema','An archive or library of films, often with a screening programme.','She discovered the classic films at the city''s cinematheque.'),(3273,'diegetic','диегетический','LEGENDARY',245,'en-ru','adj','cinema','Relating to sound or elements that exist within the world of the narrative.','The music played on the radio in the scene is diegetic sound.'),(3274,'didascalia','дидаскалия (ремарки автора)','LEGENDARY',245,'en-ru','noun','cinema','Stage directions and authorial notes in a dramatic script.','The didascalia specified that the actor should face the audience at this moment.'),(3275,'photosynthesis','фотосинтез','RARE',246,'en-ru','noun','botany','The process by which plants use sunlight to produce food from carbon dioxide and water.','Photosynthesis takes place mainly in the leaves of a plant.'),(3276,'chlorophyll','хлорофилл','RARE',246,'en-ru','noun','botany','The green pigment in plants that absorbs light for photosynthesis.','Leaves lose their chlorophyll in autumn, revealing red and yellow pigments.'),(3277,'transpiration','транспирация','EPIC',246,'en-ru','noun','botany','The process by which plants release water vapour through their leaves.','Transpiration helps cool the plant and transport nutrients upward.'),(3278,'mycorrhiza','микориза','LEGENDARY',246,'en-ru','noun','botany','A symbiotic association between a fungus and the roots of a plant.','Mycorrhiza networks help trees share nutrients across a forest.')""")
                db.execSQL("""INSERT OR IGNORE INTO words(id,original,translation,rarity,setId,languagePair,pos,semanticGroup,definition,example) VALUES (3279,'allelopathy','аллелопатия','LEGENDARY',246,'en-ru','noun','botany','The influence of a plant on neighbours through chemical secretions.','Walnut trees practise allelopathy, inhibiting the growth of plants beneath them.'),(3280,'phytoremediation','фиторемедиация','LEGENDARY',246,'en-ru','noun','botany','The use of plants to remove pollutants from soil or water.','Phytoremediation was used to clean up the contaminated site.'),(3281,'VPN','виртуальная частная сеть','RARE',247,'en-ru','noun','cybersecurity','A service that encrypts your internet connection and hides your IP address.','Use a VPN when connecting to public Wi-Fi to stay secure.'),(3282,'cloud storage','облачное хранилище','RARE',247,'en-ru','noun','cybersecurity','An online service that stores digital files on remote servers.','Back up your photos to cloud storage so you never lose them.'),(3283,'two-factor auth','двухфакторная аутентификация','RARE',247,'en-ru','noun','cybersecurity','A security process requiring two forms of verification to log in.','Enable two-factor auth on all important accounts.'),(3284,'API','программный интерфейс','RARE',247,'en-ru','noun','cybersecurity','A set of rules that allows different software applications to communicate.','The app fetches weather data through a public API.'),(3285,'cookie','куки (данные браузера)','RARE',247,'en-ru','noun','cybersecurity','A small file stored by a website on your browser to remember preferences.','Clear your cookies regularly to protect your privacy.'),(3286,'backdoor','бэкдор','RARE',247,'en-ru','noun','cybersecurity','A hidden method of bypassing normal authentication in a system.','Attackers installed a backdoor to maintain persistent access.'),(3287,'debug','отладка / дебаггинг','RARE',247,'en-ru','verb','cybersecurity','To identify and remove errors from computer software.','The developer spent hours trying to debug the faulty code.'),(3288,'cryptography','криптография','EPIC',247,'en-ru','noun','cybersecurity','The practice of securing communications through codes and ciphers.','Modern cryptography underlies all secure internet transactions.'),(3289,'distributed system','распределённая система','EPIC',247,'en-ru','noun','cybersecurity','A network of computers that work together and appear as a single system.','Blockchain is an example of a distributed system with no central authority.'),(3290,'microservices','микросервисы','EPIC',247,'en-ru','noun','cybersecurity','An architectural approach where an application is built as small independent services.','The company migrated from a monolithic application to microservices.'),(3291,'load balancer','балансировщик нагрузки','EPIC',247,'en-ru','noun','cybersecurity','A system that distributes network traffic across multiple servers.','The load balancer prevented any single server from being overwhelmed.'),(3292,'reverse proxy','обратный прокси-сервер','EPIC',247,'en-ru','noun','cybersecurity','A server that forwards client requests to backend servers.','The reverse proxy handles SSL termination and caching.'),(3293,'containerisation','контейнеризация','LEGENDARY',247,'en-ru','noun','cybersecurity','The packaging of software and its dependencies into isolated units called containers.','Docker popularised containerisation among software developers.'),(3294,'end-to-end encryption','сквозное шифрование','LEGENDARY',247,'en-ru','noun','cybersecurity','A system where only the communicating users can read the messages.','End-to-end encryption ensures that not even the service provider can read your messages.'),(3295,'zero-knowledge proof','доказательство с нулевым разглашением','LEGENDARY',247,'en-ru','noun','cybersecurity','A cryptographic method that proves knowledge of a fact without revealing the fact itself.','Zero-knowledge proofs are used in privacy-preserving cryptocurrencies.'),(3296,'isomer','изомер','RARE',248,'en-ru','noun','chemistry','One of two or more compounds with the same molecular formula but different structures.','Glucose and fructose are isomers of each other.'),(3297,'chromatography','хроматография','EPIC',248,'en-ru','noun','chemistry','A technique for separating mixtures by passing them through a medium.','Paper chromatography revealed four different pigments in the ink.'),(3298,'stoichiometry','стехиометрия','LEGENDARY',248,'en-ru','noun','chemistry','The calculation of relative quantities of reactants and products in chemical reactions.','Stoichiometry allows chemists to predict how much product a reaction will yield.'),(3299,'electronegativity','электроотрицательность','LEGENDARY',248,'en-ru','noun','chemistry','The tendency of an atom to attract electrons in a chemical bond.','Fluorine has the highest electronegativity of all elements.'),(3300,'spectroscopy','спектроскопия','LEGENDARY',248,'en-ru','noun','chemistry','The study of the interaction between matter and electromagnetic radiation.','Mass spectroscopy identified the unknown compound in the mixture.'),(3301,'thermodynamics','термодинамика','LEGENDARY',248,'en-ru','noun','chemistry','The branch of physics concerned with heat and its relation to other forms of energy.','The second law of thermodynamics states that entropy always increases.'),(3302,'coupon','купон','COMMON',200,'en-ru','noun','shopping','A voucher entitling the holder to a discount on a product.','She used a coupon to get fifty pence off the cereal.'),(3303,'subtitle','субтитры','UNCOMMON',206,'en-ru','noun','cinema','Text displayed at the bottom of a film screen translating the dialogue.','She watched the foreign film with English subtitles.')""")
            }
        }

        /**
         * Inserts second-batch words (id 2491-2568) that may be missing for users
         * who installed the app before the second seeding batch was added.
         * Uses INSERT OR IGNORE so existing rows are preserved.
         */
        val MIGRATION_28_29 = object : Migration(28, 29) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("""INSERT OR IGNORE INTO words(id,original,translation,rarity,setId,languagePair,pos,semanticGroup,definition,example) VALUES (2491,'shelf','полка','COMMON',200,'en-ru','noun','shopping','A flat board fixed to a wall or in a unit for storing things.','The new cereal boxes were placed on the top shelf.'),(2492,'cashier','кассир','UNCOMMON',200,'en-ru','noun','shopping','A person who operates a cash register in a shop.','The cashier scanned each item quickly.'),(2493,'barcode','штрих-код','UNCOMMON',200,'en-ru','noun','shopping','A pattern of lines on a product that a scanner reads to get its price.','The barcode would not scan, so the cashier typed in the number.'),(2494,'bulk','оптом / навалом','RARE',240,'en-ru','adverb','shopping','In large quantities, usually at a lower price per unit.','Buying rice in bulk saves a lot of money over time.'),(2495,'clearance','распродажа остатков','RARE',240,'en-ru','noun','shopping','A sale of goods at reduced prices to clear stock.','She found a winter coat at half price in the clearance section.'),(2496,'merchandise','товар / продукция','RARE',240,'en-ru','noun','shopping','Goods bought and sold in a business.','The store displayed branded merchandise near the entrance.'),(2497,'surcharge','доплата / надбавка','EPIC',240,'en-ru','noun','shopping','An extra charge added to the usual price.','There is a surcharge for paying by credit card.'),(2498,'perishable','скоропортящийся','EPIC',240,'en-ru','adjective','shopping','Likely to decay or spoil quickly, especially food.','Perishable goods must be kept refrigerated at all times.'),(2499,'bolt','болт','COMMON',201,'en-ru','noun','tools','A metal pin with a head, used with a nut to fasten things.','Tighten the bolt firmly so the bracket does not loosen.'),(2500,'wire','проволока / провод','COMMON',201,'en-ru','noun','tools','A thin flexible strand of metal used for fastening or carrying electricity.','Run the wire along the skirting board to hide it.'),(2501,'tape measure','рулетка','UNCOMMON',201,'en-ru','noun','tools','A flexible ruler used to measure lengths.','Use a tape measure to check the width of the doorway.'),(2502,'level','строительный уровень','UNCOMMON',201,'en-ru','noun','tools','A tool used to check whether a surface is perfectly horizontal.','Place the level on the shelf to make sure it is not tilted.'),(2503,'washer','шайба','UNCOMMON',201,'en-ru','noun','tools','A flat ring placed under a bolt or nut to spread the load.','Always fit a washer between the bolt head and the surface.'),(2504,'bracket','кронштейн / скоба','UNCOMMON',201,'en-ru','noun','tools','A support projecting from a wall on which a shelf or object is fixed.','Fix two brackets to the wall before sliding the shelf into place.'),(2505,'mallet','киянка','RARE',241,'en-ru','noun','tools','A hammer with a large wooden or rubber head.','Tap the chisel gently with a mallet to avoid splitting the wood.'),(2506,'hacksaw','ножовка по металлу','RARE',241,'en-ru','noun','tools','A fine-toothed saw used for cutting metal or plastic.','He used a hacksaw to cut through the copper pipe.'),(2507,'putty','шпатлёвка / замазка','RARE',241,'en-ru','noun','tools','A soft paste used to fill holes or fix glass in window frames.','Apply putty around the window pane to seal any gaps.'),(2508,'caulk','герметизировать / конопатить','EPIC',241,'en-ru','verb','tools','To seal cracks with a waterproof filler.','Caulk around the bath to stop water seeping behind the tiles.'),(2509,'invitation','приглашение','COMMON',202,'en-ru','noun','celebrations','A written or spoken request asking someone to attend an event.','She sent out invitations to fifty guests.'),(2510,'bride','невеста','COMMON',202,'en-ru','noun','celebrations','A woman on her wedding day.','The bride walked slowly down the aisle.'),(2511,'groom','жених','COMMON',202,'en-ru','noun','celebrations','A man on his wedding day.','The groom waited nervously at the altar.'),(2512,'wreath','венок','UNCOMMON',202,'en-ru','noun','celebrations','A circular arrangement of flowers or leaves used as decoration.','They hung a Christmas wreath on the front door.'),(2513,'streamers','серпантин','UNCOMMON',202,'en-ru','noun','celebrations','Long narrow strips of coloured paper used as party decoration.','Coloured streamers hung from the ceiling of the party hall.'),(2514,'bouquet','букет','UNCOMMON',202,'en-ru','noun','celebrations','An attractively arranged bunch of flowers.','The bride carried a bouquet of white roses.'),(2515,'lantern','фонарь / фонарик','UNCOMMON',202,'en-ru','noun','celebrations','A transparent case enclosing a light, often used decoratively.','Paper lanterns were lit and released into the night sky.')""")
                db.execSQL("""INSERT OR IGNORE INTO words(id,original,translation,rarity,setId,languagePair,pos,semanticGroup,definition,example) VALUES (2516,'wrapping','упаковочная бумага','UNCOMMON',202,'en-ru','noun','celebrations','Paper or material used to cover a gift.','She chose shiny gold wrapping for all the Christmas presents.'),(2517,'procession','процессия','RARE',242,'en-ru','noun','celebrations','A group of people moving in an orderly way as part of a ceremony.','A candlelit procession moved through the town square.'),(2518,'tribute','дань уважения','RARE',242,'en-ru','noun','celebrations','Something done or said to show respect for someone.','Friends gathered to pay tribute to the retiring headteacher.'),(2519,'stocking','рождественский носок','RARE',242,'en-ru','noun','celebrations','A large sock hung up on Christmas Eve to be filled with gifts.','The children hung their stockings by the fireplace before bed.'),(2520,'revelry','веселье / разгул','EPIC',242,'en-ru','noun','celebrations','Lively and noisy celebrations or merrymaking.','The sounds of revelry could be heard throughout the night.'),(2521,'vet','ветеринар','COMMON',203,'en-ru','noun','professions','A doctor who treats animals.','She took the cat to the vet for its annual check-up.'),(2522,'accountant','бухгалтер','UNCOMMON',203,'en-ru','noun','professions','A professional who manages financial records.','The company''s accountant filed the annual tax return.'),(2523,'psychologist','психолог','UNCOMMON',203,'en-ru','noun','professions','A specialist in the science of the mind and behaviour.','She visited a psychologist to help manage her anxiety.'),(2524,'paramedic','фельдшер / парамедик','UNCOMMON',203,'en-ru','noun','professions','A trained medical worker who gives emergency treatment.','The paramedic stabilised the patient before the ambulance arrived.'),(2525,'notary','нотариус','RARE',243,'en-ru','noun','professions','A person authorised to certify legal documents.','The contract must be signed in front of a notary.'),(2526,'solicitor','солиситор / адвокат','RARE',243,'en-ru','noun','professions','A lawyer who advises clients and prepares legal documents.','She hired a solicitor to handle the property purchase.'),(2527,'curator','куратор / хранитель','RARE',243,'en-ru','noun','professions','A person in charge of a museum''s collection or an exhibition.','The curator arranged the new exhibition of modern art.'),(2528,'stockbroker','биржевой брокер','EPIC',243,'en-ru','noun','professions','A person who buys and sells shares on behalf of clients.','Her stockbroker advised her to diversify her investment portfolio.'),(2529,'coroner','коронер','EPIC',243,'en-ru','noun','professions','An official who investigates unexpected or suspicious deaths.','The coroner concluded that the death was due to natural causes.'),(2530,'actuary','актуарий','LEGENDARY',243,'en-ru','noun','professions','A statistician who calculates insurance risks and premiums.','The actuary calculated the probability of the insured event occurring.'),(2531,'tap','кран','COMMON',204,'en-ru','noun','home','A device for controlling the flow of water from a pipe.','Turn off the tap after washing your hands.'),(2532,'bin','мусорное ведро','COMMON',204,'en-ru','noun','home','A container for waste or rubbish.','Empty the bin before it overflows.'),(2533,'fuse','предохранитель','UNCOMMON',204,'en-ru','noun','home','A safety device that cuts the electrical circuit if current is too high.','The fuse blew when too many appliances were plugged in at once.'),(2534,'radiator','радиатор / батарея','UNCOMMON',204,'en-ru','noun','home','A metal device through which hot water flows to heat a room.','She draped a wet towel over the radiator to dry it.'),(2535,'windowsill','подоконник','UNCOMMON',204,'en-ru','noun','home','The ledge at the bottom of a window.','She kept a row of potted herbs on the windowsill.'),(2536,'floorboard','половица','RARE',244,'en-ru','noun','home','One of the long wooden planks forming a floor.','One of the floorboards squeaked every time someone walked over it.'),(2537,'worktop','столешница / рабочая поверхность','RARE',244,'en-ru','noun','home','A flat surface in a kitchen for preparing food.','She wiped down the worktop after chopping vegetables.'),(2538,'insulation','изоляция / утепление','RARE',244,'en-ru','noun','home','Material used to prevent heat or sound from passing through walls.','Good roof insulation can cut heating bills significantly.'),(2539,'cistern','бачок унитаза / резервуар','EPIC',244,'en-ru','noun','home','A tank for storing water, especially the tank above a toilet.','The cistern was refilling slowly after each flush.'),(2540,'skirting board','плинтус','EPIC',244,'en-ru','noun','home','A narrow board fixed along the base of an interior wall.','Paint the skirting boards white to match the door frames.')""")
                db.execSQL("""INSERT OR IGNORE INTO words(id,original,translation,rarity,setId,languagePair,pos,semanticGroup,definition,example) VALUES (2541,'solo','соло','UNCOMMON',205,'en-ru','noun','music','A piece of music or a passage performed by one person.','The guitarist played a breathtaking solo in the middle of the song.'),(2542,'ballad','баллада','UNCOMMON',205,'en-ru','noun','music','A slow, sentimental song or poem that tells a story.','She sang a beautiful ballad about lost love.'),(2543,'pitch','высота звука','RARE',205,'en-ru','noun','music','The quality of a sound as determined by its frequency.','She has perfect pitch and can identify any note by ear.'),(2544,'refrain','припев / рефрен','RARE',205,'en-ru','noun','music','A regularly repeated part of a song or poem, usually at the end of each verse.','Everyone joined in for the refrain.'),(2545,'duet','дуэт','UNCOMMON',205,'en-ru','noun','music','A performance by two musicians or singers.','They sang a duet that brought the audience to tears.'),(2546,'cast','актёрский состав','UNCOMMON',206,'en-ru','noun','cinema','All the actors performing in a film or play.','The cast included several award-winning actors.'),(2547,'genre','жанр','UNCOMMON',206,'en-ru','noun','cinema','A category of artistic work defined by style, form, or content.','Her favourite film genre is psychological thriller.'),(2548,'director','режиссёр','COMMON',206,'en-ru','noun','cinema','A person who supervises the making of a film.','The director won an Oscar for the film.'),(2549,'cameo','камео','RARE',245,'en-ru','noun','cinema','A brief appearance by a famous person in a film.','The director made a cameo in the final scene.'),(2550,'synopsis','синопсис / краткое содержание','EPIC',245,'en-ru','noun','cinema','A brief summary of the plot of a film, book, or play.','Read the synopsis before watching to understand the context.'),(2551,'chop','нарезать / рубить','UNCOMMON',207,'en-ru','verb','cooking','To cut food into pieces with a knife.','Chop the onion finely before adding it to the pan.'),(2552,'dice','нарезать кубиками','UNCOMMON',207,'en-ru','verb','cooking','To cut food into small even cubes.','Dice the carrot and celery into half-centimetre pieces.'),(2553,'knead','замешивать (тесто)','RARE',207,'en-ru','verb','cooking','To work dough with the hands to make it smooth and elastic.','Knead the bread dough for ten minutes until it springs back.'),(2554,'drizzle','сбрызгивать / поливать тонкой струйкой','RARE',207,'en-ru','verb','cooking','To pour a thin stream of liquid over food.','Drizzle olive oil over the salad just before serving.'),(2555,'render','вытапливать (жир)','EPIC',207,'en-ru','verb','cooking','To melt fat out of meat by cooking it slowly.','Render the duck fat over low heat before frying the potatoes.'),(2556,'bulb','луковица','COMMON',208,'en-ru','noun','gardening','A rounded underground plant organ that stores food for the plant.','Plant tulip bulbs in autumn for spring flowers.'),(2557,'seedling','росток / рассада','UNCOMMON',208,'en-ru','noun','gardening','A young plant grown from a seed.','Transplant the seedlings outdoors once the frost has passed.'),(2558,'sap','сок растения','UNCOMMON',208,'en-ru','noun','gardening','The fluid that circulates through a plant, carrying nutrients.','Maple sap is collected in spring to make syrup.'),(2559,'topsoil','верхний слой почвы','RARE',246,'en-ru','noun','gardening','The upper layer of soil where most plant roots grow.','Add a layer of topsoil to improve growing conditions.'),(2560,'graft','прививать / прививка','RARE',246,'en-ru','verb','gardening','To attach a shoot from one plant onto another so they grow together.','He grafted a new variety onto the old rootstock.'),(2561,'blight','болезнь растений / губительный фактор','RARE',246,'en-ru','noun','gardening','A disease that damages or destroys plants.','The potato blight destroyed the entire harvest.'),(2562,'furrow','борозда','EPIC',246,'en-ru','noun','gardening','A long narrow trench made in the ground for planting seeds.','He dug furrows across the field and planted seeds in each one.'),(2563,'spam','спам','COMMON',209,'en-ru','noun','internet','Unwanted messages sent in bulk over the internet.','Check your spam folder in case the email was filtered.'),(2564,'screenshot','скриншот','COMMON',209,'en-ru','noun','internet','An image captured of what is displayed on a screen.','Take a screenshot of the error message and send it to support.'),(2565,'domain','домен','UNCOMMON',209,'en-ru','noun','internet','The unique address of a website on the internet.','Register a domain before someone else takes it.')""")
                db.execSQL("""INSERT OR IGNORE INTO words(id,original,translation,rarity,setId,languagePair,pos,semanticGroup,definition,example) VALUES (2566,'plug-in','плагин','UNCOMMON',209,'en-ru','noun','internet','A software add-on that extends the functionality of a program.','Install the plug-in to enable video playback in the browser.'),(2567,'interface','интерфейс','UNCOMMON',209,'en-ru','noun','internet','The way in which a user interacts with a computer or app.','The new interface is much more intuitive than the old one.'),(2568,'vulnerability','уязвимость (в безопасности)','EPIC',247,'en-ru','noun','internet','A weakness in software that can be exploited by attackers.','The security team patched the vulnerability within hours.')""")
            }
        }
        /** Adds isPreset flag to decks so preset decks can be safely replaced on app updates. */
        val MIGRATION_29_30 = object : Migration(29, 30) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE decks ADD COLUMN isPreset INTEGER NOT NULL DEFAULT 0")
            }
        }
        /**
         * Cleans up legacy preset decks that existed before the isPreset flag was introduced.
         * Those decks got isPreset=0 from the DEFAULT in MIGRATION_29_30, so they weren't
         * removed by migratePresetDecks(). Mark them all as preset now so the next
         * migratePresetDecks() call (triggered by PresetDecksVersion bump to 3) deletes them.
         */
        val MIGRATION_30_31 = object : Migration(30, 31) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("UPDATE decks SET isPreset = 1 WHERE isPreset = 0")
            }
        }
        /**
         * Adds languagePair column to decks table.
         * Deletes all Hebrew words that had auto-generated IDs (id=0 → DB-assigned),
         * which caused duplicates on every WordDataVersion bump. New explicit-ID
         * Hebrew words (10001+) will be re-inserted by WordLoader on next launch.
         * Orphaned progress and collection rows are cleaned up.
         */
        val MIGRATION_31_32 = object : Migration(31, 32) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE decks ADD COLUMN languagePair TEXT NOT NULL DEFAULT 'en-ru'")
                db.execSQL("DELETE FROM words WHERE languagePair = 'he-ru'")
                db.execSQL("DELETE FROM word_sets WHERE languagePair = 'he-ru'")
                db.execSQL("DELETE FROM progress WHERE wordId NOT IN (SELECT id FROM words)")
                db.execSQL("DELETE FROM collection WHERE wordId NOT IN (SELECT id FROM words)")
            }
        }

        /**
         * Adds [isDefaultPvpCard] column and a UNIQUE index on (original, languagePair).
         *
         * The deduplication step runs first to handle any legacy duplicate rows that may
         * exist in older installs — keeping the highest-ID row per (original, languagePair)
         * pair so that the most recent data wins. After deduplication the UNIQUE index is
         * guaranteed to succeed.
         */
        val MIGRATION_32_33 = object : Migration(32, 33) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // 1. Remove legacy duplicates — keep the row with the highest id.
                db.execSQL("""
                    DELETE FROM words
                    WHERE id NOT IN (
                        SELECT MAX(id) FROM words GROUP BY original, languagePair
                    )
                """.trimIndent())
                // 2. Add the new column (DEFAULT 0 = not a default PvP card).
                db.execSQL("ALTER TABLE words ADD COLUMN isDefaultPvpCard INTEGER NOT NULL DEFAULT 0")
                // 3. Enforce uniqueness going forward.
                db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_words_original_languagePair` ON words(original, languagePair)")
            }
        }

        /**
         * Full ID renumbering:
         *   - All word IDs now follow the formula: setId × 100 + position_in_set (1–25)
         *   - Hebrew set IDs renumbered from 101–117 to 1001–1017
         *   - Language ID blocks: en-ru → sets 1–999 / words 101–99 999
         *                         he-ru → sets 1001–1999 / words 100 101–199 999
         *
         * All word-referencing tables are cleared; WordLoader re-inserts fresh data
         * on the next launch (triggered by WordDataVersion bump).
         */
        /**
         * Creates the [retained_favorites] helper table used to survive word_set wipes.
         *
         * CONVENTION FOR FUTURE MIGRATIONS that delete word_sets:
         *   1. Before deleting: INSERT OR REPLACE INTO retained_favorites SELECT id FROM word_sets WHERE isFavorite = 1
         *   2. Proceed with the delete as usual.
         *   WordLoader.doLoad() will restore isFavorite and clear the table automatically.
         */
        /**
         * Full word-data reset after the rarity-rework refactor (2026-04).
         * Saves favourite sets, clears all word-referencing tables; WordLoader
         * re-inserts fresh data on next launch (triggered by WordDataVersion bump).
         */
        val MIGRATION_35_36 = object : Migration(35, 36) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("INSERT OR REPLACE INTO retained_favorites SELECT id FROM word_sets WHERE isFavorite = 1")
                db.execSQL("DELETE FROM progress")
                db.execSQL("DELETE FROM collection")
                db.execSQL("DELETE FROM deck_cards")
                db.execSQL("DELETE FROM words")
                db.execSQL("DELETE FROM word_sets")
            }
        }

        val MIGRATION_34_35 = object : Migration(34, 35) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS retained_favorites (setId INTEGER NOT NULL, PRIMARY KEY(setId))"
                )
            }
        }

        val MIGRATION_33_34 = object : Migration(33, 34) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DELETE FROM progress")
                db.execSQL("DELETE FROM collection")
                db.execSQL("DELETE FROM deck_cards")
                db.execSQL("DELETE FROM words")
                db.execSQL("DELETE FROM word_sets")
            }
        }

        /**
         * Adds topic and level columns to word_sets.
         * Creates the word_set_membership join table and populates it
         * from the existing setId column on words.
         */
        /** Removes the UNIQUE constraint on (original, languagePair) so the same word can appear in multiple sets. */
        val MIGRATION_37_38 = object : Migration(37, 38) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DROP INDEX IF EXISTS `index_words_original_languagePair`")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_words_original_languagePair` ON `words`(`original`, `languagePair`)")
            }
        }

        /**
         * Adds isFillInBlankSafe column to the words table. Default 1 (true) — existing
         * rows are assumed safe. Historically the flag was flipped to 0 by
         * scripts/validate/mark_ambiguous_blanks.py for any sibling-semantic-group
         * neighbours; today that heuristic is superseded by the FILL_IN_BLANK
         * exclusions pipeline (see docs/claude/fill-in-blank-pipeline.md), and the
         * flag stays false only for form_mismatch and genuinely generic examples.
         */
        val MIGRATION_38_39 = object : Migration(38, 39) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE words ADD COLUMN isFillInBlankSafe INTEGER NOT NULL DEFAULT 1")
            }
        }

        /**
         * Adds fillInBlankExclusions column — comma-separated list of word IDs that also
         * fit this word's example sentence. QuizBuilder filters these out of the distractor
         * pool for FILL_IN_BLANK to prevent frustrating ambiguity. Empty by default;
         * populated by the LLM labeling pipeline.
         */
        val MIGRATION_39_40 = object : Migration(39, 40) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE words ADD COLUMN fillInBlankExclusions TEXT NOT NULL DEFAULT ''")
            }
        }

        /**
         * Per-language achievement progress.
         * - achievements: composite PK (id, languagePair) — same achievement
         *   can be unlocked separately per language, granting language-specific
         *   reward cards.
         * - study_streaks: composite PK (date, languagePair) — streak counters
         *   tracked per language.
         * - pvp_matches: new column languagePair (the deck's language).
         *
         * Achievements/streaks tables are wiped and recreated; pre-existing
         * progress on those was tied to a single global state and can't be
         * mapped meaningfully to per-language entries. Collection/decks/
         * progress (word-level) are preserved.
         */
        val MIGRATION_40_41 = object : Migration(40, 41) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DROP TABLE IF EXISTS achievements")
                db.execSQL(
                    """CREATE TABLE achievements (
                        id TEXT NOT NULL,
                        languagePair TEXT NOT NULL,
                        unlockedAt INTEGER,
                        rewardWordId INTEGER,
                        PRIMARY KEY(id, languagePair)
                    )"""
                )
                db.execSQL("DROP TABLE IF EXISTS study_streaks")
                db.execSQL(
                    """CREATE TABLE study_streaks (
                        date INTEGER NOT NULL,
                        languagePair TEXT NOT NULL,
                        PRIMARY KEY(date, languagePair)
                    )"""
                )
                db.execSQL("ALTER TABLE pvp_matches ADD COLUMN languagePair TEXT NOT NULL DEFAULT 'en-ru'")
            }
        }

        /**
         * v42: индексы Room на горячих WHERE/ORDER путях `WordDao` —
         *  languagePair, rarity, isDefaultPvpCard, (semanticGroup, languagePair), setId.
         *
         * Раньше эти поля сканировались по всей таблице (~17k строк) на каждый
         * запрос. Index (original, languagePair) уже существовал с ранних версий —
         * не пересоздаём. CREATE INDEX IF NOT EXISTS — идемпотентно: на свежей v42
         * установке индексы уже созданы Room'ом по @Entity, и migration — no-op;
         * на апгрейде с v41 миграция их создаёт явно вместо опоры на destructive
         * fallback (см. [provideDatabase] в DatabaseModule).
         *
         * Имена точно повторяют генерацию Room — `index_{table}_{col}[_{col}…]`.
         */
        /**
         * v44: добавляем pvp_matches.deviceOwnerIndex для подсчёта побед по роли,
         * а не по имени. Старая логика wins = count { winnerName == player1Name }
         * сыпалась при равных именах («Игрок» vs «Игрок» в pass-and-play) — оба
         * счётчика wins/losses ловили один и тот же матч.
         *
         * Колонка nullable: легаси-строки (до миграции) получают NULL и не
         * учитываются ни как победы, ни как поражения. Прогресс «лучший счёт»
         * (bestPvpScore) для них тоже игнорируется — иначе он показывал бы
         * максимум по player1Score, что неверно для online-PvP где client
         * мог играть P2.
         */
        val MIGRATION_43_44 = object : Migration(43, 44) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE pvp_matches ADD COLUMN deviceOwnerIndex INTEGER")
            }
        }
        /**
         * Adds progress.isMastered — replaces the old "zero incorrectCount to drop a word
         * from the problem list" hack with an explicit flag, so accuracy stats keep the
         * real mistake history. Default 0: nothing is mastered until the user masters it.
         */
        val MIGRATION_44_45 = object : Migration(44, 45) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE progress ADD COLUMN isMastered INTEGER NOT NULL DEFAULT 0")
            }
        }

        /**
         * Adds words.senseNote — the sense hint for ambiguous headwords («key» → «в музыке»).
         * Nullable, no default needed; WordLoader refills words on the WordDataVersion bump.
         */
        val MIGRATION_45_46 = object : Migration(45, 46) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE words ADD COLUMN senseNote TEXT")
            }
        }

        /** Adds progress.isKnown — «Я знаю это слово». Default 0: nothing is known until marked. */
        val MIGRATION_46_47 = object : Migration(46, 47) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE progress ADD COLUMN isKnown INTEGER NOT NULL DEFAULT 0")
            }
        }

        /**
         * Adds progress.levelBeforeKnown, so «Вернуть в изучение» restores the old level.
         * Words already marked on v47 get NULL → un-marking them keeps the current level.
         */
        val MIGRATION_47_48 = object : Migration(47, 48) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE progress ADD COLUMN levelBeforeKnown INTEGER")
            }
        }

        /** Adds words.fillInBlankDistractors — FILL_IN_BLANK whitelist ("|"-separated). */
        val MIGRATION_48_49 = object : Migration(48, 49) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE words ADD COLUMN fillInBlankDistractors TEXT NOT NULL DEFAULT ''")
            }
        }

        /** Adds words.quizConflicts — set-mates never shown as options (CSV of ids). */
        val MIGRATION_49_50 = object : Migration(49, 50) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE words ADD COLUMN quizConflicts TEXT NOT NULL DEFAULT ''")
            }
        }

        /**
         * v43: удаление таблицы word_set_membership.
         *
         * Таблица создавалась в v37 (см. MIGRATION_36_37 ниже) и заполнялась
         * WordLoader'ом на каждый load — но НИКТО не читал. DAO имел два
         * метода-чтения (getWordsForSet, getCountForSet), оба unreferenced.
         * setId-фильтр везде шёл напрямую через `words.setId`, а не через join.
         *
         * Удаляем entity, DAO и колл-сайты в WordLoader; миграция DROP'ает таблицу
         * + её индекс. SQLite автоматически уберёт индекс при DROP TABLE, но
         * DROP INDEX IF EXISTS перед DROP TABLE — defensive (на случай, если в
         * будущем какая-то v-bump переопределит порядок).
         */
        val MIGRATION_42_43 = object : Migration(42, 43) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("DROP INDEX IF EXISTS `index_word_set_membership_setId`")
                db.execSQL("DROP TABLE IF EXISTS word_set_membership")
            }
        }

        val MIGRATION_41_42 = object : Migration(41, 42) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // Включаем index (original, languagePair) тоже — он, скорее всего, уже
                // существует с ранних версий, но IF NOT EXISTS гарантирует полноту v42-схемы
                // независимо от того, какие индексы реально лежали на v41-установке.
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_words_original_languagePair` ON `words` (`original`, `languagePair`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_words_languagePair` ON `words` (`languagePair`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_words_rarity` ON `words` (`rarity`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_words_isDefaultPvpCard` ON `words` (`isDefaultPvpCard`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_words_semanticGroup_languagePair` ON `words` (`semanticGroup`, `languagePair`)")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_words_setId` ON `words` (`setId`)")
            }
        }

        val MIGRATION_36_37 = object : Migration(36, 37) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE word_sets ADD COLUMN topic TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE word_sets ADD COLUMN level INTEGER NOT NULL DEFAULT 0")
                db.execSQL("""
                    CREATE TABLE IF NOT EXISTS word_set_membership (
                        wordId INTEGER NOT NULL,
                        setId  INTEGER NOT NULL,
                        PRIMARY KEY (wordId, setId)
                    )
                """)
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_word_set_membership_setId` ON `word_set_membership`(`setId`)")
                db.execSQL("INSERT OR IGNORE INTO word_set_membership (wordId, setId) SELECT id, setId FROM words")
            }
        }
    }
}
