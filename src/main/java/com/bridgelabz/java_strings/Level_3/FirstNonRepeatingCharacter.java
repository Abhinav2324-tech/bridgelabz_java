/*
 * Implements the first non repeating character exercise and shows how its
 * operations process the input.
 */
package com.bridgelabz.java_strings.Level_3;
/*
 * This program finds the first non-repeating character in a given string.
 * It uses an array of size 256 to store the frequency of each ASCII character.
 * It then checks the characters in order to find the first character occurring only once.
 * Finally, it displays the first non-repeating character.
 */

import java.util.Scanner;

public class FirstNonRepeatingCharacter {

    public static char findFirstNonRepeating(String text) {

        // Walk the string by position to examine each character needed for the result.
        int[] frequency = new int[256];

        for (int i = 0; i < text.length(); i++) {
            frequency[text.charAt(i)]++;
        }

        for (int i = 0; i < text.length(); i++) {

            if (frequency[text.charAt(i)] == 1) {
                return text.charAt(i);
            }
        }

        return '\0';
    }

    public static void main(String[] args) {

        // Open the console input used by this example.
        Scanner input = new Scanner(System.in);

        System.out.println("Enter the text:");
        String text = input.nextLine();

        char result = findFirstNonRepeating(text);

        if (result != '\0') {
            System.out.println("First non-repeating character = " + result);
        }
        else {
            System.out.println("No non-repeating character found.");
        }

        input.close();
    }
}
