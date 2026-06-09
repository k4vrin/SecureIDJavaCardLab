# SecureID JavaCard Lab Roadmap

This roadmap breaks the JavaCard applet, simulator, APDU client, personalization tooling, mock HSM, and documentation work into practical development phases. Each phase should leave the project in a working, reviewable state with clear acceptance criteria.

Use the checkboxes as the implementation tracker. Keep each task atomic enough that it can be implemented, tested, and committed independently.

## Current Project Structure

Update this section after each implementation step that adds, removes, renames, or moves files.

```text
.
├── README.md
├── PROJECT_STRUCTURE.md
├── build.gradle.kts
├── gradle.properties
├── gradle
│   └── wrapper
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
├── apdu-client-java
│   └── src
├── card-simulator
│   └── src
├── docs
│   ├── Project.md
│   ├── Roadmap.md
│   ├── adr
│   ├── apdu
│   └── testing
├── mock-hsm-key-service
│   └── src
├── personalization-tool-python
│   ├── pyproject.toml
│   ├── secureid_personalizer
│   └── tests
├── samples
├── scripts
└── secureid-card-applet
    └── src
```

## Chosen Stack

- JavaCard applet:
    - JavaCard Classic API.
    - JavaCard SDK `3.0.5` or `3.2.0`, depending on local SDK availability.
    - CAP generation through `ant-javacard` or a Gradle JavaCard plugin after the baseline simulator flow is stable.
- Build system:
    - Gradle multi-project build with Kotlin DSL.
    - Java toolchain pinned in `gradle.properties`.
- Simulator:
    - jCardSim for APDU-level applet tests.
- Java host client:
    - Java CLI using `javax.smartcardio` for real-card APDU exchange.
    - Simulator adapter for local regression flows.
- Python personalization tooling:
    - Python CLI with `pyproject.toml`.
    - `pytest` for validation and batch-flow tests.
- Real-card tooling:
    - GlobalPlatformPro for optional install, delete, list, and APDU execution on compatible JavaCard cards.
- Documentation:
    - Markdown APDU specification, lifecycle rules, status words, file model, personalization flow, secure messaging notes, and troubleshooting runbook.

## Phase 0: Project Foundation

Goal: Create a reproducible multi-module project scaffold before applet behavior is implemented.

### Steps

- [x] Add root `.gitignore`.
- [x] Add root `README.md`.
- [x] Add root `settings.gradle.kts`.
- [x] Add root `build.gradle.kts`.
- [x] Add root `gradle.properties`.
- [x] Add Gradle wrapper.
- [x] Pin the Java toolchain version in Gradle.
- [x] Create `secureid-card-applet` module.
- [x] Create `card-simulator` module.
- [x] Create `apdu-client-java` module.
- [x] Create `mock-hsm-key-service` module.
- [x] Create `personalization-tool-python` folder.
- [x] Create `scripts` folder.
- [x] Create `samples` folder.
- [x] Create `docs/adr` folder.
- [x] Create `docs/apdu` folder.
- [x] Create `docs/testing` folder.
- [x] Add ADR for selected stack and dependency strategy.
- [x] Add root development command list to `README.md`.
- [x] Add a root command to run all Java tests.
- [x] Add a root command to run Python tests.
- [x] Add placeholder package structure for `secureid-card-applet`.
- [x] Add placeholder package structure for `card-simulator`.
- [x] Add placeholder package structure for `apdu-client-java`.
- [x] Add placeholder package structure for `mock-hsm-key-service`.
- [x] Add Python package skeleton for `personalization-tool-python`.
- [x] Add sample cardholder JSON file.
- [x] Add sample cardholder CSV file.

### Acceptance Criteria

- [x] `./gradlew projects` succeeds.
- [x] `./gradlew test` succeeds with placeholder tests.
- [x] Python package metadata validates locally.
- [x] Project structure is documented in this roadmap.
- [x] Root `README.md` explains local prerequisites and first commands.

## Phase 1: APDU Contract Baseline

