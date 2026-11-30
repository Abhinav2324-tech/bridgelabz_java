/*
 * Medium: Read a text file line by line. Count all lines and count words
 * separated by whitespace, ignoring blank lines for the word total.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CountFileLinesAndWords {
    static int[] count(Path path) throws IOException {
        // Look up the line used by this operation.
        int lines = 0;
        int words = 0;
        // Keep the file resource in this block so it is closed when processing ends.
        try (var reader = Files.newBufferedReader(path)) {
            String line;
            // Process one line at a time without keeping the whole file in memory.
            while ((line = reader.readLine()) != null) {
                lines++;
                if (!line.isBlank()) {
                    words += line.strip().split("\\s+").length;
                }
            }
        }
        return new int[]{lines, words};
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path sample = Files.createTempFile("exercise-", ".txt");
        try {
            Files.writeString(sample, "One two\n\nThree four five\n");
            int[] totals = count(sample);
            assert totals[0] == 3 && totals[1] == 5;
            System.out.println(totals[0] + " lines, " + totals[1] + " words");
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
