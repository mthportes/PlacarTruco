package com.example.placartruco.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.placartruco.R
import com.example.placartruco.ui.theme.GoldAccent
import com.example.placartruco.ui.theme.GoldAccentDark

private val SecondaryPoints = listOf(3, 6, 9, 12)

@Composable
fun MatchSummaryRow(
    playerOneName: String,
    playerOneWins: Int,
    playerTwoName: String,
    playerTwoWins: Int,
    playerOneAccent: Color,
    playerTwoAccent: Color,
    modifier: Modifier = Modifier,
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val cardShape = RoundedCornerShape(20.dp)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 10.dp,
                shape = cardShape,
                ambientColor = Color.Black.copy(alpha = 0.08f),
                spotColor = Color.Black.copy(alpha = 0.12f),
            ),
        shape = cardShape,
        color = MaterialTheme.colorScheme.surface.copy(alpha = if (isDark) 0.72f else 0.88f),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f),
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            DuelPlayerSummary(
                name = playerOneName,
                wins = playerOneWins,
                accent = playerOneAccent,
                alignment = Alignment.Start,
                modifier = Modifier.weight(1f),
            )
            Box(
                modifier = Modifier
                    .padding(horizontal = 10.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(GoldAccent.copy(alpha = 0.14f))
                    .border(
                        width = 1.dp,
                        color = GoldAccent.copy(alpha = 0.35f),
                        shape = RoundedCornerShape(10.dp),
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp),
            ) {
                Text(
                    text = stringResource(R.string.vs_label),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = GoldAccentDark,
                    letterSpacing = 1.sp,
                )
            }
            DuelPlayerSummary(
                name = playerTwoName,
                wins = playerTwoWins,
                accent = playerTwoAccent,
                alignment = Alignment.End,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun DuelPlayerSummary(
    name: String,
    wins: Int,
    accent: Color,
    alignment: Alignment.Horizontal,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = alignment,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(accent),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = name,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        Text(
            text = stringResource(R.string.wins_short, wins),
            modifier = Modifier.padding(top = 2.dp, start = 13.dp),
            style = MaterialTheme.typography.bodySmall,
            color = accent.copy(alpha = 0.85f),
        )
    }
}

@Composable
fun PlayerScorePanel(
    name: String,
    score: Int,
    wins: Int,
    accent: Color,
    onAddPoints: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    var bumpTarget by remember { mutableFloatStateOf(1f) }
    LaunchedEffect(score) {
        bumpTarget = 1.08f
        kotlinx.coroutines.delay(160)
        bumpTarget = 1f
    }
    val bumpScale by animateFloatAsState(
        targetValue = bumpTarget,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "bump",
    )

    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val cardShape = RoundedCornerShape(26.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .shadow(
                elevation = 14.dp,
                shape = cardShape,
                ambientColor = accent.copy(alpha = 0.12f),
                spotColor = accent.copy(alpha = 0.18f),
            )
            .clip(cardShape)
            .background(playerPanelBrush(accent, isDark))
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        accent.copy(alpha = 0.35f),
                        accent.copy(alpha = 0.08f),
                    ),
                ),
                shape = cardShape,
            ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = accent,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                WinBadge(wins = wins, accent = accent)
            }

            Spacer(modifier = Modifier.height(10.dp))

            ScoreRing(
                score = score,
                maxScore = 12,
                accent = accent,
                modifier = Modifier.scale(bumpScale),
            )

            Spacer(modifier = Modifier.height(12.dp))

            ScorePointButton(
                value = 1,
                accent = accent,
                emphasis = PointButtonEmphasis.Primary,
                modifier = Modifier.fillMaxWidth(),
                onClick = { onAddPoints(1) },
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                SecondaryPoints.forEach { value ->
                    ScorePointButton(
                        value = value,
                        accent = accent,
                        emphasis = PointButtonEmphasis.Secondary,
                        modifier = Modifier.weight(1f),
                        onClick = { onAddPoints(value) },
                    )
                }
            }
        }
    }
}

@Composable
private fun WinBadge(wins: Int, accent: Color) {
    Surface(
        shape = RoundedCornerShape(50),
        color = accent.copy(alpha = 0.12f),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = accent.copy(alpha = 0.25f),
        ),
    ) {
        Text(
            text = stringResource(R.string.wins_short, wins),
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Medium,
            color = accent,
        )
    }
}

