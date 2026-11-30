/*
 * Medium: Use a stream to get distinct lengths of nonblank words. Trim the
 * words before measuring and return the lengths in order.
 */
package com.bridgelabz.java_streamapi;

import java.util.List;

public class DistinctWordLengths {
    static List<Integer> lengths(List<String> words) {
        // Convert each trimmed nonblank word to its length before removing duplicates.
        return words.stream().map(String::strip).filter(word -> !word.isEmpty())
                .map(String::length).distinct().sorted().toList();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = lengths(List.of(" book ", "pen", "  ", "bag", "paper"));
        assert result.equals(List.of(3, 4, 5));
        System.out.println(result);
    }
}
