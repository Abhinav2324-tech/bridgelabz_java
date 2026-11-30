/*
 * Medium: Replace all occurrences of one character in a line without calling
 * String.replace. Count replacements as you build the new text.
 */
package com.bridgelabz.java_strings.Level_1;

import java.util.Scanner;

public class ManualCharacterReplacement {
    static String replaceCharacter(String text, char oldChar, char newChar) {
        StringBuilder result = new StringBuilder();
        // Copy each original character unless it equals the target.
        for (int index = 0; index < text.length(); index++) {
            char current = text.charAt(index);
            result.append(current == oldChar ? newChar : current);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter text, the old character and the new character: ");
            String text = input.nextLine();
            char oldChar = input.next().charAt(0);
            char newChar = input.next().charAt(0);
            String result = replaceCharacter(text, oldChar, newChar);
            int changed = 0;
            for (int index = 0; index < text.length(); index++) {
                if (text.charAt(index) != result.charAt(index)) {
                    changed++;
                }
            }
            System.out.println(result + " (" + changed + " changed)");
            assert replaceCharacter("banana", 'a', 'o').equals("bonono");
        }
    }
}
