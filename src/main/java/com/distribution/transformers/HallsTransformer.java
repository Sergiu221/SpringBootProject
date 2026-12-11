package com.distribution.transformers;

import com.distribution.dtos.HallDto;
import com.distribution.entities.Hall;
import com.itextpdf.text.pdf.PdfStructTreeController.returnType;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class HallsTransformer {

  private ModelMapper modelMapper;

  public HallsTransformer(ModelMapper modelMapper) {
    this.modelMapper = modelMapper;
  }

  public HallDto toDTO(Hall entity) {
    return modelMapper.map(entity, HallDto.class);
  }

  public List<HallDto> toDTO(List<Hall> entities) {
    return entities.stream()
        .map(this::toDTO)
        .collect(Collectors.toList());
  }

  public Hall toEntity(@Validated HallDto hallDTO) {
    return modelMapper.map(hallDTO, Hall.class);
  }
}
