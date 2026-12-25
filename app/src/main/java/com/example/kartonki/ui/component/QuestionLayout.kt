package com.example.kartonki.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Shared layout of a question (lessons, PvP): [question] on top, [options] at the bottom —
 * under the thumb. Whatever appears after the answer goes into [question] and fills the gap,
 * so the options stay where they were tapped. Long texts scroll; [questionKey] resets it.
 */
@Composable
fun QuestionLayout(
    questionKey: Any?,
    modifier: Modifier = Modifier,
    question: @Composable () -> Unit,
    options: @Composable () -> Unit,
) {
    val scroll = rememberScrollState()
    LaunchedEffect(questionKey) { scroll.scrollTo(0) }
    BoxWithConstraints(modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(scroll)
                .heightIn(min = maxHeight),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) { question() }
            Box(Modifier.padding(top = 16.dp)) { options() }
        }
    }
}