Goal: Define the command contract before implementing card logic so the applet, simulator tests, Java client, and documentation share one protocol.

### Steps

- [ ] Write `docs/apdu/APDU-Spec.md` with the protocol overview, command list, and document conventions.
- [ ] Write `docs/apdu/Status-Words.md` with the complete status word catalog and one-line meanings.
- [ ] Write `docs/apdu/Command-Map.md` that maps each command name to its `CLA`, `INS`, `P1`, and `P2` values.
- [ ] Define the SecureID application AID and record it in the APDU spec.
- [ ] Define the proprietary `CLA` value and note whether any standard `CLA` values are also accepted.
- [ ] Define the `SELECT` command request and response shape.
- [ ] Define the `GET_CARD_INFO` command request and response shape.
- [ ] Define the `VERIFY_PIN` command request, retry behavior, and failure responses.
- [ ] Define the `CHANGE_PIN` command request, preconditions, and failure responses.
- [ ] Define the `INITIALIZE_PERSONALIZATION` command request and state transition rules.
- [ ] Define the `UPDATE_IDENTITY` command request, required fields, and field validation rules.
- [ ] Define the `COMPLETE_PERSONALIZATION` command request and lock behavior.
- [ ] Define the `READ_IDENTITY` command request and access rules.
- [ ] Define the `SELECT_FILE` command request and file selection rules.
- [ ] Define the `READ_BINARY` command request and access rules.
- [ ] Define the `UPDATE_BINARY` command request and write rules.
- [ ] Define the `GET_ACCESS_CONDITIONS` command request and support-only response rules.
- [ ] Define the `GET_LIFECYCLE_STATE` command request and response shape.
- [ ] Define the `BLOCK_CARD` command request and authorized state transition.
- [ ] Define the `UNBLOCK_CARD` command request and authorized state transition.
- [ ] Define the `GET_CHALLENGE` command request and nonce response shape.
- [ ] Define the `AUTHENTICATE_HOST` command request and host-authentication response shape.
- [ ] Define the protected command envelope format for secure messages.
- [ ] Define the response data encoding rules for card info, identity fields, and status metadata.
- [ ] Define field length limits and encoding rules for identity data.
- [ ] Define the success status word `9000` and list the commands that use it.
- [ ] Define the unknown instruction status word and when it is returned.
- [ ] Define the malformed APDU status word and when it is returned.
- [ ] Define the insufficient security status word and when it is returned.
- [ ] Define the lifecycle violation status word and when it is returned.
- [ ] Define the PIN retry status word pattern `63Cx` and the meaning of `x`.
- [ ] Define the blocked PIN status word and when it is returned.
- [ ] Define the missing required identity field status word and when it is returned.
- [ ] Define the secure messaging failure status words and their failure modes.
- [ ] Add at least one success APDU example for each command.
- [ ] Add at least one failure APDU example for each security and lifecycle error class.
- [ ] Add a short implementation note in the spec that the applet should follow the documented contract exactly.

### Acceptance Criteria

- [ ] Each planned command has a documented request shape, response shape, and status word behavior.
- [ ] The AID, `CLA`, and `INS` values are stable enough for applet and simulator implementation.
- [ ] The documentation clearly separates baseline commands from later secure-messaging and personalization commands.
- [ ] The APDU spec is specific enough that the applet constants can be implemented without guesswork.
- [ ] All cryptography and identity data are clearly marked as test-only.

## Phase 2: Minimal JavaCard Applet

Goal: Implement the smallest applet that can be selected and queried through the simulator.

### Steps

