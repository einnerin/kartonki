package com.example.kartonki.ui.screen.study

import com.example.kartonki.ui.component.originalWithSense
import com.example.kartonki.ui.theme.ruPlural
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.kartonki.domain.model.Word
import com.example.kartonki.ui.component.RarityBadge
import com.example.kartonki.ui.theme.LocalAppStrings

private val ErrorRed = Color(0xFFEF5350)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProblemWordsListScreen(
    onNavigateBack: () -> Unit,
    onStartSession: () -> Unit,
    onNavigateToDismissed: () -> Unit,
    viewModel: ProblemWordsListViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    com.example.kartonki.ui.component.OnResume { viewModel.reload() }

    // Dismiss-confirmation dialog — nullable word being confirmed.
    var dismissCandidate by remember { mutableStateOf<Word?>(null) }
    dismissCandidate?.let { word ->
        AlertDialog(
            onDismissRequest = { dismissCandidate = null },
            title = { Text("Убрать из работы над ошибками?") },
            text = {
                Text("\"${word.original}\" больше не будет появляться в этом списке. " +
                        "Слово никуда не пропадает — ты можешь учить его в обычных сетах, " +
                        "но оно перестанет считаться проблемным.")
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.dismissWord(word.id)
                    dismissCandidate = null
                }) { Text("Убрать") }
            },
            dismissButton = {
                TextButton(onClick = { dismissCandidate = null }) { Text("Отмена") }
            },
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Работа над ошибками") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = LocalAppStrings.current.back)
                    }
                },
                actions = {
                    if (state.words.isNotEmpty() && state.selectedCount < state.words.size) {
                        TextButton(onClick = viewModel::selectAll) {
                            Text("Выбрать все")
                        }
                    }
                    if (state.dismissedCount > 0) {
                        TextButton(onClick = onNavigateToDismissed) {
                            Text("Скрытые (${state.dismissedCount})")
                        }
                    }
                },
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
            ) {
                Button(
                    onClick = {
                        viewModel.commitSelectionAndStartSession()
                        onStartSession()
                    },
                    enabled = state.selectedCount > 0,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text("Начать (${state.selectedCount} ${ruPlural(state.selectedCount, "слово", "слова", "слов")})", fontWeight = FontWeight.Bold)
                }
            }
        },
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            when {
                state.isLoading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                state.words.isEmpty() -> {
                    Text(
                        "Проблемных слов нет 🎉",
                        modifier = Modifier.align(Alignment.Center),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                else -> {
                    Column(Modifier.fillMaxSize()) {
                        // Summary
                        Text(
                            text = "Найдено ${state.words.size} ${ruPlural(state.words.size, "проблемное слово", "проблемных слова", "проблемных слов")}. " +
                                   "Убери галочку, чтобы пропустить слово в этой сессии.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        )
                        HorizontalDivider()
                        LazyColumn(
                            contentPadding = PaddingValues(vertical = 4.dp),
                        ) {
                            items(state.words, key = { it.id }) { word ->
                                ProblemWordRow(
                                    word = word,
                                    isSelected = word.id in state.selectedIds,
                                    onToggle = { viewModel.toggleWord(word.id) },
                                    onDismiss = { dismissCandidate = word },
                                )
                                HorizontalDivider(
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProblemWordRow(
    word: Word,
    isSelected: Boolean,
    onToggle: () -> Unit,
    onDismiss: () -> Unit,
) {
    val rarityColor = Color(word.rarity.colorArgb)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Checkbox(
            checked = isSelected,
            onCheckedChange = { onToggle() },
        )
        val isRtl = word.languagePair.startsWith("he")
        val textAlign = if (isRtl) TextAlign.Right else TextAlign.Left
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = word.originalWithSense(),
                style = MaterialTheme.typography.bodyLarge.copy(
                    textDirection = if (isRtl) TextDirection.Rtl else TextDirection.Ltr,
                ),
                fontWeight = FontWeight.Medium,
                color = if (isSelected) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = textAlign,
                modifier = Modifier.fillMaxWidth(),
            )
            Text(
                text = word.translation,
                style = MaterialTheme.typography.bodySmall,
                color = if (isSelected) MaterialTheme.colorScheme.onSurfaceVariant
                        else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = textAlign,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        RarityBadge(rarity = word.rarity)
        IconButton(onClick = onDismiss) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Убрать из проблемных",
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
            )
        }
    }
}
