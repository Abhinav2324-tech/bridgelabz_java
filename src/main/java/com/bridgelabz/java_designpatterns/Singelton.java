/*
 * Demonstrates controlling object creation so callers share one instance.
 */
package com.bridgelabz.java_designpatterns;
class Singleton1 {

    private static Singleton1 instance;

    private Singleton1() {
        // Store the values needed by the singleton1.
        System.out.println("Object created");
    }

    public static Singleton1 getInstance() {
        // Return the shared instance used by callers of this singleton.
        if (instance == null) {
            instance = new Singleton1();
        }
        return instance;
    }

    public void display() {
        // Print the fields that describe the current object.
        System.out.println("Singleton method called");
    }
}

public class Singelton {
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        Singleton1 obj1 = Singleton1.getInstance();
        Singleton1 obj2 = Singleton1.getInstance();

        obj1.display();

        System.out.println(obj1 == obj2);
    }
}