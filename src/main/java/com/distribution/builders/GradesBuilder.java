package com.distribution.builders;

import com.distribution.dtos.GradesDto;

import java.util.List;

public class GradesBuilder {
  public static GradesDto buildDTO(List<String> fields) {
    var cnp = Long.valueOf(fields.get(0));
    var firstGrade = Double.valueOf(fields.get(1));
    var nameProfessorOne = fields.get(2);
    var secondGrade = Double.valueOf(fields.get(3));
    var nameProfessorTwo = fields.get(4);
    return new GradesDto(cnp, null, firstGrade, nameProfessorOne, secondGrade, nameProfessorTwo);
  }
}
