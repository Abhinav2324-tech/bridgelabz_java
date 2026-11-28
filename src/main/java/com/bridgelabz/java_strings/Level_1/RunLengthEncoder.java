/*
 * Medium: Encode consecutive repeated characters as character-count tokens.
 * Restrict input to letters so tokens stay unambiguous.
 */
package com.bridgelabz.java_strings.Level_1;

public class RunLengthEncoder {
    static String encode(String input) {
        StringBuilder result = new StringBuilder();
        int index = 0;
        // Scan one complete run before emitting its character and length.
        while (index < input.length()) {
            char current = input.charAt(index);
            if (!Character.isLetter(current)) {
                throw new IllegalArgumentException("Expected letters only");
            }
            int end = index + 1;
            while (end < input.length() && input.charAt(end) == current) {
                end++;
            }
            result.append(current).append(end - index);
            index = end;
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String result = encode("aaabCC");
        assert result.equals("a3b1C2") && encode("").isEmpty();
        System.out.println(result);
    }
}
