/*
 * Convert warehouse and shelf labels into normalized lookup keys by
 * applying interchangeable string transformations in sequence.
 */
package com.bridgelabz.java_functional_interface;

import java.util.Locale;
import java.util.function.Function;

public class ComposeWarehouseId {
    static Function<String, String> keyFormatter() {
        Function<String, String> trim = String::strip;
        Function<String, String> uppercase = value -> value.toUpperCase(Locale.ROOT);
        Function<String, String> collapseSpaces = value -> value.replaceAll("\\s+", "-");

        // compose preprocesses the input, then andThen postprocesses the uppercase result.
        return uppercase.compose(trim).andThen(collapseSpaces);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var formatter = keyFormatter();
        var result = formatter.apply("  west   shelf  7 ");
        assert result.equals("WEST-SHELF-7");
        assert formatter.apply("central").equals("CENTRAL");
        System.out.println(result);
    }
}
