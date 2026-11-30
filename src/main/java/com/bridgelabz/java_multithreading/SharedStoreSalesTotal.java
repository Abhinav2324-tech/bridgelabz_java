/*
 * Medium: Have two cashiers record sales on a shared register. Use a
 * synchronized method to prevent lost updates to the total.
 */
package com.bridgelabz.java_multithreading;

public class SharedStoreSalesTotal {
    private long total;

    synchronized void recordSale(int amount) {
        // Reject the invalid input before it reaches the calculation.
        if (amount < 0) {
            throw new IllegalArgumentException("Sale must be nonnegative");
        }
        // Updating the shared total is one synchronized operation.
        total = Math.addExact(total, amount);
    }

    void recordAll(int[] amounts) {
        // Visit each amount in the amounts.
        for (int amount : amounts) {
            recordSale(amount);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Run the sample and display the result at the command line.
        var register = new SharedStoreSalesTotal();
        Thread first = new Thread(() -> register.recordAll(new int[]{20, 35, 15}));
        Thread second = new Thread(() -> register.recordAll(new int[]{30, 50, 40}));
        // Start the worker so its task runs in a separate thread.
        first.start();
        second.start();
        // Wait for this thread to finish before using its result.
        first.join();
        second.join();
        assert register.total == 190;
        System.out.println("Total sales: " + register.total);
    }
}
