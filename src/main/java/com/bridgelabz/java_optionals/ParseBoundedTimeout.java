/*
 * Parse an optional timeout setting and return a value only when the
 * input is an integer within the supported range of 1 to 120 seconds.
 */
package com.bridgelabz.java_optionals;

import java.util.Optional;

public class ParseBoundedTimeout {
    static Optional<Integer> parseInteger(String text) {
        // Parse int using the supplied values.
        try {
            return Optional.of(Integer.parseInt(text));
        } catch (NumberFormatException exception) {
            return Optional.empty();
        }
    }

    static Optional<Integer> timeoutSeconds(String setting) {
        // flatMap combines the Optional returned by parsing with the outer lookup.
        return Optional.ofNullable(setting).map(String::strip)
                .flatMap(ParseBoundedTimeout::parseInteger)
                .filter(seconds -> seconds >= 1 && seconds <= 120);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = timeoutSeconds(" 90 ");
        assert result.orElseThrow() == 90;
        assert timeoutSeconds("9999999999999").isEmpty();
        assert timeoutSeconds("121").isEmpty();
        assert timeoutSeconds(null).isEmpty();
        System.out.println(result);
    }
}
