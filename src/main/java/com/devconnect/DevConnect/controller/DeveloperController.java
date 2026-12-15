package com.devconnect.DevConnect.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.devconnect.DevConnect.dto.model.Developer;
import com.devconnect.DevConnect.service.DeveloperService;

@RequestMapping("/api/v1/developers")
@RestController
public class DeveloperController {

    private final DeveloperService developerService;

    DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    // ── In-Memory Storage ──────────────────────────────────────
    // ConcurrentHashMap is thread-safe – safe for concurrent requests
    // AtomicLong is thread-safe for ID generation
    // WARNING: All data is lost when the server restarts!
   
    @GetMapping 
    public List<Developer> getAllDevelopers() {
        return ResponseEntity.ok(developerService.getAllDevelopers()).getBody();
    }

    // Logic to retrieve developer by ID
    @GetMapping("/{id}")
    public ResponseEntity<Developer> getDeveloperById(@PathVariable Long id) {
        Optional<Developer> developer = developerService.getDeveloperById(id);
        if (developer.isPresent()) {
            return ResponseEntity.ok(developer.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{skill1}/{skill2}")
    public List<Developer> getDeveloperBySkills(@PathVariable String skill1, @PathVariable String skill2) {
        // List<Developer> developers = new ArrayList<>();
        // developers.add(new Developer(1L, "John Doe", "john.doe@example.com"));
        // return developers;
        return ResponseEntity.ok(developerService.getDeveloperBySkills(skill1, skill2)).getBody();
    }

    // GET /api/v1/developers/search?skill=Java&city=Bangalore
    // @GetMapping("/search")
    // public List<Developer> getDevelopersBySkillsAndLocation(@RequestParam String skill, @RequestParam String city,
    //         @RequestParam(required = false, defaultValue = "10") int count) {
    //     // Logic to retrieve developers by skills and city
    //     return new ArrayList<>();
    // }

    @GetMapping("/search")
    public List<Developer> getDeveloperBySkill(
            @RequestParam String skill
            // @RequestParam(required = false) String name,
            // @RequestParam( defaultValue = "0") int count) {
    ){
        // Logic to retrieve developers by skills and city
        return ResponseEntity.ok(developerService.getDeveloperBySkill(skill)).getBody();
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

        Developer newDeveloper = developerService.createDeveloper(developer);
        if(newDeveloper == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(newDeveloper);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Developer> replaceDeveloper(@PathVariable Long id, @RequestBody Developer developer) {
        
        return ResponseEntity.ok(developerService.replaceDeveloper(id, developer));


    }

    @PatchMapping("/{id}")
    public ResponseEntity<Developer> updateDeveloper(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        // Logic to update an existing developer
        return ResponseEntity.ok(developerService.updateDeveloper(id, updates));
    }

}
