/*
 * Medium: Track product prices and stock. Process sales and restocks, report
 * low-stock products and compute the remaining inventory value.
 */
package com.bridgelabz.class_and_objects.Level_2;

public class StoreInventoryManagement {
    static class Item {
        final String name;
        final int price;
        private int stock;

        Item(String name, int price, int stock) {
            if (price < 0 || stock < 0) {
                throw new IllegalArgumentException("Invalid item figures");
            }
            this.name = name;
            this.price = price;
            this.stock = stock;
        }

        boolean sell(int quantity) {
            if (quantity <= 0 || quantity > stock) {
                return false;
            }
            stock -= quantity;
            return true;
        }

        void restock(int quantity) {
            if (quantity <= 0) {
                throw new IllegalArgumentException("Quantity must be positive");
            }
            stock = Math.addExact(stock, quantity);
        }
    }

    static long report(Item[] items, int threshold) {
        long total = 0;
        // Check and value the remaining stock of each item.
        for (Item item : items) {
            if (item.stock < threshold) {
                System.out.println("Low stock: " + item.name);
            }
            total = Math.addExact(total, (long) item.price * item.stock);
        }
        return total;
    }

    public static void main(String[] args) {
        Item pens = new Item("Pen", 10, 8);
        Item books = new Item("Book", 50, 5);
        boolean sold = pens.sell(6);
        boolean oversold = books.sell(8);
        books.restock(1);
        long value = report(new Item[]{pens, books}, 3);
        assert sold && !oversold && value == 320;
        System.out.println("Inventory value: " + value);
    }
}