- [ ] Add a `SecureIdApplet` class skeleton in the applet module.
- [ ] Add an `AppletConstants` holder for the AID, `CLA`, and version bytes.
- [ ] Add an `Instruction` definition for `SELECT` and `GET_CARD_INFO`.
- [ ] Add a `StatusWords` definition for success, unknown CLA, and unknown INS responses.
- [ ] Add the applet install method with the configured AID.
- [ ] Register the applet instance during installation.
- [ ] Add a single APDU dispatcher entrypoint.
- [ ] Validate the `CLA` byte before dispatching instructions.
- [ ] Validate the `INS` byte before dispatching instructions.
- [ ] Implement `SELECT` handling as an applet selection response.
- [ ] Implement `GET_CARD_INFO` handling with deterministic output bytes.
- [ ] Encode the applet version bytes in `GET_CARD_INFO`.
- [ ] Encode the lifecycle state bytes in `GET_CARD_INFO`.
- [ ] Encode the personalization state bytes in `GET_CARD_INFO`.
- [ ] Return the documented status word for unknown `CLA` values.
- [ ] Return the documented status word for unknown `INS` values.
- [ ] Add JavaCard-safe byte constants for version and state values.
- [ ] Keep the applet runtime free of Java collections.
- [ ] Keep the applet runtime free of string parsing and string concatenation.
- [ ] Add minimal internal helpers only if they reduce dispatcher duplication.

### Acceptance Criteria

- [ ] The simulator can install the applet with the documented AID.
- [ ] The simulator can select the applet by AID.
- [ ] `GET_CARD_INFO` returns the same bytes on repeated runs.
- [ ] Unknown `CLA` and `INS` values return the documented status words.
- [ ] The phase can be verified with a focused simulator test run.

## Phase 3: Simulator Test Harness

Goal: Build repeatable APDU tests that act as regression evidence and portfolio material.

### Steps

- [ ] Add jCardSim dependency to `card-simulator`.
- [ ] Add simulator applet installer helper.
- [ ] Add APDU hex parser helper.
- [ ] Add APDU response assertion helper.
- [ ] Add status word assertion helper.
- [ ] Add `SELECT` happy-path test.
- [ ] Add `SELECT` wrong-AID test.
- [ ] Add `GET_CARD_INFO` happy-path test.
- [ ] Add unknown CLA test.
- [ ] Add unknown INS test.
- [ ] Add malformed APDU test.
- [ ] Add raw APDU trace logging for tests.
- [ ] Add documented APDU trace examples to `docs/testing`.
- [ ] Add test naming convention based on command name and scenario.
- [ ] Add CI-friendly simulator test command to `README.md`.

### Acceptance Criteria

- [ ] Simulator tests run without physical card hardware.
- [ ] Tests print or store raw APDU command and response examples.
- [ ] Test names map cleanly to APDU documentation scenarios.
- [ ] Failure-path tests verify exact status words.

## Phase 4: PIN And Cardholder Access

Goal: Implement PIN verification and cardholder-only command gating.

### Steps

- [ ] Add `PinState`.
- [ ] Add default test PIN value.
- [ ] Add maximum PIN retry count.
- [ ] Add retry counter storage.
- [ ] Add PIN verified flag.
- [ ] Clear PIN verified flag on applet deselect if supported by lifecycle hook.
- [ ] Implement `VERIFY_PIN`.
- [ ] Validate PIN length.
- [ ] Compare PIN bytes without converting to strings.
- [ ] Return `9000` for correct PIN.
- [ ] Return `63Cx` for wrong PIN.
- [ ] Decrement retry counter after wrong PIN.
- [ ] Block PIN after final failed attempt.
- [ ] Return blocked status word after PIN is blocked.
- [ ] Implement `CHANGE_PIN`.
- [ ] Require verified PIN before `CHANGE_PIN`.
- [ ] Validate new PIN length.
- [ ] Reset retry counter after successful PIN change.
- [ ] Add helper for commands requiring verified cardholder access.
- [ ] Add tests for correct PIN.
- [ ] Add tests for wrong PIN retry status words.
- [ ] Add tests for PIN blocking.
- [ ] Add tests for changing PIN.
- [ ] Add tests for changing PIN without verification.

### Acceptance Criteria

- [ ] PIN retry behavior matches the documented status words.
- [ ] PIN state is deterministic in simulator tests.
- [ ] Cardholder-gated commands cannot run before PIN verification.
- [ ] PIN values are never logged in plaintext by tests or host tools.

