/*
 * Medium: Use overloaded constructors for a host and optional port. Validate
 * the shared state in one constructor and default unspecified ports to 443.
 */
package com.bridgelabz.java_constructors.Level_1;

import java.util.Objects;

public class NetworkEndpoint {
    private final String host;
    private final int port;

    NetworkEndpoint(String host) {
        this(host, 443);
    }

    NetworkEndpoint(String host, int port) {
        String normalizedHost = Objects.requireNonNull(host).strip();
        // Both overloads delegate to the same canonical validation.
        if (normalizedHost.isEmpty() || normalizedHost.chars().anyMatch(Character::isWhitespace)
                || port < 1 || port > 65535) {
            throw new IllegalArgumentException("Invalid host or port");
        }
        this.host = normalizedHost;
        this.port = port;
    }

    public static void main(String[] args) {
        var standard = new NetworkEndpoint(" api.example.test ");
        var custom = new NetworkEndpoint("api.example.test", 8443);
        assert standard.host.equals(custom.host) && standard.port == 443 && custom.port == 8443;
        System.out.println(custom.host + ":" + custom.port);
    }
}
