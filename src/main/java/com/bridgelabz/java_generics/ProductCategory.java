/*
 * Uses generic product types to organize categories and apply product
 * discounts.
 */
package com.bridgelabz.java_generics;
import java.util.ArrayList;
import java.util.List;

public class ProductCategory {
    String categoryName;
    ProductCategory(String categoryName){
        // Store the values needed by the product category.
        this.categoryName=categoryName;
    }
}
class BookCategory extends ProductCategory{
    BookCategory(){
        // Store the values needed by the book category.
        super("Books");
    }
}
class ClothingCategory extends ProductCategory{
    ClothingCategory(){
        // Store the values needed by the clothing category.
        super("Shirt");
    }
}
class GadgetCategory extends ProductCategory{
    GadgetCategory(){
        // Store the values needed by the gadget category.
        super("Mobile");
    }
}
class Product<T extends ProductCategory>{
    String name;
    double price;
    T category;
    Product(String name,double price,T category){
        // Store the values needed by the product.
        this.name=name;
        this.price=price;
        this.category=category;
    }
    public void display(){
        // Print the fields that describe the current object.
        System.out.println(name+", "+category.categoryName+", "+price+" Rs");
    }
}
class ProductCatalog{
    public static<T extends Product<?>> void applyDiscount(T product,double percentage){
        product.price=product.price-(product.price*percentage/100);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Product<BookCategory>book=new Product<>("Java",1000, new BookCategory());
        Product<ClothingCategory> shirt =
                new Product<>("T-Shirt", 1500, new ClothingCategory());

        Product<GadgetCategory> phone =
                new Product<>("Smartphone", 30000, new GadgetCategory());

        applyDiscount(book, 10);
        applyDiscount(shirt, 20);
        applyDiscount(phone, 5);

        List<Product<?>> catalog = new ArrayList<>();

        catalog.add(book);
        catalog.add(shirt);
        catalog.add(phone);

        // Visit each product in the catalog.
        for (Product<?> product : catalog) {
            product.display();
        }
    }
}