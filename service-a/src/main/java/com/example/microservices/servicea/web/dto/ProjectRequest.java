package com.example.microservices.servicea.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record ProjectRequest(
    @NotBlank String name,
    String description,
    @NotNull LocalDate startDate,
    @NotNull LocalDate estimatedEndDate) {
}
