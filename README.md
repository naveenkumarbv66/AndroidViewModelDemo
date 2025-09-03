# ViewModel Demo (Compose + Fragments)

This app demonstrates:
- ViewModel and AndroidViewModel lifecycles
- LiveData with Compose (observeAsState)
- Kotlin StateFlow in AndroidViewModel and collection from Fragments
- Activity hosting Compose UI with a Fragment container
- Navigation to two fragments and sharing/isolating ViewModels

## Tech stack
- Kotlin, AndroidX
- Jetpack Compose Material 3
- ViewModel, LiveData
- Kotlin Coroutines + StateFlow
- Fragment KTX

## Features
- TestViewModel (Activity-scoped in MainActivity):
  - Exposes LiveData<Int> counter
  - increment() to update counter
- TestAndroidViewModel (Activity-scoped in MainActivity):
  - Exposes countFlow: StateFlow<Int> and messageFlow: StateFlow<String>
  - incrementCount() and updateMessage(newMessage)
- SampleFragment (uses Activity-scoped ViewModels via activityViewModels()):
  - Shows TestViewModel counter and button to increment
  - Displays TestAndroidViewModel countFlow and messageFlow
- SecondFragment (fragment-scoped ViewModels via viewModels()):
  - Own TestViewModel instance with independent counter
- MainActivity (FragmentActivity):
  - Compose UI displaying counters and flows
  - Buttons to open Sample and Second fragments
  - Dedicated fragment container hosted via AndroidView

## Project structure
- app/src/main/java/com/naveen/viewmodeldemo/MainActivity.kt
- app/src/main/java/com/naveen/viewmodeldemo/SampleFragment.kt
- app/src/main/java/com/naveen/viewmodeldemo/SecondFragment.kt
- app/src/main/java/com/naveen/viewmodeldemo/viewmodel/TestViewModel.kt
- app/src/main/java/com/naveen/viewmodeldemo/viewmodel/TestAndroidViewModel.kt

## How to run
1. Open the project in Android Studio (Giraffe+ or newer).
2. Sync Gradle and ensure dependencies resolve.
3. Build and run on a device or emulator (minSdk 24).

## Using the app
- Activity shows:
  - ViewModel names, Counter from TestViewModel
  - VM2 Count and Message from TestAndroidViewModel
  - Buttons to increment both counters and edit the VM2 message
- Tap “Open Fragment” to show SampleFragment (shares Activity ViewModels).
- Tap “Open Second Fragment” to show SecondFragment (fragment-scoped ViewModels).

## Notes
- MainActivity uses a dedicated container (R.id.fragment_container) so fragments do not replace the whole Compose content.
- SampleFragment collects StateFlows with repeatOnLifecycle for lifecycle-aware updates.

