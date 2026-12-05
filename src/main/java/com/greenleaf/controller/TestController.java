package com.greenleaf.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// RestyController identifies the class as a REST API controller
// GetMapping maps HTTP GET request to a method
// /api/health is the URL where the method is accessed

@RestController
public class TestController {

    @GetMapping("/api/health")
    public String healthCheck(){
        return "GreenLeaf Application is running!";
    }
}
