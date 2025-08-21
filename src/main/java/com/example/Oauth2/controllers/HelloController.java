package com.example.Oauth2.controllers;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloController {
    public HelloController(){};
    
    @GetMapping("/")
    public String sayHello() {
        return new String("Wellcome, to Hari Achmad Website..");
    }
    
}
