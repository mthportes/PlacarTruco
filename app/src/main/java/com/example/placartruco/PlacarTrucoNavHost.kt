package com.example.placartruco

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.placartruco.ui.screens.HistoryScreen
import com.example.placartruco.ui.screens.HomeScreen
import com.example.placartruco.ui.screens.MainScreen
import com.example.placartruco.ui.screens.NamesScreen
import com.example.placartruco.viewmodel.AppSettingsViewModel
import com.example.placartruco.viewmodel.GameViewModel

object Routes {
    const val HOME = "home"
    const val MAIN = "main"
    const val HISTORY = "history"
    const val NAMES = "names"
}

private const val TransitionDuration = 280

@Composable
fun PlacarTrucoNavHost(
    gameViewModel: GameViewModel,
    settingsViewModel: AppSettingsViewModel,
    onLanguageChanged: () -> Unit,
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
    ) {
        composable(
            route = Routes.HOME,
            enterTransition = { fadeIn(tween(TransitionDuration)) },
            exitTransition = { fadeOut(tween(TransitionDuration)) },
        ) {
            HomeScreen(
                settingsViewModel = settingsViewModel,
                onStartClick = {
                    navController.navigate(Routes.MAIN) {
                        popUpTo(Routes.HOME) { inclusive = false }
                    }
                },
                onLanguageChanged = onLanguageChanged,
            )
        }
        composable(
            route = Routes.MAIN,
            enterTransition = {
                slideInHorizontally(tween(TransitionDuration)) { it / 3 } +
                    fadeIn(tween(TransitionDuration))
            },
            exitTransition = {
                slideOutHorizontally(tween(TransitionDuration)) { -it / 3 } +
                    fadeOut(tween(TransitionDuration))
            },
            popEnterTransition = { fadeIn(tween(TransitionDuration)) },
            popExitTransition = {
                slideOutHorizontally(tween(TransitionDuration)) { it / 3 } +
                    fadeOut(tween(TransitionDuration))
            },
        ) {
            MainScreen(
                viewModel = gameViewModel,
                onHistoryClick = { navController.navigate(Routes.HISTORY) },
                onNamesClick = { navController.navigate(Routes.NAMES) },
                onHomeClick = { navController.popBackStack() },
            )
        }
        composable(
            route = Routes.HISTORY,
            enterTransition = {
                slideInHorizontally(tween(TransitionDuration)) { it / 3 } +
                    fadeIn(tween(TransitionDuration))
            },
            exitTransition = {
                slideOutHorizontally(tween(TransitionDuration)) { it / 3 } +
                    fadeOut(tween(TransitionDuration))
            },
            popEnterTransition = {
                slideInHorizontally(tween(TransitionDuration)) { -it / 3 } +
                    fadeIn(tween(TransitionDuration))
            },
            popExitTransition = {
                slideOutHorizontally(tween(TransitionDuration)) { it / 3 } +
                    fadeOut(tween(TransitionDuration))
            },
        ) {
            HistoryScreen(
                viewModel = gameViewModel,
                onBack = { navController.popBackStack() },
            )
        }
        composable(
            route = Routes.NAMES,
            enterTransition = {
                slideInHorizontally(tween(TransitionDuration)) { it / 3 } +
                    fadeIn(tween(TransitionDuration))
            },
            exitTransition = {
                slideOutHorizontally(tween(TransitionDuration)) { it / 3 } +
                    fadeOut(tween(TransitionDuration))
            },
            popEnterTransition = {
                slideInHorizontally(tween(TransitionDuration)) { -it / 3 } +
                    fadeIn(tween(TransitionDuration))
            },
            popExitTransition = {
                slideOutHorizontally(tween(TransitionDuration)) { it / 3 } +
                    fadeOut(tween(TransitionDuration))
            },
        ) {
            NamesScreen(
                viewModel = gameViewModel,
                onBack = { navController.popBackStack() },
            )
        }
    }
}
