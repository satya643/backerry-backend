package com.innova.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HealthCheck {

    @GetMapping("/hello")
    public String hello() {
        return "Hello Satya, Java backend working!";
    }
}