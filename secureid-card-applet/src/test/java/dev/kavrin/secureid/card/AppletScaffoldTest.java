package dev.kavrin.secureid.card;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class AppletScaffoldTest {
    @Test
    void appletModuleIsReadyForJavaCardSource() {
        assertTrue(true, "The applet module should participate in the Gradle test lifecycle.");
    }
}
