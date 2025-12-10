package com.renttrack;

import com.renttrack.service.AuthService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class RenttrackApplication implements CommandLineRunner {

    @Autowired
    private AuthService authService;

    public static void main(String[] args) {
        SpringApplication.run(RenttrackApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Initializing RentTrack Application...");
        authService.initializeDemoUsers();
        System.out.println("Demo users initialized successfully!");
        System.out.println("✅ Backend running on http://localhost:8080/api");
    }
}