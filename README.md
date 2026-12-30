# JARVIS — Phase 1 Android foundation

JARVIS is a native Android foundation for a future personal assistant. This phase contains only a local Compose dashboard and its ViewModel test. AI, voice, network access, accounts, database, cloud services, and device actions are not implemented.

## What is included

The app uses Kotlin, Jetpack Compose, Material 3, MVVM, StateFlow, Kotlin DSL, a Gradle version catalog, and Android API 26 as the minimum supported version. The dashboard shows the foundation as initialized and labels every future module honestly.

The application does not request permissions and does not declare network access. The current visual identity is original and does not use Marvel or Iron Man artwork or voices.

## Build in GitHub Actions

The repository workflow at `.github/workflows/android.yml` runs on GitHub-hosted Ubuntu. It runs the JVM unit test, Android lint, and debug APK assembly, then uploads the APK as a workflow artifact. The local sandbox does not contain the Android SDK or Gradle, so a local Android build is not claimed.

Open the repository in a phone browser, select **Actions**, open the latest successful run, and download the `jarvis-debug-apk` artifact. Android may require you to allow installation from the browser or file manager that opens the APK.

A GitHub Release is created only for a pushed version tag. Stable repeat-install signing requires the repository secret configuration described in the workflow. No signing key is committed to this repository.

## Local development

A computer with Android Studio or the Android SDK, JDK 17, and internet access is required for local development. From the repository root:

```bash
./gradlew testDebugUnitTest
./gradlew lintDebug
./gradlew assembleDebug
```

These commands are documented but have not run in the current sandbox because the Android SDK and Gradle are unavailable there.

## Phase 1 boundary

This phase deliberately excludes backend code, cloud resources, authentication, AI providers, voice capture, text-to-speech, wake-word detection, network access, persistent storage, background work, and device control. Those features require separate approved phases.
