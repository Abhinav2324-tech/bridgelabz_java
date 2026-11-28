/*
 * Medium: Sort signed integers by four stable byte-wise counting passes. Use
 * a sign-bit transformation so negatives come first.
 */
package com.bridgelabz.java_sorting;

import java.util.Arrays;

public class SignedRadixSort {
    static void sort(int[] values) {
        int[] scratch = new int[values.length];
        for (int shift = 0; shift < Integer.SIZE; shift += Byte.SIZE) {
            int[] counts = new int[256];
            for (int value : values) {
                counts[digit(value, shift)]++;
            }
            int start = 0;
            for (int bucket = 0; bucket < counts.length; bucket++) {
                int size = counts[bucket];
                counts[bucket] = start;
                start += size;
            }
            // Scan in original order to preserve the ordering from earlier passes.
            for (int value : values) {
                scratch[counts[digit(value, shift)]++] = value;
            }
            System.arraycopy(scratch, 0, values, 0, values.length);
        }
    }

    private static int digit(int value, int shift) {
        return ((value ^ Integer.MIN_VALUE) >>> shift) & 255;
    }

    public static void main(String[] args) {
        int[] values = {-3, 0, 300, -255, Integer.MAX_VALUE, Integer.MIN_VALUE, -3};
        sort(values);
        assert Arrays.equals(values, new int[]{Integer.MIN_VALUE, -255, -3, -3, 0, 300, Integer.MAX_VALUE});
        System.out.println(Arrays.toString(values));
    }
}
