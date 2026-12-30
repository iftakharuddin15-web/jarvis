package com.project.jarvis.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.project.jarvis.ui.home.HomeScreen
import com.project.jarvis.ui.settings.SettingsScreen
import com.project.jarvis.ui.theme.JarvisTheme

private object JarvisRoutes {
    const val Home = "home"
    const val Settings = "settings"
}

@Composable
fun JarvisApp() {
    JarvisTheme {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = JarvisRoutes.Home
        ) {
            composable(JarvisRoutes.Home) {
                HomeScreen(
                    onSettingsClick = {
                        navController.navigate(JarvisRoutes.Settings) {
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable(JarvisRoutes.Settings) {
                SettingsScreen(
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
