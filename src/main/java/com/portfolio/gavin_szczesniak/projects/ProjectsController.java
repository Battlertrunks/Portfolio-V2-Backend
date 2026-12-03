package com.portfolio.gavin_szczesniak.projects;

import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;


@RestController
@RequestMapping("/api/projects")
class ProjectsController {

    private List<Project> projects = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong();
    private final JdbcClient jdbcClient;

    public ProjectsController(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @GetMapping("/")
    List<Project> getAllProjects() {
        return jdbcClient.sql("""
            SELECT * FROM projects;
        """).query(Project.class)
                .list();
    }

    @GetMapping("/{id}")
    Optional<Project> getProjectByID(@PathVariable Long id) {
        return projects.stream()
                .filter(p -> p.id().equals(id))
                .findFirst();
    }

    @PostMapping("/")
    public ResponseEntity<Project> CreateProject(@RequestBody Project project) {
        String stringifiedTags = "";
        if (!project.tags().isEmpty()) {
            stringifiedTags = String.join(", ", project.tags());
        }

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

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(proj.id())
                .toUri();

        return ResponseEntity
                .created(location)
                .body(proj);
    }
}
