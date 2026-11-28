/*
 * Medium: Implement overlap checks for half-open time intervals. Use JUnit to
 * distinguish containment, adjacency, and invalid ranges.
 */
package com.bridgelabz.java_junit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class IntervalOverlapTest {
    record Interval(int start, int end) {
        Interval {
            if (start >= end) {
                throw new IllegalArgumentException("Interval must have positive length");
            }
        }

        boolean overlaps(Interval other) {
            // A shared endpoint alone is outside one of the half-open intervals.
            return start < other.end && other.start < end;
        }
    }

    @Test
    void distinguishesContainmentFromAdjacency() {
        var block = new Interval(10, 20);
        Assertions.assertTrue(block.overlaps(new Interval(12, 18)));
        Assertions.assertTrue(block.overlaps(new Interval(8, 12)));
        Assertions.assertFalse(block.overlaps(new Interval(20, 24)));
    }

    @Test
    void rejectsEmptyIntervals() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Interval(10, 10));
    }
}
