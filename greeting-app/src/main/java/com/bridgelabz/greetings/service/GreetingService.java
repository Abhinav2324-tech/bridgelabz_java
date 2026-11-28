package com.bridgelabz.greetings.service;

import com.bridgelabz.greetings.dto.GreetingResponse;
import com.bridgelabz.greetings.dto.GreetingRequest;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class GreetingService {
    public GreetingResponse preview(GreetingRequest request) {
        return new GreetingResponse(messageFor(request));
    }

    private static String messageFor(GreetingRequest request) {
        if (request == null) {
            return "Hello World";
        }
        String name = Stream.of(request.firstName(), request.lastName())
                .filter(StringUtils::hasText)
                .map(String::strip)
                .collect(Collectors.joining(" "));
        return name.isEmpty() ? "Hello World" : "Hello " + name;
    }
}
