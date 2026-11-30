/*
 * Deliver each order event to an audit log and a metrics sink using one
 * composed callback.
 */
package com.bridgelabz.java_functional_interface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;

public class FanOutOrderEvents {
    record Event(String orderId, String status) {}

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var auditLog = new ArrayList<String>();
        var statusCounts = new HashMap<String, Integer>();
        Consumer<Event> audit = event -> auditLog.add(event.orderId() + " " + event.status());
        Consumer<Event> count = event -> statusCounts.merge(event.status(), 1, Integer::sum);

        // andThen invokes the audit action before updating the metrics for the same event.
        List.of(new Event("A", "PACKED"), new Event("B", "PACKED"), new Event("A", "SENT"))
                .forEach(audit.andThen(count));

        assert auditLog.equals(List.of("A PACKED", "B PACKED", "A SENT"));
        assert statusCounts.get("PACKED") == 2 && statusCounts.get("SENT") == 1;
        System.out.println(auditLog);
    }
}
