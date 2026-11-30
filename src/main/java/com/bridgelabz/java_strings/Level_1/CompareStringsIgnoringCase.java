/*
 * Medium: Compare two strings character by character without using
 * equalsIgnoreCase. Return false for different lengths.
 */
package com.bridgelabz.java_strings.Level_1;

import java.util.Scanner;

public class CompareStringsIgnoringCase {
    static boolean same(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        // Compare one matching position at a time with the same capitalization.
        for (int index = 0; index < first.length(); index++) {
            // Reject the match as soon as the compared characters differ.
            if (Character.toLowerCase(first.charAt(index)) != Character.toLowerCase(second.charAt(index))) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter two lines: ");
            System.out.println("Match: " + same(input.nextLine(), input.nextLine()));
            assert same("JaVa", "JAVA") && !same("Java", "Java!");
        }
    }
}
