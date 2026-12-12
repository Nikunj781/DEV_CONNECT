package com.devconnect.DevConnect.service;

import java.util.List;

import com.devconnect.DevConnect.dto.model.Developer;

public interface DeveloperService {

    //Retreives all the developer profiles.
    List<Developer> getAllDevelopers();

    //Retreives a developer profile by ID.
    Developer getDeveloperById(Long id);

    //Search developer by skill(Case-Sensitive)
    List<Developer> getDeveloperBySkill(String skill);

    //Getting developers by two skills (Case-Sensitive)
    List<Developer> getDeveloperBySkills(String skill1, String skill2);

    //Creating a new developer profile.
    Developer createDeveloper(Developer developer);

    //Replace the existing developer profile with the new one.
    Developer replaceDeveloper(Long id,Developer developer);


    // Developer updateDeveloper(Long id, Developer developer);
    // void deleteDeveloper(Long id);
}
