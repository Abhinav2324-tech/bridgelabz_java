/*
 * Medium: Report later duplicate IDs from a CSV file with its header on line
 * one and ID in the first column. Include both line numbers.
 */
package com.bridgelabz.java_csv;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CsvDuplicateReport {
    record Duplicate(String id, long firstLine, long repeatedLine) {}

    static List<Duplicate> find(Path source) throws IOException {
        var firstSeen = new HashMap<String, Long>();
        var result = new ArrayList<Duplicate>();
        try (var reader = Files.newBufferedReader(source)) {
            reader.readLine();
            long number = 1;
            String line;
            // Remember only the first occurrence of each identifier.
            while ((line = reader.readLine()) != null) {
                number++;
                String id = CsvQuotedFields.parse(line).getFirst();
                if (id.isBlank()) {
                    throw new IllegalArgumentException("Missing ID on line " + number);
                }
                Long earlier = firstSeen.putIfAbsent(id, number);
                if (earlier != null) {
                    result.add(new Duplicate(id, earlier, number));
                }
            }
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("duplicate-ids", ".csv");
        try {
            Files.writeString(file, "id,name\nA,Ria\nB,Nia\nA,Mia\nA,Ira\n");
            var result = find(file);
            assert result.equals(List.of(new Duplicate("A", 2, 4), new Duplicate("A", 2, 5)));
            System.out.println(result);
        } finally {
            Files.deleteIfExists(file);
        }
    }
}
