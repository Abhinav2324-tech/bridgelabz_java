/*
 * Medium: Remove the nth node from the end of a singly linked list in one
 * pass. Reject n outside the list.
 */
package com.bridgelabz.java_linkedlist;

public class RemoveFromListEnd {
    static final class Node {
        final int value;
        Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    static Node remove(Node head, int n) {
        if (n < 1) {
            throw new IllegalArgumentException("Position must be positive");
        }
        Node dummy = new Node(0, head);
        Node fast = dummy;
        for (int index = 0; index < n; index++) {
            fast = fast.next;
            if (fast == null) {
                throw new IllegalArgumentException("Position exceeds list length");
            }
        }
        // The n-node lead keeps slow at the predecessor of the removal.
        Node slow = dummy;
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }

    public static void main(String[] args) {
        Node list = new Node(1, new Node(2, new Node(3, null)));
        Node result = remove(list, 2);
        assert result.value == 1 && result.next.value == 3 && result.next.next == null;
        assert remove(result, 2).value == 3;
        System.out.println(result.next.value);
    }
}
