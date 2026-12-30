# JARVIS technical research

**Milestone:** M00 — research and architecture
**Research date:** 30 December 2026
**Status:** Researched and designed. No product code, cloud resource, provider session, build, deployment, or device test has been performed.

## Executive decisions

1. **Voice provider for M02:** start with **OpenAI Realtime** behind a backend-issued, short-lived client credential. Prefer WebRTC for the media path where the Android and desktop client libraries support it. Keep a WebSocket server path for controlled server-side tests and fallback cases.
2. **Cloud baseline:** start with **Google Cloud Run + Cloud SQL for PostgreSQL + Secret Manager + Identity Platform or an external OIDC provider**. Use a modular monolith. Do not provision it during M00.
3. **Backend:** use **TypeScript on Node.js**, with a small HTTP framework, explicit schema validation, generated OpenAPI, and a WebSocket/event adapter. Keep provider adapters behind an interface so Gemini Live can be tested later without rewriting client contracts.
4. **Client strategy:** use **native UIs**: Jetpack Compose on Android, WinUI 3/Windows App SDK on Windows, and SwiftUI/AppKit on macOS. Share contracts, protocol models, and carefully selected pure Kotlin logic later. Do not make cross-platform UI code a requirement.
5. **First release boundary:** user-initiated push-to-talk or explicit voice-session start. No always-listening, covert capture, background microphone, unrestricted OS control, or raw-audio retention by default.

## Environment and repository findings

The current sandbox is an ARM64 Linux host with 6 CPUs, 7.8 GiB RAM, about 39 GiB free disk, Java 21, Python 3.12, Node.js 22, and Git. Gradle, Kotlin compiler, Android SDK, ADB, Docker, emulator, and connected Android devices are not installed or available. Windows and macOS build environments are not available in this sandbox and have not been tested.

GitHub CLI is installed and authenticated as the user's account, but the account currently has no repositories. No JARVIS repository or working tree was found. The four attached prompt files were read and left unchanged. No GitHub repository was created, no push was attempted, and no paid resource was enabled.

This means native Android code can be authored later, but M01 cannot honestly claim a local Android build or device launch until Gradle and the Android SDK are installed in a suitable build runner. GitHub Actions is a viable future verification path, subject to repository creation and explicit approval.

## Voice provider comparison

| Dimension | OpenAI Realtime | Gemini Live |
|---|---|---|
| Speech-to-speech | Direct audio-in/audio-out realtime model with conversation state | Direct audio-in/audio-out Live models, including Live Interactions and WebSocket APIs |
| Client transport | Official guide documents WebRTC for browser clients and WebSocket for server-side Python; GA flow uses ephemeral client secrets | Live Interactions supports WebRTC and WebSocket; legacy/other Live API surfaces use stateful WebSocket |
| Client credential model | Backend creates a short-lived client secret; standard API key stays server-side | Backend mints short-lived interaction auth tokens or ephemeral tokens; server-to-server can use an API key |
| Tools | Realtime agents can call tools; OpenAI documents server-side controls and guardrails | Live API documents asynchronous function calls and Google Search grounding |
| Interruption and turn-taking | Realtime guide explicitly targets barge-in, low first-audio latency, natural turn-taking, and interruption handling | Gemini Live documents full-duplex audio, smooth barge-in for Duplex, VAD/streaming behavior through the Live APIs |
| Audio details | Use the current GA session/event references and test the exact mobile SDK path in M02; do not copy beta event names | Live Interactions documents Opus RTP or 16 kHz PCM input and 24 kHz PCM output; BidiGenerateContent documents 16 kHz PCM input and 24 kHz PCM output |
| Security/privacy issue to resolve before production | Confirm current data controls, retention, regional processing, and mobile-client support for the selected model/account | Free-tier requests are marked as used to improve products on the current pricing page; paid tier is marked otherwise. Confirm account and region terms before use |
| Pricing evidence | Current official price page lists gpt-realtime-2.1 audio at $32/1M input tokens and $64/1M output tokens; mini at $10/$20. Billing is token-based | Current official price page lists Gemini Live 1 at $0.005/min input audio and $0.018/min output audio on paid tier, plus text/thinking charges; Duplex is $0.09/min audio |
| Main risk | Exact mobile WebRTC integration, audio session behavior, and current model/SDK compatibility must be proven in M02 | API surface and model naming are changing; free-tier data-use terms and session limits require explicit account-level verification |

