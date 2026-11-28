/*
 * Medium: Model a base service agreement with a common delay validation and
 * tier-specific credit rules. Check polymorphic quotes for the same downtime.
 */
package com.bridgelabz.java_inheritance;

import java.util.List;

public class ServiceCredits {
    abstract static class Agreement {
        final int credit(int downtimeMinutes) {
            if (downtimeMinutes < 0) {
                throw new IllegalArgumentException("Downtime must be nonnegative");
            }
            // Keep validation in the parent before dispatching to the subclass policy.
            return compute(downtimeMinutes);
        }

        abstract int compute(int downtimeMinutes);
    }

    static final class Standard extends Agreement {
        @Override
        int compute(int minutes) {
            return (int) Math.min(1000L, minutes / 30 * 100L);
        }
    }

    static final class Premium extends Agreement {
        @Override
        int compute(int minutes) {
            return (int) Math.min(5000L, 30L * Math.max(0, minutes - 5));
        }
    }

    public static void main(String[] args) {
        List<Agreement> agreements = List.of(new Standard(), new Premium());
        var result = agreements.stream().map(agreement -> agreement.credit(65)).toList();
        assert result.equals(List.of(200, 1800));
        assert new Standard().credit(Integer.MAX_VALUE) == 1000;
        System.out.println(result);
    }
}
