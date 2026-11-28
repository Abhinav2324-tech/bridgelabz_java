/*
 * Medium: Convert values from 1 to 3999 into canonical Roman numerals and
 * reject noncanonical input during decoding.
 */
package com.bridgelabz.java_methods.Level_3;

public class RomanNumeralCodec {
    private static final int[] VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    static String encode(int number) {
        if (number < 1 || number > 3999) {
            throw new IllegalArgumentException("Expected a value from 1 to 3999");
        }
        StringBuilder result = new StringBuilder();
        // Take the largest legal symbol that fits, including subtractive pairs.
        for (int index = 0; index < VALUES.length; index++) {
            while (number >= VALUES[index]) {
                result.append(SYMBOLS[index]);
                number -= VALUES[index];
            }
        }
        return result.toString();
    }

    static int decode(String roman) {
        if (roman.length() > 15) {
            throw new IllegalArgumentException("Noncanonical numeral");
        }
        int value = 0;
        int offset = 0;
        for (int index = 0; index < VALUES.length; index++) {
            while (roman.startsWith(SYMBOLS[index], offset)) {
                offset += SYMBOLS[index].length();
                value += VALUES[index];
            }
        }
        // Round-trip the parsed value to reject illegal repetitions and ordering.
        if (offset != roman.length() || !encode(value).equals(roman)) {
            throw new IllegalArgumentException("Noncanonical numeral");
        }
        return value;
    }

    public static void main(String[] args) {
        String result = encode(1994);
        assert result.equals("MCMXCIV") && decode(result) == 1994;
        try {
            decode("IIII");
            throw new AssertionError("Expected rejection");
        } catch (IllegalArgumentException expected) {
            System.out.println(result);
        }
    }
}
