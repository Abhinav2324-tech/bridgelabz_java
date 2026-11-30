/*
 * Medium: Validate IDs made of STU- followed by four digits and one uppercase
 * section letter.
 */
package com.bridgelabz.java_regex;

import java.util.regex.Pattern;

public class StudentIdValidator {
    private static final Pattern FORMAT = Pattern.compile("STU-[0-9]{4}[A-Z]");

    static boolean valid(String text) {
        // Match the entire value so extra characters make it invalid.
        return FORMAT.matcher(text).matches();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        assert valid("STU-1023B") && !valid("STU-102B");
        System.out.println("STU-1023B" + ": " + valid("STU-1023B"));
        System.out.println("STU-102B" + ": " + valid("STU-102B"));
    }
}
