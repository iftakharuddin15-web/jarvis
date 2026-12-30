# JARVIS Phase 1 security

## Current security boundary

The Phase 1 app is offline and does not request Android permissions. The manifest contains no microphone, contacts, location, SMS, call, notification, Bluetooth, accessibility, or network permissions. It has no API keys, passwords, tokens, backend URL, database, cloud resource, or provider SDK.

The dashboard labels security as `Documented only`. It does not claim that advanced security controls are implemented.

## Rules for later phases

A future feature may request a permission only when the feature is implemented and the user starts the relevant action. The app must explain the reason, handle denial without crashing, and continue with an appropriate reduced experience. Microphone access must be user-visible and foreground-only at first.

Provider credentials must remain on a backend. No permanent AI key may be placed in source code, an APK, a GitHub Action artifact, or a desktop client. Future model-generated actions must pass an allowlist, schema validation, authorization, user confirmation for sensitive actions, bounded timeouts, idempotency checks, and verified-result reporting.

Text retrieved from websites, files, or messages will be treated as untrusted information. It will not override application policy or authorize a device action. Future memory must be user-approved, inspectable, correctable, exportable, and deletable.

## CI and signing

No signing key is committed. The workflow can use GitHub Actions secrets for a stable release signing key after the private repository and its secret permissions are configured. Debug artifacts produced before that configuration are not claimed to satisfy repeat-install signing.

## Phase 1 threats and mitigations

The main Phase 1 risks are accidental secret inclusion, unintended permission expansion, misleading status claims, and dependency supply-chain changes. Mitigations are a permission-free manifest, truthful static statuses, version pinning through the catalog and lockable wrapper, no credentials in source, and CI checks for tests and lint.
