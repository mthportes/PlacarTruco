package com.example.placartruco.data

import android.content.Context
import com.example.placartruco.R

class GameRepository(context: Context) : GameRepositoryContract {

    private val appContext = context.applicationContext
    private val prefs = appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun loadState(): GameState = GameState(
        player1Name = prefs.getString(KEY_PLAYER_1_NAME, null) ?: appContext.getString(R.string.default_player_1),
        player2Name = prefs.getString(KEY_PLAYER_2_NAME, null) ?: appContext.getString(R.string.default_player_2),
        player1Score = prefs.getInt(KEY_PLAYER_1_SCORE, 0),
        player2Score = prefs.getInt(KEY_PLAYER_2_SCORE, 0),
        player1Wins = prefs.getInt(KEY_PLAYER_1_WINS, 0),
        player2Wins = prefs.getInt(KEY_PLAYER_2_WINS, 0),
    )

    override fun saveState(state: GameState) {
        prefs.edit()
            .putString(KEY_PLAYER_1_NAME, state.player1Name)
            .putString(KEY_PLAYER_2_NAME, state.player2Name)
            .putInt(KEY_PLAYER_1_SCORE, state.player1Score)
            .putInt(KEY_PLAYER_2_SCORE, state.player2Score)
            .putInt(KEY_PLAYER_1_WINS, state.player1Wins)
            .putInt(KEY_PLAYER_2_WINS, state.player2Wins)
            .apply()
    }

    override fun resetAll() {
        saveState(
            GameState(
                player1Name = appContext.getString(R.string.default_player_1),
                player2Name = appContext.getString(R.string.default_player_2),
                player1Score = 0,
                player2Score = 0,
                player1Wins = 0,
                player2Wins = 0,
            )
        )
    }

    companion object {
        private const val PREFS_NAME = "placar_truco"
        private const val KEY_PLAYER_1_NAME = "player_1_name"
        private const val KEY_PLAYER_2_NAME = "player_2_name"
        private const val KEY_PLAYER_1_SCORE = "player_1_score"
        private const val KEY_PLAYER_2_SCORE = "player_2_score"
        private const val KEY_PLAYER_1_WINS = "player_1_wins"
        private const val KEY_PLAYER_2_WINS = "player_2_wins"
    }
}