## Phase 5: Lifecycle And Identity Storage

Goal: Add the simulated card lifecycle and mock identity data model.

### Steps

- [ ] Add `CardLifecycleState`.
- [ ] Add initial state `PRE_PERSONALIZED`.
- [ ] Add transition to `PERSONALIZED`.
- [ ] Add transition to `ACTIVE`.
- [ ] Add transition to `BLOCKED`.
- [ ] Add transition to `EXPIRED`.
- [ ] Add lifecycle guard helper.
- [ ] Add `IdentityStore`.
- [ ] Add card serial number field.
- [ ] Add holder ID field.
- [ ] Add holder full name field.
- [ ] Add birth date field.
- [ ] Add issue date field.
- [ ] Add expiry date field.
- [ ] Add personalization batch ID field.
- [ ] Define fixed maximum byte length for each field.
- [ ] Track required field presence.
- [ ] Implement `INITIALIZE_PERSONALIZATION`.
- [ ] Implement `UPDATE_IDENTITY`.
- [ ] Implement `COMPLETE_PERSONALIZATION`.
- [ ] Reject personalization writes outside `PRE_PERSONALIZED`.
- [ ] Reject completion when required fields are missing.
- [ ] Implement `READ_IDENTITY`.
- [ ] Require verified PIN for `READ_IDENTITY`.
- [ ] Require personalized or active lifecycle for `READ_IDENTITY`.
- [ ] Add tests for full personalization happy path.
- [ ] Add tests for missing required fields.
- [ ] Add tests for writing after personalization lock.
- [ ] Add tests for reading identity before PIN verification.
- [ ] Add tests for reading identity after PIN verification.

### Acceptance Criteria

- [ ] Identity data can be personalized once.
- [ ] Required identity fields are enforced.
- [ ] Locked personalization prevents accidental overwrite.
- [ ] Identity read access follows lifecycle and PIN rules.

## Phase 6: Logical File Model

Goal: Add the ISO/IEC 7816-style file model used by support and access-control scenarios.

### Steps

- [ ] Add file identifier constants.
- [ ] Add `MF` file constant.
- [ ] Add `DF_SECURE_ID` file constant.
- [ ] Add `EF_CARD_INFO` file constant.
- [ ] Add `EF_IDENTITY` file constant.
- [ ] Add `EF_SECURITY` file constant.
- [ ] Add `EF_AUDIT` file constant.
- [ ] Add selected-file state.
- [ ] Implement `SELECT_FILE`.
- [ ] Implement public read of `EF_CARD_INFO`.
- [ ] Implement PIN-gated read of `EF_IDENTITY`.
- [ ] Implement restricted read behavior for `EF_SECURITY`.
- [ ] Implement support/issuer-gated read behavior for `EF_AUDIT`.
- [ ] Implement `READ_BINARY`.
- [ ] Implement `UPDATE_BINARY`.
- [ ] Reject update to read-only files.
- [ ] Reject update to unknown files.
- [ ] Reject read when no readable file is selected.
- [ ] Implement `GET_ACCESS_CONDITIONS`.
- [ ] Add tests for selecting each file.
- [ ] Add tests for unknown file selection.
- [ ] Add tests for allowed reads.
- [ ] Add tests for denied reads.
- [ ] Add tests for allowed writes during personalization.
- [ ] Add tests for denied writes after personalization.

### Acceptance Criteria

- [ ] File identifiers are documented and tested.
- [ ] File access conditions match the project security model.
- [ ] Binary reads and writes return deterministic status words.
- [ ] Support-facing access-condition output is documented as educational.

## Phase 7: Java APDU Client

Goal: Provide a host-side CLI that can run the same command flows against the simulator or a real smart-card reader later.

### Steps

