package com.example.microservices.servicea.web.dto;

import com.example.microservices.servicea.model.TaskStatus;
import java.time.LocalDate;

public record TaskResponse(
    Long id,
    String name,
    String description,
    TaskStatus status,
    LocalDate dueDate,
    Long projectId,
    String projectName) {
}
