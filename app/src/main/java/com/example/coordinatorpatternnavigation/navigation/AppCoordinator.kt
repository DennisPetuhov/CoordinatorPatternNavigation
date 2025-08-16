package com.example.coordinatorpatternnavigation.navigation

import java.util.ArrayDeque

/**
 * Application Coordinator implementing the Coordinator Pattern.
 * This class handles navigation logic and maintains navigation state.
 * 
 * Design Patterns applied:
 * - Coordinator Pattern: Centralizes navigation logic
 * - Command Pattern: Actions represent commands to execute
 * 
 * SOLID Principles applied:
 * - Single Responsibility: Only handles navigation coordination
 * - Open/Closed: Can be extended with new navigation flows
 * - Dependency Inversion: Depends on Navigator abstraction
 * 
 * GRASP Patterns applied:
 * - Controller: Controls navigation flow
 * - Low Coupling: Minimal dependencies
 * - High Cohesion: All methods relate to navigation coordination
 */
class AppCoordinator(
    private val navigator: Navigator
) {
    // Stack to maintain navigation history
    private val navigationStack: ArrayDeque<NavigationState> = ArrayDeque<NavigationState>().apply {
        add(NavigationState.Main)
    }

    /**
     * Handles checkbox selection - navigates to Yes screen
     * Demonstrates Strategy pattern - different navigation based on user choice
     */
    fun onYesSelected() {
        navigationStack.addLast(NavigationState.Yes)
        navigator.showYesScreen()
    }

    /**
     * Handles checkbox selection - navigates to No screen
     * Demonstrates Strategy pattern - different navigation based on user choice
     */
    fun onNoSelected() {
        navigationStack.addLast(NavigationState.No)
        navigator.showNoScreen()
    }

    /**
     * Handles back navigation with proper stack management
     * Implements proper back stack handling following Android navigation patterns
     */
    fun onBackPressed() {
        when {
            navigationStack.size > 1 -> {
                navigationStack.removeLast()
                val previousScreen = navigationStack.last()
                
                when (previousScreen) {
                    NavigationState.Main -> navigator.showMainScreen()
                    NavigationState.Yes -> navigator.showYesScreen()
                    NavigationState.No -> navigator.showNoScreen()
                }
            }
            navigationStack.size == 1 && navigationStack.first() == NavigationState.Main -> {
                // We're on main screen, close the app
                navigator.close()
            }
            else -> {
                // Fallback - go back to main
                navigationStack.clear()
                navigationStack.add(NavigationState.Main)
                navigator.showMainScreen()
            }
        }
    }

    /**
     * Resets navigation to main screen
     * Useful for deep reset scenarios
     */
    fun resetToMain() {
        navigationStack.clear()
        navigationStack.add(NavigationState.Main)
        navigator.showMainScreen()
    }

    /**
     * Gets current navigation state
     * Useful for debugging and testing
     */
    fun getCurrentState(): NavigationState? = navigationStack.lastOrNull()

    /**
     * Gets navigation stack size
     * Useful for debugging and testing
     */
    fun getStackSize(): Int = navigationStack.size
}
