/*
 * Medium: Remove leading and trailing whitespace and replace internal
 * whitespace runs with one space, using a loop.
 */
package com.bridgelabz.java_strings.Level_2;

import java.util.Scanner;

public class ShortenRepeatedSpaces {
    static String normalize(String text) {
        StringBuilder result = new StringBuilder();
        boolean pendingSpace = false;
        // Add a pending space only after seeing another word character.
        for (char value : text.toCharArray()) {
            if (Character.isWhitespace(value)) {
                pendingSpace = !result.isEmpty();
            } else {
                if (pendingSpace) {
                    result.append(' ');
                    pendingSpace = false;
                }
                result.append(value);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a line: ");
            System.out.println(normalize(input.nextLine()));
            assert normalize("  two\t  words  ").equals("two words");
        }
    }
}
