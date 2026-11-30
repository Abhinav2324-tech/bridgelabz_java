/*
 * Look up a customer's shipping postal code through profile and address
 * records that may each be missing.
 */
package com.bridgelabz.java_optionals;

import java.util.Map;
import java.util.Optional;

public class ResolveShippingPostalCode {
    record Address(String postalCode) {}
    record Profile(Address shippingAddress) {}

    static Optional<String> postalCode(Map<String, Profile> profiles, String customerId) {
        // Optional.map converts a null mapping result into an empty Optional at any step.
        return Optional.ofNullable(profiles.get(customerId)).map(Profile::shippingAddress)
                .map(Address::postalCode).map(String::strip).filter(code -> !code.isEmpty());
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var profiles = Map.of("C1", new Profile(new Address(" 500001 ")),
                "C2", new Profile(null), "C3", new Profile(new Address(" ")));
        var result = postalCode(profiles, "C1");
        assert result.orElseThrow().equals("500001");
        assert postalCode(profiles, "C2").isEmpty();
        assert postalCode(profiles, "C3").isEmpty();
        assert postalCode(profiles, "missing").isEmpty();
        System.out.println(result);
    }
}
