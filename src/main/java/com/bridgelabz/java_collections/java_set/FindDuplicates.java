/*
 * Uses set membership to identify values that appear more than once.
 */
package com.bridgelabz.java_collections.java_set;

import java.util.*;
public class FindDuplicates {
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        List<Integer> list = List.of(1, 2, 3, 2, 4, 1);

        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();

        // Visit each value in the list.
        for (int value : list) {

            if (!seen.add(value)) {
                duplicates.add(value);
            }
        }

        System.out.println(duplicates);
    }
}
