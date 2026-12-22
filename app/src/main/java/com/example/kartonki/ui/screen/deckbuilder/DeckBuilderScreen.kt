package com.example.kartonki.ui.screen.deckbuilder

import com.example.kartonki.ui.component.originalWithSense
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.kartonki.ui.component.SearchBar
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.kartonki.domain.model.DeckLevel
import com.example.kartonki.domain.model.Rarity
import com.example.kartonki.domain.model.Word
import com.example.kartonki.ui.component.DeckLevelBadge
import com.example.kartonki.ui.component.RarityBadge
import com.example.kartonki.ui.component.RarityFilterChips
import com.example.kartonki.ui.component.WordDetailOverlay
import com.example.kartonki.ui.theme.LocalAppStrings

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeckBuilderScreen(
    onNavigateBack: () -> Unit,
    viewModel: DeckBuilderViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val s = LocalAppStrings.current
    var levelMenuExpanded by remember { mutableStateOf(false) }
    var searchActive by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedWord by remember { mutableStateOf<Word?>(null) }
    // Fresh state (position 0) whenever filter or search changes
    val deckListState = remember(uiState.rarityFilter, searchQuery) { LazyListState() }
    val availableListState = remember(uiState.rarityFilter, searchQuery) { LazyListState() }
    val displayedDeckCards = remember(searchQuery, uiState.filteredDeckCards) {
        if (searchQuery.isEmpty()) uiState.filteredDeckCards
        else uiState.filteredDeckCards.filter {
            it.original.contains(searchQuery, ignoreCase = true) ||
            it.translation.contains(searchQuery, ignoreCase = true)
        }
    }
    val displayedAllCards = remember(searchQuery, uiState.filteredAllCards) {
        if (searchQuery.isEmpty()) uiState.filteredAllCards
        else uiState.filteredAllCards.filter {
            it.original.contains(searchQuery, ignoreCase = true) ||
            it.translation.contains(searchQuery, ignoreCase = true)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        if (uiState.deckName.isNotEmpty()) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(uiState.deckName, modifier = Modifier.weight(1f, fill = false))
                                Box(modifier = Modifier.padding(start = 8.dp)) {
                                    DeckLevelBadge(
                                        level = uiState.deckLevel,
                                        onClick = { levelMenuExpanded = true },
                                    )
                                    DropdownMenu(
                                        expanded = levelMenuExpanded,
                                        onDismissRequest = { levelMenuExpanded = false },
                                    ) {
                                        (1..DeckLevel.COUNT).forEach { level ->
                                            DropdownMenuItem(
                                                text = {
                                                    Row(
                                                        verticalAlignment = Alignment.CenterVertically,
                                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                    ) {
                                                        DeckLevelBadge(level)
                                                        Text(DeckLevel.nameFor(level))
                                                    }
                                                },
                                                onClick = {
                                                    viewModel.changeLevel(level)
                                                    levelMenuExpanded = false
                                                },
                                            )
                                        }
                                    }
                                }
                            }
                        } else {
                            Text(s.deckBuilderTitle)
                        }
                        Text(
                            text = s.deckBuilderSize(uiState.totalCards, DeckBuilderUiState.DECK_MAX_SIZE),
                            style = MaterialTheme.typography.labelSmall,
                            color = when {
                                !uiState.isFull -> MaterialTheme.colorScheme.error   // < 21: incomplete
                                uiState.isValid -> MaterialTheme.colorScheme.primary // 21/21 + valid: done
                                else            -> MaterialTheme.colorScheme.onSurfaceVariant // 21/21 + wrong composition: neutral (! badge handles it)
                            },
                        )
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = LocalAppStrings.current.back)
                    }
                },
                actions = {
                    IconButton(onClick = { searchActive = true }) {
                        Icon(Icons.Default.Search, contentDescription = "Поиск")
                    }
                },
            )
        },
    ) { innerPadding ->
        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            // Rarity slots row — clickable to toggle filter
            RarityFilterChips(
                activeFilters = uiState.rarityFilter,
                onToggle = { viewModel.toggleRarityFilter(it) },
                sublabelFor = { rarity ->
                    uiState.raritySlots.firstOrNull { it.rarity == rarity }
                        ?.let { "${it.used}/${it.limit}" } ?: ""
                },
                isOverLimitFor = { rarity ->
                    uiState.raritySlots.firstOrNull { it.rarity == rarity }?.isOverLimit == true
                },
            )
            SearchBar(
                visible = searchActive,
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                onClose = { searchActive = false; searchQuery = "" },
            )
            if (!searchActive) HorizontalDivider()

            // Tabs
            PrimaryTabRow(selectedTabIndex = uiState.selectedTab) {
                Tab(
                    selected = uiState.selectedTab == 0,
                    onClick = { viewModel.selectTab(0) },
                    text = { Text(s.deckTabInDeck(uiState.deckCards.size)) },
                )
                Tab(
                    selected = uiState.selectedTab == 1,
                    onClick = { viewModel.selectTab(1) },
                    text = { Text(s.deckTabAvailable(uiState.allOwnedCards.size)) },
                )
            }

            // Tab content — weight(1f) so LazyColumn is bounded and can scroll
            val deckCardIds = uiState.deckCardIds
            val errorColor = MaterialTheme.colorScheme.error
            val primaryColor = MaterialTheme.colorScheme.primary
            when (uiState.selectedTab) {
                0 -> CardList(
                    cards = displayedDeckCards,
                    listState = deckListState,
                    emptyText = s.deckEmptyDeck,
                    actionLabel = { "−" },
                    actionEnabled = { true },
                    actionColor = { errorColor },
                    onAction = { viewModel.removeCard(it) },
                    onWordClick = { selectedWord = it },
                    modifier = Modifier.weight(1f),
                )
                1 -> CardList(
                    cards = displayedAllCards,
                    listState = availableListState,
                    emptyText = s.deckEmptyAvailable,
                    actionLabel = { if (it.id in deckCardIds) "−" else "+" },
                    actionEnabled = { if (it.id in deckCardIds) true else uiState.canAdd(it) },
                    actionColor = { if (it.id in deckCardIds) errorColor else primaryColor },
                    onAction = { if (it.id in deckCardIds) viewModel.removeCard(it) else viewModel.addCard(it) },
                    onWordClick = { selectedWord = it },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }

    // Word detail overlay — system Back closes it before navigating away
    WordDetailOverlay(
        word = selectedWord,
        onDismiss = { selectedWord = null },
    )
}

@Composable
private fun CardList(
    cards: List<Word>,
    listState: LazyListState,
    emptyText: String,
    actionLabel: (Word) -> String,
    actionEnabled: (Word) -> Boolean,
    actionColor: (Word) -> Color,
    onAction: (Word) -> Unit,
    onWordClick: (Word) -> Unit,
    modifier: Modifier = Modifier,
) {
    if (cards.isEmpty()) {
        Box(modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(emptyText, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        return
    }
    LazyColumn(state = listState, modifier = modifier, contentPadding = PaddingValues(bottom = 16.dp)) {
        items(cards, key = { it.id }) { word ->
            DeckCardItem(
                word = word,
                actionLabel = actionLabel(word),
                enabled = actionEnabled(word),
                actionColor = actionColor(word),
                onAction = { onAction(word) },
                onWordClick = { onWordClick(word) },
            )
            HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp))
        }
    }
}

@Composable
private fun DeckCardItem(
    word: Word,
    actionLabel: String,
    enabled: Boolean,
    actionColor: Color,
    onAction: () -> Unit,
    onWordClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onWordClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        val isRtl = word.languagePair.startsWith("he")
        val textAlign = if (isRtl) TextAlign.Right else TextAlign.Left
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = word.originalWithSense(),
                style = MaterialTheme.typography.bodyLarge.copy(
                    textDirection = if (isRtl) TextDirection.Rtl else TextDirection.Ltr,
                ),
                fontWeight = FontWeight.Medium,
                textAlign = textAlign,
                modifier = Modifier.fillMaxWidth(),
            )
            Text(
                text = word.translation,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = textAlign,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        RarityBadge(rarity = word.rarity)
        Spacer(modifier = Modifier.width(4.dp))
        OutlinedButton(
            onClick = onAction,
            enabled = enabled,
            // Enforce a ≥48dp touch target (the compact contentPadding alone left the
            // +/− add/remove buttons below the accessibility minimum — easy to miss-tap
            // when building a deck quickly).
            modifier = Modifier.defaultMinSize(minWidth = 48.dp, minHeight = 48.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = actionColor),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
        ) {
            Text(actionLabel, fontWeight = FontWeight.Bold)
        }
    }
}
