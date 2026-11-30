/*
 * Coordinates two threads so they print odd and even numbers in sequence.
 */
package com.bridgelabz.java_multithreading;
import java.util.*;

class Counter {

    private int count = 1;
    private int limit;

    public Counter(int limit) {
        // Store the values needed by the counter.
        this.limit = limit;
    }

    public synchronized void printNumbers(int remainder) {

        // Check whose turn it is before printing and advancing the shared counter.
        while (count <= limit) {

            while (count <= limit && count % 2 != remainder) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    // Restore the interrupted status so calling code can observe the interruption.
                    Thread.currentThread().interrupt();
                    notifyAll();
                    return;
                }
            }

            if (count > limit) {
                notifyAll();
                break;
            }

            System.out.println(
                    Thread.currentThread().getName() + " : " + count
            );

            count++;

            notifyAll();
        }
    }
}

public class ThreadCounter {
    public static void main(String[] args) {

        // Open the console input used by this example.
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter limit: ");
            int limit = sc.nextInt();

            if (limit <= 0) {
                System.out.println("Enter a positive number");
                return;
            }

            Counter counter = new Counter(limit);

            Thread t1 = new Thread(
                    () -> counter.printNumbers(1), "Thread 1"
            );

            Thread t2 = new Thread(
                    () -> counter.printNumbers(0), "Thread 2"
            );

            // Start the worker so its task runs in a separate thread.
            t1.start();
            t2.start();

            // Wait for this thread to finish before using its result.
            t1.join();
            t2.join();

            System.out.println("Counting completed");

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Enter an integer.");
        } catch (InterruptedException e) {
            // Restore the interrupted status so calling code can observe the interruption.
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted");
        } finally {
            sc.close();
        }
    }
}