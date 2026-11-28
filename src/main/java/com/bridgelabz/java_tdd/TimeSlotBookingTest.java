/*
 * Medium: Specify a booking calendar that rejects overlaps but permits
 * adjacent half-open slots. Verify sorting and unchanged state after
 * rejection.
 */
package com.bridgelabz.java_tdd;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TimeSlotBookingTest {
    record Slot(int start, int end) {
        Slot {
            if (start < 0 || end > 1440 || start >= end) {
                throw new IllegalArgumentException("Expected a nonempty slot within a day");
            }
        }
    }

    private final List<Slot> slots = new ArrayList<>();

    boolean book(Slot candidate) {
        // Inspect existing slots before modifying the calendar.
        for (Slot existing : slots) {
            if (existing.start < candidate.end && candidate.start < existing.end) {
                return false;
            }
        }
        slots.add(candidate);
        slots.sort(Comparator.comparingInt(Slot::start));
        return true;
    }

    @Test
    void acceptsAdjacentBookingsInSortedOrder() {
        Assertions.assertTrue(book(new Slot(90, 120)));
        Assertions.assertTrue(book(new Slot(60, 90)));
        Assertions.assertEquals(List.of(new Slot(60, 90), new Slot(90, 120)), slots);
    }

    @Test
    void refusesContainmentWithoutChangingTheCalendar() {
        Assertions.assertTrue(book(new Slot(60, 120)));
        Assertions.assertFalse(book(new Slot(30, 140)));
        Assertions.assertEquals(List.of(new Slot(60, 120)), slots);
    }
}
