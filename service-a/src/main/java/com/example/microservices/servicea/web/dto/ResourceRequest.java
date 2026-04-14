package com.example.microservices.servicea.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ResourceRequest(
    @NotBlank String name,
    @NotNull Boolean available,
    @NotNull Long typeResourceId) {
}
