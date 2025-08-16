package com.example.coordinatorpatternnavigation.ui.state

import com.example.coordinatorpatternnavigation.mvi.MviViewState

/**
 * State class for Yes Screen following MVI pattern.
 * Simple state for a confirmation screen.
 */
data class YesScreenState(
    val title: String = "Yes Selected!",
    val message: String = "You chose to proceed. Great choice!",
    val showBackButton: Boolean = true
) : MviViewState
