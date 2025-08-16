package com.example.coordinatorpatternnavigation.ui.action

/**
 * Actions for Yes Screen
 */
sealed class YesScreenAction {
    /**
     * User pressed the back button
     */
    data object BackPressed : YesScreenAction()
}
