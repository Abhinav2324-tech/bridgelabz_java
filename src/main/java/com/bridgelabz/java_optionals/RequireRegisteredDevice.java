/*
 * Resolve a device from a registry for a required operation and raise an
 * error containing the device ID if the lookup fails.
 */
package com.bridgelabz.java_optionals;

import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

public class RequireRegisteredDevice {
    static String hostname(Map<String, String> registry, String deviceId) {
        // Construct the exception only on the missing-device path.
        return Optional.ofNullable(registry.get(deviceId))
                .orElseThrow(() -> new NoSuchElementException("Unregistered device: " + deviceId));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var registry = Map.of("D1", "gateway-1");
        var result = hostname(registry, "D1");
        assert result.equals("gateway-1");
        try {
            hostname(registry, "D2");
            throw new AssertionError("Expected a missing-device error");
        } catch (NoSuchElementException exception) {
            assert exception.getMessage().equals("Unregistered device: D2");
        }
        System.out.println(result);
    }
}
