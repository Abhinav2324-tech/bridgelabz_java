/*
 * Starts the Spring Boot example for the hello messaging endpoints.
 */
package com.bridgelabz.messaging;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelloMessagingApplication {
    public static void main(String[] args) {
        // Pass startup arguments to Spring Boot to create the application context.
        SpringApplication.run(HelloMessagingApplication.class, args);
    }
}
