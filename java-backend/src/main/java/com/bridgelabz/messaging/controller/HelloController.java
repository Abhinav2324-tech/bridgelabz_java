package com.bridgelabz.messaging.controller;

import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.TEXT_PLAIN_VALUE;

@RestController
@RequestMapping(path = "/hello", produces = TEXT_PLAIN_VALUE)
public class HelloController {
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

    private String greeting(String name) {
        return "Hello " + name + " from BridgeLabz";
    }
}
