/*
 * Medium: Write a filtering method that takes a Predicate. Pass a lambda that
 * keeps prices inside an inclusive budget range.
 */
package com.bridgelabz.java_lambdas;

import java.util.List;
import java.util.ArrayList;
import java.util.function.Predicate;

public class SelectPricesWithLambda {
    static List<Integer> select(List<Integer> prices, Predicate<Integer> withinBudget) {
        List<Integer> result = new ArrayList<>();
        // The predicate supplied by the caller decides which prices are included.
        for (int price : prices) {
            if (withinBudget.test(price)) {
                result.add(price);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = select(List.of(50, 100, 200, 220, 300), price -> price >= 100 && price <= 220);
        assert result.equals(List.of(100, 200, 220));
        System.out.println(result);
    }
}
