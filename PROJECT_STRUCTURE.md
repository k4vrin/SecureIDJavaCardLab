# Project Structure

This repository is organized as a simulator-first JavaCard lab with supporting host tools, documentation, sample data, and repeatable scripts.

```text
.
├── secureid-card-applet
├── card-simulator
├── apdu-client-java
├── mock-hsm-key-service
├── personalization-tool-python
├── samples
├── scripts
└── docs
```

## Top-Level Components

### `secureid-card-applet`
JavaCard applet source and tests. This module should stay small, deterministic, and JavaCard-friendly.

### `card-simulator`
Simulator-based APDU regression tests and local development feedback loop.

### `apdu-client-java`
Java host-side CLI for sending APDUs, exercising commands, and validating simulator behavior.

### `mock-hsm-key-service`
Test-only service for key-derivation and record-integrity workflows used during personalization and testing.

### `personalization-tool-python`
Python CLI for batch personalization flows, sample record ingestion, and issuance automation.

### `samples`
Mock cardholder data in CSV and JSON formats for local testing and learning.

### `scripts`
Repeatable local helper commands and workflow notes.

### `docs`
Project documentation, including architecture notes, APDU references, roadmap items, and testing guidance.

## Supporting Files

- `README.md`: high-level project overview and starting points.
- `build.gradle.kts`: root Gradle configuration for the multi-module workspace.
- `settings.gradle.kts`: module inclusion for the Gradle build.
- `gradle/`: Gradle wrapper files and version pinning.
- `gradlew` / `gradlew.bat`: wrapper entrypoints for Linux/macOS and Windows.
- `skills-lock.json`: pinned skill metadata used by the Codex workspace.
- `LICENSE`: project license.

## Navigation Notes

- Start with `README.md` for the current workflow and module summary.
- Use `docs/Project.md` for the deeper product and architecture intent.
- Keep applet logic isolated from host tooling so simulator and CLI code stay easier to test.
