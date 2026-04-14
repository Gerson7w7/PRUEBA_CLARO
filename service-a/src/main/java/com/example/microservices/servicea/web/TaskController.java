package com.example.microservices.servicea.web;

import com.example.microservices.servicea.model.ProjectEntity;
import com.example.microservices.servicea.model.TaskEntity;
import com.example.microservices.servicea.repository.ProjectRepository;
import com.example.microservices.servicea.repository.TaskRepository;
import com.example.microservices.servicea.service.TaskMapper;
import com.example.microservices.servicea.web.dto.TaskRequest;
import com.example.microservices.servicea.web.dto.TaskResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import java.util.HashSet;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

  private final TaskRepository taskRepository;
  private final ProjectRepository projectRepository;
  private final TaskMapper mapper;

  public TaskController(
      TaskRepository taskRepository,
      ProjectRepository projectRepository,
      TaskMapper mapper) {
    this.taskRepository = taskRepository;
    this.projectRepository = projectRepository;
    this.mapper = mapper;
  }

  @GetMapping
  public List<TaskResponse> listTasks(@RequestParam(required = false) Long projectId) {
    List<TaskEntity> tasks = projectId == null
        ? taskRepository.findAll()
        : taskRepository.findByProjectId(projectId);
    return tasks.stream().map(mapper::toTaskResponse).toList();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public TaskResponse createTask(@Valid @RequestBody TaskRequest request) {
    ProjectEntity project = getProjectOrFail(request.projectId());

    TaskEntity task = new TaskEntity();
    task.setName(request.name());
    task.setDescription(request.description());
    task.setStatus(request.status());
    task.setDueDate(request.dueDate());
    task.setProjects(new HashSet<>());
    task.getProjects().add(project);

    return mapper.toTaskResponse(taskRepository.save(task));
  }

  @PutMapping("/{id}")
  public TaskResponse updateTask(@PathVariable Long id, @Valid @RequestBody TaskRequest request) {
    TaskEntity task = taskRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Tarea no encontrada: " + id));

    task.setName(request.name());
    task.setDescription(request.description());
    task.setStatus(request.status());
    task.setDueDate(request.dueDate());
    task.setProjects(new HashSet<>());
    task.getProjects().add(getProjectOrFail(request.projectId()));

    return mapper.toTaskResponse(taskRepository.save(task));
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void deleteTask(@PathVariable Long id) {
    if (!taskRepository.existsById(id)) {
      throw new EntityNotFoundException("Tarea no encontrada: " + id);
    }
    taskRepository.deleteById(id);
  }

  private ProjectEntity getProjectOrFail(Long projectId) {
    return projectRepository.findById(projectId)
        .orElseThrow(() -> new EntityNotFoundException("Proyecto no encontrado: " + projectId));
  }
}
