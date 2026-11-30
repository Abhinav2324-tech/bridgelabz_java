/*
 * Medium: Find the longest word using a loop that treats whitespace as a
 * delimiter. Keep the first word when lengths tie.
 */
package com.bridgelabz.java_strings.Level_2;

import java.util.Scanner;

public class LongestWordInSentence {
    static String longest(String text) {
        String best = "";
        int start = 0;
        // When a delimiter is reached, compare the completed word.
        for (int index = 0; index <= text.length(); index++) {
            if (index == text.length() || Character.isWhitespace(text.charAt(index))) {
                if (index - start > best.length()) {
                    best = text.substring(start, index);
                }
                start = index + 1;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a sentence: ");
            System.out.println("Longest word: " + longest(input.nextLine()));
            assert longest("   blue  green yellow  purple").equals("yellow");
        }
    }
}
