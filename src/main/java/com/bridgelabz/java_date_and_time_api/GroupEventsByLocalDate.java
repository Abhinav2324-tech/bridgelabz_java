/*
 * Group UTC event timestamps by the calendar date observed in a reporting
 * time zone. Preserve chronological order within each date.
 */
package com.bridgelabz.java_date_and_time_api;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class GroupEventsByLocalDate {
    static Map<LocalDate, List<Instant>> group(List<Instant> events, ZoneId reportingZone) {
        // Convert to the reporting zone before extracting the local date around midnight.
        return events.stream().sorted().collect(Collectors.groupingBy(
                event -> event.atZone(reportingZone).toLocalDate(), TreeMap::new, Collectors.toList()));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var before = Instant.parse("2026-08-19T18:29:59Z");
        var midnight = Instant.parse("2026-08-19T18:30:00Z");
        var after = midnight.plusSeconds(1);
        var result = group(List.of(after, before, midnight), ZoneId.of("Asia/Kolkata"));
        assert result.equals(Map.of(LocalDate.of(2026, 8, 19), List.of(before),
                LocalDate.of(2026, 8, 20), List.of(midnight, after)));
        System.out.println(result);
    }
}
