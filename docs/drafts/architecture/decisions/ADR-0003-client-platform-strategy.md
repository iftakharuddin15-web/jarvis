# ADR-0003: Native clients with selective shared logic

- **Date:** 2026-12-30
- **Status:** Proposed
- **Decision:** Build Android with Kotlin and Jetpack Compose, Windows with WinUI 3/Windows App SDK, and macOS with SwiftUI/AppKit. Share versioned contracts, serialization models, and pure deterministic domain logic where it reduces duplication. Do not make shared UI or shared audio code a prerequisite.

## Context

The product needs platform-specific microphone permissions, audio focus and echo cancellation, Bluetooth routing, background restrictions, windowing, packaging, notifications, and native OS actions. These concerns differ materially across Android, Windows, and macOS.

## Evidence

Android's official architecture guidance recommends Compose, UDF, screen-level ViewModels, lifecycle-aware StateFlow collection, and keeping Activity/Context references out of ViewModels. Kotlin Multiplatform lists Android, iOS, and JVM desktop as stable for core code sharing, while Compose Multiplatform lists Android, iOS, and JVM desktop as stable UI targets. Windows App SDK is Microsoft's recommended platform for new Windows desktop applications. SwiftUI and AVAudioEngine provide native macOS UI and realtime audio primitives.

## Consequences

There will be more UI code, but each client can follow its platform's lifecycle and permission rules. Contracts must remain provider-neutral and tested independently. Shared Kotlin code should start only after M01 contracts stabilize; native clients still own audio adapters and permission UX.

## Rejected alternatives

- One web app or WebView: rejected because the project requires genuine native Android and later native desktop behavior.
- Fully shared Compose UI: rejected as the default because platform-specific audio, windowing, and packaging risks would be hidden rather than removed.
- Separate duplicated protocol implementations: rejected because event versioning and authorization behavior must remain consistent.
