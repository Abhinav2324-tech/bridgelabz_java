/*
 * Medium: Count students with marks at or above a pass mark and those below
 * it from a student's CSV marks column. Use a header and unquoted
 * comma-separated fields.
 */
package com.bridgelabz.java_csv;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CsvPassFailCounts {
    static int[] count(Path file, int passMark) throws IOException {
        // Look up the line used by this operation.
        int pass = 0;
        int fail = 0;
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
                if (marks >= passMark) {
                    pass++;
                } else {
                    fail++;
                }
            }
        }
        return new int[]{pass, fail};
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        Path file = Files.createTempFile("students-", ".csv");
        try {
            Files.writeString(file, "id,name,department,marks\n1,Anu,CS,78\n2,Ravi,EE,49\n3,Mira,CS,92\n4,Dev,EE,65\n");
            int[] result = count(file, 50);
            assert result[0] == 3 && result[1] == 1;
            System.out.println("Passed: " + result[0] + ", failed: " + result[1]);
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
