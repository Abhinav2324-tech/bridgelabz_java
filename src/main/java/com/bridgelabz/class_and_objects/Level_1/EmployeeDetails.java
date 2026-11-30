package com.bridgelabz.class_and_objects.Level_1;
import java.util.Scanner;
/*
This program creates an Employee class with name, id, and salary.
It takes employee details from the user, creates an Employee object
using a constructor, and displays the employee details.
*/
public class EmployeeDetails {
    String name;
    int id;
    double salary;
            public EmployeeDetails(String name,int id,double salary){
        // Store the values needed by the employee details.
        this.name=name;
        this.id=id;
        this.salary=salary;
            }
            public void displayDetails(){
                // Print the fields that describe the current object.
                System.out.println("The name of the Employee is:"+name);
                System.out.println("The id of the Employee is:"+id);
                System.out.println( "The salary of the Employee is:"+salary);
            }
    public static void main(String[] args) {
// Open the console input used by this example.
Scanner input=new Scanner(System.in);
        System.out.print("Enter employee name: ");
        String name = input.nextLine();

        System.out.print("Enter employee ID: ");
        int id = input.nextInt();

        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();

        EmployeeDetails employee = new EmployeeDetails(name, id, salary);

        employee.displayDetails();

        input.close();
    }
}



