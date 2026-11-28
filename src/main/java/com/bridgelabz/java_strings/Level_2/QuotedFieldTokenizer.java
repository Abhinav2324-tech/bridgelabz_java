/*
 * Medium: Split a line on commas outside double quotes. Interpret doubled
 * quotes inside a quoted field as one literal quote.
 */
package com.bridgelabz.java_strings.Level_2;

import java.util.ArrayList;
import java.util.List;

public class QuotedFieldTokenizer {
    static List<String> tokenize(String line) {
        var fields = new ArrayList<String>();
        var field = new StringBuilder();
        boolean quoted = false;
        for (int index = 0; index < line.length(); index++) {
            char token = line.charAt(index);
            // Commas split fields only while outside quotes.
            if (token == '"') {
                if (quoted && index + 1 < line.length() && line.charAt(index + 1) == '"') {
                    field.append('"');
                    index++;
                } else {
                    quoted = !quoted;
                }
            } else if (token == ',' && !quoted) {
                fields.add(field.toString());
                field.setLength(0);
            } else {
                field.append(token);
            }
        }
        if (quoted) {
            throw new IllegalArgumentException("Unclosed quote");
        }
        fields.add(field.toString());
        return fields;
    }

    public static void main(String[] args) {
        var result = tokenize("one,\"two,three\",\"a\"\"b\",");
        assert result.equals(List.of("one", "two,three", "a\"b", ""));
        System.out.println(result);
    }
}
