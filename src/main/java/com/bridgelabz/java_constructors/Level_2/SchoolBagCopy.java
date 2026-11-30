/*
 * Medium: Use a copy constructor for a school bag with a list of books. Add a
 * book to the original and display the independent copy.
 */
package com.bridgelabz.java_constructors.Level_2;

import java.util.ArrayList;
import java.util.List;

public class SchoolBagCopy {
    private final String owner;
    private final List<String> books;

    SchoolBagCopy(String owner, List<String> books) {
        // Store the values needed by the school bag copy.
        this.owner = owner;
        this.books = new ArrayList<>(books);
    }

    SchoolBagCopy(SchoolBagCopy source) {
        // The called constructor creates a new list for this bag.
        this(source.owner, source.books);
    }

    void add(String book) {
        books.add(book);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var original = new SchoolBagCopy("Anu", List.of("Math", "English"));
        var copy = new SchoolBagCopy(original);
        original.add("Science");
        assert original.books.size() == 3 && copy.books.size() == 2;
        System.out.println(copy.owner + ": " + copy.books);
    }
}
