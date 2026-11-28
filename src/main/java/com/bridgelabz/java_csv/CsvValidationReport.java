/*
 * Medium: Validate name,age records and collect every rejected row number.
 * Reject malformed CSV, missing names, and ages outside 0 to 130.
 */
package com.bridgelabz.java_csv;

import java.util.ArrayList;
import java.util.List;

public class CsvValidationReport {
    record Rejection(int line, String reason) {}

    static List<Rejection> validate(List<String> dataRows) {
        var result = new ArrayList<Rejection>();
        for (int index = 0; index < dataRows.size(); index++) {
            // Catch row-level failures so the report includes later invalid records.
            try {
                var fields = CsvQuotedFields.parse(dataRows.get(index));
                if (fields.size() != 2 || fields.getFirst().isBlank()) {
                    throw new IllegalArgumentException("Expected name and age");
                }
                int age;
                try {
                    age = Integer.parseInt(fields.getLast());
                } catch (NumberFormatException error) {
                    throw new IllegalArgumentException("Age must be an integer", error);
                }
                if (age < 0 || age > 130) {
                    throw new IllegalArgumentException("Age is out of range");
                }
            } catch (IllegalArgumentException error) {
                result.add(new Rejection(index + 1, error.getMessage()));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        var result = validate(List.of("Mira,24", "Ria,-1", "\"broken", "Ana,x"));
        assert result.stream().map(Rejection::line).toList().equals(List.of(2, 3, 4));
        System.out.println(result);
    }
}
