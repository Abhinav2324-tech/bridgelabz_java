/*
 * Generate monthly billing dates from an original billing day. Clamp the
 * day in shorter months and restore it when later months permit it.
 */
package com.bridgelabz.java_date_and_time_api;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.IntStream;

public class PlanMonthEndBilling {
    static List<LocalDate> dates(YearMonth firstMonth, int billingDay, int months) {
        if (months < 0 || billingDay < 1 || billingDay > 31) {
            throw new IllegalArgumentException("Expected a day from 1 to 31 and a nonnegative month count");
        }

        // Derive every date from its YearMonth so February cannot shift the March billing day.
        return IntStream.range(0, months).mapToObj(firstMonth::plusMonths)
                .map(month -> month.atDay(Math.min(billingDay, month.lengthOfMonth()))).toList();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var result = dates(YearMonth.of(2028, 1), 31, 4);
        assert result.equals(List.of(LocalDate.of(2028, 1, 31), LocalDate.of(2028, 2, 29),
                LocalDate.of(2028, 3, 31), LocalDate.of(2028, 4, 30)));
        assert dates(YearMonth.of(2027, 2), 31, 1).equals(List.of(LocalDate.of(2027, 2, 28)));
        System.out.println(result);
    }
}
