/*
 * Medium: Write a method to find the greatest common factor of two positive
 * integers and use it in another method to find their least common multiple.
 */
package com.bridgelabz.java_methods.Level_2;

import java.util.Scanner;

public class GreatestCommonFactor {
    static int greatestFactor(int a, int b) {
        if (a <= 0 || b <= 0) {
            throw new IllegalArgumentException("Numbers must be positive");
        }
        // Each remainder replaces the smaller part of the problem.
        while (b != 0) {
            // Use the remainder to find the amount left after making whole groups.
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    static long leastMultiple(int a, int b) {
        return (long) (a / greatestFactor(a, b)) * b;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter two positive integers: ");
            int a = input.nextInt();
            int b = input.nextInt();
            System.out.println("GCF: " + greatestFactor(a, b));
            System.out.println("LCM: " + leastMultiple(a, b));
            assert greatestFactor(12, 18) == 6 && leastMultiple(12, 18) == 36;
        }
    }
}
