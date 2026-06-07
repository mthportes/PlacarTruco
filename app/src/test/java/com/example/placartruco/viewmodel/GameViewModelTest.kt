package com.example.placartruco.viewmodel

import com.example.placartruco.data.GameRepositoryContract
import com.example.placartruco.data.GameState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class GameViewModelTest {

    private lateinit var repository: InMemoryGameRepository
    private lateinit var viewModel: GameViewModel

    @Before
    fun setup() {
        repository = InMemoryGameRepository()
        viewModel = GameViewModel(repository)
    }

    @Test
    fun winningScore_isTwelve() {
        assertEquals(12, GameViewModel.WINNING_SCORE)
    }

    @Test
    fun addPoints_updatesScoreBelowWinningThreshold() {
        viewModel.addPoints(1, 3)

        assertEquals(3, viewModel.state.value.player1Score)
        assertNull(viewModel.winEvent.value)
    }

    @Test
    fun addPoints_triggersWinAtTwelvePoints() {
        viewModel.addPoints(1, 12)

        assertNotNull(viewModel.winEvent.value)
        assertEquals(1, viewModel.winEvent.value?.winnerIndex)
    }

    @Test
    fun confirmWin_resetsScoresAndIncrementsWins() {
        viewModel.addPoints(2, 9)
        viewModel.addPoints(2, 3)
        viewModel.confirmWin()

        val state = viewModel.state.value
        assertEquals(0, state.player1Score)
        assertEquals(0, state.player2Score)
        assertEquals(1, state.player2Wins)
        assertNull(viewModel.winEvent.value)
    }

    @Test
    fun resetHistory_clearsScoresAndWins() {
        repository.state = repository.state.copy(
            player1Score = 6,
            player2Score = 3,
            player1Wins = 2,
            player2Wins = 1,
        )
        viewModel = GameViewModel(repository)

        viewModel.resetHistory()

        val state = viewModel.state.value
        assertEquals(0, state.player1Score)
        assertEquals(0, state.player2Score)
        assertEquals(0, state.player1Wins)
        assertEquals(0, state.player2Wins)
    }

    @Test
    fun updateNames_persistsTrimmedValues() {
        viewModel.updateNames("  Time A  ", "Time B")

        assertEquals("Time A", viewModel.state.value.player1Name)
        assertEquals("Time B", viewModel.state.value.player2Name)
    }

    private class InMemoryGameRepository : GameRepositoryContract {
        var state = GameState(
            player1Name = "Jogador 1",
            player2Name = "Jogador 2",
            player1Score = 0,
            player2Score = 0,
            player1Wins = 0,
            player2Wins = 0,
        )

        override fun loadState(): GameState = state

        override fun saveState(state: GameState) {
            this.state = state
        }

        override fun resetAll() {
            state = GameState(
                player1Name = "Jogador 1",
                player2Name = "Jogador 2",
                player1Score = 0,
                player2Score = 0,
                player1Wins = 0,
                player2Wins = 0,
            )
        }
    }
}
