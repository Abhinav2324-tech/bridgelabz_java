/*
 * Medium: Find the most frequent letter ignoring case. When frequencies tie,
 * keep the alphabetically first ASCII letter.
 */
package com.bridgelabz.java_strings.Level_3;

import java.util.Scanner;

public class MostFrequentLetter {
    static char mostFrequent(String text) {
        int[] counts = new int[26];
        for (char character : text.toCharArray()) {
            char letter = Character.toLowerCase(character);
            if (letter >= 'a' && letter <= 'z') {
                counts[letter - 'a']++;
            }
        }
        int best = -1;
        // Scan in alphabetical order and replace the result only for a higher count.
        for (int index = 0; index < counts.length; index++) {
            if (counts[index] > 0 && (best < 0 || counts[index] > counts[best])) {
                best = index;
            }
        }
        return best < 0 ? '-' : (char) ('a' + best);
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a line: ");
            System.out.println("Most frequent: " + mostFrequent(input.nextLine()));
            assert mostFrequent("BBaa!") == 'a' && mostFrequent("123") == '-';
        }
    }
}
