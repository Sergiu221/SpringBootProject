package com.distribution.services;

<<<<<<< Updated upstream
<<<<<<< Updated upstream
import com.distribution.dtos.GradesDTO;

import java.util.List;

public interface GradesService {
    List<GradesDTO> getAllGrades();

    void add(GradesDTO gradesDTO);

    GradesDTO updateGrades(Long cnp, GradesDTO gradesDTO);
=======
import com.distribution.dtos.GradesDto;
import com.distribution.entities.AdmissionResult;
import com.distribution.entities.Candidate;
import com.distribution.entities.Grades;
import com.distribution.repositories.AdmissionResultRepository;
import com.distribution.repositories.CandidateRepository;
import com.distribution.repositories.GradeRepository;
import com.distribution.transformers.GradesTransformer;
import com.distribution.utils.GradeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradesService {

  private AdmissionResultRepository admissionResultRepository;
  private CandidateRepository candidateRepository;
  private GradeRepository gradeRepository;
  private GradesTransformer transformer;

  @Autowired
  public void setAdmissionResultRepository(AdmissionResultRepository admissionResultRepository) {
    this.admissionResultRepository = admissionResultRepository;
  }
>>>>>>> Stashed changes

=======
import com.distribution.dtos.GradesDto;
import com.distribution.entities.AdmissionResult;
import com.distribution.entities.Candidate;
import com.distribution.entities.Grades;
import com.distribution.repositories.AdmissionResultRepository;
import com.distribution.repositories.CandidateRepository;
import com.distribution.repositories.GradeRepository;
import com.distribution.transformers.GradesTransformer;
import com.distribution.utils.GradeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GradesService {

  private AdmissionResultRepository admissionResultRepository;
  private CandidateRepository candidateRepository;
  private GradeRepository gradeRepository;
  private GradesTransformer transformer;

  @Autowired
  public void setAdmissionResultRepository(AdmissionResultRepository admissionResultRepository) {
    this.admissionResultRepository = admissionResultRepository;
  }

>>>>>>> Stashed changes
  @Autowired
  public void setGradeRepository(GradeRepository gradeRepository) {
    this.gradeRepository = gradeRepository;
  }

  @Autowired
  public void setTransformer(GradesTransformer transformer) {
    this.transformer = transformer;
  }

  @Autowired
  public void setCandidateRepository(CandidateRepository candidateRepository) {
    this.candidateRepository = candidateRepository;
  }

  public List<GradesDto> getAllGrades() {
    return transformer.toDTO(gradeRepository.findAll());
  }

  public void add(GradesDto gradesDTO) {
    Grades grades = gradeRepository.saveAndFlush(transformer.toEntity(gradesDTO));
    triggerInsertIntoAdmissionResult(grades);
  }

  private void triggerInsertIntoAdmissionResult(Grades grades) {
    Candidate candidate = candidateRepository.findByCnp(grades.getCnp()).get();
    AdmissionResult admissionResult = new AdmissionResult();
    admissionResult.setCnp(candidate.getCnp());
    admissionResult.setTestGrade(getAverageWriteTest(grades));
    admissionResult.setFinalGrade(getAverageFinal(candidate));
    admissionResultRepository.save(admissionResult);
  }

  public GradesDto updateGrades(Long cnp, GradesDto gradesDTO) {
    Grades grades = gradeRepository.saveAndFlush(transformer.toEntity(gradesDTO));
    triggerUpdateIntoAdmissionResult(grades);
    return transformer.toDTO(grades);
  }

  private void triggerUpdateIntoAdmissionResult(Grades grades) {
    Candidate candidate = candidateRepository.findByCnp(grades.getCnp()).get();
    AdmissionResult admissionResult = admissionResultRepository.findById(grades.getCnp()).get();
    admissionResult.setTestGrade(getAverageWriteTest(grades));
    admissionResult.setFinalGrade(getAverageFinal(candidate));
    admissionResultRepository.save(admissionResult);
  }

  public void deleteGrades(Long cnp) {
    gradeRepository.deleteById(cnp);
    triggerDeleteIntoAdmissionResult(cnp);
  }

  private void triggerDeleteIntoAdmissionResult(Long cnp) {
    admissionResultRepository.deleteById(cnp);
  }

  private Double getAverageWriteTest(Grades grades) {
    return GradeUtils.calculateAverageWriteTest(grades.getFirstGrade(), grades.getSecondGrade());
  }

  private Double getAverageFinal(Candidate candidate) {
    Double writeTest = getAverageWriteTest(candidate.getGrades());
    Double bacGrade = candidate.getBacGrade();
    Double bacBestGrade = candidate.getBacBestGrade();
    return GradeUtils.calculateFinalResult(writeTest, bacGrade, bacBestGrade);
  }
}
