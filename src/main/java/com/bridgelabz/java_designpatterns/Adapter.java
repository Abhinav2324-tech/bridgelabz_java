/*
 * Adapts an existing class to the interface expected by its caller.
 */
package com.bridgelabz.java_designpatterns;
interface Printer {
    void print();
}

// Existing incompatible class
class OldPrinter {
    public void oldPrint() {
        System.out.println("Printing using old printer");
    }
}

// Adapter
class PrinterAdapter implements Printer {

    private OldPrinter oldPrinter;

    public PrinterAdapter(OldPrinter oldPrinter) {
        // Store the values needed by the printer adapter.
        this.oldPrinter = oldPrinter;
    }

    public void print() {
        // Print the fields that describe the current object.
        oldPrinter.oldPrint();
    }
}

public class Adapter
{
    public static void main(String[] args) {

        // Run the sample and display the result at the command line.
        OldPrinter oldPrinter = new OldPrinter();

        Printer printer = new PrinterAdapter(oldPrinter);

        printer.print();
    }
}
