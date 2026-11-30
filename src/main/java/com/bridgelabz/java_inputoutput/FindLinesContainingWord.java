/*
 * Medium: Read a text file and print the one-based line numbers containing a
 * given search term, ignoring case.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FindLinesContainingWord {
    static java.util.List<Integer> find(Path path, String searchTerm) throws IOException {
        // Look up the line used by this operation.
        var result = new java.util.ArrayList<Integer>();
        String target = searchTerm.toLowerCase(java.util.Locale.ROOT);
        // Keep the file resource in this block so it is closed when processing ends.
        try (var reader = Files.newBufferedReader(path)) {
            String line;
            int number = 0;
            // Increment before testing so the first line is numbered one.
            while ((line = reader.readLine()) != null) {
                number++;
                if (line.toLowerCase(java.util.Locale.ROOT).contains(target)) {
                    result.add(number);
                }
            }
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path sample = Files.createTempFile("exercise-", ".txt");
        try {
            Files.writeString(sample, "Java basics\nCollections\njava loops\n");
            var result = find(sample, "JAVA");
            assert result.equals(java.util.List.of(1, 3));
            System.out.println("Matching lines: " + result);
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
