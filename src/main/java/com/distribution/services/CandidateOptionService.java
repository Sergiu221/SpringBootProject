package com.distribution.services;

import com.distribution.dtos.CandidateOptionDTO;
import com.distribution.utils.AdmissionOption;

import java.util.List;

public interface CandidateOptionService {
    List<CandidateOptionDTO> getAllCandidatesOptions();

    void add(CandidateOptionDTO candidateOptionDTO);

    CandidateOptionDTO updateCandidateOption(Long cnp, CandidateOptionDTO candidateOptionDTO);

    void deleteCandidateOption(Long cnp, AdmissionOption admissionOption);
}
