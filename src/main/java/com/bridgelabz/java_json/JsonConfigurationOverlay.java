/*
 * Medium: Recursively overlay one JSON configuration object on another. Merge
 * object pairs, replace all other supplied values, and leave the inputs
 * unchanged. Use Jackson Databind 2.x.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class JsonConfigurationOverlay {
    static ObjectNode overlay(ObjectNode base, ObjectNode overrides) {
        ObjectNode result = base.deepCopy();
        for (var field : overrides.properties()) {
            JsonNode previous = result.get(field.getKey());
            JsonNode replacement = field.getValue();
            // Recurse only when both versions of the field are objects.
            if (previous instanceof ObjectNode oldObject && replacement instanceof ObjectNode newObject) {
                result.set(field.getKey(), overlay(oldObject, newObject));
            } else {
                result.set(field.getKey(), replacement.deepCopy());
            }
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        var mapper = new ObjectMapper();
        var base = (ObjectNode) mapper.readTree("{\"server\":{\"host\":\"local\",\"port\":8080},\"tags\":[1]}");
        var updates = (ObjectNode) mapper.readTree("{\"server\":{\"port\":9090},\"tags\":[]}");
        var result = overlay(base, updates);
        assert result.at("/server/port").intValue() == 9090 && result.at("/server/host").asText().equals("local");
        assert result.path("tags").isEmpty() && base.at("/server/port").intValue() == 8080;
        System.out.println(result);
    }
}
