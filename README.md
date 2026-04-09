# Water Intake Tracker — Kotlin Multiplatform

A fully offline water intake tracking app for **Android** and **iOS**, built with Kotlin Multiplatform and Compose Multiplatform. All business logic and UI are shared in `commonMain`; only platform entry points and database initialization are platform-specific.

---

## Table of Contents

1. [Features](#features)
2. [Tech Stack](#tech-stack)
3. [Architecture](#architecture)
4. [Project Structure](#project-structure)
5. [Screens](#screens)
6. [Domain Model](#domain-model)
7. [Data Layer](#data-layer)
8. [Dependency Injection](#dependency-injection)
9. [Navigation](#navigation)
10. [Testing](#testing)
11. [Build & Run](#build--run)
12. [Platform-Specific Notes](#platform-specific-notes)

---

## Features

- Log water intake in millilitres or fluid ounces
- Circular progress ring showing daily goal completion
- Full history list with tap-to-detail and swipe-to-delete confirmation
- Configurable daily goal (default 2 000 ml)
- Unit toggle (ML ↔ OZ) with automatic conversion
- Large-text accessibility option
- 100% offline — no network, no authentication

---

## Tech Stack

| Component | Library / Version |
|---|---|
| Language | Kotlin 2.3.20 |
| UI | Compose Multiplatform 1.10.3 |
| Material 3 | 1.10.0-alpha05 |
| Database | Room 2.8.4 (KMP) |
| SQLite | sqlite-bundled 2.6.2 |
| DI | Koin 4.2.0 |
| Navigation | Navigation Compose 2.9.2 |
| Preferences | multiplatform-settings 1.3.0 |
| Date / Time | kotlinx-datetime 0.7.1 |
| Annotation Processing | KSP 2.3.4 |
| Android min SDK | 24 |
| Android target / compile SDK | 36 |

**Test stack**: kotlin-test, kotlinx-coroutines-test 1.10.2, Turbine 1.2.1, multiplatform-settings-test.

---

## Architecture

The project follows **Clean Architecture** with three layers and the **MVI** (Model-View-Intent) presentation pattern.

```
Presentation  ←→  Domain  ←→  Data
(Compose, ViewModel, Navigation)   (pure Kotlin)   (Room, multiplatform-settings)
```

### MVI in practice

Every screen owns a `ViewModel` that extends:

```kotlin
abstract class BaseViewModel<State : UiState, Event : UiEvent, Effect : UiEffect>(
    initialState: State
) : ViewModel()
```

| Concept | Type | Description |
|---|---|---|
| **State** | `StateFlow<S>` | Immutable snapshot of the UI, recomposed on change |
| **Event** | `onEvent(E)` | User intent (button tap, text change, etc.) |
| **Effect** | `Flow<Eff>` | One-shot side effect (navigate, show snackbar) |

State is mutated via the `updateState { copy(...) }` reducer. Effects are sent once and never replayed.

---

## Project Structure

```
composeApp/src/
├── commonMain/kotlin/com/example/waterintake/
│   ├── App.kt                          # Compose entry point (KoinContext wrapper)
│   ├── domain/
│   │   ├── model/
│   │   │   ├── WaterEntry.kt
│   │   │   ├── WaterUnit.kt
│   │   │   ├── UserSettings.kt
│   │   │   └── ValidationResult.kt
│   │   ├── repository/
│   │   │   ├── WaterEntryRepository.kt
│   │   │   └── SettingsRepository.kt
│   │   ├── usecase/
│   │   │   └── WaterUseCases.kt        # Pure business logic (no DI)
│   │   └── util/
│   │       └── DateUtils.kt            # Timezone-aware date helpers
│   ├── data/
│   │   ├── local/
│   │   │   ├── database/
│   │   │   │   ├── AppDatabase.kt      # Room @Database, version 1
│   │   │   │   ├── DatabaseBuilder.kt  # Common builder (migration, IO dispatcher)
│   │   │   │   ├── dao/
│   │   │   │   │   └── WaterEntryDao.kt
│   │   │   │   ├── entity/
│   │   │   │   │   └── WaterEntryEntity.kt
│   │   │   │   └── mapper/
│   │   │   │       └── WaterEntryMapper.kt
│   │   │   └── datastore/
│   │   │       ├── PreferencesDataStore.kt
│   │   │       └── SettingsKeys.kt
│   │   └── repository/
│   │       ├── WaterEntryRepositoryImpl.kt
│   │       └── SettingsRepositoryImpl.kt
│   ├── di/
│   │   ├── AppModule.kt                # getCommonModules(), initKoin()
│   │   ├── DatabaseModule.kt           # ObservableSettings, PreferencesDataStore, DAO
│   │   ├── DataModule.kt               # Repository bindings
│   │   ├── DomainModule.kt             # (WaterUseCases is a pure object — no registration)
│   │   └── ViewModelModule.kt          # viewModelOf() for all 6 ViewModels
│   └── presentation/
│       ├── mvi/
│       │   ├── BaseViewModel.kt
│       │   ├── UiState.kt
│       │   ├── UiEvent.kt
│       │   └── UiEffect.kt
│       ├── navigation/
│       │   ├── Routes.kt               # Serializable sealed routes
│       │   ├── AppNavigationHost.kt    # NavHost with transitions
│       │   └── NavigationActions.kt
│       ├── theme/
│       │   ├── Theme.kt
│       │   ├── Color.kt
│       │   ├── Type.kt
│       │   └── AdaptiveTypography.kt   # expect/actual responsive type scale
│       ├── components/
│       │   ├── WaterProgressRing.kt    # Canvas-based circular progress indicator
│       │   ├── WaterEntryListItem.kt
│       │   ├── EmptyState.kt
│       │   └── buttons/, inputs/       # Shared AppPrimaryButton, AppTextField, etc.
│       ├── util/
│       │   └── DateFormatter.kt        # "Apr 9, 2026 · 2:30 PM"
│       └── screens/
│           ├── splash/   (SplashViewModel + SplashScreen)
│           ├── home/     (HomeViewModel + HomeScreen)
│           ├── logintake/(LogIntakeViewModel + LogIntakeScreen)
│           ├── history/  (HistoryViewModel + HistoryScreen)
│           ├── detail/   (DetailViewModel + DetailScreen)
│           └── settings/ (SettingsViewModel + SettingsScreen)
│
├── androidMain/kotlin/com/example/waterintake/
│   ├── MainActivity.kt                 # ComponentActivity, splash screen API
│   ├── Platform.android.kt
│   ├── presentation/App.kt             # Android Application class, startKoin
│   ├── data/local/database/
│   │   └── DatabaseBuilder.android.kt  # Context-based Room builder
│   └── di/
│       └── PlatformModule.android.kt   # AppDatabase via androidContext()
│
├── iosMain/kotlin/com/example/waterintake/
│   ├── MainViewController.kt           # ComposeUIViewController entry point
│   ├── Platform.ios.kt
│   ├── data/local/database/
│   │   └── DatabaseBuilder.ios.kt      # NSHomeDirectory + BundledSQLiteDriver
│   └── di/
│       ├── KoinIos.kt                  # initKoinIos(), doInitKoin()
│       └── PlatformModule.ios.kt       # @ExperimentalForeignApi AppDatabase
│
└── commonTest/kotlin/com/example/waterintake/
    └── domain/
        └── WaterUseCasesTest.kt        # 17 unit tests for pure domain functions
```

---

## Screens

### Splash
Auto-navigates to Home after a brief animation. No user interaction required.

### Home
The main dashboard. Combines three reactive streams — today's entries, daily goal, and selected unit — via `combine()` to show:
- A circular progress ring (Canvas-drawn, 0–100% clamped)
- Today's total and goal in the selected unit
- Quick-action buttons: **Log Intake**, **History**, **Settings**

### Log Intake
Input form with unit-aware validation:
- Accepts a decimal number in the currently selected unit
- `WaterUseCases.validateVolume(input, unit)` converts to ML before saving
- Inline error message on invalid input

### History
Scrollable list of all entries, sorted newest-first (`WaterUseCases.sortEntries`). Tapping an entry navigates to Detail. Shows an empty state when no entries exist.

### Detail
Displays a single entry's volume (in selected unit) and full timestamp. A red **Delete Entry** button triggers a confirmation `AlertDialog`; confirming deletes the entry and pops back.

### Settings
Three sections:
- **Daily Goal** — text field + Save button, validated via `WaterUseCases.validateVolume`
- **Unit System** — ML / OZ toggle buttons
- **Accessibility** — Large Text switch

Changes persist immediately via `SettingsRepository`. A `Snackbar` confirms goal saves.

---

## Domain Model

```kotlin
// All volumes stored and calculated as millilitres
data class WaterEntry(
    val id: Long = 0L,
    val volumeMl: Double,
    val timestampMs: Long       // epoch ms
)

enum class WaterUnit(val symbol: String, val mlPerUnit: Double) {
    ML("ml", 1.0),
    OZ("oz", 29.5735)
}

sealed class ValidationResult {
    data class Success(val volumeMl: Double) : ValidationResult()
    data class Error(val message: String) : ValidationResult()
}
```

### WaterUseCases (pure object, no DI)

| Function | Description |
|---|---|
| `calculateTodayTotal(entries, startMs, endMs)` | Sums `volumeMl` for entries within today's day boundary |
| `calculateProgress(totalMl, goalMl)` | `(total / goal).coerceIn(0f, 1f)` |
| `validateVolume(input, unit)` | Parses string → converts to ML → `Success(volumeMl)` or `Error(msg)` |
| `sortEntries(entries)` | Newest-first (descending `timestampMs`) |

---

## Data Layer

### Room Database

- **Entity**: `WaterEntryEntity` — table `water_entries` (`id`, `volume_ml`, `timestamp_ms`)
- **DAO**: `WaterEntryDao` — `getAllEntries(): Flow`, `getEntriesInRange(startMs, endMs): Flow`, `getEntryById(id)`, `insertEntry(): Long`, `deleteEntryById(id)`
- **Version**: 1 — no migrations (first release)
- **Schema export**: `composeApp/schemas/`

### Preferences (multiplatform-settings)

`PreferencesDataStore` wraps `ObservableSettings` (backed by `NSUserDefaults` on iOS, `SharedPreferences` on Android) and exposes typed properties and `Flow`-based observers:

| Key | Type | Default |
|---|---|---|
| `daily_goal_ml` | Double | 2000.0 |
| `water_unit` | String | "ML" |
| `large_text` | Boolean | false |

---

## Dependency Injection

Koin 4.2.0. All modules are platform-agnostic except the `AppDatabase` binding.

```
startKoin {
    modules(
        appModule,       // app-wide singletons
        databaseModule,  // ObservableSettings, PreferencesDataStore, WaterEntryDao
        dataModule,      // WaterEntryRepository, SettingsRepository
        domainModule,    // (empty — WaterUseCases is a pure object)
        viewModelModule, // SplashVM, HomeVM, LogIntakeVM, HistoryVM, DetailVM, SettingsVM
        platformModule   // AppDatabase (Android or iOS)
    )
}
```

**Android** starts Koin in the `Application.onCreate()` with `androidContext()`.  
**iOS** starts Koin in `MainViewController()` via `initKoinIos()` before the Compose tree is created.  
`KoinContext {}` in `App.kt` makes the Koin instance available to `koinViewModel()` on both platforms.

---

## Navigation

Type-safe routes via `@Serializable` sealed interface:

```
Routes
├── Splash                        (start destination)
├── MainGraph                     (nested graph)
│   ├── Home
│   ├── LogIntake
│   ├── History
│   ├── Detail(entryId: Long)     (parameterised)
│   └── Settings
```

Transitions: 300 ms fade + horizontal slide (push right → left, pop left → right).

---

## Testing

All tests live in `commonTest` and run on both platforms.

**`WaterUseCasesTest`** — 17 test cases:

| Group | Cases |
|---|---|
| `calculateTodayTotal` | empty list, entries in range, entries outside range, boundary entries |
| `calculateProgress` | 0 goal, 0 total, 50%, 100%, >100% clamped to 1f |
| `validateVolume` | blank, non-numeric, zero, negative, valid ML, valid OZ, whitespace trimming |
| `sortEntries` | empty, single, multiple (newest first), already sorted |

Run tests:

```shell
./gradlew :composeApp:testDebugUnitTest          # Android JVM
./gradlew :composeApp:iosSimulatorArm64Test      # iOS simulator (if configured)
```

---

## Build & Run

**Prerequisites**: Android Studio with KMP plugin, Xcode 15+ (for iOS).

### Android

```shell
./gradlew :composeApp:assembleDebug
```

Install the resulting APK from `composeApp/build/outputs/apk/debug/`.

### iOS

```shell
./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64
```

Then open `iosApp/iosApp.xcodeproj` in Xcode and run on a simulator or device.  
Alternatively, use the **Run** configuration in Android Studio's fleet or the JetBrains Fleet IDE.

---

## Platform-Specific Notes

### iOS — BundledSQLiteDriver required

Unlike Android (which uses the system `android.database.sqlite` layer), iOS has no default SQLite driver for Room. `DatabaseBuilder.ios.kt` must call `.setDriver(BundledSQLiteDriver())` or Room will throw at build time, causing a cascading `InstanceCreationException` in Koin:

```kotlin
// DatabaseBuilder.ios.kt
fun getDatabaseBuilder(): RoomDatabase.Builder<AppDatabase> {
    val dbFilePath = NSHomeDirectory() + "/Documents/$DATABASE_NAME"
    return Room.databaseBuilder<AppDatabase>(name = dbFilePath)
        .setDriver(BundledSQLiteDriver())   // required — no default driver on iOS
}
```

### iOS — KoinContext in Compose tree

`koin-android` automatically exposes the Koin instance inside Compose on Android. On iOS, `koinViewModel()` needs `LocalKoinApplication` which is only available when the Compose tree is wrapped in `KoinContext {}` (in `App.kt`):

```kotlin
KoinContext {
    AppTheme { AppNavigationHost() }
}
```

### expect / actual — AppDatabaseConstructor

Room's `@ConstructedBy` annotation requires platform-specific `actual object AppDatabaseConstructor`. This is generated by KSP for each target; the `expect` declaration in commonMain uses `@Suppress("NO_ACTUAL_FOR_EXPECT")` to silence the IDE warning before KSP runs.

### kotlinx-datetime 0.7.1

In 0.7.1, `Instant` and `Clock` live in `kotlin.time` (stdlib), not `kotlinx.datetime`. Import accordingly:

```kotlin
import kotlin.time.Clock          // NOT kotlinx.datetime.Clock
import kotlin.time.Instant        // NOT kotlinx.datetime.Instant
```

`TimeZone`, `toLocalDateTime`, `atStartOfDayIn`, etc. remain in `kotlinx.datetime`.
