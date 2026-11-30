/*
 * Medium: Use a comparator lambda to sort names from shortest to longest.
 * Break length ties using alphabetical order.
 */
package com.bridgelabz.java_lambdas;

import java.util.List;
import java.util.ArrayList;

public class SortNamesByLength {
    static List<String> sort(List<String> names) {
        List<String> result = new ArrayList<>(names);
        // Compare alphabetically only when two names have equal length.
        result.sort((first, second) -> {
            int length = Integer.compare(first.length(), second.length());
            return length != 0 ? length : first.compareTo(second);
        });
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var names = sort(List.of("Mira", "Anu", "Ravi", "Jo"));
        assert names.equals(List.of("Jo", "Anu", "Mira", "Ravi"));
        System.out.println(names);
    }
}
