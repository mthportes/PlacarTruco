package com.example.placartruco

import android.app.Application
import com.example.placartruco.data.AppPreferencesRepository
import com.example.placartruco.util.LocaleManager

class PlacarTrucoApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        val language = AppPreferencesRepository(this).load().language
        LocaleManager.apply(language)
    }
}
