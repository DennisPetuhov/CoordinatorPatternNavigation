# Coordinator Pattern Architecture Documentation

This project demonstrates the implementation of the **Coordinator Pattern** in Android using Jetpack Compose, following best practices for modern Android development.

## 🏗️ Architecture Overview

The project follows a clean architecture approach with clear separation of concerns:

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   UI Layer      │    │  Domain Layer   │    │  Data Layer     │
│                 │    │                 │    │                 │
│ • Screens       │    │ • Coordinators  │    │ • Repositories  │
│ • Routes        │    │ • ViewModels    │    │ • Data Sources  │
│ • States        │    │ • Use Cases     │    │ • Models        │
│ • Actions       │    │                 │    │                 │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

## 🎯 Design Patterns Implemented

### 1. Coordinator Pattern (GoF: Behavioral)
**Location**: `navigation/AppCoordinator.kt`
**Purpose**: Centralizes navigation logic and removes navigation responsibilities from ViewModels
**Benefits**:
- **Lower Coupling**: ViewModels don't depend on navigation framework
- **Higher Cohesion**: All navigation logic in one place
- **Testability**: Easy to test navigation flows

### 2. Command Pattern (GoF: Behavioral)
**Location**: `ui/action/*Action.kt`
**Purpose**: Encapsulates user actions as objects
**Benefits**:
- Type-safe action handling
- Easy to add new actions
- Clear separation of user intents

### 3. State Pattern (GoF: Behavioral)
**Location**: `ui/state/*State.kt`
**Purpose**: Represents UI state as immutable objects
**Benefits**:
- Single source of truth
- Predictable state changes
- Easy debugging

### 4. Observer Pattern (GoF: Behavioral)
**Location**: ViewModels with StateFlow
**Purpose**: UI observes state changes
**Benefits**:
- Reactive UI updates
- Loose coupling between state and UI
- Automatic UI updates on state changes

### 5. Factory Pattern (GoF: Creational)
**Location**: Route composables
**Purpose**: Creates ViewModels with proper dependencies
**Benefits**:
- Consistent object creation
- Dependency injection
- Easy to modify creation logic

### 6. Strategy Pattern (GoF: Behavioral)
**Location**: AppCoordinator navigation methods
**Purpose**: Different navigation strategies based on user choice
**Benefits**:
- Flexible navigation logic
- Easy to add new navigation strategies
- Runtime strategy selection

## 🧩 SOLID Principles Applied

### Single Responsibility Principle (SRP)
- **Navigator**: Only handles navigation operations
- **Coordinator**: Only handles navigation logic
- **ViewModel**: Only handles screen state management
- **Screen**: Only handles UI presentation

### Open/Closed Principle (OCP)
- **Navigator**: Can be extended with new navigation methods without modification
- **Actions**: New actions can be added without changing existing code
- **States**: New state properties can be added without breaking existing functionality

### Liskov Substitution Principle (LSP)
- **ViewModels**: All ViewModels follow the same contract (StateFlow + onAction)
- **Screens**: All screens follow the same pattern (State + Actions)

### Interface Segregation Principle (ISP)
- **Actions**: Specific action interfaces for each screen
- **States**: Focused state classes for each screen

### Dependency Inversion Principle (DIP)
- **ViewModels**: Depend on Coordinator abstraction, not concrete implementation
- **Navigator**: Depends on NavController and Activity abstractions
- **Screens**: Depend on state and action abstractions

## 📐 GRASP Patterns Applied

### Controller
**Location**: ViewModels and AppCoordinator
**Purpose**: Control application flow and coordinate between objects
**Benefits**: Clear control flow, organized responsibility

### Information Expert
**Location**: State classes
**Purpose**: Classes that have the information needed to fulfill responsibilities
**Benefits**: Natural responsibility assignment

### Low Coupling
**Implementation**: 
- Screens don't know about ViewModels
- ViewModels don't know about navigation framework
- Navigator doesn't know about business logic
**Benefits**: Easy to modify, test, and maintain

### High Cohesion
**Implementation**:
- All navigation logic in AppCoordinator
- All screen-specific logic in respective ViewModels
- All UI logic in Screen composables
**Benefits**: Focused classes, easy to understand and maintain

### Creator
**Location**: Route composables create ViewModels
**Purpose**: Responsible for creating objects they need
**Benefits**: Clear object creation responsibility

