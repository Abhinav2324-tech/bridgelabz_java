/*
 * Medium: Check whether a nonnegative integer equals the sum of the
 * factorials of its digits. Handle zero as a single digit.
 */
package com.bridgelabz.java_control_flows.Level_3;

import java.util.Scanner;

public class StrongDigitNumber {
    static boolean isStrong(int number) {
        // Evaluate the conditions together before returning the decision.
        if (number < 0) {
            return false;
        }
        int remaining = number;
        int sum = 0;
        // A do-while loop processes the digit zero when the number is zero.
        do {
            // Take the remainder after dividing by ten to isolate the final digit.
            int digit = remaining % 10;
            int factorial = 1;
            // Multiply the running product by the factor for this step.
            for (int factor = 2; factor <= digit; factor++) {
                factorial *= factor;
            }
            sum += factorial;
            remaining /= 10;
        } while (remaining != 0);
        return sum == number;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            System.out.println("Strong number: " + isStrong(input.nextInt()));
            assert isStrong(145) && !isStrong(0);
        }
    }
}
