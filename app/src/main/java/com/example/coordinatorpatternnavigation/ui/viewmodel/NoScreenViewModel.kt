package com.example.coordinatorpatternnavigation.ui.viewmodel

import com.example.coordinatorpatternnavigation.mvi.MviViewModel
import com.example.coordinatorpatternnavigation.navigation.AppCoordinator
import com.example.coordinatorpatternnavigation.ui.intent.NoScreenIntent
import com.example.coordinatorpatternnavigation.ui.state.NoScreenState

/**
 * ViewModel for No Screen following MVI pattern.
 * Simple ViewModel demonstrating the MVI pattern for result screens.
 */
class NoScreenViewModel(
    private val coordinator: AppCoordinator
) : MviViewModel<NoScreenIntent, NoScreenState>(
    initialState = NoScreenState()
) {

    /**
     * Pure reducer function for No screen state transitions.
     */
    override fun reduce(currentState: NoScreenState, intent: NoScreenIntent): NoScreenState {
        return when (intent) {
            NoScreenIntent.BackPressed -> {
                // Handle navigation side effect
                coordinator.onBackPressed()
                // Return current state as back doesn't change UI state
                currentState
            }
        }
    }
}
