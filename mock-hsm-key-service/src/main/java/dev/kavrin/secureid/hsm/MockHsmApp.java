package dev.kavrin.secureid.hsm;

/**
 * Placeholder mock HSM entrypoint.
 *
 * <p>This project never uses production keys. The later mock HSM implementation
 * will derive deterministic test keys and write masked audit records for learning
 * and regression testing.</p>
 */
public final class MockHsmApp {
    private MockHsmApp() {
    }

    public static void main(String[] args) {
        System.out.println("SecureID mock HSM scaffold");
    }
}
