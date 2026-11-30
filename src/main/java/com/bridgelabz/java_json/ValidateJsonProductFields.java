/*
 * Medium: Validate a product JSON object. Require a nonblank name and a
 * nonnegative whole-number price, and reject extra text after the object. Use
 * Jackson Databind 2.21.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;

public class ValidateJsonProductFields {
    static boolean valid(String document) {
        // Look up the tree used by this operation.
        var mapper = new ObjectMapper().enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);
        try {
            var product = mapper.readTree(document);
            var name = product.path("name");
            var price = product.path("price");
            // Parsing checks syntax first, then the fields are checked separately.
            return product.isObject() && name.isTextual() && !name.textValue().isBlank()
                    && price.isIntegralNumber() && price.canConvertToInt() && price.intValue() >= 0;
        } catch (IOException invalid) {
            // Handle file or stream errors raised by the preceding operation.
            return false;
        }
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        String product = "{\"name\":\"Pen\",\"price\":10}";
        assert valid(product) && !valid("{\"name\":\"Pen\",\"price\":-1}") && !valid(product + " true");
        System.out.println("Valid product: " + valid(product));
    }
}
