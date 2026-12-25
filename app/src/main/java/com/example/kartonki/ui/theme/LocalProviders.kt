package com.example.kartonki.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.example.kartonki.util.TtsManager

/** Setting «Озвучивать слово после ответа». */
val LocalAutoSpeak = staticCompositionLocalOf { false }

/** Provides [TtsManager] to any composable in the tree. Null outside MainActivity. */
val LocalTtsManager = staticCompositionLocalOf<TtsManager?> { null }
