package dev.kavrin.secureid.client;

import java.io.PrintStream;
import java.util.Arrays;

/**
 * CLI entrypoint for host-side SecureID APDU workflows.
 */
public final class SecureIdClientApp {
    private static final int EXIT_SUCCESS = 0;
    private static final int EXIT_USAGE = 2;

    private final PrintStream out;
    private final PrintStream err;

    SecureIdClientApp(PrintStream out, PrintStream err) {
        this.out = out;
        this.err = err;
    }

    public static void main(String[] args) {
        int exitCode = new SecureIdClientApp(System.out, System.err).run(args);
        if (exitCode != EXIT_SUCCESS) {
            System.exit(exitCode);
        }
    }

    int run(String[] args) {
        if (args.length == 0 || isHelp(args[0])) {
            printUsage(out);
            return EXIT_SUCCESS;
        }

        if ("version".equals(args[0]) || "--version".equals(args[0])) {
            out.println("SecureID APDU client 0.1.0-SNAPSHOT");
            return EXIT_SUCCESS;
        }

        err.printf("Unknown command: %s%n%n", args[0]);
        printUsage(err);
        return EXIT_USAGE;
    }

    private static boolean isHelp(String value) {
        return Arrays.asList("help", "-h", "--help").contains(value);
    }

    private static void printUsage(PrintStream stream) {
        stream.println("Usage: secureid-client <command> [options]");
        stream.println();
        stream.println("Commands:");
        stream.println("  help       Show this help text.");
        stream.println("  version    Show client version.");
        stream.println();
        stream.println("APDU commands will be added in later Phase 7 steps.");
    }
}
