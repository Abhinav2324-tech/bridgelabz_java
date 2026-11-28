/*
 * Medium: Have two cashiers record sales on a shared register. Use a
 * synchronized method to prevent lost updates to the total.
 */
package com.bridgelabz.java_multithreading;

public class SharedStoreSalesTotal {
    private long total;

    synchronized void recordSale(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Sale must be nonnegative");
        }
        // Updating the shared total is one synchronized operation.
        total = Math.addExact(total, amount);
    }

    void recordAll(int[] amounts) {
        for (int amount : amounts) {
            recordSale(amount);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        var register = new SharedStoreSalesTotal();
        Thread first = new Thread(() -> register.recordAll(new int[]{20, 35, 15}));
        Thread second = new Thread(() -> register.recordAll(new int[]{30, 50, 40}));
        first.start();
        second.start();
        first.join();
        second.join();
        assert register.total == 190;
        System.out.println("Total sales: " + register.total);
    }
}
