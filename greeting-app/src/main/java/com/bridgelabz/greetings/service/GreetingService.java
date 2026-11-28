package com.bridgelabz.greetings.service;

import com.bridgelabz.greetings.dto.GreetingResponse;
import com.bridgelabz.greetings.dto.GreetingRequest;
import com.bridgelabz.greetings.model.Greeting;
import com.bridgelabz.greetings.repository.GreetingRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class GreetingService {
    private final GreetingRepository repository;

    public GreetingService(GreetingRepository repository) {
        this.repository = repository;
    }

    public GreetingResponse preview(GreetingRequest request) {
        return new GreetingResponse(null, messageFor(request));
    }

    public GreetingResponse create(GreetingRequest request) {
        return toResponse(repository.save(new Greeting(messageFor(request))));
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

    private static GreetingResponse toResponse(Greeting greeting) {
        return new GreetingResponse(greeting.getId(), greeting.getMessage());
    }
}
