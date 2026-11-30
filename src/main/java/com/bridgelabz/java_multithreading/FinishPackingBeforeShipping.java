/*
 * Medium: Start a packing thread and wait for it to finish before starting a
 * shipping thread. Print each operation in order.
 */
package com.bridgelabz.java_multithreading;

public class FinishPackingBeforeShipping {
    static java.util.List<String> process(String order) throws InterruptedException {
        var steps = new java.util.ArrayList<String>();
        Thread packer = new Thread(() -> steps.add("Packed " + order));
        Thread shipper = new Thread(() -> steps.add("Shipped " + order));
        // Start the worker so its task runs in a separate thread.
        packer.start();
        // Join the packer first so shipping never starts before packing finishes.
        packer.join();
        shipper.start();
        // Wait for this thread to finish before using its result.
        shipper.join();
        return steps;
    }

    public static void main(String[] args) throws InterruptedException {
        // Run the sample and display the result at the command line.
        var result = process("Order 12");
        assert result.equals(java.util.List.of("Packed Order 12", "Shipped Order 12"));
        result.forEach(System.out::println);
    }
}
