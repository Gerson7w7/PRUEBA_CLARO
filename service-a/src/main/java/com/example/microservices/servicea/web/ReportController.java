package com.example.microservices.servicea.web;

import com.example.microservices.servicea.repository.TimeEntryRepository;
import com.example.microservices.servicea.web.dto.TotalTimeResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

  private final TimeEntryRepository timeEntryRepository;

  public ReportController(TimeEntryRepository timeEntryRepository) {
    this.timeEntryRepository = timeEntryRepository;
  }

  @GetMapping("/tasks/{taskId}/total-time")
  public TotalTimeResponse taskTotalTime(@PathVariable Long taskId) {
    long totalMinutes = timeEntryRepository.totalMinutesByTask(taskId);
    return new TotalTimeResponse(taskId, totalMinutes, totalMinutes / 60.0);
  }

  @GetMapping("/projects/{projectId}/total-time")
  public TotalTimeResponse projectTotalTime(@PathVariable Long projectId) {
    long totalMinutes = timeEntryRepository.totalMinutesByProject(projectId);
    return new TotalTimeResponse(projectId, totalMinutes, totalMinutes / 60.0);
  }
}
