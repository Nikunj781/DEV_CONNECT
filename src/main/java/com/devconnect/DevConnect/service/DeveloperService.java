package com.devconnect.DevConnect.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.PageResponseDTO;
import com.devconnect.DevConnect.model.Developer;

public interface DeveloperService {

    //Retreives all the developer profiles.
    PageResponseDTO<DeveloperResponseDTO> getAllDevelopers(int page,int size,String sort, String order);

    //Retreives a developer profile by ID.
    Optional<DeveloperResponseDTO> getDeveloperById(Long id);

    //Search developer by skill(Case-Sensitive)
    List<Developer> getDeveloperBySkill(String skill);

    //Getting developers by two skills (Case-Sensitive)
    List<Developer> getDevelopersBySkills(String skill1, String skill2);

    //Creating a new developer profile.
    DeveloperResponseDTO createDeveloper(CreateDeveloperRequest createDeveloperRequest);

    //Replace the existing developer profile with the new one.
    DeveloperResponseDTO replaceDeveloper(Long id,UpdateDeveloperRequestDTO requestDTO);

    //Partially update the existing developer profile with the new data.
    Developer updateDeveloper(Long id, Map<String, Object> updates);
    // void deleteDeveloper(Long id);
}
