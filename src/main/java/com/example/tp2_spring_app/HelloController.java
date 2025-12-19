package com.example.tp2_spring_app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;

@RestController
public class HelloController {
    
    @GetMapping("/")
    public String home() {
        return "Bienvenue sur l'application TP2 - Jenkins CI/CD avec Docker!";
    }
    
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Jenkins Pipeline! Build time: " + LocalDateTime.now();
    }
    
    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}