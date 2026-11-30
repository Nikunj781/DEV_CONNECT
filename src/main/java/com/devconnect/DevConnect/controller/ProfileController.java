package com.devconnect.DevConnect.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class ProfileController {
    
    @PostMapping("/api/v1/developers")
    public String createDeveloper(@PathVariable String developerName) {
        return developerName + " has been created successfully!";
    }


}
