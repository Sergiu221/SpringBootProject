package com.distribution.services;

import com.distribution.dtos.CandidateOptionDto;
import com.distribution.utils.AdmissionOption;

import java.util.List;

public interface CandidateOptionService {
    List<CandidateOptionDto> getAllCandidatesOptions();

    void add(CandidateOptionDto candidateOptionDTO);

    CandidateOptionDto updateCandidateOption(Long cnp, CandidateOptionDto candidateOptionDTO);

    void deleteCandidateOption(Long cnp, AdmissionOption admissionOption);
}
