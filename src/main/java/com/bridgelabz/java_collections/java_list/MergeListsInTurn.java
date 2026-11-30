/*
 * Medium: Create a list by taking one element from each input in turn.
 * Preserve input order and append anything left over from the longer list.
 */
package com.bridgelabz.java_collections.java_list;

import java.util.ArrayList;
import java.util.List;

public class MergeListsInTurn {
    static List<String> merge(List<String> first, List<String> second) {
        List<String> result = new ArrayList<>();
        // Check each list's bounds before taking its next element.
        for (int index = 0; index < Math.max(first.size(), second.size()); index++) {
            if (index < first.size()) {
                result.add(first.get(index));
            }
            if (index < second.size()) {
                result.add(second.get(index));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = merge(List.of("pen", "book", "bag"), List.of("red", "blue"));
        assert result.equals(List.of("pen", "red", "book", "blue", "bag"));
        System.out.println(result);
    }
}
