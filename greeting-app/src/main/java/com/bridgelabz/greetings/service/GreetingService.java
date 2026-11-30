/*
 * Handles greeting operations and translates requests into stored records
 * and responses.
 */
package com.bridgelabz.greetings.service;

import com.bridgelabz.greetings.dto.GreetingResponse;
import com.bridgelabz.greetings.dto.GreetingRequest;
import com.bridgelabz.greetings.model.Greeting;
import com.bridgelabz.greetings.repository.GreetingRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class GreetingService {
    private final GreetingRepository repository;

    public GreetingService(GreetingRepository repository) {
        // Store the values needed by the greeting service.
        this.repository = repository;
    }

    public GreetingResponse preview(GreetingRequest request) {
        return new GreetingResponse(null, messageFor(request));
    }

    public GreetingResponse create(GreetingRequest request) {
        // Persist the record so later requests can read the change.
        return toResponse(repository.save(new Greeting(messageFor(request))));
    }

    public GreetingResponse find(long id) {
        // Look up the by ID used by this operation.
        return repository.findById(id)
                .map(GreetingService::toResponse)
                .orElseThrow(() -> notFound(id));
    }

    public List<GreetingResponse> list() {
        // Collect the processed values into the list returned by this operation.
        return repository.findAll(Sort.by("id")).stream()
                .map(GreetingService::toResponse)
                .toList();
    }

    @Transactional
    public GreetingResponse update(long id, String message) {
        // Update message using the supplied values.
        String updatedMessage = message.strip();
        if (repository.updateMessage(id, updatedMessage) == 0) {
            throw notFound(id);
        }
        return new GreetingResponse(id, updatedMessage);
    }

    @Transactional
    public void delete(long id) {
        // Delete greeting using the supplied values.
        if (repository.deleteGreeting(id) == 0) {
            throw notFound(id);
        }
    }

    private static String messageFor(GreetingRequest request) {
        // Handle the missing request before the normal processing path.
        if (request == null) {
            return "Hello World";
        }
        // Collect the processed values into the list returned by this operation.
        String name = Stream.of(request.firstName(), request.lastName())
                .filter(StringUtils::hasText)
                .map(String::strip)
                .collect(Collectors.joining(" "));
        return name.isEmpty() ? "Hello World" : "Hello " + name;
    }

    private static GreetingResponse toResponse(Greeting greeting) {
        return new GreetingResponse(greeting.getId(), greeting.getMessage());
    }

    private static ResponseStatusException notFound(long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Greeting " + id + " was not found");
    }
}
