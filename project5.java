package com.example.contactform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Contact Form application.
 */
@SpringBootApplication
public class ContactFormApplication {

    public static void main(String[] args) {
        SpringApplication.run(ContactFormApplication.class, args);
        System.out.println("🚀 Contact Form Application started successfully!");
    }
}
