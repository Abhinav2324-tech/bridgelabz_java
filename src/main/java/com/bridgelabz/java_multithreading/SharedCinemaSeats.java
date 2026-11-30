/*
 * Medium: Let two threads request seats from a single booking counter.
 * Synchronize the availability check and seat deduction.
 */
package com.bridgelabz.java_multithreading;

public class SharedCinemaSeats {
    private int seats;

    SharedCinemaSeats(int seats) {
        // Store the values needed by the shared cinema seats.
        this.seats = seats;
    }

    synchronized boolean book(int count) {
        // Keep the check and deduction together so both threads cannot sell the same seats.
        if (count <= 0 || count > seats) {
            return false;
        }
        seats -= count;
        return true;
    }

    public static void main(String[] args) throws InterruptedException {
        // Run the sample and display the result at the command line.
        var cinema = new SharedCinemaSeats(5);
        boolean[] results = new boolean[2];
        Thread first = new Thread(() -> results[0] = cinema.book(4));
        Thread second = new Thread(() -> results[1] = cinema.book(4));
        // Start the worker so its task runs in a separate thread.
        first.start();
        second.start();
        // Wait for this thread to finish before using its result.
        first.join();
        second.join();
        assert results[0] != results[1] && cinema.seats == 1;
        System.out.println("Seats remaining: " + cinema.seats);
    }
}
