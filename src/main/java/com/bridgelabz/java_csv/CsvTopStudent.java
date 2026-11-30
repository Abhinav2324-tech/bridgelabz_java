/*
 * Medium: Find the student with the highest mark in a CSV file and keep the
 * earlier record when marks are equal. Use a header and unquoted
 * comma-separated fields.
 */
package com.bridgelabz.java_csv;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CsvTopStudent {
    static String topper(Path file) throws IOException {
        // Look up the line used by this operation.
        String bestName = null;
        int bestMark = Integer.MIN_VALUE;
        // Keep the file resource in this block so it is closed when processing ends.
        try (var reader = Files.newBufferedReader(file)) {
            reader.readLine();
            String row;
            // Skip the header and process normal student records one at a time.
            while ((row = reader.readLine()) != null) {
                if (row.isBlank()) {
                    continue;
                }
                String[] fields = row.split(",", -1);
                if (fields.length != 4) {
                    throw new IOException("Expected id,name,department,marks: " + row);
                }
                int marks = Integer.parseInt(fields[3].strip());
                if (bestName == null || marks > bestMark) {
                    bestName = fields[1].strip();
                    bestMark = marks;
                }
            }
        }
        return bestName;
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path file = Files.createTempFile("students-", ".csv");
        try {
            Files.writeString(file, "id,name,department,marks\n1,Anu,CS,78\n2,Ravi,EE,49\n3,Mira,CS,92\n4,Dev,EE,65\n");
            String best = topper(file);
            assert best.equals("Mira");
            System.out.println("Top student: " + best);
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
