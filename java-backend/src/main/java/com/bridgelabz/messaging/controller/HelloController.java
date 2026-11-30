/*
 * Defines the message endpoints used by the Spring Boot hello example.
 */
package com.bridgelabz.messaging.controller;

import com.bridgelabz.messaging.dto.User;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static org.springframework.http.MediaType.TEXT_PLAIN_VALUE;

@RestController
@RequestMapping(path = "/hello", produces = TEXT_PLAIN_VALUE)
public class HelloController {
    // This signature is part of the contract implemented by the application layer.
    @GetMapping
    public String hello() {
        return "Hello from BridgeLabz";
    }

    @GetMapping("/query")
    public String helloByQuery(@RequestParam @NotBlank String name) {
        return greeting(name);
    }

    @GetMapping("/param/{name}")
    public String helloByPath(@PathVariable @NotBlank String name) {
        return greeting(name);
    }

    @PostMapping(path = "/post", consumes = APPLICATION_JSON_VALUE)
    public String helloByBody(@Valid @RequestBody User user) {
        return greeting(user.firstName() + " " + user.lastName());
    }

    @PutMapping({"/put/{firstName}", "/put/{firstName}/"})
    public String helloByPut(@PathVariable @NotBlank String firstName,
                             @RequestParam @NotBlank String lastName) {
        return greeting(firstName + " " + lastName);
    }

    private String greeting(String name) {
        return "Hello " + name + " from BridgeLabz";
    }
}
