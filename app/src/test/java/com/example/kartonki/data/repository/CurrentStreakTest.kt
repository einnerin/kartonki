package com.example.kartonki.data.repository

import org.junit.Assert.assertEquals
import org.junit.Test

class CurrentStreakTest {
    private val today = 20_000L

    @Test fun `no study days`() = assertEquals(0, currentStreak(emptyList(), today))

    @Test fun `today counts`() = assertEquals(3, currentStreak(listOf(today, today - 1, today - 2), today))

    @Test fun `streak is alive until today ends`() =
        assertEquals(2, currentStreak(listOf(today - 1, today - 2), today))

    @Test fun `missed yesterday breaks it`() =
        assertEquals(0, currentStreak(listOf(today - 2, today - 3), today))

    @Test fun `gap and duplicates`() =
        assertEquals(2, currentStreak(listOf(today, today, today - 1, today - 3), today))
}
