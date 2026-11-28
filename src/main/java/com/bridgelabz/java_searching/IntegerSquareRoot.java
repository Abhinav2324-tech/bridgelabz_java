/*
 * Medium: Return the floor of the square root of a nonnegative long using
 * binary search and no multiplication that could overflow.
 */
package com.bridgelabz.java_searching;

public class IntegerSquareRoot {
    static long root(long value) {
        if (value < 0) {
            throw new IllegalArgumentException("Value must be nonnegative");
        }
        long low = 0, high = Math.min(value, 3_037_000_499L);
        while (low < high) {
            long middle = low + (high - low + 1) / 2;
            // Division tests whether middle squared fits without risking overflow.
            if (middle <= value / middle) {
                low = middle;
            } else {
                high = middle - 1;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        long result = root(Long.MAX_VALUE);
        assert result == 3_037_000_499L && root(0) == 0 && root(15) == 3;
        System.out.println(result);
    }
}
