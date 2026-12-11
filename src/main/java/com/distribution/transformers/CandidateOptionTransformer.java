package com.distribution.transformers;

import com.distribution.dtos.CandidateOptionDto;
import com.distribution.entities.CandidateOption;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CandidateOptionTransformer {

  public List<CandidateOptionDto> toDTO(List<CandidateOption> entities) {
    return entities.stream()
        .map(entity -> toDTO(entity))
        .collect(Collectors.toList());
  }

  public CandidateOptionDto toDTO(CandidateOption entity) {
    var id = entity.getCandidateOptionId().getCnp() + entity.getCandidateOptionId().getAdmissionOption().toString();
    var cnp = entity.getCandidateOptionId().getCnp();
    var admissionOption = entity.getCandidateOptionId().getAdmissionOption();
    var priority = entity.getPriority();
    return new CandidateOptionDto(id, cnp, admissionOption, priority);
  }
}
