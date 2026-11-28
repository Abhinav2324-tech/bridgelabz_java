/*
 * Medium: Reverse the words in text, treating Java whitespace as the
 * delimiter and joining the reversed words with one ASCII space.
 */
package com.bridgelabz.java_strings.Level_1;

public class ReverseWordOrder {
    static String reverse(String text) {
        StringBuilder result = new StringBuilder();
        int cursor = text.length();
        // Walk backward to find words, then append their characters in forward order.
        while (cursor > 0) {
            while (cursor > 0 && Character.isWhitespace(text.charAt(cursor - 1))) {
                cursor--;
            }
            int end = cursor;
            while (cursor > 0 && !Character.isWhitespace(text.charAt(cursor - 1))) {
                cursor--;
            }
            if (cursor < end) {
                if (!result.isEmpty()) {
                    result.append(' ');
                }
                result.append(text, cursor, end);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String result = reverse("  red\tgreen blue\n");
        assert result.equals("blue green red") && reverse("\t ").isEmpty();
        System.out.println(result);
    }
}
