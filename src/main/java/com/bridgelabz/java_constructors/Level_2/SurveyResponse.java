/*
 * Medium: Construct a survey response with deep defensive copies of
 * per-question choices. A copy constructed from another response must
 * preserve the same answers.
 */
package com.bridgelabz.java_constructors.Level_2;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SurveyResponse {
    private final String respondent;
    private final Map<String, List<String>> answers;

    SurveyResponse(String respondent, Map<String, List<String>> supplied) {
        if (respondent.isBlank()) {
            throw new IllegalArgumentException("Respondent ID must not be blank");
        }
        this.respondent = respondent;
        var snapshot = new LinkedHashMap<String, List<String>>();
        // Copy each nested list as well as the outer map.
        supplied.forEach((question, choices) -> snapshot.put(question, List.copyOf(choices)));
        answers = Map.copyOf(snapshot);
    }

    SurveyResponse(SurveyResponse source) {
        this(source.respondent, source.answers);
    }

    public static void main(String[] args) {
        var choices = new java.util.ArrayList<>(List.of("A", "C"));
        var original = new SurveyResponse("u1", Map.of("q1", choices));
        var copy = new SurveyResponse(original);
        choices.clear();
        assert original.answers.equals(Map.of("q1", List.of("A", "C")));
        assert copy.answers.equals(original.answers) && copy.respondent.equals("u1");
        System.out.println(copy.answers);
    }
}
