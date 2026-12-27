# CLAUDE.md — Engineering & Architecture Guidelines

## 1. Core Engineering Principles

All code must adhere to the following principles:

### Clean Architecture
- Follow Clean Architecture principles and maintain clear boundaries between layers.
- Separate presentation, domain, and data responsibilities.
- Presentation layer must not directly depend on data-layer implementations.
- Domain layer must remain independent of Android framework dependencies wherever practical.
- Dependencies should point inward, towards the domain layer.
- Use interfaces/abstractions to communicate across architectural boundaries when appropriate.
- Avoid leaking implementation details between layers.

### Single Responsibility Principle (SRP)
- Every class, function, composable, and module should have one clearly defined responsibility.
- Avoid large classes or functions that handle unrelated operations.
- Break down complex responsibilities into smaller, cohesive units.
- A class should have only one primary reason to change.
- Avoid God classes, oversized ViewModels, and composables that handle multiple unrelated concerns.

### Separation of Concerns
- Keep business logic, UI rendering, state management, data operations, and navigation concerns separate.
- Composables should primarily focus on rendering UI.
- ViewModels should manage presentation state and coordinate user actions.
- Use cases should encapsulate meaningful business operations.
- Repositories should abstract data sources and data operations.
- Avoid placing business logic inside Composables or UI-specific logic inside repositories.

### Low Coupling and High Cohesion
- Components should be independently understandable and maintainable.
- Avoid unnecessary dependencies between classes, modules, and features.
- Prefer dependency injection over manually constructing dependencies.
- Communicate through clearly defined contracts and interfaces.
- Avoid shared mutable state and tightly coupled singleton implementations.
- Keep related functionality together while separating unrelated functionality.

---

## 2. UI Architecture & Reusability

### Reusable UI Components
- Build reusable UI components whenever a UI pattern or behavior is shared or likely to be reused.
- Keep reusable components separate from feature-specific UI implementations.
- Place reusable components in appropriately organized files and packages.
- Each significant reusable composable should have its own file.
- Avoid creating excessively large files containing multiple unrelated composables.
- Prefer small, composable UI building blocks.
- Use appropriate parameterization rather than duplicating similar components.
- Keep components configurable through parameters instead of hardcoding feature-specific behavior.
- Reusable components must not contain feature-specific business logic.

### Jetpack Compose Guidelines
- Follow declarative UI principles.
- Keep Composables as stateless as reasonably possible.
- Prefer state hoisting.
- Separate stateful screen-level composables from stateless UI components.
- Use immutable UI state models.
- Avoid unnecessary recompositions and unstable state patterns.
- Use `remember`, `derivedStateOf`, and other Compose APIs appropriately.
- Do not introduce unnecessary state management abstractions.

### UI File Organization
- Keep screen implementations, reusable components, and UI state definitions appropriately separated.
- Avoid putting an entire feature's UI into a single Kotlin file.
- Organize components based on their responsibility and scope.
- Shared UI components should reside in a common UI package/module rather than being duplicated across features.

---

## 3. MVI Architecture (Mandatory)

Use Model-View-Intent (MVI) as the primary presentation architecture.

Follow a predictable unidirectional data flow:

**UI Action → ViewModel → Intent → Business Logic → State Update → UI**

### State Management
- Each screen should have a clearly defined UI state.
- Represent screen state using an immutable `data class`.
- Maintain a single source of truth for screen state inside the ViewModel.
- Expose UI state as `StateFlow`.
- Use private mutable state and publicly exposed immutable state.
- UI must observe state and render accordingly.
- Avoid maintaining duplicate or redundant UI state.

Example:

```kotlin
data class HomeUiState(
    val isLoading: Boolean = false,
    val items: List<Item> = emptyList(),
    val error: String? = null
)
```

### Intents / Actions
- Represent user interactions using clearly defined actions or intents.
- Route UI actions through a single ViewModel entry point, such as `onAction()`.
- The ViewModel should process actions and coordinate the required operations.
- Keep action handling organized and readable.
- Avoid placing business logic directly inside action handlers.

Example:

```kotlin
sealed interface HomeAction {
    data object Refresh : HomeAction
    data class OnItemClick(val id: String) : HomeAction
    data object Retry : HomeAction
}
```

