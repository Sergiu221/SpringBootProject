package com.distribution.services;

import com.distribution.dtos.SupervisorDto;

import java.util.List;

public interface SupervisorService {
    List<SupervisorDto> getAllSupervisors();

    void createSupervisor(SupervisorDto supervisorDTO);

    SupervisorDto getSupervisorById(Integer id);

    SupervisorDto updateSupervisor(Integer id, SupervisorDto supervisorDTO);

    void deleteSupervisor(Integer id);
}
