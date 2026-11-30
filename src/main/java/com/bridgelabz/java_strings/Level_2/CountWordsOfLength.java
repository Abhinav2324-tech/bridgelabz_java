/*
 * Medium: Split a line into whitespace-delimited words and count those with a
 * requested length. Match the requested length exactly.
 */
package com.bridgelabz.java_strings.Level_2;

import java.util.Scanner;

public class CountWordsOfLength {
    static int count(String text, int length) {
        // Reject the invalid input before it reaches the calculation.
        if (length <= 0) {
            throw new IllegalArgumentException("Word length must be positive");
        }
        int result = 0;
        // Count only complete words of the given length.
        for (String word : text.strip().split("\\s+")) {
            if (word.length() == length) {
                result++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a line and a word length: ");
            String text = input.nextLine();
            System.out.println("Matches: " + count(text, input.nextInt()));
            assert count("pen bag book", 3) == 2;
        }
    }
}
