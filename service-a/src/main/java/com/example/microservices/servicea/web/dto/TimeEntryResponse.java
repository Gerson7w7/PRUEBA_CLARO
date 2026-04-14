package com.example.microservices.servicea.web.dto;

import java.time.LocalDate;

public record TimeEntryResponse(
    Long id,
    Long taskId,
    Long resourceId,
    Integer minutesSpent,
    LocalDate entryDate,
    String notes) {
}
