package com.example.kartonki.data.repository

import com.example.kartonki.domain.model.AchievementId
import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Достижение, которое никто не проверяет, получить нельзя — и «Легенду» вместе с ним.
 * Так «Коллекционер» был недостижим: checkAfterDeckChange() существовал, но его никто не вызывал.
 */
class AchievementTriggersTest {

    private val sources = File("src/main/java").walk().filter { it.extension == "kt" }.toList()
    private val repository = sources.single { it.name == "AchievementRepository.kt" }
    private val repositoryText = repository.readText()

    @Test
    fun `every achievement is unlocked somewhere in the repository`() {
        val missing = AchievementId.entries.filter { "unlock(AchievementId.${it.name}" !in repositoryText }
        assertTrue("Нет unlock() для: $missing", missing.isEmpty())
    }

    @Test
    fun `every entry point of the repository is called by the app`() {
        val others = sources.filter { it != repository && !it.name.startsWith("WordData") }.map { it.readText() }
        val entryPoints = Regex("""(?m)^ {4}suspend fun ((?:check|record)\w+)""").findAll(repositoryText).map { it.groupValues[1] }.toList()
        assertTrue(entryPoints.isNotEmpty())
        val dead = entryPoints.filter { name -> others.none { ".$name(" in it } }
        assertTrue("Проверки никто не вызывает: $dead", dead.isEmpty())
    }

    @Test
    fun `every private check is used`() {
        val dead = Regex("""private suspend fun (check\w+)""").findAll(repositoryText).map { it.groupValues[1] }
            .filter { Regex("""\b$it\(""").findAll(repositoryText).count() < 2 }.toList()
        assertTrue("Проверки не подключены: $dead", dead.isEmpty())
    }
}
