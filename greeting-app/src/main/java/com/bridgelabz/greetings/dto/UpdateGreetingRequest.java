/*
 * Defines the input fields accepted by the greeting update route.
 */
package com.bridgelabz.greetings.dto;

import jakarta.validation.constraints.NotBlank;

// The record components define the values carried together by this type.
public record UpdateGreetingRequest(@NotBlank String message) {
}
