package com.devconnect.DevConnect.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devconnect.DevConnect.dto.model.Developer;

@RequestMapping("/api/v1/developers")
@RestController
public class DeveloperController {

    // ── In-Memory Storage ──────────────────────────────────────
    // ConcurrentHashMap is thread-safe – safe for concurrent requests
    // AtomicLong is thread-safe for ID generation
    // WARNING: All data is lost when the server restarts!
    private final Map<Long, Developer> developerStore = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @GetMapping 
    public List<Developer> getDevelopers() {
        return new ArrayList<>(developerStore.values());
    }

    // Logic to retrieve developer by ID
    @GetMapping("/{id}")
    public Developer getDeveloperById(@PathVariable Long id) {
        return developerStore.get(id);
    }

    @GetMapping("/{skill1}/{skill2}")
    public List<Developer> getDeveloperBySkills(@PathVariable String skill1, @PathVariable String skill2) {
        // List<Developer> developers = new ArrayList<>();
        // developers.add(new Developer(1L, "John Doe", "john.doe@example.com"));
        // return developers;
        return new ArrayList<>();
    }

    // GET /api/v1/developers/search?skill=Java&city=Bangalore
    // @GetMapping("/search")
    // public List<Developer> getDevelopersBySkillsAndLocation(@RequestParam String skill, @RequestParam String city,
    //         @RequestParam(required = false, defaultValue = "10") int count) {
    //     // Logic to retrieve developers by skills and city
    //     return new ArrayList<>();
    // }

    @GetMapping("/search")
    public List<Developer> getDevelopersBySkill(
            @RequestParam String skill,
            @RequestParam(required = false) String name,
            @RequestParam( defaultValue = "0") int count) {
        // Logic to retrieve developers by skills and city
        List<Developer> developersWithSkill = new ArrayList<>();
        for (Developer developer : developerStore.values()) {
            if (developer.getSkills().contains(skill)) {
                developersWithSkill.add(developer);
            }
        }
        return developersWithSkill;
    }

    // To make ReqParam optional, we can use required=false.
    // For eg: syntax is @RequestParam(required = false) String skill,
    // @RequestParam(required = false) String city

    // Body: {"name": "Riya", "email": "riya@example.com"}

    // @PostMapping
    // public Developer createDevelopers(@RequestBody Developer developer) {
    //     // Logic to create a new developer
    //     System.out.println(developer.getName());
    //     System.out.println(developer.getEmail());
    //     return developer;
    // }

    @PostMapping 
    public ResponseEntity<Developer> createDeveloper(@RequestBody Developer developer) {
        developer.setId(idCounter.getAndIncrement());
        if(developer.getId()>3){
            developer.addSkill("React");
            developer.addSkill("JS");
            developer.addSkill("Numpy");
        }

        developer.addSkill("Python");
        developer.addSkill("C++");
        developer.addSkill("Tensorflow");

        developerStore.put(developer.getId(), developer);

        return ResponseEntity.status(HttpStatus.CREATED).body(developer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Developer> replaceDeveloper(@PathVariable Long id, @RequestBody Developer developer) {
        if(!developerStore.containsKey(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        developerStore.remove(id);
        developerStore.put(id,developer);

        return ResponseEntity.ok(developer);
    }

}
