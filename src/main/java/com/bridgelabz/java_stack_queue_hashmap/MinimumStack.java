/*
 * Medium: Implement a stack whose push, pop, and minimum operations each run
 * in O(1), including repeated minimum values.
 */
package com.bridgelabz.java_stack_queue_hashmap;

import java.util.ArrayDeque;

public class MinimumStack {
    record Entry(int value, int minimum) {}

    private final ArrayDeque<Entry> values = new ArrayDeque<>();

    void push(int value) {
        // Cache the minimum up to this depth so pop restores the earlier minimum.
        int minimum = values.isEmpty() ? value : Math.min(value, values.element().minimum);
        values.push(new Entry(value, minimum));
    }

    int pop() {
        return values.pop().value;
    }

    int minimum() {
        return values.element().minimum;
    }

    public static void main(String[] args) {
        var stack = new MinimumStack();
        stack.push(4);
        stack.push(2);
        stack.push(2);
        int first = stack.pop();
        int minimum = stack.minimum();
        stack.pop();
        assert first == 2 && minimum == 2 && stack.minimum() == 4;
        System.out.println(stack.minimum());
    }
}
