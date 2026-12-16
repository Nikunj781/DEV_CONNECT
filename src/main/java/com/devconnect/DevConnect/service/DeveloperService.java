package com.devconnect.DevConnect.service;

import java.util.*;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequest;
import com.devconnect.DevConnect.model.Developer;

public interface DeveloperService {

    //Retreives all the developer profiles.
    List<Developer> getAllDevelopers();

    //Retreives a developer profile by ID.
    Optional<Developer> getDeveloperById(Long id);

    //Search developer by skill(Case-Sensitive)
    List<Developer> getDeveloperBySkill(String skill);

    //Getting developers by two skills (Case-Sensitive)
    List<Developer> getDevelopersBySkills(String skill1, String skill2);

    //Creating a new developer profile.
    Developer createDeveloper(CreateDeveloperRequest createDeveloperRequest);

    //Replace the existing developer profile with the new one.
    Developer replaceDeveloper(Long id,Developer developer);

    //Partially update the existing developer profile with the new data.
    Developer updateDeveloper(Long id, Map<String, Object> updates);
    // void deleteDeveloper(Long id);
}
