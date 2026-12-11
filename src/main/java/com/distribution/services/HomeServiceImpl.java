package com.distribution.services;

import com.distribution.dtos.HomeDTO;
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
    public HomeDTO getHomeView() {
        HomeDTO homeDTO = new HomeDTO();
        homeDTO.setNumberOfCandidates(candidateRepository.count());
        homeDTO.setNumberOfSupervisors(supervisorRepository.count());
        homeDTO.setNumberOfHalls(hallRepository.count());
        return homeDTO;
    }
}
