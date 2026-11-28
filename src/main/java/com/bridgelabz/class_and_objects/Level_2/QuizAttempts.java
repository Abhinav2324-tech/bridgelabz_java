/*
 * Medium: Record one answer per question and compute a score against an
 * immutable key. Count only valid question IDs and keep the first submitted
 * answer.
 */
package com.bridgelabz.class_and_objects.Level_2;

import java.util.HashMap;
import java.util.Map;

public class QuizAttempts {
    private final Map<String, String> key;
    private final Map<String, String> answers = new HashMap<>();

    QuizAttempts(Map<String, String> key) {
        this.key = Map.copyOf(key);
    }

    boolean answer(String question, String choice) {
        if (!key.containsKey(question) || choice.isBlank()) {
            throw new IllegalArgumentException("Unknown question or blank answer");
        }
        return answers.putIfAbsent(question, choice) == null;
    }

    long score() {
        // Only answered questions participate, so omissions contribute zero.
        return answers.entrySet().stream()
                .filter(answer -> answer.getValue().equals(key.get(answer.getKey()))).count();
    }

    public static void main(String[] args) {
        var quiz = new QuizAttempts(Map.of("Q1", "A", "Q2", "B", "Q3", "C"));
        boolean first = quiz.answer("Q1", "A");
        boolean revision = quiz.answer("Q1", "B");
        quiz.answer("Q2", "A");
        assert first && !revision && quiz.score() == 1;
        System.out.println(quiz.score());
    }
}
