/*
 * Medium: Remove repeated values from a sorted singly linked list by
 * relinking nodes. Keep the first node for each value.
 */
package com.bridgelabz.java_linkedlist;

public class RemoveRepeatedListValues {
    static class Node {
        final int number;
        Node next;

        Node(int number, Node next) {
            this.number = number;
            this.next = next;
        }
    }

    static void removeDuplicates(Node head) {
        Node current = head;
        // Equal values are adjacent because the list is sorted.
        while (current != null && current.next != null) {
            if (current.number == current.next.number) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
    }

    public static void main(String[] args) {
        Node list = new Node(1, new Node(1, new Node(2, new Node(3, new Node(3, null)))));
        removeDuplicates(list);
        assert list.next.number == 2 && list.next.next.number == 3 && list.next.next.next == null;
        for (Node node = list; node != null; node = node.next) {
            System.out.println(node.number);
        }
    }
}
