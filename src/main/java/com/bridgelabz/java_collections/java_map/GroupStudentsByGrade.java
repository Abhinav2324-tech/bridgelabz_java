/*
 * Medium: Build a map of grade labels to lists of students. Keep each group's
 * original student order.
 */
package com.bridgelabz.java_collections.java_map;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;

public class GroupStudentsByGrade {
    static Map<String, List<String>> group(Map<String, String> grades) {
        // Look up the value used by this operation.
        Map<String, List<String>> groups = new LinkedHashMap<>();
        // Add a list only the first time a grade is encountered.
        for (var entry : grades.entrySet()) {
            groups.putIfAbsent(entry.getValue(), new ArrayList<>());
            groups.get(entry.getValue()).add(entry.getKey());
        }
        return groups;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Map<String, String> grades = new LinkedHashMap<>();
        grades.put("Anu", "A");
        grades.put("Ravi", "B");
        grades.put("Mira", "A");
        var result = group(grades);
        assert result.get("A").equals(List.of("Anu", "Mira"));
        System.out.println(result);
    }
}
