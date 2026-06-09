package dev.kavrin.secureid.client;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ClientScaffoldTest {
    @Test
    void printsUsageWhenNoCommandIsProvided() {
        ByteArrayOutputStream stdout = new ByteArrayOutputStream();
        ByteArrayOutputStream stderr = new ByteArrayOutputStream();

        int exitCode = new SecureIdClientApp(
            new PrintStream(stdout, true, StandardCharsets.UTF_8),
            new PrintStream(stderr, true, StandardCharsets.UTF_8)
        ).run(new String[0]);

        assertEquals(0, exitCode);
        assertTrue(stdout.toString(StandardCharsets.UTF_8).contains("Usage: secureid-client <command> [options]"));
        assertEquals("", stderr.toString(StandardCharsets.UTF_8));
    }

    @Test
    void rejectsUnknownCommandWithUsageError() {
        ByteArrayOutputStream stdout = new ByteArrayOutputStream();
        ByteArrayOutputStream stderr = new ByteArrayOutputStream();

        int exitCode = new SecureIdClientApp(
            new PrintStream(stdout, true, StandardCharsets.UTF_8),
            new PrintStream(stderr, true, StandardCharsets.UTF_8)
        ).run(new String[] { "select" });

        assertEquals(2, exitCode);
        assertEquals("", stdout.toString(StandardCharsets.UTF_8));
        assertTrue(stderr.toString(StandardCharsets.UTF_8).contains("Unknown command: select"));
        assertTrue(stderr.toString(StandardCharsets.UTF_8).contains("Usage: secureid-client <command> [options]"));
    }
}
