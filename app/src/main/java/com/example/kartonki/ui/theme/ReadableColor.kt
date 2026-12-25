package com.example.kartonki.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance

/** WCAG contrast for normal text; large bold titles need only [CONTRAST_LARGE_TEXT]. */
internal const val CONTRAST_TEXT = 4.5f
internal const val CONTRAST_LARGE_TEXT = 3f

/**
 * An accent (gold, rarity, green/red) used as TEXT on the theme background. The accents are
 * picked for the dark theme; on the light one they are darkened until readable, keeping the
 * hue. Borders, glows and fills use the original color; so does text on always-dark plates.
 */
@Composable
fun Color.readable(minContrast: Float = CONTRAST_TEXT): Color {
    val background = MaterialTheme.colorScheme.surfaceVariant
    if (background.luminance() < 0.5f) return this
    return remember(this, background, minContrast) { darkenedFor(background, minContrast) }
}

internal fun Color.darkenedFor(background: Color, minContrast: Float): Color {
    var result = this
    var step = 0
    while (contrast(result, background) < minContrast && step < 20) {
        step++
        result = lerp(this, Color.Black, step / 20f)
    }
    return result
}

internal fun contrast(a: Color, b: Color): Float {
    val la = a.luminance() + 0.05f
    val lb = b.luminance() + 0.05f
    return maxOf(la, lb) / minOf(la, lb)
}
