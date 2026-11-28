package com.bridgelabz.messaging.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.TEXT_PLAIN_VALUE;

@RestController
@RequestMapping(path = "/hello", produces = TEXT_PLAIN_VALUE)
public class HelloController {
    @GetMapping
    public String hello() {
        return "Hello from BridgeLabz";
    }
}
