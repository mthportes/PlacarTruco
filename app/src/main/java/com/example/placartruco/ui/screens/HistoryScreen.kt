package com.example.placartruco.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.placartruco.R
import com.example.placartruco.ui.components.AppScreenScaffold
import com.example.placartruco.ui.theme.GoldAccent
import com.example.placartruco.ui.theme.PlayerOneDark
import com.example.placartruco.ui.theme.PlayerOneLight
import com.example.placartruco.ui.theme.PlayerTwoDark
import com.example.placartruco.ui.theme.PlayerTwoLight
import com.example.placartruco.viewmodel.GameViewModel

@Composable
fun HistoryScreen(
    viewModel: GameViewModel,
    onBack: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val isLight = MaterialTheme.colorScheme.background.luminance() > 0.5f

    AppScreenScaffold(
        title = stringResource(R.string.match_history),
        onBack = onBack,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            HistoryRow(
                name = state.player1Name,
                wins = state.player1Wins,
                accent = if (isLight) PlayerOneLight else PlayerOneDark,
            )
            HistoryRow(
                name = state.player2Name,
                wins = state.player2Wins,
                accent = if (isLight) PlayerTwoLight else PlayerTwoDark,
            )
        }
    }
}

@Composable
private fun HistoryRow(
    name: String,
    wins: Int,
    accent: androidx.compose.ui.graphics.Color,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        ),
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = name,
                style = MaterialTheme.typography.titleMedium,
                color = accent,
            )
            Text(
                text = wins.toString(),
                modifier = Modifier.padding(top = 6.dp),
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
                text = stringResource(R.string.wins_label),
                style = MaterialTheme.typography.labelLarge,
                color = GoldAccent.copy(alpha = 0.85f),
            )
        }
    }
}

private fun androidx.compose.ui.graphics.Color.luminance(): Float {
    return 0.299f * red + 0.587f * green + 0.114f * blue
}