- [x] Add Java application plugin to `apdu-client-java`.
- [x] Add CLI entrypoint.
- [ ] Add APDU command value object.
- [ ] Add APDU response value object.
- [ ] Add hex encoding helper.
- [ ] Add hex decoding helper.
- [ ] Add status word decoder.
- [ ] Add command factory for `SELECT`.
- [ ] Add command factory for `GET_CARD_INFO`.
- [ ] Add command factory for `VERIFY_PIN`.
- [ ] Add command factory for `CHANGE_PIN`.
- [ ] Add command factory for personalization commands.
- [ ] Add command factory for identity read.
- [ ] Add command factory for file commands.
- [ ] Add command factory for lifecycle commands.
- [ ] Add command factory for secure messaging commands.
- [ ] Add simulator transport interface.
- [ ] Add smart-card reader transport interface.
- [ ] Add `select` CLI command.
- [ ] Add `get-card-info` CLI command.
- [ ] Add `verify-pin` CLI command.
- [ ] Add `personalize` CLI command placeholder.
- [ ] Add `read-identity` CLI command.
- [ ] Add `trace` output option.
- [ ] Mask PIN values in CLI output.
- [ ] Add client unit tests for command encoding.
- [ ] Add client unit tests for response decoding.
- [ ] Add client simulator integration tests for basic flows.

### Acceptance Criteria

- [ ] CLI can run `SELECT` and `GET_CARD_INFO` against simulator.
- [ ] CLI command bytes match the APDU spec.
- [ ] CLI decodes status words into human-readable messages.
- [ ] CLI trace output never exposes PIN or key material.

## Phase 8: Python Personalization Tool

Goal: Build a batch issuer that reads mock cardholder records and drives personalization APDUs.

### Steps

- [ ] Add `pyproject.toml`.
- [ ] Add Python package entrypoint.
- [ ] Add CSV record loader.
- [ ] Add JSON record loader.
- [ ] Add record validation model.
- [ ] Validate card serial number.
- [ ] Validate holder ID.
- [ ] Validate holder full name.
- [ ] Validate birth date.
- [ ] Validate issue date.
- [ ] Validate expiry date.
- [ ] Validate personalization batch ID.
- [ ] Add issuer command runner abstraction.
- [ ] Add Java CLI-backed issuer runner.
- [ ] Add dry-run issuer runner.
- [ ] Add `validate-records` CLI command.
- [ ] Add `personalize-batch` CLI command.
- [ ] Add `verify-batch` CLI command.
- [ ] Add failed-card retry list output.
- [ ] Add issuance report JSON output.
- [ ] Add issuance report CSV output.
- [ ] Add pytest coverage for CSV loading.
- [ ] Add pytest coverage for JSON loading.
- [ ] Add pytest coverage for validation failures.
- [ ] Add pytest coverage for retry-list generation.
- [ ] Add pytest coverage for report generation.

### Acceptance Criteria

- [ ] Tool validates sample CSV records.
- [ ] Tool validates sample JSON records.
- [ ] Invalid records fail before APDUs are sent.
- [ ] Batch failures do not stop unrelated card records.
- [ ] Reports include status words and human-readable failure reasons.

## Phase 9: Mock HSM And Key Diversification

Goal: Simulate key-management operations without using real secrets or claiming production security.

### Steps

- [ ] Add mock HSM module entrypoint.
- [ ] Add key version model.
- [ ] Add test master key identifier model.
- [ ] Add masked key ID formatter.
- [ ] Add deterministic test-key derivation function.
- [ ] Add card serial number input validation.
- [ ] Add AID input validation.
- [ ] Add SHA-256 personalization record digest helper.
- [ ] Add audit log event model.
- [ ] Add audit log writer.
- [ ] Add audit log masking rules.
- [ ] Add `derive-card-key` CLI command.
- [ ] Add `digest-record` CLI command.
- [ ] Add `verify-record-digest` CLI command.
- [ ] Add tests for deterministic key derivation.
- [ ] Add tests for distinct keys per card serial.
- [ ] Add tests for distinct keys per key version.
- [ ] Add tests for digest generation.
- [ ] Add tests for audit log masking.
- [ ] Document that all keys are test-only.

