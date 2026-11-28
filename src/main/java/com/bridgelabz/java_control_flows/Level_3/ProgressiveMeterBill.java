/*
 * Medium: Calculate a nonnegative usage bill in cents across three
 * progressive tiers, charging each rate only for units in that tier.
 */
package com.bridgelabz.java_control_flows.Level_3;

public class ProgressiveMeterBill {
    static long bill(int units) {
        if (units < 0) {
            throw new IllegalArgumentException("Usage must be nonnegative");
        }
        int[] tierEnds = {100, 250, Integer.MAX_VALUE};
        int[] rates = {5, 8, 12};
        long total = 0;
        int previous = 0;
        // Charge only the unbilled units that fit in the current tier.
        for (int tier = 0; tier < rates.length && previous < units; tier++) {
            int covered = Math.min(units, tierEnds[tier]);
            total += (long) (covered - previous) * rates[tier];
            previous = covered;
        }
        return total;
    }

    public static void main(String[] args) {
        assert bill(100) == 500 && bill(250) == 1700 && bill(251) == 1712;
        System.out.println(bill(275));
    }
}
