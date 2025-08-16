package com.example.coordinatorpatternnavigation.ui.viewmodel

import com.example.coordinatorpatternnavigation.mvi.MviViewModel
import com.example.coordinatorpatternnavigation.navigation.AppCoordinator
import com.example.coordinatorpatternnavigation.ui.intent.MainScreenIntent
import com.example.coordinatorpatternnavigation.ui.state.MainScreenState

/**
 * ViewModel for Main Screen implementing MVI (Model-View-Intent) pattern.
 * 
 * MVI Architecture Flow:
 * Intent -> Reduce -> State -> View
 * 
 * Architecture principles applied:
 * - MVI: Unidirectional data flow with reactive state management
 * - Single source of truth: State holds complete UI state
 * - Separation of concerns: ViewModel handles state, Coordinator handles navigation
 * - Pure functions: State changes are predictable and testable
 * 
 * Design Patterns applied:
 * - State Machine: State transitions based on intents
 * - Command Pattern: Intents represent commands
 * - Observer Pattern: State observation with StateFlow
 * - Reducer Pattern: Pure function for state transitions
 * 
 * SOLID Principles:
 * - Single Responsibility: Manages only main screen state transitions
 * - Open/Closed: Can be extended with new intents without modification
 * - Dependency Inversion: Depends on AppCoordinator abstraction
 * 
 * GRASP Patterns:
 * - Controller: Controls main screen state machine
 * - Information Expert: Knows how to handle main screen state transitions
 * - Low Coupling: Minimal dependencies
 * - High Cohesion: All methods relate to main screen state management
 * 
 * Benefits of MVI:
 * - Predictable state changes
 * - Easy testing with pure functions
 * - Time travel debugging
 * - Reactive programming model
 * - Clear intent modeling
 */
class MainScreenViewModel(
    private val coordinator: AppCoordinator
) : MviViewModel<MainScreenIntent, MainScreenState>(
    initialState = MainScreenState()
) {

    /**
     * Pure reducer function that handles state transitions.
     * This is the heart of MVI pattern - a pure function that takes current state
     * and intent, then returns new state.
     * 
     * Benefits of pure functions:
     * - Predictable: Same input always produces same output
     * - Testable: Easy to unit test
     * - Debuggable: No side effects to track
     * - Cacheable: Results can be memoized
     * 
     * @param currentState The current UI state
     * @param intent The user intent to process
     * @return The new UI state after processing the intent
     */
    override fun reduce(currentState: MainScreenState, intent: MainScreenIntent): MainScreenState {
        return when (intent) {
            MainScreenIntent.YesCheckboxClicked -> reduceYesCheckboxClicked(currentState)
            MainScreenIntent.NoCheckboxClicked -> reduceNoCheckboxClicked(currentState)
            MainScreenIntent.ProceedClicked -> reduceProceedClicked(currentState)
            MainScreenIntent.BackPressed -> reduceBackPressed(currentState)
        }
    }

    /**
     * Handles Yes checkbox selection.
     * Pure function - no side effects, just state transformation.
     */
    private fun reduceYesCheckboxClicked(currentState: MainScreenState): MainScreenState {
        return currentState.copy(
            yesCheckboxChecked = !currentState.yesCheckboxChecked,
            noCheckboxChecked = false, // Mutually exclusive
            canProceed = !currentState.yesCheckboxChecked
        )
    }

    /**
     * Handles No checkbox selection.
     * Pure function - no side effects, just state transformation.
     */
    private fun reduceNoCheckboxClicked(currentState: MainScreenState): MainScreenState {
        return currentState.copy(
            noCheckboxChecked = !currentState.noCheckboxChecked,
            yesCheckboxChecked = false, // Mutually exclusive
            canProceed = !currentState.noCheckboxChecked
        )
    }

    /**
     * Handles proceed button click.
     * Side effect (navigation) is handled separately from state change.
     */
    private fun reduceProceedClicked(currentState: MainScreenState): MainScreenState {
        // Handle navigation side effect
        when {
            currentState.yesCheckboxChecked -> coordinator.onYesSelected()
            currentState.noCheckboxChecked -> coordinator.onNoSelected()
        }
        
        // Return current state as proceed doesn't change UI state
        return currentState
    }

    /**
     * Handles back button press.
     * Side effect (navigation) is handled separately from state change.
     */
    private fun reduceBackPressed(currentState: MainScreenState): MainScreenState {
        // Handle navigation side effect
        coordinator.onBackPressed()
        
        // Return current state as back doesn't change UI state
        return currentState
    }
}
