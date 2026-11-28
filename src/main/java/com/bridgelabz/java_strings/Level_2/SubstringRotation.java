/*
 * Medium: Check whether a string can be obtained by cyclically rotating
 * another. Return the smallest left-rotation offset or -1.
 */
package com.bridgelabz.java_strings.Level_2;

public class SubstringRotation {
    static int offset(String source, String candidate) {
        if (source.length() != candidate.length()) {
            return -1;
        }
        // Every rotation appears inside two consecutive copies of the source.
        return (source + source).indexOf(candidate);
    }

    public static void main(String[] args) {
        int result = offset("waterbottle", "erbottlewat");
        assert result == 3 && offset("abab", "baba") == 1 && offset("abc", "acb") == -1;
        System.out.println(result);
    }
}
