package com.example.microservices.servicea.web.dto;

public record TotalTimeResponse(
    Long entityId,
    Long totalMinutes,
    Double totalHours) {
}
