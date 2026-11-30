/*
 * Medium: Validate a six-digit postal code whose first digit is nonzero.
 */
package com.bridgelabz.java_regex;

import java.util.regex.Pattern;

public class PostalCodeValidator {
    private static final Pattern FORMAT = Pattern.compile("[1-9][0-9]{5}");

    static boolean valid(String text) {
        // Match the entire value so extra characters make it invalid.
        return FORMAT.matcher(text).matches();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        assert valid("560001") && !valid("060001");
        System.out.println("560001" + ": " + valid("560001"));
        System.out.println("060001" + ": " + valid("060001"));
    }
}
