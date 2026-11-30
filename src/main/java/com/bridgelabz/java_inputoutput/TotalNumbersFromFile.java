/*
 * Medium: Read one signed whole number per nonblank line. Print the sum and
 * give the line number if a line is invalid.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TotalNumbersFromFile {
    static long total(Path source) throws IOException {
        // Look up the line used by this operation.
        long result = 0;
        int number = 0;
        // Keep the file resource in this block so it is closed when processing ends.
        try (var reader = Files.newBufferedReader(source)) {
            String line;
            // Keep the line number even for blank lines so errors identify the original line.
            while ((line = reader.readLine()) != null) {
                number++;
                // Handle the line empty-value check before processing the input.
                if (!line.isBlank()) {
                    try {
                        result = Math.addExact(result, Integer.parseInt(line.strip()));
                    } catch (NumberFormatException invalid) {
                        throw new IllegalArgumentException("Invalid number on line " + number, invalid);
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path sample = Files.createTempFile("exercise-", ".txt");
        try {
            Files.writeString(sample, "12\n\n-4\n8\n");
            long answer = total(sample);
            assert answer == 16;
            System.out.println("Total: " + answer);
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
