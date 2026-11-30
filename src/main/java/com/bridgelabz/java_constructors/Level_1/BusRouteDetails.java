/*
 * Medium: Use constructor overloading for a bus route with or without a fare.
 * Print route details and calculate the fare for a group.
 */
package com.bridgelabz.java_constructors.Level_1;

public class BusRouteDetails {
    private final String route;
    private final int fare;

    BusRouteDetails(String route) {
        // Store the values needed by the bus route details.
        this(route, 20);
    }

    BusRouteDetails(String route, int fare) {
        // Store the values needed by the bus route details.
        if (fare < 0) {
            throw new IllegalArgumentException("Fare must be nonnegative");
        }
        this.route = route;
        this.fare = fare;
    }

    long total(int people) {
        if (people < 1) {
            throw new IllegalArgumentException("Passenger count must be positive");
        }
        // Each passenger pays the fare selected by the constructor.
        return fare * (long) people;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var standard = new BusRouteDetails("Main Road");
        var express = new BusRouteDetails("Station Express", 40);
        assert standard.total(3) == 60 && express.total(3) == 120;
        System.out.println(express.route + ": " + express.total(3));
    }
}
