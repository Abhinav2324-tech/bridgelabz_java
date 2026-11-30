/*
 * Medium: Construct a product with either a regular price or a discounted
 * price. Use the same constructor validation for both forms.
 */
package com.bridgelabz.java_constructors.Level_1;

public class ProductPriceOptions {
    private final String name;
    private final int price;
    private final int discount;

    ProductPriceOptions(String name, int price) {
        // Store the values needed by the product price options.
        this(name, price, 0);
    }

    ProductPriceOptions(String name, int price, int discount) {
        // Store the values needed by the product price options.
        if (price < 0 || discount < 0 || discount > price) {
            throw new IllegalArgumentException("Invalid price or discount");
        }
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    int salePrice() {
        // Deduct the fixed discount stored by the constructor.
        return price - discount;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var bag = new ProductPriceOptions("Bag", 500, 50);
        var pen = new ProductPriceOptions("Pen", 25);
        assert bag.salePrice() == 450 && pen.salePrice() == 25;
        System.out.println(bag.name + ": " + bag.salePrice());
    }
}
