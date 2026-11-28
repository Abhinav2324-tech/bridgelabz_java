package com.bridgelabz.greetings.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateGreetingRequest(@NotBlank String message) {
}
