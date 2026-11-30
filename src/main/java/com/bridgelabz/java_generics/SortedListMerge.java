/*
 * Hard: Merge any number of already-sorted lists using a generic comparator.
 * Preserve duplicates and use source order to break ties. For n total elements
 * across k lists, use O(k + n log(k + 1)) time and O(k) space beyond the output.
 */
package com.bridgelabz.java_generics;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

public class SortedListMerge {
    private record Head<T>(T value, int sourceIndex, Iterator<? extends T> remaining) {}

    public static <T> List<T> merge(List<? extends List<? extends T>> sources,
                                   Comparator<? super T> order) {
        PriorityQueue<Head<T>> heads = new PriorityQueue<>((left, right) -> {
            int comparison = order.compare(left.value(), right.value());
            return comparison != 0 ? comparison : Integer.compare(left.sourceIndex(), right.sourceIndex());
        });

        // Start with the first element from each nonempty source.
        int sourceIndex = 0;
        // Visit each source in the sources.
        for (List<? extends T> source : sources) {
            Iterator<? extends T> remaining = source.iterator();
            if (remaining.hasNext()) {
                heads.add(new Head<>(remaining.next(), sourceIndex, remaining));
            }
            sourceIndex++;
        }

        // Advance only the source whose head was just emitted.
        List<T> merged = new ArrayList<>();
        // Keep reading while the exercise's input condition allows another value.
        while (!heads.isEmpty()) {
            Head<T> head = heads.remove();
            merged.add(head.value());
            if (head.remaining().hasNext()) {
                heads.add(new Head<>(head.remaining().next(), head.sourceIndex(), head.remaining()));
            }
        }
        return merged;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        List<List<String>> sources = List.of(List.of("a", "dd"), List.of(), List.of("b", "cc"));
        List<String> result = merge(sources, Comparator.comparingInt(String::length));
        assert result.equals(List.of("a", "b", "dd", "cc"));
        assert merge(List.of(List.<String>of()), Comparator.<String>naturalOrder()).isEmpty();
        System.out.println(result);
    }
}
