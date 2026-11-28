package com.bridgelabz.greetings.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GreetingResponse(Long id, String message) {
}
