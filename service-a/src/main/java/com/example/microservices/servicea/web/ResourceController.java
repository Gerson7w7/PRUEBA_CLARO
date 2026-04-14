package com.example.microservices.servicea.web;

import com.example.microservices.servicea.model.TeamResourceEntity;
import com.example.microservices.servicea.model.TypeResourceEntity;
import com.example.microservices.servicea.repository.TeamResourceRepository;
import com.example.microservices.servicea.repository.TypeResourceRepository;
import com.example.microservices.servicea.service.TaskMapper;
import com.example.microservices.servicea.web.dto.ResourceRequest;
import com.example.microservices.servicea.web.dto.ResourceResponse;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/resources")
public class ResourceController {

  private final TeamResourceRepository resourceRepository;
  private final TypeResourceRepository typeResourceRepository;
  private final TaskMapper mapper;

  public ResourceController(
      TeamResourceRepository resourceRepository,
      TypeResourceRepository typeResourceRepository,
      TaskMapper mapper) {
    this.resourceRepository = resourceRepository;
    this.typeResourceRepository = typeResourceRepository;
    this.mapper = mapper;
  }

  @GetMapping
  public List<ResourceResponse> listResources() {
    return resourceRepository.findAll().stream().map(mapper::toResourceResponse).toList();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public ResourceResponse createResource(@Valid @RequestBody ResourceRequest request) {
    TypeResourceEntity typeResource = typeResourceRepository.findById(request.typeResourceId())
        .orElseThrow(() -> new EntityNotFoundException("Tipo de recurso no encontrado: " + request.typeResourceId()));

    TeamResourceEntity resource = new TeamResourceEntity();
    resource.setName(request.name());
    resource.setAvailable(request.available());
    resource.setTypeResource(typeResource);
    return mapper.toResourceResponse(resourceRepository.save(resource));
  }
}
