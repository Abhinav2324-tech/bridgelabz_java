/*
 * Medium: Implement a shipping tariff and use JUnit to test both weight
 * thresholds and invalid weights.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ShippingCostTest {
    static int costInCents(int grams) {
        if (grams <= 0 || grams > 20_000) {
            throw new IllegalArgumentException("Unsupported weight");
        }
        // Both thresholds belong to the cheaper tier.
        if (grams <= 500) {
            return 400;
        }
        return grams <= 2_000 ? 700 : 1200;
    }

    @Test
    void checksBothTierBoundaries() {
        Assertions.assertAll(
                () -> Assertions.assertEquals(400, costInCents(500)),
                () -> Assertions.assertEquals(700, costInCents(501)),
                () -> Assertions.assertEquals(700, costInCents(2_000)),
                () -> Assertions.assertEquals(1200, costInCents(2_001)));
    }

    @Test
    void rejectsUnsupportedWeight() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> costInCents(0));
        Assertions.assertThrows(IllegalArgumentException.class, () -> costInCents(20_001));
    }
}
