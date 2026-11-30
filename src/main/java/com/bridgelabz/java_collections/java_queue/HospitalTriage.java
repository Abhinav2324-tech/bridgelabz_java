/*
 * Uses a priority queue to process patients by the severity of their cases.
 */
package com.bridgelabz.java_collections.java_queue;
import java.util.PriorityQueue;

class Patient {

    String name;
    int severity;

    Patient(String name, int severity) {
        // Store the values needed by the patient.
        this.name = name;
        this.severity = severity;
    }
}

public class HospitalTriage {

    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        PriorityQueue<Patient> queue = new PriorityQueue<>(
                (p1, p2) -> p2.severity - p1.severity
        );

        queue.add(new Patient("John", 3));
        queue.add(new Patient("Alice", 5));
        queue.add(new Patient("Bob", 2));

        // Process the item at the head of the queue before moving to the next waiting item.
        while (!queue.isEmpty()) {

            Patient patient = queue.remove();

            System.out.println(patient.name);
        }
    }
}