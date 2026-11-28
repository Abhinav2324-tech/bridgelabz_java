/*
 * Medium: Implement percentage discounts in integer cents with a maximum
 * discount and half-up rounding, then test boundary cases with JUnit.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DiscountPolicyTest {
    static int priceAfterDiscount(int cents, int percent, int maximumDiscount) {
        if (cents < 0 || percent < 0 || percent > 100 || maximumDiscount < 0) {
            throw new IllegalArgumentException("Invalid discount inputs");
        }
        // Add half the denominator before integer division to round half up.
        long rounded = ((long) cents * percent + 50) / 100;
        return cents - (int) Math.min(rounded, maximumDiscount);
    }

    @Test
    void roundsHalfCentsAndAppliesCap() {
        Assertions.assertEquals(50, priceAfterDiscount(101, 50, 100));
        Assertions.assertEquals(91, priceAfterDiscount(101, 50, 10));
    }

    @Test
    void handlesFullDiscountAndRejectsInvalidPercentage() {
        Assertions.assertEquals(0, priceAfterDiscount(25, 100, 25));
        Assertions.assertThrows(IllegalArgumentException.class, () -> priceAfterDiscount(25, 101, 25));
    }
}
