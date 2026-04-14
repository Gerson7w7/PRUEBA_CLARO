package com.example.microservices.servicea.web;

import com.example.microservices.servicea.model.TaskEntity;
import com.example.microservices.servicea.model.TeamResourceEntity;
import com.example.microservices.servicea.model.TimeEntryEntity;
import com.example.microservices.servicea.repository.TaskRepository;
import com.example.microservices.servicea.repository.TeamResourceRepository;
import com.example.microservices.servicea.repository.TimeEntryRepository;
import com.example.microservices.servicea.service.TaskMapper;
import com.example.microservices.servicea.web.dto.TimeEntryRequest;
import com.example.microservices.servicea.web.dto.TimeEntryResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/time-entries")
public class TimeEntryController {

  private final TimeEntryRepository timeEntryRepository;
  private final TaskRepository taskRepository;
  private final TeamResourceRepository resourceRepository;
  private final TaskMapper mapper;

  public TimeEntryController(
      TimeEntryRepository timeEntryRepository,
      TaskRepository taskRepository,
      TeamResourceRepository resourceRepository,
      TaskMapper mapper) {
    this.timeEntryRepository = timeEntryRepository;
    this.taskRepository = taskRepository;
    this.resourceRepository = resourceRepository;
    this.mapper = mapper;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public TimeEntryResponse registerTime(@Valid @RequestBody TimeEntryRequest request) {
    TaskEntity task = taskRepository.findById(request.taskId())
        .orElseThrow(() -> new EntityNotFoundException("Tarea no encontrada: " + request.taskId()));
    TeamResourceEntity resource = resourceRepository.findById(request.resourceId())
        .orElseThrow(() -> new EntityNotFoundException("Recurso no encontrado: " + request.resourceId()));

    TimeEntryEntity timeEntry = new TimeEntryEntity();
    timeEntry.setTask(task);
    timeEntry.setResource(resource);
    timeEntry.setMinutesSpent(request.minutesSpent());
    timeEntry.setEntryDate(request.entryDate());
    timeEntry.setNotes(request.notes());

    return mapper.toTimeEntryResponse(timeEntryRepository.save(timeEntry));
  }
}
