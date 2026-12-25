package com.example.kartonki.util

import org.junit.Assert.assertEquals
import org.junit.Test

class ThumbnailTest {
    @Test fun `big photo is scaled down but not below the target`() {
        assertEquals(8, sampleSize(side = 3000, minSide = 256))
        assertEquals(2, sampleSize(side = 512, minSide = 256))
    }

    @Test fun `small or unreadable picture is kept as is`() {
        assertEquals(1, sampleSize(side = 200, minSide = 256))
        assertEquals(1, sampleSize(side = -1, minSide = 256))
    }
}
