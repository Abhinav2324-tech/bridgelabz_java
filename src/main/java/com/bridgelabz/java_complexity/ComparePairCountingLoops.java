/*
 * Medium: Count how many unordered pairs can be made from n items. Compare a
 * nested loop with a direct formula.
 */
package com.bridgelabz.java_complexity;

public class ComparePairCountingLoops {
    static long nested(int count) {
        long pairs = 0;
        // Start the second index after the first to count each pair once.
        for (int first = 0; first < count; first++) {
            for (int second = first + 1; second < count; second++) {
                pairs++;
            }
        }
        return pairs;
    }

    static long direct(int count) {
        // Reject the invalid input before it reaches the calculation.
        if (count < 0) {
            throw new IllegalArgumentException("Count must be nonnegative");
        }
        return (long) count * (count - 1) / 2;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int count = 10;
        assert nested(count) == direct(count) && direct(count) == 45;
        System.out.println("Nested: " + nested(count) + ", direct: " + direct(count));
    }
}
