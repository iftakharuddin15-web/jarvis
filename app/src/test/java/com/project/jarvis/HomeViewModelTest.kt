package com.project.jarvis

import com.project.jarvis.ui.home.HomeViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeViewModelTest {
    @Test
    fun initialStateShowsTruthfulFoundationStatuses() {
        val state = HomeViewModel().uiState.value

        assertEquals("Foundation mode", state.assistantState)
        assertEquals(9, state.modules.size)
        assertEquals("Initialized", state.modules.first().status)
        assertTrue(state.modules.first().isReady)
        assertEquals("Not connected", state.modules[1].status)
        assertFalse(state.modules[1].isReady)
        assertEquals("Not implemented", state.modules[2].status)
    }
}
