/*
 * Medium: Group enrollments by course and select each course's
 * highest-scoring student. Break score ties by lexicographically smaller
 * names.
 */
package com.bridgelabz.java_streamapi;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TopStudentsByCourse {
    record Enrollment(String course, String student, int score) {}

    static Map<String, Enrollment> winners(List<Enrollment> entries) {
        var strongest = Comparator.comparingInt(Enrollment::score).reversed()
                .thenComparing(Enrollment::student);
        // When course keys collide, keep the enrollment that sorts first.
        return entries.stream().collect(Collectors.toMap(Enrollment::course, Function.identity(),
                (left, right) -> strongest.compare(left, right) <= 0 ? left : right, TreeMap::new));
    }

    public static void main(String[] args) {
        var result = winners(List.of(new Enrollment("Java", "Mira", 89), new Enrollment("Java", "Ali", 89),
                new Enrollment("Java", "Dev", 83), new Enrollment("SQL", "Ira", 95)));
        assert result.get("Java").student().equals("Ali") && result.get("SQL").student().equals("Ira");
        System.out.println(result);
    }
}
