package com.distribution.transformers;

import com.distribution.dtos.GradesDto;
import com.distribution.entities.Grades;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class GradesTransformer {

  private ModelMapper modelMapper;

  @Autowired
  public void setModelMapper(ModelMapper modelMapper) {
    this.modelMapper = modelMapper;
  }

  public List<GradesDto> toDTO(List<Grades> entities) {
    return entities.stream()
        .map(entity -> toDTO(entity))
        .collect(Collectors.toList());
  }

  public GradesDto toDTO(Grades entity) {
    GradesDto gradesDTO = modelMapper.map(entity, GradesDto.class);
    return gradesDTO;
  }

  public Grades toEntity(GradesDto gradesDTO) {
    Grades grades = modelMapper.map(gradesDTO, Grades.class);
    return grades;
  }
}
