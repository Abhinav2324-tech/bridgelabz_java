/*
 * Medium: Assign each bus a final registration number and share a static
 * depot name across all buses. Change the depot and display both buses.
 */
package com.bridgelabz.java_keywords;

public class BusFleetRegistration {
    private static String depot = "Central";
    private final int registration;

    BusFleetRegistration(int registration) {
        // Store the values needed by the bus fleet registration.
        this.registration = registration;
    }

    static void moveDepot(String updated) {
        // A static field is shared by every bus.
        depot = updated;
    }

    String details() {
        return registration + " - " + depot;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var first = new BusFleetRegistration(101);
        var second = new BusFleetRegistration(102);
        System.out.println(first.details());
        moveDepot("North");
        assert first.details().equals("101 - North") && second.details().equals("102 - North");
        System.out.println(second.details());
    }
}
