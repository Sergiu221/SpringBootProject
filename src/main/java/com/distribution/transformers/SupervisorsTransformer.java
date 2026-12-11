package com.distribution.transformers;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import com.distribution.entities.Supervisor;
import com.distribution.dtos.SupervisorDto;
import org.springframework.validation.annotation.Validated;

@Component
public class SupervisorsTransformer {

  public SupervisorDto toDTO(Supervisor entity) {
    return new SupervisorDto(entity.getId(), entity.getFirstName(), entity.getLastName());
  }

  public List<SupervisorDto> toDTO(List<Supervisor> entities) {
    return entities.stream()
        .map(entity -> toDTO(entity))
        .collect(Collectors.toList());
  }

  public Supervisor toEntity(@Validated SupervisorDto supervisorDTO) {
    Supervisor entity = new Supervisor();
    entity.setId(supervisorDTO.id());
    entity.setFirstName(supervisorDTO.firstName());
    entity.setLastName(supervisorDTO.lastName());
    return entity;
  }
}
