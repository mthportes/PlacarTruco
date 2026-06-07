package com.example.placartruco

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.placartruco.data.AppPreferencesRepository
import com.example.placartruco.data.GameRepository
import com.example.placartruco.ui.components.AppToastHost
import com.example.placartruco.ui.components.LocalToastController
import com.example.placartruco.ui.components.ToastController
import com.example.placartruco.ui.theme.PlacarTrucoTheme
import com.example.placartruco.viewmodel.AppSettingsViewModel
import com.example.placartruco.viewmodel.AppSettingsViewModelFactory
import com.example.placartruco.viewmodel.GameViewModel
import com.example.placartruco.viewmodel.GameViewModelFactory

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val preferencesRepository = AppPreferencesRepository(applicationContext)
        val gameRepository = GameRepository(applicationContext)
        val gameFactory = GameViewModelFactory(gameRepository)
        val settingsFactory = AppSettingsViewModelFactory(preferencesRepository)

        setContent {
            val settingsViewModel: AppSettingsViewModel = viewModel(factory = settingsFactory)
            val preferences by settingsViewModel.preferences.collectAsStateWithLifecycle()
            val toastController = remember { ToastController() }

            PlacarTrucoTheme(themeMode = preferences.themeMode) {
                CompositionLocalProvider(LocalToastController provides toastController) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        val gameViewModel: GameViewModel = viewModel(factory = gameFactory)
                        PlacarTrucoNavHost(
                            gameViewModel = gameViewModel,
                            settingsViewModel = settingsViewModel,
                            onLanguageChanged = { recreate() },
                        )
                        AppToastHost(controller = toastController)
                    }
                }
            }
        }
    }
}
