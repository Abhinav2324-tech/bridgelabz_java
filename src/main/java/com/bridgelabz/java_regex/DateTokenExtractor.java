/*
 * Medium: Extract ISO-style date tokens with a regex, then use calendar
 * validation to discard impossible dates.
 */
package com.bridgelabz.java_regex;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class DateTokenExtractor {
    private static final Pattern DATE = Pattern.compile("(?<![\\p{Alnum}])\\d{4}-\\d{2}-\\d{2}(?![\\p{Alnum}])");

    static List<LocalDate> extract(String text) {
        var matcher = DATE.matcher(text);
        List<LocalDate> dates = new ArrayList<>();
        while (matcher.find()) {
            // The regex checks shape, while LocalDate checks calendar rules.
            try {
                dates.add(LocalDate.parse(matcher.group()));
            } catch (DateTimeParseException invalid) {
                continue;
            }
        }
        return dates;
    }

    public static void main(String[] args) {
        var result = extract("2024-02-29, 2023-02-29, x2025-01-01, 2026-11-28");
        assert result.equals(List.of(LocalDate.of(2024, 2, 29), LocalDate.of(2026, 11, 28)));
        System.out.println(result);
    }
}
