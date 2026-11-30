/*
 * Medium: Read a JSON array of student objects and display the names whose
 * marks meet a passing threshold. Use Jackson Databind 2.21.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.List;

public class JsonPassList {
    static List<String> passing(String document, int passMark) throws IOException {
        // Look up the tree used by this operation.
        var students = new ObjectMapper().readTree(document);
        if (!students.isArray()) {
            throw new IllegalArgumentException("Expected a JSON array");
        }
        List<String> names = new ArrayList<>();
        // Read each student object in array order and collect the passing names.
        for (JsonNode student : students) {
            var marks = student.path("marks");
            var name = student.path("name");
            if (!marks.isIntegralNumber() || !marks.canConvertToInt() || !name.isTextual()) {
                throw new IllegalArgumentException("Invalid student record");
            }
            if (marks.intValue() >= passMark) {
                names.add(name.textValue());
            }
        }
        return names;
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        var result = passing("[{\"name\":\"Anu\",\"marks\":78},{\"name\":\"Ravi\",\"marks\":49}]", 50);
        assert result.equals(List.of("Anu"));
        System.out.println(result);
    }
}
