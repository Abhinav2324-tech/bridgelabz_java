package com.bridgelabz.greetings.controller;

import com.bridgelabz.greetings.dto.GreetingResponse;
import com.bridgelabz.greetings.service.GreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greetings")
public class GreetingController {
    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/preview")
    public GreetingResponse preview() {
        return greetingService.preview();
    }

    @PostMapping
    public GreetingResponse create() {
        return greetingService.preview();
    }
}
