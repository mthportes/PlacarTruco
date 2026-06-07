package com.example.placartruco.data

data class GameState(
    val player1Name: String,
    val player2Name: String,
    val player1Score: Int,
    val player2Score: Int,
    val player1Wins: Int,
    val player2Wins: Int,
)

data class WinEvent(
    val winnerName: String,
    val winnerIndex: Int,
)
