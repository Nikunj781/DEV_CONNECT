package com.devconnect.DevConnect.controller;

import java.util.*;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.devconnect.DevConnect.dto.model.Developer;

import jakarta.annotation.PostConstruct;

@RequestMapping("/api/v1/developers")
@RestController 
public class DeveloperController {

    // Logic to retrieve developer by ID
    @GetMapping("/{id}")
    public Developer getDeveloperById(@PathVariable Long id) {
        return new Developer(id, "John Doe", "john.doe@example.com");
    }


    @GetMapping ("/{skill1}/{skill2}")
    public List<Developer> getDeveloperBySkills(@PathVariable String skill1, @PathVariable String skill2) {
        // List<Developer> developers = new ArrayList<>();
        // developers.add(new Developer(1L, "John Doe", "john.doe@example.com"));
        // return developers;
        return new ArrayList<>();
    }


    // GET /api/v1/developers/search?skill=Java&city=Bangalore
    @GetMapping("/search")
    public List<Developer> getDevelopersBySkillsAndLocation(@RequestParam String skill, @RequestParam String city, @RequestParam(required = false, defaultValue = "10") int count) {
        // Logic to retrieve developers by skills and city
        return new ArrayList<>();
    }

    // To make ReqParam optional, we can use required=false.
    // For eg: syntax is @RequestParam(required = false) String skill, @RequestParam(required = false) String city

    
    // Body: {"name": "Riya", "email": "riya@example.com"}
    @PostMapping
    public Developer createDeveloper(@RequestBody Developer developer) {
        // Logic to create a new developer
        System.out.println(developer.getName());
        System.out.println(developer.getEmail());
        return developer;
    }

    
    
}
