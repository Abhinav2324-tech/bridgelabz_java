/*
 * Medium: Represent each document as a Runnable. Synchronize the printer so
 * the lines of one document stay together even if both documents start at
 * once.
 */
package com.bridgelabz.java_multithreading;

public class PrintTwoDocuments {
    static class Printer {
        private final java.util.List<String> output = new java.util.ArrayList<>();

        synchronized void print(String document, String... lines) {
            // Hold the same lock for every line of the current document.
            for (String line : lines) {
                output.add(document + ": " + line);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Printer printer = new Printer();
        Runnable report = () -> printer.print("Report", "Title", "Total");
        Runnable memo = () -> printer.print("Memo", "Subject", "Note");
        Thread first = new Thread(report);
        Thread second = new Thread(memo);
        first.start();
        second.start();
        first.join();
        second.join();
        var lines = printer.output;
        assert lines.size() == 4 && lines.get(0).split(":")[0].equals(lines.get(1).split(":")[0]);
        lines.forEach(System.out::println);
    }
}
