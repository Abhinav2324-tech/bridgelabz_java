/*
 * Medium: Display the perfect numbers from 2 through a supplied upper limit.
 * A number is perfect when its proper divisors add up to it.
 */
package com.bridgelabz.java_control_flows.Level_3;

import java.util.Scanner;

public class PerfectNumberRange {
    static boolean isPerfect(int number) {
        // Evaluate the conditions together before returning the decision.
        int sum = 1;
        // The number itself is excluded, so stop at half its value.
        for (int divisor = 2; divisor <= number / 2; divisor++) {
            // Use the zero remainder to identify an exact divisor.
            if (number % divisor == 0) {
                sum += divisor;
            }
        }
        return number > 1 && sum == number;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the upper limit: ");
            int limit = input.nextInt();
            for (long number = 2; number <= limit; number++) {
                if (isPerfect((int) number)) {
                    System.out.print(number + " ");
                }
            }
            System.out.println();
            assert isPerfect(28) && !isPerfect(12);
        }
    }
}