@Composable
fun ScoreRing(
    score: Int,
    maxScore: Int,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    val progress by animateFloatAsState(
        targetValue = (score.toFloat() / maxScore).coerceIn(0f, 1f),
        animationSpec = tween(380),
        label = "ring",
    )
    val displayScore by androidx.compose.animation.core.animateIntAsState(
        targetValue = score,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "score",
    )
    val nearWin = score >= maxScore - 3 && score > 0

    Box(
        modifier = modifier.size(118.dp),
        contentAlignment = Alignment.Center,
    ) {
        if (nearWin) {
            Box(
                modifier = Modifier
                    .size(118.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.1f)),
            )
        }
        CircularProgressIndicator(
            progress = { progress },
            modifier = Modifier.size(118.dp),
            color = accent,
            trackColor = accent.copy(alpha = 0.1f),
            strokeWidth = 9.dp,
        )
        Box(
            modifier = Modifier
                .size(88.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.55f)),
            contentAlignment = Alignment.Center,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = displayScore.toString(),
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = stringResource(R.string.score_target, maxScore),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.45f),
                )
            }
        }
    }
}

private enum class PointButtonEmphasis { Primary, Secondary }

@Composable
private fun ScorePointButton(
    value: Int,
    accent: Color,
    emphasis: PointButtonEmphasis,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.94f else 1f,
        animationSpec = tween(120),
        label = "press",
    )

    when (emphasis) {
        PointButtonEmphasis.Primary -> {
            Button(
                onClick = onClick,
                modifier = modifier
                    .scale(scale)
                    .height(52.dp),
                interactionSource = interaction,
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = accent,
                    contentColor = Color.White,
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 4.dp,
                    pressedElevation = 1.dp,
                ),
            ) {
                Text(
                    text = "+$value",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
        PointButtonEmphasis.Secondary -> {
            FilledTonalButton(
                onClick = onClick,
                modifier = modifier
                    .scale(scale)
                    .height(44.dp),
                interactionSource = interaction,
                shape = RoundedCornerShape(14.dp),
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = accent.copy(alpha = 0.16f),
                    contentColor = accent,
                ),
            ) {
                Text(
                    text = "+$value",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }
    }
}

@Composable
fun VsDivider(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color.Transparent,
                            MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                            Color.Transparent,
                        ),
                    ),
                ),
        )
    }
}

@Composable
fun ScoreboardActionBar(
    historyLabel: String,
    resetLabel: String,
    namesLabel: String,
    historyIcon: ImageVector,
    resetIcon: ImageVector,
    namesIcon: ImageVector,
    onHistoryClick: () -> Unit,
    onResetClick: () -> Unit,
    onNamesClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val barShape = RoundedCornerShape(28.dp)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 16.dp,
                shape = barShape,
                ambientColor = Color.Black.copy(alpha = 0.1f),
                spotColor = Color.Black.copy(alpha = 0.14f),
            ),
        shape = barShape,
        color = MaterialTheme.colorScheme.surface.copy(alpha = if (isDark) 0.78f else 0.92f),
        border = androidx.compose.foundation.BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            ScoreboardActionItem(
                label = historyLabel,
                icon = historyIcon,
                onClick = onHistoryClick,
                modifier = Modifier.weight(1f),
            )
            ScoreboardActionItem(
                label = resetLabel,
                icon = resetIcon,
                onClick = onResetClick,
                modifier = Modifier.weight(1f),
            )
            ScoreboardActionItem(
                label = namesLabel,
                icon = namesIcon,
                onClick = onNamesClick,
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun ScoreboardActionItem(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.92f else 1f,
        animationSpec = tween(100),
        label = "actionPress",
    )

    TextButton(
        onClick = onClick,
        modifier = modifier.scale(scale),
        interactionSource = interaction,
        contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
        shape = RoundedCornerShape(18.dp),
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    modifier = Modifier.size(20.dp),
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f),
            )
        }
    }
}

@Composable
private fun playerPanelBrush(accent: Color, isDark: Boolean): Brush {
    val topAlpha = if (isDark) 0.18f else 0.12f
    val bottomAlpha = if (isDark) 0.06f else 0.04f
    return Brush.verticalGradient(
        colors = listOf(
            accent.copy(alpha = topAlpha),
            MaterialTheme.colorScheme.surface.copy(alpha = if (isDark) 0.85f else 0.95f),
            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = bottomAlpha),
        ),
    )
}

private fun Color.luminance(): Float = 0.299f * red + 0.587f * green + 0.114f * blue
