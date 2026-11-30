/*
 * Demonstrates handling a checked exception during file access.
 */
package com.bridgelabz.java_exceptions;

import java.io.FileReader;
import java.io.IOException;

public class Checked {
    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        try(FileReader reader=new FileReader("data.txt")){
            int data;
            while((data=reader.read())!=-1){
                System.out.println((char) data);
            }
        } catch (IOException e) {
            // Handle file or stream errors raised by the preceding operation.
            System.out.println("File not found");
        }
    }
}
