/*
 * Medium: Model an order owning its line items while referencing independent
 * product values. Snapshot the price at the moment an item is added.
 */
package com.bridgelabz.java_objectmodelling;

import java.util.ArrayList;
import java.util.List;

public class PurchaseOrderComposition {
    record Product(String sku, int priceCents) {
        Product {
            if (priceCents < 0) {
                throw new IllegalArgumentException("Price must be nonnegative");
            }
        }
    }

    private record Line(String sku, int unitCents, int quantity) {}

    private final List<Line> lines = new ArrayList<>();

    void add(Product product, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        // Lines belong to this order and retain the price used when they were created.
        lines.add(new Line(product.sku, product.priceCents, quantity));
    }

    long total() {
        long total = 0;
        for (Line line : lines) {
            total = Math.addExact(total, (long) line.unitCents * line.quantity);
        }
        return total;
    }

    public static void main(String[] args) {
        var order = new PurchaseOrderComposition();
        order.add(new Product("B1", 500), 2);
        order.add(new Product("B1", 700), 1);
        assert order.total() == 1700;
        System.out.println(order.total());
    }
}
