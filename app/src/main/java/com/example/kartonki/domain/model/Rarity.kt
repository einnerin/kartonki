package com.example.kartonki.domain.model

/**
 * User-facing names live in AppStrings — use [com.example.kartonki.ui.theme.localizedName]
 * (there is deliberately no English display name here: it leaked into the Russian UI).
 */
enum class Rarity(
    val points: Int,
    val colorArgb: Long,
    val deckLimit: Int,
) {
    COMMON(1, 0xFFAAAAAA, 8),
    UNCOMMON(2, 0xFF4CAF50, 6),
    RARE(4, 0xFF4A90E2, 4),
    EPIC(7, 0xFF9B51E0, 2),
    LEGENDARY(12, 0xFFF5A623, 1),
    ;

    companion object {
        /** Maps set level (1–5) to the canonical rarity for display and filtering. */
        fun fromLevel(level: Int): Rarity = when (level) {
            1 -> COMMON
            2 -> UNCOMMON
            3 -> RARE
            4 -> EPIC
            5 -> LEGENDARY
            else -> COMMON
        }
    }
}
