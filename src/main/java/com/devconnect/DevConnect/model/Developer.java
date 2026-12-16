package com.devconnect.DevConnect.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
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


    //              WAY TO CREATE A RELATIONSHIP BETWEEN DEVELOPER AND SKILL ENTITIES
    // @ElementCollection(fetch = FetchType.LAZY)
    // @CollectionTable(name = "developer_skills",
    //                 joinColumns = @JoinColumn(name = "id")
    // )


    //          Way to create a many-to-many relationship between Developer and Skill entities
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "developer_skills", // Join table name
        // FK pointing to the Developer entity
        joinColumns = @JoinColumn(name = "developer_id"), // developer_id is the foreign key in the join table that references the Developer entity
        // FK pointing to the Skill entity
        inverseJoinColumns = @JoinColumn(name = "skill_id") // inverseJoinColumns is the foreign key in the join table that references the Skill entity
    )
    private List<Skill> skills = new ArrayList<>();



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


    @OneToMany(
            mappedBy = "projectOwner",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL
    )
    @JsonIgnore
    private List<Project> ownedProjects = new ArrayList<>();


    
    @OneToMany(
        mappedBy = "developer",
        fetch = FetchType.LAZY,
        cascade = CascadeType.ALL
    )
    private List<ProjectMember> joinedProjects = new ArrayList<>();
 

    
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
    
    public List<Skill> getSkills() {
        return skills;
    }
    
    // Is this method safe? 
    public void setSkills(List<Skill> skills) {
        this.skills = (skills == null) ? new ArrayList<>() : skills;
    }
    // It is better to have an addSkill method to add a skill to the list instead of replacing the entire list.
    
    public void addSkill(Skill skill) {
        if(skills==null) this.skills = new ArrayList<>();
        this.skills.add(skill);
    }
    
    public void addSkills(List<Skill> newSkills) {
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
    
    public List<Project> getOwnedProjects() {
        return ownedProjects;
    }
    
    public void setOwnedProjects(List<Project> ownedProjects) {
        this.ownedProjects = ownedProjects;
    }
    
    public List<ProjectMember> getJoinedProjects() {
        return joinedProjects;
    }
    
    public void setJoinedProjects(List<ProjectMember> joinedProjects) {
        this.joinedProjects = joinedProjects;
    }

    public LocalDateTime getUpdatedAt() {
        throw new UnsupportedOperationException("Not supported yet.");
    }


}
