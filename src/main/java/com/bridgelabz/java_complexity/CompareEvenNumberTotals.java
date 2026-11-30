/*
 * Medium: Sum positive even numbers up to a limit. Compare a loop through the
 * even numbers and a constant-time formula.
 */
package com.bridgelabz.java_complexity;

public class CompareEvenNumberTotals {
    static long loopTotal(int limit) {
        long sum = 0;
        // Add each qualifying value to the running total.
        for (long even = 2; even <= limit; even += 2) {
            sum += even;
        }
        return sum;
    }

    static long formulaTotal(int limit) {
        // The sum of n positive even numbers is n times n plus one.
        long terms = Math.max(0, limit / 2);
        return terms * (terms + 1);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        assert loopTotal(11) == 30 && loopTotal(11) == formulaTotal(11);
        System.out.println("Loop: " + loopTotal(11) + ", formula: " + formulaTotal(11));
    }
}
