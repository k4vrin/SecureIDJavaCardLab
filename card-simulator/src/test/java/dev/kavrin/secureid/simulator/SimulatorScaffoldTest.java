package dev.kavrin.secureid.simulator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SimulatorScaffoldTest {
    @Test
    void simulatorModuleIsReadyForApduRegressionTests() {
        assertTrue(true, "The simulator module should participate in the Gradle test lifecycle.");
    }
}
