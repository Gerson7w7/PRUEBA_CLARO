package com.example.microservices.servicea.web;

import com.example.microservices.servicea.model.TypeResourceEntity;
import com.example.microservices.servicea.repository.TypeResourceRepository;
import com.example.microservices.servicea.web.dto.TypeResourceRequest;
import com.example.microservices.servicea.web.dto.TypeResourceResponse;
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
@RequestMapping("/api/type-resources")
public class TypeResourceController {

  private final TypeResourceRepository typeResourceRepository;

  public TypeResourceController(TypeResourceRepository typeResourceRepository) {
    this.typeResourceRepository = typeResourceRepository;
  }

  @GetMapping
  public List<TypeResourceResponse> listTypeResources() {
    return typeResourceRepository.findAll().stream()
        .map(type -> new TypeResourceResponse(type.getId(), type.getName()))
        .toList();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public TypeResourceResponse createTypeResource(@Valid @RequestBody TypeResourceRequest request) {
    TypeResourceEntity typeResource = new TypeResourceEntity();
    typeResource.setName(request.name());
    TypeResourceEntity saved = typeResourceRepository.save(typeResource);
    return new TypeResourceResponse(saved.getId(), saved.getName());
  }
}
