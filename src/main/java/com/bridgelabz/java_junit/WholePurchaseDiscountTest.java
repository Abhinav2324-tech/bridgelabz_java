/*
 * Medium: Calculate an integer discount of ten percent on purchases of at
 * least 500 and test the threshold and rounding.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class WholePurchaseDiscountTest {
    static int payable(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
        // Integer division rounds the discount down to whole units.
        return amount >= 500 ? amount - amount / 10 : amount;
    }

    @Test
    void appliesDiscountAtTheThreshold() {
        Assertions.assertEquals(499, payable(499));
        Assertions.assertEquals(450, payable(500));
        Assertions.assertEquals(458, payable(508));
    }

    @Test
    void rejectsNegativeAmount() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> payable(-1));
    }
}
