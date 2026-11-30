/*
 * Medium: Create an invoice that owns its line items. Add product names,
 * prices and quantities, then display the amount due.
 */
package com.bridgelabz.java_objectmodelling;

import java.util.ArrayList;
import java.util.List;

public class InvoiceLineComposition {
    private static class Line {
        final String name;
        final int price;
        final int quantity;

        Line(String name, int price, int quantity) {
            // Store the values needed by the line.
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }
    }

    private final List<Line> lines = new ArrayList<>();

    void add(String name, int price, int quantity) {
        if (price < 0 || quantity <= 0) {
            throw new IllegalArgumentException("Invalid line");
        }
        lines.add(new Line(name, price, quantity));
    }

    long total() {
        long total = 0;
        // Each line belongs to this invoice and contributes its own subtotal.
        for (Line line : lines) {
            total = Math.addExact(total, (long) line.price * line.quantity);
        }
        return total;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var invoice = new InvoiceLineComposition();
        invoice.add("Pen", 20, 3);
        invoice.add("Book", 100, 2);
        assert invoice.total() == 260;
        System.out.println("Invoice: " + invoice.total());
    }
}
