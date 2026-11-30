/*
 * Medium: Validate a 24-hour clock time in HH:mm form. Reject hours above 23
 * and minutes above 59.
 */
package com.bridgelabz.java_regex;

import java.util.regex.Pattern;

public class TimeFormatValidator {
    private static final Pattern FORMAT = Pattern.compile("([01][0-9]|2[0-3]):[0-5][0-9]");

    static boolean valid(String text) {
        // Match the entire value so extra characters make it invalid.
        return FORMAT.matcher(text).matches();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        assert valid("23:59") && !valid("24:00");
        System.out.println("23:59" + ": " + valid("23:59"));
        System.out.println("24:00" + ": " + valid("24:00"));
    }
}
