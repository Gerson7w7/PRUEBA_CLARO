package com.example.microservices.servicea.web.dto;

import java.time.LocalDate;

public record ProjectResponse(
    Long id,
    String name,
    String description,
    LocalDate startDate,
    LocalDate estimatedEndDate) {
}