**Recommendation:** OpenAI Realtime is the initial adapter because its current guide gives a clear ephemeral-credential flow, explicit interruption goals, and server-side tool-control guidance. Gemini Live remains the first alternative adapter because its current documentation gives unusually clear WebRTC/PCM details and per-minute price examples. The contract must not expose either provider's event schema to the clients.

### Cost scenarios

These are planning estimates, not a quote and not a billing authorization.

* Gemini Live 1 at 300 paid-tier minutes per month, with one minute of input and one minute of output audio per session minute, is approximately **$6.90** for audio meters before text/thinking, search, hosting, and database charges: `300 × ($0.005 + $0.018)`.
* OpenAI Realtime 2.1 is billed by tokens. The official page lists **$32/1M input audio tokens and $64/1M output audio tokens**. A reliable monthly estimate needs measured audio token counts from a real M02 session because input/output speaking ratios and context replay affect usage. Do not budget from a guessed token-per-minute conversion.
* Cloud Run has a documented free tier and pay-per-use pricing, but an open WebSocket keeps an instance active and is billed as instance-based usage. Cloud SQL, Identity Platform, egress, logs, and provider usage are separate cost centers.

Before enabling any paid provider or cloud account, M02 must add a usage estimator, hard session duration, per-user quotas, spend alerts, and a written approval gate.

## Cloud comparison

| Dimension | Google Cloud | Microsoft Azure | AWS |
|---|---|---|---|
| Stateless compute | Cloud Run is container-based, autoscaling, pay-per-use, and supports WebSockets | Azure Container Apps provides managed container hosting, scaling, and managed identity | ECS/Fargate provides managed container execution with more explicit AWS networking/IAM setup |
| Database | Cloud SQL for PostgreSQL is managed; pricing depends on storage, CPU, and configuration | Azure Database for PostgreSQL Flexible Server is managed with Burstable, General Purpose, and Memory Optimized tiers | Amazon RDS for PostgreSQL is managed and integrates with AWS security services |
| Secrets | Secret Manager; Cloud Run service identity needs Secret Manager Secret Accessor | Key Vault with managed identity and RBAC | Secrets Manager injected through ECS task execution role; rotation requires new task deployment to refresh environment variables |
| Auth | Identity Platform or external OIDC; document exact provider and region before implementation | Microsoft Entra External ID is the natural customer identity option | Amazon Cognito is the natural customer identity option |
| Realtime fit | Cloud Run supports WebSockets, but request timeouts, reconnects, multi-instance synchronization, and open-connection billing must be designed | Container Apps is plausible; validate WebSocket behavior, region availability, and identity flow in a spike | Fargate is plausible; networking and operational surface are larger for this project stage |
| Cost/control fit | Lowest initial operations burden for a small modular monolith; free-tier details are explicit | Good if Windows/Microsoft identity becomes a dominant requirement | Strong breadth and mature primitives, but more services and configuration than M00 needs |
| Decision | **Selected baseline** | Keep as a documented alternative | Keep as a documented alternative |

The baseline is intentionally portable: HTTP/OpenAPI, WebSocket events, PostgreSQL, OIDC, and an adapter-based provider layer avoid hard-coding business logic to one cloud.

## Client architecture comparison

| Strategy | Strengths | Costs and risks | Decision |
|---|---|---|---|
| Kotlin Multiplatform plus Compose Multiplatform UI | Shares Kotlin code and can share UI; current Kotlin documentation lists Android, iOS, and JVM desktop as stable | Native audio, microphone permissions, windowing, notifications, packaging, and OS integrations still need platform code; common UI can hide platform differences | Use selectively for protocol models, validation, and pure domain logic. Do not require shared UI |
| Three native clients | Best fit for Android lifecycle/audio rules, WinUI/Windows packaging, and SwiftUI/AppKit/macOS audio/window behavior; each can be tested on its own OS | More UI code and separate CI/build environments | **Selected** |
| Shared Kotlin core with native UIs | Reuses deterministic protocol/domain code while retaining native platform control | Kotlin/Native and interop build complexity; careful API design needed | **Preferred later**, after contracts stabilize |

