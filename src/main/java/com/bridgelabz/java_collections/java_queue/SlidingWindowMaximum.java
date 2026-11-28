/*
 * Medium: Compute the maximum of every fixed-width window in linear time
 * using a monotonic deque.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class SlidingWindowMaximum {
    static int[] maxima(int[] values, int width) {
        if (width < 1 || width > values.length) {
            throw new IllegalArgumentException("Window width is out of range");
        }
        Deque<Integer> candidates = new ArrayDeque<>();
        int[] result = new int[values.length - width + 1];
        for (int right = 0; right < values.length; right++) {
            // Expire indices outside the window and discard dominated values.
            while (!candidates.isEmpty() && candidates.getFirst() <= right - width) {
                candidates.removeFirst();
            }
            while (!candidates.isEmpty() && values[candidates.getLast()] <= values[right]) {
                candidates.removeLast();
            }
            candidates.addLast(right);
            if (right >= width - 1) {
                result[right - width + 1] = values[candidates.getFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] result = maxima(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3);
        assert Arrays.equals(result, new int[]{3, 3, 5, 5, 6, 7});
        System.out.println(Arrays.toString(result));
    }
}
