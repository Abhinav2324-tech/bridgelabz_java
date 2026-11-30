/*
 * Find the first usable customer email after stripping whitespace and
 * normalizing its case. Use a placeholder when every candidate is unusable.
 */
package com.bridgelabz.java_optionals;

import java.util.Arrays;
import java.util.Locale;
import java.util.Optional;

public class NormalizeCustomerEmail {
    static String preferredEmail(String... candidates) {
        // Flattening Optional instances removes null, blank, and malformed entries before findFirst.
        return Arrays.stream(candidates).map(address -> Optional.ofNullable(address)
                        .map(String::strip).filter(value -> value.matches("[^@\\s]+@[^@\\s]+"))
                        .map(value -> value.toLowerCase(Locale.ROOT)))
                .flatMap(Optional::stream).findFirst().orElse("email unavailable");
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = preferredEmail(null, "  ", "bad address", "  Learner@Example.org ", "other@example.org");
        assert result.equals("learner@example.org");
        assert preferredEmail().equals("email unavailable");
        System.out.println(result);
    }
}
