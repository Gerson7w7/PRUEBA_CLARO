package com.example.microservices.servicea.web;

import com.example.microservices.servicea.model.ProjectEntity;
import com.example.microservices.servicea.repository.ProjectRepository;
import com.example.microservices.servicea.service.TaskMapper;
import com.example.microservices.servicea.web.dto.ProjectRequest;
import com.example.microservices.servicea.web.dto.ProjectResponse;
import com.example.microservices.servicea.web.dto.ResourceResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

  private final ProjectRepository projectRepository;
  private final TaskMapper mapper;

  public ProjectController(ProjectRepository projectRepository, TaskMapper mapper) {
    this.projectRepository = projectRepository;
    this.mapper = mapper;
  }

  @GetMapping
  public List<ProjectResponse> listProjects() {
    return projectRepository.findAll().stream().map(mapper::toProjectResponse).toList();
  }

  @GetMapping("/{id}/resources")
  public List<ResourceResponse> listProjectResources(@PathVariable Long id) {
    ProjectEntity project = projectRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Proyecto no encontrado: " + id));
    return project.getResources().stream().map(mapper::toResourceResponse).toList();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ProjectResponse createProject(@Valid @RequestBody ProjectRequest request) {
    ProjectEntity project = new ProjectEntity();
    project.setName(request.name());
    project.setDescription(request.description());
    project.setStartDate(request.startDate());
    project.setEstimatedEndDate(request.estimatedEndDate());
    return mapper.toProjectResponse(projectRepository.save(project));
  }
}
