package com.devconnect.DevConnect.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.dto.model.Developer;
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
        return developerRepository.getDevelopersBySkill(skill);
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
        
        if(developerRepository.findByEmail(developer.getEmail()).isPresent() ||  
              developerRepository.findByPhoneNumber(developer.getPhoneNumber()).isPresent()) {
                return null;
        }
        return developerRepository.save(developer);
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