### Acceptance Criteria

- [ ] Key derivation is deterministic for repeatable tests.
- [ ] Raw key material is never written to logs.
- [ ] Personalization record digests are stable.
- [ ] Documentation clearly distinguishes this simulation from a certified HSM.

## Phase 10: Educational Secure Messaging

Goal: Add challenge-response, session state, command MAC validation, and replay protection for sensitive commands.

### Steps

- [ ] Add `SecureSession`.
- [ ] Add session state constants.
- [ ] Add session counter storage.
- [ ] Add last accepted command counter storage.
- [ ] Add challenge buffer.
- [ ] Implement `GET_CHALLENGE`.
- [ ] Generate simulator-safe challenge bytes.
- [ ] Include card serial in challenge response.
- [ ] Implement `AUTHENTICATE_HOST`.
- [ ] Validate host cryptogram.
- [ ] Establish secure session after valid authentication.
- [ ] Clear secure session after invalid authentication.
- [ ] Define protected command parser.
- [ ] Validate protected command counter.
- [ ] Reject repeated counters.
- [ ] Reject out-of-order counters.
- [ ] Validate protected command MAC.
- [ ] Route protected payload to sensitive command handlers.
- [ ] Require secure issuer session for personalization writes.
- [ ] Require secure admin session for lifecycle commands.
- [ ] Add tests for successful authentication.
- [ ] Add tests for invalid authentication.
- [ ] Add tests for missing secure session.
- [ ] Add tests for invalid MAC.
- [ ] Add tests for replayed counter.
- [ ] Add tests for out-of-order counter.
- [ ] Add docs explaining differences from GlobalPlatform SCP02 and SCP03.

### Acceptance Criteria

- [ ] Sensitive commands require an authenticated session.
- [ ] Replay attempts fail deterministically.
- [ ] Secure messaging failures return documented status words.
- [ ] Documentation makes no production-security or compliance claims.

## Phase 11: Lifecycle Administration

Goal: Implement administrative state changes and lifecycle support scenarios.

### Steps

- [ ] Implement `GET_LIFECYCLE_STATE`.
- [ ] Implement `BLOCK_CARD`.
- [ ] Implement `UNBLOCK_CARD`.
- [ ] Add lifecycle transition matrix documentation.
- [ ] Require secure admin session for block.
- [ ] Require secure admin session for unblock.
- [ ] Reject invalid lifecycle transitions.
- [ ] Reject identity read while blocked.
- [ ] Reject personalization write while blocked.
- [ ] Add audit counter for lifecycle changes.
- [ ] Add last lifecycle change metadata.
- [ ] Add tests for active-to-blocked transition.
- [ ] Add tests for blocked-to-active transition.
- [ ] Add tests for invalid transitions.
- [ ] Add tests for blocked-card command rejection.
- [ ] Add tests for lifecycle audit counter.

### Acceptance Criteria

- [ ] Lifecycle commands enforce authorization.
- [ ] Invalid transitions return deterministic status words.
- [ ] Blocked card behavior is consistent across identity, file, and personalization commands.
- [ ] Lifecycle documentation matches implemented transitions.

## Phase 12: Real-Card Preparation

Goal: Prepare optional deployment and troubleshooting material for compatible JavaCard cards without making hardware required for normal development.

### Steps

- [ ] Add CAP build task.
- [ ] Add CAP output folder documentation.
- [ ] Add GlobalPlatformPro prerequisite documentation.
- [ ] Add reader discovery script.
- [ ] Add card list script.
- [ ] Add applet install script.
- [ ] Add applet delete script.
- [ ] Add applet select script.
- [ ] Add real-card APDU smoke-test script.
- [ ] Add troubleshooting notes for reader detection.
- [ ] Add troubleshooting notes for card manager authentication.
- [ ] Add troubleshooting notes for CAP install errors.
- [ ] Add troubleshooting notes for unsupported JavaCard API versions.
- [ ] Mark real-card flow as optional.
- [ ] Add warning against production keys and real personal data.

