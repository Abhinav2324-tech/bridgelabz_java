/*
 * Medium: Count uppercase letters, lowercase letters, digits, spaces and
 * other characters in a line. Print the five totals.
 */
package com.bridgelabz.java_strings.Level_2;

import java.util.Scanner;
import java.util.Arrays;

public class CharacterTypeTotals {
    static int[] count(String text) {
        int[] totals = new int[5];
        // Check each category in order so a character is counted at most once.
        for (char value : text.toCharArray()) {
            if (Character.isUpperCase(value)) {
                totals[0]++;
            } else if (Character.isLowerCase(value)) {
                totals[1]++;
            } else if (Character.isDigit(value)) {
                totals[2]++;
            } else if (Character.isWhitespace(value)) {
                totals[3]++;
            } else {
                totals[4]++;
            }
        }
        return totals;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a line: ");
            int[] totals = count(input.nextLine());
            String[] labels = {"Uppercase", "Lowercase", "Digits", "Whitespace", "Other"};
            for (int index = 0; index < labels.length; index++) {
                System.out.println(labels[index] + ": " + totals[index]);
            }
            assert Arrays.equals(count("Ab 3!"), new int[]{1, 1, 1, 1, 1});
        }
    }
}
