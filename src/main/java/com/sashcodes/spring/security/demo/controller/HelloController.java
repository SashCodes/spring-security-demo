package com.sashcodes.spring.security.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/public/hello")
    public String publicHello() {
        return "Hello World from public endpoint";
    }

    @GetMapping("/private/hello")
    public String privateHello() {
        return "Hello World from private endpoint";
    }
}
