package com.example.kartonki.ui.screen.study

import androidx.activity.compose.BackHandler
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

/**
 * Asks before leaving a lesson that is under way ([inProgress]); otherwise leaves at once.
 * Handles the system back gesture itself; use the returned lambda for the toolbar arrow.
 */
@Composable
internal fun lessonExitGuard(inProgress: Boolean, onExit: () -> Unit): () -> Unit {
    var asking by rememberSaveable { mutableStateOf(false) }
    BackHandler(enabled = inProgress) { asking = true }
    if (asking && inProgress) {
        AlertDialog(
            onDismissRequest = { asking = false },
            title = { Text("Выйти из урока?") },
            text = {
                Text(
                    "Ответы сохранятся, но урок не засчитается: " +
                        "паки и серия дней растут только за пройденные до конца.",
                )
            },
            confirmButton = { Button(onClick = { asking = false }) { Text("Продолжить урок") } },
            dismissButton = {
                TextButton(onClick = { asking = false; onExit() }) { Text("Выйти") }
            },
        )
    }
    return { if (inProgress) asking = true else onExit() }
}
