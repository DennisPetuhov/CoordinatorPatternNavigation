package com.example.coordinatorpatternnavigation.ui.route

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.coordinatorpatternnavigation.navigation.AppCoordinator
import com.example.coordinatorpatternnavigation.navigation.Navigator
import com.example.coordinatorpatternnavigation.ui.screen.YesScreen
import com.example.coordinatorpatternnavigation.ui.viewmodel.YesScreenViewModel

/**
 * Route composable for Yes Screen implementing MVI pattern.
 * Follows the same pattern as MainRoute for consistency.
 */
@Composable
fun YesRoute(
    navigator: Navigator
) {
    val coordinator = AppCoordinator(navigator)
    
    val viewModel: YesScreenViewModel = viewModel {
        YesScreenViewModel(coordinator)
    }
    
    val state by viewModel.state.collectAsState()
    
    YesScreen(
        state = state,
        onIntent = viewModel::sendIntent
    )
}
