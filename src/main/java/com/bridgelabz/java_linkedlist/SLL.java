/*
 * Implements common insertion, deletion, and traversal operations for a
 * singly linked list.
 */
package com.bridgelabz.java_linkedlist;

public class SLL {
    static class Node{
        int data;
        Node next;
        Node(int data){
            // Store the values needed by the node.
            this.data=data;
            this.next=null;
        }
    }
    Node head;
    public void insertAtBeg(int data){
        // Point the new node at the current head before replacing the head.
        Node newNode=new Node(data);

        newNode.next=head;
        head=newNode;
    }
    public void insertAtEnd(int data){
        // Find the end of the list before linking the new node.
        Node newNode=new Node(data);
        // Handle the missing head before the normal processing path.
        if(head==null){
            head=newNode;
            return;
        }
        Node current=head;
        // Follow the links from one node to the next.
        while(current.next!=null){
            current=current.next;

        }
        current.next=newNode;
    }
    public void insertAtPosition(int data,int position){
        // Locate the insertion point and reconnect its neighboring nodes.
        Node newNode=new Node(data);
        if(position==1){
            newNode.next=head;
            head=newNode;
            return;
        }
        Node current=head;
        // Follow the links from one node to the next.
        for(int i=1;i<position-1;i++){
            current=current.next;
        }
        newNode.next=current.next;
        current.next=newNode;
    }
    public boolean search(int key) {
        Node current = head;
        // Follow the links from one node to the next.
        while (current != null) {
            // Return success immediately when the comparison finds a match.
            if (current.data == key) {
                return true;
            }


            current = current.next;

        }
        return false;
    }
    public void display() {

        // Print the fields that describe the current object.
        Node current = head;

        // Follow the links from one node to the next.
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        SLL list=new SLL();
        list.insertAtBeg(10);
        list.insertAtBeg(20);
        list.insertAtEnd(40);
        list.insertAtPosition(30,3);
        list.display();
    }
}
