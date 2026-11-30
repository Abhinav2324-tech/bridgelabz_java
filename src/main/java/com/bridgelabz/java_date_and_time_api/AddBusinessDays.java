/*
 * Calculate a deadline by advancing through calendar dates and counting
 * only weekdays that are absent from the holiday calendar.
 */
package com.bridgelabz.java_date_and_time_api;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Set;

public class AddBusinessDays {
    static LocalDate deadline(LocalDate start, int days, Set<LocalDate> holidays) {
        // Reject the invalid input before it reaches the calculation.
        if (days < 0) {
            throw new IllegalArgumentException("Expected a nonnegative business-day count");
        }

        var date = start;
        while (days > 0) {
            // Advance before counting so the starting date is excluded.
            date = date.plusDays(1);
            var weekday = date.getDayOfWeek();
            if (weekday != DayOfWeek.SATURDAY && weekday != DayOfWeek.SUNDAY && !holidays.contains(date)) {
                days--;
            }
        }
        return date;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var friday = LocalDate.of(2026, 5, 29);
        var holidays = Set.of(LocalDate.of(2026, 6, 1));
        var result = deadline(friday, 2, holidays);
        assert result.equals(LocalDate.of(2026, 6, 3));
        assert deadline(friday, 0, holidays).equals(friday);
        System.out.println(result);
    }
}
