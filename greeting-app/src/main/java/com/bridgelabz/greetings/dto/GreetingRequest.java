/*
 * Defines the input fields used when creating a greeting.
 */
package com.bridgelabz.greetings.dto;

// The record components define the values carried together by this type.
public record GreetingRequest(String firstName, String lastName) {
}
