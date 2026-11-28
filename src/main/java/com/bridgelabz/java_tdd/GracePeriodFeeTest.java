/*
 * Medium: Specify a parking fee with a 15-minute grace period, ceiling-hour
 * billing beyond it, and a daily cap. Test exact boundaries and invalid
 * input.
 */
package com.bridgelabz.java_tdd;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GracePeriodFeeTest {
    static int fee(int minutes) {
        if (minutes < 0 || minutes > 1440) {
            throw new IllegalArgumentException("Duration must fit within one day");
        }
        if (minutes <= 15) {
            return 0;
        }
        // Beyond the grace period, any partial billable hour counts as a full hour.
        int billableMinutes = minutes - 15;
        return Math.min(1_200, (billableMinutes + 59) / 60 * 300);
    }

    @Test
    void testsGracePeriodAndFirstHourBoundary() {
        Assertions.assertEquals(0, fee(15));
        Assertions.assertEquals(300, fee(16));
        Assertions.assertEquals(300, fee(75));
        Assertions.assertEquals(600, fee(76));
    }

    @Test
    void appliesCapAndRejectsOutOfRangeDurations() {
        Assertions.assertEquals(1_200, fee(1_440));
        Assertions.assertThrows(IllegalArgumentException.class, () -> fee(1_441));
    }
}
