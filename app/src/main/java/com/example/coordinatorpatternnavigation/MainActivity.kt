package com.example.coordinatorpatternnavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.coordinatorpatternnavigation.navigation.NavigationState
import com.example.coordinatorpatternnavigation.navigation.Navigator
import com.example.coordinatorpatternnavigation.ui.route.MainRoute
import com.example.coordinatorpatternnavigation.ui.route.NoRoute
import com.example.coordinatorpatternnavigation.ui.route.YesRoute
import com.example.coordinatorpatternnavigation.ui.theme.CoordinatorPatternNavigationTheme

/**
 * MainActivity implementing the Coordinator Pattern architecture.
 * 
 * Architecture principles applied:
 * - Single Activity Architecture: All navigation handled within single activity
 * - Dependency Injection: Navigator is created and passed to routes
 * - Separation of Concerns: Activity only handles navigation setup
 * 
 * Design Patterns applied:
 * - Factory Pattern: Creates Navigator and NavController
 * - Coordinator Pattern: Navigation logic delegated to coordinators
 * 
 * SOLID Principles:
 * - Single Responsibility: Only handles activity lifecycle and navigation setup
 * - Dependency Inversion: Depends on Navigator abstraction
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoordinatorPatternNavigationTheme {
                AppNavigation()
            }
        }
    }
}

/**
 * Main navigation composable that sets up the navigation graph.
 * Demonstrates proper setup of Coordinator pattern with Jetpack Navigation.
 */
@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()
    
    // Create Navigator instance and initialize it with NavController
    val navigator = remember {
        Navigator().apply {
            initialize(navController)
        }
    }
    
    // Set up navigation graph
    NavHost(
        navController = navController,
        startDestination = NavigationState.Main.route
    ) {
        // Main Screen Route
        composable(NavigationState.Main.route) {
            MainRoute(navigator = navigator)
        }
        
        // Yes Screen Route
        composable(NavigationState.Yes.route) {
            YesRoute(navigator = navigator)
        }
        
        // No Screen Route
        composable(NavigationState.No.route) {
            NoRoute(navigator = navigator)
        }
    }
}