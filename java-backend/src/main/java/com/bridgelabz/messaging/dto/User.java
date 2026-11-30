/*
 * Represents the input user fields used by the hello messaging controller.
 */
package com.bridgelabz.messaging.dto;

import jakarta.validation.constraints.NotBlank;

// The record components define the values carried together by this type.
public record User(@NotBlank String firstName, @NotBlank String lastName) {
}
