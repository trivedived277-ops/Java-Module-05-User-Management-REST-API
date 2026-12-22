
package com.codomax.usermanagement.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Welcome to User Management REST API!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Ved! Spring Boot is working!";
    }

    @GetMapping("/health")
    public String health() {
        return "Server is running successfully!";
    }
}

