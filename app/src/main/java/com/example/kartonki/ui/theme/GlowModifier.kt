package com.example.kartonki.ui.theme

import android.graphics.BlurMaskFilter
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Draws a soft colored glow behind the composable, simulating CCG card rarity glow.
 */
fun Modifier.glowEffect(
    color: Color,
    glowRadius: Dp = 12.dp,
    cornerRadius: Dp = 12.dp,
    alpha: Float = 0.55f,
): Modifier = glowEffect(color, glowRadius, cornerRadius) { alpha }

/** [alpha] is read while drawing: an animated glow redraws without recomposing the content. */
fun Modifier.glowEffect(
    color: Color,
    glowRadius: Dp,
    cornerRadius: Dp,
    alpha: () -> Float,
): Modifier = drawWithCache {
    val paint = Paint()
    val frameworkPaint = paint.asFrameworkPaint().apply {
        isAntiAlias = true
        maskFilter = BlurMaskFilter(glowRadius.toPx(), BlurMaskFilter.Blur.NORMAL)
    }
    val cr = cornerRadius.toPx()
    onDrawBehind {
        frameworkPaint.color = color.copy(alpha = alpha()).toArgb()
        drawIntoCanvas { it.drawRoundRect(0f, 0f, size.width, size.height, cr, cr, paint) }
    }
}
