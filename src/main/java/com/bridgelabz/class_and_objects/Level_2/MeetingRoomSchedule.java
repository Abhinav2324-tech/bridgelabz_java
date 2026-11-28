/*
 * Medium: Store non-overlapping half-open bookings in a room's calendar.
 * Check only adjacent reservations and provide an immutable chronological
 * snapshot.
 */
package com.bridgelabz.class_and_objects.Level_2;

import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;

public class MeetingRoomSchedule {
    record Booking(int start, int end, String title) {
        Booking {
            if (start < 0 || end > 1440 || start >= end || title.isBlank()) {
                throw new IllegalArgumentException("Invalid booking");
            }
        }
    }

    private final NavigableMap<Integer, Booking> bookings = new TreeMap<>();

    boolean book(Booking request) {
        var previous = bookings.floorEntry(request.start);
        var next = bookings.ceilingEntry(request.start);
        // Non-overlap is an invariant, so only the two neighboring bookings can conflict.
        if (previous != null && previous.getValue().end > request.start
                || next != null && next.getKey() < request.end) {
            return false;
        }
        bookings.put(request.start, request);
        return true;
    }

    List<Booking> snapshot() {
        return List.copyOf(bookings.values());
    }

    public static void main(String[] args) {
        var room = new MeetingRoomSchedule();
        var first = new Booking(300, 360, "First");
        var later = new Booking(360, 405, "Later");
        boolean bookedLater = room.book(later);
        boolean bookedFirst = room.book(first);
        boolean overlap = room.book(new Booking(350, 365, "Conflict"));
        assert bookedLater && bookedFirst && !overlap && room.snapshot().equals(List.of(first, later));
        System.out.println(room.snapshot());
    }
}