### Acceptance Criteria

- [ ] Simulator development remains fully usable without hardware.
- [ ] CAP build output is reproducible.
- [ ] Real-card scripts are documented but optional.
- [ ] Troubleshooting notes include exact commands and expected outputs.

## Phase 13: Documentation And Portfolio Polish

Goal: Turn the project into a clear portfolio artifact that explains both implementation and operational support thinking.

### Steps

- [ ] Add `docs/Lifecycle.md`.
- [ ] Add `docs/Personalization.md`.
- [ ] Add `docs/Security-Model.md`.
- [ ] Add `docs/File-System.md`.
- [ ] Add `docs/Key-Diversification.md`.
- [ ] Add `docs/Secure-Messaging.md`.
- [ ] Add `docs/GlobalPlatformPro.md`.
- [ ] Add `docs/Troubleshooting.md`.
- [ ] Add `docs/Pilot-And-Acceptance-Checklist.md`.
- [ ] Add `docs/Mass-Issuance-Checklist.md`.
- [ ] Add APDU trace examples for happy path.
- [ ] Add APDU trace examples for failure path.
- [ ] Add architecture diagram.
- [ ] Add lifecycle diagram.
- [ ] Add personalization sequence diagram.
- [ ] Add root README overview.
- [ ] Add root README quick start.
- [ ] Add root README simulator workflow.
- [ ] Add root README CLI workflow.
- [ ] Add root README real-card disclaimer.
- [ ] Add root README security disclaimer.

### Acceptance Criteria

- [ ] A reviewer can understand the system without reading source first.
- [ ] A reviewer can run simulator tests from the README.
- [ ] APDU docs, tests, and CLI commands use consistent command names.
- [ ] Security limitations are explicit and easy to find.

## Phase 14: Regression And Quality Gates

Goal: Add repeatable validation commands that keep applet behavior, host tools, and docs aligned.

### Steps

- [ ] Add root `check` command.
- [ ] Include Java compilation in `check`.
- [ ] Include Java unit tests in `check`.
- [ ] Include simulator APDU tests in `check`.
- [ ] Include Python tests in `check`.
- [ ] Add APDU spec consistency check.
- [ ] Add status word consistency check.
- [ ] Add sample personalization batch test.
- [ ] Add CLI smoke test against simulator.
- [ ] Add secure messaging replay regression test.
- [ ] Add lifecycle regression test.
- [ ] Add file access regression test.
- [ ] Add generated report snapshot test.
- [ ] Add CI configuration if this repository is pushed to GitHub.
- [ ] Document local quality gate command in `README.md`.

### Acceptance Criteria

- [ ] One command validates the project locally.
- [ ] APDU behavior regressions fail tests.
- [ ] Documentation drift is reduced through consistency checks.
- [ ] CI can run without a physical smart-card reader.

## Commit Checkpoints

Use the project commit-message format from `AGENTS.md`. Keep commits scoped to a roadmap unit or a tightly related set of tasks.

- [ ] `Chore: Initialize SecureID JavaCard Lab scaffold`
- [ ] `Docs: Define SecureID APDU contract baseline`
- [ ] `Feat: Add minimal SecureID JavaCard applet`
- [ ] `Test: Add simulator APDU regression harness`
- [ ] `Feat: Implement PIN verification and retry handling`
- [ ] `Feat: Add lifecycle and identity personalization flow`
- [ ] `Feat: Add logical card file model`
- [ ] `Feat: Add Java APDU client`
- [ ] `Feat: Add Python personalization batch tool`
- [ ] `Feat: Add mock HSM key simulation`
- [ ] `Feat: Add educational secure messaging`
- [ ] `Feat: Add lifecycle administration commands`
- [ ] `Docs: Add real-card GlobalPlatformPro workflow`
- [ ] `Docs: Complete portfolio documentation set`
- [ ] `Chore: Add project quality gates`
