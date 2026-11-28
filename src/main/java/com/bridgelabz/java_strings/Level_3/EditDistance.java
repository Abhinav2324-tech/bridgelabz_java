/*
 * Medium: Calculate the minimum insertions, deletions, and substitutions
 * needed to transform one string into another, using one previous DP row.
 */
package com.bridgelabz.java_strings.Level_3;

public class EditDistance {
    static int distance(String first, String second) {
        int[] previous = new int[second.length() + 1];
        for (int col = 0; col < previous.length; col++) {
            previous[col] = col;
        }
        // Each cell compares prefixes and picks the cheapest valid edit.
        for (int row = 1; row <= first.length(); row++) {
            int[] current = new int[previous.length];
            current[0] = row;
            for (int col = 1; col < current.length; col++) {
                int substitution = previous[col - 1]
                        + (first.charAt(row - 1) == second.charAt(col - 1) ? 0 : 1);
                current[col] = Math.min(substitution, 1 + Math.min(previous[col], current[col - 1]));
            }
            previous = current;
        }
        return previous[second.length()];
    }

    public static void main(String[] args) {
        int result = distance("kitten", "sitting");
        assert result == 3 && distance("", "java") == 4 && distance("same", "same") == 0;
        System.out.println(result);
    }
}
