# Kotlin Multiplatform Workshop 2
## 📖 Essential Sandbox References

**Kotlin Syntax Cheat Sheet:**
* **The when expression** (Kotlin's powerful switch/ternary replacement). [Docs Here](https://kotlinlang.org/docs/control-flow.html#when-expression)
* **Sealed Classes / Interfaces** (TypeScript union types on steroids). [Docs Here](https://kotlinlang.org/docs/sealed-classes.html)
* **Type Casting (`as`)** (How to explicitly cast objects). [Docs Here](https://kotlinlang.org/docs/typecasts.html)

**Compose UI (React Equivalent):**
* **Thinking in Compose** (How recomposition compares to React rendering). [Docs Here](https://developer.android.com/jetpack/compose/mental-model)
* **Compose Scrolling** (How to make a Column scrollable). [Docs Here](https://developer.android.com/develop/ui/compose/touch-input/pointer-input/scroll)

**Async & State (Zustand/Promises Equivalent):**
* **ViewModel & Coroutines** (Where to run your async/await calls). [Docs Here](https://developer.android.com/topic/libraries/architecture/coroutines)
* **StateFlow** (How to read and write to the global state). [Docs Here](https://developer.android.com/kotlin/flow/stateflow-and-sharedflow)

## 🚦 Challenge 1: The UI State Machine (Sealed Classes & Compose)
**Objective:** Learn how to model mutually exclusive states natively and render them in Compose. In React, we often use `isLoading`, `isError`, and `data` booleans. In Kotlin, we use a Sealed Interface to guarantee the UI can only ever be in one explicit state at a time.

* **Your Task - PART A (PatientViewModel.kt):**
    1. Look for `WORKSHOP CHALLENGE 1 - PART A`.
    2. Expand the `PatientScreenState` sealed interface. Define four new states inside it using modern Kotlin syntax:
        * `data object Idle`
        * `data object Loading`
        * `data class Success(val patient: Patient)`
        * `data class Error(val message: String)`

* **Your Task - PART B (SettingsScreen.kt):**
    1. Look for `WORKSHOP CHALLENGE 1 - PART B`.
    2. Remove the static `Avatar` display.
    3. Type an exhaustive `when(state) { }` block to handle all four scenarios.
    4. Implement a simple Compose UI for each branch:
        * `Idle`: Do nothing (empty block `{}`).
        * `Loading`: Show a `CircularProgressIndicator()`.
        * `Error`: Show a `Text` component with the error message.
        * `Success`: Display the `Avatar()` using the patient's first and last name.

> ⚠️ **Gotcha Warning (Smart Casts):** Because `state` is a delegated property (`val state by ...`), the Kotlin compiler cannot guarantee it won't change on a background thread, so "Smart Casting" fails. Inside your `Error` and `Success` branches, you must explicitly cast the state to read its properties.
> Example: `val patient = (state as PatientScreenState.Success).patient`

## 🧵 Challenge 2: Background Magic (Coroutines & StateFlow)
**Objective:** Safely execute suspending Ktor network calls asynchronously and push updates to the UI, exactly how you would manage `useEffect` fetching.

* **Your Task (PatientViewModel.kt):**
    1. Look for `WORKSHOP CHALLENGE 2`.
    2. Wrap your fetching logic inside `viewModelScope.launch { ... }` so it runs safely in the background ([Doc link for ViewModelScope](https://developer.android.com/topic/libraries/architecture/coroutines#viewmodelscope)).
    3. Before fetching, emit the Loading state using `_state.update { PatientScreenState.Loading }`.
    4. Call `sdk.getPatient(forceReload = true)` inside a standard `try/catch` block.
    5. On success, use `.update` to emit `PatientScreenState.Success`.
    6. On `catch (e: Exception)`, emit `PatientScreenState.Error`. *(Hint: Use the Elvis operator `?:` to provide a fallback string if `e.message` is null)*.

## 👆 Challenge 3: Modern UI (Pull to Refresh)
**Objective:** Build an interactive mobile component to trigger a data reload dynamically.

* **Your Task (SettingsScreen.kt):**
    1. Look for `WORKSHOP CHALLENGE 3`.
    2. Wrap your main `Column` inside Compose Material 3's `PullToRefreshBox` ([Read the official API reference here](https://developer.android.com/reference/kotlin/androidx/compose/material3/pulltorefresh/package-summary)).
    3. Hook the `isRefreshing` parameter strictly to the ViewModel's state (Create a variable: `val isRefreshing = state is PatientScreenState.Loading`).
    4. Hook the "pull" action (`onRefresh`) directly back into the `viewModel.loadPatient()` function you just built in Challenge 2!

> ⚠️ **Gotcha Warning (Scroll Physics):** The `PullToRefreshBox` detects a "pull" by listening to the scroll events of its children. If the content inside isn't scrollable, the pull gesture will never trigger!
> **Fix:** You must add `.verticalScroll(rememberScrollState())` to your Column's modifier. ([Read about Compose Scrolling here](https://developer.android.com/develop/ui/compose/touch-input/pointer-input/scroll)).
