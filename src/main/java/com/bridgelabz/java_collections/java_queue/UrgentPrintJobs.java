/*
 * Medium: Process urgent jobs first using two FIFO queues, one for urgent
 * print jobs and another for regular jobs.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.List;

public class UrgentPrintJobs {
    private final Queue<String> urgent = new ArrayDeque<>();
    private final Queue<String> regular = new ArrayDeque<>();

    void add(String job, boolean isUrgent) {
        if (isUrgent) {
            urgent.add(job);
        } else {
            regular.add(job);
        }
    }

    String printNext() {
        // Poll the regular queue only when the urgent one is empty.
        return urgent.isEmpty() ? regular.poll() : urgent.remove();
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var printer = new UrgentPrintJobs();
        printer.add("Notes", false);
        printer.add("Report", true);
        printer.add("Worksheet", true);
        var order = List.of(printer.printNext(), printer.printNext(), printer.printNext());
        assert order.equals(List.of("Report", "Worksheet", "Notes")) && printer.printNext() == null;
        System.out.println(order);
    }
}
