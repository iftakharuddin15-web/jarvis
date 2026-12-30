package com.project.jarvis.ui.home

import androidx.compose.runtime.Immutable

@Immutable
data class ModuleStatus(
    val name: String,
    val status: String,
    val isReady: Boolean = false
)

@Immutable
data class HomeUiState(
    val assistantState: String = "Foundation mode",
    val conversationPlaceholder: String = "Conversation will appear here when AI is connected.",
    val modules: List<ModuleStatus> = defaultModuleStatuses()
)

fun defaultModuleStatuses(): List<ModuleStatus> = listOf(
    ModuleStatus("Application foundation", "Initialized", isReady = true),
    ModuleStatus("AI intelligence", "Not connected"),
    ModuleStatus("Voice engine", "Not implemented"),
    ModuleStatus("Research engine", "Not implemented"),
    ModuleStatus("Memory engine", "Not implemented"),
    ModuleStatus("Diagnostics", "Not implemented"),
    ModuleStatus("Self-improvement", "Not implemented"),
    ModuleStatus("Device integrations", "Not implemented"),
    ModuleStatus("Security framework", "Documented only")
)
