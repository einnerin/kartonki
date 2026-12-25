package com.example.kartonki.ui.screen.home

import com.example.kartonki.data.preferences.UserPreferencesRepository
import androidx.compose.foundation.layout.offset
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.kartonki.R
import com.example.kartonki.ui.component.OnResume
import com.example.kartonki.ui.screen.shop.PackShopViewModel
import com.example.kartonki.ui.theme.LocalAppStrings
import com.example.kartonki.ui.theme.AccentBlue
import com.example.kartonki.ui.theme.AccentGold
import com.example.kartonki.ui.theme.AccentPurple
import com.example.kartonki.ui.theme.AccentTeal
import com.example.kartonki.ui.theme.glowEffect
import com.example.kartonki.ui.theme.ruPlural
import com.example.kartonki.ui.theme.CONTRAST_LARGE_TEXT
import com.example.kartonki.ui.theme.readable

private val StreakOrange = Color(0xFFFF8A3D)

@Composable
fun HomeScreen(
    onNavigateToStudy: () -> Unit,
    onNavigateToPvp: () -> Unit,
    onNavigateToCollection: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToShop: () -> Unit,
    onNavigateToStats: () -> Unit,
    packViewModel: PackShopViewModel = hiltViewModel(),
    homeViewModel: HomeViewModel = hiltViewModel(),
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }
    val packState by packViewModel.uiState.collectAsStateWithLifecycle()
    // Whole packs the current balance pays for (not the shop's multi-pack selection).
    val packsReady = packState.tokensBalance / UserPreferencesRepository.TOKENS_PER_PACK
    val streak by homeViewModel.streak.collectAsStateWithLifecycle()
    val s = LocalAppStrings.current
    var showBetaDialog by remember { mutableStateOf(false) }

    OnResume { homeViewModel.refresh() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(MaterialTheme.colorScheme.surface, MaterialTheme.colorScheme.background),
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 32.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            // ── Logo ──────────────────────────────────────────────────────────
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(700)) + slideInVertically(tween(700)) { it / 3 },
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "✦",
                        fontSize = 36.sp,
                        color = AccentGold.readable(CONTRAST_LARGE_TEXT),
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.app_name).uppercase(),
                        style = MaterialTheme.typography.displayMedium.copy(
                            letterSpacing = 6.sp,
                        ),
                        fontWeight = FontWeight.ExtraBold,
                        color = AccentGold.readable(CONTRAST_LARGE_TEXT),
                        textAlign = TextAlign.Center,
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = s.homeSubtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                    // Hidden until the first finished lesson: «0 дней» would only discourage.
                    if (streak.days > 0) {
                        Spacer(Modifier.height(20.dp))
                        StreakChip(
                            days = streak.days,
                            studiedToday = streak.studiedToday,
                            onClick = onNavigateToStats,
                        )
                    }
                }
            }

            Spacer(Modifier.height(32.dp))

            // ── Buttons ───────────────────────────────────────────────────────
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(700, delayMillis = 150)) +
                        slideInVertically(tween(700, delayMillis = 150)) { it / 2 },
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    GradientButton(
                        text = s.homePveButton,
                        gradient = Brush.horizontalGradient(
                            listOf(Color(0xFF1565C0), AccentBlue)
                        ),
                        glowColor = AccentBlue,
                        onClick = onNavigateToStudy,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    GradientButton(
                        text = s.homePvpButton,
                        gradient = Brush.horizontalGradient(
                            listOf(Color(0xFF6A0DAD), AccentPurple)
                        ),
                        glowColor = AccentPurple,
                        onClick = onNavigateToPvp,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    GradientButton(
                        text = s.homeCollectionButton,
                        gradient = Brush.horizontalGradient(
                            listOf(Color(0xFF00695C), AccentTeal)
                        ),
                        glowColor = AccentTeal,
                        onClick = onNavigateToCollection,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    // Shop button + a pulsing «🎁 N» badge while the balance covers N packs,
                    // so a player who earned a pack can't miss it.
                    Box(modifier = Modifier.fillMaxWidth()) {
                        GradientButton(
                            text = s.homeShopButton,
                            gradient = Brush.horizontalGradient(
                                listOf(Color(0xFF7B3F00), AccentGold)
                            ),
                            glowColor = AccentGold,
                            onClick = onNavigateToShop,
                            modifier = Modifier.fillMaxWidth(),
                        )
                        if (packsReady > 0) {
                            PackReadyBadge(
                                count = packsReady,
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .offset(x = 6.dp, y = (-8).dp),
                            )
                        }
                    }
                }
            }
        }

        // Tokens progress indicator (top-left corner) — shows N/3 progress
        // toward the next 100-token grant. When the daily activity cap is
        // reached, switches to "see you tomorrow" state. Always opens the shop.
        TokensIndicator(
            activityCount = packState.activityCount,
            dailyActivityCount = packState.dailyActivityCount,
            packsReady = packsReady,
            onClick = onNavigateToShop,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(10.dp),
        )

        // Settings gear button (top-right corner) — declared after Column to sit on top
        IconButton(
            onClick = onNavigateToSettings,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp),
        ) {
            Text("⚙", fontSize = 22.sp, color = AccentGold.copy(alpha = 0.8f).readable(CONTRAST_LARGE_TEXT))
        }

        // Beta badge (bottom center) — clicking opens feedback dialog
        BetaBadge(
            onClick = { showBetaDialog = true },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp),
        )
    }

    if (showBetaDialog) {
        BetaInfoDialog(onDismiss = { showBetaDialog = false })
    }
}

