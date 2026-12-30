# ADR-0002: Cloud baseline

- **Date:** 2026-12-30
- **Status:** Proposed; no cloud resources created
- **Decision:** Target Google Cloud Run for the stateless modular-monolith backend, Cloud SQL for PostgreSQL for durable application data, Secret Manager for provider keys and signing secrets, and an OIDC-compatible identity service. Keep contracts and persistence portable enough to move to Azure Container Apps or AWS ECS/Fargate later.

## Context

The project starts with one developer and a phone-only user workflow. The first cloud needs are authenticated HTTP, short-lived provider-session creation, event/WebSocket support, relational data, secrets, logs, and scale-to-zero economics. The system should avoid premature microservices.

## Evidence

Cloud Run is pay-per-use, has a documented free tier, and supports WebSockets. Its official WebSocket guidance requires request-timeout handling, client reconnects, external state synchronization across instances, and awareness that open WebSockets keep an instance active and billable. Cloud Run service identities can access Secret Manager with least-privilege IAM. Cloud SQL provides managed PostgreSQL. Azure Container Apps and AWS ECS/Fargate have viable managed identity/task-role secret patterns but create more provider-specific operational surface for this first milestone.

## Consequences

The backend must be stateless between requests and store shared state in PostgreSQL or a later explicitly justified messaging layer. WebSocket sessions must have a bounded lifetime, reconnect protocol, and cancellation cleanup. Cloud deployment is not part of M00 or M01 and requires explicit approval before any billing or account changes.

## Rejected alternatives

- Kubernetes: rejected for initial deployment because its operational surface is disproportionate to the current scale.
- A cloud-specific database API: rejected because PostgreSQL and SQL migrations are easier to test and migrate.
- Self-hosted VM as the default: rejected because patching, backups, failover, and monitoring would become the early project's burden.
