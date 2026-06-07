package com.example.placartruco.data

enum class ThemeMode {
    LIGHT,
    DARK,
}

enum class AppLanguage(val tag: String) {
    PT("pt-BR"),
    EN("en"),
}

data class AppPreferences(
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val language: AppLanguage = AppLanguage.PT,
)
