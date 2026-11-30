/*
 * Combine a verified email and verified phone into a contact record only
 * when both independent lookups return values.
 */
package com.bridgelabz.java_optionals;

import java.util.Map;
import java.util.Optional;

public class AssembleVerifiedContact {
    record Contact(String email, String phone) {}

    static Optional<Contact> contact(String id, Map<String, String> emails, Map<String, String> phones) {
        // The inner lookup executes only if there is an email to pair with its result.
        return Optional.ofNullable(emails.get(id))
                .flatMap(email -> Optional.ofNullable(phones.get(id)).map(phone -> new Contact(email, phone)));
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        var emails = Map.of("A", "a@example.org", "B", "b@example.org");
        var phones = Map.of("A", "+919876543210", "C", "+919876543211");
        var result = contact("A", emails, phones);
        assert result.orElseThrow().equals(new Contact("a@example.org", "+919876543210"));
        assert contact("B", emails, phones).isEmpty();
        assert contact("C", emails, phones).isEmpty();
        System.out.println(result);
    }
}
