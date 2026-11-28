/*
 * Medium: Parse a compact hours-minutes-seconds duration in that order,
 * allowing omitted units and rejecting out-of-range minute or second
 * components.
 */
package com.bridgelabz.java_regex;

import java.time.Duration;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

public class DurationTextParser {
    private static final Pattern PARTS = Pattern.compile("(?:(\\d{1,6})h)?(?:(\\d{1,2})m)?(?:(\\d{1,2})s)?");

    static Duration parse(String text) {
        var match = PARTS.matcher(text);
        if (text.isEmpty() || !match.matches()) {
            throw new IllegalArgumentException("Invalid duration syntax");
        }
        // Missing groups represent zero for that unit.
        int hours = component(match, 1);
        int minutes = component(match, 2);
        int seconds = component(match, 3);
        if (minutes >= 60 || seconds >= 60) {
            throw new IllegalArgumentException("Minutes and seconds must be below 60");
        }
        return Duration.ofHours(hours).plusMinutes(minutes).plusSeconds(seconds);
    }

    private static int component(MatchResult match, int group) {
        return match.group(group) == null ? 0 : Integer.parseInt(match.group(group));
    }

    public static void main(String[] args) {
        var result = parse("2h15m9s");
        assert result.equals(Duration.ofSeconds(8109));
        assert parse("19s").toSeconds() == 19;
        System.out.println(result);
    }
}
