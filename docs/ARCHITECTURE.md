# JARVIS Phase 1 architecture

## Scope

Phase 1 is a genuine native Android foundation. It is intentionally offline and has no backend, cloud, account, database, AI, voice, or device integration.

## Technology

The app uses Kotlin, Jetpack Compose, Material 3, Kotlin Coroutines and StateFlow. Gradle Kotlin DSL and a version catalog pin the Android Gradle Plugin, Kotlin, Compose, AndroidX, and test dependency versions. The app targets Android API 35 and supports Android API 26 or newer.

## Package structure

```text
app/src/main/java/com/project/jarvis/
├── MainActivity.kt
└── ui/
    ├── JarvisApp.kt
    ├── home/
    │   ├── HomeScreen.kt
    │   ├── HomeUiState.kt
    │   └── HomeViewModel.kt
    └── theme/
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

`MainActivity` is the Android entry point and only installs the Compose content. `JarvisApp` owns the application-level theme and screen composition. `HomeViewModel` exposes immutable `HomeUiState` through a read-only `StateFlow`. `HomeScreen` collects that state with the lifecycle-aware Compose collector and renders the dashboard. The screen does not call a network or provider.

## Data flow

```text
HomeViewModel -> StateFlow<HomeUiState> -> HomeScreen -> visible dashboard
```

The current state is static foundation state. The model is intentionally small because future modules must not be represented by empty placeholder classes. When a later phase adds real data, repositories and use cases can be introduced behind the screen ViewModel without putting business logic in `MainActivity` or composables.

## UI behavior

The dashboard uses adaptive grid cells for the status panel and a scrollable column for narrow screens. It shows the assistant in `Foundation mode`, a conversation placeholder, and the status values required by the controlling build prompt.

## Why no shared module exists yet

Phase 1 has one client and no stable cross-device contract. Adding a shared module now would add build surface without a current use. Shared protocol and domain code can be considered after the backend contract exists in a later approved phase.
