/*
 * Medium: Have a customer thread wait for a kitchen thread to mark an order
 * ready. Check the status in a loop before continuing.
 */
package com.bridgelabz.java_multithreading;

public class WaitForOrderReady {
    private boolean ready;

    synchronized void markReady() {
        ready = true;
        notifyAll();
    }

    synchronized void waitUntilReady() throws InterruptedException {
        // Recheck after waking because waking alone does not guarantee readiness.
        while (!ready) {
            wait();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Run the sample and display the result at the command line.
        var order = new WaitForOrderReady();
        boolean[] collected = {false};
        Thread customer = new Thread(() -> {
            try {
                order.waitUntilReady();
                collected[0] = true;
            } catch (InterruptedException interrupted) {
                // Restore the interrupted status so calling code can observe the interruption.
                Thread.currentThread().interrupt();
            }
        });
        Thread kitchen = new Thread(order::markReady);
        // Start the worker so its task runs in a separate thread.
        customer.start();
        kitchen.start();
        // Wait for this thread to finish before using its result.
        kitchen.join();
        customer.join();
        assert collected[0];
        System.out.println("Order collected: " + collected[0]);
    }
}
