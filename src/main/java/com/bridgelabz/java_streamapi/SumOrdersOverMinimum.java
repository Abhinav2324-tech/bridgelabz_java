/*
 * Medium: Use a stream to total order amounts that reach a minimum value. Use
 * a long sum for larger orders.
 */
package com.bridgelabz.java_streamapi;

import java.util.List;

public class SumOrdersOverMinimum {
    static long total(List<Integer> orders, int minimum) {
        // Only eligible orders are converted to values for the sum.
        return orders.stream().filter(amount -> amount >= minimum).mapToLong(Integer::longValue).sum();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        long result = total(List.of(50, 120, 180, 100, 90), 100);
        assert result == 400 && total(List.of(50, 90), 100) == 0;
        System.out.println("Eligible total: " + result);
    }
}
