package com.example.microservices.servicea.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "projects")
public class ProjectEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private String name;

  @Column(length = 1200)
  private String description;

  @Column(nullable = false)
  private LocalDate startDate;

  @Column(nullable = false)
  private LocalDate estimatedEndDate;

  @ManyToMany(mappedBy = "projects")
  private Set<TaskEntity> tasks = new HashSet<>();

  @ManyToMany
  @JoinTable(
      name = "project_resources",
      joinColumns = @JoinColumn(name = "project_id"),
      inverseJoinColumns = @JoinColumn(name = "resource_id"))
  private Set<TeamResourceEntity> resources = new HashSet<>();

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public LocalDate getStartDate() {
    return startDate;
  }

  public void setStartDate(LocalDate startDate) {
    this.startDate = startDate;
  }

  public LocalDate getEstimatedEndDate() {
    return estimatedEndDate;
  }

  public void setEstimatedEndDate(LocalDate estimatedEndDate) {
    this.estimatedEndDate = estimatedEndDate;
  }

  public Set<TaskEntity> getTasks() {
    return tasks;
  }

  public void setTasks(Set<TaskEntity> tasks) {
    this.tasks = tasks;
  }

  public Set<TeamResourceEntity> getResources() {
    return resources;
  }

  public void setResources(Set<TeamResourceEntity> resources) {
    this.resources = resources;
  }
}
