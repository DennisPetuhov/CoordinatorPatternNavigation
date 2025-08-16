package com.example.coordinatorpatternnavigation.navigation

/**
 * Sealed class representing all possible navigation states in the application.
 * Following the Coordinator pattern, this defines the screens we can navigate to.
 */
sealed class NavigationState(val route: String) {
    data object Main : NavigationState("main")
    data object Yes : NavigationState("yes")
    data object No : NavigationState("no")
}
