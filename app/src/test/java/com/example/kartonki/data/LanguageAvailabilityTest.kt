package com.example.kartonki.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Guards the "paused language" switch: whatever is not in
 * [LanguageAvailability.ENABLED_PAIRS] must never reach the device DB or UI.
 */
class LanguageAvailabilityTest {

    @Test
    fun `default pair is enabled`() {
        assertTrue(LanguageAvailability.isEnabled(LanguageAvailability.DEFAULT_PAIR))
    }

    @Test
    fun `disabled or missing stored pair falls back to default`() {
        assertEquals(LanguageAvailability.DEFAULT_PAIR, LanguageAvailability.coerce(null))
        assertEquals(LanguageAvailability.DEFAULT_PAIR, LanguageAvailability.coerce("xx-yy"))
        for (pair in LanguageAvailability.ENABLED_PAIRS) {
            assertEquals(pair, LanguageAvailability.coerce(pair))
        }
    }

    @Test
    fun `shipped seed data contains only enabled pairs`() {
        val enabled = LanguageAvailability.ENABLED_PAIRS
        val badSets = WordRegistry.enabledSets.filter { it.languagePair !in enabled }
        val badWords = WordRegistry.enabledWords.filter { it.languagePair !in enabled }
        val badDecks = WordRegistry.enabledPrebuiltDecks.filter { it.languagePair !in enabled }
        assertTrue("sets of disabled pairs leak: ${badSets.take(5)}", badSets.isEmpty())
        assertTrue("words of disabled pairs leak: ${badWords.take(5).map { it.original }}", badWords.isEmpty())
        assertTrue("decks of disabled pairs leak: ${badDecks.take(5).map { it.name }}", badDecks.isEmpty())
    }

    @Test
    fun `every enabled pair still ships content`() {
        for (pair in LanguageAvailability.ENABLED_PAIRS) {
            assertTrue("no sets for $pair", WordRegistry.enabledSets.any { it.languagePair == pair })
            assertTrue("no words for $pair", WordRegistry.enabledWords.any { it.languagePair == pair })
        }
    }
}
