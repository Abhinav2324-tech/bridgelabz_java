/*
 * Medium: Create a Equipment parent class and override its booking charge
 * calculation for Projector and Speaker. Display results from an array of
 * parent references.
 */
package com.bridgelabz.java_inheritance;

public class EquipmentBookingTypes {
    static class Equipment {
        private final String name;
        protected final int rate;

        Equipment(String name, int rate) {
            this.name = name;
            this.rate = rate;
        }

        double amount() {
            return rate;
        }

        void display() {
            System.out.println(name + ": " + amount());
        }
    }

    static class Projector extends Equipment {
        Projector(int rate) {
            super("Projector", rate);
        }

        @Override
        double amount() {
            return rate * 3.0;
        }
    }

    static class Speaker extends Equipment {
        Speaker(int rate) {
            super("Speaker", rate);
        }

        @Override
        double amount() {
            return rate * 2.0;
        }
    }

    public static void main(String[] args) {
        Equipment[] examples = {new Projector(120), new Speaker(120)};
        // The overridden method is selected using each object's subclass.
        for (Equipment example : examples) {
            example.display();
        }
        assert examples[0].amount() == 360;
        assert examples[1].amount() == 240;
    }
}
