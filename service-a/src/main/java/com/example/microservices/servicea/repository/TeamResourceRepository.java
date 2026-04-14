package com.example.microservices.servicea.repository;

import com.example.microservices.servicea.model.TeamResourceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamResourceRepository extends JpaRepository<TeamResourceEntity, Long> {
}
