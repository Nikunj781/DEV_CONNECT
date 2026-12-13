package com.devconnect.DevConnect.service.impl;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.devconnect.DevConnect.dto.model.Project;
import com.devconnect.DevConnect.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

    // In Memory storage for projects
    // ConcurrentHashMap - Thread-safe hashmap - safe for concurrent requests.
    private final Map<Long, Project> projectStore = new ConcurrentHashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    @Override
    public List<Project> getAllProjects() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Project getProjectById(Long projectId) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public List<Project> getProjectBySkill(String skill) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public List<Project> getProjectsByDeveloperId(Long developerId) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Project createProject(Project project) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Project replaceProject(Long projectId, Project project) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Project updateProject(Long projectId, Map<String, Object> updatedValues) {
        throw new UnsupportedOperationException("Not supported yet.");
    }


}
