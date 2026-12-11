package com.distribution.services;

import com.distribution.dtos.CandidateDto;

import java.util.List;

public interface CandidatesService {
    List<CandidateDto> getAllCandidates();

    void createCandidate(CandidateDto candidateDTO);

    CandidateDto getCandidateByCnp(Long cnp);

    CandidateDto updateCandidate(Long cnp, CandidateDto candidateDTO);

    void deleteCandidate(Long cnp);

    Integer totalCandidates();
}
