package com.portfolio.Saru_portfolio;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {

    @Autowired // This "connects" the repository automatically
    private ProjectRepository repository;

    // 1. GET ALL PROJECTS
    @GetMapping
    public List<Project> getProjects() {
        return repository.findAll();
    }

    // 2. SAVE NEW PROJECT
    @PostMapping
    public Project addProject(@RequestBody Project project) {
        return repository.save(project);
    }
}