/*
 * Medium: Accept pricing rules as lambdas and apply them in the given order.
 * Use decimal prices so discounts and surcharges combine predictably.
 */
package com.bridgelabz.java_lambdas;

import java.math.BigDecimal;
import java.util.List;
import java.util.function.UnaryOperator;

public class ComposePriceRules {
    static UnaryOperator<BigDecimal> compose(List<UnaryOperator<BigDecimal>> rules) {
        var snapshot = List.copyOf(rules);
        return price -> {
            // Feed each rule the price returned by the preceding rule.
            BigDecimal current = price;
            for (var rule : snapshot) {
                current = rule.apply(current);
            }
            return current;
        };
    }

    public static void main(String[] args) {
        var price = compose(List.of(value -> value.multiply(new BigDecimal("0.90")),
                                    value -> value.add(new BigDecimal("3.00"))));
        BigDecimal result = price.apply(new BigDecimal("20.00"));
        assert result.compareTo(new BigDecimal("21.00")) == 0;
        System.out.println(result);
    }
}
