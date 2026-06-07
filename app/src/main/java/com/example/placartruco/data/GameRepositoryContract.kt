package com.example.placartruco.data

interface GameRepositoryContract {
    fun loadState(): GameState
    fun saveState(state: GameState)
    fun resetAll()
}
