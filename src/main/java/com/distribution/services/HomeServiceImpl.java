package com.distribution.services;

import com.distribution.dtos.HomeDto;
import com.distribution.repositories.CandidateRepository;
import com.distribution.repositories.HallRepository;
import com.distribution.repositories.SupervisorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HomeServiceImpl implements HomeService {

  @Autowired
  private CandidateRepository candidateRepository;

  @Autowired
  private SupervisorRepository supervisorRepository;

  @Autowired
  private HallRepository hallRepository;

  @Override
  public HomeDto getHomeView() {
    var nrCandidates = candidateRepository.count();
    var nrSuperisors = supervisorRepository.count();
    var nrHalls = hallRepository.count();
    return new HomeDto(nrCandidates, nrSuperisors, nrHalls);
  }
}
