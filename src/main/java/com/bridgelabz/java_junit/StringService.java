/*
 * Provides the simple string operations used by the companion unit tests.
 */
package com.bridgelabz.java_junit;

public class StringService {

    public String toUpperCase(String text) {

        // Reject the operation when the text is missing.
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }

        return text.toUpperCase();
    }

    public int getLength(String text) {

        // Reject the operation when the text is missing.
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }

        return text.length();
    }

    public String reverse(String text) {

        // Reject the operation when the text is missing.
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }

        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed = reversed + text.charAt(i);
        }

        return reversed;
    }
}