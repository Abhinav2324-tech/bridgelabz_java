/*
 * Demonstrates a company owning and managing the objects that make up its
 * structure.
 */
package com.bridgelabz.java_objectmodelling;

import java.util.*;

class Employee {
    String name;

    Employee(String name) {
        // Store the values needed by the employee.
        this.name = name;
    }
}

class Department {
    String name;
    ArrayList<Employee> employees = new ArrayList<>();

    Department(String name) {
        // Store the values needed by the department.
        this.name = name;
    }

    void addEmployee(String name) {
        employees.add(new Employee(name));
    }

    void display() {
        // Print the fields that describe the current object.
        System.out.println("Department: " + name);

        // Visit each employee in the employees.
        for (Employee employee : employees) {
            System.out.println("Employee: " + employee.name);
        }
    }

    void clearEmployees() {
        employees.clear();
    }
}

class Company {
    String name;
    ArrayList<Department> departments = new ArrayList<>();

    Company(String name) {
        // Store the values needed by the company.
        this.name = name;
    }

    void addDepartment(String name) {
        departments.add(new Department(name));
    }

    void addEmployee(String departmentName, String employeeName) {
        // Visit each department in the departments.
        for (Department department : departments) {
            if (department.name.equals(departmentName)) {
                department.addEmployee(employeeName);
                return;
            }
        }
    }

    void display() {
        // Print the fields that describe the current object.
        System.out.println("Company: " + name);

        // Visit each department in the departments.
        for (Department department : departments) {
            department.display();
        }
    }

    void deleteCompany() {
        // Delete company using the current state and supplied values.
        for (Department department : departments) {
            department.clearEmployees();
        }

        departments.clear();
        System.out.println("Company departments and employees removed");
    }
}

public class CompanyComposition {
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        Company company = new Company("Google");

        company.addDepartment("IT");
        company.addDepartment("HR");

        company.addEmployee("IT", "Rahul");
        company.addEmployee("IT", "Amit");
        company.addEmployee("HR", "Priya");

        company.display();

        company.deleteCompany();

        company.display();
    }
}