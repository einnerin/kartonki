package com.example.kartonki.ui.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.em
import com.example.kartonki.domain.model.Word

/**
 * The foreign word followed by its sense hint in small grey text — «key (в музыке)».
 * Use wherever the foreign word is shown as a LABEL or PROMPT (cards, word lists, quiz
 * question, answer panel). Never for answer options: a hint on only one option would
 * give the answer away. See [Word.senseNote].
 */
@Composable
fun Word.originalWithSense(): AnnotatedString = withSense(original, senseNote)

@Composable
fun withSense(original: String, senseNote: String?): AnnotatedString {
    val noteColor = MaterialTheme.colorScheme.onSurfaceVariant
    return buildAnnotatedString {
        append(original)
        if (!senseNote.isNullOrBlank()) {
            withStyle(SpanStyle(color = noteColor, fontWeight = FontWeight.Normal, fontSize = 0.7.em)) {
                append(" ($senseNote)")
            }
        }
    }
}
