package com.example.coordinatorpatternnavigation.ui.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.coordinatorpatternnavigation.navigation.AppCoordinator
import com.example.coordinatorpatternnavigation.navigation.Navigator
import com.example.coordinatorpatternnavigation.ui.screen.NoScreen
import com.example.coordinatorpatternnavigation.ui.viewmodel.NoScreenViewModel

/**
 * Route composable for No Screen implementing MVI pattern.
 * Follows the same pattern as MainRoute for consistency.
 */
@Composable
fun NoRoute(
    navigator: Navigator
) {
    val coordinator = AppCoordinator(navigator)
    
    val viewModel: NoScreenViewModel = viewModel {
        NoScreenViewModel(coordinator)
    }
    
    val state by viewModel.state.collectAsState()
    
    NoScreen(
        state = state,
        onIntent = viewModel::sendIntent
    )
}
