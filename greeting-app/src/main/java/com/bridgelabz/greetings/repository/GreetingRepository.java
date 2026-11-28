package com.bridgelabz.greetings.repository;

import com.bridgelabz.greetings.model.Greeting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface GreetingRepository extends JpaRepository<Greeting, Long> {
    @Modifying
    @Query("update Greeting greeting set greeting.message = :message where greeting.id = :id")
    int updateMessage(@Param("id") long id, @Param("message") String message);

    @Modifying
    @Query("delete from Greeting greeting where greeting.id = :id")
    int deleteGreeting(@Param("id") long id);
}
