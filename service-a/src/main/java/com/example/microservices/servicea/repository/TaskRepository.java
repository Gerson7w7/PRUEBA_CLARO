package com.example.microservices.servicea.repository;

import com.example.microservices.servicea.model.TaskEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TaskRepository extends JpaRepository<TaskEntity, Long> {

  @Query("select t from TaskEntity t join t.projects p where p.id = :projectId")
  List<TaskEntity> findByProjectId(@Param("projectId") Long projectId);
}