@Composable
private fun TokensIndicator(
    activityCount: Int,
    dailyActivityCount: Int,
    packsReady: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val s = LocalAppStrings.current
    if (packsReady > 0) {
        PackReadyChip(text = s.homePackReady, onClick = onClick, modifier = modifier)
        return
    }
    // 9 = DAILY_ACTIVITY_LIMIT (3 grants of 100 tokens per day).
    val capReached = dailyActivityCount >= 9
    // Glow only while actively progressing — motivates the player. Off when
    // idle at 0 (just got reward / no activity yet) or when daily cap is hit.
    val isActiveProgress = !capReached && activityCount in 1..2

    val borderColor = when {
        capReached -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.25f)
        isActiveProgress -> AccentGold
        else -> AccentGold.copy(alpha = 0.3f)
    }
    val bgColor = when {
        capReached -> MaterialTheme.colorScheme.surfaceVariant
        isActiveProgress -> Color(0xFF2A1E00)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val labelText = if (capReached) s.homeDailyLimitDone else "$activityCount/3"
    val labelColor = when {
        capReached -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
        isActiveProgress -> AccentGold
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Box(
        modifier = modifier
            .then(if (isActiveProgress) Modifier.glowEffect(AccentGold, 10.dp, 20.dp, 0.5f) else Modifier)
            .clip(RoundedCornerShape(20.dp))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(20.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .padding(horizontal = 10.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Text(if (capReached) "💤" else "🎴", fontSize = 14.sp)
            Text(
                text = labelText,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = labelColor,
            )
        }
    }
}

/**
 * «🔥 5 дней подряд» — bright once today's lesson is done, muted with a reminder while the
 * streak still waits for it. Opens the player statistics.
 */
@Composable
private fun StreakChip(days: Int, studiedToday: Boolean, onClick: () -> Unit) {
    val shape = RoundedCornerShape(20.dp)
    val count = "$days ${ruPlural(days, "день", "дня", "дней")}"
    Row(
        modifier = Modifier
            .clip(shape)
            .background(
                if (studiedToday) StreakOrange.copy(alpha = 0.16f)
                else MaterialTheme.colorScheme.surfaceVariant
            )
            .border(1.dp, StreakOrange.copy(alpha = if (studiedToday) 0.8f else 0.3f), shape)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text("🔥", fontSize = 16.sp)
        Text(
            text = when {
                !studiedToday -> "$count — продли сегодня"
                days == 1 -> "1 день — начало серии"
                else -> "$count подряд"
            },
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = if (studiedToday) MaterialTheme.colorScheme.onSurface
                    else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/** Pulsing gold alpha shared by the «pack ready» chip and badge. */
@Composable
private fun rememberPackPulse(): State<Float> {
    val transition = rememberInfiniteTransition(label = "packPulse")
    return transition.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "packPulseAlpha",
    )
}

/** Top-left indicator while at least one pack can be bought: bright, pulsing, «🎁 Пак готов!». */
@Composable
private fun PackReadyChip(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val pulse = rememberPackPulse()
    Box(
        modifier = modifier
            .glowEffect(AccentGold, 12.dp, 20.dp) { pulse.value }
            .clip(RoundedCornerShape(20.dp))
            .background(AccentGold)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .padding(horizontal = 12.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = "🎁 $text",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF2A1E00),
        )
    }
}

/** «🎁 N» badge on the shop button's corner. */
@Composable
private fun PackReadyBadge(count: Int, modifier: Modifier = Modifier) {
    val pulse = rememberPackPulse()
    Box(
        modifier = modifier
            .glowEffect(AccentGold, 10.dp, 14.dp) { pulse.value }
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFFFE082))
            .border(1.5.dp, Color(0xFF7B3F00), RoundedCornerShape(14.dp))
            .padding(horizontal = 8.dp, vertical = 3.dp),
    ) {
        Text(
            text = "🎁 $count",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF2A1E00),
        )
    }
}

@Composable
private fun GradientButton(
    text: String,
    gradient: Brush,
    glowColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale = if (isPressed) 0.97f else 1f

    Box(
        modifier = modifier
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .glowEffect(glowColor, glowRadius = 20.dp, cornerRadius = 16.dp, alpha = 0.45f)
            .clip(RoundedCornerShape(16.dp))
            .background(gradient)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
            .padding(vertical = 18.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            letterSpacing = 0.5.sp,
        )
    }
}
