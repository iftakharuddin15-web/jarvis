# JARVIS status

**Updated:** 30 December 2026
**Milestone:** M00

## Completed

- Read the current master brief and four attached JARVIS notes.
- Inspected the sandbox environment and repository state.
- Verified Java 21, Python 3.12, Node.js 22, Git, and authenticated GitHub CLI availability.
- Verified that no JARVIS repository, Android SDK, Gradle, Kotlin compiler, ADB, emulator, Docker daemon, Windows environment, or macOS environment is available in this sandbox.
- Researched official OpenAI Realtime, Gemini Live, Google Cloud, Android, Kotlin Multiplatform, Windows App SDK, Apple, NIST, OWASP, Azure, and AWS documentation.
- Created the M00 research report and four proposed ADRs.

## Not done

- No Android project created.
- No backend created.
- No cloud resource or billing account changed.
- No GitHub repository created or pushed.
- No build, unit test, lint, emulator test, device test, provider session, deployment, or desktop test run.
- No API key or password written to the project.

## Approval gate

Before M01, the user must approve the proposed architecture and decide whether to create/connect a private GitHub repository. M01 should then add only the foundation: repository structure, Android app, contracts, backend health endpoint, secure configuration, tests, and CI. It must not add provider integration, voice, database persistence, or broad permissions.

## Known limitations

The sandbox can author files and run Node/Python tooling, but it cannot currently verify native Android compilation or launch an Android app. Windows and macOS verification must occur on those operating systems or an approved CI/build service. Any cloud or provider test may incur charges and requires explicit approval.
