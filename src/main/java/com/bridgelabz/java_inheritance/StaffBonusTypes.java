/*
 * Medium: Create a Staff parent class and override its bonus calculation for
 * Teacher and OfficeAssistant. Display results from an array of parent
 * references.
 */
package com.bridgelabz.java_inheritance;

public class StaffBonusTypes {
    static class Staff {
        private final String name;
        protected final int rate;

        Staff(String name, int rate) {
            // Store the values needed by the staff.
            this.name = name;
            this.rate = rate;
        }

        double amount() {
            return rate;
        }

        void display() {
            // Print the fields that describe the current object.
            System.out.println(name + ": " + amount());
        }
    }

    static class Teacher extends Staff {
        Teacher(int rate) {
            // Store the values needed by the teacher.
            super("Teacher", rate);
        }

        @Override
        double amount() {
            return rate * 10.0 / 100;
        }
    }

    static class OfficeAssistant extends Staff {
        OfficeAssistant(int rate) {
            // Store the values needed by the office assistant.
            super("OfficeAssistant", rate);
        }

        @Override
        double amount() {
            return rate * 5.0 / 100;
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Staff[] examples = {new Teacher(1000), new OfficeAssistant(1000)};
        // The overridden method is selected using each object's subclass.
        for (Staff example : examples) {
            example.display();
        }
        assert examples[0].amount() == 100;
        assert examples[1].amount() == 50;
    }
}
