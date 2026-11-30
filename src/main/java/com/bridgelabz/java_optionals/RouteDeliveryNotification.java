/*
 * Create an SMS notification for a customer with a usable phone number.
 * Otherwise, record a message for the support queue.
 */
package com.bridgelabz.java_optionals;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RouteDeliveryNotification {
    static void route(String orderId, String phone, List<String> sms, List<String> support) {
        // ifPresentOrElse runs exactly one action after normalization and validation.
        Optional.ofNullable(phone).map(String::strip).filter(value -> value.matches("\\+[1-9]\\d{7,14}"))
                .ifPresentOrElse(number -> sms.add(number + " -> " + orderId),
                        () -> support.add("Missing phone for " + orderId));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var sms = new ArrayList<String>();
        var support = new ArrayList<String>();
        route("O1", " +919876543210 ", sms, support);
        route("O2", null, sms, support);
        route("O3", "123", sms, support);
        assert sms.equals(List.of("+919876543210 -> O1"));
        assert support.equals(List.of("Missing phone for O2", "Missing phone for O3"));
        System.out.println(sms + " / " + support);
    }
}
