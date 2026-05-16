package com.example.imageproxy.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProxyController {

    @GetMapping("/hello")
    public String testEndpoint() {
        return "Boas, Pedro! O teu servidor Spring Boot já está a responder!";
    }
}