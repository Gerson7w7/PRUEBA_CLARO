package com.example.microservices.servicea.repository;

import com.example.microservices.servicea.model.TimeEntryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TimeEntryRepository extends JpaRepository<TimeEntryEntity, Long> {

  @Query("select coalesce(sum(te.minutesSpent), 0) from TimeEntryEntity te where te.task.id = :taskId")
  Long totalMinutesByTask(@Param("taskId") Long taskId);

  @Query("select coalesce(sum(te.minutesSpent), 0) from TimeEntryEntity te join te.task.projects p where p.id = :projectId")
  Long totalMinutesByProject(@Param("projectId") Long projectId);
}
