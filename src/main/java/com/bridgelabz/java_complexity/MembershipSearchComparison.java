/*
 * Medium: Compare counting matches from several queries using an array scan
 * and a set. Count how many comparisons or membership calls the query step
 * uses.
 */
package com.bridgelabz.java_complexity;

import java.util.HashSet;
import java.util.Set;

public class MembershipSearchComparison {
    static int[] scan(int[] items, int[] queries) {
        int found = 0;
        int comparisons = 0;
        // Each query scans until a matching item is found.
        for (int query : queries) {
            // Visit each item in the items.
            for (int item : items) {
                comparisons++;
                if (item == query) {
                    found++;
                    break;
                }
            }
        }
        return new int[]{found, comparisons};
    }

    static int findWithSet(int[] items, int[] queries) {
        Set<Integer> available = new HashSet<>();
        // Visit each item in the items.
        for (int item : items) {
            available.add(item);
        }
        int found = 0;
        // Visit each query in the queries.
        for (int query : queries) {
            if (available.contains(query)) {
                found++;
            }
        }
        return found;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        int[] values = {4, 10, 16, 20};
        int[] queries = {20, 7, 4};
        int[] result = scan(values, queries);
        assert result[0] == findWithSet(values, queries) && result[1] == 9;
        System.out.println("Array comparisons: " + result[1] + ", set contains calls after setup: " + queries.length);
    }
}
