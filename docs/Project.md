---
type: project
stack: [java, javacard, globalplatform, apdu, iso-7816, smart-card, python, aes, 3des, rsa, ecc, sha-2, hsm-simulation, secure-messaging, key-diversification, personalization, card-file-system, card-lifecycle, cryptography, security, emulator, globalplatformpro, testing, documentation]
repo:
status: planned
created: 2026-06-01
updated: 2026-06-03
tags: [project, java, javacard, smart-card, apdu, globalplatform, iso-7816, personalization, card-issuance, card-file-system, cryptography, secure-id, portfolio]
---

# SecureID JavaCard Lab (APDU + Personalization + Secure Messaging)

## Goal
Build a focused smart-card learning and portfolio project that demonstrates JavaCard applet development, ISO/IEC 7816-style APDU handling, GlobalPlatform basics, card file/access control, personalization, PIN/access control, secure messaging, key diversification, testing, and technical documentation.

This project is designed for job readiness for smart-card roles. It should show that you can work below normal backend APIs: card applets, APDU command design, status words, card file systems, card lifecycle, identity personalization, secure command handling, key management, host-side tooling, simulator validation, pilot/mass-issuance support, and optional real-card deployment.

## Target job fit
- Smart-card developer roles requiring JavaCard, GlobalPlatform, APDU, ISO/IEC 7816, card personalization, and technical support.
- Security-focused Java roles requiring cryptography basics, key handling, secure messaging, PIN retry rules, and sensitive data protection.
- Card issuance and personalization roles where engineers need to build tools, test commands, document APDU specs, and support pilot/production issuance.
- Customer-facing technical roles where clear troubleshooting, documentation, and reproducible test flows matter.
- Smart-card application roles involving file/access-control design, key diversification, mutual authentication, secure messaging, and acceptance/audit support.

## Product concept
SecureID JavaCard Lab simulates a secure identity card system:

- A JavaCard applet stores mock identity data in a simple ISO/IEC 7816-style logical file model and enforces lifecycle/access rules.
- A Java APDU client sends SELECT, PIN, identity, lifecycle, and secure messaging commands.
- A Python personalization tool imports CSV/JSON cardholder records and simulates card issuance in batches.
- A mock HSM/key service simulates test-key diversification, signing, verification, and personalization record integrity checks.
- A simulator-first workflow allows development without physical cards.
- Optional GlobalPlatformPro notes allow applet install/delete/list on compatible real JavaCard cards later.
- Documentation covers APDU specs, personalization flow, lifecycle states, file/access rules, status words, security design, pilot/mass-issuance support, and troubleshooting.

The project must never use real personal data, production keys, national-card secrets, or certified security claims.

## Confirmed tech stack
### Card applet
- **Platform:** JavaCard.
- **Domain:** Secure ID card simulation.
- **Applet focus:** Identity storage, logical file/access control, PIN verification, lifecycle state, APDU command handling, and protected sensitive commands.
- **Crypto:** AES-based challenge-response, simulated session key derivation, SHA-256 record integrity checks, and educational secure APDU protection.
- **Planned crypto coverage:** 3DES, RSA, ECC, and SHA-2 are documented with test-vector modules where supported by the chosen simulator/card profile.

### Host tooling
- **Java CLI:** APDU client, command runner, simulator integration, secure messaging helper, and test scripts.
- **Python CLI:** CSV/JSON batch personalization, issuance reports, and automation scripts.
- **Mock HSM/key CLI:** Test-only key diversification, key versioning, signing/verification helpers, and audit logs.
- **Optional hardware tooling:** GlobalPlatformPro for install/delete/list on compatible cards.

### Development strategy
- **Primary target:** Emulator/simulator first.
- **Optional target:** Real JavaCard-compatible card and USB smart-card reader.
- **Documentation:** APDU specification, status words, personalization process, lifecycle diagram, security architecture, GlobalPlatform notes, and troubleshooting runbook.

