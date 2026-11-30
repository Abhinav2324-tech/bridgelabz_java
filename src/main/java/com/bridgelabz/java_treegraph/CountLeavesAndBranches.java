/*
 * Medium: Traverse a binary tree and report its leaf and non-leaf counts. A
 * leaf has neither a left nor a right child.
 */
package com.bridgelabz.java_treegraph;

public class CountLeavesAndBranches {
    static class Node {
        final Node left;
        final Node right;

        Node(Node left, Node right) {
            // Store the values needed by the node.
            this.left = left;
            this.right = right;
        }
    }

    static int leafCount(Node node) {
        // Handle the missing node before the normal processing path.
        if (node == null) {
            return 0;
        }
        // Count this node as a leaf only when both child links are empty.
        if (node.left == null && node.right == null) {
            return 1;
        }
        return leafCount(node.left) + leafCount(node.right);
    }

    static int nodeCount(Node node) {
        // Handle the missing node before the normal processing path.
        if (node == null) {
            return 0;
        }
        return 1 + nodeCount(node.left) + nodeCount(node.right);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Node leaf = new Node(null, null);
        Node tree = new Node(new Node(null, null), new Node(leaf, new Node(null, null)));
        int leaves = leafCount(tree);
        int branches = nodeCount(tree) - leaves;
        assert leaves == 3 && branches == 2;
        System.out.println("Leaves: " + leaves + ", other nodes: " + branches);
    }
}
