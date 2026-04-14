package com.example.microservices.servicea.web.dto;

public record ResourceResponse(
    Long id,
    String name,
    Boolean available,
    Long typeResourceId,
    String typeResourceName) {
}
