package com.distribution.controllers;

import com.distribution.dtos.CandidateDTO;
import com.distribution.services.CandidatesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
public class CandidatesController {

    private CandidatesService candidatesService;

    @Autowired
    public void setCandidatesService(CandidatesService candidatesService) {
        this.candidatesService = candidatesService;
    }

    @GetMapping("/candidates")
    public List<CandidateDTO> getAllCandidates() {
        return candidatesService.getAllCandidates();
    }

    @PostMapping("/candidates")
    public ResponseEntity<?> createCandidate(@Validated @RequestBody CandidateDTO candidateDTO) {
        candidatesService.createCandidate(candidateDTO);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/candidates/{cnp}")
    public CandidateDTO getCandidateByCnp(@PathVariable(value = "cnp") Long cnp) {
        return candidatesService.getCandidateByCnp(cnp);
    }

    @PutMapping("/candidates/{cnp}")
    public CandidateDTO updateCandidate(@PathVariable(value = "cnp") Long cnp,
                                        @Validated @RequestBody CandidateDTO candidateDTO) {
        return candidatesService.updateCandidate(cnp, candidateDTO);
    }

    @DeleteMapping("/candidates/{cnp}")
    public ResponseEntity<?> deleteCandidate(@PathVariable(value = "cnp") Long cnp) {
        candidatesService.deleteCandidate(cnp);
        return ResponseEntity.ok().build();
    }
}
