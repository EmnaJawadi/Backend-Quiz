package com.quiz.server.soa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoaApplication {
    public static void main(String[] args) {
        // Son seul rôle est de lancer Spring Boot
        SpringApplication.run(SoaApplication.class, args);
    }
}