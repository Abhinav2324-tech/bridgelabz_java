/*
 * Medium: Find the longest line in a text file using a buffered reader. Keep
 * the first line on a tie and report its line number.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LongestLineInFile {
    static int longestLine(Path source) throws IOException {
        // Look up the line used by this operation.
        int best = 0;
        int longest = -1;
        // Keep the file resource in this block so it is closed when processing ends.
        try (var reader = Files.newBufferedReader(source)) {
            String line;
            int number = 0;
            // A strict comparison preserves the first line with a given length.
            while ((line = reader.readLine()) != null) {
                number++;
                if (line.length() > longest) {
                    longest = line.length();
                    best = number;
                }
            }
        }
        return best;
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path sample = Files.createTempFile("exercise-", ".txt");
        try {
            Files.writeString(sample, "pen\nnotebook\nbookshop\n");
            int line = longestLine(sample);
            assert line == 2;
            System.out.println("Longest line: " + line);
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