### ViewModel Guidelines
- ViewModels own and manage screen-level state.
- ViewModels coordinate use cases and other required dependencies.
- Keep ViewModels focused on presentation logic.
- Avoid directly accessing databases, network clients, or data sources from ViewModels.
- Use Coroutines and Flow appropriately for asynchronous operations.
- Avoid unnecessarily complicated reducers, event buses, or state management layers.
- Keep state transitions explicit and predictable.

### Unidirectional Data Flow
- UI sends actions to the ViewModel.
- ViewModel processes actions and updates state.
- UI observes state changes and renders the latest state.
- Avoid updating UI state directly from Composables outside the intended state management flow.
- Do not create circular dependencies between UI and ViewModel.

---

## 4. Documentation — KDoc

- Use KDoc for public classes, interfaces, functions, and properties where documentation adds meaningful context.
- Document the responsibility and intended usage of important architectural components.
- Document complex business logic, non-obvious implementation decisions, and important constraints.
- Include `@param`, `@return`, and `@throws` where applicable.
- Document interfaces and abstractions so their contracts are clear.
- Avoid redundant documentation that simply repeats the function or class name.
- Keep documentation updated whenever implementation or behavior changes.
- Prefer explaining WHY something exists or WHY a particular approach was chosen rather than merely describing WHAT the code does.

Example:

```kotlin
/**
 * Coordinates the retrieval and synchronization of home screen data.
 *
 * Provides a single entry point for loading home data while keeping
 * presentation logic independent of individual data sources.
 *
 * @property repository Repository responsible for home data operations.
 */
class GetHomeDataUseCase(
    private val repository: HomeRepository
)
```

---

## 5. Code Quality & Maintainability

- Write readable, self-explanatory code.
- Prefer meaningful names for classes, functions, variables, and packages.
- Keep functions small and focused.
- Avoid unnecessary abstractions and premature generalization.
- Avoid code duplication when a reusable solution makes sense.
- Prefer composition over inheritance.
- Use appropriate Kotlin language features and idiomatic patterns.
- Handle errors explicitly and consistently.
- Avoid swallowing exceptions or using empty catch blocks.
- Avoid magic numbers and hardcoded configuration values.
- Prefer immutable data structures and values wherever practical.
- Do not introduce dependencies or libraries without a valid reason.

---

## 6. Architectural Decision Guidelines

Before implementing a new feature or refactoring existing code:

1. Understand the existing project structure and architectural conventions.
2. Identify the responsibility of each affected component.
3. Determine the appropriate architectural layer for the implementation.
4. Reuse existing abstractions and components wherever possible.
5. Avoid introducing new abstractions unless they provide a meaningful benefit.
6. Consider the impact on existing features and module dependencies.
7. Keep changes isolated and avoid unrelated refactoring.

### Important Constraints
- Do not sacrifice simplicity in the name of Clean Architecture.
- Do not create interfaces for every class without a meaningful abstraction or substitution requirement.
- Do not create separate use cases for trivial operations unless they represent a meaningful business operation or architectural boundary.
- Do not introduce additional state management layers when ViewModel + StateFlow + Actions are sufficient.
- Do not create generic reusable components that are harder to understand than feature-specific implementations.
- Do not duplicate existing functionality.
- Do not overengineer straightforward problems.

**The goal is maintainable, modular, testable, and scalable code — not maximum abstraction or maximum class count.**

---

## 7. Mandatory Implementation Checklist

Before considering an implementation complete, verify:

- [ ] Responsibilities are clearly separated.
- [ ] Clean Architecture boundaries are respected.
- [ ] Classes and functions follow SRP.
- [ ] Components have minimal and intentional dependencies.
- [ ] UI components are reusable where appropriate.
- [ ] Significant reusable composables are in separate files.
- [ ] MVI and unidirectional data flow are followed.
- [ ] UI state is immutable and has a single source of truth.
- [ ] KDoc is provided where meaningful.
- [ ] Existing project conventions are respected.
- [ ] No unnecessary abstractions or overengineering have been introduced.
- [ ] Changes do not introduce unrelated modifications.

**Always prioritize clarity, simplicity, separation of responsibilities, and long-term maintainability.**