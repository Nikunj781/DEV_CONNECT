package com.devconnect.DevConnect.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.dto.model.Developer;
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
    }

    @Override
    public Developer getDeveloperById(Long id) {
        if (!developerRepository.containsKey(id)) {
            throw new RuntimeException("Developer not found with ID: " + id);
        }
        return developerRepository.get(id);
    }

    @Override
    public List<Developer> getDeveloperBySkill(String skill) {
        List<Developer> developersWithSkill = new ArrayList<>();
        for (Developer developer : developerRepository.values()) {
            if (developer.getEmail().contains(skill)) {
                developersWithSkill.add(developer);
            }
        }
        return developersWithSkill;
    }

    @Override
    public List<Developer> getDeveloperBySkills(String skill1, String skill2) {
        List<Developer> developersWithSkills = new ArrayList<>();
        for (Developer developer : developerRepository.values()) {
            if (developer.getEmail().contains(skill1) && developer.getEmail().contains(skill2)) {
                developersWithSkills.add(developer);
            }
        }
        return developersWithSkills;
    }

    @Override
    public Developer createDeveloper(Developer developer) {
        // Check if the email or phone number already exists in the store.
        // If it does, return the existing developer.
        for (Developer existingDeveloper : developerRepository.values()) {
            if (existingDeveloper.getPhoneNumber().equals(developer.getPhoneNumber()) ||
                    existingDeveloper.getEmail().equals(developer.getEmail())) {
                return developer;
            }
        }

        // Assign id.
        developer.setId(idCounter.getAndIncrement());

        // Assign skills based on the developer's ID.
        if (developer.getId() > 3) {
            developer.addSkill("React");
            developer.addSkill("JS");
            developer.addSkill("Numpy");
        }

        developer.addSkill("Python");
        developer.addSkill("C++");
        developer.addSkill("Tensorflow");

        // Add the developer to the store.
        developerRepository.put(developer.getId(), developer);

        return developer;
    }

    @Override
    public Developer replaceDeveloper(Long id, Developer developer) {
        if(!developerRepository.containsKey(id)) {
            return null;
        }
        developerRepository.remove(id);
        developerRepository.put(id, developer);

        return developer;
    }

    @Override
    public Developer updateDeveloper(Long id, Map<String, Object> updates) {
        if(!developerRepository.containsKey(id)) {
            return new Developer();
        }

        // Developer existingDeveloper = developerStore.get(id);

        // // Update the fields based on the provided updates map.
        // if(updates.containsKey("name")) {
        //     existingDeveloper.setName((String) updates.get("name"));
        // }
        // if(updates.containsKey("email")) {
        //     existingDeveloper.setEmail((String) updates.get("email"));
        // }
        // if(updates.containsKey("bio")) {
        //     existingDeveloper.setBio((String) updates.get("bio"));
        // }
        // if(updates.containsKey("skills")) {
        //     existingDeveloper.setSkills((List<String>) updates.get("skills"));
        // }

        // developerStore.put(id, existingDeveloper);
        // return existingDeveloper;
    }

    public Developer updateDeveloperName(Long id, String name){

    }

    public Developer updateDeveloperEmail(Long id, String email){

    }

    public Developer updateDeveloperBio(Long id, String bio){

    }

    public Developer updateDeveloperSkills(Long id, List<String> skills){

    }

}
