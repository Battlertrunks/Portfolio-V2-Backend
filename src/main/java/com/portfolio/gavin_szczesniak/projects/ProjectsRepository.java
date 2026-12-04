package com.portfolio.gavin_szczesniak.projects;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProjectsRepository {
    private final JdbcClient jdbcClient;

    public ProjectsRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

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

    public Project updateProject(Project project, String stringifiedTags) {

        return jdbcClient.sql("""
            UPDATE projects
                SET title = :title,
                    timeline = :timeline,
                    tags = :tags,
                    description = :description,
                    status = :status
                WHERE id = :id
            RETURNING *;
        """).param("title", project.title())
                .param("timeline", project.timeline())
                .param("tags", stringifiedTags)
                .param("description", project.description())
                .param("status", project.status())
                .param("id", project.id())
                .query(Project.class)
                .single();
        }
}
