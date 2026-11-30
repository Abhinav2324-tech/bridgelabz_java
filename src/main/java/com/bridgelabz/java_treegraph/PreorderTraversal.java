/*
 * Visits a binary tree node before its left and right subtrees.
 */
package com.bridgelabz.java_treegraph;

public class PreorderTraversal {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            // Store the values needed by the node.
            this.data = data;
        }
    }

    static void preorder(Node root) {
        // Process the current node before visiting either subtree.
        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Node root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(30);
        root.left.left = new Node(40);
        root.left.right = new Node(50);

        preorder(root);
    }
}
