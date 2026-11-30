/*
 * Medium: Insert a value into its proper place in a sorted singly linked
 * list. Handle insertion before the head and after the tail.
 */
package com.bridgelabz.java_linkedlist;

public class InsertInSortedList {
    static class Node {
        final int value;
        Node next;

        Node(int value, Node next) {
            // Store the values needed by the node.
            this.value = value;
            this.next = next;
        }
    }

    static Node insert(Node head, int value) {
        if (head == null || value < head.value) {
            return new Node(value, head);
        }
        Node current = head;
        // Stop at the last node whose value can appear before the inserted value.
        while (current.next != null && current.next.value <= value) {
            current = current.next;
        }
        current.next = new Node(value, current.next);
        return head;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Node head = insert(null, 30);
        head = insert(head, 10);
        head = insert(head, 40);
        head = insert(head, 20);
        assert head.value == 10 && head.next.value == 20 && head.next.next.next.value == 40;
        // Follow the links from one node to the next.
        for (Node node = head; node != null; node = node.next) {
            System.out.println(node.value);
        }
    }
}
