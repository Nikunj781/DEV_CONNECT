package com.devconnect.DevConnect.service;

import java.util.List;

import com.devconnect.DevConnect.dto.model.Project;

public interface  ProjectService {

    public List<Project> getAllProjects();

    public Project getProjectById(Long projectId);

    public List<Project> getProjectBySkill(String skill);

    public List<Project> getProjectsByDeveloperId(Long developerId);

    public Project createProject(Project project);

    public Project replaceProject(Long projectId, Project project);

    public Project updateProject(Long projectId, java.util.Map<String, Object> updatedValues);
}
