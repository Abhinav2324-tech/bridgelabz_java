/*
 * Medium: Reverse the letters in every word while preserving word order and
 * the original whitespace.
 */
package com.bridgelabz.java_strings.Level_3;

import java.util.Scanner;

public class ReverseWordsInPlace {
    static String reverseWords(String text) {
        char[] letters = text.toCharArray();
        int start = 0;
        // At every boundary, reverse only the span since the previous boundary.
        for (int index = 0; index <= letters.length; index++) {
            if (index == letters.length || Character.isWhitespace(letters[index])) {
                for (int left = start, right = index - 1; left < right; left++, right--) {
                    char saved = letters[left];
                    letters[left] = letters[right];
                    letters[right] = saved;
                }
                start = index + 1;
            }
        }
        return new String(letters);
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a line: ");
            System.out.println(reverseWords(input.nextLine()));
            assert reverseWords("one  two\t").equals("eno  owt\t");
        }
    }
}
