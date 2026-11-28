/*
 * Medium: Smooth a sensor sequence by replacing each interior value with the
 * median of its width-three window. Preserve the endpoints.
 */
package com.bridgelabz.java_methods.Level_3;

import java.util.Arrays;

public class RunningMedianOfThree {
    static int[] smooth(int[] samples) {
        int[] result = samples.clone();
        // Read every window from the original data so smoothing never cascades.
        for (int index = 1; index + 1 < samples.length; index++) {
            result[index] = median(samples[index - 1], samples[index], samples[index + 1]);
        }
        return result;
    }

    private static int median(int a, int b, int c) {
        return Math.max(Math.min(a, b), Math.min(Math.max(a, b), c));
    }

    public static void main(String[] args) {
        int[] result = smooth(new int[]{2, 90, 3, 4, 9});
        assert Arrays.equals(result, new int[]{2, 3, 4, 4, 9});
        System.out.println(Arrays.toString(result));
    }
}
