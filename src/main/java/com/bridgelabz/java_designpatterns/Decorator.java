/*
 * Adds behavior by wrapping an object that implements the same interface.
 */
package com.bridgelabz.java_designpatterns;
interface Coffee {
    String getDescription();
    int getCost();
}

class SimpleCoffee implements Coffee {

    public String getDescription() {
        return "Simple Coffee";
    }

    public int getCost() {
        return 50;
    }
}

class MilkDecorator implements Coffee {

    private Coffee coffee;

    public MilkDecorator(Coffee coffee) {
        // Store the values needed by the milk decorator.
        this.coffee = coffee;
    }

    public String getDescription() {
        return coffee.getDescription() + " + Milk";
    }

    public int getCost() {
        return coffee.getCost() + 20;
    }
}

class SugarDecorator implements Coffee {

    private Coffee coffee;

    public SugarDecorator(Coffee coffee) {
        // Store the values needed by the sugar decorator.
        this.coffee = coffee;
    }

    public String getDescription() {
        return coffee.getDescription() + " + Sugar";
    }

    public int getCost() {
        return coffee.getCost() + 10;
    }
}

public class Decorator {
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        Coffee coffee = new SimpleCoffee();

        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);

        System.out.println(coffee.getDescription());
        System.out.println(coffee.getCost());
    }
}