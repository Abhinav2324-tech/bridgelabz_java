/*
 * Medium: Parse and format one CSV record with quoted commas, escaped quotes,
 * and trailing empty fields. Treat embedded CR and LF as outside this
 * single-line format.
 */
package com.bridgelabz.java_csv;

import java.util.ArrayList;
import java.util.List;

public class CsvQuotedFields {
    static List<String> parse(String line) {
        if (line.indexOf('\r') >= 0 || line.indexOf('\n') >= 0) {
            throw new IllegalArgumentException("Expected one physical line");
        }
        var fields = new ArrayList<String>();
        int index = 0;
        // Scan one complete field before consuming its delimiter.
        while (true) {
            var field = new StringBuilder();
            if (index < line.length() && line.charAt(index) == '"') {
                index = readQuoted(line, index + 1, field);
            } else {
                while (index < line.length() && line.charAt(index) != ',') {
                    char token = line.charAt(index++);
                    if (token == '"') {
                        throw new IllegalArgumentException("Quote inside an unquoted field");
                    }
                    field.append(token);
                }
            }
            fields.add(field.toString());
            if (index == line.length()) {
                return fields;
            }
            if (line.charAt(index++) != ',') {
                throw new IllegalArgumentException("Expected comma after quoted field");
            }
        }
    }

    private static int readQuoted(String line, int index, StringBuilder field) {
        while (index < line.length()) {
            char token = line.charAt(index++);
            if (token == '"') {
                if (index == line.length() || line.charAt(index) != '"') {
                    return index;
                }
                index++;
            }
            field.append(token);
        }
        throw new IllegalArgumentException("Unclosed quoted field");
    }

    static String format(List<String> values) {
        if (values.isEmpty()) {
            throw new IllegalArgumentException("Expected at least one field");
        }
        var fields = new ArrayList<String>();
        for (String value : values) {
            if (value.indexOf('\r') >= 0 || value.indexOf('\n') >= 0) {
                throw new IllegalArgumentException("Expected single-line fields");
            }
            // Double each internal quote, then surround complex fields with quotes.
            fields.add(value.indexOf(',') >= 0 || value.indexOf('"') >= 0
                    ? "\"" + value.replace("\"", "\"\"") + "\"" : value);
        }
        return String.join(",", fields);
    }

    public static void main(String[] args) {
        var fields = List.of("apple", "red, green", "4\" long", "");
        String formatted = format(fields);
        assert parse(formatted).equals(fields) && parse("").equals(List.of(""));
        System.out.println(formatted);
    }
}
