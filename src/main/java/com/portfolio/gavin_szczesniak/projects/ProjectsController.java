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

    ProjectsService projectsService;

    public ProjectsController(ProjectsService projectsService) {
        this.projectsService = projectsService;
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
    public ResponseEntity<Project> createProject(@RequestBody Project project) {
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

    @PutMapping("/{id}")
    public ResponseEntity<Project> updateProject(@RequestBody Project project) {
        String stringifiedTags = "";
        if (!project.tags().isEmpty()) {
            stringifiedTags = String.join(", ", project.tags());
        }

        // TODO add restrictions to not allow changing the ID
        Project proj = projectsService.updateProject(project, stringifiedTags);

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
