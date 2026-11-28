/*
 * Medium: Return the first node in a singly linked list cycle using constant
 * space. Return null for an acyclic list.
 */
package com.bridgelabz.java_linkedlist;

public class LinkedListCycleEntry {
    static final class Node {
        final String value;
        Node next;

        Node(String value) {
            this.value = value;
        }
    }

    static Node entry(Node head) {
        Node slow = head;
        Node fast = head;
        // A fast and slow pointer can meet only inside a cycle.
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                // Move both one step at a time from the meeting point and head.
                Node fromHead = head;
                while (fromHead != slow) {
                    fromHead = fromHead.next;
                    slow = slow.next;
                }
                return slow;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        var first = new Node("start");
        var middle = new Node("entry");
        var last = new Node("last");
        first.next = middle;
        middle.next = last;
        assert entry(first) == null;
        last.next = middle;
        assert entry(first) == middle;
        System.out.println(entry(first).value);
    }
}
