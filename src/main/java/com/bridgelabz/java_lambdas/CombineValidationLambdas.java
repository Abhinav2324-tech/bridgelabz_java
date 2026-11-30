/*
 * Medium: Combine two Predicate lambdas to check that a username is at least
 * five characters long and begins with a letter.
 */
package com.bridgelabz.java_lambdas;

import java.util.function.Predicate;

public class CombineValidationLambdas {
    static Predicate<String> usernameRule() {
        Predicate<String> longEnough = name -> name.length() >= 5;
        Predicate<String> startsWithLetter = name -> !name.isEmpty() && Character.isLetter(name.charAt(0));
        // Both checks must be true for the combined predicate.
        return longEnough.and(startsWithLetter);
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var allowed = usernameRule();
        assert allowed.test("Anuja") && !allowed.test("7Mira") && !allowed.test("Ann");
        System.out.println("Anuja: " + allowed.test("Anuja"));
    }
}
