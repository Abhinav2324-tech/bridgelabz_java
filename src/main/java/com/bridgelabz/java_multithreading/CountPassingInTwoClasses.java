/*
 * Medium: Run one thread per class to count passing marks. Keep the counts
 * separate and compare them after both threads finish.
 */
package com.bridgelabz.java_multithreading;

public class CountPassingInTwoClasses {
    static class Classroom implements Runnable {
        private final int[] marks;
        int passed;

        Classroom(int... marks) {
            // Store the values needed by the classroom.
            this.marks = marks;
        }

        public void run() {
            // The task counts only marks belonging to its own classroom.
            for (int mark : marks) {
                if (mark >= 50) {
                    passed++;
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Run the sample and display the result at the command line.
        Classroom first = new Classroom(45, 70, 85);
        Classroom second = new Classroom(50, 38, 65, 90);
        Thread roomA = new Thread(first);
        Thread roomB = new Thread(second);
        // Start the worker so its task runs in a separate thread.
        roomA.start();
        roomB.start();
        // Wait for this thread to finish before using its result.
        roomA.join();
        roomB.join();
        assert first.passed == 2 && second.passed == 3;
        System.out.println("Class A: " + first.passed + ", class B: " + second.passed);
    }
}
