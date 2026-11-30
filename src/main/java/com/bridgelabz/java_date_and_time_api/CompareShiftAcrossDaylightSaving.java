/*
 * Calculate the actual elapsed duration of an overnight shift when a
 * daylight-saving transition changes the local clock.
 */
package com.bridgelabz.java_date_and_time_api;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class CompareShiftAcrossDaylightSaving {
    static Duration elapsed(ZonedDateTime start, ZonedDateTime finish) {
        // Convert both endpoints to instants so offset changes are reflected in elapsed hours.
        return Duration.between(start.toInstant(), finish.toInstant());
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var zone = ZoneId.of("America/New_York");
        var springStart = LocalDateTime.of(2026, 3, 7, 22, 0).atZone(zone);
        var springEnd = LocalDateTime.of(2026, 3, 8, 6, 0).atZone(zone);
        var result = elapsed(springStart, springEnd);
        assert result.equals(Duration.ofHours(7));

        var autumnStart = LocalDateTime.of(2026, 10, 31, 22, 0).atZone(zone);
        var autumnEnd = LocalDateTime.of(2026, 11, 1, 6, 0).atZone(zone);
        assert elapsed(autumnStart, autumnEnd).equals(Duration.ofHours(9));
        System.out.println(result);
    }
}
