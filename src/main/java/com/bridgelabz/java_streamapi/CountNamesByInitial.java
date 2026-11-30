/*
 * Medium: Use a stream to count how many names start with each letter. Trim
 * names, drop blank entries and ignore capitalization.
 */
package com.bridgelabz.java_streamapi;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class CountNamesByInitial {
    static Map<Character, Long> count(List<String> names) {
        // Map each remaining name to its first letter, then group equal initials.
        return names.stream().map(String::strip).filter(name -> !name.isEmpty())
                .map(name -> Character.toUpperCase(name.charAt(0)))
                .collect(Collectors.groupingBy(letter -> letter, TreeMap::new, Collectors.counting()));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = count(List.of("Anu", "amit", "Mira", " Ravi ", " "));
        assert result.equals(Map.of('A', 2L, 'M', 1L, 'R', 1L));
        System.out.println(result);
    }
}
