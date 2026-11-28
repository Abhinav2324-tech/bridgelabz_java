package com.bridgelabz.messaging.dto;

import jakarta.validation.constraints.NotBlank;

public record User(@NotBlank String firstName, @NotBlank String lastName) {
}