## Project components
### `secureid-card-applet`
- JavaCard applet for identity storage, logical file/access control, PIN verification, lifecycle state, secure command handling, and protected APDU responses.
- Owns APDU validation, lifecycle guards, file access conditions, PIN retry behavior, and applet-level status words.
- Stores only mock identity fields and test keys.

### `apdu-client-java`
- Java CLI for APDU command construction, SELECT, VERIFY PIN, personalization commands, secure messaging, card info, lifecycle commands, and APDU test flows.
- Prints command APDUs, response APDUs, decoded payloads, and status word explanations.
- Runs repeatable happy-path and failure-path scripts against the simulator.
- Supports raw APDU trace output so every scripted flow can be used as regression evidence and interview material.

### `personalization-tool-python`
- Python batch tool that reads CSV/JSON cardholder data, validates records, sends personalization APDUs, verifies stored data, locks personalization, and exports issuance reports.
- Handles per-card failures without stopping the full batch.
- Produces success/failure summaries with APDU status words and human-readable reasons.
- Supports pre-personalization and personalization phases, failed-card retry lists, and mass-issuance batch summaries.

### `mock-hsm-key-service`
- Test-only Java or Python service that simulates HSM-adjacent operations without storing or exposing real secrets.
- Owns key versions, diversified test-key derivation per card serial, SHA-256 personalization record digests, and optional RSA/ECC signature verification test vectors.
- Produces auditable key-operation logs with masked key identifiers and no raw key material.

### `card-simulator`
- Emulator-first development and test target.
- Supports local applet execution and APDU test automation.
- Provides the baseline environment before any real-card validation.
- Keeps simulator command scripts compatible with the optional real-card runner where the card and reader support the same applet.

### `docs`
- APDU command specification.
- Status word catalog.
- Card lifecycle and personalization flow.
- Card file system and access-condition map.
- Security architecture.
- Key diversification simulation notes.
- GlobalPlatformPro install/delete/list notes.
- Pilot, mass-issuance, acceptance-test, and audit-support checklists.
- Customer-support troubleshooting guide.
- Protected APDU format and secure messaging limitations.

## Core domain
### Main concepts
- `SecureIdApplet`
- `CardLifecycleState`
- `CardIdentity`
- `PinState`
- `CardFile`
- `DedicatedFile`
- `ElementaryFile`
- `AccessCondition`
- `ApduCommand`
- `ApduResponse`
- `StatusWord`
- `PersonalizationBatch`
- `PersonalizationRecord`
- `SecureSession`
- `DiversifiedTestKey`
- `KeyVersion`
- `MockHsmRequest`
- `PersonalizationAuditRecord`
- `CardAuditCounter`

### Card lifecycle states
- `PRE_PERSONALIZED`
- `PERSONALIZED`
- `ACTIVE`
- `BLOCKED`
- `EXPIRED`

### Required identity fields
- card serial number
- holder ID
- holder full name
- birth date
- issue date
- expiry date
- personalization batch ID

### Logical card file model
- `MF`
  - Root of the simulated card file system.
- `DF_SECURE_ID`
  - Dedicated file for the SecureID application.
- `EF_CARD_INFO`
  - Read-only card metadata after selection.
  - Public read access.
- `EF_IDENTITY`
  - Mock identity data written during personalization.
  - Read requires verified PIN and active card lifecycle.
  - Update requires personalization state and secure issuer session.
- `EF_SECURITY`
  - Key version, PIN retry metadata, and security counters.
  - No direct public read access.
- `EF_AUDIT`
  - Compact audit counters and last personalization metadata.
  - Read requires issuer or support role in the simulated access model.

### Access conditions
- Public commands are limited to `SELECT`, `GET_CARD_INFO`, and documented metadata reads.
- Cardholder commands require verified PIN.
- Issuer personalization commands require `PRE_PERSONALIZED` state and secure issuer session.
- Administrative lifecycle commands require secure administrative session.
- Blocked cards reject identity reads and personalization writes with deterministic status words.

## APDU command set
Every command must be documented with `CLA`, `INS`, `P1`, `P2`, `Lc`, `Data`, `Le`, response data, success status word, and failure status words. The Java CLI and tests should use the same command definitions as the documentation to avoid drift between implementation and APDU spec.

