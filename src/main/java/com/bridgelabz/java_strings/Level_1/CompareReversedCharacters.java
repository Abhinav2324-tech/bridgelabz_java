/*
 * Medium: Reverse a line using a char array and compare the result with the
 * built-in StringBuilder reverse method for ordinary text.
 */
package com.bridgelabz.java_strings.Level_1;

import java.util.Scanner;

public class CompareReversedCharacters {
    static String reverse(String text) {
        char[] reversed = new char[text.length()];
        // Read characters from right to left and write them from left to right.
        for (int index = 0; index < text.length(); index++) {
            reversed[index] = text.charAt(text.length() - 1 - index);
        }
        return new String(reversed);
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a line: ");
            String text = input.nextLine();
            String result = reverse(text);
            System.out.println(result);
            System.out.println("Same as built-in: " + result.contentEquals(new StringBuilder(text).reverse()));
            assert reverse("java").equals("avaj");
        }
    }
}
