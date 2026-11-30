/*
 * Medium: Find the name for a given ID in a student CSV file. Display when
 * the requested ID is absent. Use a header and unquoted comma-separated
 * fields.
 */
package com.bridgelabz.java_csv;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FindStudentCsvById {
    static String find(Path file, String id) throws IOException {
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
                if (fields[0].strip().equals(id)) {
                    return fields[1].strip();
                }
            }
        }
        return null;
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path file = Files.createTempFile("students-", ".csv");
        try {
            Files.writeString(file, "id,name,department,marks\n1,Anu,CS,78\n2,Ravi,EE,49\n3,Mira,CS,92\n4,Dev,EE,65\n");
            String name = find(file, "3");
            assert name.equals("Mira") && find(file, "8") == null;
            System.out.println("Student: " + name);
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
