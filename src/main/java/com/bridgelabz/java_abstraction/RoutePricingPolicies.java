/*
 * Medium: Use an abstract route quote to combine a common validation step
 * with different vehicle-specific distance rates and surcharges.
 */
package com.bridgelabz.java_abstraction;

public class RoutePricingPolicies {
    abstract static class Pricing {
        final long quote(int kilometers) {
            if (kilometers < 0) {
                throw new IllegalArgumentException("Distance must be nonnegative");
            }
            // Shared quote calculation delegates both price components to the policy.
            return (long) kilometers * rate() + baseCharge();
        }

        abstract int rate();
        abstract int baseCharge();
    }

    static final class Bike extends Pricing {
        int rate() { return 45; }
        int baseCharge() { return 0; }
    }

    static final class Van extends Pricing {
        int rate() { return 120; }
        int baseCharge() { return 600; }
    }

    public static void main(String[] args) {
        Pricing bike = new Bike();
        Pricing van = new Van();
        assert bike.quote(10) == 450 && van.quote(10) == 1800 && van.quote(0) == 600;
        System.out.println(van.quote(10));
    }
}
