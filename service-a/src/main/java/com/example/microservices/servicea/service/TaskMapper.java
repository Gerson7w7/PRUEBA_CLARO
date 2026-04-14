package com.example.microservices.servicea.service;

import com.example.microservices.servicea.model.ProjectEntity;
import com.example.microservices.servicea.model.TaskEntity;
import com.example.microservices.servicea.model.TeamResourceEntity;
import com.example.microservices.servicea.model.TimeEntryEntity;
import com.example.microservices.servicea.web.dto.ProjectResponse;
import com.example.microservices.servicea.web.dto.ResourceResponse;
import com.example.microservices.servicea.web.dto.TaskResponse;
import com.example.microservices.servicea.web.dto.TimeEntryResponse;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

  public ProjectResponse toProjectResponse(ProjectEntity project) {
    return new ProjectResponse(
        project.getId(),
        project.getName(),
        project.getDescription(),
        project.getStartDate(),
        project.getEstimatedEndDate());
  }

  public TaskResponse toTaskResponse(TaskEntity task) {
    ProjectEntity linkedProject = task.getProjects().stream().findFirst().orElse(null);
    return new TaskResponse(
        task.getId(),
        task.getName(),
        task.getDescription(),
        task.getStatus(),
        task.getDueDate(),
        linkedProject == null ? null : linkedProject.getId(),
        linkedProject == null ? null : linkedProject.getName());
  }

  public ResourceResponse toResourceResponse(TeamResourceEntity resource) {
    return new ResourceResponse(
        resource.getId(),
        resource.getName(),
        resource.getAvailable(),
        resource.getTypeResource().getId(),
        resource.getTypeResource().getName());
  }

  public TimeEntryResponse toTimeEntryResponse(TimeEntryEntity timeEntry) {
    return new TimeEntryResponse(
        timeEntry.getId(),
        timeEntry.getTask().getId(),
        timeEntry.getResource().getId(),
        timeEntry.getMinutesSpent(),
        timeEntry.getEntryDate(),
        timeEntry.getNotes());
  }
}
