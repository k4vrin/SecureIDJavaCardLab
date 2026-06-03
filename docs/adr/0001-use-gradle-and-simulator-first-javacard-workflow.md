# ADR 0001: Use Gradle And A Simulator-First JavaCard Workflow

## Status

Accepted

## Context

SecureID JavaCard Lab is not a single Java application. It includes a constrained JavaCard applet, simulator APDU tests, a Java host CLI, Python personalization tooling, mock HSM/key simulation, optional real-card scripts, and extensive protocol documentation.

The referenced `ph4r05/javacard-gradle-template` demonstrates a useful baseline: Gradle build automation, JavaCard CAP generation, jCardSim testing, and optional physical-card workflows.

## Decision

Use a Gradle multi-project build and keep the simulator as the primary development target.

The initial scaffold stays dependency-light:

- applet source module: `secureid-card-applet`
- simulator module: `card-simulator`
- Java APDU client module: `apdu-client-java`
- mock HSM module: `mock-hsm-key-service`
- Python personalization folder: `personalization-tool-python`

CAP generation will be added after the minimal applet and simulator tests exist. This keeps early learning focused on APDU behavior before adding JavaCard SDK converter details.

## Consequences

- The project can grow one reviewable phase at a time.
- The applet remains separated from normal host-side Java code.
- Simulator tests can run without a smart-card reader.
- Real-card deployment remains optional and documented separately.
- Later JavaCard build tasks must account for JavaCard SDK and JDK compatibility.
