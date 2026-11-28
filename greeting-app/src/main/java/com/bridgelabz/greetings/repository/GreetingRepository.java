package com.bridgelabz.greetings.repository;

import com.bridgelabz.greetings.model.Greeting;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GreetingRepository extends JpaRepository<Greeting, Long> {
}
