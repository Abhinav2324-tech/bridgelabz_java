/*
 * Medium: Sort an integer array in place in O(n log n) time by constructing a
 * max heap and shrinking it after every extraction.
 */
package com.bridgelabz.java_sorting;

import java.util.Arrays;

public class InPlaceHeapSort {
    static void sort(int[] values) {
        for (int parent = values.length / 2 - 1; parent >= 0; parent--) {
            siftDown(values, parent, values.length);
        }
        // Move the largest value to its final slot before repairing the smaller heap.
        for (int end = values.length - 1; end > 0; end--) {
            swap(values, 0, end);
            siftDown(values, 0, end);
        }
    }

    private static void siftDown(int[] values, int root, int size) {
        while (root < size / 2) {
            int child = 2 * root + 1;
            if (child + 1 < size && values[child + 1] > values[child]) {
                child++;
            }
            if (values[root] >= values[child]) {
                return;
            }
            swap(values, root, child);
            root = child;
        }
    }

    private static void swap(int[] values, int first, int second) {
        int temporary = values[first];
        values[first] = values[second];
        values[second] = temporary;
    }

    public static void main(String[] args) {
        int[] result = {4, 1, -3, 7, 1, 5};
        sort(result);
        assert Arrays.equals(result, new int[]{-3, 1, 1, 4, 5, 7});
        System.out.println(Arrays.toString(result));
    }
}
