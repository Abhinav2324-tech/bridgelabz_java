/*
 * Medium: Build uppercase initials from the first letter of each part of a
 * full name, ignoring repeated spaces.
 */
package com.bridgelabz.java_strings.Level_2;

import java.util.Scanner;

public class InitialsFromFullName {
    static String initials(String name) {
        StringBuilder result = new StringBuilder();
        boolean start = true;
        // The first nonspace character after any separator starts a name part.
        for (char character : name.toCharArray()) {
            if (Character.isWhitespace(character)) {
                start = true;
            } else if (start) {
                result.append(Character.toUpperCase(character));
                start = false;
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a full name: ");
            System.out.println("Initials: " + initials(input.nextLine()));
            assert initials("  anu kumari  rao").equals("AKR");
        }
    }
}
