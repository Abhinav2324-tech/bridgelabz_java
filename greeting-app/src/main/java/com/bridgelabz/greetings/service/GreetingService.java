package com.bridgelabz.greetings.service;

import com.bridgelabz.greetings.dto.GreetingResponse;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {
    public GreetingResponse preview() {
        return new GreetingResponse("Hello World");
    }
}
