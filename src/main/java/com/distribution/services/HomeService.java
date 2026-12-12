package com.distribution.services;

<<<<<<< Updated upstream
<<<<<<< Updated upstream
import com.distribution.dtos.HomeDTO;

public interface HomeService {
    HomeDTO getHomeView();
=======
import com.distribution.dtos.HomeDto;
import com.distribution.repositories.CandidateRepository;
import com.distribution.repositories.HallRepository;
import com.distribution.repositories.SupervisorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

=======
import com.distribution.dtos.HomeDto;
import com.distribution.repositories.CandidateRepository;
import com.distribution.repositories.HallRepository;
import com.distribution.repositories.SupervisorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

>>>>>>> Stashed changes
@Service
public class HomeService {

  @Autowired
  private CandidateRepository candidateRepository;

  @Autowired
  private SupervisorRepository supervisorRepository;

  @Autowired
  private HallRepository hallRepository;

  public HomeDto getHomeView() {
    var nrCandidates = candidateRepository.count();
    var nrSuperisors = supervisorRepository.count();
    var nrHalls = hallRepository.count();
    return new HomeDto(nrCandidates, nrSuperisors, nrHalls);
  }
<<<<<<< Updated upstream
>>>>>>> Stashed changes
=======
>>>>>>> Stashed changes
}
