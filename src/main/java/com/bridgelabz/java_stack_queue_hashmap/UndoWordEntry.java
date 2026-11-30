/*
 * Medium: Use a stack of words to undo the most recent word added to a
 * sentence. Display the remaining words in their original order.
 */
package com.bridgelabz.java_stack_queue_hashmap;

import java.util.ArrayDeque;
import java.util.Deque;

public class UndoWordEntry {
    static String edit(String[] commands) {
        Deque<String> words = new ArrayDeque<>();
        // Store the newest word at the back so it can be removed first.
        for (String command : commands) {
            if (command.equals("UNDO")) {
                words.pollLast();
            } else {
                words.addLast(command);
            }
        }
        return String.join(" ", words);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        String sentence = edit(new String[]{"We", "learn", "Python", "UNDO", "Java"});
        assert sentence.equals("We learn Java");
        System.out.println(sentence);
    }
}
