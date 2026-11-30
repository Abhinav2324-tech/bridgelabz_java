/*
 * Medium: Validate usernames that start with a letter and have 5 to 12
 * characters, allowing letters, digits and underscores after the first
 * letter.
 */
package com.bridgelabz.java_regex;

import java.util.regex.Pattern;

public class UsernameFormatValidator {
    private static final Pattern FORMAT = Pattern.compile("[A-Za-z][A-Za-z0-9_]{4,11}");

    static boolean valid(String text) {
        // Match the entire value so extra characters make it invalid.
        return FORMAT.matcher(text).matches();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        assert valid("Anu_21") && !valid("1Anu_21");
        System.out.println("Anu_21" + ": " + valid("Anu_21"));
        System.out.println("1Anu_21" + ": " + valid("1Anu_21"));
    }
}
