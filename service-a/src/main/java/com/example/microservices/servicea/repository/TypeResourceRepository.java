package com.example.microservices.servicea.repository;

import com.example.microservices.servicea.model.TypeResourceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TypeResourceRepository extends JpaRepository<TypeResourceEntity, Long> {
}
