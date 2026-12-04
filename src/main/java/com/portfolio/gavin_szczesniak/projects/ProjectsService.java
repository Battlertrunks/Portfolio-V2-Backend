package com.portfolio.gavin_szczesniak.projects;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectsService {

    private final ProjectsRepository projectsRepository;

    public ProjectsService(ProjectsRepository projectsRepository) {
        this.projectsRepository = projectsRepository;
    }

    public List<Project> getAllProjects() {
        return projectsRepository.getAllProjects();
    }

    public Project getProjectByID(Long id) {
        return projectsRepository.getProjectByID(id);
    }

    public Project createProject(Project project, String stringifiedTags) {
        return projectsRepository.createProject(project, stringifiedTags);
    }

    public Project updateProject(Project project, String stringifiedTags) {
        if (project.title().isBlank() || project.description().isBlank()) {
            throw new IllegalArgumentException(
                    "Project title or description cannot be empty"
            );
        }

        return projectsRepository.updateProject(project, stringifiedTags);
    }
}
