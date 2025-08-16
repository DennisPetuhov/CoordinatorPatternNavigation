package com.example.coordinatorpatternnavigation.ui.intent

import com.example.coordinatorpatternnavigation.mvi.MviIntent

/**
 * Sealed class representing all possible user intents on Main Screen.
 * 
 * In MVI pattern, Intents represent user intentions/actions.
 * They describe what the user wants to do, not how to do it.
 * 
 * Design Patterns applied:
 * - Command Pattern: Each intent represents a command
 * - Strategy Pattern: Different intents trigger different state changes
 * 
 * Benefits:
 * - Type-safe intent handling
 * - Clear user intention modeling
 * - Easy to add new intents
 * - Testable user interactions
 */
sealed class MainScreenIntent : MviIntent {
    /**
     * User clicked the "Yes" checkbox
     */
    data object YesCheckboxClicked : MainScreenIntent()

    /**
     * User clicked the "No" checkbox
     */
    data object NoCheckboxClicked : MainScreenIntent()

    /**
     * User clicked the proceed button after making a selection
     */
    data object ProceedClicked : MainScreenIntent()

    /**
     * User pressed the back button
     */
    data object BackPressed : MainScreenIntent()
}
