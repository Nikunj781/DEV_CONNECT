package com.devconnect.DevConnect.dto.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.Audited.Table;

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

@Entity
@Table(name = "projects")
public class Project {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long projectId;

    @Column(name = "title", nullable = false, length = 255)
    private String projectTitle;

    @Column(name = "description", length = 500)
    private String projectDescription;

    @ElementCollection(fetch=FetchType.LAZY)
    @CollectionTable(name = "project_skills",
                    joinColumns = @JoinColumn(name = "project_id"))
    private List<String> skills = new ArrayList<>();

    @Column(name = "owner_id", nullable = false)
    private Long projectOwnerId; // Assuming this is the ID of the developer who owns the project

    @Column(name = "created_at")
    private LocalDateTime projectCreatedAt;

    @Column(name = "updated_at")
    private LocalDateTime projectUpdatedAt;

    @Column(name = "github_url")
    private String githubUrl; // e.g., "active", "completed", "on-hold"

    @ElementCollection(fetch=FetchType.LAZY)
    @CollectionTable(name = "project_members",
                    joinColumns = @JoinColumn(name = "project_id"))
    private List<Long> memberIds = new ArrayList<>(); // List of developer IDs who are members of the project

    
    @PrePersist
    protected void onCreate() {
        projectCreatedAt = LocalDateTime.now();
    }

    public Project() {
        // Default constructor for JPA
    }


    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public String getProjectDescription() {
        return projectDescription;
    }

    public void setProjectDescription(String projectDescription) {
        this.projectDescription = projectDescription;
    }

    public Long getProjectOwnerId() {
        return projectOwnerId;
    }

    public void setProjectOwnerId(Long projectOwnerId) {
        this.projectOwnerId = projectOwnerId;
    }

    public LocalDateTime getProjectCreatedAt() {
        return projectCreatedAt;
    }

    public void setProjectCreatedAt(LocalDateTime projectCreatedAt) {
        this.projectCreatedAt = projectCreatedAt;
    }

    public LocalDateTime getProjectUpdatedAt() {
        return projectUpdatedAt;
    }

    public void setProjectUpdatedAt(LocalDateTime projectUpdatedAt) {
        this.projectUpdatedAt = projectUpdatedAt;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public List<Long> getMemberIds() {
        return memberIds;
    }

    public void setMemberIds(List<Long> memberIds) {
        this.memberIds = memberIds;
    }

}
