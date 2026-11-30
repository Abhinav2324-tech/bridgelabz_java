/*
 * Computes binary tree height from the heights of its two subtrees.
 */
package com.bridgelabz.java_treegraph;
public class TreeHeight {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            // Store the values needed by the node.
            this.data = data;
        }
    }

    static int height(Node root) {
        // Handle the missing root before the normal processing path.
        if (root == null) {
            return 0;
        }

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Node root = new Node(10);
        root.left = new Node(20);
        root.right = new Node(30);
        root.left.left = new Node(40);
        root.left.left.left = new Node(50);

        System.out.println("Height: " + height(root));
    }
}