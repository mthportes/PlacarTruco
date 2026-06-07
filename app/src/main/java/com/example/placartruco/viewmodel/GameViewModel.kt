package com.example.placartruco.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.placartruco.data.GameRepositoryContract
import com.example.placartruco.data.GameState
import com.example.placartruco.data.WinEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class GameViewModel(
    private val repository: GameRepositoryContract,
) : ViewModel() {

    private val _state = MutableStateFlow(repository.loadState())
    val state: StateFlow<GameState> = _state.asStateFlow()

    private val _winEvent = MutableStateFlow<WinEvent?>(null)
    val winEvent: StateFlow<WinEvent?> = _winEvent.asStateFlow()

    private val _resetMessage = MutableStateFlow(false)
    val resetMessage: StateFlow<Boolean> = _resetMessage.asStateFlow()

    fun addPoints(playerIndex: Int, points: Int) {
        val current = _state.value
        val updated = when (playerIndex) {
            1 -> current.copy(player1Score = current.player1Score + points)
            2 -> current.copy(player2Score = current.player2Score + points)
            else -> return
        }

        val winnerScore = if (playerIndex == 1) updated.player1Score else updated.player2Score
        if (winnerScore >= WINNING_SCORE) {
            _state.value = updated
            _winEvent.value = WinEvent(
                winnerName = if (playerIndex == 1) updated.player1Name else updated.player2Name,
                winnerIndex = playerIndex,
            )
        } else {
            persist(updated)
        }
    }

    fun confirmWin() {
        val event = _winEvent.value ?: return
        val current = _state.value
        val updated = when (event.winnerIndex) {
            1 -> current.copy(
                player1Score = 0,
                player2Score = 0,
                player1Wins = current.player1Wins + 1,
            )
            2 -> current.copy(
                player1Score = 0,
                player2Score = 0,
                player2Wins = current.player2Wins + 1,
            )
            else -> return
        }
        persist(updated)
        _winEvent.value = null
    }

    fun dismissWinDialog() {
        confirmWin()
    }

    fun resetHistory() {
        repository.resetAll()
        _state.value = repository.loadState()
        _resetMessage.value = true
    }

    fun consumeResetMessage() {
        _resetMessage.value = false
    }

    fun updateNames(player1: String, player2: String) {
        val trimmed1 = player1.trim().ifEmpty { _state.value.player1Name }
        val trimmed2 = player2.trim().ifEmpty { _state.value.player2Name }
        persist(_state.value.copy(player1Name = trimmed1, player2Name = trimmed2))
    }

    private fun persist(state: GameState) {
        repository.saveState(state)
        _state.value = state
    }

    companion object {
        const val WINNING_SCORE = 12
    }
}

class GameViewModelFactory(
    private val repository: GameRepositoryContract,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(GameViewModel::class.java)) {
            return GameViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