## 🔄 UDF (Uni-Directional Data Flow) Implementation

```
┌─────────────┐    Actions    ┌─────────────┐    Navigation    ┌─────────────┐
│   Screen    │──────────────▶│  ViewModel  │─────────────────▶│ Coordinator │
│             │               │             │                  │             │
│             │    State      │             │                  │             │
│             │◀──────────────│             │                  │             │
└─────────────┘               └─────────────┘                  └─────────────┘
                                                                       │
                                                                       │
                                                               ┌─────────────┐
                                                               │  Navigator  │
                                                               │             │
                                                               └─────────────┘
```

### State Hoisting Benefits
1. **Single Source of Truth**: State is managed in ViewModel
2. **Reusable Components**: Screens can be used with any state
3. **Testable**: Easy to test with mock states
4. **Previewable**: Compose previews work with sample states

## 🏛️ Architecture Benefits

### Testability
- **Unit Testing**: ViewModels can be tested independently
- **UI Testing**: Screens can be tested with mock states
- **Integration Testing**: Coordinators can be tested with mock navigators

### Maintainability
- **Clear Separation**: Each layer has distinct responsibilities
- **Loose Coupling**: Components can be modified independently
- **High Cohesion**: Related functionality is grouped together

### Scalability
- **Easy to Add Features**: New screens follow the same pattern
- **Modular Design**: Components can be reused across features
- **Consistent Architecture**: Developers know where to find/add code

## 📱 Project Structure

```
app/src/main/java/com/example/coordinatorpatternnavigation/
├── navigation/
│   ├── NavigationState.kt      # Screen routes definition
│   ├── Navigator.kt            # Actual navigation operations
│   └── AppCoordinator.kt       # Navigation logic coordination
├── ui/
│   ├── action/
│   │   ├── MainScreenAction.kt # User actions for main screen
│   │   ├── YesScreenAction.kt  # User actions for yes screen
│   │   └── NoScreenAction.kt   # User actions for no screen
│   ├── state/
│   │   ├── MainScreenState.kt  # UI state for main screen
│   │   ├── YesScreenState.kt   # UI state for yes screen
│   │   └── NoScreenState.kt    # UI state for no screen
│   ├── viewmodel/
│   │   ├── MainScreenViewModel.kt # Business logic for main screen
│   │   ├── YesScreenViewModel.kt  # Business logic for yes screen
│   │   └── NoScreenViewModel.kt   # Business logic for no screen
│   ├── screen/
│   │   ├── MainScreen.kt       # UI composable for main screen
│   │   ├── YesScreen.kt        # UI composable for yes screen
│   │   └── NoScreen.kt         # UI composable for no screen
│   ├── route/
│   │   ├── MainRoute.kt        # Navigation route for main screen
│   │   ├── YesRoute.kt         # Navigation route for yes screen
│   │   └── NoRoute.kt          # Navigation route for no screen
│   └── theme/                  # Material Design theme
└── MainActivity.kt             # Application entry point
```

## 🚀 Usage Example

The app demonstrates a simple decision flow:
1. User sees a question with Yes/No checkboxes
2. User selects one option (mutually exclusive)
3. User clicks "Proceed"
4. App navigates to appropriate result screen
5. User can navigate back to main screen

This simple flow showcases all the architectural patterns and principles in action.

## 🔧 Future Improvements

1. **Dependency Injection**: Add Hilt for proper DI
2. **Repository Pattern**: Add data layer with repositories
3. **Use Cases**: Add domain layer with use cases
4. **Error Handling**: Add proper error handling throughout
5. **Testing**: Add comprehensive unit and UI tests
6. **State Persistence**: Add state saving/restoration
7. **Deep Linking**: Add support for deep links

## 📚 References

- [Coordinator Pattern Article](https://habr.com/ru/companies/sberbank/articles/809683/)
- [Jetpack Compose State Management](https://developer.android.com/develop/ui/compose/state)
- [Android Architecture Guidelines](https://developer.android.com/topic/architecture)
- [SOLID Principles](https://en.wikipedia.org/wiki/SOLID)
- [GoF Design Patterns](https://en.wikipedia.org/wiki/Design_Patterns)
- [GRASP Patterns](https://en.wikipedia.org/wiki/GRASP_(object-oriented_design))
