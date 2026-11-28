package com.bridgelabz.greetings.controller;

import com.bridgelabz.greetings.dto.GreetingResponse;
import com.bridgelabz.greetings.dto.GreetingRequest;
import com.bridgelabz.greetings.service.GreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greetings")
public class GreetingController {
    private final GreetingService greetingService;

    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/preview")
    public GreetingResponse preview(@RequestParam(required = false) String firstName,
                                    @RequestParam(required = false) String lastName) {
        return greetingService.preview(new GreetingRequest(firstName, lastName));
    }

    @PostMapping
    public GreetingResponse create(@RequestBody(required = false) GreetingRequest request) {
        return greetingService.preview(request);
    }
}
