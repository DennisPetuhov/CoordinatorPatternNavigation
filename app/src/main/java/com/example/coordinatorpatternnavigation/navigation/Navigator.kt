package com.example.coordinatorpatternnavigation.navigation

import android.app.Activity
import androidx.navigation.NavHostController

/**
 * Navigator class responsible for actual navigation operations.
 * This class follows the Single Responsibility Principle - it only handles navigation,
 * without any business logic about when to navigate.
 * 
 * SOLID Principles applied:
 * - Single Responsibility: Only handles navigation operations
 * - Open/Closed: Can be extended for new navigation methods without modification
 * - Dependency Inversion: Depends on abstractions (NavHostController, Activity)
 */
class Navigator {
    private lateinit var navController: NavHostController
    var context: Activity? = null

    /**
     * Initializes the navigator with NavHostController
     */
    fun initialize(navController: NavHostController) {
        this.navController = navController
    }

    /**
     * Navigates to the Yes screen
     */
    fun showYesScreen() {
        if (::navController.isInitialized) {
            navController.navigate(NavigationState.Yes.route)
        }
    }

    /**
     * Navigates to the No screen
     */
    fun showNoScreen() {
        if (::navController.isInitialized) {
            navController.navigate(NavigationState.No.route)
        }
    }

    /**
     * Navigates back to the Main screen
     */
    fun showMainScreen() {
        if (::navController.isInitialized) {
            navController.navigate(NavigationState.Main.route) {
                // Clear back stack to prevent multiple instances
                popUpTo(NavigationState.Main.route) {
                    inclusive = true
                }
            }
        }
    }

    /**
     * Handles back navigation
     */
    fun goBack() {
        if (::navController.isInitialized) {
            if (!navController.popBackStack()) {
                // If can't go back, close the app
                context?.finish()
            }
        }
    }

    /**
     * Closes the application
     */
    fun close() {
        context?.finish()
    }
}
