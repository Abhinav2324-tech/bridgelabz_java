/*
 * Medium: Find the length of the longest substring with no repeated Unicode
 * code points using a last-seen sliding window.
 */
package com.bridgelabz.java_strings.Level_3;

import java.util.HashMap;

public class LongestUniqueSubstring {
    static int longest(String text) {
        var lastSeen = new HashMap<Integer, Integer>();
        int[] values = text.codePoints().toArray();
        int left = 0;
        int best = 0;
        for (int right = 0; right < values.length; right++) {
            Integer earlier = lastSeen.put(values[right], right);
            // Keep the left edge beyond duplicates that are still in the window.
            if (earlier != null) {
                left = Math.max(left, earlier + 1);
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        int result = longest("pwwkew");
        assert result == 3 && longest("😀a😀b") == 3 && longest("") == 0;
        System.out.println(result);
    }
}
