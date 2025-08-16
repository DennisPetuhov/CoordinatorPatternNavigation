package com.example.coordinatorpatternnavigation.ui.state

import com.example.coordinatorpatternnavigation.mvi.MviViewState

/**
 * State class for No Screen following MVI pattern.
 * Simple state for a rejection screen.
 */
data class NoScreenState(
    val title: String = "No Selected",
    val message: String = "You chose not to proceed. That's okay too!",
    val showBackButton: Boolean = true
) : MviViewState
