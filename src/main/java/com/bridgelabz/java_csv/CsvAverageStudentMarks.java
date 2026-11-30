/*
 * Medium: Read a student CSV file and calculate the average of the marks
 * column. Use zero when there are no data rows. Use a header and unquoted
 * comma-separated fields.
 */
package com.bridgelabz.java_csv;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CsvAverageStudentMarks {
    static double average(Path file) throws IOException {
        // Look up the line used by this operation.
        long total = 0;
        int count = 0;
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
                total += Integer.parseInt(fields[3].strip());
                count++;
            }
        }
        return count == 0 ? 0 : total / (double) count;
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path file = Files.createTempFile("students-", ".csv");
        try {
            Files.writeString(file, "id,name,department,marks\n1,Anu,CS,78\n2,Ravi,EE,49\n3,Mira,CS,92\n4,Dev,EE,65\n");
            double result = average(file);
            assert result == 71.0;
            System.out.printf("Average marks: %.2f%n", result);
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
