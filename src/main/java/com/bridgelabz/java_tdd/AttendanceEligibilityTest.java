/*
 * Medium: Use examples to specify when a student meets a 75-percent
 * attendance requirement. Test the exact boundary and invalid counts.
 */
package com.bridgelabz.java_tdd;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class AttendanceEligibilityTest {
    static boolean eligible(int attended, int classes) {
        if (classes <= 0 || attended < 0 || attended > classes) {
            throw new IllegalArgumentException("Invalid attendance counts");
        }
        // Compare fractions by multiplying both sides to keep the boundary exact.
        return attended * 4L >= classes * 3L;
    }

    @Test
    void distinguishesTheBoundary() {
        Assertions.assertTrue(eligible(15, 20));
        Assertions.assertFalse(eligible(14, 20));
        Assertions.assertTrue(eligible(20, 20));
    }

    @Test
    void rejectsInvalidCounts() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> eligible(5, 0));
        Assertions.assertThrows(IllegalArgumentException.class, () -> eligible(8, 7));
    }
}
