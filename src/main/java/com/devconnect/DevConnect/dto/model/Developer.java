package com.devconnect.DevConnect.dto.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Developer {
    private Long id;
    private String name;
    private String phoneNumber;
    private String email;
    private String bio;
    private String city;
    private List<String> skills;
    private String linkedInURL;
    private String githubURL;
    private Double yearsOfExperience;
    private LocalDateTime createdAt;

    public Developer() {
        // this.skills = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
    }

    public Developer(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.skills = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
    }

        //    GETTERS AND SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public List<String> getSkills() {
        return skills;
    }

    // Is this method safe? 
    public void setSkills(List<String> skills) {
        this.skills = (skills == null) ? new ArrayList<>() : skills;
    }
    // It is better to have an addSkill method to add a skill to the list instead of replacing the entire list.

    public void addSkill(String skill) {
        if(skills==null) this.skills = new ArrayList<>();
        this.skills.add(skill);
    }

    public void addSkills(List<String> newSkills) {
        if (newSkills == null) return;              // nothing to add
        if (this.skills == null) this.skills = new ArrayList<>();
        this.skills.addAll(newSkills);
    }   

    public String getLinkedInURL() {
        return linkedInURL;
    }

    public void setLinkedInURL(String linkedInURL) {
        this.linkedInURL = linkedInURL;
    }

    public String getGithubURL() {
        return githubURL;
    }

    public void setGithubURL(String githubURL) {
        this.githubURL = githubURL;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


}
