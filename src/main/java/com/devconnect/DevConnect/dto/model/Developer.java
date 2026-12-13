package com.devconnect.DevConnect.dto.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;



// public class DeveloperId implements Serializable{
//     private String id;
//     private String phoneNumber;
// }
// It should be defined as a separate class if you want to use it as a composite key.
//  However, in this case, it seems unnecessary since you are already using a single primary key (id) for the Developer entity.
//  You can remove the @IdClass annotation and just use the @Id annotation on the id field.



@Entity
@Table(name = "developers")
// @IdClass(DeveloperId.class)
public class Developer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Id
    @Column(name = "phoneNumber", nullable = false, unique = true, length = 255)
    private String phoneNumber;

    @Column(name = "email", nullable = false, unique = true, length = 255)
    private String email;

    @Column(name = "bio",nullable = false, length = 1000)
    private String bio;

    @Column(name = "city", length = 100)
    private String city;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "developer_skills",
                    joinColumns = @JoinColumn(name = "id")
    )
    private List<String> skills = new ArrayList<>();

    @Column(name = "linkedIn_url", length = 255)
    private String linkedInURL;

    @Column(name = "github_url", length = 255)
    private String githubURL;

    @Column(name = "years_of_experience")
    private Double yearsOfExperience;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Empty constructor is required by JPA
    public Developer() {}

    public Developer(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.skills = new ArrayList<>();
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
