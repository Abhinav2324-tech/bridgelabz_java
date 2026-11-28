package com.bridgelabz.servlets;

final class RegistrationRules {
    static final String NAME_MESSAGE = "Enter a name that starts with an uppercase letter and has at least 3 characters.";

    private RegistrationRules() {
    }

    static boolean validName(String name) {
        return name != null
                && name.codePointCount(0, name.length()) >= 3
                && Character.isUpperCase(name.codePointAt(0));
    }
}
