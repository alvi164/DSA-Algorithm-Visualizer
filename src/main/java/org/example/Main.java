package org.example;

/**
 * Convenience entry point that delegates to {@link Launch}, the real
 * application launcher configured in {@code pom.xml}.
 *
 * <p>This file previously used the Java 25 compact-source form
 * ({@code static void main()} with {@code IO.println}), which does not
 * compile on the project's JDK 21 baseline, so it is now a plain
 * Java 21-compatible class.
 */
public class Main {
    public static void main(String[] args) {
        Launch.main(args);
    }
}
