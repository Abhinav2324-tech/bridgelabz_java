/*
 * Shows how vehicle classes combine inherited behavior with implementation
 * of an interface.
 */
package com.bridgelabz.java_inheritance;
import java.util.Scanner;

class VehicleHybrid {
    protected int maxSpeed;
    protected String model;
    public VehicleHybrid(int maxSpeed,String model){
        // Store the values needed by the vehicle hybrid.
        this.maxSpeed=maxSpeed;
        this.model=model;
    }
    public void displayDetails(){
        // Print the fields that describe the current object.
        System.out.println("Max Speed is: "+maxSpeed);
        System.out.println("Model is: "+model);
    }
}
class ElectricVehicle extends VehicleHybrid{
    ElectricVehicle(int maxSpeed,String model){
        // Store the values needed by the electric vehicle.
        super(maxSpeed, model);
    }
    public void charge(){
        System.out.println("Electric vehicle is charging.");
    }
}
interface Refuelable{
    void refuel();
}
class PetrolVehicle extends VehicleHybrid implements Refuelable{
    PetrolVehicle(int maxSpeed, String model){
        // Store the values needed by the petrol vehicle.
        super(maxSpeed, model);
    }
    public void refuel(){
        System.out.println("Petrol vehicle is refueling.");
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        Scanner input = new Scanner(System.in);
        System.out.println("Enter electric vehicle model:");
        String evModel=input.nextLine();
        System.out.println("Enter electric vehicle max speed:");
        int evSpeed=input.nextInt();
        input.nextLine();
        System.out.println("Enter petrol vehicle model:");
        String petrolModel=input.nextLine();
        System.out.println("Enter petrol vehicle max speed:");
        int petrolSpeed=input.nextInt();
        ElectricVehicle electricVehicle=new ElectricVehicle(evSpeed,evModel);
        PetrolVehicle petrolVehicle=new PetrolVehicle(petrolSpeed,petrolModel);
        System.out.println("\nElectric vehicle details:");
        electricVehicle.displayDetails();
        electricVehicle.charge();

        System.out.println("\nPetrol vehicle details:");
        petrolVehicle.displayDetails();
        petrolVehicle.refuel();
        input.close();
    }
}
