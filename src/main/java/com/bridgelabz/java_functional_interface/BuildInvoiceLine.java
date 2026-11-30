/*
 * Compose a quantity-based charge with a text formatter to produce an
 * invoice line from a unit price in cents and a quantity.
 */
package com.bridgelabz.java_functional_interface;

import java.util.function.BiFunction;
import java.util.function.Function;

public class BuildInvoiceLine {
    static BiFunction<Long, Integer, String> invoiceLine() {
        BiFunction<Long, Integer, Long> charge = (cents, quantity) -> Math.multiplyExact(cents, quantity);
        Function<Long, String> label = cents -> cents + " cents";

        // BiFunction.andThen transforms the computed charge while retaining both inputs.
        return charge.andThen(label);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var formatter = invoiceLine();
        var result = formatter.apply(349L, 3);
        assert result.equals("1047 cents");
        assert formatter.apply(349L, 0).equals("0 cents");
        System.out.println(result);
    }
}
