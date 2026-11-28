/*
 * Medium: Determine if two strings have a one-to-one mapping between Unicode
 * code points that preserves positions.
 */
package com.bridgelabz.java_strings.Level_2;

import java.util.HashMap;
import java.util.HashSet;

public class IsomorphicStrings {
    static boolean isomorphic(String first, String second) {
        int[] left = first.codePoints().toArray();
        int[] right = second.codePoints().toArray();
        if (left.length != right.length) {
            return false;
        }
        var mapping = new HashMap<Integer, Integer>();
        var used = new HashSet<Integer>();
        for (int index = 0; index < left.length; index++) {
            // A new source needs an unused destination, and an old source must keep its mapping.
            Integer existing = mapping.putIfAbsent(left[index], right[index]);
            if (existing == null ? !used.add(right[index]) : existing != right[index]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        assert isomorphic("paper", "title") && isomorphic("😀x😀", "aba");
        assert !isomorphic("ab", "aa") && !isomorphic("foo", "bar");
        System.out.println(isomorphic("paper", "title"));
    }
}
