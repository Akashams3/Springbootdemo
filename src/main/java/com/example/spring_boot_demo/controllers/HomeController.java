package com.example.spring_boot_demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping
    public String getHome(){
        return "Welcome to Home";
    }
    @GetMapping("/dashboard")
    public String defaultLogin(){
        return "Login Successful";
    }
}
