/*
 * Medium: Select and reorder named CSV columns. Reject unknown columns and
 * data rows whose width differs from the header.
 */
package com.bridgelabz.java_csv;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CsvColumnProjection {
    static List<String> project(List<String> rows, List<String> wanted) {
        if (rows.isEmpty() || wanted.isEmpty()) {
            throw new IllegalArgumentException("Expected a header and at least one wanted column");
        }
        var header = CsvQuotedFields.parse(rows.getFirst());
        var columns = new HashMap<String, Integer>();
        for (int index = 0; index < header.size(); index++) {
            if (columns.putIfAbsent(header.get(index), index) != null) {
                throw new IllegalArgumentException("Duplicate header");
            }
        }
        // Resolve the selected names once and reuse their indices for every row.
        var positions = new ArrayList<Integer>();
        for (String column : wanted) {
            Integer position = columns.get(column);
            if (position == null) {
                throw new IllegalArgumentException("Unknown column: " + column);
            }
            positions.add(position);
        }
        var result = new ArrayList<String>();
        result.add(CsvQuotedFields.format(wanted));
        for (String row : rows.subList(1, rows.size())) {
            var fields = CsvQuotedFields.parse(row);
            if (fields.size() != header.size()) {
                throw new IllegalArgumentException("Unexpected row width");
            }
            result.add(CsvQuotedFields.format(positions.stream().map(fields::get).toList()));
        }
        return result;
    }

    public static void main(String[] args) {
        var rows = List.of("id,name,country", "7,\"Lee, Kim\",IN", "8,Mira,GB");
        var result = project(rows, List.of("name", "id"));
        assert result.equals(List.of("name,id", "\"Lee, Kim\",7", "Mira,8"));
        System.out.println(result);
    }
}
