/*
 * Medium: Find every starting position of a substring using character
 * comparisons, including overlapping matches.
 */
package com.bridgelabz.java_strings.Level_3;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class SearchWordPositions {
    static List<Integer> positions(String text, String word) {
        // Handle the word empty-value check before processing the input.
        if (word.isEmpty()) {
            throw new IllegalArgumentException("Search word must not be empty");
        }
        List<Integer> matches = new ArrayList<>();
        // Advance by one character after each attempt so overlaps are still checked.
        for (int start = 0; start + word.length() <= text.length(); start++) {
            int offset = 0;
            while (offset < word.length() && text.charAt(start + offset) == word.charAt(offset)) {
                offset++;
            }
            if (offset == word.length()) {
                matches.add(start);
            }
        }
        return matches;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the text and the search word on separate lines: ");
            System.out.println("Positions: " + positions(input.nextLine(), input.nextLine()));
            assert positions("banana", "ana").equals(List.of(1, 3));
        }
    }
}
