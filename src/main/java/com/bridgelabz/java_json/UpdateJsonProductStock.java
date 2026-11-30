/*
 * Medium: Read a product JSON object, subtract a valid sale from the stock
 * field and print the updated object. Refuse sales beyond available stock.
 * Use Jackson Databind 2.21.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class UpdateJsonProductStock {
    static String sell(String document, int sold) throws IOException {
        // Look up the tree used by this operation.
        var mapper = new ObjectMapper();
        var node = mapper.readTree(document);
        if (!(node instanceof ObjectNode product)) {
            throw new IllegalArgumentException("Expected a product object");
        }
        var stock = product.path("stock");
        if (!stock.isIntegralNumber() || !stock.canConvertToInt() || sold < 1 || sold > stock.intValue()) {
            throw new IllegalArgumentException("Invalid stock or sale");
        }
        // Change only the stock field, keeping all other fields.
        product.put("stock", stock.intValue() - sold);
        return mapper.writeValueAsString(product);
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        String result = sell("{\"name\":\"Pen\",\"stock\":8,\"price\":10}", 3);
        var product = new ObjectMapper().readTree(result);
        assert product.path("stock").intValue() == 5 && product.path("price").intValue() == 10;
        System.out.println(result);
    }
}
