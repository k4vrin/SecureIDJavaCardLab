# SecureID JavaCard Lab

Simulator-first JavaCard learning lab for APDU command design, smart-card personalization, PIN/access control, secure messaging concepts, and optional GlobalPlatform real-card deployment.

SecureID JavaCard Lab is a simulator-first learning project for JavaCard applet development, APDU command design, card personalization, PIN/access control, secure messaging concepts, and optional real-card deployment.

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE).

The project is based on the workflow proven by [`ph4r05/javacard-gradle-template`](https://github.com/ph4r05/javacard-gradle-template), but the repository is structured as a larger lab instead of a single applet module.

## Project Shape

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

## Modules

- `secureid-card-applet`: JavaCard applet source. Keep this code constrained and JavaCard-friendly.
- `card-simulator`: jCardSim-based APDU regression tests. This is the main development feedback loop.
- `apdu-client-java`: host-side APDU CLI for simulator and optional real-card use.
- `mock-hsm-key-service`: test-only key derivation and record-integrity helper.
- `personalization-tool-python`: batch personalization CLI for CSV/JSON sample records.
- `docs`: APDU specs, lifecycle rules, status words, security notes, and roadmap.
- `samples`: fake cardholder records for learning and tests.
- `scripts`: repeatable local helper commands.

## Local Prerequisites

- JDK `25` for the Phase 0 scaffold.
- Python `3.11+`.
- Network access for the first `./gradlew` run so the Gradle wrapper can download Gradle.

Later JavaCard phases will add:

- JavaCard SDK.
- jCardSim dependency.
- CAP conversion task.
- Optional GlobalPlatformPro for physical cards.

## First Commands

List Gradle projects:

```bash
./gradlew projects
```

Run all current checks:

```bash
./gradlew check
```

Run Java module tests:

```bash
./gradlew test
```

Compile Python personalization sources:

```bash
./gradlew checkPython
```

Run scaffold CLIs:

```bash
./gradlew :apdu-client-java:run
./gradlew :mock-hsm-key-service:run
```

## JavaCard Learning Notes

JavaCard applets are not normal Java server applications. When implementing applet code:

- avoid Java collections in APDU handlers
- avoid streams and reflection
- avoid dynamic allocation during command processing
- avoid string-heavy parsing on card
- use fixed-size byte arrays and explicit offsets
- return exact status words for every failure path

Host-side tools can be more expressive. The Java CLI and Python personalizer can parse JSON, print traces, generate reports, and explain errors. The applet should stay small and deterministic.

## Template Adaptation

The referenced JavaCard template uses:

- Gradle
- JavaCard CAP build task
- jCardSim tests
- optional physical-card hooks

This repo keeps that direction but defers CAP generation until the minimal applet and simulator tests exist. That keeps Phase 0 easy to run while you are still learning the project structure.

## Safety Rules

- Use only mock identity data.
- Use only test keys.
- Do not store production secrets.
- Do not claim GlobalPlatform SCP compliance unless that protocol is actually implemented and tested.
- Treat secure messaging here as educational unless explicitly documented otherwise.
