/*
 * Medium: Use synchronized ticket numbering to issue unique one-based IDs to
 * customers served by two threads.
 */
package com.bridgelabz.java_multithreading;

public class IssueUniqueQueueTickets {
    private int nextTicket = 1;

    synchronized int issue() {
        // Reading and increasing the number must happen under the same lock.
        return nextTicket++;
    }

    public static void main(String[] args) throws InterruptedException {
        var counter = new IssueUniqueQueueTickets();
        int[][] issued = new int[2][3];
        Thread first = new Thread(() -> {
            for (int index = 0; index < issued[0].length; index++) {
                issued[0][index] = counter.issue();
            }
        });
        Thread second = new Thread(() -> {
            for (int index = 0; index < issued[1].length; index++) {
                issued[1][index] = counter.issue();
            }
        });
        first.start();
        second.start();
        first.join();
        second.join();
        var unique = new java.util.HashSet<Integer>();
        for (int[] tickets : issued) {
            for (int ticket : tickets) {
                unique.add(ticket);
            }
        }
        assert unique.equals(java.util.Set.of(1, 2, 3, 4, 5, 6));
        System.out.println("Tickets issued: " + unique.size());
    }
}
