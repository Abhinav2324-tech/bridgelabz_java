/*
 * Resolve a local appointment time with an explicit daylight-saving
 * policy. Reject skipped times and select one occurrence for repeated times.
 */
package com.bridgelabz.java_date_and_time_api;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Optional;

public class ResolveAmbiguousAppointment {
    static Optional<ZonedDateTime> schedule(LocalDateTime local, ZoneId zone, boolean preferLater) {
        // Look up the valid offsets used by this operation.
        var offsets = zone.getRules().getValidOffsets(local);
        // Handle the offsets empty-value check before processing the input.
        if (offsets.isEmpty()) {
            return Optional.empty();
        }

        // ZoneRules returns the earlier offset first when the same local time occurs twice.
        int offsetIndex = preferLater ? offsets.size() - 1 : 0;
        return Optional.of(ZonedDateTime.ofStrict(local, offsets.get(offsetIndex), zone));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var zone = ZoneId.of("America/New_York");
        var repeated = LocalDateTime.of(2026, 11, 1, 1, 30);
        var result = schedule(repeated, zone, true).orElseThrow();
        assert result.toInstant().equals(Instant.parse("2026-11-01T06:30:00Z"));
        assert schedule(repeated, zone, false).orElseThrow().toInstant()
                .equals(Instant.parse("2026-11-01T05:30:00Z"));
        assert schedule(LocalDateTime.of(2026, 3, 8, 2, 30), zone, false).isEmpty();
        assert schedule(LocalDateTime.of(2026, 3, 8, 3, 30), zone, true).isPresent();
        System.out.println(result);
    }
}
