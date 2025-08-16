package com.example.coordinatorpatternnavigation.ui.intent

import com.example.coordinatorpatternnavigation.mvi.MviIntent

/**
 * Intents for No Screen
 */
sealed class NoScreenIntent : MviIntent {
    /**
     * User pressed the back button
     */
    data object BackPressed : NoScreenIntent()
}