### Standard / selection
- `SELECT`
  - Selects the applet by AID.
  - Returns applet/card metadata or `6A82` when not found.

### Card information
- `GET_CARD_INFO`
  - Returns applet version, card serial number, lifecycle state, and personalization status.

### PIN and access control
- `VERIFY_PIN`
  - Verifies user PIN.
  - Returns `9000` on success and `63Cx` for wrong PIN attempts with retries left.
  - Blocks authentication after three failed attempts.
- `CHANGE_PIN`
  - Changes PIN after successful verification.
  - Requires active security status.

### Personalization
- `INITIALIZE_PERSONALIZATION`
  - Starts personalization in `PRE_PERSONALIZED` state.
  - Rejects repeated initialization after personalization is locked.
- `UPDATE_IDENTITY`
  - Writes identity fields during personalization.
  - Validates required fields and field lengths.
- `COMPLETE_PERSONALIZATION`
  - Locks personalization and transitions card to `PERSONALIZED`.
  - Rejects completion when required identity fields are missing.

### Identity access
- `READ_IDENTITY`
  - Reads identity data after PIN verification.
  - Requires active security status and a personalized card.

### File and access control
- `SELECT_FILE`
  - Selects `MF`, `DF_SECURE_ID`, or one of the simulated elementary files by file identifier.
  - Returns `6A82` for unknown files.
- `READ_BINARY`
  - Reads allowed file data based on the selected file and access condition.
  - Returns `6982` when the current security status is insufficient.
- `UPDATE_BINARY`
  - Updates allowed file data during personalization or authorized administration.
  - Rejects writes after personalization lock unless the file is explicitly administrative.
- `GET_ACCESS_CONDITIONS`
  - Returns a compact description of access rules for support/testing.
  - Intended for documentation and troubleshooting, not production card behavior.

### Lifecycle management
- `BLOCK_CARD`
  - Blocks card through an authorized lifecycle command.
- `UNBLOCK_CARD`
  - Unblocks card through an authorized administrative command.
- `GET_LIFECYCLE_STATE`
  - Returns current card lifecycle state.

## Secure messaging design
Secure messaging is educational and applet-owned. It demonstrates the mechanics interviewers expect without claiming GlobalPlatform Secure Channel compliance.

- `GET_CHALLENGE`
  - Card returns a fresh challenge, card serial, session counter seed, and supported secure messaging version.
- `AUTHENTICATE_HOST`
  - Host proves knowledge of the diversified test key using AES-CMAC or a documented MAC construction.
  - Card establishes a short-lived secure session after successful verification.
- Protected command envelope:
  - `session_id`
  - monotonically increasing command counter
  - encrypted command data for sensitive fields where supported
  - MAC over `CLA`, `INS`, `P1`, `P2`, counter, ciphertext/plaintext mode flag, and command data
- Replay protection:
  - Reject repeated or out-of-order counters.
  - Clear secure session state on card reset or failed authentication.
  - Return a deterministic security status word for invalid MAC, missing session, and replay attempts.
- Documentation must explain how the simulated session differs from GlobalPlatform SCP02/SCP03.

## Cryptography and key management
All cryptography is test-only and must be documented as educational. The goal is to demonstrate correct security thinking, not certification or production key handling.

- AES:
  - Primary implemented path for mutual authentication, session MAC, and optional protected payload encryption.
- 3DES:
  - Planned compatibility module for legacy smart-card environments and GlobalPlatform SCP02 discussion.
  - Include test vectors or documented design notes if simulator support is limited.
- RSA:
  - Planned module for signature verification or certificate-slot simulation.
  - Use generated test keys only.
- ECC:
  - Planned module for modern signature verification or ECDH-style design notes where JavaCard profile support allows.
- SHA-2:
  - Use SHA-256 for personalization record digests, issuance report integrity, and test-vector documentation.
- Key versioning:
  - Track active and retired test key versions.
  - Include key identifiers in APDU/session metadata without exposing raw keys.
- Key diversification:
  - Derive per-card test keys from card serial number, key version, and application identifier.
  - Keep derivation deterministic for tests and clearly marked as non-production.
