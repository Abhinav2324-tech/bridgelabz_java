/*
 * Implements a doubly linked list with links in both directions.
 */
package com.bridgelabz.java_linkedlist;

public class DLL {
    static class Node{
        int data;
        Node prev;
        Node next;
        Node(int data){
            // Store the values needed by the node.
            this.data=data;
        }
    }
    Node head;
    Node tail;
    public void insertAtBeg(int data){
        // Point the new node at the current head before replacing the head.
        Node newNode=new Node(data);
        // Handle the missing head before the normal processing path.
        if(head==null){
            head=newNode;
            tail=newNode;
            return;
        }
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
    }
    public void insertAtEnd(int data){
        // Find the end of the list before linking the new node.
        Node newNode=new Node(data);
        // Handle the missing head before the normal processing path.
        if(head==null){
            head=newNode;
            tail=newNode;
            return;
        }
        tail.next=newNode;
        newNode.prev=tail;
        tail=newNode;
    }
    public void deleteAtBeg(){
        // Advance the head to remove the first node from the list.
        if (head == null) {
            return;
        }

        if (head == tail) {
            head = null;
            tail = null;
            return;
        }
        head=head.next;
        head.prev=null;
    }
    public void deleteAtEnd(){
        // Find the final node and unlink it from the list.
        if(tail==null){
            return;
        }
        if (head == tail) {
            head = null;
            tail = null;
            return;
        }
        tail.prev=tail;
        tail.next=null;
    }
    void displayForward() {

        Node temp = head;

        // Follow the links from one node to the next.
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    void displayBackward() {

        // Send the selected text and values to the console.
        Node temp = tail;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        DLL list = new DLL();

        list.insertAtBeg(10);
        list.insertAtBeg(20);
        list.insertAtEnd(30);
        list.insertAtEnd(5);

        list.displayForward();
        list.displayBackward();
    }
}
