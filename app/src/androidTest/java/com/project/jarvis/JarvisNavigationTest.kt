package com.project.jarvis

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertExists
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import com.project.jarvis.ui.JarvisApp
import com.project.jarvis.ui.home.HomeScreen
import com.project.jarvis.ui.home.HomeViewModel
import org.junit.Rule
import org.junit.Test

class JarvisNavigationTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun settingsOpensAndBackReturnsHome() {
        composeRule.setContent { JarvisApp() }

        composeRule.onNodeWithText("SETTINGS").performClick()
        composeRule.onNodeWithText("Phase 1 application information").assertExists()
        composeRule.onNodeWithText("Application").assertExists()
        composeRule.onNodeWithText("JARVIS").assertExists()

        composeRule.onNodeWithText("BACK").performClick()
        composeRule.onNodeWithText("CONVERSATION").assertExists()
    }

    @Test
    fun settingsShowsTruthfulPhaseOneValues() {
        composeRule.setContent { JarvisApp() }

        composeRule.onNodeWithText("SETTINGS").performClick()
        composeRule.onNodeWithText("0.1.0").assertExists()
        composeRule.onNodeWithText("Foundation mode").assertExists()
        composeRule.onNodeWithText("Not connected").assertExists()
        composeRule.onNodeWithText("Not implemented").assertExists()
        composeRule.onNodeWithText("None requested").assertExists()
    }

    @Test
    fun allNineStatusCardsRemainReachableAtCompactWidth() {
        composeRule.setContent {
            Box(
                modifier = Modifier
                    .width(320.dp)
                    .height(1000.dp)
            ) {
                HomeScreen(homeViewModel = HomeViewModel())
            }
        }

        listOf(
            "Application foundation",
            "AI intelligence",
            "Voice engine",
            "Research engine",
            "Memory engine",
            "Diagnostics",
            "Self-improvement",
            "Device integrations",
            "Security framework"
        ).forEach { moduleName ->
            composeRule.onNodeWithText(moduleName).assertExists()
        }
    }
}
