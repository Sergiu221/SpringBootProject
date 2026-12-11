package com.distribution.services;

import com.distribution.dtos.GradesDto;

import java.util.List;

public interface GradesService {
    List<GradesDto> getAllGrades();

    void add(GradesDto gradesDTO);

    GradesDto updateGrades(Long cnp, GradesDto gradesDTO);

    void deleteGrades(Long cnp);
}
