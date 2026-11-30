/*
 * Medium: Take a Function lambda to format names as greeting labels, then
 * reuse the same method with a different format.
 */
package com.bridgelabz.java_lambdas;

import java.util.List;
import java.util.ArrayList;
import java.util.function.Function;

public class BuildGreetingLabels {
    static List<String> label(List<String> names, Function<String, String> formatter) {
        List<String> labels = new ArrayList<>();
        // Delegate the formatting of every name to the supplied lambda.
        for (String name : names) {
            labels.add(formatter.apply(name));
        }
        return labels;
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var names = List.of("Anu", "Ravi");
        var formal = label(names, name -> "Hello, " + name + ".");
        var shortForm = label(names, name -> "Hi " + name);
        assert formal.get(0).equals("Hello, Anu.") && shortForm.get(1).equals("Hi Ravi");
        System.out.println(formal);
    }
}
