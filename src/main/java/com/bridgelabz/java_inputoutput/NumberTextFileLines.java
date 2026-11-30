/*
 * Medium: Create a new text file with a line number before every line of an
 * input file, including blank lines.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class NumberTextFileLines {
    static void numberLines(Path source, Path target) throws IOException {
        // Look up the line used by this operation.
        if (Files.exists(target) && Files.isSameFile(source, target)) {
            throw new IllegalArgumentException("Choose a different destination");
        }
        // Keep the file resource in this block so it is closed when processing ends.
        try (var reader = Files.newBufferedReader(source); var writer = Files.newBufferedWriter(target)) {
            long number = 1;
            String line;
            // Write the line number before writing the original text.
            while ((line = reader.readLine()) != null) {
                writer.write(number + ": " + line);
                writer.newLine();
                number++;
            }
        }
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path sample = Files.createTempFile("exercise-", ".txt");
        try {
            Files.writeString(sample, "alpha\n\nbeta\n");
            Path target = Files.createTempFile("numbered-", ".txt");
            try {
                numberLines(sample, target);
                var result = Files.readAllLines(target);
                assert result.equals(java.util.List.of("1: alpha", "2: ", "3: beta"));
                System.out.println(result);
            } finally {
                Files.deleteIfExists(target);
            }
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
