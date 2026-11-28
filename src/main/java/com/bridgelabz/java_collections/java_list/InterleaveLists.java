/*
 * Medium: Interleave two lists in encounter order and append the remaining
 * elements when one runs out. Support any element type.
 */
package com.bridgelabz.java_collections.java_list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class InterleaveLists {
    static <T> List<T> interleave(List<? extends T> first, List<? extends T> second) {
        Iterator<? extends T> left = first.iterator();
        Iterator<? extends T> right = second.iterator();
        List<T> result = new ArrayList<>();
        // Draw one element from each nonempty iterator on every pass.
        while (left.hasNext() || right.hasNext()) {
            if (left.hasNext()) {
                result.add(left.next());
            }
            if (right.hasNext()) {
                result.add(right.next());
            }
        }
        return result;
    }

    public static void main(String[] args) {
        var result = interleave(List.of("red", "green", "blue"), List.of("one", "two"));
        assert result.equals(List.of("red", "one", "green", "two", "blue"));
        System.out.println(result);
    }
}
