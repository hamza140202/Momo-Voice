package com.babymomo.voice.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.babymomo.voice.ui.screens.*

object Routes {
    const val HOME = "home"
    const val RECORDING = "recording"
    const val RESULT = "result"
    const val HISTORY = "history"
    const val SETTINGS = "settings"
    const val DICTIONARY = "dictionary"
    const val SHORTCUTS = "shortcuts"
    const val MODEL_MANAGER = "model_manager"
    const val DIAGNOSTICS = "diagnostics"
    const val ONBOARDING = "onboarding"
}

@Composable
fun MomoNavGraph(
    navController: NavHostController = rememberNavController()
) {
    // TODO: Check if onboarding is needed, navigate accordingly
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        composable(Routes.HOME) {
            HomeScreen(
                onStartRecording = { navController.navigate(Routes.RECORDING) },
                onNavigateToHistory = { navController.navigate(Routes.HISTORY) },
                onNavigateToSettings = { navController.navigate(Routes.SETTINGS) }
            )
        }
        composable(Routes.RECORDING) {
            RecordingScreen(
                onTranscriptionComplete = { navController.navigate(Routes.RESULT) },
                onCancel = { navController.popBackStack() }
            )
        }
        composable(Routes.RESULT) {
            ResultScreen(
                onDone = { navController.navigate(Routes.HOME) { popUpTo(Routes.HOME) { inclusive = true } } },
                onNewRecording = { navController.navigate(Routes.RECORDING) }
            )
        }
        composable(Routes.HISTORY) {
            HistoryScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onNavigateToDictionary = { navController.navigate(Routes.DICTIONARY) },
                onNavigateToShortcuts = { navController.navigate(Routes.SHORTCUTS) },
                onNavigateToModelManager = { navController.navigate(Routes.MODEL_MANAGER) },
                onNavigateToDiagnostics = { navController.navigate(Routes.DIAGNOSTICS) },
                onNavigateToPrivacy = { /* TODO */ }
            )
        }
        composable(Routes.DICTIONARY) {
            DictionaryScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.SHORTCUTS) {
            ShortcutsScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.MODEL_MANAGER) {
            ModelManagerScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.DIAGNOSTICS) {
            DiagnosticsScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onComplete = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }
    }
}