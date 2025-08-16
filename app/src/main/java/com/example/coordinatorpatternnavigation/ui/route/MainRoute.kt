package com.example.coordinatorpatternnavigation.ui.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.coordinatorpatternnavigation.navigation.AppCoordinator
import com.example.coordinatorpatternnavigation.navigation.Navigator
import com.example.coordinatorpatternnavigation.ui.screen.MainScreen
import com.example.coordinatorpatternnavigation.ui.viewmodel.MainScreenViewModel

/**
 * Route composable for Main Screen implementing MVI pattern.
 * This acts as the connection point between the navigation system and the screen.
 * 
 * Architecture role:
 * - Manages ViewModel lifecycle
 * - Collects and passes state to screen
 * - Handles intent delegation to ViewModel
 * 
 * Design Patterns applied:
 * - Factory Pattern: Creates ViewModel with dependencies
 * - Observer Pattern: Observes state changes
 * - Adapter Pattern: Adapts ViewModel to Screen interface
 * - Command Pattern: Intents as commands
 */
@Composable
fun MainRoute(
    navigator: Navigator
) {
    // Create coordinator with navigator dependency
    val coordinator = AppCoordinator(navigator)
    
    // Create ViewModel with coordinator dependency - demonstrates Dependency Injection pattern
    val viewModel: MainScreenViewModel = viewModel {
        MainScreenViewModel(coordinator)
    }
    
    // Collect state - demonstrates Observer pattern
    val state by viewModel.state.collectAsState()
    
    // Render screen with state hoisting and intent handling
    MainScreen(
        state = state,
        onIntent = viewModel::sendIntent
    )
}
