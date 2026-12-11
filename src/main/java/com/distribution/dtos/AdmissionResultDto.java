package com.distribution.dtos;

import com.distribution.entities.Candidate;
import com.distribution.utils.ListAllocationType;

public record AdmissionResultDto(
        Long cnp,
        Candidate candidate,
        Double testGrade,
        Double finalGrade,
        ListAllocationType listName
) {}
