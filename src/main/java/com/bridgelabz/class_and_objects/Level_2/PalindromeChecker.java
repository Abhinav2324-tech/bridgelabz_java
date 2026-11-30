/*
 * Checks whether the supplied text reads the same in both directions.
 */
package com.bridgelabz.class_and_objects.Level_2;
/*
This program creates a PalindromeChecker class with text as an attribute.
It checks whether the given text is a palindrome and displays
the result to the user.
*/

import java.util.Scanner;

public class PalindromeChecker {

    private String text;

    public PalindromeChecker(String text) {
        // Store the values needed by the palindrome checker.
        this.text = text;
    }

    public boolean isPalindrome() {

        // Evaluate the conditions together before returning the decision.
        String reverse = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reverse = reverse + text.charAt(i);
        }

        return text.equalsIgnoreCase(reverse);
    }

    public void displayResult() {
        if (isPalindrome()) {
            System.out.println(text + " is a palindrome.");
        } else {
            System.out.println(text + " is not a palindrome.");
        }
    }

    public static void main(String[] args) {

        // Open the console input used by this example.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a string:");
        String text = input.nextLine();

        PalindromeChecker checker = new PalindromeChecker(text);

        checker.displayResult();

        input.close();
    }
}