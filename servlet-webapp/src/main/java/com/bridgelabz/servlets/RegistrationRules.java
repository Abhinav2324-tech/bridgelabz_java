/*
 * Validates the name and password fields submitted for account creation.
 */
package com.bridgelabz.servlets;

import java.util.regex.Pattern;

final class RegistrationRules {
    // These fields hold the values used by this class.
    static final String NAME_MESSAGE = "Enter a name that starts with an uppercase letter and has at least 3 characters.";
    static final String PASSWORD_MESSAGE = "Use at least 8 characters, including an uppercase letter, a digit, and exactly one special character.";
    private static final Pattern SPECIAL_CHARACTER = Pattern.compile("[\\p{P}\\p{S}]");

    private RegistrationRules() {
    }

    static boolean validName(String name) {
        return name != null
                && name.codePointCount(0, name.length()) >= 3
                && Character.isUpperCase(name.codePointAt(0));
    }

    static boolean validPassword(String password) {
        if (password == null || password.codePointCount(0, password.length()) < 8) {
            return false;
        }
        var specials = SPECIAL_CHARACTER.matcher(password);
        return specials.find() && !specials.find()
                && password.codePoints().anyMatch(Character::isUpperCase)
                && password.codePoints().anyMatch(Character::isDigit);
    }
}
