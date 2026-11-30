/*
 * Demonstrates the line-reading pattern for a text file.
 */
package com.bridgelabz.java_inputoutput;

import java.io.*;

public class BufferedReader {
    public BufferedReader(FileReader fileReader) {

    }

    public static void main(String[] args) throws IOException {

        // Run the sample and display the result at the command line.
        BufferedReader br = new BufferedReader(
                new FileReader("student.txt")
        );

        String line;

        // Process the file one line at a time until there is no more input.
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }

    private void close() {

    }

    private String readLine() {
            return null;
    }
}
