/*
 * Medium: Track perishable stock with an expiry date. Reject expired use and
 * oversized requests without changing remaining stock.
 */
package com.bridgelabz.class_and_objects.Level_1;

import java.time.LocalDate;
import java.util.Objects;

public class PantryBatch {
    private final LocalDate expires;
    private int remaining;

    PantryBatch(int units, LocalDate expires) {
        if (units < 0) {
            throw new IllegalArgumentException("Units must be nonnegative");
        }
        this.expires = Objects.requireNonNull(expires);
        remaining = units;
    }

    boolean use(int units, LocalDate today) {
        if (units < 1) {
            throw new IllegalArgumentException("Units must be positive");
        }
        // Expiry day is inclusive, and failed requests leave the object intact.
        if (today.isAfter(expires) || units > remaining) {
            return false;
        }
        remaining -= units;
        return true;
    }

    public static void main(String[] args) {
        var date = LocalDate.of(2026, 11, 28);
        var batch = new PantryBatch(4, date);
        boolean oversized = batch.use(5, date);
        boolean expired = batch.use(1, date.plusDays(1));
        boolean used = batch.use(3, date);
        assert !oversized && !expired && used && batch.remaining == 1;
        System.out.println(batch.remaining);
    }
}
