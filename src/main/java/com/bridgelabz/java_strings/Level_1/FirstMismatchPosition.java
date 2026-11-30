/*
 * Medium: Compare two lines and report the first zero-based difference,
 * including unequal lengths. Return -1 if both lines are equal.
 */
package com.bridgelabz.java_strings.Level_1;

import java.util.Scanner;

public class FirstMismatchPosition {
    static int mismatch(String first, String second) {
        int commonLength = Math.min(first.length(), second.length());
        // Look for a difference inside the overlap before checking lengths.
        for (int index = 0; index < commonLength; index++) {
            if (first.charAt(index) != second.charAt(index)) {
                return index;
            }
        }
        return first.length() == second.length() ? -1 : commonLength;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter two lines: ");
            System.out.println("First mismatch: " + mismatch(input.nextLine(), input.nextLine()));
            assert mismatch("book", "boot") == 3 && mismatch("book", "books") == 4;
            assert mismatch("java", "java") == -1;
        }
    }
}
