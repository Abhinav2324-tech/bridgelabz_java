/*
 * Medium: Use product and cart objects to change quantities, remove products
 * and apply a ten-percent discount when the subtotal reaches 1,000.
 */
package com.bridgelabz.class_and_objects.Level_2;

import java.util.LinkedHashMap;
import java.util.Map;

public class ShoppingCartDiscount {
    static class Product {
        final String name;
        final int price;

        Product(String name, int price) {
            // Store the values needed by the product.
            if (price < 0) {
                throw new IllegalArgumentException("Price must be nonnegative");
            }
            this.name = name;
            this.price = price;
        }
    }

    static class Cart {
        private final Map<Product, Integer> items = new LinkedHashMap<>();

        void setQuantity(Product item, int quantity) {
            // Reject the invalid input before it reaches the calculation.
            if (quantity < 0) {
                throw new IllegalArgumentException("Quantity must be nonnegative");
            }
            if (quantity == 0) {
                items.remove(item);
            } else {
                items.put(item, quantity);
            }
        }

        double total() {
            // Look up the key used by this operation.
            long subtotal = 0;
            // Multiply each price by its quantity before applying the cart discount.
            for (var entry : items.entrySet()) {
                subtotal = Math.addExact(subtotal, (long) entry.getKey().price * entry.getValue());
            }
            return subtotal >= 1000 ? subtotal * 0.9 : subtotal;
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Product bag = new Product("Bag", 600);
        Product notebook = new Product("Notebook", 250);
        Cart cart = new Cart();
        cart.setQuantity(bag, 1);
        cart.setQuantity(notebook, 2);
        assert Math.abs(cart.total() - 990) < 0.01;
        cart.setQuantity(bag, 0);
        assert cart.total() == 500;
        System.out.println("Total without " + bag.name + ": " + cart.total());
    }
}
