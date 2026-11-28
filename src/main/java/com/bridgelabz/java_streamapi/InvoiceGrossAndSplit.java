/*
 * Medium: Use a teeing collector to compute taxable and exempt invoice
 * subtotals in a single pass over the stream.
 */
package com.bridgelabz.java_streamapi;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class InvoiceGrossAndSplit {
    record Line(BigDecimal amount, boolean taxable) {}
    record Subtotals(BigDecimal taxable, BigDecimal exempt) {
        BigDecimal gross() {
            return taxable.add(exempt);
        }
    }

    static Subtotals summarize(List<Line> lines) {
        var amounts = Collectors.reducing(BigDecimal.ZERO, Line::amount, BigDecimal::add);
        // Send each line to two downstream filters and combine the final subtotals.
        return lines.stream().collect(Collectors.teeing(
                Collectors.filtering(Line::taxable, amounts),
                Collectors.filtering(line -> !line.taxable(), amounts), Subtotals::new));
    }

    public static void main(String[] args) {
        var result = summarize(List.of(new Line(new BigDecimal("2.20"), true),
                new Line(new BigDecimal("1.30"), true), new Line(new BigDecimal("4.00"), false)));
        assert result.gross().equals(new BigDecimal("7.50")) && result.exempt().equals(new BigDecimal("4.00"));
        System.out.println(result);
    }
}
