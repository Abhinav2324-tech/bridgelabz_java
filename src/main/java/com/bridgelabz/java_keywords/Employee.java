/*
 * Represents employee data and applies the employee behavior for this OOP
 * example.
 */
package com.bridgelabz.java_keywords;
import java.util.Scanner;

public class Employee {
    private String name;
    private final int id;
    private String designation;
    private static String companyName="BridgeLabz";
    public Employee(String name,int id,String designation){
        // Store the values needed by the employee.
        this.name=name;
        this.id=id;
        this.designation=designation;
    }
    public static void displayCompanyName(){
        System.out.println("Company Name:"+companyName);
    }
    public void displayDetails(){
        // Print the fields that describe the current object.
        System.out.println("Name:"+name);
        System.out.println("ID:"+id);
        System.out.println("Designation"+designation);
    }

    public static void main(String[] args) {
        // Open the console input used by this example.
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the employee's name:");
        String name=input.nextLine();
        System.out.println("Enter the employee's id:");
        int id=input.nextInt();
        input.nextLine();
        System.out.println("Enter the employee's designation:");
        String designation=input.nextLine();
        Employee employee=new Employee(name,id,designation);
        Employee.displayCompanyName();
        if(employee instanceof Employee){
            employee.displayDetails();
        }
        input.close();
    }
}
