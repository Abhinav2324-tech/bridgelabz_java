/*
 * Demonstrates creating a text file and reports whether it already exists.
 */
package com.bridgelabz.java_inputoutput;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {

        // Run the sample and display the result at the command line.
        File file = new File("student.txt");

        if (file.createNewFile()) {
            System.out.println("File created successfully");
        } else {
            System.out.println("File already exists");
        }
    }
}
