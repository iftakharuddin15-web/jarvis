package com.project.jarvis.ui

import androidx.compose.runtime.Composable
import com.project.jarvis.ui.home.HomeScreen
import com.project.jarvis.ui.theme.JarvisTheme

@Composable
fun JarvisApp() {
    JarvisTheme {
        HomeScreen()
    }
}
