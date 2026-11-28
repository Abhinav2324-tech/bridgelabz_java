/*
 * Medium: Create a redacted copy of a JSON tree by replacing listed object
 * fields at any depth. Follow nested arrays and preserve all other values.
 * Use Jackson Databind 2.x.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import java.util.Set;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class JsonFieldRedaction {
    static JsonNode redact(JsonNode original, Set<String> names) {
        JsonNode result = original.deepCopy();
        replaceFields(result, names);
        return result;
    }

    private static void replaceFields(JsonNode node, Set<String> names) {
        // Walk objects and arrays so nested records receive the same rule.
        if (node instanceof ObjectNode object) {
            for (var field : object.properties()) {
                if (names.contains(field.getKey())) {
                    field.setValue(object.textNode("[redacted]"));
                } else {
                    replaceFields(field.getValue(), names);
                }
            }
        } else if (node instanceof ArrayNode array) {
            for (JsonNode item : array) {
                replaceFields(item, names);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        JsonNode original = new ObjectMapper().readTree("""
                {"users":[{"name":"Mira","email":"m@example.test"}],"email":null}
                """);
        var result = redact(original, Set.of("email"));
        assert result.at("/users/0/email").asText().equals("[redacted]");
        assert result.path("email").asText().equals("[redacted]") && original.path("email").isNull();
        System.out.println(result);
    }
}
