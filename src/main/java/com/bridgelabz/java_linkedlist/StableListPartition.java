/*
 * Medium: Relink a singly linked list so nodes below a pivot appear first,
 * preserving the relative order on each side.
 */
package com.bridgelabz.java_linkedlist;

public class StableListPartition {
    static final class Node {
        final int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    static Node partition(Node head, int pivot) {
        Node smaller = new Node(0);
        Node larger = new Node(0);
        Node lowTail = smaller;
        Node highTail = larger;
        // Detach each node before appending it to the appropriate stable chain.
        while (head != null) {
            Node next = head.next;
            head.next = null;
            if (head.value < pivot) {
                lowTail.next = head;
                lowTail = head;
            } else {
                highTail.next = head;
                highTail = head;
            }
            head = next;
        }
        lowTail.next = larger.next;
        return smaller.next;
    }

    public static void main(String[] args) {
        var a = new Node(4);
        var b = new Node(1);
        var c = new Node(3);
        var d = new Node(2);
        a.next = b;
        b.next = c;
        c.next = d;
        Node result = partition(a, 3);
        assert result == b && b.next == d && d.next == a && a.next == c && c.next == null;
        System.out.println(result.value);
    }
}
