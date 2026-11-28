/*
 * Medium: Count contiguous subarrays with a specified sum in expected linear
 * time. Allow negative values and count overlapping subarrays.
 */
package com.bridgelabz.java_stack_queue_hashmap;

import java.util.HashMap;

public class SubarraySumFrequency {
    static long count(int[] values, long target) {
        var prefixes = new HashMap<Long, Integer>();
        prefixes.put(0L, 1);
        long sum = 0;
        long count = 0;
        for (int value : values) {
            sum += value;
            // A subarray sum is the difference between the current and a prior prefix.
            long prior = sum - target;
            if (((sum ^ target) & (sum ^ prior)) >= 0) {
                count += prefixes.getOrDefault(prior, 0);
            }
            prefixes.merge(sum, 1, Integer::sum);
        }
        return count;
    }

    public static void main(String[] args) {
        long result = count(new int[]{1, -1, 1, -1}, 0);
        assert result == 4 && count(new int[]{0, 0}, 0) == 3;
        assert count(new int[]{1}, Long.MIN_VALUE) == 0;
        System.out.println(result);
    }
}
