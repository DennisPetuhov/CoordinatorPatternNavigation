package com.example.coordinatorpatternnavigation.ui.state

import com.example.coordinatorpatternnavigation.mvi.MviViewState

/**
 * State class for Main Screen following MVI (Model-View-Intent) pattern.
 * Represents the complete UI state of the main screen.
 * 
 * Design Patterns applied:
 * - State Pattern: Encapsulates screen state
 * - Immutable Object Pattern: Data class ensures immutability
 * 
 * Benefits:
 * - Single source of truth for UI state
 * - Easy to test and debug
 * - Predictable state changes
 * - Time travel debugging capability
 */
data class MainScreenState(
    val isLoading: Boolean = false,
    val title: String = "Coordinator Pattern Demo",
    val question: String = "Do you want to proceed?",
    val yesCheckboxChecked: Boolean = false,
    val noCheckboxChecked: Boolean = false,
    val canProceed: Boolean = false
) : MviViewState {
    /**
     * Computed property to check if any option is selected
     * Demonstrates encapsulation of business logic within state
     */
    val hasSelection: Boolean
        get() = yesCheckboxChecked || noCheckboxChecked
}
