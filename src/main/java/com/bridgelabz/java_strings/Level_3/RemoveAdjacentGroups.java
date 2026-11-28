/*
 * Medium: Repeatedly remove contiguous groups of k equal characters as soon
 * as they form, including new groups created by earlier removals.
 */
package com.bridgelabz.java_strings.Level_3;

import java.util.ArrayDeque;

public class RemoveAdjacentGroups {
    record Group(char value, int count) {}

    static String remove(String text, int size) {
        if (size < 1) {
            throw new IllegalArgumentException("Group size must be positive");
        }
        var groups = new ArrayDeque<Group>();
        for (char value : text.toCharArray()) {
            Group previous = groups.peekLast();
            int count = 1;
            // Merge only with the current tail, which changes after every removal.
            if (previous != null && previous.value() == value) {
                groups.removeLast();
                count += previous.count();
            }
            if (count != size) {
                groups.addLast(new Group(value, count));
            }
        }
        var result = new StringBuilder();
        for (Group group : groups) {
            result.append(String.valueOf(group.value()).repeat(group.count()));
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String result = remove("deeedbbcccbdaa", 3);
        assert result.equals("aa") && remove("abc", 1).isEmpty();
        System.out.println(result);
    }
}
