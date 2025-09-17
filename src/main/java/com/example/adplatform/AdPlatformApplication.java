package com.example.adplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Main application class for the Advertisement Platform.
 * This serves as the entry point for the Spring Boot application.
 */
@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.example.adplatform.infrastructure.persistence.repository")
public class AdPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(AdPlatformApplication.class, args);
    }
}