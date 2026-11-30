/*
 * Medium: Create Book and Library objects. Prevent duplicate book IDs and
 * allow looking up, issuing and returning copies.
 */
package com.bridgelabz.class_and_objects.Level_2;

import java.util.HashMap;
import java.util.Map;

public class LibraryBookIssue {
    static class Book {
        final int id;
        final String title;
        boolean issued;

        Book(int id, String title) {
            // Store the values needed by the book.
            this.id = id;
            this.title = title;
        }
    }

    static class Library {
        private final Map<Integer, Book> books = new HashMap<>();

        boolean add(Book book) {
            return books.putIfAbsent(book.id, book) == null;
        }

        Book find(int id) {
            return books.get(id);
        }

        boolean changeIssueStatus(int id, boolean issue) {
            Book book = find(id);
            // An unknown ID or a repeated request leaves availability unchanged.
            if (book == null || book.issued == issue) {
                return false;
            }
            book.issued = issue;
            return true;
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Library library = new Library();
        library.add(new Book(1, "Java Basics"));
        boolean duplicate = library.add(new Book(1, "Another Book"));
        boolean issued = library.changeIssueStatus(1, true);
        boolean repeated = library.changeIssueStatus(1, true);
        boolean returned = library.changeIssueStatus(1, false);
        assert !duplicate && issued && !repeated && returned;
        System.out.println(library.find(1).title + " is available again.");
    }
}
