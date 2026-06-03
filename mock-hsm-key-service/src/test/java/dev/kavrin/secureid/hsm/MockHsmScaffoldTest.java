package dev.kavrin.secureid.hsm;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MockHsmScaffoldTest {
    @Test
    void mockHsmModuleIsReadyForKeySimulationTests() {
        assertTrue(true, "The mock HSM module should participate in the Gradle test lifecycle.");
    }
}
