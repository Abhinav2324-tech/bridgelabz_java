/*
 * Visits the children of a binary tree node before visiting the node itself.
 */
package com.bridgelabz.java_treegraph;

public class PostorderTraversal {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            // Store the values needed by the node.
            this.data = data;
        }
    }

    static void postorder(Node root) {
        // Visit both subtrees before processing the current node.
        if (root == null) {
            return;
        }

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Node root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(30);
        root.left.left = new Node(40);
        root.left.right = new Node(50);

        postorder(root);
    }
}
