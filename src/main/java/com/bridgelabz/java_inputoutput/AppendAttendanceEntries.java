/*
 * Medium: Append one attendee's name on each new line of a text file while
 * keeping the earlier entries.
 */
package com.bridgelabz.java_inputoutput;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class AppendAttendanceEntries {
    static void append(Path destination, String student) throws IOException {
        if (student.isBlank() || student.contains("\n") || student.contains("\r")) {
            throw new IllegalArgumentException("Expected one nonblank name");
        }
        // APPEND keeps the existing entries instead of replacing the file.
        try (var writer = Files.newBufferedWriter(destination,
                java.nio.file.StandardOpenOption.CREATE, java.nio.file.StandardOpenOption.APPEND)) {
            writer.write(student);
            writer.newLine();
        }
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path sample = Files.createTempFile("exercise-", ".txt");
        try {
            Files.writeString(sample, "Anu\n");
            append(sample, "Ravi");
            append(sample, "Mira");
            var names = Files.readAllLines(sample);
            assert names.equals(java.util.List.of("Anu", "Ravi", "Mira"));
            System.out.println(names);
        } finally {
            Files.deleteIfExists(sample);
        }
    }
}
