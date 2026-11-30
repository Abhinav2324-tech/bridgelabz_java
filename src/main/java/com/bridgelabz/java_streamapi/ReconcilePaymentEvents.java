/*
 * Difficult: Collapse duplicate payment events into the latest state for
 * each payment, then total the settled amounts by account.
 */
package com.bridgelabz.java_streamapi;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ReconcilePaymentEvents {
    enum Status { PENDING, SETTLED, REVERSED }

    record Payment(String id, String account, long cents, int version, Status status) {}

    static Map<String, Long> settledTotals(List<Payment> events) {
        // Versions increase per payment and repeated copies of a version have identical content.
        var latest = events.stream().collect(Collectors.toMap(Payment::id, Function.identity(),
                BinaryOperator.maxBy(Comparator.comparingInt(Payment::version))));

        // Filtering before deduplication would incorrectly retain reversed payments.
        return latest.values().stream().filter(payment -> payment.status() == Status.SETTLED)
                .collect(Collectors.groupingBy(Payment::account, TreeMap::new,
                        Collectors.summingLong(Payment::cents)));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var settled = new Payment("p2", "A", 720, 2, Status.SETTLED);
        var events = List.of(new Payment("p1", "A", 500, 3, Status.REVERSED), settled,
                new Payment("p1", "A", 500, 2, Status.SETTLED), settled,
                new Payment("p2", "A", 720, 1, Status.PENDING),
                new Payment("p3", "B", 50, 1, Status.SETTLED));
        var result = settledTotals(events);
        assert result.equals(Map.of("A", 720L, "B", 50L));
        System.out.println(result);
    }
}
