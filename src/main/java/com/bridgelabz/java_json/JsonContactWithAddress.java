/*
 * Medium: Read a contact's name and city from a nested JSON address. Show a
 * fallback label when the city is missing. Use Jackson Databind 2.21.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonContactWithAddress {
    static String label(String document) throws IOException {
        // Look up the tree used by this operation.
        var contact = new ObjectMapper().readTree(document);
        var name = contact.path("name");
        if (!name.isTextual()) {
            throw new IllegalArgumentException("Contact needs a name");
        }
        // path permits missing fields while looking inside the nested address.
        var city = contact.path("address").path("city");
        return name.textValue() + " - " + city.asText("City not entered");
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        String result = label("{\"name\":\"Anu\",\"address\":{\"city\":\"Pune\"}}");
        assert result.equals("Anu - Pune") && label("{\"name\":\"Ravi\"}").endsWith("City not entered");
        System.out.println(result);
    }
}
