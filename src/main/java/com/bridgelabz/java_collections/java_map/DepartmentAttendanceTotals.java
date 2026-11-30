/*
 * Medium: Add daily attendance totals for the same department across several
 * maps. Include departments listed on only one day.
 */
package com.bridgelabz.java_collections.java_map;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DepartmentAttendanceTotals {
    static Map<String, Integer> total(List<Map<String, Integer>> days) {
        // Look up the key used by this operation.
        Map<String, Integer> counts = new LinkedHashMap<>();
        // Visit every department of every day before showing the combined totals.
        for (Map<String, Integer> day : days) {
            for (var entry : day.entrySet()) {
                String department = entry.getKey();
                counts.put(department, Math.addExact(counts.getOrDefault(department, 0), entry.getValue()));
            }
        }
        return counts;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = total(List.of(Map.of("Sales", 4, "Support", 3), Map.of("Sales", 5, "HR", 2)));
        assert result.equals(Map.of("Sales", 9, "Support", 3, "HR", 2));
        System.out.println(result);
    }
}
