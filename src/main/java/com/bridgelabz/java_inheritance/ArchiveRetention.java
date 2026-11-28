/*
 * Medium: Extend a default file-retention policy for records with legal
 * holds. Preserve the base policy through super and include the expiry date
 * in retention.
 */
package com.bridgelabz.java_inheritance;

import java.time.LocalDate;
import java.util.Objects;

public class ArchiveRetention {
    static class Policy {
        private final long days;

        Policy(long days) {
            if (days < 0) {
                throw new IllegalArgumentException("Retention must be nonnegative");
            }
            this.days = days;
        }

        boolean retain(LocalDate stored, LocalDate now) {
            return !now.isAfter(stored.plusDays(days));
        }
    }

    static final class LegalPolicy extends Policy {
        private final LocalDate holdUntil;

        LegalPolicy(long days, LocalDate holdUntil) {
            super(days);
            this.holdUntil = Objects.requireNonNull(holdUntil);
        }

        @Override
        boolean retain(LocalDate stored, LocalDate now) {
            // A legal hold can extend, but cannot shorten, the base retention period.
            return !now.isAfter(holdUntil) || super.retain(stored, now);
        }
    }

    public static void main(String[] args) {
        var start = LocalDate.of(2026, 11, 1);
        Policy base = new Policy(10);
        Policy withHold = new LegalPolicy(10, start.plusDays(20));
        assert base.retain(start, start.plusDays(10)) && !base.retain(start, start.plusDays(11));
        assert withHold.retain(start, start.plusDays(20)) && !withHold.retain(start, start.plusDays(21));
        System.out.println(withHold.retain(start, start.plusDays(15)));
    }
}
