package com.example.coordinatorpatternnavigation.ui.action

/**
 * Actions for No Screen
 */
sealed class NoScreenAction {
    /**
     * User pressed the back button
     */
    data object BackPressed : NoScreenAction()
}
