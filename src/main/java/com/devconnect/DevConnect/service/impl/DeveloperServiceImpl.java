package com.devconnect.DevConnect.service.impl;

import java.util.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.dto.PageResponseDTO;
import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.exception.ResourceNotFoundException;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.service.DeveloperService;

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DeveloperServiceImpl implements DeveloperService {

    private static final int MAX_PAGE_SIZE = 100;
    private static final int DEFAULT_PAGE_SIZE = 20;
    private static final String DEFAULT_SORT_FIELD = "name";

    private final DeveloperRepository developerRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    // @Override
    // public List<Developer> getAllDevelopers() {
    // return developerRepository.findAll();
    // // findAll() is a method provided by JpaRepository that retrieves all
    // entities of type Developer from the database.
    // // It returns a List<Developer> containing all the developer profiles stored
    // in the database.
    // }

    @Override
    public PageResponseDTO<DeveloperResponseDTO> getAllDevelopers(int page, int size, String sort, String order) {

        if (size > MAX_PAGE_SIZE)
            size = MAX_PAGE_SIZE;
        if (size < 1)
            size = DEFAULT_PAGE_SIZE;
        if (page < 0)
            page = 0;

        Sort sorted;

        if (order.equals("asc")) {
            sorted = Sort.by(Sort.Direction.ASC, sort);
        } else {
            sorted = Sort.by(Sort.Direction.DESC, sort);

        }

        Pageable pageable = PageRequest.of(page, size, sorted);
        Page<Developer> developerIdsPage = developerRepository.findAll(pageable);

        // New code query
        List<Long> ids = developerIdsPage.getContent().stream().map(Developer::getId).toList();

        List<Developer> developerWithSkills = developerRepository.getDeveloperWithSkill(ids);

        List<DeveloperResponseDTO> developerResponse = developerWithSkills.stream()
                .map(DeveloperResponseDTO::from).toList();

        PageResponseDTO<DeveloperResponseDTO> response = new PageResponseDTO<>();
        response.setContent(developerResponse);
        response.setTotalElements(developerIdsPage.getTotalElements());
        response.setPage(developerIdsPage.getNumber());
        response.setSize(developerIdsPage.getSize());
        response.setFirst(developerIdsPage.isFirst());
        response.setLast(developerIdsPage.isLast());

        return response;
    }

    // @Override
    // public Optional<Developer> getDeveloperById(Long id) {

    // Optional<Developer> developer = developerRepository.findById(id);

    // if(developer.isPresent()) {
    // return developer;
    // } else {
    // return Optional.empty();
    // }

    // }

    @Override
    public Optional<DeveloperResponseDTO> getDeveloperById(Long id) {
        Optional<Developer> developer = developerRepository.findById(id);

        // Create DeveloperResponseDTO from Developer Entity.
        DeveloperResponseDTO developerResponseDTO = new DeveloperResponseDTO();

        return Optional.of(developerResponseDTO);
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
        // developerRepository.save(createDeveloper(createDeveloperRequest));

        // return new DeveloperResponseDTO();

         Developer developer = new Developer();
        developer.setEmail(createDeveloperRequest.getEmail());
        developer.setPhoneNumber(createDeveloperRequest.getPhoneNumber());
        developer.setBio(createDeveloperRequest.getBio());
        // Set the remaining values

        developerRepository.save(developer);

        return new DeveloperResponseDTO();
    }

    @Override
    public DeveloperResponseDTO replaceDeveloper(Long id, UpdateDeveloperRequestDTO request) {

        boolean isPresent = developerRepository.existsById(id);
        if (!isPresent) {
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
        if (!developerRepository.existsById(id)) {
            return new Developer();
        }

        Developer existingDeveloper = developerRepository.findById(id).orElse(null);

        // // Update the fields based on the provided updates map.
        if (updates.containsKey("name")) {
            existingDeveloper.setName((String) updates.get("name"));
        }
        if (updates.containsKey("email")) {
            existingDeveloper.setEmail((String) updates.get("email"));
        }
        if (updates.containsKey("bio")) {
            existingDeveloper.setBio((String) updates.get("bio"));
        }
        if (updates.containsKey("city")) {
            existingDeveloper.setCity((String) updates.get("city"));
        }
        if (updates.containsKey("skills")) {
            existingDeveloper.setSkills(toSkillList((List<String>) updates.get("skills")));
        }

        return developerRepository.save(existingDeveloper);
    }

    public Developer updateDeveloperName(Long id, String name) {
        Developer existingDeveloper = developerRepository.findById(id).orElse(null);
        if (existingDeveloper == null) {
            return null;
        }

        existingDeveloper.setName(name);
        return developerRepository.save(existingDeveloper);
    }

    public Developer updateDeveloperEmail(Long id, String email) {
        Developer existingDeveloper = developerRepository.findById(id).orElse(null);
        if (existingDeveloper == null) {
            return null;
        }

        existingDeveloper.setEmail(email);
        return developerRepository.save(existingDeveloper);
    }

    public Developer updateDeveloperBio(Long id, String bio) {
        Developer existingDeveloper = developerRepository.findById(id).orElse(null);
        if (existingDeveloper == null) {
            return null;
        }

        existingDeveloper.setBio(bio);
        return developerRepository.save(existingDeveloper);
    }

    public Developer updateDeveloperSkills(Long id, List<String> skills) {
        Developer existingDeveloper = developerRepository.findById(id).orElse(null);
        if (existingDeveloper == null) {
            return null;
        }

        existingDeveloper.setSkills(toSkillList(skills));
        return developerRepository.save(existingDeveloper);
    }

    private List<Skill> toSkillList(List<String> skillNames) {
        if (skillNames == null) {
            return new ArrayList<>();
        }
        List<Skill> skillList = new ArrayList<>();
        for (String name : skillNames) {
            skillList.add(new Skill(name));
        }
        return skillList;
    }

}
