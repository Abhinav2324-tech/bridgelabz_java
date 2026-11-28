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
        this.repository = repository;
    }

    public GreetingResponse preview(GreetingRequest request) {
        return new GreetingResponse(null, messageFor(request));
    }

    public GreetingResponse create(GreetingRequest request) {
        return toResponse(repository.save(new Greeting(messageFor(request))));
    }

    public GreetingResponse find(long id) {
        return repository.findById(id)
                .map(GreetingService::toResponse)
                .orElseThrow(() -> notFound(id));
    }

    public List<GreetingResponse> list() {
        return repository.findAll(Sort.by("id")).stream()
                .map(GreetingService::toResponse)
                .toList();
    }

    @Transactional
    public GreetingResponse update(long id, String message) {
        String updatedMessage = message.strip();
        if (repository.updateMessage(id, updatedMessage) == 0) {
            throw notFound(id);
        }
        return new GreetingResponse(id, updatedMessage);
    }

    @Transactional
    public void delete(long id) {
        if (repository.deleteGreeting(id) == 0) {
            throw notFound(id);
        }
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

    private static ResponseStatusException notFound(long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "Greeting " + id + " was not found");
    }
}
