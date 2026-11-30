/*
 * Medium: Store each student's mark in a map and print the students scoring
 * at least a given passing mark in input order.
 */
package com.bridgelabz.java_collections.java_map;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ClassMarksByName {
    static Map<String, Integer> passing(Map<String, Integer> marks, int threshold) {
        // Look up the value used by this operation.
        Map<String, Integer> selected = new LinkedHashMap<>();
        // Copy only the entries that meet the passing mark.
        for (var entry : marks.entrySet()) {
            if (entry.getValue() >= threshold) {
                selected.put(entry.getKey(), entry.getValue());
            }
        }
        return selected;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Map<String, Integer> marks = new LinkedHashMap<>();
        marks.put("Mira", 78);
        marks.put("Anu", 49);
        marks.put("Ravi", 50);
        var result = passing(marks, 50);
        assert List.copyOf(result.keySet()).equals(List.of("Mira", "Ravi"));
        System.out.println(result);
    }
}
