/*
 * Medium: Check whether a binary tree satisfies strict binary search ordering
 * throughout every subtree. Reject duplicate values.
 */
package com.bridgelabz.java_treegraph;

public class ValidateSearchTree {
    record Node(int value, Node left, Node right) {}

    static boolean valid(Node root) {
        return within(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean within(Node node, long lower, long upper) {
        // Inherit both limits so the check respects every ancestor.
        if (node == null) {
            return true;
        }
        return lower < node.value && node.value < upper
                && within(node.left, lower, node.value)
                && within(node.right, node.value, upper);
    }

    public static void main(String[] args) {
        var validTree = new Node(0, new Node(Integer.MIN_VALUE, null, null),
                                new Node(Integer.MAX_VALUE, null, null));
        var invalidTree = new Node(10, new Node(5, null, new Node(12, null, null)), null);
        assert valid(validTree) && !valid(invalidTree);
        System.out.println(valid(validTree));
    }
}
