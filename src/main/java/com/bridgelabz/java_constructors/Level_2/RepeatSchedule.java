/*
 * Medium: Construct a recurring date series either with a start or with an
 * inclusive end. Normalize both constructor forms while validating interval
 * and count.
 */
package com.bridgelabz.java_constructors.Level_2;

import java.time.LocalDate;
import java.util.Objects;

public class RepeatSchedule {
    enum Anchor { START, END }

    private final LocalDate start;
    private final int intervalDays;
    private final int count;

    RepeatSchedule(LocalDate start, int intervalDays, int count) {
        this(start, intervalDays, count, Anchor.START);
    }

    RepeatSchedule(LocalDate date, int intervalDays, int count, Anchor anchor) {
        if (intervalDays < 1 || count < 1) {
            throw new IllegalArgumentException("Interval and count must be positive");
        }
        Objects.requireNonNull(date);
        Objects.requireNonNull(anchor);
        long span = (long) intervalDays * (count - 1);
        // Perform date arithmetic in the constructor so both endpoints are valid.
        start = anchor == Anchor.START ? date : date.minusDays(span);
        start.plusDays(span);
        this.intervalDays = intervalDays;
        this.count = count;
    }

    LocalDate occurrence(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException(index);
        }
        return start.plusDays((long) index * intervalDays);
    }

    public static void main(String[] args) {
        var first = LocalDate.of(2026, 11, 28);
        var forward = new RepeatSchedule(first, 2, 4);
        var backward = new RepeatSchedule(first.plusDays(6), 2, 4, Anchor.END);
        assert backward.occurrence(0).equals(first) && forward.occurrence(3).equals(backward.occurrence(3));
        System.out.println(backward.occurrence(3));
    }
}
