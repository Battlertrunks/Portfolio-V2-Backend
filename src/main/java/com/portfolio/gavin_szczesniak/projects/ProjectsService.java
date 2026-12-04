package com.portfolio.gavin_szczesniak.projects;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Service
public class ProjectsService {

    private List<Project> projects = new ArrayList<>();
    private final JdbcClient jdbcClient;

    public ProjectsService(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    // TODO Will start the next iteration to have a repository in the future for all operations
    public List<Project> getAllProjects() {
        return jdbcClient.sql("""
            SELECT * FROM projects;
        """).query(Project.class)
                .list();
    }

    public Project getProjectByID(Long id) {
        return jdbcClient.sql("""
                    SELECT * FROM projects
                        WHERE id = :id
                    """).param("id", id)
                .query(Project.class).single();
    }
    public Project createProject(Project project, String stringifiedTags) {

        Project proj = jdbcClient.sql("""
            INSERT INTO projects(
                title,
                timeline,
                description,
                tags,
                status
            ) VALUES (
                :title,
                :timeline,
                :description,
                :tags,
                :status
            )
            RETURNING *
        """).param("title", project.title())
                .param("timeline", project.timeline())
                .param("description", project.description())
                .param("tags", stringifiedTags)
                .param("status", project.status())
                .query(Project.class)
                .single();

        return proj;
    }
}
