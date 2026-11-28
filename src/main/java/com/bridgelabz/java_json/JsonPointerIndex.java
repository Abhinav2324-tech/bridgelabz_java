/*
 * Medium: Flatten a JSON tree into a map of terminal JSON Pointer paths.
 * Escape slash and tilde in object keys, and retain empty arrays and objects
 * as terminals. Use Jackson Databind 2.x.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;

public class JsonPointerIndex {
    static Map<String, JsonNode> flatten(JsonNode root) {
        var leaves = new LinkedHashMap<String, JsonNode>();
        visit(root, "", leaves);
        return leaves;
    }

    private static void visit(JsonNode node, String path, Map<String, JsonNode> leaves) {
        if (!node.isContainerNode() || node.isEmpty()) {
            leaves.put(path, node.deepCopy());
        } else if (node.isObject()) {
            // Escape tilde before slash so inserted escape markers are left alone.
            for (var entry : node.properties()) {
                String token = entry.getKey().replace("~", "~0").replace("/", "~1");
                visit(entry.getValue(), path + "/" + token, leaves);
            }
        } else {
            for (int index = 0; index < node.size(); index++) {
                visit(node.get(index), path + "/" + index, leaves);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        var root = new ObjectMapper().readTree("{\"a/b\":{\"~\":[true,{},null]}}");
        var result = flatten(root);
        assert result.size() == 3 && result.get("/a~1b/~0/0").booleanValue();
        assert result.get("/a~1b/~0/1").isObject() && result.get("/a~1b/~0/2").isNull();
        System.out.println(result);
    }
}
