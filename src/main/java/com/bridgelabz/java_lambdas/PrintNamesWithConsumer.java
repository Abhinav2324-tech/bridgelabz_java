/*
 * Medium: Pass a Consumer lambda to format a list of students. Give each
 * student a sequential display number.
 */
package com.bridgelabz.java_lambdas;

import java.util.List;
import java.util.ArrayList;
import java.util.function.BiConsumer;

public class PrintNamesWithConsumer {
    static void show(List<String> names, BiConsumer<Integer, String> display) {
        // Convert the zero-based index to a one-based display number.
        for (int index = 0; index < names.size(); index++) {
            display.accept(index + 1, names.get(index));
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        List<String> lines = new ArrayList<>();
        show(List.of("Anu", "Mira"), (number, name) -> lines.add(number + ". " + name));
        assert lines.equals(List.of("1. Anu", "2. Mira"));
        lines.forEach(line -> System.out.println(line));
    }
}
