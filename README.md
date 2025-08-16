# Coordinator Pattern Navigation Demo

A comprehensive Android sample project demonstrating the **Coordinator Pattern** architecture with Jetpack Compose, following modern Android development best practices.

## 🎯 Project Overview

This project implements a decision-flow app where users can:
1. Choose between "Yes" or "No" options using checkboxes (mutually exclusive)
2. Navigate to appropriate result screens based on their choice
3. Navigate back through the flow using proper back stack management

## 🏗️ Architecture

The project follows the **Coordinator Pattern** combined with **MVI (Model-View-Intent)** architecture as described in [this Habr article](https://habr.com/ru/companies/sberbank/articles/809683/), implementing:

- **MVI Pattern**: Unidirectional data flow with reactive state management
- **Intent-Based Actions**: User intentions modeled as immutable objects
- **Pure Reducers**: Predictable state transformations with pure functions
- **State Hoisting**: UI state managed in ViewModels, passed to composables
- **Separation of Concerns**: Clear separation between navigation, business logic, and UI
- **SOLID Principles**: Each component has a single responsibility
- **Design Patterns**: Coordinator, MVI, Command, State, Observer, Factory, Reducer patterns

## 📱 Features

- ✅ **Modern UI**: Material 3 design with Jetpack Compose
- ✅ **Type-safe Navigation**: Sealed classes for navigation states
- ✅ **Reactive State Management**: StateFlow for UI state
- ✅ **Clean Architecture**: Proper separation of layers
- ✅ **Testable Code**: All components can be unit tested
- ✅ **Best Practices**: Following Android architecture guidelines

## 🛠️ Technical Stack

- **Language**: Kotlin
- **UI**: Jetpack Compose
- **Architecture**: MVI + Coordinator Pattern
- **Navigation**: Jetpack Navigation Compose
- **State Management**: StateFlow with Pure Reducers
- **Intent Processing**: Coroutine Channels
- **Minimum SDK**: 24
- **Target SDK**: 36

## 📂 Project Structure

```
app/src/main/java/com/example/coordinatorpatternnavigation/
├── navigation/                    # Navigation layer
│   ├── NavigationState.kt        # Screen route definitions
│   ├── Navigator.kt              # Navigation operations
│   └── AppCoordinator.kt         # Navigation logic
├── mvi/                          # MVI base classes
│   ├── MviIntent.kt             # Base intent interface
│   ├── MviViewState.kt          # Base state interface
│   └── MviViewModel.kt          # Base MVI ViewModel
├── ui/
│   ├── intent/                  # User intent definitions
│   ├── state/                   # UI state classes
│   ├── viewmodel/               # MVI ViewModels with reducers
│   ├── screen/                  # UI composables
│   ├── route/                   # Navigation integration
│   └── theme/                   # Material Design theme
└── MainActivity.kt               # App entry point
```

## 🎨 Design Patterns Used

### GoF Patterns
- **Coordinator Pattern**: Centralized navigation logic
- **Command Pattern**: User intents as immutable objects
- **State Pattern**: UI state representation
- **Observer Pattern**: State observation with StateFlow
- **Factory Pattern**: ViewModel creation
- **Strategy Pattern**: Different navigation strategies
- **Template Method**: Abstract MVI ViewModel base class

### GRASP Patterns
- **Controller**: ViewModels and Coordinators
- **Information Expert**: State classes
- **Low Coupling**: Minimal dependencies between components
- **High Cohesion**: Related functionality grouped together
- **Creator**: Route composables create ViewModels

## 🔧 SOLID Principles

- **Single Responsibility**: Each class has one reason to change
- **Open/Closed**: Open for extension, closed for modification
- **Liskov Substitution**: Subtypes are substitutable for base types
- **Interface Segregation**: Specific interfaces for each concern
- **Dependency Inversion**: Depend on abstractions, not concretions

## 🚀 Getting Started

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd Coordinator
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an existing project"
   - Navigate to the project directory

3. **Build and Run**
   ```bash
   ./gradlew build
   ```

4. **Run on device/emulator**
   - Connect Android device or start emulator
   - Click "Run" in Android Studio

## 📖 Learning Resources

- [Architecture Documentation](./ARCHITECTURE.md) - Detailed Coordinator pattern explanation
- [MVI Architecture Documentation](./MVI_ARCHITECTURE.md) - Detailed MVI implementation guide
- [Coordinator Pattern Article](https://habr.com/ru/companies/sberbank/articles/809683/) - Original inspiration
- [Android Architecture Guide](https://developer.android.com/topic/architecture)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)

## 🧪 Testing

The architecture supports comprehensive testing:

- **Unit Tests**: ViewModels can be tested independently
- **UI Tests**: Screens can be tested with mock states
- **Integration Tests**: Coordinators can be tested with mock navigators

## 🔮 Future Enhancements

- [ ] Add Hilt for dependency injection
- [ ] Implement repository pattern for data layer
- [ ] Add comprehensive unit and UI tests
- [ ] Add state persistence across process death
- [ ] Implement deep linking support
- [ ] Add error handling and loading states

## 👨‍💻 Development Notes

### Key Benefits of This Architecture

1. **Maintainable**: Clear separation of concerns
2. **Testable**: Each component can be tested in isolation
3. **Scalable**: Easy to add new screens and features
4. **Consistent**: All screens follow the same pattern
5. **Reusable**: Components can be reused across features

### Architecture Decisions

- **Why Coordinator Pattern?**: Removes navigation logic from ViewModels, making them more focused and testable
- **Why State Hoisting?**: Makes composables reusable and testable
- **Why UDF?**: Predictable state management and easier debugging
- **Why Sealed Classes?**: Type-safe navigation and action handling

## 📄 License

This project is for educational purposes and demonstrates modern Android architecture patterns.

---

**Happy Coding!** 🎉