- Mock HSM boundary:
  - Host tools request derived test keys or signatures from `mock-hsm-key-service`.
  - Logs include key label, version, operation type, card serial hash, and correlation ID.
  - Raw key material must never appear in CLI output, logs, reports, or docs.

## Lifecycle boundaries
The project must separate applet lifecycle from GlobalPlatform card-manager lifecycle.

- Applet lifecycle is owned by `SecureIdApplet` and includes `PRE_PERSONALIZED`, `PERSONALIZED`, `ACTIVE`, `BLOCKED`, and `EXPIRED`.
- GlobalPlatform lifecycle is documented separately and covers package load, applet install, selection, deletion, and card-manager operations.
- Business commands such as `UPDATE_IDENTITY`, `READ_IDENTITY`, and `BLOCK_CARD` must not be described as GlobalPlatform operations.
- GlobalPlatformPro commands are optional deployment/support tooling, not part of the applet APDU business API.

## Status words
- `9000` success.
- `6982` security status not satisfied.
- `6983` authentication method blocked.
- `6985` conditions of use not satisfied.
- `63Cx` wrong PIN, retries left.
- `6A80` wrong data.
- `6A82` app/file not found.
- `6D00` instruction not supported.
- `6700` wrong length.

## Project requirements
1. **JavaCard applet**
   - Implement applet selection and custom APDU dispatch.
   - Validate CLA/INS/P1/P2/Lc/Le where relevant.
   - Return deterministic status words for success, malformed commands, unsupported commands, and security failures.
   - Keep APDU parsing and business rules readable and documented.

2. **PIN and access control**
   - PIN verification gates sensitive reads and lifecycle actions.
   - PIN retry counter blocks the authentication method after three failed attempts.
   - Wrong PIN responses expose retries left through `63Cx`.
   - Sensitive commands return `6982` when security status is missing.

3. **Card lifecycle**
   - Personalization commands are allowed only in `PRE_PERSONALIZED`.
   - Identity updates are rejected after `COMPLETE_PERSONALIZATION`.
   - Reads are allowed only after personalization and required authentication.
   - Blocked cards reject sensitive commands until unblocked.

4. **Identity personalization**
   - Store mock identity data only.
   - Validate required fields before completing personalization.
   - Support batch personalization through CSV/JSON input.
   - Export personalization results with per-card success/failure and APDU status words.
   - Separate pre-personalization data, issuer personalization data, and post-issuance locked data.
   - Store personalization audit metadata such as batch ID, operator/test profile, timestamp, card serial, and record digest.

5. **Card file system and access control**
   - Implement a small MF/DF/EF-style logical file model for the SecureID application.
   - Define file identifiers, file sizes, read/update permissions, and lifecycle restrictions.
   - Implement `SELECT_FILE`, `READ_BINARY`, `UPDATE_BINARY`, and support-oriented access-condition lookup.
   - Enforce public, cardholder, issuer, and administrative access conditions.
   - Add tests for unauthorized reads, writes after personalization lock, unknown file selection, and wrong-length file updates.

6. **Secure messaging simulation**
   - Implement AES-based challenge-response for starting a secure session.
   - Simulate key diversification using card serial number and a master test key.
   - Protect sensitive APDUs with session MAC/encryption in the advanced path.
   - Reject protected commands with invalid MAC/session state.
   - Define the protected APDU envelope, MAC input, encrypted fields, command counter behavior, and replay rejection rules.
   - Add negative tests for tampered ciphertext, tampered MAC, reused counter, missing session, and wrong diversified key.
   - Document that this is educational secure messaging, not a certified GlobalPlatform Secure Channel replacement.

7. **Cryptography and key management**
   - Implement AES and SHA-256 paths in the first complete version.
   - Add documented test-vector modules or design notes for 3DES, RSA, and ECC depending on JavaCard simulator/card support.
   - Track key versions and support per-card diversified test keys.
   - Add a mock HSM/key-service boundary for derivation, signing, verification, and audit logging.
   - Prohibit real keys, production secrets, customer data, or national-card material.

