/*
 * Demonstrates closing an input resource with a try-with-resources
 * statement.
 */
package com.bridgelabz.java_exceptions;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWith {

    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        try (BufferedReader reader =
                     new BufferedReader(new FileReader("info.txt"))) {

            String line = reader.readLine();

            System.out.println(line);

        } catch (IOException e) {
            // Handle file or stream errors raised by the preceding operation.
            System.out.println("Error reading file");
        }
    }
}
