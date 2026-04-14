package com.example.microservices.servicea.web.dto;

import jakarta.validation.constraints.NotBlank;

public record TypeResourceRequest(@NotBlank String name) {
}
