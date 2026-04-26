package com.example.first_spring_app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello-gabriel")
public class HelloGabrielControler {

    @GetMapping
    public String helloGabriel() {
        return "Hello gabriel !";
    }
}
