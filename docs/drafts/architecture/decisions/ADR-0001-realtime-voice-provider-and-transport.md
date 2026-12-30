# ADR-0001: Realtime voice provider and transport

- **Date:** 2026-12-30
- **Status:** Proposed; requires approval before M02
- **Decision:** Implement a provider-neutral voice-session contract. Use OpenAI Realtime as the first production adapter. Use client-to-provider WebRTC where the selected mobile/desktop integration supports it. Keep WebSocket support for server-side adapters, deterministic tests, and fallback paths. Keep Gemini Live as the first alternate adapter.

## Context

JARVIS needs genuine bidirectional speech-to-speech, interruption, short-lived client credentials, tools, and cross-device continuity. Permanent provider keys must remain server-side. Client event schemas must not couple the Android, Windows, or macOS apps to a provider.

## Evidence

OpenAI's current Realtime guide documents a backend-issued ephemeral client secret, WebRTC client connection, WebSocket server connection, audio turn handling, tools, interruptions, and GA event changes. Google's current Live API documents WebRTC and WebSocket surfaces, interaction-scoped short-lived tokens, PCM/Opus formats, full-duplex audio, transcripts, and asynchronous function calls.

## Consequences

The backend must translate provider events into versioned JARVIS events. M02 must verify the exact Android audio and WebRTC path with a real provider session. The service must implement expiry, cancellation, reconnect, event deduplication, cleanup, quota enforcement, and no-raw-audio retention by default. Provider prices and terms must be rechecked before billing is enabled.

## Rejected alternatives

- Direct permanent API keys in apps: rejected because APKs and desktop binaries cannot protect permanent provider secrets.
- Backend raw-audio proxy as the default: rejected because it adds latency, bandwidth, and an unnecessary raw-audio trust boundary.
- Gemini-only architecture: rejected because it would make a changing provider/API surface a hard dependency; Gemini remains an adapter and fallback candidate.
