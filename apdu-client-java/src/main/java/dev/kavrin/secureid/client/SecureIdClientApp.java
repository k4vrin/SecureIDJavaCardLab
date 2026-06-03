package dev.kavrin.secureid.client;

/**
 * Placeholder CLI entrypoint.
 *
 * <p>The real client will build APDUs, send them through a simulator or smart-card
 * reader transport, and print decoded status words. Keeping this entrypoint small
 * makes it easy to replace the placeholder without changing Gradle commands.</p>
 */
public final class SecureIdClientApp {
    private SecureIdClientApp() {
    }

    public static void main(String[] args) {
        System.out.println("SecureID APDU client scaffold");
    }
}
