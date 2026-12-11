package com.distribution.services;

import com.distribution.dtos.GradesDTO;

import java.util.List;

public interface GradesService {
    List<GradesDTO> getAllGrades();

    void add(GradesDTO gradesDTO);

    GradesDTO updateGrades(Long cnp, GradesDTO gradesDTO);

    void deleteGrades(Long cnp);
}
