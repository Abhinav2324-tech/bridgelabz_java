/*
 * Maps greeting HTTP requests to greeting service operations.
 */
package com.bridgelabz.greetings.controller;

import com.bridgelabz.greetings.dto.GreetingResponse;
import com.bridgelabz.greetings.dto.GreetingRequest;
import com.bridgelabz.greetings.dto.UpdateGreetingRequest;
import com.bridgelabz.greetings.service.GreetingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/greetings")
public class GreetingController {
    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        // Store the values needed by the greeting controller.
        this.greetingService = greetingService;
    }

    @GetMapping("/preview")
    public GreetingResponse preview(@RequestParam(required = false) String firstName,
                                    @RequestParam(required = false) String lastName) {
        return greetingService.preview(new GreetingRequest(firstName, lastName));
    }

    @PostMapping
    public ResponseEntity<GreetingResponse> create(@RequestBody(required = false) GreetingRequest request) {
        // Build the HTTP response from the result of this operation.
        GreetingResponse greeting = greetingService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(greeting.id()).toUri();
        // Build the HTTP response from the operation's result.
        return ResponseEntity.created(location).body(greeting);
    }

    @GetMapping("/{id}")
    public GreetingResponse find(@PathVariable long id) {
        return greetingService.find(id);
    }

    @GetMapping
    public List<GreetingResponse> list() {
        return greetingService.list();
    }

    @PutMapping("/{id}")
    public GreetingResponse update(@PathVariable long id, @Valid @RequestBody UpdateGreetingRequest request) {
        return greetingService.update(id, request.message());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        // Build the HTTP response from the result of this operation.
        greetingService.delete(id);
        // Build the HTTP response from the operation's result.
        return ResponseEntity.noContent().build();
    }
}
