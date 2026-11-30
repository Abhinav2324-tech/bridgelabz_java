/*
 * Medium: Report words that occur more than once, ignoring case and
 * surrounding punctuation. Keep the order in which they first appeared.
 */
package com.bridgelabz.java_strings.Level_3;

import java.util.Scanner;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

public class RepeatedWordCounts {
    static Map<String, Integer> repeats(String text) {
        // Look up the or default used by this operation.
        Map<String, Integer> counts = new LinkedHashMap<>();
        // Split on nonletters so punctuation does not become part of a word.
        for (String word : text.toLowerCase(Locale.ROOT).split("[^a-z]+")) {
            if (!word.isEmpty()) {
                counts.put(word, counts.getOrDefault(word, 0) + 1);
            }
        }
        counts.values().removeIf(count -> count == 1);
        return counts;
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a sentence: ");
            System.out.println(repeats(input.nextLine()));
            assert repeats("Java, java and CODE code").equals(Map.of("java", 2, "code", 2));
        }
    }
}
