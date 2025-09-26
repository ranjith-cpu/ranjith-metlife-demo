package com.ranjith.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class RanjithController {

    @GetMapping("/")
    public String hello() {
        return "Hello from Spring Boot!";
    }
}
