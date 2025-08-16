package com.example.coordinatorpatternnavigation.ui.action

/**
 * Sealed class representing all possible user actions on Main Screen.
 * Following UDF pattern - actions flow upward from UI to ViewModel.
 * 
 * Design Patterns applied:
 * - Command Pattern: Each action represents a command
 * - Strategy Pattern: Different actions trigger different behaviors
 * 
 * Benefits:
 * - Type-safe action handling
 * - Easy to add new actions
 * - Clear separation of user intents
 */
sealed class MainScreenAction {
    /**
     * User selected the "Yes" checkbox
     */
    data object YesCheckboxClicked : MainScreenAction()

    /**
     * User selected the "No" checkbox
     */
    data object NoCheckboxClicked : MainScreenAction()

    /**
     * User clicked the proceed button after making a selection
     */
    data object ProceedClicked : MainScreenAction()

    /**
     * User pressed the back button
     */
    data object BackPressed : MainScreenAction()
}
