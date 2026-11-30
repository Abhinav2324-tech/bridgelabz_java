/*
 * Medium: Use a regular expression to remove phone-number spaces and hyphens.
 * Check that the resulting value contains ten digits.
 */
package com.bridgelabz.java_regex;

public class NormalizePhoneSeparators {
    static String normalize(String phone) {
        // Remove only the supported separators, leaving any invalid characters for validation.
        String digits = phone.replaceAll("[\\s-]", "");
        if (!digits.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Enter ten phone digits");
        }
        return digits;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        String result = normalize("98765- 43210");
        assert result.equals("9876543210");
        System.out.println(result);
    }
}
