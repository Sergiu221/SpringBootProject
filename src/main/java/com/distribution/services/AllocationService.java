package com.distribution.services;

import com.distribution.dtos.AdmissionResultDto;
import com.distribution.entities.AdmissionResult;
import com.distribution.models.AllocationModel;

public interface AllocationService {
    void startAllocateCandidates();

    void rejectCandidate(Long cnp);

    void updateAdmissionResult(AdmissionResult admissionResult);

    AdmissionResultDto getCandidateResult(Long cnp);

    AllocationModel getAllocationDetails();
}
