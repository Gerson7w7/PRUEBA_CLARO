package com.example.microservices.servicea.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record TimeEntryRequest(
    @NotNull Long taskId,
    @NotNull Long resourceId,
    @NotNull @Min(1) Integer minutesSpent,
    @NotNull LocalDate entryDate,
    String notes) {
}
