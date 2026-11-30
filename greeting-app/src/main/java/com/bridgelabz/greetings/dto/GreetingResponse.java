/*
 * Defines the data returned for a greeting request.
 */
package com.bridgelabz.greetings.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

// The record components define the values carried together by this type.
@JsonInclude(JsonInclude.Include.NON_NULL)
public record GreetingResponse(Long id, String message) {
}
