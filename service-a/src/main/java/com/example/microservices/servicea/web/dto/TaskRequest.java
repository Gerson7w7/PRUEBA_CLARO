package com.example.microservices.servicea.web.dto;

import com.example.microservices.servicea.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record TaskRequest(
    @NotBlank String name,
    String description,
    @NotNull TaskStatus status,
    @NotNull LocalDate dueDate,
    @NotNull Long projectId) {
}
