package com.example.placartruco.data

import android.content.Context

interface AppPreferencesContract {
    fun load(): AppPreferences
    fun save(preferences: AppPreferences)
}

class AppPreferencesRepository(context: Context) : AppPreferencesContract {

    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun load(): AppPreferences = AppPreferences(
        themeMode = readThemeMode(),
        language = readLanguage(),
    )

    override fun save(preferences: AppPreferences) {
        prefs.edit()
            .putInt(KEY_THEME, preferences.themeMode.ordinal)
            .putInt(KEY_LANGUAGE, preferences.language.ordinal)
            .apply()
    }

    private fun readThemeMode(): ThemeMode {
        val stored = prefs.getInt(KEY_THEME, ThemeMode.LIGHT.ordinal)
        return when (stored) {
            ThemeMode.DARK.ordinal -> ThemeMode.DARK
            else -> ThemeMode.LIGHT
        }
    }

    private fun readLanguage(): AppLanguage {
        val stored = prefs.getInt(KEY_LANGUAGE, AppLanguage.PT.ordinal)
        return AppLanguage.entries.getOrElse(stored) { AppLanguage.PT }
    }

    companion object {
        private const val PREFS_NAME = "placar_truco_settings"
        private const val KEY_THEME = "theme_mode"
        private const val KEY_LANGUAGE = "language"
    }
}
