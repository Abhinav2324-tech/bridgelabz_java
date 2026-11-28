/*
 * Medium: Implement a delivery charge with separate prices for local and
 * longer trips. Test the distance boundary, longer trips and invalid input.
 */
package com.bridgelabz.java_tdd;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class CalculateDeliveryChargeTest {
    static long charge(int distance) {
        if (distance < 1) {
            throw new IllegalArgumentException("Distance must be positive");
        }
        // The basic fee covers the first five kilometers.
        return 40 + Math.max(0, distance - 5) * 8L;
    }

    @Test
    void chargesOnlyExtraDistanceAboveFive() {
        Assertions.assertEquals(40, charge(1));
        Assertions.assertEquals(40, charge(5));
        Assertions.assertEquals(48, charge(6));
        Assertions.assertEquals(80, charge(10));
    }

    @Test
    void rejectsNonpositiveDistance() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> charge(0));
    }
}
