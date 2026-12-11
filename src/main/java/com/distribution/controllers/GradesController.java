package com.distribution.controllers;

import com.distribution.dtos.GradesDTO;
import com.distribution.services.GradesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
public class GradesController {

    private GradesService gradesService;

    @Autowired
    public void setGradesService(GradesService gradesService) {
        this.gradesService = gradesService;
    }

    @GetMapping("/grades")
    public List<GradesDTO> getAllGrades() {
        return gradesService.getAllGrades();
    }

    @PostMapping("/grades")
    public ResponseEntity<?> addGrade(@Validated @RequestBody GradesDTO gradesDTO) {
        gradesService.add(gradesDTO);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/grades/{cnp}")
    public GradesDTO updateGrade(@PathVariable(value = "cnp") Long cnp, @Validated @RequestBody GradesDTO gradesDTO) {
        return gradesService.updateGrades(cnp, gradesDTO);
    }

    @DeleteMapping("/grades/{cnp}")
    public ResponseEntity<?> deleteGrades(@PathVariable(value = "cnp") Long cnp) {
        gradesService.deleteGrades(cnp);
        return ResponseEntity.ok().build();
    }
}
