/*
 * Medium: Report whether a nonempty string is made of repeated copies of a
 * shorter substring. Compare candidate periods that divide the full length.
 */
package com.bridgelabz.java_strings.Level_1;

public class RepeatedSubstringPattern {
    static boolean hasPeriod(String text) {
        int length = text.length();
        // A repeated unit must divide the total length exactly.
        for (int period = 1; period <= length / 2; period++) {
            if (length % period != 0) {
                continue;
            }
            int index = period;
            while (index < length && text.charAt(index) == text.charAt(index - period)) {
                index++;
            }
            if (index == length) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        assert hasPeriod("abcabcabc") && hasPeriod("aaaa");
        assert !hasPeriod("ababa") && !hasPeriod("");
        System.out.println(hasPeriod("abcabcabc"));
    }
}
