package com.example.kartonki.data.db

import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

/**
 * Guards raw `INSERT ... INTO table (cols) VALUES ...` statements in DAO `@Query`s.
 *
 * On a fresh install Room creates tables from the entity, WITHOUT SQL DEFAULTs.
 * A raw INSERT that omits a NOT NULL column therefore fails — and with
 * `INSERT OR IGNORE` it fails *silently* (SQLite applies IGNORE to NOT NULL
 * violations too). Upgraded installs don't notice, because their column came
 * from an `ALTER TABLE ... DEFAULT 0` migration. This exact bug (progress.isMastered,
 * DB v45) made fresh installs lose every study/PvP answer.
 *
 * The test reads the newest exported Room schema and checks that every raw INSERT
 * lists all NOT NULL columns that have no schema-level default.
 */
class RawInsertColumnsTest {

    private val projectDir: File = generateSequence(File("").absoluteFile) { it.parentFile }
        .first { File(it, "app/schemas").isDirectory || File(it, "schemas").isDirectory }

    private val schemaDir: File =
        listOf(File(projectDir, "app/schemas"), File(projectDir, "schemas"))
            .first { it.isDirectory }
            .resolve("com.example.kartonki.data.db.AppDatabase")

    private val daoDir: File =
        listOf(File(projectDir, "app/src/main/java"), File(projectDir, "src/main/java"))
            .first { it.isDirectory }
            .resolve("com/example/kartonki/data/db/dao")

    /**
     * table → NOT NULL columns without a DEFAULT, parsed from the `createSql` of the
     * latest schema JSON (plain regex: org.json is a stub in JVM unit tests).
     */
    private fun requiredColumns(): Map<String, Set<String>> {
        val latest = schemaDir.listFiles { f -> f.extension == "json" }!!
            .maxByOrNull { it.nameWithoutExtension.toInt() }!!
        val tableRe = Regex(""""tableName"\s*:\s*"(\w+)"\s*,\s*"createSql"\s*:\s*"((?:[^"\\]|\\.)*)"""")
        val columnRe = Regex("""`(\w+)` [A-Z]+([^,`]*)""")
        return tableRe.findAll(latest.readText()).associate { t ->
            val required = columnRe.findAll(t.groupValues[2])
                .filter { c -> "NOT NULL" in c.groupValues[2] && "DEFAULT" !in c.groupValues[2] }
                .map { it.groupValues[1] }
                .toSet()
            t.groupValues[1] to required
        }
    }

    private val insertRegex = Regex(
        """INSERT\s+(?:OR\s+\w+\s+)?INTO\s+`?(\w+)`?\s*\(([^)]*)\)""",
        RegexOption.IGNORE_CASE,
    )

    @Test
    fun `raw DAO inserts list every NOT NULL column`() {
        val required = requiredColumns()
        assertTrue("schema not found in $schemaDir", required.isNotEmpty())

        val daoFiles = daoDir.listFiles { f -> f.extension == "kt" }!!.toList()
        assertTrue("DAO sources not found in $daoDir", daoFiles.isNotEmpty())

        val problems = mutableListOf<String>()
        var checked = 0
        for (file in daoFiles) {
            for (m in insertRegex.findAll(file.readText())) {
                val table = m.groupValues[1]
                val listed = m.groupValues[2].split(',').map { it.trim().trim('`') }.toSet()
                val missing = (required[table] ?: continue) - listed
                checked++
                if (missing.isNotEmpty()) problems += "${file.name}: INSERT INTO $table misses $missing"
            }
        }
        assertTrue("no raw INSERT found — regex or paths broke", checked > 0)
        assertTrue(problems.joinToString("\n"), problems.isEmpty())
    }
}
