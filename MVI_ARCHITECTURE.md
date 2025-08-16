# MVI (Model-View-Intent) Architecture Implementation

This document describes the MVI architecture implementation in our Coordinator Pattern project, showcasing how MVI enhances predictability and testability in Android applications.

## 🎯 MVI Architecture Overview

MVI (Model-View-Intent) is a reactive architecture pattern that provides unidirectional data flow and predictable state management.

### MVI Flow Diagram

```
┌─────────────┐    Intent    ┌─────────────┐    State    ┌─────────────┐
│    View     │─────────────▶│  ViewModel  │────────────▶│    View     │
│             │              │             │             │             │
│  (Compose)  │              │ (Reducer)   │             │ (Compose)   │
└─────────────┘              └─────────────┘             └─────────────┘
                                     │
                                     ▼
                              ┌─────────────┐
                              │    Model    │
                              │   (State)   │
                              └─────────────┘
```

### Core MVI Components

1. **Intent**: User actions/intentions (what user wants to do)
2. **Model**: Application state (data that represents UI)
3. **View**: UI that renders state and emits intents
4. **Reducer**: Pure function that transforms state based on intents

## 🏗️ Implementation Structure

### Base MVI Classes

#### MviIntent
```kotlin
interface MviIntent
```
Marker interface for all user intents. Provides type safety and clear intent modeling.

#### MviViewState
```kotlin
interface MviViewState
```
Marker interface for all view states. Ensures immutable state representation.

#### MviViewModel
```kotlin
abstract class MviViewModel<I : MviIntent, S : MviViewState>(
    initialState: S
) : ViewModel() {
    val state: StateFlow<S>
    fun sendIntent(intent: I)
    protected abstract fun reduce(currentState: S, intent: I): S
}
```
Base ViewModel implementing MVI pattern with:
- **StateFlow** for reactive state management
- **Channel** for intent processing
- **Abstract reducer** for state transitions

## 🔄 MVI vs UDF Comparison

| Aspect | UDF (Previous) | MVI (Current) |
|--------|----------------|---------------|
| **User Input** | Actions | Intents |
| **State Management** | Manual StateFlow | Automated with Channel |
| **State Changes** | Imperative | Functional (Pure Reducer) |
| **Testing** | Mock actions | Mock intents + pure functions |
| **Debugging** | State mutations | State snapshots |
| **Predictability** | Good | Excellent |
| **Time Travel** | Difficult | Easy |

## 📱 Screen Implementation Examples

### MainScreen Implementation

#### Intent Definition
```kotlin
sealed class MainScreenIntent : MviIntent {
    data object YesCheckboxClicked : MainScreenIntent()
    data object NoCheckboxClicked : MainScreenIntent()
    data object ProceedClicked : MainScreenIntent()
    data object BackPressed : MainScreenIntent()
}
```

#### State Definition
```kotlin
data class MainScreenState(
    val yesCheckboxChecked: Boolean = false,
    val noCheckboxChecked: Boolean = false,
    val canProceed: Boolean = false
) : MviViewState
```

#### ViewModel Implementation
```kotlin
class MainScreenViewModel(
    private val coordinator: AppCoordinator
) : MviViewModel<MainScreenIntent, MainScreenState>(
    initialState = MainScreenState()
) {
    override fun reduce(currentState: MainScreenState, intent: MainScreenIntent): MainScreenState {
        return when (intent) {
            MainScreenIntent.YesCheckboxClicked -> reduceYesCheckboxClicked(currentState)
            MainScreenIntent.NoCheckboxClicked -> reduceNoCheckboxClicked(currentState)
            MainScreenIntent.ProceedClicked -> reduceProceedClicked(currentState)
            MainScreenIntent.BackPressed -> reduceBackPressed(currentState)
        }
    }
}
```

#### Compose Screen
```kotlin
@Composable
fun MainScreen(
    state: MainScreenState,
    onIntent: (MainScreenIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    // UI renders state and emits intents
    Checkbox(
        checked = state.yesCheckboxChecked,
        onCheckedChange = { onIntent(MainScreenIntent.YesCheckboxClicked) }
    )
}
```

## 🎨 Design Patterns in MVI

### 1. State Machine Pattern
**Location**: Reducer functions
**Purpose**: Manages state transitions based on intents
**Benefits**: Predictable state changes, easy to visualize

### 2. Command Pattern
**Location**: Intent classes
**Purpose**: Encapsulates user actions as objects
**Benefits**: Type-safe actions, easy to test and replay

### 3. Reducer Pattern
**Location**: `reduce()` function
**Purpose**: Pure function for state transformations
**Benefits**: Predictable, testable, cacheable

### 4. Observer Pattern
**Location**: StateFlow observation
**Purpose**: Reactive UI updates
**Benefits**: Automatic UI updates, loose coupling

