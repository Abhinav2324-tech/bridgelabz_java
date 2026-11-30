/*
 * Medium: Use an abstract Admission class and two subclasses with different
 * charges. Print both charges for the same number of tickets.
 */
package com.bridgelabz.java_abstraction;

public class MuseumAdmissionTypes {
    abstract static class Admission {
        abstract long cost(int tickets);
    }

    static class StudentAdmission extends Admission {
        @Override
        long cost(int tickets) {
            return 0 + 40L * tickets;
        }
    }

    static class VisitorAdmission extends Admission {
        @Override
        long cost(int tickets) {
            return 10 + 65L * tickets;
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Admission[] options = {new StudentAdmission(), new VisitorAdmission()};
        int tickets = 4;
        // Call the same cost method for both types through the abstract class.
        for (Admission option : options) {
            System.out.println(option.getClass().getSimpleName() + ": " + option.cost(tickets));
        }
        assert options[0].cost(tickets) == 160 && options[1].cost(tickets) == 270;
    }
}
