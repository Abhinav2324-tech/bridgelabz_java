/*
 * Starts the Spring Boot application that serves the greeting API.
 */
package com.bridgelabz.greetings;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GreetingApplication {
    public static void main(String[] args) {
        // Pass startup arguments to Spring Boot to create the application context.
        SpringApplication.run(GreetingApplication.class, args);
    }
}
