package com.example.kartonki.ui

import androidx.compose.ui.graphics.Color
import com.example.kartonki.domain.model.Rarity
import com.example.kartonki.ui.theme.AccentGold
import com.example.kartonki.ui.theme.CONTRAST_TEXT
import com.example.kartonki.ui.theme.LightSurfaceVar
import com.example.kartonki.ui.theme.contrast
import com.example.kartonki.ui.theme.darkenedFor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ReadableColorTest {
    @Test fun `every rarity and gold are readable as text in the light theme`() {
        (Rarity.entries.map { Color(it.colorArgb) } + AccentGold).forEach { accent ->
            val text = accent.darkenedFor(LightSurfaceVar, CONTRAST_TEXT)
            assertTrue("$accent → $text", contrast(text, LightSurfaceVar) >= CONTRAST_TEXT)
        }
    }

    @Test fun `already readable color is left alone`() =
        assertEquals(Color.Black, Color.Black.darkenedFor(LightSurfaceVar, CONTRAST_TEXT))
}
