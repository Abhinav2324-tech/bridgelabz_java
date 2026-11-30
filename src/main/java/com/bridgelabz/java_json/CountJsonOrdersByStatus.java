/*
 * Medium: Read a JSON order array and count how many orders are in each
 * status. Report the statuses in the order they first appear. Use Jackson
 * Databind 2.21.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

public class CountJsonOrdersByStatus {
    static Map<String, Integer> count(String document) throws IOException {
        // Look up the tree used by this operation.
        var orders = new ObjectMapper().readTree(document);
        if (!orders.isArray()) {
            throw new IllegalArgumentException("Expected an order array");
        }
        Map<String, Integer> counts = new LinkedHashMap<>();
        // Add one to the total for the status on each order.
        for (JsonNode order : orders) {
            var status = order.path("status");
            if (!status.isTextual() || status.textValue().isBlank()) {
                throw new IllegalArgumentException("Missing order status");
            }
            String name = status.textValue();
            counts.put(name, counts.getOrDefault(name, 0) + 1);
        }
        return counts;
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        var result = count("[{\"status\":\"open\"},{\"status\":\"closed\"},{\"status\":\"open\"}]");
        assert result.equals(Map.of("open", 2, "closed", 1));
        System.out.println(result);
    }
}