8. **GlobalPlatform awareness**
   - Document applet AID, package AID, install parameters, and install/delete/list commands.
   - Support optional GlobalPlatformPro validation on compatible real JavaCard cards.
   - Keep emulator-first workflow fully usable without physical hardware.
   - Clearly distinguish GlobalPlatform install/delete/list lifecycle from application APDU lifecycle states.
   - Document common install and selection failures, especially wrong AID, missing package, unsupported CAP, and reader/card connection issues.

9. **Host-side Java APDU tooling**
   - Build commands for every supported APDU.
   - Decode responses into readable field values and status word meanings.
   - Provide repeatable command scripts for happy paths and failure paths.
   - Keep command construction testable without a real card.
   - Support scriptable regression flows that can run against either the simulator or an optional real card target.
   - Support raw APDU trace mode with command bytes, response bytes, decoded response, status word, elapsed time, and correlation ID.

10. **Python personalization tooling**
   - Parse CSV/JSON cardholder records.
   - Validate duplicate card serials, required fields, date formats, and field lengths.
   - Send personalization commands through the Java client or a documented APDU interface.
   - Continue batch processing after individual card failures.
   - Export a machine-readable and human-readable issuance report.
   - Generate failed-card retry files and reconciliation summaries for mass issuance.
   - Produce pilot and production-style batch reports with masked holder data and status-word statistics.

11. **Pilot, mass issuance, and customer support**
   - Add a pilot checklist covering applet version, AID, reader setup, sample card set, test keys, acceptance scripts, and rollback notes.
   - Add a mass-issuance checklist covering batch input validation, failed-card handling, issuance reports, audit logs, and support escalation.
   - Add acceptance-test and audit-support checklists for functional, security, and performance test evidence.
   - Add a customer-site troubleshooting matrix for APDU errors, reader failures, personalization mismatches, and GlobalPlatform install/select problems.
   - Keep all customer-facing docs generic and free of real organization secrets or sensitive operational procedures.

12. **Documentation**
   - Maintain APDU command specs with CLA/INS/P1/P2/Lc/Data/Le and response format.
   - Maintain status word catalog.
   - Document personalization flow and lifecycle transitions.
   - Document file identifiers, access conditions, and file-level APDU behavior.
   - Document security architecture, test keys, key diversification simulation, and secure messaging limits.
   - Add troubleshooting notes for simulator issues, APDU failures, and optional real-card setup.
   - Include protected APDU examples for valid, tampered, replayed, and unauthenticated commands.
   - Include troubleshooting entries for `6A82`, `6982`, `6983`, `6985`, `6D00`, `6700`, reader connection failures, applet install failures, and wrong-length command data.

## User stories
- `SC01` As an engineer, I want to select the JavaCard applet and read card metadata.
- `SC02` As an issuer, I want to personalize a mock identity card from CSV/JSON data.
- `SC03` As the card, I want identity updates blocked after personalization is complete.
- `SC04` As a cardholder, I want PIN verification before sensitive identity data can be read.
- `SC05` As the card, I want to block authentication after three wrong PIN attempts.
- `SC06` As a security reviewer, I want sensitive APDUs protected by an educational AES secure messaging flow.
- `SC07` As a tester, I want deterministic APDU status words for malformed, unauthorized, and unsupported commands.
- `SC08` As a deployment engineer, I want optional GlobalPlatformPro instructions for real-card validation.
- `SC09` As a support engineer, I want troubleshooting docs for APDU failures and personalization errors.
- `SC10` As an issuer, I want card data organized through a documented file/access-control model.
- `SC11` As a security engineer, I want test-only key versions, key diversification, SHA-256 record digests, and a mock HSM boundary.
- `SC12` As a support engineer, I want pilot, mass-issuance, acceptance-test, and audit-support checklists.

## Example command flows
### Happy path
1. `SELECT`
2. `GET_CARD_INFO`
3. `INITIALIZE_PERSONALIZATION`
4. `UPDATE_IDENTITY`
5. `COMPLETE_PERSONALIZATION`
6. `VERIFY_PIN`
7. `READ_IDENTITY`

