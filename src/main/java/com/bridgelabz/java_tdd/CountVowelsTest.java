/*
 * Medium: Write a vowel-counting method and use JUnit to test mixed-case
 * input, text with punctuation and strings with no vowels.
 */
package com.bridgelabz.java_tdd;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class CountVowelsTest {
    static int count(String text) {
        int count = 0;
        // Convert each letter to lowercase before checking the five vowels.
        for (char character : text.toCharArray()) {
            if ("aeiou".indexOf(Character.toLowerCase(character)) >= 0) {
                count++;
            }
        }
        return count;
    }

    @Test
    void countsUppercaseAndLowercaseVowels() {
        Assertions.assertEquals(5, count("Java, IDEA"));
        Assertions.assertEquals(5, count("AEIOU"));
    }

    @Test
    void ignoresDigitsPunctuationAndMissingVowels() {
        Assertions.assertEquals(0, count("Rhythm! 42"));
        Assertions.assertEquals(0, count(""));
    }
}
