/*
 * Medium: Use a static counter to assign a final ID to each participant.
 * Allow the participant's display name to change while the ID stays fixed.
 */
package com.bridgelabz.java_keywords;

public class WorkshopParticipantIds {
    private static int nextId = 1;
    private final int id;
    private String name;

    WorkshopParticipantIds(String name) {
        // Each new object receives its own ID from the shared counter.
        this.id = nextId++;
        this.name = name;
    }

    void rename(String name) {
        this.name = name;
    }

    String details() {
        return id + ": " + name;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var first = new WorkshopParticipantIds("Anu");
        var second = new WorkshopParticipantIds("Ravi");
        first.rename("Anuja");
        assert first.id == 1 && second.id == 2;
        System.out.println(first.details());
        System.out.println(second.details());
    }
}
