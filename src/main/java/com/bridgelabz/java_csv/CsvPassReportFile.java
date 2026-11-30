/*
 * Medium: Create a smaller CSV report listing the names and marks of students
 * who pass. Write the report header once. Use a header and unquoted
 * comma-separated fields.
 */
package com.bridgelabz.java_csv;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CsvPassReportFile {
    static void writeReport(Path input, Path target, int passMark) throws IOException {
        // Look up the line used by this operation.
        if (Files.exists(target) && Files.isSameFile(input, target)) {
            throw new IllegalArgumentException("Choose a different destination");
        }
        // Keep the file resource in this block so it is closed when processing ends.
        try (var writer = Files.newBufferedWriter(target)) {
            writer.write("name,marks");
            writer.newLine();
            try (var reader = Files.newBufferedReader(input)) {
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
                    int mark = Integer.parseInt(fields[3].strip());
                    if (mark >= passMark) {
                        writer.write(fields[1].strip() + "," + mark);
                        writer.newLine();
                    }
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path file = Files.createTempFile("students-", ".csv");
        try {
            Files.writeString(file, "id,name,department,marks\n1,Anu,CS,78\n2,Ravi,EE,49\n3,Mira,CS,92\n4,Dev,EE,65\n");
            Path target = Files.createTempFile("passing-", ".csv");
            try {
                writeReport(file, target, 50);
                var lines = Files.readAllLines(target);
                assert lines.equals(List.of("name,marks", "Anu,78", "Mira,92", "Dev,65"));
                System.out.println(lines);
            } finally {
                Files.deleteIfExists(target);
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
