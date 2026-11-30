/*
 * Medium: Find the distinct students who joined both clubs. Keep the order of
 * their first registration in the first club.
 */
package com.bridgelabz.java_collections.java_set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class StudentsInBothClubs {
    static Set<String> common(List<String> first, List<String> second) {
        Set<String> otherClub = new HashSet<>(second);
        Set<String> result = new LinkedHashSet<>();
        // The result set retains first-club order while discarding repeat registrations.
        for (String student : first) {
            if (otherClub.contains(student)) {
                result.add(student);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = common(List.of("Anu", "Ravi", "Anu", "Mira"), List.of("Mira", "Anu"));
        assert List.copyOf(result).equals(List.of("Anu", "Mira"));
        System.out.println(result);
    }
}
