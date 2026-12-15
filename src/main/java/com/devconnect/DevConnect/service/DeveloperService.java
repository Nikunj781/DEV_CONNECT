package com.devconnect.DevConnect.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.devconnect.DevConnect.dto.model.Developer;

public interface DeveloperService {

    //Retreives all the developer profiles.
    List<Developer> getAllDevelopers();

    //Retreives a developer profile by ID.
    Optional<Developer> getDeveloperById(Long id);

    //Search developer by skill(Case-Sensitive)
    List<Developer> getDeveloperBySkill(String skill);

    //Getting developers by two skills (Case-Sensitive)
    List<Developer> getDeveloperBySkills(String skill1, String skill2);

    //Creating a new developer profile.
    Developer createDeveloper(Developer developer);

    //Replace the existing developer profile with the new one.
    Developer replaceDeveloper(Long id,CreateDeveloperRequest request);

    //Partially update the existing developer profile with the new data.
    Developer updateDeveloper(Long id, Map<String, Object> updates);
    // void deleteDeveloper(Long id);
}