### 5. Channel Pattern
**Location**: Intent processing
**Purpose**: Sequential intent processing
**Benefits**: No race conditions, ordered processing

## 🧪 Testing Benefits

### Pure Function Testing
```kotlin
@Test
fun `when yes checkbox clicked, should toggle yes and clear no`() {
    val initialState = MainScreenState(noCheckboxChecked = true)
    val intent = MainScreenIntent.YesCheckboxClicked
    
    val result = viewModel.reduce(initialState, intent)
    
    assertThat(result.yesCheckboxChecked).isTrue()
    assertThat(result.noCheckboxChecked).isFalse()
    assertThat(result.canProceed).isTrue()
}
```

### State Snapshot Testing
```kotlin
@Test
fun `should handle intent sequence correctly`() {
    val intents = listOf(
        MainScreenIntent.YesCheckboxClicked,
        MainScreenIntent.NoCheckboxClicked,
        MainScreenIntent.ProceedClicked
    )
    
    val states = intents.fold(listOf(initialState)) { acc, intent ->
        acc + viewModel.reduce(acc.last(), intent)
    }
    
    // Assert state progression
    assertThat(states).hasSize(4)
    assertThat(states.last().noCheckboxChecked).isTrue()
}
```

## 🔍 MVI Advantages

### 1. Predictability
- **Pure Functions**: Same input always produces same output
- **Immutable State**: State can't be accidentally modified
- **Single Source of Truth**: One state object per screen

### 2. Testability
- **Pure Reducers**: Easy to unit test
- **Intent Replay**: Can replay user interactions
- **State Snapshots**: Can test state at any point

### 3. Debuggability
- **Time Travel**: Can step through state changes
- **Intent Logging**: Clear log of user actions
- **State History**: Can track state evolution

### 4. Maintainability
- **Clear Intent Modeling**: User intentions are explicit
- **Centralized State Logic**: All state changes in one place
- **Type Safety**: Compile-time checks for intents and states

## 🚀 Performance Benefits

### 1. Efficient State Updates
- **Structural Sharing**: Only changed parts of state are updated
- **StateFlow**: Optimized for Compose recomposition
- **Channel Buffering**: Prevents intent overflow

### 2. Reduced Recompositions
- **Immutable State**: Compose can efficiently diff states
- **Selective Updates**: Only affected UI parts recompose
- **State Stability**: Stable state objects prevent unnecessary updates

## 🔧 Best Practices

### 1. Intent Design
- **Specific Intents**: Each intent should represent one user action
- **Immutable**: Intents should be immutable data objects
- **Descriptive Names**: Clear intent names for better understanding

### 2. State Design
- **Complete State**: State should contain all UI data
- **Immutable**: Use data classes for immutability
- **Computed Properties**: Derive values when possible

### 3. Reducer Implementation
- **Pure Functions**: No side effects in reducers
- **Fast Execution**: Keep reducers lightweight
- **Side Effect Handling**: Handle side effects separately

## 🎯 MVI with Coordinator Pattern

The MVI implementation works seamlessly with the Coordinator pattern:

```kotlin
private fun reduceProceedClicked(currentState: MainScreenState): MainScreenState {
    // Handle navigation side effect
    when {
        currentState.yesCheckboxChecked -> coordinator.onYesSelected()
        currentState.noCheckboxChecked -> coordinator.onNoSelected()
    }
    
    // Return current state (proceed doesn't change UI state)
    return currentState
}
```

**Benefits:**
- **Separation of Concerns**: Navigation logic stays in coordinator
- **Pure Reducers**: State transformation remains pure
- **Side Effect Handling**: Navigation handled as side effects

## 📊 Architecture Metrics

| Metric | Value | Description |
|--------|-------|-------------|
| **Cyclomatic Complexity** | Low | Simple reducer functions |
| **Test Coverage** | High | Pure functions are easy to test |
| **Code Duplication** | Minimal | Shared base classes |
| **Coupling** | Low | Clear interface boundaries |
| **Cohesion** | High | Related functionality grouped |

## 🔮 Future Enhancements

1. **Effect Handling**: Add proper side effect management
2. **Middleware**: Add logging and analytics middleware
3. **State Persistence**: Add state saving/restoration
4. **Time Travel Debugging**: Implement debug tools
5. **State Validation**: Add state validation logic

## 📚 References

- [MVI Architecture](https://hannesdorfmann.com/android/model-view-intent/)
- [Unidirectional Data Flow](https://redux.js.org/basics/data-flow)
- [Reactive Programming](https://reactivex.io/)
- [StateFlow Documentation](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines.flow/-state-flow/)

---

The MVI implementation provides a robust, predictable, and maintainable architecture that enhances the existing Coordinator pattern with better state management and user interaction modeling.
