/*
 * Medium: Create a JSON object from a book title, author and price. Check
 * that the title and numeric price can be read back. Use Jackson Databind
 * 2.21.
 */
package com.bridgelabz.java_json;

import java.io.IOException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class WriteBookAsJson {
    static String book(String title, String author, int price) throws IOException {
        // Create object node using the supplied values.
        var mapper = new ObjectMapper();
        var book = mapper.createObjectNode();
        // Give numeric information its own JSON number field.
        book.put("title", title);
        book.put("author", author);
        book.put("price", price);
        return mapper.writeValueAsString(book);
    }

    public static void main(String[] args) throws IOException {
        // Run the sample and display the result at the command line.
        String text = book("Java Basics", "Anu", 350);
        var result = new ObjectMapper().readTree(text);
        assert result.path("title").asText().equals("Java Basics") && result.path("price").intValue() == 350;
        System.out.println(text);
    }
}
