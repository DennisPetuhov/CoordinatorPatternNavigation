package com.example.coordinatorpatternnavigation.mvi

/**
 * Base interface for all MVI ViewStates.
 * 
 * In MVI pattern, ViewState represents the complete UI state at any given moment.
 * It's immutable and contains all data needed to render the UI.
 * 
 * Design Patterns applied:
 * - State Pattern: Encapsulates UI state
 * - Immutable Object: State cannot be modified after creation
 * - Marker Interface: Provides type safety for states
 * 
 * Benefits:
 * - Single source of truth for UI state
 * - Predictable state changes
 * - Easy to test and debug
 * - Time travel debugging possible
 */
interface MviViewState
