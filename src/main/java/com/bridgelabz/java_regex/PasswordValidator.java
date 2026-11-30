/*
 * Checks whether a password matches the exercise's format rules.
 */
package com.bridgelabz.java_regex;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class PasswordValidator {

    public static boolean isValidPassword(String password) {

        // Evaluate the conditions together before returning the decision.
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!])\\S{8,}$";

        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(password);

        return matcher.matches();
    }

    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        String password = "abghAGH#$%12g";

        if (isValidPassword(password)) {
            System.out.println("Valid password");
        } else {
            System.out.println("Invalid password");
        }
    }
}
