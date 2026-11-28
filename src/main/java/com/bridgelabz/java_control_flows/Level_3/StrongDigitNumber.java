/*
 * Medium: Check whether a nonnegative integer equals the sum of the
 * factorials of its digits. Handle zero as a single digit.
 */
package com.bridgelabz.java_control_flows.Level_3;

import java.util.Scanner;

public class StrongDigitNumber {
    static boolean isStrong(int number) {
        if (number < 0) {
            return false;
        }
        int remaining = number;
        int sum = 0;
        // A do-while loop processes the digit zero when the number is zero.
        do {
            int digit = remaining % 10;
            int factorial = 1;
            for (int factor = 2; factor <= digit; factor++) {
                factorial *= factor;
            }
            sum += factorial;
            remaining /= 10;
        } while (remaining != 0);
        return sum == number;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            System.out.println("Strong number: " + isStrong(input.nextInt()));
            assert isStrong(145) && !isStrong(0);
        }
    }
}
