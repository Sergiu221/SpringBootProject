package com.distribution.dtos;

import com.distribution.utils.AdmissionType;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public record CategoryDto(
        Integer id,
        String name,
        String discipline,
        String language,
        AdmissionType admissionType,
        @JsonProperty(access = JsonProperty.Access.READ_ONLY) List<CandidateDto> candidateDtos
) {}