### PIN failure path
1. `SELECT`
2. `VERIFY_PIN` with wrong PIN.
3. Receive `63C2`.
4. `VERIFY_PIN` with wrong PIN.
5. Receive `63C1`.
6. `VERIFY_PIN` with wrong PIN.
7. Receive `6983`.
8. `READ_IDENTITY`.
9. Receive `6982` or `6983` depending on command guard.

### Personalization lock path
1. `INITIALIZE_PERSONALIZATION`
2. `UPDATE_IDENTITY`
3. `COMPLETE_PERSONALIZATION`
4. `UPDATE_IDENTITY`
5. Receive `6985`.

### Secure messaging path
1. `SELECT`
2. `GET_CHALLENGE`.
3. derive session key from test master key and card serial.
4. `AUTHENTICATE_HOST`.
5. send protected `READ_IDENTITY` with command counter and MAC.
6. reject tampered protected APDU with security error.
7. reject replayed protected APDU with reused counter.

### File access path
1. `SELECT`
2. `SELECT_FILE` for `EF_IDENTITY`.
3. `READ_BINARY` before PIN verification.
4. Receive `6982`.
5. `VERIFY_PIN`.
6. `READ_BINARY`.
7. Receive identity file data if card lifecycle and access rules allow it.

### Mass personalization support path
1. Import CSV/JSON batch.
2. Validate duplicate serials, field lengths, required fields, and date formats.
3. Request test key diversification and record digest from `mock-hsm-key-service`.
4. Run personalization APDUs through the Java APDU client.
5. Verify stored data and lock personalization.
6. Export issuance report, failed-card retry file, masked audit log, and status-word summary.

## Testing strategy
1. **Unit tests**
   - APDU parsing.
   - Lifecycle transitions.
   - PIN retry behavior.
   - Identity field validation.
   - File selection and access-condition checks.
   - Status word mapping.
   - Secure session state transitions.
   - Key version and diversification behavior.

2. **Simulator tests**
   - Install/select applet.
   - Initialize personalization.
   - Update identity.
   - Complete personalization.
   - Verify PIN.
   - Read identity.
   - Select files and enforce file access conditions.
   - Block and unblock card.

3. **Failure-path tests**
   - Read before PIN verification.
   - Read before personalization.
   - Update identity after personalization lock.
   - Wrong PIN three times blocks authentication.
   - Unsupported instruction returns `6D00`.
   - Malformed APDU returns deterministic status word.
   - Unauthorized file read returns `6982`.
   - Write after personalization lock returns `6985`.
   - Unknown file selection returns `6A82`.

4. **Crypto tests**
   - Challenge-response succeeds with valid key material.
   - Protected APDU fails with invalid MAC/session state.
   - Diversified test keys differ by card serial number.
   - Tampered protected payload is rejected.
   - Replayed protected commands are rejected.
   - Secure session is cleared after reset or failed authentication where supported by the simulator.
   - SHA-256 personalization record digest is stable for the same canonical record.
   - Key version changes produce different diversified test keys.
   - RSA/ECC/3DES test vectors or design notes are validated where supported.

5. **Batch personalization tests**
   - CSV/JSON import validates rows.
   - Duplicate card serials are rejected.
   - Invalid dates and oversized fields are rejected.
   - Failed cards are reported without stopping the whole batch.
   - Issuance report includes success/failure counts and APDU error reasons.
   - Failed-card retry file contains only masked holder data and enough identifiers for support.
   - Audit report links batch ID, card serial hash, key version, record digest, and APDU result.

6. **Pilot, support, and acceptance tests**
   - Pilot checklist can be executed end to end with sample cards and test data.
   - Acceptance-test script covers selection, personalization, access control, secure messaging, and failure paths.
   - Troubleshooting matrix maps common status words and reader errors to concrete support actions.
   - Performance smoke test measures batch personalization throughput and per-command latency.

7. **Optional hardware validation**
   - Install applet with GlobalPlatformPro.
   - List applets and verify AID.
   - Run the same APDU test suite against a real JavaCard-compatible card.
   - Compare simulator and real-card APDU traces for the same happy-path and failure-path scripts.

