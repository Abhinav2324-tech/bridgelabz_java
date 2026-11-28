/*
 * Medium: Find the length of the longest contiguous run in which adjacent
 * integers have different parity, including negative values.
 */
package com.bridgelabz.java_control_flows.Level_3;

public class AlternatingParityRun {
    static int longest(int[] values) {
        if (values.length == 0) {
            return 0;
        }
        int run = 1;
        int best = 1;
        // A repeated parity starts a new run at the current position.
        for (int index = 1; index < values.length; index++) {
            boolean alternates = ((values[index - 1] ^ values[index]) & 1) == 1;
            run = alternates ? run + 1 : 1;
            best = Math.max(best, run);
        }
        return best;
    }

    public static void main(String[] args) {
        int result = longest(new int[]{1, 3, -2, -5, 6, 8});
        assert result == 4 && longest(new int[0]) == 0;
        System.out.println(result);
    }
}
