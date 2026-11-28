/*
 * Medium: Join two CSV datasets on the first field of every data row.
 * Preserve the left order and emit every matching right row in encounter
 * order.
 */
package com.bridgelabz.java_csv;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class CsvJoinById {
    static List<String> join(List<String> left, List<String> right) {
        var index = new HashMap<String, List<List<String>>>();
        // Index the right rows once, keeping their payloads in input order.
        for (String row : right) {
            var fields = CsvQuotedFields.parse(row);
            index.computeIfAbsent(fields.getFirst(), key -> new ArrayList<>())
                    .add(fields.subList(1, fields.size()));
        }
        var result = new ArrayList<String>();
        for (String row : left) {
            var fields = CsvQuotedFields.parse(row);
            for (var payload : index.getOrDefault(fields.getFirst(), List.of())) {
                var joined = new ArrayList<>(fields);
                joined.addAll(payload);
                result.add(CsvQuotedFields.format(joined));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        var result = join(List.of("a,Mira", "b,Dev", "c,Ali"),
                          List.of("b,Sales", "a,\"Books, Maps\"", "a,Café"));
        assert result.equals(List.of("a,Mira,\"Books, Maps\"", "a,Mira,Café", "b,Dev,Sales"));
        System.out.println(result);
    }
}
