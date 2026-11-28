/*
 * Medium: Estimate values between sorted, distinct sample coordinates. Use
 * binary search to locate the segment and reject queries outside the sampled
 * range.
 */
package com.bridgelabz.java_methods.Level_3;

import java.util.Arrays;

public class LinearInterpolation {
    static double estimate(int[] times, double[] values, int query) {
        if (times.length == 0 || times.length != values.length) {
            throw new IllegalArgumentException("Samples must be nonempty and paired");
        }
        int index = Arrays.binarySearch(times, query);
        if (index >= 0) {
            return values[index];
        }
        // A negative binary-search result encodes the insertion point.
        int right = -index - 1;
        if (right == 0 || right == times.length) {
            throw new IllegalArgumentException("Query is outside the sampled range");
        }
        return between(times[right - 1], values[right - 1], times[right], values[right], query);
    }

    private static double between(int start, double first, int end, double last, int query) {
        double fraction = (query - (double) start) / (end - (double) start);
        return first + fraction * (last - first);
    }

    public static void main(String[] args) {
        int[] times = {0, 10, 30};
        double[] samples = {5, 15, 25};
        double result = estimate(times, samples, 20);
        assert result == 20 && estimate(times, samples, 0) == 5;
        System.out.println(result);
    }
}
