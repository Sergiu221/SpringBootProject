package com.distribution.transformers;

import com.distribution.dtos.CategoryDto;
import com.distribution.entities.Category;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CategoriesTransformer {

  private ModelMapper modelMapper;
  private CandidatesTransformer candidatesTransformer;

  @Autowired
  public void setModelMapper(ModelMapper modelMapper) {
    this.modelMapper = modelMapper;
  }

  @Autowired
  public void setCandidatesTransformer(CandidatesTransformer candidatesTransformer) {
    this.candidatesTransformer = candidatesTransformer;
  }

  public List<CategoryDto> toDTO(List<Category> entities) {
    return entities.stream()
        .map(entity -> toDTO(entity))
        .collect(Collectors.toList());
  }

  public Category toEntity(CategoryDto categoryDTO) {
    return modelMapper.map(categoryDTO, Category.class);
  }

  public CategoryDto toDTO(Category entity) {
    CategoryDto categoryDTO = modelMapper.map(entity, CategoryDto.class);
    return categoryDTO;
  }
}
