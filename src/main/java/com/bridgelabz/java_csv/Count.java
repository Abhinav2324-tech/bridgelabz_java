/*
 * Reads a CSV file and counts its data rows apart from the header.
 */
package com.bridgelabz.java_csv;

import java.io.*;

public class Count {
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("students.csv")
            );

            String line;
            int count = 0;

            br.readLine(); // Skip header

            // Process the file one line at a time until there is no more input.
            while ((line = br.readLine()) != null) {

                if (!line.trim().isEmpty()) {
                    count++;
                }
            }

            br.close();

            System.out.println("Total records: " + count);

        } catch (IOException e) {
            // Handle file or stream errors raised by the preceding operation.
            e.printStackTrace();
        }
    }
}
