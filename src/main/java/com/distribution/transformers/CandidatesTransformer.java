package com.distribution.transformers;

import com.distribution.dtos.CandidateDto;
import com.distribution.entities.Candidate;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CandidatesTransformer {

  private ModelMapper modelMapper;

  @Autowired
  public void setModelMapper(ModelMapper modelMapper) {
    this.modelMapper = modelMapper;
  }

  public List<CandidateDto> toDTO(List<Candidate> entities) {
    return entities.stream()
        .map(entity -> toDTO(entity))
        .collect(Collectors.toList());
  }

  public Candidate toEntity(CandidateDto candidateDTO) {
    return modelMapper.map(candidateDTO, Candidate.class);
  }

  public CandidateDto toDTO(Candidate entity) {
    CandidateDto candidateDTO = modelMapper.map(entity, CandidateDto.class);
    return candidateDTO;
  }
}
