package com.bridgelabz.greetings.controller;

import com.bridgelabz.greetings.dto.GreetingResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greetings")
public class GreetingController {
    @GetMapping("/preview")
    public GreetingResponse preview() {
        return new GreetingResponse("Hello World");
    }

    @PostMapping
    public GreetingResponse create() {
        return new GreetingResponse("Hello World");
    }
}
