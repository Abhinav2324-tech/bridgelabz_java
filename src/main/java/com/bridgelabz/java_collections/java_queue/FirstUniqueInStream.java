/*
 * Medium: After each incoming character, return the earliest character that
 * has appeared exactly once, or - if none exists.
 */
package com.bridgelabz.java_collections.java_queue;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

public class FirstUniqueInStream {
    static String track(String stream) {
        Map<Character, Integer> counts = new HashMap<>();
        Queue<Character> candidates = new ArrayDeque<>();
        StringBuilder answer = new StringBuilder();
        for (char value : stream.toCharArray()) {
            if (counts.merge(value, 1, Integer::sum) == 1) {
                candidates.add(value);
            }
            // Remove repeated candidates until the oldest unique value reaches the front.
            while (!candidates.isEmpty() && counts.get(candidates.element()) > 1) {
                candidates.remove();
            }
            answer.append(candidates.isEmpty() ? '-' : candidates.element());
        }
        return answer.toString();
    }

    public static void main(String[] args) {
        String result = track("aabc");
        assert result.equals("a-bb");
        System.out.println(result);
    }
}
