package com.example.coordinatorpatternnavigation.mvi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.consumeAsFlow
import kotlinx.coroutines.launch

/**
 * Base ViewModel implementing MVI (Model-View-Intent) pattern.
 * 
 * MVI Architecture Flow:
 * Intent -> ViewModel -> State -> View
 * 
 * Key Components:
 * - Intent: User actions/intentions
 * - State: Complete UI state representation
 * - View: UI that observes state and sends intents
 * 
 * Design Patterns applied:
 * - Observer Pattern: StateFlow for state observation
 * - Command Pattern: Intents as commands
 * - Template Method: Abstract methods for subclasses
 * - State Machine: State transitions based on intents
 * 
 * SOLID Principles:
 * - Single Responsibility: Only handles MVI orchestration
 * - Open/Closed: Open for extension via abstract methods
 * - Liskov Substitution: All MVI ViewModels follow same contract
 * - Dependency Inversion: Depends on abstractions (Intent, State)
 * 
 * Benefits:
 * - Predictable state management
 * - Unidirectional data flow
 * - Easy testing and debugging
 * - Time travel debugging capability
 * - Reactive programming model
 */
abstract class MviViewModel<I : MviIntent, S : MviViewState>(
    initialState: S
) : ViewModel() {

    // Private mutable state - single source of truth
    private val _state = MutableStateFlow(initialState)
    
    // Public immutable state - for UI observation
    val state: StateFlow<S> = _state.asStateFlow()
    
    // Intent channel for processing user intents
    private val intentChannel = Channel<I>(Channel.UNLIMITED)
    
    init {
        // Start processing intents when ViewModel is created
        processIntents()
    }

    /**
     * Sends an intent to be processed.
     * This is the single point of entry for all user interactions.
     * 
     * @param intent The user intent to process
     */
    fun sendIntent(intent: I) {
        viewModelScope.launch {
            intentChannel.send(intent)
        }
    }

    /**
     * Processes intents in a coroutine.
     * Ensures all intents are processed sequentially to avoid race conditions.
     */
    private fun processIntents() {
        viewModelScope.launch {
            intentChannel.consumeAsFlow().collect { intent ->
                val currentState = _state.value
                val newState = reduce(currentState, intent)
                if (newState != currentState) {
                    _state.value = newState
                }
            }
        }
    }

    /**
     * Pure function that takes current state and intent, returns new state.
     * This is where the business logic lives.
     * 
     * Must be implemented by subclasses to define state transitions.
     * Should be a pure function with no side effects.
     * 
     * @param currentState The current UI state
     * @param intent The user intent to process
     * @return The new UI state after processing the intent
     */
    protected abstract fun reduce(currentState: S, intent: I): S

    /**
     * Gets the current state value.
     * Useful for accessing state in reduce function.
     */
    protected val currentState: S
        get() = _state.value

    override fun onCleared() {
        super.onCleared()
        intentChannel.close()
    }
}
