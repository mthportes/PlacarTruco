package com.example.placartruco.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ListAlt
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.placartruco.R
import com.example.placartruco.ui.components.AppScreenScaffold
import com.example.placartruco.ui.components.LocalToastController
import com.example.placartruco.ui.components.MatchSummaryRow
import com.example.placartruco.ui.components.PlayerScorePanel
import com.example.placartruco.ui.components.ScoreboardActionBar
import com.example.placartruco.ui.components.VsDivider
import com.example.placartruco.ui.theme.PlayerOneDark
import com.example.placartruco.ui.theme.PlayerOneLight
import com.example.placartruco.ui.theme.PlayerTwoDark
import com.example.placartruco.ui.theme.PlayerTwoLight
import com.example.placartruco.viewmodel.GameViewModel

@Composable
fun MainScreen(
    viewModel: GameViewModel,
    onHistoryClick: () -> Unit,
    onNamesClick: () -> Unit,
    onHomeClick: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val winEvent by viewModel.winEvent.collectAsStateWithLifecycle()
    val resetMessage by viewModel.resetMessage.collectAsStateWithLifecycle()
    val toastController = LocalToastController.current
    val haptic = LocalHapticFeedback.current
    val isLight = MaterialTheme.colorScheme.background.luminance() > 0.5f
    val playerOneAccent = if (isLight) PlayerOneLight else PlayerOneDark
    val playerTwoAccent = if (isLight) PlayerTwoLight else PlayerTwoDark

    val resetToastMessage = stringResource(R.string.history_reset_toast)
    var showResetConfirm by remember { mutableStateOf(false) }

    LaunchedEffect(resetMessage) {
        if (resetMessage) {
            toastController.show(resetToastMessage)
            viewModel.consumeResetMessage()
        }
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text(stringResource(R.string.reset_confirm_title)) },
            text = { Text(stringResource(R.string.reset_confirm_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetConfirm = false
                        viewModel.resetHistory()
                    },
                ) {
                    Text(stringResource(R.string.confirm))
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text(stringResource(R.string.cancel))
                }
            },
            shape = RoundedCornerShape(24.dp),
        )
    }

    winEvent?.let { event ->
        AlertDialog(
            onDismissRequest = { viewModel.dismissWinDialog() },
            title = { Text(stringResource(R.string.win_dialog_title)) },
            text = { Text(stringResource(R.string.win_dialog_message, event.winnerName)) },
            confirmButton = {
                TextButton(onClick = { viewModel.confirmWin() }) {
                    Text(stringResource(R.string.confirm))
                }
            },
            shape = RoundedCornerShape(24.dp),
        )
    }

    AppScreenScaffold(
        title = stringResource(R.string.scoreboard_title),
        onBack = onHomeClick,
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            MatchSummaryRow(
                playerOneName = state.player1Name,
                playerOneWins = state.player1Wins,
                playerTwoName = state.player2Name,
                playerTwoWins = state.player2Wins,
                playerOneAccent = playerOneAccent,
                playerTwoAccent = playerTwoAccent,
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                PlayerScorePanel(
                    name = state.player1Name,
                    score = state.player1Score,
                    wins = state.player1Wins,
                    accent = playerOneAccent,
                    modifier = Modifier.weight(1f),
                    onAddPoints = { points ->
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        viewModel.addPoints(1, points)
                    },
                )
                VsDivider()
                PlayerScorePanel(
                    name = state.player2Name,
                    score = state.player2Score,
                    wins = state.player2Wins,
                    accent = playerTwoAccent,
                    modifier = Modifier.weight(1f),
                    onAddPoints = { points ->
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        viewModel.addPoints(2, points)
                    },
                )
            }

            ScoreboardActionBar(
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(top = 4.dp, bottom = 8.dp),
                historyLabel = stringResource(R.string.action_history_short),
                resetLabel = stringResource(R.string.action_reset_short),
                namesLabel = stringResource(R.string.action_names_short),
                historyIcon = Icons.AutoMirrored.Filled.ListAlt,
                resetIcon = Icons.Default.RestartAlt,
                namesIcon = Icons.Default.Edit,
                onHistoryClick = onHistoryClick,
                onResetClick = { showResetConfirm = true },
                onNamesClick = onNamesClick,
            )
        }
    }
}

private fun Color.luminance(): Float = 0.299f * red + 0.587f * green + 0.114f * blue
