/*
 * Medium: Copy one text file to a different file, preserving the original
 * content of nonblank lines and skipping blank lines.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CopyWithoutBlankLines {
    static long copy(Path source, Path target) throws IOException {
        // Look up the line used by this operation.
        if (Files.exists(target) && Files.isSameFile(source, target)) {
            throw new IllegalArgumentException("Choose a different destination");
        }
        long copied = 0;
        // Keep the file resource in this block so it is closed when processing ends.
        try (var reader = Files.newBufferedReader(source); var writer = Files.newBufferedWriter(target)) {
            String line;
            // Write only lines that contain at least one visible character.
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    writer.write(line);
                    writer.newLine();
                    copied++;
                }
            }
        }
        return copied;
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path sample = Files.createTempFile("exercise-", ".txt");
        try {
            Files.writeString(sample, "one\n  \n  two\n");
            Path target = Files.createTempFile("copy-", ".txt");
            try {
                long copied = copy(sample, target);
                assert copied == 2 && Files.readAllLines(target).equals(java.util.List.of("one", "  two"));
                System.out.println("Lines copied: " + copied);
            } finally {
                Files.deleteIfExists(target);
            }
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
