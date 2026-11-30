/*
 * Medium: Split a marks array between two runnable tasks. Start both threads
 * and join them before adding the partial totals.
 */
package com.bridgelabz.java_multithreading;

public class SumMarksWithTwoThreads {
    static class MarksTask implements Runnable {
        private final int[] marks;
        private final int start;
        private final int end;
        long sum;

        MarksTask(int[] marks, int start, int end) {
            // Store the values needed by the marks task.
            this.marks = marks;
            this.start = start;
            this.end = end;
        }

        public void run() {
            // Add each qualifying value to the running total.
            for (int index = start; index < end; index++) {
                sum += marks[index];
            }
        }
    }

    static long total(int[] marks) throws InterruptedException {
        int half = marks.length / 2;
        MarksTask first = new MarksTask(marks, 0, half);
        MarksTask second = new MarksTask(marks, half, marks.length);
        Thread left = new Thread(first);
        Thread right = new Thread(second);
        // Start the worker so its task runs in a separate thread.
        left.start();
        right.start();
        // Read both task results only after the threads have completed.
        left.join();
        // Wait for this thread to finish before using its result.
        right.join();
        return first.sum + second.sum;
    }

    public static void main(String[] args) throws InterruptedException {
        // Run the sample and display the result at the command line.
        long result = total(new int[]{50, 80, 75, 90, 60});
        assert result == 355 && total(new int[0]) == 0;
        System.out.println("Total marks: " + result);
    }
}
