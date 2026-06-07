package com.example.placartruco.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.placartruco.data.AppLanguage
import com.example.placartruco.data.AppPreferences
import com.example.placartruco.data.AppPreferencesContract
import com.example.placartruco.data.ThemeMode
import com.example.placartruco.util.LocaleManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppSettingsViewModel(
    private val repository: AppPreferencesContract,
) : ViewModel() {

    private val _preferences = MutableStateFlow(repository.load())
    val preferences: StateFlow<AppPreferences> = _preferences.asStateFlow()

    fun setThemeMode(mode: ThemeMode) {
        persist(_preferences.value.copy(themeMode = mode))
    }

    fun setLanguage(language: AppLanguage): Boolean {
        if (_preferences.value.language == language) return false
        persist(_preferences.value.copy(language = language))
        LocaleManager.apply(language)
        return true
    }

    private fun persist(preferences: AppPreferences) {
        repository.save(preferences)
        _preferences.value = preferences
    }
}

class AppSettingsViewModelFactory(
    private val repository: AppPreferencesContract,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AppSettingsViewModel::class.java)) {
            return AppSettingsViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
