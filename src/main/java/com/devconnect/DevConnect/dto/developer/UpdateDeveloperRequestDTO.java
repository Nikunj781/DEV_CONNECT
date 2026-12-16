package com.devconnect.DevConnect.dto.developer;

import java.util.*;

public class UpdateDeveloperRequestDTO {
    
    private String name;
    private String email;
    private String phoneNumber;
    private String bio;
    private String linkedInUrl;
    private List<String> skills;
    private Double yearsOfExperience;

    // Constructors

    public UpdateDeveloperRequestDTO() {}

    public UpdateDeveloperRequestDTO(
            String name,
            String email,
            String phoneNumber,
            String bio,
            String linkedInUrl,
            List<String> skills,
            Double yearsOfExperience
    ) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.bio = bio;
        this.linkedInUrl = linkedInUrl;
        this.skills = skills;
        this.yearsOfExperience = yearsOfExperience;
    }

    // Getter and Setter Methods

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getLinkedInUrl() {
        return linkedInUrl;
    }

    public void setLinkedInUrl(String linkedInUrl) {
        this.linkedInUrl = linkedInUrl;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

}
