/*
 * Medium: Count Collatz steps until one, with a caller-supplied step limit.
 * Report -1 on exhaustion and detect arithmetic overflow.
 */
package com.bridgelabz.java_control_flows.Level_3;

public class CollatzStoppingTime {
    static int steps(long value, int limit) {
        if (value < 1 || limit < 0) {
            throw new IllegalArgumentException("Expected a positive value and nonnegative limit");
        }
        int count = 0;
        // Choose the next operation by parity until one or the limit is reached.
        while (value != 1 && count < limit) {
            value = value % 2 == 0 ? value / 2 : Math.addExact(Math.multiplyExact(value, 3), 1);
            count++;
        }
        return value == 1 ? count : -1;
    }

    public static void main(String[] args) {
        assert steps(6, 8) == 8 && steps(6, 7) == -1 && steps(1, 0) == 0;
        System.out.println(steps(6, 8));
    }
}
