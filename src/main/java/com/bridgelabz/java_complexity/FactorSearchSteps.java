/*
 * Medium: Compare the operation counts of checking every divisor of a
 * positive number and checking only up to its square root.
 */
package com.bridgelabz.java_complexity;

public class FactorSearchSteps {
    static int factorsFull(int number) {
        if (number < 1) {
            throw new IllegalArgumentException("Enter a positive number");
        }
        int count = 0;
        // Use the remainder to identify the values that satisfy the divisibility check.
        for (long divisor = 1; divisor <= number; divisor++) {
            // Count this divisor because it leaves no remainder.
            if (number % divisor == 0) {
                count++;
            }
        }
        return count;
    }

    static int[] factorsByPairs(int number) {
        if (number < 1) {
            throw new IllegalArgumentException("Enter a positive number");
        }
        int count = 0;
        int checks = 0;
        // Add a divisor and its partner together, counting a square root only once.
        for (int divisor = 1; divisor <= number / divisor; divisor++) {
            checks++;
            // Count this divisor because it leaves no remainder.
            if (number % divisor == 0) {
                count += divisor == number / divisor ? 1 : 2;
            }
        }
        return new int[]{count, checks};
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int number = 36;
        int[] result = factorsByPairs(number);
        assert result[0] == factorsFull(number) && result[0] == 9 && result[1] == 6;
        System.out.println("Factors: " + result[0] + ", checks: " + number + " vs " + result[1]);
    }
}