Official platform evidence supports this split. Android recommends Compose, screen-level ViewModels, UDF, lifecycle-aware StateFlow collection, and no Activity/Context references in ViewModels. Windows App SDK is Microsoft's recommended platform for new Windows desktop applications and supports WinUI 3. SwiftUI provides native macOS UI and can integrate with AppKit. Apple's AVAudioEngine provides real-time audio-node graphs on macOS.

## WebRTC versus WebSocket

Use WebRTC for the client media path when the provider supports it. It is designed for interactive media, supports platform audio stacks, and avoids making the application backend a raw-audio relay. The backend still authorizes the session, creates the short-lived provider credential, supplies the session policy, and receives server-side events needed for audit and tool control.

Use WebSocket for provider/server adapters, deterministic integration tests, text/event contracts, and providers or client environments where WebRTC support is incomplete. A WebSocket implementation must define PCM format, frame size, buffering, backpressure, reconnect, session expiry, cancellation, and duplicate-event behavior.

Every voice session must follow this state machine:

```text
idle -> permission_check -> authorized -> provider_session_created
     -> connecting -> active <-> interrupted
     -> ending -> closed

Any state may transition to failed, then cleanup -> idle.
```

The Android implementation must request `RECORD_AUDIO` only after the user starts the voice action, explain why, handle denial, and show an obvious active-capture indicator. Android's current microphone foreground-service guidance requires the microphone service type and permission, and restricts background starts because the permission is while-in-use. The first voice release therefore remains user-initiated and foreground-only.

## Proposed system architecture

```text
clients/android       Jetpack Compose + ViewModel + native audio adapter
clients/windows       WinUI 3 + native audio adapter
clients/macos         SwiftUI/AppKit + AVAudioEngine adapter
        |
        | HTTPS OpenAPI + authenticated event/WebSocket contract
        v
backend (TypeScript modular monolith)
  identity/session boundary
  conversation service
  voice-session service
  provider adapters (OpenAI, Gemini)
  tool registry and policy engine
  memory approval service
  audit and quota service
        |
        +--> PostgreSQL (accounts, devices, conversations, approved memory, audit metadata)
        +--> Secret Manager (provider keys, signing secrets)
        +--> provider realtime session (short-lived client credential or server connection)
```

The backend owns authorization, quotas, provider credentials, tool policy, memory writes, audit records, and contract translation. Clients own microphone/speaker permission, audio focus, echo cancellation, local UI state, and user confirmation screens. Raw audio is not stored by default. Conversation text, provider IDs, tool requests, and audit metadata have explicit retention and deletion policies.

## Initial contract boundaries

M01 should define versioned contracts before provider integration:

* `POST /v1/sessions` creates an authenticated application session.
* `POST /v1/voice/sessions` authorizes a user-initiated voice session and returns a short-lived provider connection credential plus expiry and allowed capabilities.
* `POST /v1/voice/sessions/{id}/cancel` requests cancellation and is idempotent.
* `GET /v1/conversations/{id}` reads authorized conversation history.
* `GET /health` returns service status and version without secrets.
* Client events include `session.ready`, `audio.started`, `transcript.delta`, `assistant.audio.delta`, `tool.requested`, `tool.completed`, `interruption`, `session.expiring`, `session.closed`, and `error`.

Provider-specific events stay inside adapters. Every event has a session ID, monotonic sequence number, timestamp, and schema version. Duplicate events are safely ignored by `(session_id, sequence)`.

## Security baseline

Use NIST SSDF as the SDLC baseline and OWASP's 2026 Agentic Applications risks for agent-specific controls. The first controls are:

