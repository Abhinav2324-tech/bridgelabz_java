/*
 * Medium: Check for duplicate integers using nested comparisons and a set.
 * Compare the number of checks made for the same input.
 */
package com.bridgelabz.java_complexity;

import java.util.HashSet;
import java.util.Set;

public class DuplicateCheckComparison {
    static int pairChecks(int[] numbers) {
        int checks = 0;
        // Stop after the first equality is found.
        for (int first = 0; first < numbers.length; first++) {
            for (int second = first + 1; second < numbers.length; second++) {
                checks++;
                if (numbers[first] == numbers[second]) {
                    return checks;
                }
            }
        }
        return checks;
    }

    static int setChecks(int[] numbers) {
        Set<Integer> seen = new HashSet<>();
        int checks = 0;
        // Visit each number in the numbers.
        for (int number : numbers) {
            checks++;
            if (!seen.add(number)) {
                return checks;
            }
        }
        return checks;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[] values = {1, 2, 3, 4, 5, 5};
        assert pairChecks(values) == 15 && setChecks(values) == 6;
        System.out.println("Pair comparisons: " + pairChecks(values) + ", set insert attempts: " + setChecks(values));
    }
}
