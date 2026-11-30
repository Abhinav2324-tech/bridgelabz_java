/*
 * Medium: Find the letters shared by two words, ignoring case and printing
 * each common ASCII letter only once in alphabetical order.
 */
package com.bridgelabz.java_strings.Level_3;

import java.util.Scanner;

public class CommonLettersOfTwoWords {
    static boolean[] collect(String text) {
        boolean[] present = new boolean[26];
        for (char character : text.toCharArray()) {
            char letter = Character.toLowerCase(character);
            if (letter >= 'a' && letter <= 'z') {
                present[letter - 'a'] = true;
            }
        }
        return present;
    }

    static String common(String first, String second) {
        boolean[] left = collect(first);
        boolean[] right = collect(second);
        StringBuilder result = new StringBuilder();
        // Add a letter only when both words marked its position.
        for (int index = 0; index < left.length; index++) {
            if (left[index] && right[index]) {
                result.append((char) ('a' + index));
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter two words: ");
            System.out.println("Common letters: " + common(input.next(), input.next()));
            assert common("Book", "Bamboo").equals("bo");
        }
    }
}
