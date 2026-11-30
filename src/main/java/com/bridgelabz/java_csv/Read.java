/*
 * Reads the student CSV header and displays the fields of each data row.
 */
package com.bridgelabz.java_csv;
import java.io.*;

public class Read {
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("students.csv")
            );

            String line;

            br.readLine(); // Skip header

            // Process the file one line at a time until there is no more input.
            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                System.out.println("ID: " + data[0]);
                System.out.println("Name: " + data[1]);
                System.out.println("Age: " + data[2]);
                System.out.println("Marks: " + data[3]);
                System.out.println("----------------");
            }

            br.close();

        } catch (IOException e) {
            // Handle file or stream errors raised by the preceding operation.
            e.printStackTrace();
        }
    }
}