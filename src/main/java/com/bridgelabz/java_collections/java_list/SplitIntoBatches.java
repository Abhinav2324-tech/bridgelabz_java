/*
 * Medium: Split a list into independent batches of size at most k, preserving
 * order. Reject nonpositive batch sizes.
 */
package com.bridgelabz.java_collections.java_list;

import java.util.ArrayList;
import java.util.List;

public class SplitIntoBatches {
    static <T> List<List<T>> split(List<T> values, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Batch size must be positive");
        }
        List<List<T>> batches = new ArrayList<>();
        List<T> batch = new ArrayList<>();
        // Start a fresh batch whenever the previous one fills up.
        for (T value : values) {
            if (batch.isEmpty()) {
                batches.add(batch);
            }
            batch.add(value);
            if (batch.size() == size) {
                batch = new ArrayList<>();
            }
        }
        return batches;
    }

    public static void main(String[] args) {
        var batches = split(List.of(1, 2, 3, 4, 5), 2);
        assert batches.equals(List.of(List.of(1, 2), List.of(3, 4), List.of(5)));
        assert split(List.of(), 2).isEmpty();
        System.out.println(batches);
    }
}
