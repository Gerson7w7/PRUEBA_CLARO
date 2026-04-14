package com.example.microservices.servicea.repository;

import com.example.microservices.servicea.model.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<ProjectEntity, Long> {
}
