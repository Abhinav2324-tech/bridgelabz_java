/*
 * Medium: Sort inclusive integer intervals and merge overlapping pairs,
 * including pairs sharing an endpoint. Preserve gaps.
 */
package com.bridgelabz.java_sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MergeOverlappingIntervals {
    record Interval(int start, int end) {
        Interval {
            if (end < start) {
                throw new IllegalArgumentException("End must follow or equal start");
            }
        }
    }

    static List<Interval> merge(List<Interval> intervals) {
        var ordered = new ArrayList<>(intervals);
        ordered.sort(Comparator.comparingInt(Interval::start));
        var result = new ArrayList<Interval>();
        // With starts sorted, only the most recently merged interval can overlap the next one.
        for (Interval next : ordered) {
            if (result.isEmpty() || result.getLast().end < next.start) {
                result.add(next);
            } else {
                Interval previous = result.removeLast();
                result.add(new Interval(previous.start, Math.max(previous.end, next.end)));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        var result = merge(List.of(new Interval(6, 9), new Interval(1, 3),
                                  new Interval(3, 5), new Interval(2, 4)));
        assert result.equals(List.of(new Interval(1, 5), new Interval(6, 9)));
        System.out.println(result);
    }
}
