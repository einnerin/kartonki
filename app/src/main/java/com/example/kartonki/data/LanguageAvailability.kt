package com.example.kartonki.data

/**
 * Which study language pairs are visible in the app.
 *
 * Seed data for every language stays in the source code (and is still checked by
 * validators / SeedDataAuditTest via [WordRegistry.allWords]); this switch only
 * controls what reaches the device DB and the UI.
 *
 * he-ru is paused (2026-12-22): no native-speaker reviewer was found, so the
 * Hebrew content can't be verified to release quality. To bring it back, set
 * [HEBREW_ENABLED] to true and bump [WordDataVersion.CURRENT] — word IDs are
 * deterministic, so users' old Hebrew progress/collection rows re-attach.
 */
object LanguageAvailability {

    const val DEFAULT_PAIR = "en-ru"

    /** `const`, so that R8 removes the whole Hebrew seed from the APK while it is off. */
    const val HEBREW_ENABLED = false

    val ENABLED_PAIRS: Set<String> = if (HEBREW_ENABLED) setOf("en-ru", "he-ru") else setOf("en-ru")

    fun isEnabled(pair: String): Boolean = pair in ENABLED_PAIRS

    /** Falls back to [DEFAULT_PAIR] when a stored pair has been disabled. */
    fun coerce(pair: String?): String =
        if (pair != null && isEnabled(pair)) pair else DEFAULT_PAIR
}
