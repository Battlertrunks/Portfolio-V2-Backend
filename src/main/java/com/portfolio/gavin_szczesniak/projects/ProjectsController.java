package com.portfolio.gavin_szczesniak.projects;

import org.apache.coyote.Response;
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

    private final JdbcClient jdbcClient;
    ProjectsService projectsService;

    public ProjectsController(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;

        this.projectsService = new ProjectsService(jdbcClient);
    }

    @GetMapping("/")
    ResponseEntity<List<Project>> getAllProjects() {
        List<Project> projects = projectsService.getAllProjects();

        return ResponseEntity.ok().body(projects);
    }

    @GetMapping("/{id}")
    ResponseEntity<Project> getProjectByID(@PathVariable Long id) {
        if (id <= 0) ResponseEntity.badRequest();

        Project proj = projectsService.getProjectByID(id);

        return ResponseEntity
                .ok().body(proj);
    }

    @PostMapping("/")
    public ResponseEntity<Project> CreateProject(@RequestBody Project project) {
        String stringifiedTags = "";
        if (!project.tags().isEmpty()) {
            stringifiedTags = String.join(", ", project.tags());
        }

        Project proj = projectsService.createProject(project, stringifiedTags);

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
