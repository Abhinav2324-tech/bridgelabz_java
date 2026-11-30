/*
 * Medium: List the student names in a selected department using the original
 * file order. Match the department without regard to case. Use a header and
 * unquoted comma-separated fields.
 */
package com.bridgelabz.java_csv;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvStudentsByDepartment {
    static List<String> names(Path file, String department) throws IOException {
        // Look up the line used by this operation.
        List<String> students = new ArrayList<>();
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
                // Use the comparison result to select the matching case.
                if (fields[2].strip().equalsIgnoreCase(department)) {
                    students.add(fields[1].strip());
                }
            }
        }
        return students;
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path file = Files.createTempFile("students-", ".csv");
        try {
            Files.writeString(file, "id,name,department,marks\n1,Anu,CS,78\n2,Ravi,EE,49\n3,Mira,CS,92\n4,Dev,EE,65\n");
            var result = names(file, "cs");
            assert result.equals(List.of("Anu", "Mira"));
            System.out.println(result);
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
