# ADR-0004: Backend shape and contracts

- **Date:** 2026-12-30
- **Status:** Proposed; implementation begins only after approval
- **Decision:** Use a TypeScript/Node.js modular monolith with explicit modules for identity, sessions, conversations, voice, tools, memory, audit, and quotas. Publish HTTP contracts through OpenAPI and realtime events through a versioned event schema. Use runtime validation at every boundary and generated client types where useful.

## Context

The backend must remain independently testable from all clients and must translate provider-specific events. It needs realtime I/O, authentication, idempotency, and tool authorization without prematurely splitting into microservices.

## Framework comparison

FastAPI/Python offers strong typing through Pydantic, clear OpenAPI support, and a productive AI ecosystem. TypeScript/Node.js offers a single type system across transport schemas and realtime event code, broad WebSocket support, and a natural fit for provider SDKs. The first backend selects TypeScript/Node.js because contract types and streaming event handling are central, while keeping business modules independent of the web framework.

## Consequences

The project needs strict TypeScript settings, schema validation, lockfiles, structured logs, correlation IDs, timeouts, health checks, migrations, and unit/API/contract tests. Python remains acceptable for isolated offline research or evaluation workers later; it is not the M01 request-serving backend.

## Rejected alternatives

- Microservices from the start: rejected because deployment and distributed failure modes would arrive before the domain boundaries are proven.
- Provider SDK types as public API: rejected because clients would become coupled to provider changes.
- Unvalidated JSON passthrough: rejected because model-generated tool requests and external content are untrusted.
