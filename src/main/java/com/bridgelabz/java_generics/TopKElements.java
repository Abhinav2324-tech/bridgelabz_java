/*
 * Medium: Find the k highest-ranked elements of any iterable using a supplied
 * comparator. Keep only k candidates in memory and return them highest first.
 * For n elements, use O(n log(k + 1)) time and O(k) auxiliary space.
 */
package com.bridgelabz.java_generics;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class TopKElements {
    public static <T> List<T> topK(Iterable<? extends T> values, int k,
                                   Comparator<? super T> order) {
        // Reject the invalid input before it reaches the calculation.
        if (k < 0) {
            throw new IllegalArgumentException("k must be nonnegative");
        }
        if (k == 0) {
            return List.of();
        }

        // The heap head is the lowest-ranked candidate kept so far.
        PriorityQueue<T> candidates = new PriorityQueue<>(order);
        // Visit each value in the values.
        for (T value : values) {
            if (candidates.size() < k) {
                candidates.add(value);
            } else if (order.compare(value, candidates.element()) > 0) {
                candidates.remove();
                candidates.add(value);
            }
        }

        // Sort the retained candidates in descending rank for the result.
        List<T> result = new ArrayList<>(candidates);
        result.sort(order.reversed());
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Comparator<Number> byValue = Comparator.comparingDouble(Number::doubleValue);
        List<Integer> result = topK(List.of(4, 9, 2, 9, 6), 3, byValue);
        assert result.equals(List.of(9, 9, 6));
        assert topK(List.of(4, 9), 0, byValue).isEmpty();
        assert topK(List.of(4, 9), 5, byValue).equals(List.of(9, 4));
        System.out.println(result);
    }
}
