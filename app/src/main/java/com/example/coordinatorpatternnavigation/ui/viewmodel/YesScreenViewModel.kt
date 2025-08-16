package com.example.coordinatorpatternnavigation.ui.viewmodel

import com.example.coordinatorpatternnavigation.mvi.MviViewModel
import com.example.coordinatorpatternnavigation.navigation.AppCoordinator
import com.example.coordinatorpatternnavigation.ui.intent.YesScreenIntent
import com.example.coordinatorpatternnavigation.ui.state.YesScreenState

/**
 * ViewModel for Yes Screen following MVI pattern.
 * Simple ViewModel demonstrating the MVI pattern for result screens.
 */
class YesScreenViewModel(
    private val coordinator: AppCoordinator
) : MviViewModel<YesScreenIntent, YesScreenState>(
    initialState = YesScreenState()
) {

    /**
     * Pure reducer function for Yes screen state transitions.
     */
    override fun reduce(currentState: YesScreenState, intent: YesScreenIntent): YesScreenState {
        return when (intent) {
            YesScreenIntent.BackPressed -> {
                // Handle navigation side effect
                coordinator.onBackPressed()
                // Return current state as back doesn't change UI state
                currentState
            }
        }
    }
}
