/*
 * Medium: Find the longest streak in an unordered collection of dates. Ignore
 * duplicate dates and handle boundaries between months and years.
 */
package com.bridgelabz.java_methods.Level_2;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class ConsecutiveDateStreak {
    static int longest(List<LocalDate> visits) {
        var ordered = visits.stream().distinct().sorted().toList();
        int run = 0;
        int best = 0;
        LocalDate previous = null;
        // Track a run only when consecutive dates are one calendar day apart.
        for (LocalDate visit : ordered) {
            run = previous != null && adjacent(previous, visit) ? run + 1 : 1;
            best = Math.max(best, run);
            previous = visit;
        }
        return best;
    }

    private static boolean adjacent(LocalDate earlier, LocalDate later) {
        return ChronoUnit.DAYS.between(earlier, later) == 1;
    }

    public static void main(String[] args) {
        var last = LocalDate.of(2024, 12, 31);
        int result = longest(List.of(last.plusDays(1), last, last.minusDays(1), last, last.plusDays(4)));
        assert result == 3 && longest(List.of()) == 0;
        System.out.println(result);
    }
}
