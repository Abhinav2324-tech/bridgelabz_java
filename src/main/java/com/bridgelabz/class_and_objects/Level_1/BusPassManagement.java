/*
 * Medium: Track rides and expiry for each bus pass. Attempt to use valid,
 * expired, and empty passes, and display their remaining rides.
 */
package com.bridgelabz.class_and_objects.Level_1;

public class BusPassManagement {
    private final String passenger;
    private final int lastValidDay;
    private int rides;

    BusPassManagement(String passenger, int rides, int lastValidDay) {
        // Store the values needed by the bus pass management.
        if (rides < 0 || lastValidDay < 1) {
            throw new IllegalArgumentException("Invalid pass");
        }
        this.passenger = passenger;
        this.rides = rides;
        this.lastValidDay = lastValidDay;
    }

    boolean use(int day) {
        // Deduct a ride only when the date and remaining balance are valid.
        if (day < 1 || day > lastValidDay || rides == 0) {
            return false;
        }
        rides--;
        return true;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        BusPassManagement[] passes = {new BusPassManagement("Anu", 2, 12),
                new BusPassManagement("Ravi", 3, 8), new BusPassManagement("Neha", 0, 15)};
        int accepted = 0;
        // Visit each pass in the passes.
        for (var pass : passes) {
            boolean used = pass.use(10);
            accepted += used ? 1 : 0;
            System.out.println(pass.passenger + ": " + used + ", " + pass.rides + " rides left");
        }
        assert accepted == 1 && passes[1].rides == 3;
    }
}
