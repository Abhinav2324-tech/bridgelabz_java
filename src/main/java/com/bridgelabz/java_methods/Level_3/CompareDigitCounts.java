/*
 * Medium: Count each decimal digit in two nonnegative integers. Use a
 * separate method to decide whether the integers contain the same digits in
 * any order.
 */
package com.bridgelabz.java_methods.Level_3;

import java.util.Scanner;
import java.util.Arrays;

public class CompareDigitCounts {
    static int[] frequencies(int value) {
        // Reject the invalid input before it reaches the calculation.
        if (value < 0) {
            throw new IllegalArgumentException("Number must be nonnegative");
        }
        int[] counts = new int[10];
        // Process zero once, just as any other single digit.
        do {
            counts[value % 10]++;
            value /= 10;
        } while (value > 0);
        return counts;
    }

    static boolean sameDigits(int first, int second) {
        return Arrays.equals(frequencies(first), frequencies(second));
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter two nonnegative integers: ");
            System.out.println("Same digits: " + sameDigits(input.nextInt(), input.nextInt()));
            assert sameDigits(1202, 2210) && !sameDigits(11, 1);
        }
    }
}
