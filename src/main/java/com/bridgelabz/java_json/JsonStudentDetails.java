/*
 * Medium: Read the name, department and marks from a JSON student object.
 * Report missing details or a nonnumeric mark. Use Jackson Databind 2.21.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonStudentDetails {
    static String details(String document) throws IOException {
        // Look up the tree used by this operation.
        var student = new ObjectMapper().readTree(document);
        var name = student.path("name");
        var department = student.path("department");
        var marks = student.path("marks");
        // Check each node type before reading its value.
        if (!name.isTextual() || !department.isTextual() || !marks.isIntegralNumber()) {
            throw new IllegalArgumentException("Expected name, department and whole-number marks");
        }
        return name.textValue() + " (" + department.textValue() + "): " + marks.asText();
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        String result = details("{\"name\":\"Mira\",\"department\":\"CS\",\"marks\":92}");
        assert result.equals("Mira (CS): 92");
        System.out.println(result);
    }
}
