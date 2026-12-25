package com.example.kartonki.ui.screen.study

import androidx.compose.foundation.gestures.scrollBy
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.TextButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.kartonki.ui.theme.LocalAppStrings
import com.example.kartonki.ui.component.OnResume
import com.example.kartonki.ui.component.RarityFilterChips
import com.example.kartonki.ui.component.SearchBar
import com.example.kartonki.ui.theme.glowEffect
import com.example.kartonki.ui.theme.readable

private val FavoriteGold = Color(0xFFFFC107)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudyScreen(
    onNavigateToSetDetail: (Long) -> Unit,
    onNavigateToProblemWords: () -> Unit,
    onNavigateBack: () -> Unit,
    viewModel: StudyViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    // Synchronous restore: reads SharedPreferences directly, no async timing issues.
    val (initActive, initQuery) = remember {
        val restore = viewModel.getSearchBackBehavior() == "restore"
        val saved = viewModel.savedSearchQuery
        if (restore && saved.isNotEmpty()) Pair(true, saved) else Pair(false, "")
    }
    var searchActive by remember { mutableStateOf(initActive) }
    var searchQuery by remember { mutableStateOf(initQuery) }

    // ── Scroll behaviour ────────────────────────────────────────────────────────
    // The list never jumps by itself: a filter keeps you in the topic you were looking at,
    // each tab keeps its own position, and closing a search returns to where you were.
    // Only a NEW search query starts from the top (its results are a different list).
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    /**
     * (topic, its header's pixel offset) on screen when a rarity chip was tapped — put back
     * at the same spot once the list updates. Prefers an OPEN topic whose header is visible
     * (that's what the player is looking at), else the topic at the top of the screen.
     */
    var filterAnchor by remember { mutableStateOf<Pair<String, Int>?>(null) }
    /** Position in the normal list when a search started — restored when it ends. */
    var preSearchPosition by remember { mutableStateOf<Pair<Int, Int>?>(null) }
    fun currentPosition() = listState.firstVisibleItemIndex to listState.firstVisibleItemScrollOffset
    fun restorePreSearch() {
        val (i, o) = preSearchPosition ?: (0 to 0)
        preSearchPosition = null
        scope.launch { listState.scrollToItem(i, o) }
    }
    OnResume { viewModel.refresh() }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                ),
                title = { Text(LocalAppStrings.current.studyTitle, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = LocalAppStrings.current.back)
                    }
                },
                actions = {
                    IconButton(onClick = { searchActive = true }) {
                        Icon(Icons.Default.Search, contentDescription = "Поиск", tint = MaterialTheme.colorScheme.onSurface)
                    }
                },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            // ── Tabs: All / Favourites ──────────────────────────────────────
            val tabTitles = listOf(
                "Все наборы",
                "⭐ Избранное" + if (uiState.favoriteCount > 0) " (${uiState.favoriteCount})" else "",
            )
            @Suppress("DEPRECATION")
            TabRow(
                selectedTabIndex = uiState.selectedTab,
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[uiState.selectedTab]),
                        color = FavoriteGold,
                    )
                },
            ) {
                tabTitles.forEachIndexed { index, title ->
                    Tab(
                        selected = uiState.selectedTab == index,
                        onClick = {
                            if (index != uiState.selectedTab) {
                                val (i, o) = currentPosition()
                                viewModel.saveScrollPosition(uiState.selectedTab, i, o)
                                val (ti, to) = viewModel.savedScroll(index)
                                viewModel.selectTab(index)
                                scope.launch { listState.scrollToItem(ti, to) }
                            }
                        },
                        text = {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (uiState.selectedTab == index) FontWeight.Bold else FontWeight.Normal,
                            )
                        },
                        selectedContentColor = MaterialTheme.colorScheme.onSurface,
                        unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            // Grouping/sorting ~684 sets is non-trivial — memoize on the exact inputs it
            // depends on, NOT on the whole uiState. Hoisted above the chips: the filter
            // anchor needs the rows currently on screen.
            val grouped = remember(uiState.sets, uiState.activeFilters, uiState.expandedTopics) {
                uiState.groupedSets(uiState.activeFilters)
            }
            RarityFilterChips(
                activeFilters = uiState.activeFilters,
                onToggle = {
                    val inSearch = searchActive && searchQuery.isNotEmpty()
                    if (uiState.selectedTab == 0 && !inSearch) {
                        // index >= firstVisibleItemIndex skips a PINNED sticky header: it is
                        // drawn at the top but belongs to a topic scrolled mostly off-screen.
                        val openHeader = listState.layoutInfo.visibleItemsInfo.firstOrNull { item ->
                            if (item.index < listState.firstVisibleItemIndex) return@firstOrNull false
                            val key = item.key as? String ?: return@firstOrNull false
                            key.startsWith(HEADER_KEY) && key.removePrefix(HEADER_KEY) in uiState.expandedTopics
                        }
                        filterAnchor = if (openHeader != null) {
                            (openHeader.key as String).removePrefix(HEADER_KEY) to openHeader.offset.coerceAtLeast(0)
                        } else {
                            grouped.rowTopics().getOrNull(listState.firstVisibleItemIndex)?.let { it to 0 }
                        }
                    }
                    viewModel.toggleFilter(it)
                },
            )
            // Own row, not trailingContent of the star chips: on a regular 1080px-wide
            // phone the five star chips leave it ~40dp, and «Ошибки: 22» wrapped
            // syllable-by-syllable into a vertical column.
            if (uiState.problemWordCount > 0) {
                ProblemWordsChip(
                    count = uiState.problemWordCount,
                    onClick = onNavigateToProblemWords,
                    modifier = Modifier.padding(start = 12.dp, top = 2.dp, bottom = 4.dp),
                )
            }
            SearchBar(
                visible = searchActive,
                query = searchQuery,
                onQueryChange = { q ->
                    if (searchQuery.isEmpty() && q.isNotEmpty()) {
                        preSearchPosition = currentPosition()
                        searchQuery = q
                        scope.launch { listState.scrollToItem(0) }
                    } else if (q.isEmpty() && searchQuery.isNotEmpty()) {
                        searchQuery = q
                        restorePreSearch()
                    } else {
                        searchQuery = q
                        scope.launch { listState.scrollToItem(0) }
                    }
                },
                onClose = {
                    val hadQuery = searchQuery.isNotEmpty()
                    searchActive = false
                    searchQuery = ""
                    viewModel.saveSearchQuery("")
                    if (hadQuery) restorePreSearch()
                },
            )
            // First-time hint about the problem words chip
            if (uiState.showProblemChipHint) {
                ProblemChipHintCard(
                    onDismiss = { viewModel.dismissProblemChipHint() },
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                )
            }
            if (!searchActive) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            LaunchedEffect(Unit) {
                val (index, offset) = viewModel.savedScroll(uiState.selectedTab)
                if (index > 0 || offset > 0) {
                    listState.scrollToItem(index, offset)
                }
            }

            // Persist scroll position continuously so it survives navigation.
            LaunchedEffect(listState) {
                snapshotFlow { listState.firstVisibleItemIndex to listState.firstVisibleItemScrollOffset }
                    .collect { (index, offset) -> viewModel.saveScrollPosition(uiState.selectedTab, index, offset) }
            }

            // After a rarity chip: put the topic that was on screen back at the top. If that
            // topic has no sets of the chosen rarity, land on the next topic alphabetically.
            LaunchedEffect(grouped) {
                val (anchor, anchorOffset) = filterAnchor ?: return@LaunchedEffect
                filterAnchor = null
                val rows = grouped.rowTopics()
                val exact = rows.indexOf(anchor)
                val target = when {
                    exact >= 0 -> exact
                    else -> rows.indexOfFirst { it.isNotEmpty() && it > anchor }
                        .takeIf { it >= 0 } ?: rows.lastIndex.coerceAtLeast(0)
                }
                listState.scrollToItem(target)
                if (exact >= 0 && anchorOffset > 0) listState.scrollBy(-anchorOffset.toFloat())
            }

            Box(modifier = Modifier.fillMaxSize()) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                } else if (uiState.selectedTab == 1 && uiState.favoriteCount == 0) {
                    // Empty state for Favourites tab
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text("⭐", fontSize = 48.sp)
                        Text(
                            text = "Нет избранных наборов",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                        )
                        Text(
                            text = "Нажми звёздочку на любом наборе, чтобы добавить его сюда",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    }
                } else {
                    // Grouping/sorting ~684 sets is non-trivial — memoize on the exact
                    // inputs each result depends on, NOT on the whole uiState. Keying on
                    // uiState re-ran all three on every unrelated state change (tab switch,
                    // filter toggle, hint dismiss, prefs arriving) — defeating the memo.
                    val searchGroups = remember(uiState.sets, uiState.searchCollapsedTopics, searchQuery) {
                        uiState.searchGroupedSets(searchQuery)
                    }
                    val filteredSets = remember(uiState.sets, uiState.selectedTab, uiState.activeFilters) {
                        uiState.filteredSets
                    }
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        when {
                            // ── Search mode: grouped by topic ──────────────────────────────
                            searchActive && searchQuery.isNotEmpty() -> {
                                if (searchGroups.isEmpty()) {
                                    item(key = "search_empty") {
                                        Box(
                                            modifier = Modifier
                                                .fillParentMaxWidth()
                                                .padding(top = 64.dp),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            Text(
                                                text = "Ничего не найдено",
                                                style = MaterialTheme.typography.bodyLarge,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                    }
                                } else {
                                    searchGroups.forEach { group ->
                                        if (group.topic.isNotEmpty()) {
                                            stickyHeader(key = "sh_${group.topic}") {
                                                TopicHeader(
                                                    topic = group.topic,
                                                    count = group.sets.size,
                                                    isExpanded = group.isExpanded,
                                                    onClick = { viewModel.toggleSearchTopicExpanded(group.topic) },
                                                )
                                            }
                                        }
                                        if (group.isExpanded) {
                                            items(group.sets, key = { "s_${it.id}" }) { item ->
                                                WordSetCard(
                                                    item = item,
                                                    onClick = {
                                                        viewModel.saveSearchQuery(searchQuery)
                                                        onNavigateToSetDetail(item.id)
                                                    },
                                                    onToggleFavorite = { viewModel.toggleFavorite(item.id) },
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            // ── Normal grouped view (tab 0) ────────────────────────────────
                            uiState.selectedTab == 0 -> {
                                val hasTopics = grouped.any { it.topic.isNotEmpty() }
                                if (!hasTopics) {
                                    items(grouped.flatMap { it.sets }, key = { it.id }) { item ->
                                        WordSetCard(
                                            item = item,
                                            onClick = { onNavigateToSetDetail(item.id) },
                                            onToggleFavorite = { viewModel.toggleFavorite(item.id) },
                                        )
                                    }
                                } else {
                                    grouped.forEach { group ->
                                        if (group.topic.isNotEmpty()) {
                                            stickyHeader(key = HEADER_KEY + group.topic) {
                                                TopicHeader(
                                                    topic = group.topic,
                                                    count = group.sets.size,
                                                    isExpanded = group.isExpanded,
                                                    onClick = { viewModel.toggleTopicExpanded(group.topic) },
                                                )
                                            }
                                        }
                                        if (group.isExpanded) {
                                            items(group.sets, key = { it.id }) { item ->
                                                WordSetCard(
                                                    item = item,
                                                    onClick = { onNavigateToSetDetail(item.id) },
                                                    onToggleFavorite = { viewModel.toggleFavorite(item.id) },
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            // ── Favourites tab: flat list ──────────────────────────────────
                            else -> {
                                items(filteredSets, key = { it.id }) { item ->
                                    WordSetCard(
                                        item = item,
                                        onClick = { onNavigateToSetDetail(item.id) },
                                        onToggleFavorite = { viewModel.toggleFavorite(item.id) },
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Topic of every row of the grouped LazyColumn, in order — mirrors its content exactly
 * (a header row per named topic, then one row per set while expanded). Lets the screen map
 * firstVisibleItemIndex to «which topic am I looking at».
 */
private const val HEADER_KEY = "header_"

private fun List<TopicGroup>.rowTopics(): List<String> = buildList {
    for (g in this@rowTopics) {
        if (g.topic.isNotEmpty()) add(g.topic)
        if (g.isExpanded) repeat(g.sets.size) { add(g.topic) }
    }
}

private val ProblemRed = Color(0xFFEF5350)

@Composable
private fun ProblemWordsChip(
    count: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    androidx.compose.foundation.layout.Row(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, ProblemRed.copy(alpha = 0.6f), RoundedCornerShape(20.dp))
            .background(ProblemRed.copy(alpha = 0.12f))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text("🔴", fontSize = 10.sp)
        Text(
            text = "Ошибки: $count",
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1,
            softWrap = false,
            color = ProblemRed.readable(),
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
private fun ProblemChipHintCard(
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f))
            .border(
                1.dp,
                MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                RoundedCornerShape(12.dp),
            )
            .padding(horizontal = 14.dp, vertical = 10.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "💡 Появились проблемные слова",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
            Text(
                text = "Красный значок «Ошибки» показывает слова, с которыми у тебя часто возникают трудности. " +
                       "Нажми на него, чтобы выбрать слова и поработать над ними.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
            TextButton(
                onClick = onDismiss,
                colors = ButtonDefaults.textButtonColors(
                    contentColor = MaterialTheme.colorScheme.primary,
                ),
                contentPadding = PaddingValues(0.dp),
            ) {
                Text("Понятно", style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}

@Composable
private fun FavoriteStarButton(isFavorite: Boolean, onClick: () -> Unit) {
    val inactiveColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
    val starColor by animateColorAsState(
        targetValue = if (isFavorite) FavoriteGold else inactiveColor,
        animationSpec = spring(stiffness = Spring.StiffnessMedium),
        label = "starColor",
    )
    val scale by animateFloatAsState(
        targetValue = if (isFavorite) 1.15f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "starScale",
    )
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .padding(8.dp),
    ) {
        Icon(
            imageVector = if (isFavorite) Icons.Filled.Star else Icons.Outlined.Star,
            contentDescription = if (isFavorite) "Убрать из избранного" else "Добавить в избранное",
            tint = starColor,
            modifier = Modifier.scale(scale),
        )
    }
}

@Composable
private fun TopicHeader(
    topic: String,
    count: Int,
    isExpanded: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = topic,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "$count",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Icon(
                imageVector = if (isExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                contentDescription = if (isExpanded) "Свернуть" else "Развернуть",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun WordSetCard(
    item: WordSetUiItem,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
) {
    val rarityColor = remember(item.rarity) { Color(item.rarity.colorArgb) }
    val surfaceColor = MaterialTheme.colorScheme.surfaceContainer
    val cardBrush = remember(rarityColor, surfaceColor) {
        Brush.verticalGradient(colors = listOf(surfaceColor, rarityColor.copy(alpha = 0.06f)))
    }
    val progress = if (item.totalWords == 0) 0f
                   else item.introducedWords.toFloat() / item.totalWords

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .glowEffect(rarityColor, glowRadius = 12.dp, cornerRadius = 16.dp, alpha = 0.35f)
            .clip(RoundedCornerShape(16.dp))
            .border(1.5.dp, rarityColor.copy(alpha = 0.6f), RoundedCornerShape(16.dp))
            .background(cardBrush)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
    ) {
        Column {
            // Title row: description (fallback → name) + word count + favourite star
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
            ) {
                Text(
                    text = item.description.ifBlank { item.name },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f).padding(top = 4.dp),
                )
                Text(
                    text = "${item.introducedWords} / ${item.totalWords}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(top = 6.dp),
                )
                FavoriteStarButton(
                    isFavorite = item.isFavorite,
                    onClick = onToggleFavorite,
                )
            }
            Spacer(Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = rarityColor,
                trackColor = rarityColor.copy(alpha = 0.15f),
                strokeCap = StrokeCap.Round,
                drawStopIndicator = {},
            )
        }
    }
}
