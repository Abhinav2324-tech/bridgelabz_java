/*
 * Reads student marks from a CSV file and displays records above the
 * specified threshold.
 */
package com.bridgelabz.java_csv;

import java.io.*;

public class Filter{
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

                int marks = Integer.parseInt(data[3].trim());

                if (marks > 80) {
                    System.out.println(
                            data[0] + " " +
                                    data[1] + " " +
                                    data[2] + " " +
                                    marks
                    );
                }
            }

            br.close();

        } catch (IOException e) {
            // Handle file or stream errors raised by the preceding operation.
            e.printStackTrace();
        }
    }
}