* server-only provider keys and secret-manager access through workload identity;
* OIDC access tokens with audience, issuer, expiry, and device/session checks;
* TLS, strict input schemas, rate limits, quotas, and correlation IDs;
* tool allowlists with per-tool authorization, timeout, idempotency key, and audit record;
* separate conversation context from user-approved memory;
* external content marked untrusted and never treated as tool instructions;
* confirmation before sensitive or irreversible actions;
* no arbitrary shell, unrestricted filesystem, or unrestricted Android accessibility control;
* log redaction, deletion/export workflows, device revocation, and session expiry;
* dependency pinning, lockfiles, SBOM planning, CI tests, static analysis, and secret scanning.

The relevant OWASP agentic risks include goal hijack, tool misuse, identity/privilege abuse, supply-chain vulnerabilities, unexpected code execution, memory/context poisoning, insecure inter-agent communication, cascading failures, human-agent trust exploitation, and rogue agents. These map directly to the JARVIS tool, memory, and self-improvement boundaries.

## Milestone roadmap and gates

* **M00:** this research, ADRs, environment report, threat baseline, contract outline, cost model, and approval gate. Status: researched/designed.
* **M01:** native Android foundation, contracts, backend health endpoint, secure configuration, logs, tests, and CI. Gate: actual Android and backend build/test evidence; no provider secret in app.
* **M02:** real authenticated voice session, real audio in/out, interruption, expiry, cleanup, and measured cost. Gate: real device or supported emulator plus provider session; mocks do not pass.
* **M03:** Windows and macOS clients built and tested separately on those operating systems. This sandbox cannot claim those tests.
* **M04:** history, approved memory, synchronization, deletion, export, and device management.
* **M05:** controlled tools with authorization, confirmation, verified execution, and audit.
* **M06–M08:** OS integrations, deployment/recovery, and advanced capabilities only after earlier gates pass.

## Source register

All sources below were accessed or checked on 30 December 2026. They are primary documentation unless marked otherwise.

1. OpenAI, *Getting started with the Realtime API*: https://platform.openai.com/docs/guides/realtime
2. OpenAI, *API pricing*: https://developers.openai.com/api/docs/pricing
3. Google, *Gemini Live API*: https://ai.google.dev/gemini-api/docs/live-api
4. Google, *Gemini API pricing*: https://ai.google.dev/gemini-api/docs/pricing
5. Google Cloud, *Using WebSockets with Cloud Run*: https://docs.cloud.google.com/run/docs/triggering/websockets
6. Google Cloud, *Cloud Run pricing*: https://cloud.google.com/run/pricing
7. Kotlin, *Stability of supported platforms*: https://kotlinlang.org/docs/multiplatform/supported-platforms.html
8. Android Developers, *Recommendations for Android architecture*: https://developer.android.com/topic/architecture/recommendations
9. Android Developers, *Foreground service types*: https://developer.android.com/develop/background-work/services/fgs/service-types
10. Android Developers, *Request runtime permissions*: https://developer.android.com/training/permissions/requesting
11. Microsoft Learn, *Windows App SDK*: https://learn.microsoft.com/en-us/windows/apps/windows-app-sdk/
12. Apple Developer, *SwiftUI*: https://developer.apple.com/documentation/swiftui
13. Apple Developer, *AVAudioEngine*: https://developer.apple.com/documentation/avfaudio/avaudioengine
14. NIST, *SP 800-218 SSDF 1.1*: https://csrc.nist.gov/pubs/sp/800/218/final
15. OWASP GenAI Security Project, *Top 10 for Agentic Applications 2026*: https://genai.owasp.org/top-10-for-agentic-applications-2026/
16. Microsoft Learn, *Managed identities in Azure Container Apps*: https://learn.microsoft.com/en-us/azure/container-apps/managed-identity
17. AWS, *Pass Secrets Manager secrets through Amazon ECS*: https://docs.aws.amazon.com/AmazonECS/latest/developerguide/secrets-envvar-secrets-manager.html

Prices, model names, API surfaces, regions, quotas, and terms can change. M02 must recheck the selected provider and cloud pages before any paid setup.
