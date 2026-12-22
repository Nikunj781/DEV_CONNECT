package com.devconnect.DevConnect.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.PageResponseDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.service.DeveloperService;

import jakarta.validation.Valid;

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
    public ResponseEntity<PageResponseDTO<DeveloperResponseDTO>> getAllDevelopers(
        // return ResponseEntity.ok(developerService.getAllDevelopers()).getBody();
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size,
        @RequestParam(defaultValue = "name") String sort,
        @RequestParam(defaultValue = "asc") String order
    ){
        PageResponseDTO<DeveloperResponseDTO> responseDTO = 
                developerService.getAllDevelopers(page,size,sort,order);

        return ResponseEntity.ok(responseDTO);
    }

    // Logic to retrieve developer by ID
    @GetMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> getDeveloperById(@PathVariable Long id) {
        Optional<DeveloperResponseDTO> developer = developerService.getDeveloperById(id);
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
        return ResponseEntity.ok(developerService.getDevelopersBySkills(skill1, skill2)).getBody();
    }

    // GET /api/v1/developers/search?skill=Java&city=Bangalore
    // @GetMapping("/search")
    // public List<Developer> getDevelopersBySkillsAndLocation(@RequestParam String
    // skill, @RequestParam String city,
    // @RequestParam(required = false, defaultValue = "10") int count) {
    // // Logic to retrieve developers by skills and city
    // return new ArrayList<>();
    // }

    @GetMapping("/search")
    public List<Developer> getDeveloperBySkill(
            @RequestParam String skill
    // @RequestParam(required = false) String name,
    // @RequestParam( defaultValue = "0") int count) {
    ) {
        // Logic to retrieve developers by skills and city
        return ResponseEntity.ok(developerService.getDeveloperBySkill(skill)).getBody();
    }

    // To make ReqParam optional, we can use required=false.
    // For eg: syntax is @RequestParam(required = false) String skill,
    // @RequestParam(required = false) String city

    // Body: {"name": "Riya", "email": "riya@example.com"}

    // @PostMapping
    // public Developer createDevelopers(@RequestBody Developer developer) {
    // // Logic to create a new developer
    // System.out.println(developer.getName());
    // System.out.println(developer.getEmail());
    // return developer;
    // }

    @PostMapping
    public ResponseEntity<DeveloperResponseDTO> createDeveloper(
        @Valid @RequestBody CreateDeveloperRequest createDeveloperRequest) {

        DeveloperResponseDTO responseDTO = developerService.createDeveloper(createDeveloperRequest);
        if (responseDTO == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeveloperResponseDTO> replaceDeveloper(@PathVariable Long id,
        @Valid @RequestBody UpdateDeveloperRequestDTO requestDTO) {

        return ResponseEntity.ok(developerService.replaceDeveloper(id, requestDTO));

    }

    @PatchMapping("/{id}")
    public ResponseEntity<Developer> updateDeveloper(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        // Logic to update an existing developer
        return ResponseEntity.ok(developerService.updateDeveloper(id, updates));
    }

}
