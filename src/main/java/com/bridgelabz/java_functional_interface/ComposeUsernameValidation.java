/*
 * Build a username rule from reusable predicates and return all names
 * that satisfy the combined rule.
 */
package com.bridgelabz.java_functional_interface;

import java.util.List;
import java.util.function.Predicate;

public class ComposeUsernameValidation {
    static List<String> validNames(List<String> candidates) {
        Predicate<String> lengthIsValid = name -> name.length() >= 4 && name.length() <= 12;
        Predicate<String> formatIsValid = name -> name.matches("[a-z][a-z0-9_]*");
        Predicate<String> isReserved = name -> name.equals("admin") || name.equals("root");

        // and short-circuits when an earlier rule fails, while negate excludes reserved names.
        var accepted = lengthIsValid.and(formatIsValid).and(isReserved.negate());
        // Collect the processed values into the list returned by this operation.
        return candidates.stream().filter(accepted).toList();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = validNames(List.of("a", "root", "ravi_2", "Asha", "maya9", "_team", "admin"));
        assert result.equals(List.of("ravi_2", "maya9"));
        System.out.println(result);
    }
}
