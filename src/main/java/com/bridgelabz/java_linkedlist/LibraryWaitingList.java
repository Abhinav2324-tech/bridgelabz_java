/*
 * Medium: Keep library requests in a singly linked list. Add requests at the
 * end and serve them from the front.
 */
package com.bridgelabz.java_linkedlist;

public class LibraryWaitingList {
    static class Node {
        final String name;
        Node next;

        Node(String name) {
            // Store the values needed by the node.
            this.name = name;
        }
    }

    private Node head;
    private Node tail;

    void add(String name) {
        Node request = new Node(name);
        // Maintain a tail so adding a request does not scan the waiting list.
        if (tail == null) {
            head = request;
        } else {
            tail.next = request;
        }
        tail = request;
    }

    String serve() {
        // Handle the missing head before the normal processing path.
        if (head == null) {
            return null;
        }
        String name = head.name;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        return name;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var waiting = new LibraryWaitingList();
        waiting.add("Anu");
        waiting.add("Ravi");
        String first = waiting.serve();
        String second = waiting.serve();
        assert first.equals("Anu") && second.equals("Ravi") && waiting.serve() == null;
        waiting.add("Mira");
        System.out.println("Next served: " + waiting.serve());
    }
}