## Interview talking points
- How APDU command/response flow works.
- How ISO/IEC 7816-style status words help debugging and interoperability.
- How JavaCard applets differ from normal Java applications.
- How SELECT, CLA, INS, P1, P2, Lc, Data, and Le are interpreted.
- Why PIN retry counters are enforced on-card.
- How MF/DF/EF-style file organization and access conditions map to ISO/IEC 7816 concepts.
- Why personalization must be locked after issuance.
- What GlobalPlatform manages and how it differs from application APDUs.
- How applet lifecycle differs from GlobalPlatform card-manager lifecycle.
- How AES challenge-response and session protection work at a high level.
- How protected APDU MAC input, counters, and replay rejection are modeled.
- Why key diversification is used and how it can be simulated safely.
- Why 3DES, RSA, ECC, and SHA-2 appear in smart-card environments and how support depends on card profile.
- How a mock HSM boundary helps discuss production key management without exposing real secrets.
- How to support a customer during pilot, mass personalization, and card issuance.
- How to prepare acceptance-test and audit evidence for a customer-site deployment.
- How to document APDU specs so client teams can integrate safely.

## Non-functional requirements
- Emulator-first workflow must run without physical card hardware.
- Real-card flow must be optional and clearly separated.
- The same command scripts should run against simulator and optional real-card targets when hardware supports the applet.
- No real personal data, production keys, or national-card secrets.
- Deterministic APDU status words for every failure class.
- Clear separation between applet code, host Java tooling, Python batch tooling, and docs.
- Sensitive logs must be masked.
- Test keys must be visibly marked as test-only.
- Mock HSM/key-service logs must never expose raw key material.
- Batch personalization must produce reproducible reports.
- Issuance reports and retry files must mask holder data.
- Pilot, mass-issuance, and acceptance-test docs must use sample data only.
- Documentation should be complete enough for another engineer to run the project.

## Deliverables for CV/portfolio
- JavaCard applet source.
- Java APDU CLI.
- Python personalization CLI.
- Simulator run guide.
- Optional GlobalPlatformPro real-card guide.
- APDU command specification.
- Status word catalog.
- Card file system and access-condition specification.
- Personalization flow diagram.
- Card lifecycle diagram.
- Security architecture document.
- Key management and mock HSM design document.
- Protected APDU format document.
- Batch personalization sample CSV/JSON.
- Issuance report example.
- Failed-card retry file example.
- Pilot checklist.
- Mass-issuance checklist.
- Acceptance-test and audit-support checklist.
- Test report with happy-path and failure-path APDU traces.
- Troubleshooting runbook.

## Build order
1. Create project skeleton for JavaCard applet, Java APDU client, Python personalization tool, simulator config, and docs.
2. Implement basic `SELECT`, `GET_CARD_INFO`, and status word handling.
3. Add lifecycle state and personalization commands.
4. Add logical file model, file selection, access conditions, and `READ_BINARY` / `UPDATE_BINARY`.
5. Add identity storage and `READ_IDENTITY`.
6. Add PIN verification, retry counter, and `CHANGE_PIN`.
7. Add Python CSV/JSON batch personalization, failed-card retry files, and reporting.
8. Add mock HSM/key-service simulation with key versions, SHA-256 record digests, and diversified test keys.
9. Add AES challenge-response and educational secure messaging with protected APDU envelope, counters, MAC validation, and replay rejection.
10. Add 3DES, RSA, ECC, and SHA-2 test-vector modules or documented compatibility notes based on simulator/card support.
11. Add scriptable simulator/real-card APDU runner parity and raw trace output.
12. Add GlobalPlatformPro documentation for optional real-card validation.
13. Add pilot, mass-issuance, acceptance-test, audit-support, and customer troubleshooting docs.
14. Add full APDU spec, file/access docs, lifecycle docs, security docs, protected APDU examples, and troubleshooting guide.
15. Add simulator tests, failure-path tests, crypto tests, support tests, and optional hardware validation notes.
