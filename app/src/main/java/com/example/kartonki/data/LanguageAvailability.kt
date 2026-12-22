package com.example.kartonki.data

/**
 * Which study language pairs are visible in the app.
 *
 * Seed data for every language stays in the source code (and is still checked by
 * validators / SeedDataAuditTest via [WordRegistry.allWords]); this switch only
 * controls what reaches the device DB and the UI.
 *
 * he-ru is paused (2026-12-22): no native-speaker reviewer was found, so the
 * Hebrew content can't be verified to release quality. To bring it back, add
 * "he-ru" to [ENABLED_PAIRS] and bump [WordDataVersion.CURRENT] — word IDs are
 * deterministic, so users' old Hebrew progress/collection rows re-attach.
 */
object LanguageAvailability {

    const val DEFAULT_PAIR = "en-ru"

    val ENABLED_PAIRS: Set<String> = setOf("en-ru")

    fun isEnabled(pair: String): Boolean = pair in ENABLED_PAIRS

    /** Falls back to [DEFAULT_PAIR] when a stored pair has been disabled. */
    fun coerce(pair: String?): String =
        if (pair != null && isEnabled(pair)) pair else DEFAULT_PAIR
}
