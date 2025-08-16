package com.example.coordinatorpatternnavigation.ui.intent

import com.example.coordinatorpatternnavigation.mvi.MviIntent

/**
 * Intents for Yes Screen
 */
sealed class YesScreenIntent : MviIntent {
    /**
     * User pressed the back button
     */
    data object BackPressed : YesScreenIntent()
}
