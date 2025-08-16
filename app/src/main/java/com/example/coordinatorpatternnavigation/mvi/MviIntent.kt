package com.example.coordinatorpatternnavigation.mvi

/**
 * Base interface for all MVI Intents.
 * 
 * In MVI pattern, Intents represent user intentions/actions.
 * They are immutable objects that describe what the user wants to do.
 * 
 * Design Patterns applied:
 * - Command Pattern: Each intent represents a command
 * - Marker Interface: Provides type safety for intents
 * 
 * Benefits:
 * - Type safety for all user intentions
 * - Clear separation of user actions
 * - Easy to test and debug
 */
interface MviIntent
