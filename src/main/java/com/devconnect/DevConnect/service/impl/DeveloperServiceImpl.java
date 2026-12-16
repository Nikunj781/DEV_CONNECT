package com.devconnect.DevConnect.service.impl;

import java.util.*;

import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;

@Service
public class DeveloperServiceImpl implements DeveloperService {
    
    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    public List<Developer> getAllDevelopers() {
        return developerRepository.findAll();
        // findAll() is a method provided by JpaRepository that retrieves all entities of type Developer from the database.
        //  It returns a List<Developer> containing all the developer profiles stored in the database.
    }

    @Override
    public Optional<Developer> getDeveloperById(Long id) {

        Optional<Developer> developer = developerRepository.findById(id);

        if(developer.isPresent()) {
            return developer;
        } else {
            return Optional.empty();
        }

    }

    @Override
    public List<Developer> getDeveloperBySkill(String skill) {
        return developerRepository.getDeveloperBySkill(skill);
    }

    @Override
    public List<Developer> getDevelopersBySkills(String skill1, String skill2) {
        List<Developer> developersWithSkills = new ArrayList<>();
        for (Developer developer : developerRepository.findAll()) {
            if (developer.getEmail().contains(skill1) && developer.getEmail().contains(skill2)) {
                developersWithSkills.add(developer);
            }
        }
        return developersWithSkills;
    }

    @Override
    public DeveloperResponseDTO createDeveloper(CreateDeveloperRequest createDeveloperRequest) {
        
        if(developerRepository.findByEmail(createDeveloperRequest.getEmail()).isPresent() ||  
              developerRepository.findByPhoneNumber(createDeveloperRequest.getPhoneNumber()).isPresent()) {
                return null;
        }
        developerRepository.save(createDeveloper(createDeveloperRequest));

        return new DeveloperResponseDTO;
    }

    @Override
    public DeveloperResponseDTO replaceDeveloper(Long id,UpdateDeveloperRequestDTO request) {

            boolean isPresent = developerRepository.existsById(id);
            if(!isPresent){
                throw new ResourceNotFoundException("Developer", "id", id);
            }

            Developer developer = new Developer();
            developer.setId(id);
            developer.setName(request.getName());
            developer.setEmail(request.getEmail());
            developer.setPhoneNumber(request.getPhoneNumber());
            developer.setBio(request.getBio());
            developer.setYearsOfExperience(request.getYearsOfExperience());

            Developer updatedDeveloper = developerRepository.save(developer);

            return new DeveloperResponseDTO();
    }

    @Override
    public Developer updateDeveloper(Long id, Map<String, Object> updates) {
        if(!developerRepository.existsById(id)) {
            return new Developer();
        }

        Developer existingDeveloper = developerRepository.findById(id).orElse(null);

        // // Update the fields based on the provided updates map.
        if(updates.containsKey("name")) {
            existingDeveloper.setName((String) updates.get("name"));
        }
        if(updates.containsKey("email")) {
            existingDeveloper.setEmail((String) updates.get("email"));
        }
        if(updates.containsKey("bio")) {
            existingDeveloper.setBio((String) updates.get("bio"));
        }
        if(updates.containsKey("city")) {
            existingDeveloper.setCity((String) updates.get("city"));
        }
        if(updates.containsKey("skills")) {
            existingDeveloper.setSkills((List<String>) updates.get("skills"));
        }

        return developerRepository.save(existingDeveloper);
    }

    public Developer updateDeveloperName(Long id, String name){
        Developer existingDeveloper = developerRepository.findById(id).orElse(null);
        if (existingDeveloper == null) {
            return null;
        }

        existingDeveloper.setName(name);
        return developerRepository.save(existingDeveloper);
    }

    public Developer updateDeveloperEmail(Long id, String email){
        Developer existingDeveloper = developerRepository.findById(id).orElse(null);
        if (existingDeveloper == null) {
            return null;
        }

        existingDeveloper.setEmail(email);
        return developerRepository.save(existingDeveloper);
    }

    public Developer updateDeveloperBio(Long id, String bio){
        Developer existingDeveloper = developerRepository.findById(id).orElse(null);
        if (existingDeveloper == null) {
            return null;
        }

        existingDeveloper.setBio(bio);
        return developerRepository.save(existingDeveloper);
    }

    public Developer updateDeveloperSkills(Long id, List<String> skills){
        Developer existingDeveloper = developerRepository.findById(id).orElse(null);
        if (existingDeveloper == null) {
            return null;
        }

        existingDeveloper.setSkills(skills);
        return developerRepository.save(existingDeveloper);
    }

}
