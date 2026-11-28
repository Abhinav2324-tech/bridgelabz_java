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
        packer.start();
        // Join the packer first so shipping never starts before packing finishes.
        packer.join();
        shipper.start();
        shipper.join();
        return steps;
    }

    public static void main(String[] args) throws InterruptedException {
        var result = process("Order 12");
        assert result.equals(java.util.List.of("Packed Order 12", "Shipped Order 12"));
        result.forEach(System.out::println);
    }
}
