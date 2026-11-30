/*
 * Represents nodes in a binary tree and demonstrates the supported tree
 * operations.
 */
package com.bridgelabz.java_treegraph;
public class BinaryTree {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            // Store the values needed by the node.
            this.data = data;
        }
    }

    static void inorder(Node root) {
        // Handle the missing root before the normal processing path.
        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Node root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(30);
        root.left.left = new Node(40);
        root.left.right = new Node(50);

        inorder(root);
    }
}